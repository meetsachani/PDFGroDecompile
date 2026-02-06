package com.vungle.ads.fpd;

import oOOO0O0O.oO00o0oO.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public enum MedianHomeValueUSD {
    UNDER_100K(0, new C8301R7N8DF4OVS(Integer.MIN_VALUE, DefaultOggSeeker.MATCH_BYTE_RANGE, 1)),
    FROM_100K_TO_300K(1, new C8301R7N8DF4OVS(100001, 300000, 1)),
    FROM_300K_TO_500K(2, new C8301R7N8DF4OVS(300001, 500000, 1)),
    FROM_500K_TO_700K(3, new C8301R7N8DF4OVS(500001, 700000, 1)),
    FROM_700K_TO_900K(4, new C8301R7N8DF4OVS(700001, 900000, 1)),
    FROM_900K_TO_1M1(5, new C8301R7N8DF4OVS(900001, 1100000, 1)),
    FROM_1M1_TO_1M3(6, new C8301R7N8DF4OVS(1100001, 1300000, 1)),
    FROM_1M3_TO_1M5(7, new C8301R7N8DF4OVS(1300001, 1500000, 1)),
    FROM_1M5_TO_1M7(8, new C8301R7N8DF4OVS(1500001, 1700000, 1)),
    OVER_1M7(9, new C8301R7N8DF4OVS(1700001, Integer.MAX_VALUE, 1));
    
    @NotNull
    public static final OooO0OO Companion = null;
    private final int id;
    @NotNull
    private final C8302SJowARcXwM range;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v5, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v6, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v7, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v8, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v9, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    static {
        Companion = new OooO0OO((C8263OyIbF7L6XB) null);
    }

    private MedianHomeValueUSD(int i, C8302SJowARcXwM sJowARcXwM) {
        this.id = i;
        this.range = sJowARcXwM;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final C8302SJowARcXwM getRange() {
        return this.range;
    }
}
