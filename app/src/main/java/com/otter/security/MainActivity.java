package com.otter.security;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 48, 48, 48);
        layout.setBackgroundColor(Color.WHITE);
        scroll.addView(layout);

        TextView title = new TextView(this);
        title.setText("🦦 OtterCheck");
        title.setTextSize(32);
        title.setTextColor(Color.rgb(13, 60, 70));
        layout.addView(title);

        TextView sub = new TextView(this);
        sub.setText("Check. Fix. Relax.\n\nIs this link or text safe?");
        sub.setTextSize(20);
        layout.addView(sub);

        EditText input = new EditText(this);
        input.setHint("Paste a link or message here");
        input.setMinLines(4);
        layout.addView(input);

        Button check = new Button(this);
        check.setText("Check a link or text");
        layout.addView(check);

        TextView result = new TextView(this);
        result.setTextSize(18);
        result.setPadding(0, 40, 0, 0);
        layout.addView(result);

        check.setOnClickListener(v -> {
            String text = input.getText().toString().trim();
            if (text.isEmpty()) {
                result.setText("Paste something first.");
                return;
            }
            String lower = text.toLowerCase();
            StringBuilder flags = new StringBuilder();
            int score = 0;

            String[] shorteners = {"bit.ly", "tinyurl", "t.co/", "goo.gl", "rb.gy", "cutt.ly"};
            for (String s : shorteners) if (lower.contains(s)) { score++; flags.append("• Short link hides the real site\n"); }

            String[] urgent = {"urgent", "act now", "immediately", "account suspended", "verify now", "final notice", "parcel is held", "payment required"};
            for (String s : urgent) if (lower.contains(s)) { score++; flags.append("• Urgent / pressure wording: \"").append(s).append("\"\n"); }

            String[] prize = {"you won", "winner", "free prize", "claim your", "gift card"};
            for (String s : prize) if (lower.contains(s)) { score++; flags.append("• Prize / too-good-to-be-true wording\n"); }

            String[] money = {"bank", "password", "pin", "credit card", "login", "sign in"};
            for (String s : money) if (lower.contains(s)) { score++; flags.append("• Asks about bank / login details\n"); }

            if (lower.contains("http://")) { score++; flags.append("• Link is http, not secure https\n"); }
            if (lower.matches(".*\\d+\\.\\d+\\.\\d+\\.\\d+.*")) { score++; flags.append("• Link uses a raw IP address, not a real site name\n"); }

            if (score == 0) {
                result.setTextColor(Color.rgb(0, 130, 90));
                result.setText("✅ Looks safe\n\n• No urgent wording spotted\n• No sneaky short link\n• No prize / bank red flags\n\nStill careful: only tap if you were expecting it.");
            } else {
                result.setTextColor(Color.rgb(200, 60, 40));
                result.setText("⚠️ " + score + " red flag" + (score > 1 ? "s" : "") + " found\n\n" + flags + "\nDon't tap it. Go to the real app / website yourself instead.");
            }
        });

        TextView note = new TextView(this);
        note.setText("\nWe only check the link or text you paste. No account needed.");
        layout.addView(note);

        setContentView(scroll);
    }
}
