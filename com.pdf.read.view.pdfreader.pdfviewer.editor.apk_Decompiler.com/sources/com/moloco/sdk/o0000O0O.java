package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o0000O0O extends C5705OooOooO implements o000OOo {
    public static final int ADVERTISING_ID_FIELD_NUMBER = 3;
    public static final int APP_BACKGROUNDING_INTERACTION_FIELD_NUMBER = 103;
    public static final int APP_FIELD_NUMBER = 5;
    public static final int APP_FOREGROUNDING_INTERACTION_FIELD_NUMBER = 102;
    public static final int CLICK_INTERACTION_FIELD_NUMBER = 101;
    public static final int CLIENT_TIMESTAMP_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final o0000O0O DEFAULT_INSTANCE;
    public static final int DEVICE_FIELD_NUMBER = 4;
    public static final int IMP_INTERACTION_FIELD_NUMBER = 100;
    public static final int MREF_FIELD_NUMBER = 1;
    public static final int NETWORK_FIELD_NUMBER = 6;
    private static volatile o00000O PARSER = null;
    public static final int SDK_FIELD_NUMBER = 7;
    private String advertisingId_ = "";
    private o0Oo0oo app_;
    private long clientTimestamp_;
    private o00000OO device_;
    private int infoExtCase_ = 0;
    private Object infoExt_;
    private String mref_ = "";
    private o0000 network_;
    private C4997o00000oO sdk_;

    static {
        o0000O0O o0000o0o = new o0000O0O();
        DEFAULT_INSTANCE = o0000o0o;
        C5705OooOooO.registerDefaultInstance(o0000O0O.class, o0000o0o);
    }

    public static void BsUTWEAMAI(o0000O0O o0000o0o, o00000O0 o00000o0) {
        o0000o0o.getClass();
        o00000o0.getClass();
        o0000o0o.infoExt_ = o00000o0;
        o0000o0o.infoExtCase_ = 101;
    }

    public static void DxDJysLV5r(o0000O0O o0000o0o, o000OOo o000ooo) {
        o0000o0o.getClass();
        o000ooo.getClass();
        o0000o0o.infoExt_ = o000ooo;
        o0000o0o.infoExtCase_ = 102;
    }

    public static void HISPj7KHQ7(o0000O0O o0000o0o, String str) {
        o0000o0o.getClass();
        o0000o0o.advertisingId_ = str;
    }

    public static void OooO00o(o0000O0O o0000o0o, o0000 o0000) {
        o0000o0o.getClass();
        o0000.getClass();
        o0000o0o.network_ = o0000;
    }

    public static void OooO0O0(o0000O0O o0000o0o, C4997o00000oO o00000oo) {
        o0000o0o.getClass();
        o00000oo.getClass();
        o0000o0o.sdk_ = o00000oo;
    }

    public static o000000 OooO0Oo() {
        return (o000000) DEFAULT_INSTANCE.createBuilder();
    }

    public static void OyIbF7L6XB(o0000O0O o0000o0o, String str) {
        o0000o0o.getClass();
        str.getClass();
        o0000o0o.mref_ = str;
    }

    public static void R7N8DF4OVS(o0000O0O o0000o0o, long j) {
        o0000o0o.clientTimestamp_ = j;
    }

    public static void SJowARcXwM(o0000O0O o0000o0o, C4996o00000o0 o00000o0) {
        o0000o0o.getClass();
        o00000o0.getClass();
        o0000o0o.infoExt_ = o00000o0;
        o0000o0o.infoExtCase_ = 100;
    }

    public static void Wja3o2vx62(o0000O0O o0000o0o, o0Oo0oo o0oo0oo) {
        o0000o0o.getClass();
        o0oo0oo.getClass();
        o0000o0o.app_ = o0oo0oo;
    }

    public static void cWbN6pumKk(o0000O0O o0000o0o, o00000OO o00000oo) {
        o0000o0o.getClass();
        o00000oo.getClass();
        o0000o0o.device_ = o00000oo;
    }

    public static void eyd3OXAZgV(o0000O0O o0000o0o, oo0o0Oo oo0o0oo) {
        o0000o0o.getClass();
        oo0o0oo.getClass();
        o0000o0o.infoExt_ = oo0o0oo;
        o0000o0o.infoExtCase_ = 103;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5004o0ooOoO.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new o0000O0O();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001g\u000b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003Ȉ\u0004\t\u0005\t\u0006\t\u0007\td<\u0000e<\u0000f<\u0000g<\u0000", new Object[]{"infoExt_", "infoExtCase_", "mref_", "clientTimestamp_", "advertisingId_", "device_", "app_", "network_", "sdk_", C4996o00000o0.class, o00000O0.class, o000OOo.class, oo0o0Oo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o0000O0O.class) {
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
