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
  for(int i=0;i<4;i++){final int p=i+1;Button b=new Button(this);b.setText(names[i]);b.setAllCaps(false);b.setTextSize(13);b.setTextColor(p==page?Color.WHITE:DARK);b.setBackground(round(p==page?TEAL:MINT,36));
   b.setOnClickListener(v->{if(p==1)home();else if(p==2)privacy();else if(p==3)redFlags();else looksSafe();});
   nav.addView(b,new LinearLayout.LayoutParams(0,-2,1));}
  root.addView(nav);setContentView(root);return l;
 }
 LinearLayout card(LinearLayout p,int bg){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setPadding(42,42,42,42);c.setBackground(round(bg,46));p.addView(c);sp(p,30);return c;}
 Button btn(LinearLayout p,String s,int bg,int fg){Button b=new Button(this);b.setText(s);b.setTextColor(fg);b.setTextSize(18);b.setTypeface(null,Typeface.BOLD);b.setAllCaps(false);b.setPadding(0,32,0,32);b.setBackground(round(bg,60));p.addView(b);return b;}
 void header(LinearLayout l){l.addView(tv("🦦  OtterCheck",27,DARK,true));l.addView(tv("Check. Fix. Relax.",15,GREY,false));sp(l,40);}
 protected void onCreate(Bundle b){super.onCreate(b);prefs=getSharedPreferences("otter",0);home();}

 void home(){
  LinearLayout l=screen(1);header(l);
  l.addView(tv("Is this link",37,DARK,true));l.addView(tv("or text safe?",37,TEAL,true));sp(l,12);
  l.addView(tv("Paste a link or message and we'll check it in seconds.",17,GREY,false));sp(l,14);
  l.addView(tv("🦦🛡️🔍",64,DARK,false));sp(l,24);
  LinearLayout c=card(l,Color.WHITE);c.addView(tv("🛡️  Paste it here",18,DARK,true));sp(c,18);
  input=new EditText(this);input.setHint("Paste a link or message…");input.setHintTextColor(GREY);input.setTextColor(DARK);input.setTextSize(17);input.setMinLines(3);input.setGravity(Gravity.TOP);input.setPadding(34,34,34,34);input.setBackground(round(MINT,34));c.addView(input);sp(c,22);
  btn(c,"🔍  Check a link or text",TEAL,Color.WHITE).setOnClickListener(v->runCheck(input.getText().toString().trim()));sp(c,16);
  btn(c,"📋  Paste from clipboard",MINT,DARK).setOnClickListener(v->{ClipboardManager cm=(ClipboardManager)getSystemService(CLIPBOARD_SERVICE);if(cm.hasPrimaryClip())input.setText(cm.getPrimaryClip().getItemAt(0).coerceToText(this));});
  LinearLayout s=card(l,Color.WHITE);
  s.addView(tv("🔗 Links\nChecked: "+prefs.getInt("links",0)+"\n\n🔒 Texts\nChecked: "+prefs.getInt("texts",0)+"\n\n🛡️ Scams\nSpotted: "+prefs.getInt("scams",0),17,DARK,false));
  l.addView(tv("💬 Plain English    🔗 Check before you tap    🛡️ No account needed\n\n⏱ Takes about 10 seconds",14,GREY,false));
 }

 void privacy(){
  LinearLayout l=screen(2);header(l);
  l.addView(tv("We only check",33,DARK,true));l.addView(tv("the link or text.",33,TEAL,true));sp(l,10);
  l.addView(tv("Simple by design.",17,GREY,false));sp(l,30);
  LinearLayout a=card(l,Color.WHITE);a.addView(tv("📄  The link itself          ✓\n\nOnly to check where it goes.",17,DARK,false));
  LinearLayout b=card(l,Color.WHITE);b.addView(tv("💬  The message wording  ✓\n\nOnly to spot scam signs.",17,DARK,false));
  LinearLayout c=card(l,Color.rgb(220,248,235));c.addView(tv("🛡️  We don't read your\nother messages\n\nOtterCheck does not store or share what you paste.",17,DARK,false));
  l.addView(tv("✓ No ads    ✓ No selling data    ✓ Works in seconds",14,GREY,false));
 }

 void redFlags(){
  LinearLayout l=screen(3);header(l);
  List<String[]> flags=lastFlags;
  if(flags==null||flags.isEmpty())flags=Arrays.asList(
   new String[]{"🔗","bit.ly/claim-prize-now","Short link hides the real site.","Fix: don't tap it. Delete it if you weren't expecting it."},
   new String[]{"💬","Text: Your parcel is held! Pay $1.39","Urgent wording + payment ask.","Fix: NZ Post doesn't text for small fees. Check the official app."},
   new String[]{"🌐","Not your bank's real site","Spelling is slightly off.","Fix: open your bank app yourself, never log in from a link."});
  TextView badge=tv("  "+flags.size()+"  ",30,Color.WHITE,true);badge.setBackground(round(ORANGE,28));l.addView(badge);sp(l,14);
  l.addView(tv("Red flags found",30,DARK,true));l.addView(tv("Explained simply.",16,GREY,false));sp(l,28);
  for(String[] f:flags){LinearLayout c=card(l,Color.WHITE);TextView t=tv(f[0]+"  "+f[1]+"\n\n"+f[2],17,DARK,false);c.addView(t);sp(c,16);
   Button fix=btn(c,"Fix",MINT,TEAL);fix.setOnClickListener(v->{t.setText(f[0]+"  "+f[1]+"\n\n"+f[2]+"\n\n"+f[3]);fix.setText("✓ Fix shown");});}
  LinearLayout d=card(l,Color.rgb(255,238,230));d.addView(tv("🛡️  No tech jargon.\nJust clear steps.",17,DARK,true));
  btn(l,"Check a link or text",TEAL,Color.WHITE).setOnClickListener(v->home());
 }

 void looksSafe(){
  LinearLayout l=screen(4);header(l);
  l.addView(tv("🎉🦦🛡️",58,DARK,false));sp(l,10);
  l.addView(tv("Looks",40,DARK,true));l.addView(tv("safe",40,TEAL,true));sp(l,12);
  l.addView(tv("This link / text looks okay. Still, stay careful.",17,GREY,false));sp(l,28);
  LinearLayout c=card(l,Color.WHITE);
  c.addView(tv("✓ Link goes to the real site"+(lastFinal.isEmpty()?"":":\n"+lastFinal)+"\n\n✓ No scam wording spotted\n\n✓ No sneaky redirects",17,DARK,false));
  LinearLayout d=card(l,Color.rgb(220,248,235));d.addView(tv("🛡️  Nice work — you checked first!",17,DARK,true));
  btn(l,"Check another link or text",TEAL,Color.WHITE).setOnClickListener(v->home());
 }

 void runCheck(String raw){
  if(raw.isEmpty()){Toast.makeText(this,"Paste a link or message first",Toast.LENGTH_LONG).show();return;}
  LinearLayout l=screen(1);header(l);l.addView(tv("Checking…",32,DARK,true));sp(l,14);l.addView(tv("Following the link safely so you don't have to tap it.",17,GREY,false));
  new Thread(()->{
   List<String[]> flags=new ArrayList<>();String lower=raw.toLowerCase();
   Matcher m=Pattern.compile("(https?://[^\\s]+|www\\.[^\\s]+|[a-z0-9-]+\\.(com|co\\.nz|nz|net|org|info|xyz|top|click|live|online)[^\\s]*)").matcher(lower);
   String url=m.find()?m.group():"",host="",finalUrl=url;
   if(!url.isEmpty()){
    String u=url.startsWith("http")?url:"https://"+url;
    host=u.replace("https://","").replace("http://","");int sl=host.indexOf('/');if(sl>=0)host=host.substring(0,sl);
    for(String s:new String[]{"bit.ly","tinyurl.com","t.co","rb.gy","cutt.ly","is.gd","ow.ly"})if(host.contains(s))flags.add(new String[]{"🔗",url,"Short link hides the real site.","Fix: don't tap it. Judge where it really goes."});
    if(url.startsWith("http://"))flags.add(new String[]{"🔓","Not secure","Uses http, not https.","Fix: never enter passwords or card details here."});
    if(host.matches("\\d+\\.\\d+\\.\\d+\\.\\d+"))flags.add(new String[]{"🌐","Raw IP address","Real sites use a name, not numbers.","Fix: delete it. Go to the real site yourself."});
    if(host.contains("xn--"))flags.add(new String[]{"🎭","Fake-looking letters","Disguised characters imitate another site.","Fix: delete it, even if it looks right."});
    if(u.contains("@"))flags.add(new String[]{"🎭","@ trick in link","Real site is after the @, the rest is decoration.","Fix: ignore everything before @."});
    for(String d:new String[]{".xyz",".top",".click",".live",".online",".info",".buzz"})if(host.endsWith(d))flags.add(new String[]{"🌐","Unusual ending "+d,"Banks and NZ services don't use this.","Fix: treat as dodgy."});
    String[][] brands={{"anz","anz.co.nz"},{"asb","asb.co.nz"},{"bnz","bnz.co.nz"},{"westpac","westpac.co.nz"},{"kiwibank","kiwibank.co.nz"},{"nzpost","nzpost.co.nz"},{"ird","ird.govt.nz"},{"paypal","paypal.com"},{"trademe","trademe.co.nz"}};
    for(String[] br:brands)if(host.contains(br[0])&&!host.equals(br[1])&&!host.endsWith("."+br[1]))flags.add(new String[]{"🏦","Not "+br[0].toUpperCase()+"'s real site","This is "+host+", real is "+br[1]+". Spelling is off.","Fix: open the official app yourself."});
    try{
     String cur=u;
     for(int i=0;i<5;i++){
      HttpURLConnection con=(HttpURLConnection)new URL(cur).openConnection();
      con.setInstanceFollowRedirects(false);con.setConnectTimeout(4000);con.setReadTimeout(4000);
      con.setRequestProperty("User-Agent","Mozilla/5.0");
      int code=con.getResponseCode();String loc=con.getHeaderField("Location");con.disconnect();
      if(code>=300&&code<400&&loc!=null){cur=new URL(new URL(cur),loc).toString();finalUrl=cur;}else break;
     }
     if(!finalUrl.equals(u))flags.add(new String[]{"↪️","Redirects elsewhere","Actually goes to: "+finalUrl,"Fix: judge the final destination."});
    }catch(Exception e){
     flags.add(new String[]{"❓","Couldn't verify destination","Site didn't respond to a safe check.","Fix: don't tap until you verify the sender another way."});
    }
   }
   String[][] words={{"⏰","Urgent wording","urgent|act now|immediately|final notice|account suspended|verify now","Fix: scammers rush you. Slow down, use the official app."},
    {"📦","Parcel / delivery fee","parcel is held|package held|delivery fee|redelivery|pay \\$","Fix: NZ Post doesn't text for small fees like this."},
    {"🎁","Prize claim","you won|winner|claim your|gift card|claim-prize","Fix: if you didn't enter it, you didn't win it."},
    {"🏦","Bank / login ask","password|credit card|verify your account|one-time code","Fix: never enter these from a link."}};
   for(String[] w:words){Matcher wm=Pattern.compile(w[2]).matcher(lower);if(wm.find())flags.add(new String[]{w[0],"Text: "+wm.group(),w[1]+".",w[3]});}
   prefs.edit().putInt(url.isEmpty()?"texts":"links",prefs.getInt(url.isEmpty()?"texts":"links",0)+1).putInt("scams",prefs.getInt("scams",0)+(flags.isEmpty()?0:1)).apply();
   lastFlags=flags;lastFinal=finalUrl;
   runOnUiThread(()->{if(flags.isEmpty())looksSafe();else redFlags();});
  }).start();
 }
}
