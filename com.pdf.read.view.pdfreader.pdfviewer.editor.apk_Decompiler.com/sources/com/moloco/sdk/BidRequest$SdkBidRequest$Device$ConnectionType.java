package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Device$ConnectionType implements C6132Oooo {
    CONNECTION_UNKNOWN(0),
    ETHERNET(1),
    WIFI(2),
    CELL_UNKNOWN(3),
    CELL_2G(4),
    CELL_3G(5),
    CELL_4G(6),
    CELL_5G(7);
    
    public static final int CELL_2G_VALUE = 4;
    public static final int CELL_3G_VALUE = 5;
    public static final int CELL_4G_VALUE = 6;
    public static final int CELL_5G_VALUE = 7;
    public static final int CELL_UNKNOWN_VALUE = 3;
    public static final int CONNECTION_UNKNOWN_VALUE = 0;
    public static final int ETHERNET_VALUE = 1;
    public static final int WIFI_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(0);
    }

    private BidRequest$SdkBidRequest$Device$ConnectionType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Device$ConnectionType forNumber(int i) {
        switch (i) {
            case 0:
                return CONNECTION_UNKNOWN;
            case 1:
                return ETHERNET;
            case 2:
                return WIFI;
            case 3:
                return CELL_UNKNOWN;
            case 4:
                return CELL_2G;
            case 5:
                return CELL_3G;
            case 6:
                return CELL_4G;
            case 7:
                return CELL_5G;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.Wja3o2vx62;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$ConnectionType valueOf(int i) {
        return forNumber(i);
    }
}
