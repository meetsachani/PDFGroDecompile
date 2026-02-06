package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Video$VideoLinearity implements C6132Oooo {
    LINEAR(1),
    NON_LINEAR(2);
    
    public static final int LINEAR_VALUE = 1;
    public static final int NON_LINEAR_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(28);
    }

    private BidRequest$SdkBidRequest$Imp$Video$VideoLinearity(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$VideoLinearity forNumber(int i) {
        if (i == 1) {
            return LINEAR;
        }
        if (i != 2) {
            return null;
        }
        return NON_LINEAR;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOo0;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$VideoLinearity valueOf(int i) {
        return forNumber(i);
    }
}
