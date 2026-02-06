package com.applovin.impl;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.applovin.impl.sdk.k;
import com.facebook.HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3409eyd3OXAZgV;

public class b0 {
    private final SensorManager a = ((SensorManager) k.o().getSystemService("sensor"));

    /* renamed from: b  reason: collision with root package name */
    private Handler f3275b;
    private final boolean c;

    public b0(k kVar) {
        boolean booleanValue = ((Boolean) kVar.a(l4.Y)).booleanValue();
        this.c = booleanValue;
        if (booleanValue) {
            HandlerThread handlerThread = new HandlerThread("AppLovinSdk:background_sensor_manager");
            handlerThread.start();
            this.f3275b = new Handler(handlerThread.getLooper());
        }
    }

    public Sensor a(int i) {
        return this.a.getDefaultSensor(i);
    }

    public void b(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (this.c) {
            this.f3275b.post(new C3409eyd3OXAZgV(this, sensorEventListener, sensor, i));
        } else {
            this.a.registerListener(sensorEventListener, sensor, i);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        this.a.registerListener(sensorEventListener, sensor, i, this.f3275b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(SensorEventListener sensorEventListener) {
        this.a.unregisterListener(sensorEventListener);
    }

    public void b(SensorEventListener sensorEventListener) {
        if (this.c) {
            this.f3275b.post(new HISPj7KHQ7(29, this, sensorEventListener));
        } else {
            this.a.unregisterListener(sensorEventListener);
        }
    }
}
