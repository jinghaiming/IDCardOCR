package com.example.wzj01;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ServiceActivity1027 extends AppCompatActivity {
    Button button1,button2,button3,button4;
    BroadcastReceiver receiver;
    int[] songs={R.raw.song1,R.raw.song2};
    TextView textView1,textView2;
    MyService2.MyBinder binder;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service1027);

        button1=findViewById(R.id.mbutton1);
        button2=findViewById(R.id.mbutton2);
        button3=findViewById(R.id.mbutton3);
        button4=findViewById(R.id.mbutton4);

        textView1=findViewById(R.id.servicetv);
        textView2=findViewById(R.id.servicetv1);

        ActivityCompat.requestPermissions(this,new String[]{"android.permission.RECEIVE_SMS"},100);

        receiver=new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                Intent intent1=new Intent(context,MyService1.class);
                context.startService(intent1);
            }
        };

        IntentFilter filter=new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
        registerReceiver(receiver,filter);

        Intent intent1=new Intent(this,MyService1.class);
        Intent intent2=new Intent(this, MyService2.class);

        textView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                intent1.putExtra("song",songs[0]);
            }
        });

        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                intent1.putExtra("song",songs[1]);
            }
        });

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startService(intent1);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopService(intent1);
            }
        });

        ServiceConnection connection=new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName name, IBinder service) {
                binder=(MyService2.MyBinder) service;
                binder.myplayer();
            }

            @Override
            public void onServiceDisconnected(ComponentName name) {
                binder=null;
            }
        };

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bindService(intent2,connection,BIND_AUTO_CREATE);
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                unbindService(connection);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == 100 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // 权限拿到了
        }
    }
}