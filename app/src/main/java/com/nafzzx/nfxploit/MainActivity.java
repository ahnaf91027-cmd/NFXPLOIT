package com.nafzzx.nfxploit;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.webkit.*;
import android.widget.*;
import android.util.Patterns;

public class MainActivity extends Activity {

    WebView web;
    EditText url;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(15,15,15,15);
        root.setBackgroundColor(Color.rgb(15,15,20));

        TextView title = new TextView(this);
        title.setText("NFXPLOIT");
        title.setTextSize(28);
        title.setTextColor(Color.GREEN);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        url = new EditText(this);
        url.setSingleLine(true);
        url.setHint("Enter website URL");
        url.setTextColor(Color.WHITE);
        url.setHintTextColor(Color.GRAY);
        root.addView(url);

        Button execute = new Button(this);
        execute.setText("EXECUTE");
        root.addView(execute);

        Button reload = new Button(this);
        reload.setText("RELOAD");
        root.addView(reload);

        web = new WebView(this);

        WebSettings ws = web.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);

        web.setWebViewClient(new WebViewClient());

        root.addView(web,
            new LinearLayout.LayoutParams(-1,0,1));

        execute.setOnClickListener(v -> {
            String address = url.getText().toString().trim();

            if (!address.startsWith("https://") &&
                !address.startsWith("http://")) {
                address = "https://" + address;
            }

            if (!Patterns.WEB_URL.matcher(address).matches()) {
                Toast.makeText(this,"Invalid URL",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            web.loadUrl(address);
        });

        reload.setOnClickListener(v -> web.reload());

        setContentView(root);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
