package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o0Oo0oo extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final o0Oo0oo DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER = null;
    public static final int VER_FIELD_NUMBER = 2;
    private String id_ = "";
    private String ver_ = "";

    static {
        o0Oo0oo o0oo0oo = new o0Oo0oo();
        DEFAULT_INSTANCE = o0oo0oo;
        C5705OooOooO.registerDefaultInstance(o0Oo0oo.class, o0oo0oo);
    }

    public static o0OOO0o DxDJysLV5r() {
        return (o0OOO0o) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(o0Oo0oo o0oo0oo, String str) {
        o0oo0oo.getClass();
        o0oo0oo.id_ = str;
    }

    public static void Wja3o2vx62(o0Oo0oo o0oo0oo, String str) {
        o0oo0oo.getClass();
        o0oo0oo.ver_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o0Oo0oo();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"id_", "ver_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o0Oo0oo.class) {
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
