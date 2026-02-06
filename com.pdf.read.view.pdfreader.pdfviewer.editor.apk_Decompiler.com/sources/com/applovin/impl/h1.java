package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.k;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class h1 implements SensorEventListener, AppLovinBroadcastManager.Receiver {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f3315b;
    private final Sensor c;
    private final a d;
    private float e;

    public interface a {
        void a();

        void b();
    }

    public h1(k kVar, a aVar) {
        this.a = kVar;
        b0 b0Var = new b0(kVar);
        this.f3315b = b0Var;
        this.c = b0Var.a(1);
        this.d = aVar;
    }

    public void a() {
        if (!Boolean.parseBoolean(this.a.n0().getExtraParameters().get("disable_sensor_data_collection"))) {
            this.f3315b.b(this);
            this.f3315b.b(this, this.c, (int) TimeUnit.MILLISECONDS.toMicros(50));
            AppLovinBroadcastManager.unregisterReceiver(this);
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
        }
    }

    public void b() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f3315b.b(this);
    }

    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f3315b.b(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            a();
        }
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float max = Math.max(Math.min(sensorEvent.values[2] / 9.81f, 1.0f), -1.0f);
            float f = this.e;
            float f2 = (max * 0.5f) + (f * 0.5f);
            this.e = f2;
            if (f < 0.8f && f2 > 0.8f) {
                this.d.a();
            } else if (f > -0.8f && f2 < -0.8f) {
                this.d.b();
            }
        }
    }
}
