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
 LinearLayout card(LinearLayout p,int bg){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(44,44,44,44);c.setBackground(round(bg,48));p.addView(c);sp(p,32);return c;}
 Button btn(LinearLayout p,String s,int bg,int fg){Button b=new Button(this);b.setText(s);b.setTextColor(fg);b.setTextSize(18);b.setTypeface(null,Typeface.BOLD);b.setAllCaps(false);b.setPadding(0,34,0,34);b.setBackground(round(bg,60));p.addView(b);return b;}
 void header(LinearLayout l){l.addView(tv("🦦  OtterCheck",28,DARK,true));l.addView(tv("Check. Fix. Relax.",15,GREY,false));sp(l,44);}

 protected void onCreate(Bundle b){super.onCreate(b);prefs=getSharedPreferences("otter",0);home(getIntent());}
 protected void onNewIntent(Intent i){super.onNewIntent(i);home(i);}

 void home(Intent intent){
  LinearLayout l=screen();header(l);
  l.addView(tv("Is this link",38,DARK,true));l.addView(tv("or text safe?",38,TEAL,true));sp(l,14);
  l.addView(tv("Paste a link or message and we'll check it in seconds.",17,GREY,false));sp(l,32);
  LinearLayout c=card(l,Color.WHITE);
  c.addView(tv("🛡️  Paste it here",18,DARK,true));sp(c,20);
  input=new EditText(this);input.setHint("Paste a link or message…");input.setHintTextColor(GREY);input.setTextColor(DARK);input.setTextSize(17);input.setMinLines(4);input.setGravity(Gravity.TOP);input.setPadding(36,36,36,36);input.setBackground(round(MINT,36));c.addView(input);sp(c,24);
  if(intent!=null&&Intent.ACTION_SEND.equals(intent.getAction())){String t=intent.getStringExtra(Intent.EXTRA_TEXT);if(t!=null)input.setText(t);}
  Button check=btn(c,"🔍  Check a link or text",TEAL,Color.WHITE);sp(c,18);
  Button paste=btn(c,"📋  Paste from clipboard",MINT,DARK);
  paste.setOnClickListener(v->{ClipboardManager cm=(ClipboardManager)getSystemService(CLIPBOARD_SERVICE);if(cm.hasPrimaryClip())input.setText(cm.getPrimaryClip().getItemAt(0).coerceToText(this));});
  check.setOnClickListener(v->runCheck(input.getText().toString().trim()));
  LinearLayout stats=card(l,Color.WHITE);
  stats.addView(tv("🔗 Links checked: "+prefs.getInt("links",0)+"\n\n🔒 Texts checked: "+prefs.getInt("texts",0)+"\n\n🛡️ Scams spotted: "+prefs.getInt("scams",0),17,DARK,false));
  Button priv=btn(l,"We only check the link or text  ›",Color.WHITE,DARK);sp(l,20);
  l.addView(tv("✓ Plain English    ✓ Check before you tap    ✓ No account needed\n\n⏱ Takes about 10 seconds",14,GREY,false));
  priv.setOnClickListener(v->privacy());
 }

 void privacy(){
  LinearLayout l=screen();header(l);
  l.addView(tv("We only check",34,DARK,true));l.addView(tv("the link or text.",34,TEAL,true));sp(l,12);
  l.addView(tv("Simple by design.",17,GREY,false));sp(l,32);
  LinearLayout a=card(l,Color.WHITE);a.addView(tv("📄  The link itself  ✓\n\nOnly to check where it goes.",17,DARK,false));
  LinearLayout b=card(l,Color.WHITE);b.addView(tv("💬  The message wording  ✓\n\nOnly to spot scam signs.",17,DARK,false));
  LinearLayout c=card(l,Color.rgb(220,248,235));c.addView(tv("🛡️  We don't read your other messages\n\nOtterCheck does not store or share what you paste.",17,DARK,false));
  l.addView(tv("✓ No ads    ✓ No selling data    ✓ Works in seconds",14,GREY,false));sp(l,32);
  btn(l,"‹  Back to check",TEAL,Color.WHITE).setOnClickListener(v->home(null));
 }

 static class Flag{String icon,title,detail,fix;Flag(String i,String t,String d,String f){icon=i;title=t;detail=d;fix=f;}}

 void runCheck(String raw){
  if(raw.isEmpty()){Toast.makeText(this,"Paste a link or message first",Toast.LENGTH_LONG).show();return;}
  LinearLayout l=screen();header(l);l.addView(tv("Checking…",32,DARK,true));sp(l,16);l.addView(tv("Following the link safely so you don't have to tap it.",17,GREY,false));
  new Thread(()->{
   List<Flag> flags=new ArrayList<>();String lower=raw.toLowerCase();
   Matcher m=Pattern.compile("(https?://[^\\s]+|www\\.[^\\s]+|[a-z0-9-]+\\.(com|co\\.nz|nz|net|org|info|xyz|top|click|live|online)[^\\s]*)").matcher(lower);
   String url=m.find()?m.group():"";boolean isLink=!url.isEmpty();
   String host="",finalUrl=url;
   if(isLink){
    String u=url.startsWith("http")?url:"https://"+url;
    try{host=new URI(u).getHost();if(host==null)host="";}catch(Exception e){}
    String[] shorteners={"bit.ly","tinyurl.com","t.co","goo.gl","rb.gy","cutt.ly","shorturl","is.gd","ow.ly"};
    for(String s:shorteners)if(host.contains(s))flags.add(new Flag("🔗",url,"Short link hides the real site.","Fix: don't tap it. We tried to reveal where it goes below. If you weren't expecting it, delete it."));
    if(url.startsWith("http://"))flags.add(new Flag("🔓","Not secure","Link uses http, not https.","Fix: never enter passwords or card details on an http site."));
    if(host.matches("\\d+\\.\\d+\\.\\d+\\.\\d+"))flags.add(new Flag("🌐","Raw IP address","Real sites use a name, not numbers like this.","Fix: delete it. Go to the real site yourself."));
    if(host.contains("xn--"))flags.add(new Flag("🎭","Fake-looking letters","This domain uses disguised characters to imitate another site.","Fix: delete it, even if it looks right on screen."));
    if(u.contains("@"))flags.add(new Flag("🎭","@ trick in link","Everything before @ is fake decoration. The real site is after it.","Fix: ignore the part before @. That's the trick."));
    if(host.split("\\.").length>3)flags.add(new Flag("🌐","Too many subdomains","Scammers hide the real domain at the end: "+host,"Fix: read the domain right-to-left. Only the last part before .com/.nz counts."));
    String[] dodgy={".xyz",".top",".click",".live",".online",".info",".buzz",".icu"};
    for(String d:dodgy)if(host.endsWith(d))flags.add(new Flag("🌐","Unusual ending "+d,"Banks and NZ services don't use this ending.","Fix: treat as dodgy unless you know the sender well."));
    String[][] brands={{"anz","anz.co.nz"},{"asb","asb.co.nz"},{"bnz","bnz.co.nz"},{"westpac","westpac.co.nz"},{"kiwibank","kiwibank.co.nz"},{"nzpost","nzpost.co.nz"},{"ird","ird.govt.nz"},{"【entity-paypal¦canonical_name=paypal】","【entity-paypal¦canonical_name=paypal】.com"},{"【entity-netflix¦canonical_name=netflix】","【entity-netflix¦canonical_name=netflix】.com"},{"【entity-apple¦canonical_name=apple】","【entity-apple¦canonical_name=apple】.com"},{"【entity-microsoft¦canonical_name=microsoft】","【entity-microsoft¦canonical_name=microsoft】.com"},{"trademe","trademe.co.nz"}};
    for(String[] br:brands)if(host.contains(br[0])&&!host.equals(br[1])&&!host.endsWith("."+br[1]))
      flags.add(new Flag("🏦","Not "+br[0].toUpperCase()+"'s real site","This is "+host+" — the real one is "+br[1]+". Spelling is off.","Fix: open the official app yourself. Never log in from this link."));
    // reveal redirects
    try{String cur=u;for(int i=0;i<5;i++){HttpURLConnection con=(HttpURLConnection)new URL(cur).openConnection();con.setInstanceFollowRedirects(false);con.setConnectTimeout(4000);con.setReadTimeout(4000);con.setRequestProperty("User-Agent","Mozilla/5.0");int code=con.getResponseCode();String loc=con.getHeaderField("Location");con.disconnect();if(code>=300&&code<400&&loc!=null){cur=new URL(new URL(cur),loc).toString();finalUrl=cur;}else break;}
     if(!finalUrl.equals(u)&&!finalUrl.equals(url))flags.add(new Flag("↪️","Link redirects elsewhere","It actually goes to: "+finalUrl,"Fix: judge the final destination, not the link you were sent."));
    }catch(Exception e){flags.add(new Flag("❓","Couldn't verify destination","The site didn't respond when we checked safely.","Fix: that alone is a warning. Don't tap it until you verify the sender another way."));}
   }
   String[][] words={
    {"⏰","Urgent wording","urgent|act now|immediately|final notice|account suspended|verify now|expires today|within 24 hours","Fix: scammers rush you so you don't think. Slow down and check via the official app."},
    {"📦","Parcel / delivery fee","parcel is held|package held|delivery fee|redelivery|customs fee|pay £|pay \\$1|pay \\$2|pay \\$3","Fix: NZ Post doesn't text for small redelivery fees like this. Check tracking in the official app."},
    {"🎁","Prize / too good to be true","you won|winner|free prize|claim your|gift card|claim-prize|congratulations you","Fix: if you didn't enter it, you didn't win it. Delete."},
    {"🏦","Bank / login ask","password|credit card|login details|verify your account|confirm your identity|one-time code|otp","Fix: never enter these from a link. Open your bank app yourself."},
    {"💸","Payment pressure","payment required|pay now|outstanding balance|invoice overdue|refund pending|tax refund","Fix: check the official account yourself. Don't pay from a text link."}};
   for(String[] w:words){Matcher wm=Pattern.compile(w[2]).matcher(lower);if(wm.find())flags.add(new Flag(w[0],"Text: \""+wm.group()+"\"",w[1]+" + payment / action ask.",""+w[3]));}
   prefs.edit().putInt(isLink?"links":"texts",prefs.getInt(isLink?"links":"texts",0)+1).putInt("scams",prefs.getInt("scams",0)+(flags.isEmpty()?0:1)).apply();
   String fu=finalUrl;runOnUiThread(()->result(raw,fu,flags));
  }).start();
 }

 void result(String raw,String finalUrl,List<Flag> flags){
  LinearLayout l=screen();header(l);
  if(flags.isEmpty()){
   l.addView(tv("🎉",54,DARK,false));l.addView(tv("Looks safe",40,TEAL,true));sp(l,14);
   l.addView(tv("This link / text looks okay. Still, stay careful.",17,GREY,false));sp(l,28);
   LinearLayout c=card(l,Color.WHITE);
   c.addView(tv("✓ Link goes to: "+(finalUrl.isEmpty()?"no link found":finalUrl)+"\n\n✓ No scam wording spotted\n\n✓ No sneaky redirects\n\n✓ No lookalike bank / NZ site",17,DARK,false));
   LinearLayout d=card(l,Color.rgb(220,248,235));d.addView(tv("🛡️  Nice work — you checked first!",17,DARK,true));
  }else{
   l.addView(tv(flags.size()+"  Red flags found",32,RED,true));sp(l,8);
   l.addView(tv("Explained simply.",17,GREY,false));sp(l,28);
   for(Flag f:flags){
    LinearLayout c=card(l,Color.WHITE);
    TextView t=tv(f.icon+"  "+f.title+"\n\n"+f.detail,17,DARK,false);c.addView(t);sp(c,18);
    Button fix=btn(c,"Fix",MINT,TEAL);
    fix.setOnClickListener(v->{t.setText(f.icon+"  "+f.title+"\n\n"+f.detail+"\n\n"+f.fix);fix.setText("✓ Fix shown");});
   }
   LinearLayout d=card(l,Color.rgb(255,238,230));d.addView(tv("🛡️  No tech jargon. Just clear steps.\n\nDon't tap it. Go to the real app or website yourself instead.",17,DARK,false));
  }
  btn(l,"Check another link or text",TEAL,Color.WHITE).setOnClickListener(v->home(null));
 }
}
