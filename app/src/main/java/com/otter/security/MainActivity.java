package com.otter.security;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import java.net.*;
import java.util.*;
import java.util.regex.*;

public class MainActivity extends Activity {
 int DARK=Color.rgb(10,45,60),TEAL=Color.rgb(0,160,140),MINT=Color.rgb(235,250,245),GREY=Color.rgb(90,110,115),ORANGE=Color.rgb(255,110,60);
 SharedPreferences prefs; EditText input; List<String[]> lastFlags=null; String lastFinal="";
 GradientDrawable round(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
 TextView tv(String s,int z,int c,boolean b){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);if(b)t.setTypeface(null,Typeface.BOLD);return t;}
 void sp(LinearLayout l,int h){TextView s=new TextView(this);s.setHeight(h);l.addView(s);}
 LinearLayout screen(int page){
  LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(MINT);
  ScrollView sc=new ScrollView(this);LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(52,56,52,56);sc.addView(l);
  root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
  LinearLayout nav=new LinearLayout(this);nav.setBackgroundColor(Color.WHITE);nav.setPadding(8,14,8,14);
  String[] names={"🏠\nHome","🛡️\nPrivacy","🚩\nRed flags","🎉\nLooks safe"};
  for(int i=0;i<4;i++){final int p=i+1;Button b=new Button(this
