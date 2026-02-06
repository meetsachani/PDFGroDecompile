package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooO0o0  reason: case insensitive filesystem */
public final class C4948OooO0o0 extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4948OooO0o0 DEFAULT_INSTANCE;
    public static final int DNT_FIELD_NUMBER = 2;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER;
    private int bitField0_;
    private boolean dnt_;
    private String id_ = "";

    static {
        C4948OooO0o0 oooO0o0 = new C4948OooO0o0();
        DEFAULT_INSTANCE = oooO0o0;
        C5705OooOooO.registerDefaultInstance(C4948OooO0o0.class, oooO0o0);
    }

    public static C4947OooO0Oo DxDJysLV5r() {
        return (C4947OooO0Oo) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(C4948OooO0o0 oooO0o0, boolean z) {
        oooO0o0.bitField0_ |= 2;
        oooO0o0.dnt_ = z;
    }

    public static void Wja3o2vx62(C4948OooO0o0 oooO0o0, String str) {
        oooO0o0.getClass();
        oooO0o0.bitField0_ |= 1;
        oooO0o0.id_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4948OooO0o0();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဇ\u0001", new Object[]{"bitField0_", "id_", "dnt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4948OooO0o0.class) {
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
