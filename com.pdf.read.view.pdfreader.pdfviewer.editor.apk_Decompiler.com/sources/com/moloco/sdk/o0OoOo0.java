package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o0OoOo0 extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final o0OoOo0 DEFAULT_INSTANCE;
    public static final int ELAPSED_TIME_MILLIS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER = null;
    public static final int TAGS_FIELD_NUMBER = 3;
    private long elapsedTimeMillis_;
    private String name_ = "";
    private C6147OoooOOo tags_ = C5705OooOooO.emptyProtobufList();

    static {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        DEFAULT_INSTANCE = o0oooo0;
        C5705OooOooO.registerDefaultInstance(o0OoOo0.class, o0oooo0);
    }

    public static C4993Ooooooo BsUTWEAMAI() {
        return (C4993Ooooooo) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(o0OoOo0 o0oooo0, Iterable iterable) {
        C6147OoooOOo ooooOOo = o0oooo0.tags_;
        if (!ooooOOo.isModifiable()) {
            o0oooo0.tags_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        C6163eyd3OXAZgV.addAll(iterable, o0oooo0.tags_);
    }

    public static void Wja3o2vx62(o0OoOo0 o0oooo0, long j) {
        o0oooo0.elapsedTimeMillis_ = j;
    }

    public static void eyd3OXAZgV(o0OoOo0 o0oooo0, String str) {
        o0oooo0.getClass();
        str.getClass();
        o0oooo0.name_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4989OooooOo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o0OoOo0();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0003\u0003Ț", new Object[]{"name_", "elapsedTimeMillis_", "tags_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o0OoOo0.class) {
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
