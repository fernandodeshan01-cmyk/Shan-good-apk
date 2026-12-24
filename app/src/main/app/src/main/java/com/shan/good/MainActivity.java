package com.shan.good;
import android.app.Activity;import android.content.*;import android.net.Uri;import android.os.*;import android.provider.Settings;import android.view.*;import android.webkit.*;import android.widget.*;
public class MainActivity extends Activity{
boolean on=false;
protected void onCreate(Bundle b){super.onCreate(b);
FrameLayout f=new FrameLayout(this);
WebView w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.setWebViewClient(new WebViewClient());w.loadUrl("https://shan-boosterx.netlify.app");
f.addView(w,new FrameLayout.LayoutParams(-1,-1));
Button btn=new Button(this);btn.setText("➕ CROSSHAIR: OFF");
FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(-2,-2);p.gravity=Gravity.BOTTOM|Gravity.CENTER_HORIZONTAL;p.bottomMargin=180;
btn.setOnClickListener(v->{
if(!Settings.canDrawOverlays(this)){startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName())));Toast.makeText(this,"Allow display over other apps",Toast.LENGTH_LONG).show();return;}
on=!on;btn.setText(on?"➕ CROSSHAIR: ON":"➕ CROSSHAIR: OFF");
if(on)startService(new Intent(this,CrosshairService.class));else stopService(new Intent(this,CrosshairService.class));});
f.addView(btn,p);setContentView(f);}}
