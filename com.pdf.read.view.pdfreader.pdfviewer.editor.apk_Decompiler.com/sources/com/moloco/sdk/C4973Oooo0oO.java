package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.Oooo0oO  reason: case insensitive filesystem */
public final class C4973Oooo0oO extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4973Oooo0oO DEFAULT_INSTANCE;
    public static final int EVENT_ID_FIELD_NUMBER = 2;
    public static final int LEVELPLAY_FIELD_NUMBER = 4;
    public static final int MAX_FIELD_NUMBER = 3;
    private static volatile o00000O PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private String eventId_ = "";
    private int platformCase_ = 0;
    private Object platform_;
    private String sessionId_ = "";

    static {
        C4973Oooo0oO oooo0oO = new C4973Oooo0oO();
        DEFAULT_INSTANCE = oooo0oO;
        C5705OooOooO.registerDefaultInstance(C4973Oooo0oO.class, oooo0oO);
    }

    public static void DxDJysLV5r(C4973Oooo0oO oooo0oO, String str) {
        oooo0oO.getClass();
        str.getClass();
        oooo0oO.sessionId_ = str;
    }

    public static void HISPj7KHQ7(C4973Oooo0oO oooo0oO, String str) {
        oooo0oO.getClass();
        str.getClass();
        oooo0oO.eventId_ = str;
    }

    public static C4971Oooo0o R7N8DF4OVS() {
        return (C4971Oooo0o) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C4973Oooo0oO oooo0oO, C4976OoooO0 ooooO0) {
        oooo0oO.getClass();
        ooooO0.getClass();
        oooo0oO.platform_ = ooooO0;
        oooo0oO.platformCase_ = 4;
    }

    public static void eyd3OXAZgV(C4973Oooo0oO oooo0oO, C4975OoooO ooooO) {
        oooo0oO.getClass();
        ooooO.getClass();
        oooo0oO.platform_ = ooooO;
        oooo0oO.platformCase_ = 3;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4972Oooo0o0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4973Oooo0oO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003<\u0000\u0004<\u0000", new Object[]{"platform_", "platformCase_", "sessionId_", "eventId_", C4975OoooO.class, C4976OoooO0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4973Oooo0oO.class) {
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

    public final String getEventId() {
        return this.eventId_;
    }
}
