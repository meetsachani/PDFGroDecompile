package com.bytedance.sdk.component.VH.Is;

public class Is {
    private static volatile Is vDE;
    private volatile vDE Is;

    private Is() {
    }

    public static Is Is() {
        if (vDE == null) {
            synchronized (Is.class) {
                try {
                    if (vDE == null) {
                        vDE = new Is();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public vDE vDE() {
        return this.Is;
    }

    public void Is(vDE vde) {
        this.Is = vde;
    }
}
