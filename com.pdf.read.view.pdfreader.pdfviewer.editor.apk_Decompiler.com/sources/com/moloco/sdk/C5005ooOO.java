package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.ooOO  reason: case insensitive filesystem */
public final class C5005ooOO extends C5705OooOooO implements o000OOo {
    public static final int COUNTS_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final C5005ooOO DEFAULT_INSTANCE;
    public static final int DURATIONS_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER;
    private C6147OoooOOo counts_ = C5705OooOooO.emptyProtobufList();
    private C6147OoooOOo durations_ = C5705OooOooO.emptyProtobufList();

    static {
        C5005ooOO oooo = new C5005ooOO();
        DEFAULT_INSTANCE = oooo;
        C5705OooOooO.registerDefaultInstance(C5005ooOO.class, oooo);
    }

    public static C4991Oooooo0 DxDJysLV5r() {
        return (C4991Oooooo0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(C5005ooOO oooo, Iterable iterable) {
        C6147OoooOOo ooooOOo = oooo.counts_;
        if (!ooooOOo.isModifiable()) {
            oooo.counts_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        C6163eyd3OXAZgV.addAll(iterable, oooo.counts_);
    }

    public static void Wja3o2vx62(C5005ooOO oooo, Iterable iterable) {
        C6147OoooOOo ooooOOo = oooo.durations_;
        if (!ooooOOo.isModifiable()) {
            oooo.durations_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        C6163eyd3OXAZgV.addAll(iterable, oooo.durations_);
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4989OooooOo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5005ooOO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"counts_", C4992OoooooO.class, "durations_", o0OoOo0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5005ooOO.class) {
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
