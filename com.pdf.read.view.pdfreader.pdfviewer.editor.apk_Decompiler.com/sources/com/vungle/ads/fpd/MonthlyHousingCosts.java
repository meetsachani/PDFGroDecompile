package com.vungle.ads.fpd;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import oOOO0O0O.oO00o0oO.C7429OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public enum MonthlyHousingCosts {
    UNDER_500(0, new C8301R7N8DF4OVS(Integer.MIN_VALUE, 500, 1)),
    FROM_500_TO_1000(1, new C8301R7N8DF4OVS(501, 1000, 1)),
    FROM_1000_TO_1500(2, new C8301R7N8DF4OVS(1001, 1500, 1)),
    FROM_1500_TO_2000(3, new C8301R7N8DF4OVS(1501, 2000, 1)),
    FROM_2000_TO_2500(4, new C8301R7N8DF4OVS(2001, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 1)),
    FROM_2500_TO_3000(5, new C8301R7N8DF4OVS(2501, IronSourceError.ERROR_CAPPING_VALIDATION_FAILED, 1)),
    FROM_3000_TO_3500(6, new C8301R7N8DF4OVS(3001, 3500, 1)),
    FROM_3500_TO_4000(7, new C8301R7N8DF4OVS(3501, 4000, 1)),
    FROM_4000_TO_4500(8, new C8301R7N8DF4OVS(4001, 4500, 1)),
    OVER_4500(9, new C8301R7N8DF4OVS(4501, Integer.MAX_VALUE, 1));
    
    @NotNull
    public static final C7429OooO0Oo Companion = null;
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
        Companion = new C7429OooO0Oo((C8263OyIbF7L6XB) null);
    }

    private MonthlyHousingCosts(int i, C8302SJowARcXwM sJowARcXwM) {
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
