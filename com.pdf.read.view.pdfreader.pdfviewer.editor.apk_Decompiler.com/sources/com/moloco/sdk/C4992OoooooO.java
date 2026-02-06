package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OoooooO  reason: case insensitive filesystem */
public final class C4992OoooooO extends C5705OooOooO implements o000OOo {
    public static final int COUNT_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final C4992OoooooO DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER = null;
    public static final int TAGS_FIELD_NUMBER = 3;
    private int count_;
    private String name_ = "";
    private C6147OoooOOo tags_ = C5705OooOooO.emptyProtobufList();

    static {
        C4992OoooooO ooooooO = new C4992OoooooO();
        DEFAULT_INSTANCE = ooooooO;
        C5705OooOooO.registerDefaultInstance(C4992OoooooO.class, ooooooO);
    }

    public static C4990Oooooo BsUTWEAMAI() {
        return (C4990Oooooo) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(C4992OoooooO ooooooO, Iterable iterable) {
        C6147OoooOOo ooooOOo = ooooooO.tags_;
        if (!ooooOOo.isModifiable()) {
            ooooooO.tags_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        C6163eyd3OXAZgV.addAll(iterable, ooooooO.tags_);
    }

    public static void Wja3o2vx62(C4992OoooooO ooooooO, int i) {
        ooooooO.count_ = i;
    }

    public static void eyd3OXAZgV(C4992OoooooO ooooooO, String str) {
        ooooooO.getClass();
        str.getClass();
        ooooooO.name_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4989OooooOo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4992OoooooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u000b\u0003Ț", new Object[]{"name_", "count_", "tags_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4992OoooooO.class) {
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
