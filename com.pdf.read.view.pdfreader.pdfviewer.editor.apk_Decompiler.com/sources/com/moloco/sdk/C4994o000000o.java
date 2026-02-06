package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.o000000o  reason: case insensitive filesystem */
public final class C4994o000000o extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4994o000000o DEFAULT_INSTANCE;
    private static volatile o00000O PARSER = null;
    public static final int POS_FIELD_NUMBER = 2;
    public static final int SIZE_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private C4999o0000oo pos_;
    private o0000O0 size_;
    private int type_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.o000000o, com.google.protobuf.OooOooO] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(C4994o000000o.class, oooOooO);
    }

    public static o000000O BsUTWEAMAI() {
        return (o000000O) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(C4994o000000o o000000o, C4999o0000oo o0000oo) {
        o000000o.getClass();
        o000000o.pos_ = o0000oo;
    }

    public static void Wja3o2vx62(C4994o000000o o000000o, o0000O0 o0000o0) {
        o000000o.getClass();
        o000000o.size_ = o0000o0;
    }

    public static void eyd3OXAZgV(C4994o000000o o000000o, UserIntent$UserAdInteractionExt$Button$Type userIntent$UserAdInteractionExt$Button$Type) {
        o000000o.getClass();
        o000000o.type_ = userIntent$UserAdInteractionExt$Button$Type.getNumber();
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\t\u0003\t", new Object[]{"type_", "pos_", "size_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4994o000000o.class) {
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
