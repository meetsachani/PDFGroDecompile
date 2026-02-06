package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidToken$ClientBidTokenComponents$Device$Orientation implements C6132Oooo {
    UNKNOWN(0),
    PORTRAIT(1),
    LANDSCAPE(2),
    UNRECOGNIZED(-1);
    
    public static final int LANDSCAPE_VALUE = 2;
    public static final int PORTRAIT_VALUE = 1;
    public static final int UNKNOWN_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(2);
    }

    private BidToken$ClientBidTokenComponents$Device$Orientation(int i) {
        this.value = i;
    }

    public static BidToken$ClientBidTokenComponents$Device$Orientation forNumber(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return PORTRAIT;
        }
        if (i != 2) {
            return null;
        }
        return LANDSCAPE;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.DxDJysLV5r;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BidToken$ClientBidTokenComponents$Device$Orientation valueOf(int i) {
        return forNumber(i);
    }
}
