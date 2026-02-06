package com.bytedance.sdk.openadsdk.ySz;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;

public class eV {
    public static int Da = 2;
    protected static int EM = 30;
    protected static int Eq = 1;
    protected static String Is = "images";
    public static int PLq = 16;
    public static int VH = 4;
    public static int bTR = 1;
    public static int eAq = 32;
    protected static long eV = 15360;
    public static int nO = 8;
    public static int rJU;
    protected static String vDE;

    public static boolean Is(Context context, String str) {
        return false;
    }

    public static boolean vDE(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    public static Bitmap Is(String str) {
        byte[] decode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public static float vDE(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static boolean Is(Context context, int i) {
        boolean z;
        boolean z2;
        if (rJU == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = Is(context, "android.permission.READ_MEDIA_IMAGES");
                z = true;
            } else {
                z2 = Is(context, "android.permission.READ_EXTERNAL_STORAGE");
                z = Is(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean Is2 = Is(context, "android.permission.CAMERA");
            boolean Is3 = Is(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (z2 && z) {
                rJU |= bTR;
            }
            if (Is2 && packageManager.hasSystemFeature("android.hardware.camera")) {
                rJU |= Da;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                rJU |= VH;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                rJU |= nO;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                rJU |= PLq;
            }
            if (Is3 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                rJU |= eAq;
            }
        }
        if ((rJU & i) != 0) {
            return true;
        }
        return false;
    }

    public static boolean Is(Context context) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            z2 = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        } else {
            z2 = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z = false;
                return !z && z2;
            }
        }
        z = true;
        if (!z) {
        }
    }
}
