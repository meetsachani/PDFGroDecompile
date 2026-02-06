package oOOO0O0O.o0o00oOO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0OooooO.C5552eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oOO.OooO0OO  reason: case insensitive filesystem */
public final class C5565OooO0OO extends C5705OooOooO implements o000OOo {
    public static final int ALREADY_SEEN_CAMPAIGNS_FIELD_NUMBER = 3;
    public static final int CLIENT_SIGNALS_FIELD_NUMBER = 4;
    /* access modifiers changed from: private */
    public static final C5565OooO0OO DEFAULT_INSTANCE;
    private static volatile o00000O PARSER = null;
    public static final int PROJECT_NUMBER_FIELD_NUMBER = 1;
    public static final int REQUESTING_CLIENT_APP_FIELD_NUMBER = 2;
    private C6147OoooOOo alreadySeenCampaigns_ = C5705OooOooO.emptyProtobufList();
    private int bitField0_;
    private C5552eyd3OXAZgV clientSignals_;
    private String projectNumber_ = "";
    private C5571OyIbF7L6XB requestingClientApp_;

    static {
        C5565OooO0OO oooO0OO = new C5565OooO0OO();
        DEFAULT_INSTANCE = oooO0OO;
        C5705OooOooO.registerDefaultInstance(C5565OooO0OO.class, oooO0OO);
    }

    public static void BsUTWEAMAI(C5565OooO0OO oooO0OO, C5571OyIbF7L6XB oyIbF7L6XB) {
        oooO0OO.getClass();
        oyIbF7L6XB.getClass();
        oooO0OO.requestingClientApp_ = oyIbF7L6XB;
        oooO0OO.bitField0_ |= 1;
    }

    public static void DxDJysLV5r(C5565OooO0OO oooO0OO, C5552eyd3OXAZgV eyd3oxazgv) {
        oooO0OO.getClass();
        eyd3oxazgv.getClass();
        oooO0OO.clientSignals_ = eyd3oxazgv;
        oooO0OO.bitField0_ |= 2;
    }

    public static C5565OooO0OO R7N8DF4OVS() {
        return DEFAULT_INSTANCE;
    }

    public static void Wja3o2vx62(C5565OooO0OO oooO0OO, String str) {
        oooO0OO.getClass();
        str.getClass();
        oooO0OO.projectNumber_ = str;
    }

    public static C5564OooO0O0 cWbN6pumKk() {
        return (C5564OooO0O0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void eyd3OXAZgV(C5565OooO0OO oooO0OO, C6147OoooOOo ooooOOo) {
        C6147OoooOOo ooooOOo2 = oooO0OO.alreadySeenCampaigns_;
        if (!ooooOOo2.isModifiable()) {
            oooO0OO.alreadySeenCampaigns_ = C5705OooOooO.mutableCopy(ooooOOo2);
        }
        C6163eyd3OXAZgV.addAll(ooooOOo, oooO0OO.alreadySeenCampaigns_);
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5563OooO00o.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5565OooO0OO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u001b\u0004ဉ\u0001", new Object[]{"bitField0_", "projectNumber_", "requestingClientApp_", "alreadySeenCampaigns_", C5576eyd3OXAZgV.class, "clientSignals_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5565OooO0OO.class) {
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
