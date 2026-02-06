package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

public class Zgl {
    public long Is;
    private long vDE;

    private Zgl(boolean z) {
        if (z) {
            eV();
        }
    }

    public static Zgl Eq() {
        return new Zgl(false);
    }

    public static Zgl vDE() {
        return new Zgl(true);
    }

    public long EM() {
        return SystemClock.elapsedRealtime() - this.vDE;
    }

    public long Is() {
        return this.vDE;
    }

    public void eV() {
        this.Is = System.currentTimeMillis();
        this.vDE = SystemClock.elapsedRealtime();
    }

    public boolean rJU() {
        return this.vDE > 0;
    }

    public String toString() {
        return String.valueOf(this.Is);
    }

    public long Is(Zgl zgl) {
        return Math.abs(zgl.vDE - this.vDE);
    }
}
