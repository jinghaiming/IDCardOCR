package com.example.wzj01;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

public class WebMainActivity_stream extends AppCompatActivity {
    MediaPlayer mp1;
    Button button3;
    boolean isPrepared = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web_main_stream);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SurfaceView surfaceView = findViewById(R.id.surfaceView);
        button3 = findViewById(R.id.webbutton3);

        SurfaceHolder holder = surfaceView.getHolder();

        mp1 = new MediaPlayer();

        holder.addCallback(new SurfaceHolder.Callback() {
            @Override
            public void surfaceCreated(SurfaceHolder holder) {
                try {
                    Log.d("MP", "surfaceCreated");
                    mp1.setDisplay(holder);
                    mp1.setDataSource(
                            "https://media.w3.org/2010/05/sintel/trailer.mp4"
                    );
                    mp1.prepareAsync();   // 流媒体：必须异步
                } catch (IOException e) {
                    Log.e("MP", "setDataSource 或 prepareAsync 失败", e);
                }
            }

            @Override public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {}

            @Override public void surfaceDestroyed(SurfaceHolder holder) {// Surface 被销毁（如 Activity 退出、切到后台）
                if (mp1 != null) {
                    if (mp1.isPlaying()) {
                        mp1.stop();
                    }
                    mp1.release();
                    mp1 = null;
                }
            }
        });

        mp1.setOnPreparedListener(mp -> {
            Log.d("MP", "onPrepared 回调触发");
            isPrepared = true;
            button3.setText("原生方式播放"); // 初始状态
        });

        button3.setOnClickListener(v -> {
            if (!isPrepared || mp1 == null) {
                Log.d("MP", "还没准备好");
                return;
            }

            if (mp1.isPlaying()) {
                mp1.pause();
                button3.setText("原生方式播放");
            } else {
                mp1.start();
                button3.setText("原生方式暂停");
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 防止重复释放
        if (mp1 != null) {
            mp1.release();
            mp1 = null;
        }
    }
}