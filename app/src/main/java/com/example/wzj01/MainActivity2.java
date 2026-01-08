package com.example.wzj01;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toast.makeText(getApplicationContext(), "创建",Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "创建");  //信息在LogCat控制台输出
    }
    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(getApplicationContext(), "启动", Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "启动");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(getApplicationContext(), "恢复", Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "恢复");
    }
    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(getApplicationContext(), "暂停", Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "暂停");
    }
    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(getApplicationContext(), "停止", Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "停止");
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(getApplicationContext(), "重启", Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "重启");
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(getApplicationContext(), "再见", Toast.LENGTH_SHORT).show();
        Log.i("wzj1", "再见");
    }
}