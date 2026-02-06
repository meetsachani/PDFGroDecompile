package oOOO0O0O.o0o00oOO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5576eyd3OXAZgV extends C5705OooOooO implements o000OOo {
    public static final int CAMPAIGN_ID_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final C5576eyd3OXAZgV DEFAULT_INSTANCE;
    public static final int IMPRESSION_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER;
    private String campaignId_ = "";
    private long impressionTimestampMillis_;

    static {
        C5576eyd3OXAZgV eyd3oxazgv = new C5576eyd3OXAZgV();
        DEFAULT_INSTANCE = eyd3oxazgv;
        C5705OooOooO.registerDefaultInstance(C5576eyd3OXAZgV.class, eyd3oxazgv);
    }

    public static C5574Wja3o2vx62 DxDJysLV5r() {
        return (C5574Wja3o2vx62) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C5576eyd3OXAZgV eyd3oxazgv, String str) {
        eyd3oxazgv.getClass();
        str.getClass();
        eyd3oxazgv.campaignId_ = str;
    }

    public static void eyd3OXAZgV(C5576eyd3OXAZgV eyd3oxazgv, long j) {
        eyd3oxazgv.impressionTimestampMillis_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5562HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5576eyd3OXAZgV();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0002", new Object[]{"campaignId_", "impressionTimestampMillis_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5576eyd3OXAZgV.class) {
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

    public final String getCampaignId() {
        return this.campaignId_;
    }
}
