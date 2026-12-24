package com.shan.good;
import android.app.Service;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;

public class CrosshairService extends Service {
    WindowManager wm;
    View view;

    public IBinder onBind(Intent i) { return null; }

    public int onStartCommand(Intent i, int f, int s) {
        if (view != null) return START_STICKY;
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);

        view = new View(this) {
            protected void onDraw(Canvas c) {
                Paint p = new Paint();
                p.setColor(Color.RED);
                p.setStrokeWidth(3);
                p.setAntiAlias(true);
                int cx = getWidth() / 2;
                int cy = getHeight() / 2;
                int len = 22;
                int gap = 6;
                c.drawLine(cx - len, cy, cx - gap, cy, p);
                c.drawLine(cx + gap, cy, cx + len, cy, p);
                c.drawLine(cx, cy - len, cx, cy - gap, p);
                c.drawLine(cx, cy + gap, cx, cy + len, p);
                c.drawCircle(cx, cy, 2, p);
            }
        };

        WindowManager.LayoutParams p = new WindowManager.LayoutParams(
            120, 120,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            PixelFormat.TRANSLUCENT);
        p.gravity = Gravity.CENTER;
        wm.addView(view, p);
        return START_STICKY;
    }

    public void onDestroy() {
        if (view != null) wm.removeView(view);
        view = null;
        super.onDestroy();
    }
}
