package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Video$VideoPlacementType implements C6132Oooo {
    UNDEFINED_VIDEO_PLACEMENT(0),
    IN_STREAM_PLACEMENT(1),
    IN_BANNER_PLACEMENT(2),
    IN_ARTICLE_PLACEMENT(3),
    IN_FEED_PLACEMENT(4),
    FLOATING_PLACEMENT(5);
    
    public static final int FLOATING_PLACEMENT_VALUE = 5;
    public static final int IN_ARTICLE_PLACEMENT_VALUE = 3;
    public static final int IN_BANNER_PLACEMENT_VALUE = 2;
    public static final int IN_FEED_PLACEMENT_VALUE = 4;
    public static final int IN_STREAM_PLACEMENT_VALUE = 1;
    public static final int UNDEFINED_VIDEO_PLACEMENT_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(29);
    }

    private BidRequest$SdkBidRequest$Imp$Video$VideoPlacementType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$VideoPlacementType forNumber(int i) {
        if (i == 0) {
            return UNDEFINED_VIDEO_PLACEMENT;
        }
        if (i == 1) {
            return IN_STREAM_PLACEMENT;
        }
        if (i == 2) {
            return IN_BANNER_PLACEMENT;
        }
        if (i == 3) {
            return IN_ARTICLE_PLACEMENT;
        }
        if (i == 4) {
            return IN_FEED_PLACEMENT;
        }
        if (i != 5) {
            return null;
        }
        return FLOATING_PLACEMENT;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOo0O;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$VideoPlacementType valueOf(int i) {
        return forNumber(i);
    }
}
