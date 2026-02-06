package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.ironsource.d9;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.Oooo  reason: case insensitive filesystem */
public final class C4966Oooo extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4966Oooo DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 1;
    public static final int EVENTS_FIELD_NUMBER = 6;
    public static final int IDFV_FIELD_NUMBER = 2;
    public static final int OS_FIELD_NUMBER = 3;
    private static volatile o00000O PARSER = null;
    public static final int PUBLISHER_APP_ID_FIELD_NUMBER = 5;
    public static final int PUBLISHER_ID_FIELD_NUMBER = 4;
    private String deviceId_ = "";
    private C6147OoooOOo events_ = C5705OooOooO.emptyProtobufList();
    private String idfv_ = "";
    private String os_ = "";
    private String publisherAppId_ = "";
    private String publisherId_ = "";

    static {
        C4966Oooo oooo = new C4966Oooo();
        DEFAULT_INSTANCE = oooo;
        C5705OooOooO.registerDefaultInstance(C4966Oooo.class, oooo);
    }

    public static void BsUTWEAMAI(C4966Oooo oooo, String str) {
        oooo.getClass();
        str.getClass();
        oooo.publisherId_ = str;
    }

    public static void DxDJysLV5r(C4966Oooo oooo, String str) {
        oooo.getClass();
        str.getClass();
        oooo.publisherAppId_ = str;
    }

    public static void HISPj7KHQ7(C4966Oooo oooo, Iterable iterable) {
        C6147OoooOOo ooooOOo = oooo.events_;
        if (!ooooOOo.isModifiable()) {
            oooo.events_ = C5705OooOooO.mutableCopy(ooooOOo);
        }
        C6163eyd3OXAZgV.addAll(iterable, oooo.events_);
    }

    public static C4974Oooo0oo SJowARcXwM() {
        return (C4974Oooo0oo) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C4966Oooo oooo, String str) {
        oooo.getClass();
        oooo.deviceId_ = str;
    }

    public static void eyd3OXAZgV(C4966Oooo oooo) {
        oooo.getClass();
        oooo.os_ = d9.d;
    }

    public final C6147OoooOOo cWbN6pumKk() {
        return this.events_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4972Oooo0o0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4966Oooo();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u001b", new Object[]{"deviceId_", "idfv_", "os_", "publisherId_", "publisherAppId_", "events_", C4973Oooo0oO.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4966Oooo.class) {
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
