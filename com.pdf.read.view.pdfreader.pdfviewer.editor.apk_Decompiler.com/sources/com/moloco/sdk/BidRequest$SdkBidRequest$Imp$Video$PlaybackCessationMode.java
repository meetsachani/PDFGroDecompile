package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode implements C6132Oooo {
    COMPLETION_OR_USER(1),
    LEAVING_OR_USER(2),
    LEAVING_CONTINUES_OR_USER(3);
    
    public static final int COMPLETION_OR_USER_VALUE = 1;
    public static final int LEAVING_CONTINUES_OR_USER_VALUE = 3;
    public static final int LEAVING_OR_USER_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(26);
    }

    private BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode forNumber(int i) {
        if (i == 1) {
            return COMPLETION_OR_USER;
        }
        if (i == 2) {
            return LEAVING_OR_USER;
        }
        if (i != 3) {
            return null;
        }
        return LEAVING_CONTINUES_OR_USER;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOoo;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackCessationMode valueOf(int i) {
        return forNumber(i);
    }
}
