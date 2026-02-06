package com.bytedance.sdk.openadsdk.EM.Is;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public class Bm {
    public static Bm Is = new Bm();
    private volatile boolean EM;
    private final Map<String, Is> Eq = new HashMap();
    private Is vDE;

    public static class Is {
        private final int Is;
        private final int vDE;

        public Is(int i, int i2) {
            this.Is = (i < 0 || i > 5) ? 3 : i;
            this.vDE = i2 < 10 ? 30 : i2;
        }

        public int Is() {
            return this.Is;
        }

        public int vDE() {
            return this.vDE;
        }
    }

    private int Eq() {
        Is is = this.vDE;
        if (is != null) {
            return is.vDE();
        }
        return 30;
    }

    private int vDE() {
        Is is = this.vDE;
        if (is != null) {
            return is.Is();
        }
        return 3;
    }

    public void Is(Is is) {
        this.vDE = is;
    }

    public void Is(String str, Is is) {
        if (!TextUtils.isEmpty(str) && is != null) {
            this.Eq.put(str, is);
        }
    }

    public int vDE(String str) {
        Is is = this.Eq.get(str);
        if (is == null) {
            return Eq();
        }
        return is.vDE();
    }

    public int Is(String str) {
        if (!Is()) {
            return 4;
        }
        Is is = this.Eq.get(str);
        if (is == null) {
            return vDE();
        }
        return is.Is();
    }

    public boolean Is() {
        return this.EM;
    }

    public void Is(boolean z) {
        this.EM = z;
    }
}
