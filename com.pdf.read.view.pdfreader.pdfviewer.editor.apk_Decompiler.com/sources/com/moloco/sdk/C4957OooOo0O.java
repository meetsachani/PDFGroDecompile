package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooOo0O  reason: case insensitive filesystem */
public final class C4957OooOo0O extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4957OooOo0O DEFAULT_INSTANCE;
    public static final int IMP_COUNTS_FIELD_NUMBER = 4;
    public static final int LAST_IMP_TS_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_START_TS_FIELD_NUMBER = 3;
    private C4956OooOo0 impCounts_;
    private long lastImpTs_;
    private String sessionId_ = "";
    private long sessionStartTs_;

    static {
        C4957OooOo0O oooOo0O = new C4957OooOo0O();
        DEFAULT_INSTANCE = oooOo0O;
        C5705OooOooO.registerDefaultInstance(C4957OooOo0O.class, oooOo0O);
    }

    public static void DxDJysLV5r(C4957OooOo0O oooOo0O, long j) {
        oooOo0O.sessionStartTs_ = j;
    }

    public static void HISPj7KHQ7(C4957OooOo0O oooOo0O, C4956OooOo0 oooOo0) {
        oooOo0O.getClass();
        oooOo0.getClass();
        oooOo0O.impCounts_ = oooOo0;
    }

    public static C4955OooOOoo R7N8DF4OVS() {
        return (C4955OooOOoo) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C4957OooOo0O oooOo0O, long j) {
        oooOo0O.lastImpTs_ = j;
    }

    public static void eyd3OXAZgV(C4957OooOo0O oooOo0O, String str) {
        oooOo0O.getClass();
        str.getClass();
        oooOo0O.sessionId_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4957OooOo0O();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\t", new Object[]{"sessionId_", "lastImpTs_", "sessionStartTs_", "impCounts_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4957OooOo0O.class) {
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
