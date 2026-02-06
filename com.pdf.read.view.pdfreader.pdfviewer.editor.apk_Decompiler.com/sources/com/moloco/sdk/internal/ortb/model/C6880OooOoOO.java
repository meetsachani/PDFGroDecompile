package com.moloco.sdk.internal.ortb.model;

import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
/* renamed from: com.moloco.sdk.internal.ortb.model.OooOoOO  reason: case insensitive filesystem */
public final class C6880OooOoOO {
    @NotNull
    public static final t$b Companion = new Object();
    public final v BsUTWEAMAI;
    public final l DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final long R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final OooOO0O cWbN6pumKk;
    public final int eyd3OXAZgV;

    public C6880OooOoOO(l lVar, v vVar, long j) {
        C8255OooO0o0.OooOOO0(lVar, "horizontalAlignment");
        C8255OooO0o0.OooOOO0(vVar, "verticalAlignment");
        this.HISPj7KHQ7 = 5;
        this.Wja3o2vx62 = 10;
        this.eyd3OXAZgV = 30;
        this.DxDJysLV5r = lVar;
        this.BsUTWEAMAI = vVar;
        this.R7N8DF4OVS = j;
        this.cWbN6pumKk = null;
    }

    public C6880OooOoOO(int i, C8207OooO0oO oooO0oO, C8207OooO0oO oooO0oO2, C8207OooO0oO oooO0oO3, l lVar, v vVar, OooOO0O oooOO0O, OooOO0O oooOO0O2) {
        if (63 == (i & 63)) {
            this.HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
            this.Wja3o2vx62 = oooO0oO2.HISPj7KHQ7();
            this.eyd3OXAZgV = oooO0oO3.HISPj7KHQ7();
            this.DxDJysLV5r = lVar;
            this.BsUTWEAMAI = vVar;
            this.R7N8DF4OVS = oooOO0O.OooO0oo();
            if ((i & 64) == 0) {
                this.cWbN6pumKk = null;
            } else {
                this.cWbN6pumKk = oooOO0O2;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 63, C6878OooOoO.Wja3o2vx62);
            throw null;
        }
    }
}
