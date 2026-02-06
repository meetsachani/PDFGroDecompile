package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1677OooO0Oo;
import oOOO0O0O.o000oOoo.C1684OooOO0o;
import oOOO0O0O.o000oOoo.C1699OooOoOO;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1701OooOoo0;

public enum DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic implements C1699OooOoOO {
    NONE(0),
    SET(1),
    ALIAS(2);
    
    public static final int ALIAS_VALUE = 2;
    public static final int NONE_VALUE = 0;
    public static final int SET_VALUE = 1;
    private static final C1701OooOoo0 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C1677OooO0Oo(17);
    }

    private DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic(int i) {
        this.value = i;
    }

    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic forNumber(int i) {
        if (i == 0) {
            return NONE;
        }
        if (i == 1) {
            return SET;
        }
        if (i != 2) {
            return null;
        }
        return ALIAS;
    }

    public static C1701OooOoo0 internalGetValueMap() {
        return internalValueMap;
    }

    public static C1700OooOoo internalGetVerifier() {
        return C1684OooOO0o.OooO0oo;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic valueOf(int i) {
        return forNumber(i);
    }
}
