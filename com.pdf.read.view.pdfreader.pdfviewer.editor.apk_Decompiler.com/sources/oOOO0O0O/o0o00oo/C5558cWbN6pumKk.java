package oOOO0O0O.o0o00oO;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.moloco.sdk.R7N8DF4OVS;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: oOOO0O0O.o0o00oO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5558cWbN6pumKk extends C5705OooOooO implements o000OOo {
    public static final int CAMPAIGN_END_TIME_MILLIS_FIELD_NUMBER = 4;
    public static final int CAMPAIGN_ID_FIELD_NUMBER = 1;
    public static final int CAMPAIGN_NAME_FIELD_NUMBER = 5;
    public static final int CAMPAIGN_START_TIME_MILLIS_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final C5558cWbN6pumKk DEFAULT_INSTANCE;
    public static final int EXPERIMENTAL_CAMPAIGN_ID_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER;
    private long campaignEndTimeMillis_;
    private String campaignId_ = "";
    private String campaignName_ = "";
    private long campaignStartTimeMillis_;
    private String experimentalCampaignId_ = "";

    static {
        C5558cWbN6pumKk cwbn6pumkk = new C5558cWbN6pumKk();
        DEFAULT_INSTANCE = cwbn6pumkk;
        C5705OooOooO.registerDefaultInstance(C5558cWbN6pumKk.class, cwbn6pumkk);
    }

    public static C5558cWbN6pumKk BsUTWEAMAI() {
        return DEFAULT_INSTANCE;
    }

    public final long DxDJysLV5r() {
        return this.campaignStartTimeMillis_;
    }

    public final long Wja3o2vx62() {
        return this.campaignEndTimeMillis_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C5555HISPj7KHQ7.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5558cWbN6pumKk();
            case 2:
                return new R7N8DF4OVS(17);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0002\u0004\u0002\u0005Ȉ", new Object[]{"campaignId_", "experimentalCampaignId_", "campaignStartTimeMillis_", "campaignEndTimeMillis_", "campaignName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C5558cWbN6pumKk.class) {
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

    public final String eyd3OXAZgV() {
        return this.campaignName_;
    }

    public final String getCampaignId() {
        return this.campaignId_;
    }
}
