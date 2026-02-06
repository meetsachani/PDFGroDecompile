package com.ironsource;

public enum us {
    LEVEL_PLAY_INIT(0),
    EXTERNAL_MEDIATION_INIT(1);
    
    private final int a;

    private us(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
