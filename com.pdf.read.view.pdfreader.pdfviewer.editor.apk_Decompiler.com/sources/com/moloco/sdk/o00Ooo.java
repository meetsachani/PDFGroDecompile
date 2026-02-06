package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class o00Ooo extends C5705OooOooO implements o000OOo {
    public static final int CLIENT_FAILURE_TYPE_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final o00Ooo DEFAULT_INSTANCE;
    private static volatile o00000O PARSER;
    private int bitField0_;
    private int clientFailureType_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.OooOooO, com.moloco.sdk.o00Ooo] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(o00Ooo.class, oooOooO);
    }

    public static void HISPj7KHQ7(o00Ooo o00ooo, MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes) {
        o00ooo.getClass();
        o00ooo.clientFailureType_ = metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.getNumber();
        o00ooo.bitField0_ |= 1;
    }

    public static o00Oo0 eyd3OXAZgV() {
        return (o00Oo0) DEFAULT_INSTANCE.createBuilder();
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4989OooooOo.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"bitField0_", "clientFailureType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (o00Ooo.class) {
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
