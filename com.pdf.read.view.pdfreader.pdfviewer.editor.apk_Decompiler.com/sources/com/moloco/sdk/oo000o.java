package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class oo000o extends C5705OooOooO implements o000OOo {
    public static final int CLIENT_ERROR_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final oo000o DEFAULT_INSTANCE;
    private static volatile o00000O PARSER = null;
    public static final int SERVER_ERROR_FIELD_NUMBER = 1;
    private int errorTypeCase_ = 0;
    private Object errorType_;

    static {
        oo000o oo000o = new oo000o();
        DEFAULT_INSTANCE = oo000o;
        C5705OooOooO.registerDefaultInstance(oo000o.class, oo000o);
    }

    public static o00O0O DxDJysLV5r() {
        return (o00O0O) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(oo000o oo000o, o00Ooo o00ooo) {
        oo000o.getClass();
        o00ooo.getClass();
        oo000o.errorType_ = o00ooo;
        oo000o.errorTypeCase_ = 2;
    }

    public static void Wja3o2vx62(oo000o oo000o, C5002o00ooo o00ooo) {
        oo000o.getClass();
        o00ooo.getClass();
        oo000o.errorType_ = o00ooo;
        oo000o.errorTypeCase_ = 1;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4989OooooOo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new oo000o();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"errorType_", "errorTypeCase_", C5002o00ooo.class, o00Ooo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (oo000o.class) {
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
