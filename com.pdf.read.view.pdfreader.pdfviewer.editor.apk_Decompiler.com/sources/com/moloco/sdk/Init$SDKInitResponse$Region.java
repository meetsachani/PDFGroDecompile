package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum Init$SDKInitResponse$Region implements C6132Oooo {
    UNKNOWN_REGION(0),
    US(1),
    ASIA(2),
    EU(3),
    LOCAL(4),
    UNIT(5),
    INDIA(6),
    UNRECOGNIZED(-1);
    
    public static final int ASIA_VALUE = 2;
    public static final int EU_VALUE = 3;
    public static final int INDIA_VALUE = 6;
    public static final int LOCAL_VALUE = 4;
    public static final int UNIT_VALUE = 5;
    public static final int UNKNOWN_REGION_VALUE = 0;
    public static final int US_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(7);
    }

    private Init$SDKInitResponse$Region(int i) {
        this.value = i;
    }

    public static Init$SDKInitResponse$Region forNumber(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_REGION;
            case 1:
                return US;
            case 2:
                return ASIA;
            case 3:
                return EU;
            case 4:
                return LOCAL;
            case 5:
                return UNIT;
            case 6:
                return INDIA;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.SJowARcXwM;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Init$SDKInitResponse$Region valueOf(int i) {
        return forNumber(i);
    }
}
