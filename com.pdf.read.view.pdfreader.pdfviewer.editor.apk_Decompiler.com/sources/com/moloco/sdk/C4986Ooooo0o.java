package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6141OoooO;
import oOOO0O0O.o0o00oo0.C6145OoooOO0;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;
import oOOO0O0O.o0o00oo0.o000oOoO;

/* renamed from: com.moloco.sdk.Ooooo0o  reason: case insensitive filesystem */
public final class C4986Ooooo0o extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4986Ooooo0o DEFAULT_INSTANCE;
    public static final int ENABLED_FIELD_NUMBER = 1;
    public static final int MAX_BATCH_SIZE_FIELD_NUMBER = 5;
    public static final int MAX_SESSION_LEN_FIELD_NUMBER = 6;
    private static volatile o00000O PARSER = null;
    public static final int RAW_IMP_URL_FIELD_NUMBER = 2;
    public static final int RETRY_COUNT_FIELD_NUMBER = 4;
    public static final int SESSION_EXP_FIELD_NUMBER = 3;
    public static final int SUPPORTED_NETWORKS_FIELD_NUMBER = 8;
    public static final int UPLOAD_INTERVAL_FIELD_NUMBER = 7;
    private static final C6145OoooOO0 supportedNetworks_converter_ = new C4949OooO0oO(6);
    private boolean enabled_;
    private int maxBatchSize_;
    private int maxSessionLen_;
    private String rawImpUrl_ = "";
    private int retryCount_;
    private int sessionExp_;
    private int supportedNetworksMemoizedSerializedSize;
    private C6141OoooO supportedNetworks_ = C5705OooOooO.emptyIntList();
    private int uploadInterval_;

    static {
        C4986Ooooo0o ooooo0o = new C4986Ooooo0o();
        DEFAULT_INSTANCE = ooooo0o;
        C5705OooOooO.registerDefaultInstance(C4986Ooooo0o.class, ooooo0o);
    }

    public static C4986Ooooo0o Wja3o2vx62() {
        return DEFAULT_INSTANCE;
    }

    public final int BsUTWEAMAI() {
        return this.maxSessionLen_;
    }

    public final int DxDJysLV5r() {
        return this.maxBatchSize_;
    }

    public final int OyIbF7L6XB() {
        return this.uploadInterval_;
    }

    public final String R7N8DF4OVS() {
        return this.rawImpUrl_;
    }

    public final o000oOoO SJowARcXwM() {
        return new o000oOoO(this.supportedNetworks_, supportedNetworks_converter_);
    }

    public final int cWbN6pumKk() {
        return this.sessionExp_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4979OoooOO0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4986Ooooo0o();
            case 2:
                return new R7N8DF4OVS(15);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\u0007\u0002Ȉ\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b,", new Object[]{"enabled_", "rawImpUrl_", "sessionExp_", "retryCount_", "maxBatchSize_", "maxSessionLen_", "uploadInterval_", "supportedNetworks_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4986Ooooo0o.class) {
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

    public final boolean eyd3OXAZgV() {
        return this.enabled_;
    }
}
