package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class OooOo extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final OooOo DEFAULT_INSTANCE;
    public static final int LOW_MEM_FIELD_NUMBER = 1;
    public static final int LOW_MEM_THRESHOLD_BYTES_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER = null;
    public static final int TOTAL_MEM_BYTES_FIELD_NUMBER = 3;
    private int bitField0_;
    private long lowMemThresholdBytes_;
    private boolean lowMem_;
    private long totalMemBytes_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.OooOo, com.google.protobuf.OooOooO] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(OooOo.class, oooOooO);
    }

    public static C4958OooOo0o BsUTWEAMAI() {
        return (C4958OooOo0o) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(OooOo oooOo, boolean z) {
        oooOo.bitField0_ |= 1;
        oooOo.lowMem_ = z;
    }

    public static void Wja3o2vx62(OooOo oooOo, long j) {
        oooOo.bitField0_ |= 2;
        oooOo.lowMemThresholdBytes_ = j;
    }

    public static void eyd3OXAZgV(OooOo oooOo, long j) {
        oooOo.bitField0_ |= 4;
        oooOo.totalMemBytes_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"bitField0_", "lowMem_", "lowMemThresholdBytes_", "totalMemBytes_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (OooOo.class) {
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
