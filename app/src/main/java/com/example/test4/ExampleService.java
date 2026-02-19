package com.example.test4;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

public class ExampleService extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Thread thread = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                Log.d("MyThread", "Count: " + i);
            }

        });

        thread.start();

        return super.onStartCommand(intent, flags, startId);

    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
