package com.ironsource;

public enum hu {
    LoadSuccess(0),
    ShowSuccess(1),
    ShowFailed(2),
    Destroyed(3),
    LoadRequest(-1);
    
    private final int a;

    private hu(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
