package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Device$Geo$LocationService implements C6132Oooo {
    IP2LOCATION(1),
    NEUSTAR(2),
    MAXMIND(3),
    NETACUITY(4);
    
    public static final int IP2LOCATION_VALUE = 1;
    public static final int MAXMIND_VALUE = 3;
    public static final int NETACUITY_VALUE = 4;
    public static final int NEUSTAR_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(2);
    }

    private BidRequest$SdkBidRequest$Device$Geo$LocationService(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Device$Geo$LocationService forNumber(int i) {
        if (i == 1) {
            return IP2LOCATION;
        }
        if (i == 2) {
            return NEUSTAR;
        }
        if (i == 3) {
            return MAXMIND;
        }
        if (i != 4) {
            return null;
        }
        return NETACUITY;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.DxDJysLV5r;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$Geo$LocationService valueOf(int i) {
        return forNumber(i);
    }
}
