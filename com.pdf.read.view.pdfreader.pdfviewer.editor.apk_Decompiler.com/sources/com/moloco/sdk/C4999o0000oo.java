package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.o0000oo  reason: case insensitive filesystem */
public final class C4999o0000oo extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4999o0000oo DEFAULT_INSTANCE;
    private static volatile o00000O PARSER = null;
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private float x_;
    private float y_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.OooOooO, com.moloco.sdk.o0000oo] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(C4999o0000oo.class, oooOooO);
    }

    public static o0000O00 DxDJysLV5r() {
        return (o0000O00) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(C4999o0000oo o0000oo, float f) {
        o0000oo.x_ = f;
    }

    public static void Wja3o2vx62(C4999o0000oo o0000oo, float f) {
        o0000oo.y_ = f;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0001\u0002\u0001", new Object[]{"x_", "y_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4999o0000oo.class) {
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
