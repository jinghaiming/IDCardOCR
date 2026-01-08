package com.example.wzj01;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

public class MyService2 extends Service {
    private static final String TAG = "Test_MyService2";
    MediaPlayer mp;
    public MyService2() {

    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "绑定服务：onCreate()，依赖Activity");
    }

    @Override
    public void onDestroy() {
        if (mp != null) {
            mp.stop();
            mp.release();
            mp = null;
        }
        super.onDestroy();
        Log.d(TAG, "绑定服务：onDestroy()");
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        return (IBinder) new MyBinder();
    }

    public class MyBinder extends Binder {
        public void myplayer(){
            if (mp == null) {
                mp = MediaPlayer.create(getApplicationContext(), R.raw.song1);
            }
            mp.start();
        }
    }
    @Override
    public boolean onUnbind(Intent intent) {
        Log.d(TAG, "绑定服务：onUnbind()，关联Activity");
        return super.onUnbind(intent);
    }
}