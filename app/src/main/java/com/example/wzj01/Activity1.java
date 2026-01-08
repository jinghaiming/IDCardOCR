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

public class Activity1 extends AppCompatActivity {

    TextView textview;
    Button button4,button5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        textview=findViewById(R.id.textView8);
        button4=findViewById(R.id.button4);
        button5=findViewById(R.id.button5);

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Activity1.this,Activity2.class);

                intent.putExtra("name","hubu");

                startActivity(intent);
            }
        });

        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Activity1.this,Activity3.class);

                intent.putExtra("name","hubu1");

                startActivity(intent);
            }
        });

        Log.d("wzj2","onCreate()1...");
        Toast.makeText(getApplicationContext(),"onCreate()1...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onStart(){
        super.onStart();
        Log.d("wzj2","onStart()1...");
        Toast.makeText(getApplicationContext(),"onStart()1...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onResume(){
        super.onResume();
        Log.d("wzj2","onResume()1...");
        Toast.makeText(getApplicationContext(),"onResume()1...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onStop(){
        super.onStop();
        Log.d("wzj2","onStop()1...");
        Toast.makeText(getApplicationContext(),"onStop()1...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onRestart(){
        super.onRestart();
        Log.d("wzj2","onRestart()1...");
        Toast.makeText(getApplicationContext(),"onRestart()1...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onPause(){
        super.onPause();
        Log.d("wzj2","onPause()1...");
        Toast.makeText(getApplicationContext(),"onPause()1...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("wzj2", "onDestroy()1...");
        Toast.makeText(getApplicationContext(), "onDestory()1...", Toast.LENGTH_LONG).show();
    }
}