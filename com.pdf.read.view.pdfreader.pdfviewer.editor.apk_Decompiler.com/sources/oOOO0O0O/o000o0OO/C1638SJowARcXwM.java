package oOOO0O0O.o000o0oO;

import androidx.datastore.preferences.PreferencesProto$Value$ValueCase;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.C0353OooO0Oo;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o000oOoo.C1692OooOo;
import oOOO0O0O.o000oOoo.C1698OooOoO0;
import oOOO0O0O.o000oOoo.C1724OoooOoo;
import oOOO0O0O.o000oOoo.C1728OooooOO;

/* renamed from: oOOO0O0O.o000o0oO.SJowARcXwM  reason: case insensitive filesystem */
public final class C1638SJowARcXwM extends C0353OooO0Oo {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C1638SJowARcXwM DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile C1724OoooOoo PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C1638SJowARcXwM sJowARcXwM = new C1638SJowARcXwM();
        DEFAULT_INSTANCE = sJowARcXwM;
        C0353OooO0Oo.OooO0OO(C1638SJowARcXwM.class, sJowARcXwM);
    }

    public static void OooO(C1638SJowARcXwM sJowARcXwM, double d) {
        sJowARcXwM.valueCase_ = 7;
        sJowARcXwM.value_ = Double.valueOf(d);
    }

    public static void OooO0o(C1638SJowARcXwM sJowARcXwM, long j) {
        sJowARcXwM.valueCase_ = 4;
        sJowARcXwM.value_ = Long.valueOf(j);
    }

    public static void OooO0oO(C1638SJowARcXwM sJowARcXwM, String str) {
        sJowARcXwM.getClass();
        str.getClass();
        sJowARcXwM.valueCase_ = 5;
        sJowARcXwM.value_ = str;
    }

    public static void OooO0oo(C1638SJowARcXwM sJowARcXwM, C1637R7N8DF4OVS r7n8df4ovs) {
        sJowARcXwM.getClass();
        sJowARcXwM.value_ = r7n8df4ovs;
        sJowARcXwM.valueCase_ = 6;
    }

    public static void OooOO0(C1638SJowARcXwM sJowARcXwM, ByteString byteString) {
        sJowARcXwM.getClass();
        byteString.getClass();
        sJowARcXwM.valueCase_ = 8;
        sJowARcXwM.value_ = byteString;
    }

    public static void OooOO0O(C1638SJowARcXwM sJowARcXwM, boolean z) {
        sJowARcXwM.valueCase_ = 1;
        sJowARcXwM.value_ = Boolean.valueOf(z);
    }

    public static void OooOO0o(C1638SJowARcXwM sJowARcXwM, float f) {
        sJowARcXwM.valueCase_ = 2;
        sJowARcXwM.value_ = Float.valueOf(f);
    }

    public static void OooOOO0(C1638SJowARcXwM sJowARcXwM, int i) {
        sJowARcXwM.valueCase_ = 3;
        sJowARcXwM.value_ = Integer.valueOf(i);
    }

    public static C1638SJowARcXwM OooOOOo() {
        return DEFAULT_INSTANCE;
    }

    public static C1640cWbN6pumKk OooOo() {
        C1638SJowARcXwM sJowARcXwM = DEFAULT_INSTANCE;
        sJowARcXwM.getClass();
        return (C1640cWbN6pumKk) ((C1692OooOo) sJowARcXwM.DxDJysLV5r(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public final Object DxDJysLV5r(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        switch (C1635HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C1638SJowARcXwM();
            case 2:
                return new C1692OooOo(DEFAULT_INSTANCE);
            case 3:
                return new C1728OooooOO(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C1637R7N8DF4OVS.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                C1724OoooOoo ooooOoo = PARSER;
                if (ooooOoo == null) {
                    synchronized (C1638SJowARcXwM.class) {
                        try {
                            ooooOoo = PARSER;
                            if (ooooOoo == null) {
                                ooooOoo = new C1698OooOoO0(DEFAULT_INSTANCE);
                                PARSER = ooooOoo;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return ooooOoo;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean OooOOO() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final ByteString OooOOOO() {
        return this.valueCase_ == 8 ? (ByteString) this.value_ : ByteString.EMPTY;
    }

    public final float OooOOo() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final double OooOOo0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final int OooOOoo() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final String OooOo0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final long OooOo00() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0;
    }

    public final C1637R7N8DF4OVS OooOo0O() {
        return this.valueCase_ == 6 ? (C1637R7N8DF4OVS) this.value_ : C1637R7N8DF4OVS.OooO0oO();
    }

    public final PreferencesProto$Value$ValueCase OooOo0o() {
        return PreferencesProto$Value$ValueCase.forNumber(this.valueCase_);
    }
}
