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
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    boolean on = false;
    String KEY = "SHAN-GOOD-777";

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        showLogin();
    }

    void showLogin() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(60, 60, 60, 60);
        root.setBackgroundColor(Color.BLACK);

        TextView avatar = new TextView(this);
        avatar.setText("S");
        avatar.setTextColor(Color.WHITE);
        avatar.setTextSize(34);
        avatar.setGravity(Gravity.CENTER);
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(Color.parseColor("#D50000"));
        circle.setStroke(6, Color.WHITE);
        avatar.setBackground(circle);
        root.addView(avatar, new LinearLayout.LayoutParams(180, 180));

        TextView title = new TextView(this);
        title.setText("SHAN GOOD");
        title.setTextColor(Color.WHITE);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 40, 0, 10);
        root.addView(title);

        TextView sub = new TextView(this);
        sub.setText("Enter your login key");
        sub.setTextColor(Color.LTGRAY);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub);

        final EditText input = new EditText(this);
        input.setHint("Login key");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        input.setGravity(Gravity.CENTER);
        root.addView(input, new LinearLayout.LayoutParams(-1, -2));

        Button login = new Button(this);
        login.setText("LOGIN");
        login.setTextColor(Color.WHITE);
        login.setBackgroundColor(Color.parseColor("#D50000"));
        login.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (input.getText().toString().trim().equals(KEY)) {
                    showMain();
                } else {
                    Toast.makeText(MainActivity.this, "Wrong key bro", Toast.LENGTH_SHORT).show();
                }
            }
        });
        root.addView(login, new LinearLayout.LayoutParams(-1, -2));

        setContentView(root);
    }

    void showMain() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.BLACK);

        LinearLayout profile = new LinearLayout(this);
        profile.setOrientation(LinearLayout.HORIZONTAL);
        profile.setGravity(Gravity.CENTER_VERTICAL);
        profile.setPadding(40, 40, 40, 40);
        profile.setBackgroundColor(Color.parseColor("#1A0000"));

        TextView avatar = new TextView(this);
        avatar.setText("S");
        avatar.setTextColor(Color.WHITE);
        avatar.setTextSize(28);
        avatar.setGravity(Gravity.CENTER);
        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        circle.setColor(Color.parseColor("#D50000"));
        circle.setStroke(5, Color.WHITE);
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
        bio.setText("Premium User");
        bio.setTextColor(Color.parseColor("#FF5252"));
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
        btn.setTextColor(Color.WHITE);
        btn.setBackgroundColor(Color.parseColor("#D50000"));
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
