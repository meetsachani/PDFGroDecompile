package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;

public class Eq {
    private static volatile Eq Is;

    private Eq() {
    }

    public static Eq Is(Context context) {
        if (Is == null) {
            synchronized (Eq.class) {
                try {
                    if (Is == null) {
                        Is = new Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public String vDE(String str, String str2) {
        return EM.vDE("ttopenadsdk", str, str2);
    }

    public int vDE(String str, int i) {
        return EM.Is("ttopenadsdk", str, i);
    }

    public Long vDE(String str, long j) {
        return Long.valueOf(EM.Is("ttopenadsdk", str, j));
    }

    public void Is(String str, String str2) {
        EM.Is("ttopenadsdk", str, str2);
    }

    public void Is(String str, int i) {
        EM.Is("ttopenadsdk", str, Integer.valueOf(i));
    }

    public void Is(String str, long j) {
        EM.Is("ttopenadsdk", str, Long.valueOf(j));
    }
}
