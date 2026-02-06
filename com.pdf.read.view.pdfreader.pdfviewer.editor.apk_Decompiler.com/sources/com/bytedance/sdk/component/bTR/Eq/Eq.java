package com.bytedance.sdk.component.bTR.Eq;

public class Eq {
    private Is Is;
    private vDE vDE;

    /* renamed from: com.bytedance.sdk.component.bTR.Eq.Eq$Eq  reason: collision with other inner class name */
    public static class C0051Eq {
        /* access modifiers changed from: private */
        public static final Eq Is = new Eq();
    }

    public enum Is {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface vDE {
    }

    public static void Is(Is is) {
        synchronized (Eq.class) {
            C0051Eq.Is.Is = is;
        }
    }

    private Eq() {
        this.Is = Is.OFF;
        this.vDE = new vDE();
    }
}
