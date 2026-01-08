package com.example.wzj01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class WebActivity_glide extends AppCompatActivity {
    Button button2;
    ImageView imageView1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web_glide);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button2=findViewById(R.id.webbutton2);

        imageView1=findViewById(R.id.imageView1);

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String imageUrl =
                        "https://news.hubu.edu.cn/__local/8/74/A7/EFD8E1BF04285825232CB524982_FE201659_4E9EC.jpg";

                Glide.with(WebActivity_glide.this)
                        .load(imageUrl)
                        .into(imageView1);
            }
        });
    }
}