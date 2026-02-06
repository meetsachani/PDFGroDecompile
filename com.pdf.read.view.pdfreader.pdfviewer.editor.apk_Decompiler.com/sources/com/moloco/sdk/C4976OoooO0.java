package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OoooO0  reason: case insensitive filesystem */
public final class C4976OoooO0 extends C5705OooOooO implements o000OOo {
    public static final int AB_FIELD_NUMBER = 10;
    public static final int AD_FORMAT_FIELD_NUMBER = 2;
    public static final int AUCTION_ID_FIELD_NUMBER = 1;
    public static final int COUNTRY_CODE_FIELD_NUMBER = 6;
    public static final int CREATIVE_ID_FIELD_NUMBER = 14;
    /* access modifiers changed from: private */
    public static final C4976OoooO0 DEFAULT_INSTANCE;
    public static final int ENCRYPTED_CPM_FIELD_NUMBER = 13;
    public static final int INSTANCE_ID_FIELD_NUMBER = 5;
    public static final int INSTANCE_NAME_FIELD_NUMBER = 4;
    public static final int LIFETIME_REVENUE_FIELD_NUMBER = 12;
    public static final int NETWORK_NAME_FIELD_NUMBER = 3;
    private static volatile o00000O PARSER = null;
    public static final int PLACEMENT_FIELD_NUMBER = 7;
    public static final int PRECISION_FIELD_NUMBER = 9;
    public static final int REVENUE_FIELD_NUMBER = 8;
    public static final int SEGMENT_NAME_FIELD_NUMBER = 11;
    private String ab_ = "";
    private String adFormat_ = "";
    private String auctionId_ = "";
    private String countryCode_ = "";
    private String creativeId_ = "";
    private String encryptedCpm_ = "";
    private String instanceId_ = "";
    private String instanceName_ = "";
    private double lifetimeRevenue_;
    private String networkName_ = "";
    private String placement_ = "";
    private String precision_ = "";
    private double revenue_;
    private String segmentName_ = "";

    static {
        C4976OoooO0 ooooO0 = new C4976OoooO0();
        DEFAULT_INSTANCE = ooooO0;
        C5705OooOooO.registerDefaultInstance(C4976OoooO0.class, ooooO0);
    }

    public static void BsUTWEAMAI(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.creativeId_ = str;
    }

    public static void DxDJysLV5r(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.countryCode_ = str;
    }

    public static void HISPj7KHQ7(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.ab_ = str;
    }

    public static void OooO00o(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.networkName_ = str;
    }

    public static void OooO0O0(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.placement_ = str;
    }

    public static void OooO0OO(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.precision_ = str;
    }

    public static void OooO0Oo(C4976OoooO0 ooooO0, double d) {
        ooooO0.revenue_ = d;
    }

    public static void OooO0o0(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.segmentName_ = str;
    }

    public static C4977OoooO00 OooO0oo() {
        return (C4977OoooO00) DEFAULT_INSTANCE.createBuilder();
    }

    public static void OyIbF7L6XB(C4976OoooO0 ooooO0, double d) {
        ooooO0.lifetimeRevenue_ = d;
    }

    public static void R7N8DF4OVS(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.encryptedCpm_ = str;
    }

    public static void SJowARcXwM(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.instanceName_ = str;
    }

    public static void Wja3o2vx62(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.adFormat_ = str;
    }

    public static void cWbN6pumKk(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.instanceId_ = str;
    }

    public static void eyd3OXAZgV(C4976OoooO0 ooooO0, String str) {
        ooooO0.getClass();
        ooooO0.auctionId_ = str;
    }

    public final String OooO0oO() {
        return this.adFormat_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4972Oooo0o0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4976OoooO0();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0000\tȈ\nȈ\u000bȈ\f\u0000\rȈ\u000eȈ", new Object[]{"auctionId_", "adFormat_", "networkName_", "instanceName_", "instanceId_", "countryCode_", "placement_", "revenue_", "precision_", "ab_", "segmentName_", "lifetimeRevenue_", "encryptedCpm_", "creativeId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4976OoooO0.class) {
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
