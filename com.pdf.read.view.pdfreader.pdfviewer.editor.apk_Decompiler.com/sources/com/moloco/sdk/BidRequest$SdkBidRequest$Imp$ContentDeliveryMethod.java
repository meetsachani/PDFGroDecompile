package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod implements C6132Oooo {
    STREAMING(1),
    PROGRESSIVE(2),
    DOWNLOAD(3);
    
    public static final int DOWNLOAD_VALUE = 3;
    public static final int PROGRESSIVE_VALUE = 2;
    public static final int STREAMING_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(12);
    }

    private BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod forNumber(int i) {
        if (i == 1) {
            return STREAMING;
        }
        if (i == 2) {
            return PROGRESSIVE;
        }
        if (i != 3) {
            return null;
        }
        return DOWNLOAD;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0o0;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$ContentDeliveryMethod valueOf(int i) {
        return forNumber(i);
    }
}
