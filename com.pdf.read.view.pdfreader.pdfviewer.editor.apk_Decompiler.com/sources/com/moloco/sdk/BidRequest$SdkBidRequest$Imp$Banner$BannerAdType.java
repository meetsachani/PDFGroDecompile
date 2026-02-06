package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Banner$BannerAdType implements C6132Oooo {
    XHTML_TEXT_AD(1),
    XHTML_BANNER_AD(2),
    JAVASCRIPT_AD(3),
    IFRAME(4);
    
    public static final int IFRAME_VALUE = 4;
    public static final int JAVASCRIPT_AD_VALUE = 3;
    public static final int XHTML_BANNER_AD_VALUE = 2;
    public static final int XHTML_TEXT_AD_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(9);
    }

    private BidRequest$SdkBidRequest$Imp$Banner$BannerAdType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Banner$BannerAdType forNumber(int i) {
        if (i == 1) {
            return XHTML_TEXT_AD;
        }
        if (i == 2) {
            return XHTML_BANNER_AD;
        }
        if (i == 3) {
            return JAVASCRIPT_AD;
        }
        if (i != 4) {
            return null;
        }
        return IFRAME;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0O0;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Banner$BannerAdType valueOf(int i) {
        return forNumber(i);
    }
}
