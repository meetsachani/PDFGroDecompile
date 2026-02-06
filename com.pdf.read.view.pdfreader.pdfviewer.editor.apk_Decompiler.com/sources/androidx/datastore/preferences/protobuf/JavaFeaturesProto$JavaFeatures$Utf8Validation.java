package androidx.datastore.preferences.protobuf;

import oOOO0O0O.o000oOoo.C1677OooO0Oo;
import oOOO0O0O.o000oOoo.C1684OooOO0o;
import oOOO0O0O.o000oOoo.C1699OooOoOO;
import oOOO0O0O.o000oOoo.C1700OooOoo;
import oOOO0O0O.o000oOoo.C1701OooOoo0;

public enum JavaFeaturesProto$JavaFeatures$Utf8Validation implements C1699OooOoOO {
    UTF8_VALIDATION_UNKNOWN(0),
    DEFAULT(1),
    VERIFY(2);
    
    public static final int DEFAULT_VALUE = 1;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final int VERIFY_VALUE = 2;
    private static final C1701OooOoo0 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C1677OooO0Oo(21);
    }

    private JavaFeaturesProto$JavaFeatures$Utf8Validation(int i) {
        this.value = i;
    }

    public static JavaFeaturesProto$JavaFeatures$Utf8Validation forNumber(int i) {
        if (i == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i == 1) {
            return DEFAULT;
        }
        if (i != 2) {
            return null;
        }
        return VERIFY;
    }

    public static C1701OooOoo0 internalGetValueMap() {
        return internalValueMap;
    }

    public static C1700OooOoo internalGetVerifier() {
        return C1684OooOO0o.OooOO0o;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static JavaFeaturesProto$JavaFeatures$Utf8Validation valueOf(int i) {
        return forNumber(i);
    }
}
