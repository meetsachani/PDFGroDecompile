package com.bytedance.adsdk.ugeno.yoga;

public enum Eq {
    INHERIT(0),
    LTR(1),
    RTL(2);
    
    private final int EM;

    private Eq(int i) {
        this.EM = i;
    }

    public int Is() {
        return this.EM;
    }
}
