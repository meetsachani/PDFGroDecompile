package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType implements C6132Oooo {
    CONTENT(1),
    SOCIAL(2),
    PRODUCT(3);
    
    public static final int CONTENT_VALUE = 1;
    public static final int PRODUCT_VALUE = 3;
    public static final int SOCIAL_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(17);
    }

    private BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType forNumber(int i) {
        if (i == 1) {
            return CONTENT;
        }
        if (i == 2) {
            return SOCIAL;
        }
        if (i != 3) {
            return null;
        }
        return PRODUCT;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOO0;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$ContextType valueOf(int i) {
        return forNumber(i);
    }
}
