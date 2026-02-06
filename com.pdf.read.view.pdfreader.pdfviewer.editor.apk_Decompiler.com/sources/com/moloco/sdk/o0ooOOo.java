package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o0ooOOo extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final o0ooOOo DEFAULT_INSTANCE;
    public static final int FAILURE_FIELD_NUMBER = 2;
    public static final int LATENCY_MS_FIELD_NUMBER = 3;
    private static volatile o00000O PARSER = null;
    public static final int SUCCESS_FIELD_NUMBER = 1;
    private int bitField0_;
    private int initStatusCase_ = 0;
    private Object initStatus_;
    private long latencyMs_;

    static {
        o0ooOOo o0ooooo = new o0ooOOo();
        DEFAULT_INSTANCE = o0ooooo;
        C5705OooOooO.registerDefaultInstance(o0ooOOo.class, o0ooooo);
    }

    public static C5003o0ooOO0 BsUTWEAMAI() {
        return (C5003o0ooOO0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(o0ooOOo o0ooooo, oo000o oo000o) {
        o0ooooo.getClass();
        oo000o.getClass();
        o0ooooo.initStatus_ = oo000o;
        o0ooooo.initStatusCase_ = 2;
    }

    public static void Wja3o2vx62(o0ooOOo o0ooooo, long j) {
        o0ooooo.bitField0_ |= 1;
        o0ooooo.latencyMs_ = j;
    }

    public static void eyd3OXAZgV(o0ooOOo o0ooooo, o00oO0O o00oo0o) {
        o0ooooo.getClass();
        o00oo0o.getClass();
        o0ooooo.initStatus_ = o00oo0o;
        o0ooooo.initStatusCase_ = 1;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4989OooooOo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o0ooOOo();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003ဃ\u0000", new Object[]{"initStatus_", "initStatusCase_", "bitField0_", o00oO0O.class, oo000o.class, "latencyMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o0ooOOo.class) {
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
