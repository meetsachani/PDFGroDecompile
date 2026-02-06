package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum Init$SDKInitResponse$AdUnit$Native$Type implements C6132Oooo {
    UNKNOWN_TYPE(0),
    LOGO(1),
    IMAGE(2),
    VIDEO(3),
    UNRECOGNIZED(-1);
    
    public static final int IMAGE_VALUE = 2;
    public static final int LOGO_VALUE = 1;
    public static final int UNKNOWN_TYPE_VALUE = 0;
    public static final int VIDEO_VALUE = 3;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(5);
    }

    private Init$SDKInitResponse$AdUnit$Native$Type(int i) {
        this.value = i;
    }

    public static Init$SDKInitResponse$AdUnit$Native$Type forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_TYPE;
        }
        if (i == 1) {
            return LOGO;
        }
        if (i == 2) {
            return IMAGE;
        }
        if (i != 3) {
            return null;
        }
        return VIDEO;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.cWbN6pumKk;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Init$SDKInitResponse$AdUnit$Native$Type valueOf(int i) {
        return forNumber(i);
    }
}
