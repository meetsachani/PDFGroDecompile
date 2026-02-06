package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$AdPosition implements C6132Oooo {
    UNKNOWN(0),
    ABOVE_THE_FOLD(1),
    LOCKED(2),
    BELOW_THE_FOLD(3),
    HEADER(4),
    FOOTER(5),
    SIDEBAR(6),
    AD_POSITION_FULLSCREEN(7);
    
    public static final int ABOVE_THE_FOLD_VALUE = 1;
    public static final int AD_POSITION_FULLSCREEN_VALUE = 7;
    public static final int BELOW_THE_FOLD_VALUE = 3;
    public static final int FOOTER_VALUE = 5;
    public static final int HEADER_VALUE = 4;
    public static final int LOCKED_VALUE = 2;
    public static final int SIDEBAR_VALUE = 6;
    public static final int UNKNOWN_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(6);
    }

    private BidRequest$SdkBidRequest$Imp$AdPosition(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$AdPosition forNumber(int i) {
        switch (i) {
            case 0:
                return UNKNOWN;
            case 1:
                return ABOVE_THE_FOLD;
            case 2:
                return LOCKED;
            case 3:
                return BELOW_THE_FOLD;
            case 4:
                return HEADER;
            case 5:
                return FOOTER;
            case 6:
                return SIDEBAR;
            case 7:
                return AD_POSITION_FULLSCREEN;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.SJowARcXwM;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$AdPosition valueOf(int i) {
        return forNumber(i);
    }
}
