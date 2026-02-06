package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$SlotPositionInPod implements C6132Oooo {
    SLOT_POSITION_POD_ANY(0),
    SLOT_POSITION_POD_LAST(-1),
    SLOT_POSITION_POD_FIRST(1),
    SLOT_POSITION_POD_FIRST_OR_LAST(2);
    
    public static final int SLOT_POSITION_POD_ANY_VALUE = 0;
    public static final int SLOT_POSITION_POD_FIRST_OR_LAST_VALUE = 2;
    public static final int SLOT_POSITION_POD_FIRST_VALUE = 1;
    public static final int SLOT_POSITION_POD_LAST_VALUE = -1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(25);
    }

    private BidRequest$SdkBidRequest$Imp$SlotPositionInPod(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$SlotPositionInPod forNumber(int i) {
        if (i == -1) {
            return SLOT_POSITION_POD_LAST;
        }
        if (i == 0) {
            return SLOT_POSITION_POD_ANY;
        }
        if (i == 1) {
            return SLOT_POSITION_POD_FIRST;
        }
        if (i != 2) {
            return null;
        }
        return SLOT_POSITION_POD_FIRST_OR_LAST;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOo;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$SlotPositionInPod valueOf(int i) {
        return forNumber(i);
    }
}
