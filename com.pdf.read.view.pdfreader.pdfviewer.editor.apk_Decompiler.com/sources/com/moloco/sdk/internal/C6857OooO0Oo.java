package com.moloco.sdk.internal;

/* renamed from: com.moloco.sdk.internal.OooO0Oo  reason: case insensitive filesystem */
public abstract class C6857OooO0Oo {
    public int HISPj7KHQ7;
    public int Wja3o2vx62;

    public C6857OooO0Oo(int i, int i2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
    }

    public boolean DxDJysLV5r() {
        return this.Wja3o2vx62 == 0;
    }

    public String HISPj7KHQ7() {
        int i = this.Wja3o2vx62;
        return i != 0 ? i != 1 ? i != 2 ? "?" : "OBJECT" : "ARRAY" : "ROOT";
    }

    public boolean Wja3o2vx62() {
        return this.Wja3o2vx62 == 1;
    }

    public boolean eyd3OXAZgV() {
        return this.Wja3o2vx62 == 2;
    }
}
