package com.moloco.sdk.internal.ortb.model;

import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
/* renamed from: com.moloco.sdk.internal.ortb.model.OooOOo0  reason: case insensitive filesystem */
public final class C6873OooOOo0 {
    @NotNull
    public static final o$b Companion = new Object();
    public final long BsUTWEAMAI;
    public final v DxDJysLV5r;
    public final boolean HISPj7KHQ7;
    public final C8207OooO0oO R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final OooOO0O cWbN6pumKk;
    public final l eyd3OXAZgV;

    public C6873OooOOo0(l lVar, v vVar, long j) {
        C8255OooO0o0.OooOOO0(lVar, "horizontalAlignment");
        C8255OooO0o0.OooOOO0(vVar, "verticalAlignment");
        this.HISPj7KHQ7 = false;
        this.Wja3o2vx62 = 10;
        this.eyd3OXAZgV = lVar;
        this.DxDJysLV5r = vVar;
        this.BsUTWEAMAI = j;
        this.R7N8DF4OVS = null;
        this.cWbN6pumKk = null;
    }

    public C6873OooOOo0(int i, boolean z, C8207OooO0oO oooO0oO, l lVar, v vVar, OooOO0O oooOO0O, C8207OooO0oO oooO0oO2, OooOO0O oooOO0O2) {
        if (31 == (i & 31)) {
            this.HISPj7KHQ7 = z;
            this.Wja3o2vx62 = oooO0oO.HISPj7KHQ7();
            this.eyd3OXAZgV = lVar;
            this.DxDJysLV5r = vVar;
            this.BsUTWEAMAI = oooOO0O.OooO0oo();
            if ((i & 32) == 0) {
                this.R7N8DF4OVS = null;
            } else {
                this.R7N8DF4OVS = oooO0oO2;
            }
            if ((i & 64) == 0) {
                this.cWbN6pumKk = null;
            } else {
                this.cWbN6pumKk = oooOO0O2;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 31, C6871OooOOOo.Wja3o2vx62);
            throw null;
        }
    }
}
