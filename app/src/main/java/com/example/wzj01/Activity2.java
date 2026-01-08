package com.example.wzj01;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity2 extends AppCompatActivity {

    TextView textView;
    Button button6;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent=getIntent();

        String string=intent.getStringExtra("name");

        textView=findViewById(R.id.textView9);
        button6=findViewById(R.id.button6);
        textView.setText(string);

        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        Log.d("wzj2","onCreate()2...");
        Toast.makeText(getApplicationContext(),"onCreate()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onStart(){
        super.onStart();
        Log.d("wzj2","onStart()2...");
        Toast.makeText(getApplicationContext(),"onStart()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onResume(){
        super.onResume();
        Log.d("wzj2","onResume()2...");
        Toast.makeText(getApplicationContext(),"onResume()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onStop(){
        super.onStop();
        Log.d("wzj2","onStop()2...");
        Toast.makeText(getApplicationContext(),"onStop()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onRestart(){
        super.onRestart();
        Log.d("wzj2","onRestart()2...");
        Toast.makeText(getApplicationContext(),"onRestart()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onPause(){
        super.onPause();
        Log.d("wzj2","onPause()2...");
        Toast.makeText(getApplicationContext(),"onPause()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("wzj2", "onDestroy()2...");
        Toast.makeText(getApplicationContext(), "onDestory()2...", Toast.LENGTH_LONG).show();
    }
}