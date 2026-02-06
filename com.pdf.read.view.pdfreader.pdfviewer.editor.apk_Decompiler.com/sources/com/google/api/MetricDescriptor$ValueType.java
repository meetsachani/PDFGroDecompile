package com.google.api;

import oOOO0O0O.o0Ooo0o.C5357HISPj7KHQ7;
import oOOO0O0O.o0Ooo0o.C5358Wja3o2vx62;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum MetricDescriptor$ValueType implements C6132Oooo {
    VALUE_TYPE_UNSPECIFIED(0),
    BOOL(1),
    INT64(2),
    DOUBLE(3),
    STRING(4),
    DISTRIBUTION(5),
    MONEY(6),
    UNRECOGNIZED(-1);
    
    public static final int BOOL_VALUE = 1;
    public static final int DISTRIBUTION_VALUE = 5;
    public static final int DOUBLE_VALUE = 3;
    public static final int INT64_VALUE = 2;
    public static final int MONEY_VALUE = 6;
    public static final int STRING_VALUE = 4;
    public static final int VALUE_TYPE_UNSPECIFIED_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C5357HISPj7KHQ7(6);
    }

    private MetricDescriptor$ValueType(int i) {
        this.value = i;
    }

    public static MetricDescriptor$ValueType forNumber(int i) {
        switch (i) {
            case 0:
                return VALUE_TYPE_UNSPECIFIED;
            case 1:
                return BOOL;
            case 2:
                return INT64;
            case 3:
                return DOUBLE;
            case 4:
                return STRING;
            case 5:
                return DISTRIBUTION;
            case 6:
                return MONEY;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C5358Wja3o2vx62.SJowARcXwM;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static MetricDescriptor$ValueType valueOf(int i) {
        return forNumber(i);
    }
}
