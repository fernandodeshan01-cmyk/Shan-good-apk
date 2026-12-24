package com.shan.good;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    boolean on = false;

    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#111111"));

        LinearLayout profile = new LinearLayout(this);
        profile.setOrientation(LinearLayout.HORIZONTAL);
        profile.setGravity(Gravity.CENTER_VERTICAL);
        profile.setPadding(40, 40, 40, 40);

        TextView avatar = new TextView(this);
        avatar.setText("S");
        avatar.setTextColor(Color.WHITE);
        avatar.setTextSize(28);
        avatar.setGravity(Gravity.CENTER);
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(Color.parseColor("#00C853"));
        avatar.setBackground(circle);
        profile.addView(avatar, new LinearLayout.LayoutParams(140, 140));

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        texts.setPadding(35, 0, 0, 0);

        TextView name = new TextView(this);
        name.setText("SHAN GOOD");
        name.setTextColor(Color.WHITE);
        name.setTextSize(22);
        texts.addView(name);

        TextView bio = new TextView(this);
        bio.setText("Welcome to my app");
        bio.setTextColor(Color.LTGRAY);
        bio.setTextSize(14);
        texts.addView(bio);

        profile.addView(texts);
        root.addView(profile);

        FrameLayout frame = new FrameLayout(this);
        root.addView(frame, new LinearLayout.LayoutParams(-1, 0, 1));

        try {
            WebView w = new WebView(this);
            w.getSettings().setJavaScriptEnabled(true);
            w.getSettings().setDomStorageEnabled(true);
            w.setWebViewClient(new WebViewClient());
            w.loadUrl("https://shan-boosterx.netlify.app");
            frame.addView(w, new FrameLayout.LayoutParams(-1, -1));
        } catch (Exception e) {
            TextView err = new TextView(this);
            err.setText("WebView load wenna ba bro");
            err.setTextColor(Color.WHITE);
            err.setGravity(Gravity.CENTER);
            frame.addView(err);
        }

        final Button btn = new Button(this);
        btn.setText("CROSSHAIR: OFF");
        FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(-2, -2);
        p.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        p.bottomMargin = 180;
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (!Settings.canDrawOverlays(MainActivity.this)) {
                    startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
                    return;
                }
                on = !on;
                btn.setText(on ? "CROSSHAIR: ON" : "CROSSHAIR: OFF");
                if (on) startService(new Intent(MainActivity.this, CrosshairService.class));
                else stopService(new Intent(MainActivity.this, CrosshairService.class));
            }
        });
        frame.addView(btn, p);

        setContentView(root);
    }
}
