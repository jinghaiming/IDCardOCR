package com.example.wzj01;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

public class MyService1 extends Service {
    private static final String TAG = "Test_MyService1";
    MediaPlayer mp;
    public MyService1() {

    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        int song=intent.getIntExtra("song",R.raw.song1);
        Log.d(TAG, "普通服务：onStartCommand() 接收音乐");
        if (mp != null) {
            mp.stop();
            mp.release();
            mp = null;
        }
        mp=MediaPlayer.create(this,song);
        mp.start();
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "普通服务：onCreate() 服务创建");
    }

    @Override
    public void onDestroy() {
        if (mp != null) {
            mp.stop();
            mp.release();
        }
        super.onDestroy();
        Log.d(TAG, "普通服务：onDestroy() 服务销毁");
    }

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }
}