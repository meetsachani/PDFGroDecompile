package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o00000OO extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final o00000OO DEFAULT_INSTANCE;
    public static final int MODEL_FIELD_NUMBER = 3;
    public static final int OS_FIELD_NUMBER = 1;
    public static final int OS_VER_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER = null;
    public static final int SCREEN_SCALE_FIELD_NUMBER = 4;
    private String model_ = "";
    private String osVer_ = "";
    private int os_;
    private float screenScale_;

    static {
        o00000OO o00000oo = new o00000OO();
        DEFAULT_INSTANCE = o00000oo;
        C5705OooOooO.registerDefaultInstance(o00000OO.class, o00000oo);
    }

    public static void DxDJysLV5r(o00000OO o00000oo, float f) {
        o00000oo.screenScale_ = f;
    }

    public static void HISPj7KHQ7(o00000OO o00000oo, String str) {
        o00000oo.getClass();
        o00000oo.model_ = str;
    }

    public static o00000O R7N8DF4OVS() {
        return (o00000O) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(o00000OO o00000oo, UserIntent$UserAdInteractionExt$Device$OsType userIntent$UserAdInteractionExt$Device$OsType) {
        o00000oo.getClass();
        o00000oo.os_ = userIntent$UserAdInteractionExt$Device$OsType.getNumber();
    }

    public static void eyd3OXAZgV(o00000OO o00000oo, String str) {
        o00000oo.getClass();
        o00000oo.osVer_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o00000OO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004\u0001", new Object[]{"os_", "osVer_", "model_", "screenScale_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o00000OO.class) {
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
