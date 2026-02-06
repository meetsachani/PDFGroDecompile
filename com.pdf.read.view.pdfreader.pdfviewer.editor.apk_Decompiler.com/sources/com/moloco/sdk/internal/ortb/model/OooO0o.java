package com.moloco.sdk.internal.ortb.model;

import android.graphics.Color;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
public final class OooO0o {
    @NotNull
    public static final i$b Companion = new Object();
    public final l BsUTWEAMAI;
    public final Integer DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final v R7N8DF4OVS;
    public final long SJowARcXwM;
    public final boolean Wja3o2vx62;
    public final long cWbN6pumKk;
    public final int eyd3OXAZgV;

    public OooO0o(int i, String str, boolean z, C8207OooO0oO oooO0oO, Integer num, l lVar, v vVar, OooOO0O oooOO0O, OooOO0O oooOO0O2) {
        if ((i & 1) == 0) {
            this.HISPj7KHQ7 = null;
        } else {
            this.HISPj7KHQ7 = str;
        }
        if ((i & 2) == 0) {
            this.Wja3o2vx62 = true;
        } else {
            this.Wja3o2vx62 = z;
        }
        this.eyd3OXAZgV = (i & 4) == 0 ? 30 : oooO0oO.HISPj7KHQ7();
        if ((i & 8) == 0) {
            this.DxDJysLV5r = null;
        } else {
            this.DxDJysLV5r = num;
        }
        if ((i & 16) == 0) {
            this.BsUTWEAMAI = l.Right;
        } else {
            this.BsUTWEAMAI = lVar;
        }
        if ((i & 32) == 0) {
            this.R7N8DF4OVS = v.Top;
        } else {
            this.R7N8DF4OVS = vVar;
        }
        this.cWbN6pumKk = (i & 64) == 0 ? C6676OooO0o.OooOoO0(Color.parseColor("#FF4285f4")) : oooOO0O.OooO0oo();
        this.SJowARcXwM = (i & 128) == 0 ? C6676OooO0o.OooOoO0(Color.parseColor("#FFFFFFFF")) : oooOO0O2.OooO0oo();
    }
}
