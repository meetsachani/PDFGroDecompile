package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OoooO  reason: case insensitive filesystem */
public final class C4975OoooO extends C5705OooOooO implements o000OOo {
    public static final int AD_FORMAT_FIELD_NUMBER = 1;
    public static final int COUNTRY_CODE_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final C4975OoooO DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 3;
    public static final int MAX_AD_UNIT_ID_FIELD_NUMBER = 4;
    public static final int NETWORK_NAME_FIELD_NUMBER = 5;
    private static volatile o00000O PARSER = null;
    public static final int REVENUE_FIELD_NUMBER = 6;
    public static final int THIRD_PARTY_AD_PLACEMENT_ID_FIELD_NUMBER = 7;
    public static final int USER_SEGMENT_FIELD_NUMBER = 8;
    private String adFormat_ = "";
    private String countryCode_ = "";
    private String id_ = "";
    private String maxAdUnitId_ = "";
    private String networkName_ = "";
    private double revenue_;
    private String thirdPartyAdPlacementId_ = "";
    private String userSegment_ = "";

    static {
        C4975OoooO ooooO = new C4975OoooO();
        DEFAULT_INSTANCE = ooooO;
        C5705OooOooO.registerDefaultInstance(C4975OoooO.class, ooooO);
    }

    public static void BsUTWEAMAI(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.networkName_ = str;
    }

    public static void DxDJysLV5r(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.maxAdUnitId_ = str;
    }

    public static void HISPj7KHQ7(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.adFormat_ = str;
    }

    public static C4978OoooO0O OooO0O0() {
        return (C4978OoooO0O) DEFAULT_INSTANCE.createBuilder();
    }

    public static void R7N8DF4OVS(C4975OoooO ooooO, double d) {
        ooooO.revenue_ = d;
    }

    public static void SJowARcXwM(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.userSegment_ = str;
    }

    public static void Wja3o2vx62(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.countryCode_ = str;
    }

    public static void cWbN6pumKk(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.thirdPartyAdPlacementId_ = str;
    }

    public static void eyd3OXAZgV(C4975OoooO ooooO, String str) {
        ooooO.getClass();
        ooooO.id_ = str;
    }

    public final String OooO00o() {
        return this.adFormat_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4972Oooo0o0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4975OoooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0000\u0007Ȉ\bȈ", new Object[]{"adFormat_", "countryCode_", "id_", "maxAdUnitId_", "networkName_", "revenue_", "thirdPartyAdPlacementId_", "userSegment_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4975OoooO.class) {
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
