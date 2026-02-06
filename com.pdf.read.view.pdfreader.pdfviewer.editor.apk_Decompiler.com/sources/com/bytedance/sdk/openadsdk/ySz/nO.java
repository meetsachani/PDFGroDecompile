package com.bytedance.sdk.openadsdk.ySz;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;

public class nO {
    protected static final float[] EM = new float[9];
    protected static final float[] Eq = new float[3];
    public static WeakReference<Is> Is;
    protected static final float[] eV = new float[3];
    protected static final float[] vDE = new float[3];

    public static void EM(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Is> weakReference = Is;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                bTR.Is("SensorHub", "startListenRotationVector err", th);
            }
        }
    }

    public static void Eq(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Is> weakReference = Is;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                bTR.Is("SensorHub", "startListenLinearAcceleration error", th);
            }
        }
    }

    public static void Is(Context context, SensorEventListener sensorEventListener) {
    }

    public static void vDE(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Is> weakReference = Is;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                bTR.Is("SensorHub", "startListenGyroscope error", th);
            }
        }
    }

    public static void Is(Is is) {
        Is = new WeakReference<>(is);
    }

    public static void Is(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Is> weakReference = Is;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th) {
                bTR.Is("SensorHub", "startListenAccelerometer error", th);
            }
        }
    }

    public static void Is(Context context, long j) {
        if (context != null) {
            ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
        }
    }
}
