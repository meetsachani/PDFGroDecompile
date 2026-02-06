package com.google.api;

import oOOO0O0O.o0Ooo0o.C5357HISPj7KHQ7;
import oOOO0O0O.o0Ooo0o.C5358Wja3o2vx62;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum ResourceDescriptor$History implements C6132Oooo {
    HISTORY_UNSPECIFIED(0),
    ORIGINALLY_SINGLE_PATTERN(1),
    FUTURE_MULTI_PATTERN(2),
    UNRECOGNIZED(-1);
    
    public static final int FUTURE_MULTI_PATTERN_VALUE = 2;
    public static final int HISTORY_UNSPECIFIED_VALUE = 0;
    public static final int ORIGINALLY_SINGLE_PATTERN_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C5357HISPj7KHQ7(8);
    }

    private ResourceDescriptor$History(int i) {
        this.value = i;
    }

    public static ResourceDescriptor$History forNumber(int i) {
        if (i == 0) {
            return HISTORY_UNSPECIFIED;
        }
        if (i == 1) {
            return ORIGINALLY_SINGLE_PATTERN;
        }
        if (i != 2) {
            return null;
        }
        return FUTURE_MULTI_PATTERN;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C5358Wja3o2vx62.OooO00o;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static ResourceDescriptor$History valueOf(int i) {
        return forNumber(i);
    }
}
