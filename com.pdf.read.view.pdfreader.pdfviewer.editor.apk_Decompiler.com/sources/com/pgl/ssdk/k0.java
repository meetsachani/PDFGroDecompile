package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.concurrent.atomic.AtomicReference;

public class k0 implements SensorEventListener {
    private static final float[] a = {999999.0f, 999999.0f, 999999.0f};

    /* renamed from: b  reason: collision with root package name */
    public static boolean f6832b = true;
    private static volatile k0 c;
    private Sensor d = null;
    private Sensor e = null;
    private Sensor f = null;
    private volatile boolean g = false;
    private volatile boolean h = false;
    private final Context i;
    private AtomicReference<a> j = new AtomicReference<>();
    private long k = 999999;

    public static class a {
        public long a;

        /* renamed from: b  reason: collision with root package name */
        public float[] f6833b = null;
        public float[] c = null;
        public float[] d = null;

        public a(long j) {
            this.a = j;
        }
    }

    private k0(Context context) {
        this.i = context;
    }

    public static k0 a(Context context) {
        if (c == null) {
            synchronized (k0.class) {
                try {
                    if (c == null) {
                        c = new k0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f6832b) {
            c.c();
        }
        return c;
    }

    private void c() {
        if (!this.h) {
            try {
                SensorManager sensorManager = (SensorManager) this.i.getApplicationContext().getSystemService("sensor");
                if (sensorManager != null) {
                    this.d = sensorManager.getDefaultSensor(1);
                    this.e = sensorManager.getDefaultSensor(2);
                    this.f = sensorManager.getDefaultSensor(4);
                }
            } catch (Exception unused) {
            }
            this.h = true;
        }
    }

    private void e() {
        this.k = -1;
        this.g = false;
        try {
            SensorManager sensorManager = (SensorManager) this.i.getApplicationContext().getSystemService("sensor");
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception unused) {
        }
    }

    public Object[] b() {
        Object[] objArr = new Object[6];
        a aVar = this.j.get();
        if (!f6832b || aVar == null) {
            a(objArr);
            return objArr;
        }
        int i2 = 0;
        do {
            if ((this.d == null || aVar.f6833b != null) && ((this.e == null || aVar.c != null) && (this.f == null || aVar.d != null))) {
                e();
                this.g = false;
                a(objArr, aVar);
                this.j.set((Object) null);
            } else {
                z0.a(50);
                i2++;
            }
        } while (i2 <= 20);
        e();
        this.g = false;
        a(objArr, aVar);
        this.j.set((Object) null);
        return objArr;
    }

    public boolean d() {
        if (this.d != null) {
            try {
                SensorManager sensorManager = (SensorManager) this.i.getApplicationContext().getSystemService("sensor");
                if (sensorManager != null) {
                    boolean registerListener = sensorManager.registerListener(this, this.d, 1);
                    Sensor sensor = this.e;
                    if (sensor != null) {
                        sensorManager.registerListener(this, sensor, 1);
                    }
                    Sensor sensor2 = this.f;
                    if (sensor2 != null) {
                        sensorManager.registerListener(this, sensor2, 1);
                    }
                    if (!registerListener) {
                        e();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        this.k = currentTimeMillis;
                        this.j.set(new a(currentTimeMillis));
                        this.g = true;
                    }
                }
            } catch (Throwable unused) {
                e();
            }
        }
        return this.g;
    }

    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    public void onSensorChanged(SensorEvent sensorEvent) {
        a aVar = this.j.get();
        if (aVar != null) {
            int type = sensorEvent.sensor.getType();
            if (type != 1) {
                if (type != 2) {
                    if (type == 4 && aVar.d == null) {
                        aVar.d = sensorEvent.values;
                    }
                } else if (aVar.c == null) {
                    aVar.c = sensorEvent.values;
                }
            } else if (aVar.f6833b == null) {
                aVar.f6833b = sensorEvent.values;
            }
        }
    }

    private static void a(Object[] objArr) {
        Float valueOf = Float.valueOf(999999.0f);
        objArr[0] = valueOf;
        objArr[1] = valueOf;
        objArr[2] = valueOf;
        objArr[3] = 999999L;
        float[] fArr = a;
        objArr[4] = fArr;
        objArr[5] = fArr;
    }

    private static void a(Object[] objArr, a aVar) {
        float[] fArr;
        float[] fArr2 = aVar.f6833b;
        if (fArr2 != null) {
            float[] fArr3 = aVar.c;
            if (fArr3 != null) {
                fArr = a(objArr, fArr2, fArr3);
            } else {
                fArr = a(objArr, fArr2);
            }
            objArr[0] = Float.valueOf(fArr[0]);
            objArr[1] = Float.valueOf(fArr[1]);
            objArr[2] = Float.valueOf(fArr[2]);
            objArr[4] = aVar.f6833b;
        } else {
            objArr[0] = Float.valueOf(999999.0f);
            objArr[1] = Float.valueOf(999999.0f);
            objArr[2] = Float.valueOf(999999.0f);
            objArr[4] = a;
        }
        objArr[3] = Long.valueOf(aVar.a);
        float[] fArr4 = aVar.d;
        if (fArr4 != null) {
            objArr[5] = fArr4;
        } else {
            objArr[5] = a;
        }
    }

    private static float[] a(Object[] objArr, float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        float[] fArr4 = new float[3];
        SensorManager.getRotationMatrix(fArr3, new float[9], fArr, fArr2);
        SensorManager.getOrientation(fArr3, fArr4);
        return new float[]{(((float) Math.toDegrees((double) fArr4[0])) + 360.0f) % 360.0f, (((float) Math.toDegrees((double) fArr4[1])) + 360.0f) % 360.0f, (((float) Math.toDegrees((double) fArr4[2])) + 360.0f) % 360.0f};
    }

    private static float[] a(Object[] objArr, float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float sqrt = 1.0f / ((float) Math.sqrt((double) ((f4 * f4) + ((f3 * f3) + (f2 * f2)))));
        return new float[]{999999.0f, (((float) Math.toDegrees((double) ((float) Math.asin((double) (-(f3 * sqrt)))))) + 360.0f) % 360.0f, (((float) Math.toDegrees((double) ((float) Math.atan2((double) (-(f2 * sqrt)), (double) (f4 * sqrt))))) + 360.0f) % 360.0f};
    }

    public void a() {
        if (f6832b && !this.g) {
            d();
        }
    }
}
