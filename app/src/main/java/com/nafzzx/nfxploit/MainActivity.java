package com.nafzzx.nfxploit;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.view.Gravity;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {

    WebView webView;
    EditText urlInput;
    EditText consoleInput;

    int dp(int value) {
        return (int) (value * getResources()
            .getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(12), dp(12), dp(12), dp(12));
        root.setBackgroundColor(Color.rgb(15, 15, 25));

        TextView title = new TextView(this);
        title.setText("NFXPLOIT");
        title.setTextSize(25);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(8), 0, dp(15));
        root.addView(title);

        urlInput = new EditText(this);
        urlInput.setSingleLine(true);
        urlInput.setHint("https://example.com");
        urlInput.setHintTextColor(Color.GRAY);
        urlInput.setTextColor(Color.WHITE);
        urlInput.setInputType(
            InputType.TYPE_TEXT_VARIATION_URI
        );
        root.addView(urlInput);

        Button openButton = new Button(this);
        openButton.setText("OPEN WEBSITE");
        root.addView(openButton);

        webView = new WebView(this);
        webView.setBackgroundColor(Color.WHITE);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        root.addView(webView,
            new LinearLayout.LayoutParams(
                -1, 0, 1
            )
        );

        TextView consoleTitle = new TextView(this);
        consoleTitle.setText("JAVASCRIPT CONSOLE");
        consoleTitle.setTextColor(Color.WHITE);
        consoleTitle.setTextSize(16);
        consoleTitle.setPadding(0, dp(12), 0, dp(5));
        root.addView(consoleTitle);

        consoleInput = new EditText(this);
        consoleInput.setGravity(Gravity.TOP);
        consoleInput.setMinLines(4);
        consoleInput.setMaxLines(7);
        consoleInput.setTextColor(Color.WHITE);
        consoleInput.setHintTextColor(Color.GRAY);
        consoleInput.setHint("Masukkan JavaScript di sini...");
        consoleInput.setInputType(
            InputType.TYPE_CLASS_TEXT |
            InputType.TYPE_TEXT_FLAG_MULTI_LINE |
            InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
        );

        root.addView(consoleInput);

        LinearLayout buttons = new LinearLayout(this);
        buttons.setOrientation(LinearLayout.HORIZONTAL);

        Button executeButton = new Button(this);
        executeButton.setText("EXECUTE");

        Button clearButton = new Button(this);
        clearButton.setText("CLEAR");

        buttons.addView(executeButton,
            new LinearLayout.LayoutParams(0, -2, 1)
        );

        buttons.addView(clearButton,
            new LinearLayout.LayoutParams(0, -2, 1)
        );

        root.addView(buttons);

        setContentView(root);

        openButton.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();

            if (url.isEmpty()) {
                Toast.makeText(this,
                    "Masukkan URL terlebih dahulu",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            if (!url.startsWith("http://") &&
                !url.startsWith("https://")) {
                url = "https://" + url;
            }

            webView.loadUrl(url);
        });

        executeButton.setOnClickListener(v -> {
            String js = consoleInput.getText().toString();

            if (js.trim().isEmpty()) {
                Toast.makeText(this,
                    "Console masih kosong",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            webView.evaluateJavascript(js, result -> {
                Toast.makeText(this,
                    "JavaScript selesai dieksekusi",
                    Toast.LENGTH_SHORT).show();
            });
        });

        clearButton.setOnClickListener(v -> {
            consoleInput.setText("");
        });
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
