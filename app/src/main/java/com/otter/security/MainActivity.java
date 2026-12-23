package com.otter.security;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText ipInput;
    private WebView webView;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("Otter Security");
        title.setTextSize(28);
        layout.addView(title);

        status = new TextView(this);
        status.setText("Enter your camera / NVR IP address");
        status.setTextSize(16);
        layout.addView(status);

        ipInput = new EditText(this);
        ipInput.setHint("e.g. 192.168.1.100");
        ipInput.setSingleLine(true);
        layout.addView(ipInput);

        Button openBtn = new Button(this);
        openBtn.setText("Open Camera");
        layout.addView(openBtn);

        Button reloadBtn = new Button(this);
        reloadBtn.setText("Reload");
        layout.addView(reloadBtn);

        webView = new WebView(this);
        webView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        layout.addView(webView);

        openBtn.setOnClickListener(v -> {
            String ip = ipInput.getText().toString().trim();
            if (ip.isEmpty()) {
                Toast.makeText(this, "Enter an IP first", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!ip.startsWith("http")) {
                ip = "http://" + ip;
            }
            status.setText("Opening " + ip);
            webView.loadUrl(ip);
        });

        reloadBtn.setOnClickListener(v -> webView.reload());

        setContentView(layout);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
