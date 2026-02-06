package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1677OooO0Oo;
import oOOO0O0O.o000oOoo.C1684OooOO0o;
import oOOO0O0O.o000oOoo.C1699OooOoOO;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1701OooOoo0;

public enum DescriptorProtos$MethodOptions$IdempotencyLevel implements C1699OooOoOO {
    IDEMPOTENCY_UNKNOWN(0),
    NO_SIDE_EFFECTS(1),
    IDEMPOTENT(2);
    
    public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
    public static final int IDEMPOTENT_VALUE = 2;
    public static final int NO_SIDE_EFFECTS_VALUE = 1;
    private static final C1701OooOoo0 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C1677OooO0Oo(18);
    }

    private DescriptorProtos$MethodOptions$IdempotencyLevel(int i) {
        this.value = i;
    }

    public static DescriptorProtos$MethodOptions$IdempotencyLevel forNumber(int i) {
        if (i == 0) {
            return IDEMPOTENCY_UNKNOWN;
        }
        if (i == 1) {
            return NO_SIDE_EFFECTS;
        }
        if (i != 2) {
            return null;
        }
        return IDEMPOTENT;
    }

    public static C1701OooOoo0 internalGetValueMap() {
        return internalValueMap;
    }

    public static C1700OooOoo internalGetVerifier() {
        return C1684OooOO0o.OooO;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$MethodOptions$IdempotencyLevel valueOf(int i) {
        return forNumber(i);
    }
}
