package com.example.wzj01;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;

import cn.hutool.bloomfilter.bitMap.BitMap;

public class WebActivity extends AppCompatActivity {
    Button button1;
    ImageView imageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1=findViewById(R.id.webbutton1);

        imageView=findViewById(R.id.imageView);

        Context context=this;

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        String str="https://news.hubu.edu.cn/__local/8/74/A7/EFD8E1BF04285825232CB524982_FE201659_4E9EC.jpg";
                        Bitmap bitmap=downloadImage(str);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Drawable oldDrawable=imageView.getDrawable();
                                if (oldDrawable instanceof BitmapDrawable){
                                    Bitmap oldBitmap=((BitmapDrawable) oldDrawable).getBitmap();
                                    if (oldBitmap != null && !oldBitmap.isRecycled()){
                                        oldBitmap.recycle();//回收旧Bitmap
                                    }
                                }
                                BitmapDrawable drawable=new BitmapDrawable(getResources(),bitmap);
                                imageView.setImageDrawable(drawable);
                            }
                        });
                    }
                }).start();
            }
        });
    }

    private Bitmap downloadImage(String path){
        try {
            URL url=new URL(path);
            HttpURLConnection connection=(HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream inputStream=connection.getInputStream();
            Bitmap bitmap=BitmapFactory.decodeStream(inputStream);
            inputStream.close();
            connection.disconnect();
            return bitmap;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}