package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$APIFramework implements C6132Oooo {
    VPAID_1(1),
    VPAID_2(2),
    MRAID_1(3),
    ORMMA(4),
    MRAID_2(5),
    MRAID_3(6),
    OMID_1(7),
    SIMID_1_0(8),
    SIMID_1_1(9);
    
    public static final int MRAID_1_VALUE = 3;
    public static final int MRAID_2_VALUE = 5;
    public static final int MRAID_3_VALUE = 6;
    public static final int OMID_1_VALUE = 7;
    public static final int ORMMA_VALUE = 4;
    public static final int SIMID_1_0_VALUE = 8;
    public static final int SIMID_1_1_VALUE = 9;
    public static final int VPAID_1_VALUE = 1;
    public static final int VPAID_2_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(5);
    }

    private BidRequest$SdkBidRequest$Imp$APIFramework(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$APIFramework forNumber(int i) {
        switch (i) {
            case 1:
                return VPAID_1;
            case 2:
                return VPAID_2;
            case 3:
                return MRAID_1;
            case 4:
                return ORMMA;
            case 5:
                return MRAID_2;
            case 6:
                return MRAID_3;
            case 7:
                return OMID_1;
            case 8:
                return SIMID_1_0;
            case 9:
                return SIMID_1_1;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.cWbN6pumKk;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$APIFramework valueOf(int i) {
        return forNumber(i);
    }
}
