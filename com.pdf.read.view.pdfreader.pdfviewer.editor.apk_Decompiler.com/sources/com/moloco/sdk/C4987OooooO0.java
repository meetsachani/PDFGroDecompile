package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooooO0  reason: case insensitive filesystem */
public final class C4987OooooO0 extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4987OooooO0 DEFAULT_INSTANCE;
    public static final int ENABLED_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER = null;
    public static final int POLLING_INTERVAL_SECONDS_FIELD_NUMBER = 3;
    public static final int URL_FIELD_NUMBER = 2;
    private boolean enabled_;
    private int pollingIntervalSeconds_;
    private String url_ = "";

    static {
        C4987OooooO0 oooooO0 = new C4987OooooO0();
        DEFAULT_INSTANCE = oooooO0;
        C5705OooOooO.registerDefaultInstance(C4987OooooO0.class, oooooO0);
    }

    public static C4987OooooO0 Wja3o2vx62() {
        return DEFAULT_INSTANCE;
    }

    public final String DxDJysLV5r() {
        return this.url_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4979OoooOO0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4987OooooO0();
            case 2:
                return new R7N8DF4OVS(16);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002Ȉ\u0003\u0004", new Object[]{"enabled_", "url_", "pollingIntervalSeconds_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4987OooooO0.class) {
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

    public final int eyd3OXAZgV() {
        return this.pollingIntervalSeconds_;
    }
}
