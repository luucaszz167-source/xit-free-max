package com.skynet.ffmax.external;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Handler;
import android.os.Looper;

public class HackService extends Service {
    static { System.loadLibrary("ff_external"); }
    public native void setAimbot(boolean enable);
    public native void setEsp(boolean enable);
    public native void startHackLoop();
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.hasExtra("feature")) {
            String feature = intent.getStringExtra("feature");
            boolean enabled = intent.getBooleanExtra("enabled", false);
            if (feature.equals("aimbot")) setAimbot(enabled);
            if (feature.equals("esp")) setEsp(enabled);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(this::startHackLoop, 5000);
        }
        return START_STICKY;
    }
    @Override
    public IBinder onBind(Intent intent) { return null; }
}

