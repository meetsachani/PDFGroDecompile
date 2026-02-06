package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType implements C6132Oooo {
    IN_FEED(1),
    ATOMIC_UNIT(2),
    OUTSIDE(3),
    RECOMMENDATION(4);
    
    public static final int ATOMIC_UNIT_VALUE = 2;
    public static final int IN_FEED_VALUE = 1;
    public static final int OUTSIDE_VALUE = 3;
    public static final int RECOMMENDATION_VALUE = 4;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(20);
    }

    private BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType forNumber(int i) {
        if (i == 1) {
            return IN_FEED;
        }
        if (i == 2) {
            return ATOMIC_UNIT;
        }
        if (i == 3) {
            return OUTSIDE;
        }
        if (i != 4) {
            return null;
        }
        return RECOMMENDATION;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOO0;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$PlacementType valueOf(int i) {
        return forNumber(i);
    }
}
