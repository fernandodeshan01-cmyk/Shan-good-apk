package com.shan.good;
import android.app.Service;import android.content.Intent;import android.graphics.*;import android.os.*;import android.view.*;import android.widget.TextView;
public class CrosshairService extends Service{
WindowManager wm;TextView tv;
public IBinder onBind(Intent i){return null;}
public int onStartCommand(Intent i,int f,int s){
if(tv==null){wm=(WindowManager)getSystemService(WINDOW_SERVICE);
tv=new TextView(this);tv.setText("+");tv.setTextColor(Color.RED);tv.setTextSize(42);tv.setTypeface(null,Typeface.BOLD);
WindowManager.LayoutParams p=new WindowManager.LayoutParams(-2,-2,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,PixelFormat.TRANSLUCENT);
p.gravity=Gravity.CENTER;wm.addView(tv,p);}
return START_STICKY;}
public void onDestroy(){if(tv!=null)wm.removeView(tv);super.onDestroy();}}
