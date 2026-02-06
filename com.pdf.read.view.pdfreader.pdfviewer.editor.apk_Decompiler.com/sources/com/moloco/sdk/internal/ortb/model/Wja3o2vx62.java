package com.moloco.sdk.internal.ortb.model;

import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
public final class Wja3o2vx62 {
    @NotNull
    public static final a$b Companion = new Object();
    public final boolean HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final String eyd3OXAZgV;

    public Wja3o2vx62(String str, int i, boolean z, boolean z2) {
        if (1 == (i & 1)) {
            this.HISPj7KHQ7 = z;
            if ((i & 2) == 0) {
                this.Wja3o2vx62 = true;
            } else {
                this.Wja3o2vx62 = z2;
            }
            if ((i & 4) == 0) {
                this.eyd3OXAZgV = null;
            } else {
                this.eyd3OXAZgV = str;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, HISPj7KHQ7.Wja3o2vx62);
            throw null;
        }
    }

    public Wja3o2vx62() {
        this.HISPj7KHQ7 = false;
        this.Wja3o2vx62 = true;
        this.eyd3OXAZgV = null;
    }
}
