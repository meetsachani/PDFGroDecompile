package com.google.api;

import oOOO0O0O.o0Ooo0o.C5357HISPj7KHQ7;
import oOOO0O0O.o0Ooo0o.C5358Wja3o2vx62;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum LabelDescriptor$ValueType implements C6132Oooo {
    STRING(0),
    BOOL(1),
    INT64(2),
    UNRECOGNIZED(-1);
    
    public static final int BOOL_VALUE = 1;
    public static final int INT64_VALUE = 2;
    public static final int STRING_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C5357HISPj7KHQ7(3);
    }

    private LabelDescriptor$ValueType(int i) {
        this.value = i;
    }

    public static LabelDescriptor$ValueType forNumber(int i) {
        if (i == 0) {
            return STRING;
        }
        if (i == 1) {
            return BOOL;
        }
        if (i != 2) {
            return null;
        }
        return INT64;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C5358Wja3o2vx62.BsUTWEAMAI;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static LabelDescriptor$ValueType valueOf(int i) {
        return forNumber(i);
    }
}
