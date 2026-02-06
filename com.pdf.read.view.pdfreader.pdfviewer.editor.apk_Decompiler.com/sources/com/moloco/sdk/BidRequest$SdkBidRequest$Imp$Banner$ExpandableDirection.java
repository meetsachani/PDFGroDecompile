package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection implements C6132Oooo {
    LEFT(1),
    RIGHT(2),
    UP(3),
    DOWN(4),
    EXPANDABLE_FULLSCREEN(5),
    RESIZE_MINIMIZE(6);
    
    public static final int DOWN_VALUE = 4;
    public static final int EXPANDABLE_FULLSCREEN_VALUE = 5;
    public static final int LEFT_VALUE = 1;
    public static final int RESIZE_MINIMIZE_VALUE = 6;
    public static final int RIGHT_VALUE = 2;
    public static final int UP_VALUE = 3;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(10);
    }

    private BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection forNumber(int i) {
        switch (i) {
            case 1:
                return LEFT;
            case 2:
                return RIGHT;
            case 3:
                return UP;
            case 4:
                return DOWN;
            case 5:
                return EXPANDABLE_FULLSCREEN;
            case 6:
                return RESIZE_MINIMIZE;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0OO;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Banner$ExpandableDirection valueOf(int i) {
        return forNumber(i);
    }
}
