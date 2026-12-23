package com.otter.security;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    int DARK = Color.rgb(10, 45, 60);
    int TEAL = Color.rgb(0, 160, 140);
    int MINT = Color.rgb(235, 250, 245);
    int GREY = Color.rgb(90, 110, 115);

    GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }
    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }
    void space(LinearLayout l, int h) {
        TextView s = new TextView(this); s.setHeight(h); l.addView(s);
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(MINT);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(56, 64, 56, 64);
        scroll.addView(layout);

        layout.addView(text("🦦  OtterCheck", 30, DARK, true));
        layout.addView(text("Check. Fix. Relax.", 15, GREY, false));
        space(layout, 50);
        layout.addView(text("Is this link", 38, DARK, true));
        layout.addView(text("or text safe?", 38, TEAL, true));
        space(layout, 16);
        layout.addView(text("Paste a link or message and we'll check it in seconds.", 17, GREY, false));
        space(layout, 36);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(44, 44, 44, 44);
        card.setBackground(round(Color.WHITE, 48));
        layout.addView(card);

        card.addView(text("🛡️  Paste it here", 18, DARK, true));
        space(card, 20);
        EditText input = new EditText(this);
        input.setHint("Paste a link or message…");
        input.setHintTextColor(GREY);
        input.setTextColor(DARK);
        input.setTextSize(17);
        input.setMinLines(4);
        input.setGravity(Gravity.TOP);
        input.setPadding(36, 36, 36, 36);
        input.setBackground(round(MINT, 36));
        card.addView(input);
        space(card, 28);

        Button check = new Button(this);
        check.setText("🔍  Check a link or text");
        check.setTextColor(Color.WHITE);
        check.setTextSize(18);
        check.setTypeface(null, Typeface.BOLD);
        check.setAllCaps(false);
        check.setPadding(0, 36, 0, 36);
        check.setBackground(round(TEAL, 60));
        card.addView(check);

        space(layout, 36);
        LinearLayout resultCard = new LinearLayout(this);
        resultCard.setOrientation(LinearLayout.VERTICAL);
        resultCard.setPadding(44, 44, 44, 44);
        resultCard.setBackground(round(Color.WHITE, 48));
        TextView result = text("We only check the link or text.\n\n✓ The link itself\n✓ The message wording\n\nWe don't read your other messages.", 17, DARK, false);
        resultCard.addView(result);
        layout.addView(resultCard);

        space(layout, 36);
        layout.addView(text("✓ Plain English    ✓ Check before you tap    ✓ No account needed", 14, GREY, false));
        space(layout, 16);
        layout.addView(text("⏱ Takes about 10 seconds", 14, GREY, false));

        check.setOnClickListener(v -> {
            String raw = input.getText().toString().trim();
            if (raw.isEmpty()) { result.setText("Paste a link or message first."); return; }
            String lower = raw.toLowerCase();
            StringBuilder flags = new StringBuilder(); int score = 0;
            String[] shorteners = {"bit.ly","tinyurl","t.co/","goo.gl","rb.gy","cutt.ly"};
            for (String s : shorteners) if (lower.contains(s)) { score++; flags.append("🔗 Short link hides the real site\n\n"); }
            String[] urgent = {"urgent","act now","immediately","account suspended","verify now","final notice","parcel is held","payment required","pay £","pay $"};
            for (String s : urgent) if (lower.contains(s)) { score++; flags.append("⏰ Urgent wording: \"").append(s).append("\"\n\n"); }
            String[] prize = {"you won","winner","free prize","claim your","gift card","claim-prize"};
            for (String s : prize) if (lower.contains(s)) { score++; flags.append("🎁 Prize / too good to be true\n\n"); }
            String[] money = {"bank","password","credit card","login","sign in"};
            for (String s : money) if (lower.contains(s)) { score++; flags.append("🏦 Mentions bank / login details\n\n"); }
            if (lower.contains("http://")) { score++; flags.append("🔓 Not a secure https link\n\n"); }
            if (lower.matches(".*\\d+\\.\\d+\\.\\d+\\.\\d+.*")) { score++; flags.append("🌐 Raw IP address, not a real site name\n\n"); }

            if (score == 0) {
                resultCard.setBackground(round(Color.rgb(220, 248, 235), 48));
                result.setTextColor(DARK);
                result.setText("🎉 Looks safe\n\nThis link / text looks okay. Still, stay careful.\n\n✓ No urgent wording spotted\n✓ No sneaky short link\n✓ No prize or bank red flags\n\nNice work — you checked first!");
            } else {
                resultCard.setBackground(round(Color.rgb(255, 238, 230), 48));
                result.setTextColor(DARK);
                result.setText("⚠️ " + score + " red flag" + (score > 1 ? "s" : "") + " found\nExplained simply.\n\n" + flags + "Don't tap it. Go to the real app or website yourself instead.\n\nNo tech jargon. Just clear steps.");
            }
        });

        setContentView(scroll);
    }
}
