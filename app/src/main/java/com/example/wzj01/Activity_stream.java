package com.example.wzj01;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

public class Activity_stream extends AppCompatActivity {
    ExoPlayer player;
    Button button4;
    boolean isPlaying = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stream);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        PlayerView playerView = findViewById(R.id.playerView);
        button4 = findViewById(R.id.webbutton4);

        // 1️⃣ 创建 ExoPlayer（第三方核心对象）
        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);

        // 2️⃣ 设置网络媒体资源
        MediaItem mediaItem = MediaItem.fromUri("https://media.w3.org/2010/05/sintel/trailer.mp4");
        player.setMediaItem(mediaItem);
        player.prepare(); // Media3 内部异步处理

        // 3️⃣ 单按钮控制播放 / 暂停
        button4.setOnClickListener(v -> {
            if (isPlaying) {
                player.pause();
                button4.setText("第三方方式播放");
            } else {
                player.play();
                button4.setText("第三方方式暂停");
            }
            isPlaying = !isPlaying;
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
        }
    }
}