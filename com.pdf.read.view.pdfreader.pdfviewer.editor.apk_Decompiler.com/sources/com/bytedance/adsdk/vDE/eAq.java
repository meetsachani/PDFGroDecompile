package com.bytedance.adsdk.vDE;

import java.util.Arrays;

public final class eAq<V> {
    private final V Is;
    private final Throwable vDE;

    public eAq(V v) {
        this.Is = v;
        this.vDE = null;
    }

    public V Is() {
        return this.Is;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eAq)) {
            return false;
        }
        eAq eaq = (eAq) obj;
        if (Is() != null && Is().equals(eaq.Is())) {
            return true;
        }
        if (vDE() == null || eaq.vDE() == null) {
            return false;
        }
        return vDE().toString().equals(vDE().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Is(), vDE()});
    }

    public Throwable vDE() {
        return this.vDE;
    }

    public eAq(Throwable th) {
        this.vDE = th;
        this.Is = null;
    }
}
