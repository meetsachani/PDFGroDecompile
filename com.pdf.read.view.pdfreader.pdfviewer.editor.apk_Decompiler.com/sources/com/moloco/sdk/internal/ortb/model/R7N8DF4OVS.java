package com.moloco.sdk.internal.ortb.model;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
public final class R7N8DF4OVS {
    @NotNull
    public static final c$b Companion = new Object();
    public final SJowARcXwM DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final float Wja3o2vx62;
    public final String eyd3OXAZgV;

    public R7N8DF4OVS(int i, String str, float f, String str2, SJowARcXwM sJowARcXwM) {
        if (11 == (i & 11)) {
            this.HISPj7KHQ7 = str;
            this.Wja3o2vx62 = f;
            if ((i & 4) == 0) {
                this.eyd3OXAZgV = null;
            } else {
                this.eyd3OXAZgV = str2;
            }
            this.DxDJysLV5r = sJowARcXwM;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 11, BsUTWEAMAI.Wja3o2vx62);
        throw null;
    }

    public R7N8DF4OVS(String str, float f, String str2, SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(str, "adm");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "ext");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = f;
        this.eyd3OXAZgV = str2;
        this.DxDJysLV5r = sJowARcXwM;
    }
}
