package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1677OooO0Oo;
import oOOO0O0O.o000oOoo.C1684OooOO0o;
import oOOO0O0O.o000oOoo.C1699OooOoOO;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1701OooOoo0;

public enum DescriptorProtos$ExtensionRangeOptions$VerificationState implements C1699OooOoOO {
    DECLARATION(0),
    UNVERIFIED(1);
    
    public static final int DECLARATION_VALUE = 0;
    public static final int UNVERIFIED_VALUE = 1;
    private static final C1701OooOoo0 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C1677OooO0Oo(3);
    }

    private DescriptorProtos$ExtensionRangeOptions$VerificationState(int i) {
        this.value = i;
    }

    public static DescriptorProtos$ExtensionRangeOptions$VerificationState forNumber(int i) {
        if (i == 0) {
            return DECLARATION;
        }
        if (i != 1) {
            return null;
        }
        return UNVERIFIED;
    }

    public static C1701OooOoo0 internalGetValueMap() {
        return internalValueMap;
    }

    public static C1700OooOoo internalGetVerifier() {
        return C1684OooOO0o.eyd3OXAZgV;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$ExtensionRangeOptions$VerificationState valueOf(int i) {
        return forNumber(i);
    }
}
