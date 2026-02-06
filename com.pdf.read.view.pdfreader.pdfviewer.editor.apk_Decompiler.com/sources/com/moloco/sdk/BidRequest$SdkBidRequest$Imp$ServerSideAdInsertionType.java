package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType implements C6132Oooo {
    SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN(0),
    CLIENT_SIDE_ONLY(1),
    SERVER_SIDE_STITCHED_CLIENT_TRACKER(2),
    SERVER_SIDE_ONLY(3);
    
    public static final int CLIENT_SIDE_ONLY_VALUE = 1;
    public static final int SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN_VALUE = 0;
    public static final int SERVER_SIDE_ONLY_VALUE = 3;
    public static final int SERVER_SIDE_STITCHED_CLIENT_TRACKER_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(24);
    }

    private BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType forNumber(int i) {
        if (i == 0) {
            return SERVER_SIDE_AD_INSERTION_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return CLIENT_SIDE_ONLY;
        }
        if (i == 2) {
            return SERVER_SIDE_STITCHED_CLIENT_TRACKER;
        }
        if (i != 3) {
            return null;
        }
        return SERVER_SIDE_ONLY;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOo0;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$ServerSideAdInsertionType valueOf(int i) {
        return forNumber(i);
    }
}
