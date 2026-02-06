package com.google.protobuf;

import oOOO0O0O.o0o00oo0.C6120OooOOo0;
import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum DescriptorProtos$FileOptions$OptimizeMode implements C6132Oooo {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);
    
    public static final int CODE_SIZE_VALUE = 2;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final int SPEED_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C6120OooOOo0();
    }

    private DescriptorProtos$FileOptions$OptimizeMode(int i) {
        this.value = i;
    }

    public static DescriptorProtos$FileOptions$OptimizeMode forNumber(int i) {
        if (i == 1) {
            return SPEED;
        }
        if (i == 2) {
            return CODE_SIZE;
        }
        if (i != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C5693OooOOOo.INSTANCE;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FileOptions$OptimizeMode valueOf(int i) {
        return forNumber(i);
    }
}
