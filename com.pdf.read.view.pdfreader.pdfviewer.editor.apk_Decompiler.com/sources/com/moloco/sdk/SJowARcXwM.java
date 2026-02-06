package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class SJowARcXwM extends C5705OooOooO implements o000OOo {
    public static final int BID_TOKEN_FIELD_NUMBER = 1;
    public static final int CLIENT_TOKEN_CONFIGS_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final SJowARcXwM DEFAULT_INSTANCE;
    private static volatile o00000O PARSER = null;
    public static final int PK_FIELD_NUMBER = 2;
    private String bidToken_ = "";
    private cWbN6pumKk clientTokenConfigs_;
    private String pk_ = "";

    static {
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        DEFAULT_INSTANCE = sJowARcXwM;
        C5705OooOooO.registerDefaultInstance(SJowARcXwM.class, sJowARcXwM);
    }

    public static SJowARcXwM R7N8DF4OVS(byte[] bArr) {
        return (SJowARcXwM) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public final boolean BsUTWEAMAI() {
        return this.clientTokenConfigs_ != null;
    }

    public final String DxDJysLV5r() {
        return this.pk_;
    }

    public final String Wja3o2vx62() {
        return this.bidToken_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new SJowARcXwM();
            case 2:
                return new R7N8DF4OVS(0);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\t", new Object[]{"bidToken_", "pk_", "clientTokenConfigs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (SJowARcXwM.class) {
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

    public final cWbN6pumKk eyd3OXAZgV() {
        cWbN6pumKk cwbn6pumkk = this.clientTokenConfigs_;
        return cwbn6pumkk == null ? cWbN6pumKk.Wja3o2vx62() : cwbn6pumkk;
    }
}
