package com.vungle.ads.fpd;

import oOOO0O0O.oO00o0oO.C7428HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public enum AgeRange {
    AGE_18_20(1, new C8301R7N8DF4OVS(18, 20, 1)),
    AGE_21_30(2, new C8301R7N8DF4OVS(21, 30, 1)),
    AGE_31_40(3, new C8301R7N8DF4OVS(31, 40, 1)),
    AGE_41_50(4, new C8301R7N8DF4OVS(41, 50, 1)),
    AGE_51_60(5, new C8301R7N8DF4OVS(51, 60, 1)),
    AGE_61_70(6, new C8301R7N8DF4OVS(61, 70, 1)),
    AGE_71_75(7, new C8301R7N8DF4OVS(71, 75, 1)),
    OTHERS(0, new C8301R7N8DF4OVS(Integer.MIN_VALUE, Integer.MAX_VALUE, 1));
    
    @NotNull
    public static final C7428HISPj7KHQ7 Companion = null;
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
    static {
        Companion = new C7428HISPj7KHQ7((C8263OyIbF7L6XB) null);
    }

    private AgeRange(int i, C8302SJowARcXwM sJowARcXwM) {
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
