package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.C6147OoooOOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooooOO  reason: case insensitive filesystem */
public final class C4988OooooOO extends C5705OooOooO implements o000OOo {
    public static final int AD_SERVER_URL_FIELD_NUMBER = 6;
    public static final int AD_UNITS_FIELD_NUMBER = 4;
    public static final int APP_ID_FIELD_NUMBER = 1;
    public static final int BID_TOKEN_CONFIG_FIELD_NUMBER = 12;
    public static final int CONFIGS_FIELD_NUMBER = 16;
    public static final int COUNTRY_ISO2_CODE_FIELD_NUMBER = 7;
    public static final int COUNTRY_ISO3_CODE_FIELD_NUMBER = 3;
    public static final int CRASH_REPORTING_CONFIG_FIELD_NUMBER = 15;
    /* access modifiers changed from: private */
    public static final C4988OooooOO DEFAULT_INSTANCE;
    public static final int EVENT_COLLECTION_CONFIG_FIELD_NUMBER = 11;
    public static final int EXPERIMENTAL_FEATURE_FLAGS_FIELD_NUMBER = 13;
    public static final int GEO_FIELD_NUMBER = 10;
    public static final int ILRD_CONFIG_FIELD_NUMBER = 17;
    public static final int OPERATIONAL_METRICS_CONFIG_FIELD_NUMBER = 14;
    private static volatile o00000O PARSER = null;
    public static final int PLATFORM_ID_FIELD_NUMBER = 8;
    public static final int PUBLISHER_ID_FIELD_NUMBER = 2;
    public static final int RESOLVED_REGION_FIELD_NUMBER = 5;
    public static final int VERIFY_BANNER_VISIBLE_FIELD_NUMBER = 9;
    private String adServerUrl_ = "";
    private C6147OoooOOo adUnits_ = C5705OooOooO.emptyProtobufList();
    private String appId_ = "";
    private C4981OoooOOo bidTokenConfig_;
    private C4970Oooo0OO configs_;
    private String countryIso2Code_ = "";
    private String countryIso3Code_ = "";
    private C4982OoooOo0 crashReportingConfig_;
    private C4983OoooOoO eventCollectionConfig_;
    private C6147OoooOOo experimentalFeatureFlags_ = C5705OooOooO.emptyProtobufList();
    private C4985Ooooo00 geo_;
    private C4986Ooooo0o ilrdConfig_;
    private C4987OooooO0 operationalMetricsConfig_;
    private String platformId_ = "";
    private String publisherId_ = "";
    private int resolvedRegion_;
    private boolean verifyBannerVisible_;

    static {
        C4988OooooOO oooooOO = new C4988OooooOO();
        DEFAULT_INSTANCE = oooooOO;
        C5705OooOooO.registerDefaultInstance(C4988OooooOO.class, oooooOO);
    }

    public static C4988OooooOO OooO0oO(byte[] bArr) {
        return (C4988OooooOO) C5705OooOooO.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public final String BsUTWEAMAI() {
        return this.countryIso2Code_;
    }

    public final C4970Oooo0OO DxDJysLV5r() {
        C4970Oooo0OO oooo0OO = this.configs_;
        return oooo0OO == null ? C4970Oooo0OO.eyd3OXAZgV() : oooo0OO;
    }

    public final String OooO00o() {
        return this.publisherId_;
    }

    public final boolean OooO0O0() {
        return this.verifyBannerVisible_;
    }

    public final boolean OooO0OO() {
        return this.configs_ != null;
    }

    public final boolean OooO0Oo() {
        return this.eventCollectionConfig_ != null;
    }

    public final boolean OooO0o() {
        return this.operationalMetricsConfig_ != null;
    }

    public final boolean OooO0o0() {
        return this.ilrdConfig_ != null;
    }

    public final C4987OooooO0 OyIbF7L6XB() {
        C4987OooooO0 oooooO0 = this.operationalMetricsConfig_;
        return oooooO0 == null ? C4987OooooO0.Wja3o2vx62() : oooooO0;
    }

    public final C4983OoooOoO R7N8DF4OVS() {
        C4983OoooOoO ooooOoO = this.eventCollectionConfig_;
        return ooooOoO == null ? C4983OoooOoO.DxDJysLV5r() : ooooOoO;
    }

    public final C4986Ooooo0o SJowARcXwM() {
        C4986Ooooo0o ooooo0o = this.ilrdConfig_;
        return ooooo0o == null ? C4986Ooooo0o.Wja3o2vx62() : ooooo0o;
    }

    public final String Wja3o2vx62() {
        return this.adServerUrl_;
    }

    public final C6147OoooOOo cWbN6pumKk() {
        return this.experimentalFeatureFlags_;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (C4979OoooOO0.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4988OooooOO();
            case 2:
                return new R7N8DF4OVS(10);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0000\u0001\u0011\u0011\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u001b\u0005\f\u0006Ȉ\u0007Ȉ\bȈ\t\u0007\n\t\u000b\t\f\t\r\u001b\u000e\t\u000f\t\u0010\t\u0011\t", new Object[]{"appId_", "publisherId_", "countryIso3Code_", "adUnits_", C4980OoooOOO.class, "resolvedRegion_", "adServerUrl_", "countryIso2Code_", "platformId_", "verifyBannerVisible_", "geo_", "eventCollectionConfig_", "bidTokenConfig_", "experimentalFeatureFlags_", C4984OoooOoo.class, "operationalMetricsConfig_", "crashReportingConfig_", "configs_", "ilrdConfig_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4988OooooOO.class) {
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
        return this.appId_;
    }
}
