package com.otter.security;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;
import java.net.*;
import java.util.*;
import java.util.regex.*;

public class MainActivity extends Activity {
 int DARK=Color.rgb(10,45,60),TEAL=Color.rgb(0,160,140),MINT=Color.rgb(235,250,245),GREY=Color.rgb(90,110,115),RED=Color.rgb(230,80,50);
 SharedPreferences prefs; EditText input;
 GradientDrawable round(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
 TextView tv(String s,int z,int c,boolean b){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);if(b)t.setTypeface(null,Typeface.BOLD);return t;}
 void sp(LinearLayout l,int h){TextView s=new TextView(this);s.setHeight(h);l.addView(s);}
 LinearLayout screen(){ScrollView sc=new ScrollView(this);sc.setBackgroundColor(MINT);LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(56,64,56,64);sc.addView(l);setContentView(sc);return l;}
 LinearLayout card(LinearLayout p,int bg){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(44,44,44,44);c.setBackground(round(bg
