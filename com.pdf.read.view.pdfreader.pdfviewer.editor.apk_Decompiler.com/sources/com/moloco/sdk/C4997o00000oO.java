package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.o00000oO  reason: case insensitive filesystem */
public final class C4997o00000oO extends C5705OooOooO implements o000OOo {
    public static final int ADAPTER_VER_FIELD_NUMBER = 2;
    public static final int CORE_VER_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final C4997o00000oO DEFAULT_INSTANCE;
    private static volatile o00000O PARSER;
    private String adapterVer_ = "";
    private String coreVer_ = "";

    static {
        C4997o00000oO o00000oo = new C4997o00000oO();
        DEFAULT_INSTANCE = o00000oo;
        C5705OooOooO.registerDefaultInstance(C4997o00000oO.class, o00000oo);
    }

    public static void HISPj7KHQ7(C4997o00000oO o00000oo) {
        o00000oo.getClass();
        o00000oo.coreVer_ = BuildConfig.SDK_VERSION_NAME;
    }

    public static o0000Ooo eyd3OXAZgV() {
        return (o0000Ooo) DEFAULT_INSTANCE.createBuilder();
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4997o00000oO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"coreVer_", "adapterVer_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4997o00000oO.class) {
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
