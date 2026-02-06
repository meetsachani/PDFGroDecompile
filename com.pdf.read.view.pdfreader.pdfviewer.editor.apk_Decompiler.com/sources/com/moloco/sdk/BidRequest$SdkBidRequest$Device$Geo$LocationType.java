package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Device$Geo$LocationType implements C6132Oooo {
    GPS_LOCATION(1),
    IP(2),
    USER_PROVIDED(3);
    
    public static final int GPS_LOCATION_VALUE = 1;
    public static final int IP_VALUE = 2;
    public static final int USER_PROVIDED_VALUE = 3;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(3);
    }

    private BidRequest$SdkBidRequest$Device$Geo$LocationType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Device$Geo$LocationType forNumber(int i) {
        if (i == 1) {
            return GPS_LOCATION;
        }
        if (i == 2) {
            return IP;
        }
        if (i != 3) {
            return null;
        }
        return USER_PROVIDED;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.BsUTWEAMAI;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$Geo$LocationType valueOf(int i) {
        return forNumber(i);
    }
}
