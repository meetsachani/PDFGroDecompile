package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$PodSequence implements C6132Oooo {
    POD_SEQUENCE_ANY(0),
    POD_SEQUENCE_LAST(-1),
    POD_SEQUENCE_FIRST(1);
    
    public static final int POD_SEQUENCE_ANY_VALUE = 0;
    public static final int POD_SEQUENCE_FIRST_VALUE = 1;
    public static final int POD_SEQUENCE_LAST_VALUE = -1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(22);
    }

    private BidRequest$SdkBidRequest$Imp$PodSequence(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$PodSequence forNumber(int i) {
        if (i == -1) {
            return POD_SEQUENCE_LAST;
        }
        if (i == 0) {
            return POD_SEQUENCE_ANY;
        }
        if (i != 1) {
            return null;
        }
        return POD_SEQUENCE_FIRST;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOOO;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$PodSequence valueOf(int i) {
        return forNumber(i);
    }
}
