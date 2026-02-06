package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState implements C6132Oooo {
    SILENT(0),
    VIBRATE(1),
    NORMAL(2),
    UNRECOGNIZED(-1);
    
    public static final int NORMAL_VALUE = 2;
    public static final int SILENT_VALUE = 0;
    public static final int VIBRATE_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(0);
    }

    private BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState(int i) {
        this.value = i;
    }

    public static BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState forNumber(int i) {
        if (i == 0) {
            return SILENT;
        }
        if (i == 1) {
            return VIBRATE;
        }
        if (i != 2) {
            return null;
        }
        return NORMAL;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.Wja3o2vx62;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BidToken$ClientBidTokenComponents$AudioInfo$MuteSwitchState valueOf(int i) {
        return forNumber(i);
    }
}
