package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;
import android.telephony.TelephonyManager;

public class x {
    public static int a = -1;

    /* renamed from: b  reason: collision with root package name */
    public static int f6846b = -1;

    public static class a implements Runnable {
        public void run() {
            x.f6846b = x.b(z.b());
            SharedPreferences a = x0.a(z.b());
            if (a != null) {
                a.edit().putInt("camera_count", x.f6846b).apply();
            }
        }
    }

    /* access modifiers changed from: private */
    public static int b(Context context) {
        int i = f6846b;
        if (i != -1) {
            return i;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                f6846b = cameraManager.getCameraIdList().length;
            } catch (Throwable unused) {
                f6846b = -1;
            }
        } else {
            f6846b = -2;
        }
        return f6846b;
    }

    public static int c(Context context) {
        TelephonyManager telephonyManager;
        if (a == -1 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            a = telephonyManager.getSimState();
        }
        return a;
    }

    public static int a() {
        int i;
        int i2 = f6846b;
        if (i2 != -1) {
            return i2;
        }
        SharedPreferences a2 = x0.a(z.b());
        if (a2 == null || (i = a2.getInt("camera_count", -1)) == -1) {
            r0.b(new a());
            return -1;
        }
        f6846b = i;
        return i;
    }
}
