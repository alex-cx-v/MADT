package com.example.lab16volkov;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

public class PaintView extends View {

    private static final float paint_tolerance = 10;
    private Bitmap bmp;
    private Canvas bmp_canvas;
    private Paint paint_for_screen;
    private Paint paint_for_line;
    private HashMap<Integer, Path> map_pid_path;
    private HashMap<Integer, PointF> map_pid_point_prev;

    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public PaintView(Context context) {
        super(context);

        paint_for_screen = new Paint();
        paint_for_line = new Paint();
        paint_for_line.setColor(Color.BLUE);
        paint_for_line.setAntiAlias(true);
        paint_for_line.setStrokeWidth(6);
        paint_for_line.setStyle(Paint.Style.STROKE);
        paint_for_line.setStrokeCap(Paint.Cap.ROUND);
        paint_for_line.setStrokeJoin(Paint.Join.ROUND);

        map_pid_path = new HashMap<>();
        map_pid_point_prev = new HashMap<>();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldW, int oldH) {
        bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        bmp_canvas = new Canvas(bmp);
        bmp_canvas.drawColor(Color.WHITE);
        super.onSizeChanged(w, h, oldW, oldH);
    }

    public void clear() {
        map_pid_path.clear();
        map_pid_point_prev.clear();
        if (bmp_canvas != null) {
            bmp_canvas.drawColor(Color.WHITE);
        }
        invalidate();
    }

    public void set_line_color(int color) {
        paint_for_line.setColor(color);
    }

    public int get_line_color() {
        return paint_for_line.getColor();
    }

    public void set_line_width(int width) {
        paint_for_line.setStrokeWidth(width);
    }

    public int get_line_width() {
        return (int) paint_for_line.getStrokeWidth();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if (bmp != null) {
            canvas.drawBitmap(bmp, 0, 0, paint_for_screen);
        }
        for (Integer key : map_pid_path.keySet()) {
            canvas.drawPath(map_pid_path.get(key), paint_for_line);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getActionMasked();
        int actionIndex = event.getActionIndex();

        if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_POINTER_DOWN) {
            touchStarted(event.getX(actionIndex), event.getY(actionIndex), event.getPointerId(actionIndex));
        } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_POINTER_UP) {
            touchEnded(event.getPointerId(actionIndex));
        } else if (action == MotionEvent.ACTION_MOVE) {
            touchMoved(event);
        }

        invalidate();
        return true;
    }

    private void touchStarted(float x, float y, int lineID) {
        Path path;
        PointF point;

        if (map_pid_path.containsKey(lineID)) {
            path = map_pid_path.get(lineID);
            path.reset();
            point = map_pid_point_prev.get(lineID);
        } else {
            path = new Path();
            map_pid_path.put(lineID, path);
            point = new PointF();
            map_pid_point_prev.put(lineID, point);
        }

        path.moveTo(x, y);
        point.x = x;
        point.y = y;
    }

    private void touchMoved(MotionEvent event) {
        for (int i = 0; i < event.getPointerCount(); i++) {
            int pid = event.getPointerId(i);
            int index = event.findPointerIndex(pid);

            if (map_pid_path.containsKey(pid)) {
                float newX = event.getX(index);
                float newY = event.getY(index);

                Path path = map_pid_path.get(pid);
                PointF point = map_pid_point_prev.get(pid);

                float dx = Math.abs(newX - point.x);
                float dy = Math.abs(newY - point.y);

                if (dx >= paint_tolerance || dy >= paint_tolerance) {
                    path.quadTo(point.x, point.y,
                            (newX + point.x) / 2,
                            (newY + point.y) / 2);
                    point.x = newX;
                    point.y = newY;
                }
            }
        }
    }

    private void touchEnded(int lineID) {
        if (map_pid_path.containsKey(lineID)) {
            Path path = map_pid_path.get(lineID);
            bmp_canvas.drawPath(path, paint_for_line);
            path.reset();
        }
    }

    public void save_image() {
        if (bmp == null) {
            Toast.makeText(getContext(), "Немає рисунка для збереження!", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            String fileName = "painting_" + System.currentTimeMillis();
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.TITLE, fileName);
            values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName + ".jpg");
            values.put(MediaStore.Images.Media.DATE_ADDED, System.currentTimeMillis() / 1000);
            values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");

            Uri uri = getContext().getContentResolver().insert(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

            if (uri == null) {
                mainHandler.post(() -> Toast.makeText(getContext(),
                        "Помилка створення файлу!", Toast.LENGTH_SHORT).show());
                return;
            }

            try (OutputStream outStream = getContext().getContentResolver().openOutputStream(uri)) {
                bmp.compress(Bitmap.CompressFormat.JPEG, 100, outStream);

                mainHandler.post(() -> {
                    Toast toast = Toast.makeText(getContext(),
                            "Збережено як " + fileName + ".jpg",
                            Toast.LENGTH_SHORT);
                    toast.setGravity(Gravity.CENTER, 0, 0);
                    toast.show();
                });

            } catch (IOException ex) {
                mainHandler.post(() -> Toast.makeText(getContext(),
                        "Помилка! " + ex.getMessage(),
                        Toast.LENGTH_LONG).show());
            }

        }).start();
    }
}