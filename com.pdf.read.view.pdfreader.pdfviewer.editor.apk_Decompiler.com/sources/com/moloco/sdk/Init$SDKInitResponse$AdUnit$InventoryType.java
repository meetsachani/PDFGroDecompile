package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum Init$SDKInitResponse$AdUnit$InventoryType implements C6132Oooo {
    INVALID(0),
    BANNER(1),
    INTERSTITIAL(2),
    NATIVE(3),
    REWARD_VIDEO(4),
    MREC(6),
    UNRECOGNIZED(-1);
    
    public static final int BANNER_VALUE = 1;
    public static final int INTERSTITIAL_VALUE = 2;
    public static final int INVALID_VALUE = 0;
    public static final int MREC_VALUE = 6;
    public static final int NATIVE_VALUE = 3;
    public static final int REWARD_VIDEO_VALUE = 4;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(4);
    }

    private Init$SDKInitResponse$AdUnit$InventoryType(int i) {
        this.value = i;
    }

    public static Init$SDKInitResponse$AdUnit$InventoryType forNumber(int i) {
        if (i == 0) {
            return INVALID;
        }
        if (i == 1) {
            return BANNER;
        }
        if (i == 2) {
            return INTERSTITIAL;
        }
        if (i == 3) {
            return NATIVE;
        }
        if (i == 4) {
            return REWARD_VIDEO;
        }
        if (i != 6) {
            return null;
        }
        return MREC;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.R7N8DF4OVS;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Init$SDKInitResponse$AdUnit$InventoryType valueOf(int i) {
        return forNumber(i);
    }
}
