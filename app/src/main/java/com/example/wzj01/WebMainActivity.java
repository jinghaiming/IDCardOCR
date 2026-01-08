package com.example.wzj01;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WebMainActivity extends AppCompatActivity {
    WebView webView;
    Button button5;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        webView = findViewById(R.id.webView);
        button5 = findViewById(R.id.webbutton5);

        // 1️⃣ WebView 基本设置
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true); // 真实网页几乎都需要

        // 2️⃣ 防止跳浏览器（必须）
        webView.setWebViewClient(new WebViewClient());

        // 3️⃣ 点击按钮加载网页
        button5.setOnClickListener(v -> {
            webView.loadUrl("https://www.baidu.com");
        });
    }
}