package com.vungle.ads.fpd;

import oOOO0O0O.oO00o0oO.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public enum LengthOfResidence {
    LESS_THAN_ONE_YEAR(0, new C8301R7N8DF4OVS(Integer.MIN_VALUE, 0, 1)),
    ONE_TO_FIVE_YEARS(1, new C8301R7N8DF4OVS(1, 5, 1)),
    SIX_TO_TEN_YEARS(2, new C8301R7N8DF4OVS(6, 10, 1)),
    ELEVEN_TO_TWENTY_YEARS(3, new C8301R7N8DF4OVS(11, 20, 1)),
    TWENTY_ONE_TO_THIRTY_YEARS(4, new C8301R7N8DF4OVS(21, 30, 1)),
    THIRTY_ONE_TO_FORTY_YEARS(5, new C8301R7N8DF4OVS(31, 40, 1)),
    FORTY_ONE_TO_FIFTY_YEARS(6, new C8301R7N8DF4OVS(41, 50, 1)),
    FIFTY_ONE_TO_SIXTY_YEARS(7, new C8301R7N8DF4OVS(51, 60, 1)),
    SIXTY_ONE_TO_SEVENTY_YEARS(8, new C8301R7N8DF4OVS(61, 70, 1)),
    OVER_SEVENTY_ONE_YEARS(9, new C8301R7N8DF4OVS(71, Integer.MAX_VALUE, 1));
    
    @NotNull
    public static final SJowARcXwM Companion = null;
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
        Companion = new SJowARcXwM((C8263OyIbF7L6XB) null);
    }

    private LengthOfResidence(int i, C8302SJowARcXwM sJowARcXwM) {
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
