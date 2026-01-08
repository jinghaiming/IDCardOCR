package com.example.wzj01;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class WebMainActivity_OKHttp extends AppCompatActivity {
    WebView webView1;
    Button btnLoadWeb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web_main_okhttp);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        webView1 = findViewById(R.id.webView1);
        btnLoadWeb = findViewById(R.id.webbutton6);

        // WebView 基本配置
        WebSettings settings = webView1.getSettings();
        settings.setJavaScriptEnabled(true);

        btnLoadWeb.setOnClickListener(v -> {
            loadWebByOkHttp();
        });
    }

    private void loadWebByOkHttp() {
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url("https://www.baidu.com") // 可换成任何 https
                .build();

        // 异步请求
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.body() != null) {
                    String html = response.body().string();

                    runOnUiThread(() -> {
                        webView1.loadDataWithBaseURL(
                                "https://www.baidu.com",
                                html,
                                "text/html",
                                "utf-8",
                                null
                        );

                    });
                }
            }
        });
    }
}