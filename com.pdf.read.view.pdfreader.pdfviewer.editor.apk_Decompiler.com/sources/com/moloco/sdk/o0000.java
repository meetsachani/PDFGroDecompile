package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o0000 extends C5705OooOooO implements o000OOo {
    public static final int CARRIER_FIELD_NUMBER = 2;
    public static final int CONNECTION_TYPE_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final o0000 DEFAULT_INSTANCE;
    private static volatile o00000O PARSER;
    private String carrier_ = "";
    private int connectionType_;

    static {
        o0000 o0000 = new o0000();
        DEFAULT_INSTANCE = o0000;
        C5705OooOooO.registerDefaultInstance(o0000.class, o0000);
    }

    public static C4998o00000oo DxDJysLV5r() {
        return (C4998o00000oo) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(o0000 o0000, String str) {
        o0000.getClass();
        o0000.carrier_ = str;
    }

    public static void Wja3o2vx62(o0000 o0000, UserIntent$UserAdInteractionExt$Network$ConnectionType userIntent$UserAdInteractionExt$Network$ConnectionType) {
        o0000.getClass();
        o0000.connectionType_ = userIntent$UserAdInteractionExt$Network$ConnectionType.getNumber();
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o0000();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"connectionType_", "carrier_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o0000.class) {
                        try {
                            o00000o = PARSER;
                            if (o00000o == null) {
                                o00000o = new C6136Oooo0OO(DEFAULT_INSTANCE);
                                PARSER = o00000o;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return o00000o;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
