package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum Init$SDKInitResponse$SupportedNetworks implements C6132Oooo {
    UNKNOWN(0),
    MAX(1),
    LEVEL_PLAY(2),
    UNRECOGNIZED(-1);
    
    public static final int LEVEL_PLAY_VALUE = 2;
    public static final int MAX_VALUE = 1;
    public static final int UNKNOWN_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(8);
    }

    private Init$SDKInitResponse$SupportedNetworks(int i) {
        this.value = i;
    }

    public static Init$SDKInitResponse$SupportedNetworks forNumber(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return MAX;
        }
        if (i != 2) {
            return null;
        }
        return LEVEL_PLAY;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.OyIbF7L6XB;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Init$SDKInitResponse$SupportedNetworks valueOf(int i) {
        return forNumber(i);
    }
}
