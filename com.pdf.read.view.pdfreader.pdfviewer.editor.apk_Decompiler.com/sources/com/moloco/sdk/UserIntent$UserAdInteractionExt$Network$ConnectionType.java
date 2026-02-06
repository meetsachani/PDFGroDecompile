package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum UserIntent$UserAdInteractionExt$Network$ConnectionType implements C6132Oooo {
    UNKNOWN(0),
    WIFI(1),
    CELLULAR(2),
    UNRECOGNIZED(-1);
    
    public static final int CELLULAR_VALUE = 2;
    public static final int UNKNOWN_VALUE = 0;
    public static final int WIFI_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(12);
    }

    private UserIntent$UserAdInteractionExt$Network$ConnectionType(int i) {
        this.value = i;
    }

    public static UserIntent$UserAdInteractionExt$Network$ConnectionType forNumber(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return WIFI;
        }
        if (i != 2) {
            return null;
        }
        return CELLULAR;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.OooO0Oo;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static UserIntent$UserAdInteractionExt$Network$ConnectionType valueOf(int i) {
        return forNumber(i);
    }
}
