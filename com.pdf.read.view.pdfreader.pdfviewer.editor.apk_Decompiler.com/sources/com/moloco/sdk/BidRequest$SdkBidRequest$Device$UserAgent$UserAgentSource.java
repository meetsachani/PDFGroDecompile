package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource implements C6132Oooo {
    UNKNOWN_SOURCE(0),
    CLIENT_HINTS_LOW_ENTROPY(1),
    CLIENT_HINTS_HIGH_ENTROPY(2),
    USER_AGENT_STRING(3);
    
    public static final int CLIENT_HINTS_HIGH_ENTROPY_VALUE = 2;
    public static final int CLIENT_HINTS_LOW_ENTROPY_VALUE = 1;
    public static final int UNKNOWN_SOURCE_VALUE = 0;
    public static final int USER_AGENT_STRING_VALUE = 3;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(4);
    }

    private BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_SOURCE;
        }
        if (i == 1) {
            return CLIENT_HINTS_LOW_ENTROPY;
        }
        if (i == 2) {
            return CLIENT_HINTS_HIGH_ENTROPY;
        }
        if (i != 3) {
            return null;
        }
        return USER_AGENT_STRING;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.R7N8DF4OVS;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$UserAgent$UserAgentSource valueOf(int i) {
        return forNumber(i);
    }
}
