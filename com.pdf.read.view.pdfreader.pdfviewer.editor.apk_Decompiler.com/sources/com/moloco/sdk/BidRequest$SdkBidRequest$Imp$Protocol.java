package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Protocol implements C6132Oooo {
    VAST_1_0(1),
    VAST_2_0(2),
    VAST_3_0(3),
    VAST_1_0_WRAPPER(4),
    VAST_2_0_WRAPPER(5),
    VAST_3_0_WRAPPER(6),
    VAST_4_0(7),
    VAST_4_0_WRAPPER(8),
    DAAST_1_0(9),
    DAAST_1_0_WRAPPER(10),
    VAST_4_1(11),
    VAST_4_1_WRAPPER(12),
    VAST_4_2(13),
    VAST_4_2_WRAPPER(14);
    
    public static final int DAAST_1_0_VALUE = 9;
    public static final int DAAST_1_0_WRAPPER_VALUE = 10;
    public static final int VAST_1_0_VALUE = 1;
    public static final int VAST_1_0_WRAPPER_VALUE = 4;
    public static final int VAST_2_0_VALUE = 2;
    public static final int VAST_2_0_WRAPPER_VALUE = 5;
    public static final int VAST_3_0_VALUE = 3;
    public static final int VAST_3_0_WRAPPER_VALUE = 6;
    public static final int VAST_4_0_VALUE = 7;
    public static final int VAST_4_0_WRAPPER_VALUE = 8;
    public static final int VAST_4_1_VALUE = 11;
    public static final int VAST_4_1_WRAPPER_VALUE = 12;
    public static final int VAST_4_2_VALUE = 13;
    public static final int VAST_4_2_WRAPPER_VALUE = 14;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(23);
    }

    private BidRequest$SdkBidRequest$Imp$Protocol(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Protocol forNumber(int i) {
        switch (i) {
            case 1:
                return VAST_1_0;
            case 2:
                return VAST_2_0;
            case 3:
                return VAST_3_0;
            case 4:
                return VAST_1_0_WRAPPER;
            case 5:
                return VAST_2_0_WRAPPER;
            case 6:
                return VAST_3_0_WRAPPER;
            case 7:
                return VAST_4_0;
            case 8:
                return VAST_4_0_WRAPPER;
            case 9:
                return DAAST_1_0;
            case 10:
                return DAAST_1_0_WRAPPER;
            case 11:
                return VAST_4_1;
            case 12:
                return VAST_4_1_WRAPPER;
            case 13:
                return VAST_4_2;
            case 14:
                return VAST_4_2_WRAPPER;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOOo;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Protocol valueOf(int i) {
        return forNumber(i);
    }
}
