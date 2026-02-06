package com.bytedance.adsdk.ugeno.yoga;

public enum EM {
    LEFT(0),
    TOP(1),
    RIGHT(2),
    BOTTOM(3),
    START(4),
    END(5),
    HORIZONTAL(6),
    VERTICAL(7),
    ALL(8);
    
    private final int nO;

    private EM(int i) {
        this.nO = i;
    }

    public int Is() {
        return this.nO;
    }
}
