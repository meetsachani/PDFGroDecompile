package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$CompanionType implements C6132Oooo {
    STATIC(1),
    HTML(2),
    COMPANION_IFRAME(3);
    
    public static final int COMPANION_IFRAME_VALUE = 3;
    public static final int HTML_VALUE = 2;
    public static final int STATIC_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(11);
    }

    private BidRequest$SdkBidRequest$Imp$CompanionType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$CompanionType forNumber(int i) {
        if (i == 1) {
            return STATIC;
        }
        if (i == 2) {
            return HTML;
        }
        if (i != 3) {
            return null;
        }
        return COMPANION_IFRAME;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0Oo;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$CompanionType valueOf(int i) {
        return forNumber(i);
    }
}
