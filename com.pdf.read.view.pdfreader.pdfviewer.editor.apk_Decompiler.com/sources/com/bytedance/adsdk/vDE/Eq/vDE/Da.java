package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.Eq.Is.EM;

public class Da {
    private final boolean EM;
    private final EM Eq;
    private final Is Is;
    private final com.bytedance.adsdk.vDE.Eq.Is.Da vDE;

    public enum Is {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Da(Is is, com.bytedance.adsdk.vDE.Eq.Is.Da da, EM em, boolean z) {
        this.Is = is;
        this.vDE = da;
        this.Eq = em;
        this.EM = z;
    }

    public boolean EM() {
        return this.EM;
    }

    public EM Eq() {
        return this.Eq;
    }

    public Is Is() {
        return this.Is;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.Da vDE() {
        return this.vDE;
    }
}
