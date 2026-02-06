package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.Da.Is.Is;

public class VH {
    private static volatile Handler Is;

    public static Handler Is() {
        return Is.Is().vDE();
    }

    public static Handler vDE() {
        if (Is == null) {
            synchronized (VH.class) {
                try {
                    if (Is == null) {
                        Is = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }
}
