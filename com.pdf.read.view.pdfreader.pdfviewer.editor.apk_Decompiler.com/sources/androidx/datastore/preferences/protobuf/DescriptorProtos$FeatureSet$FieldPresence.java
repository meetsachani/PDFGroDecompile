package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1677OooO0Oo;
import oOOO0O0O.o000oOoo.C1684OooOO0o;
import oOOO0O0O.o000oOoo.C1699OooOoOO;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1701OooOoo0;

public enum DescriptorProtos$FeatureSet$FieldPresence implements C1699OooOoOO {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);
    
    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final C1701OooOoo0 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C1677OooO0Oo(5);
    }

    private DescriptorProtos$FeatureSet$FieldPresence(int i) {
        this.value = i;
    }

    public static DescriptorProtos$FeatureSet$FieldPresence forNumber(int i) {
        if (i == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i == 1) {
            return EXPLICIT;
        }
        if (i == 2) {
            return IMPLICIT;
        }
        if (i != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    public static C1701OooOoo0 internalGetValueMap() {
        return internalValueMap;
    }

    public static C1700OooOoo internalGetVerifier() {
        return C1684OooOO0o.BsUTWEAMAI;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$FieldPresence valueOf(int i) {
        return forNumber(i);
    }
}
