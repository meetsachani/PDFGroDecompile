package com.ironsource.adqualitysdk.sdk;

public class ISAdQualityCustomMediationRevenue {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final ISAdQualityMediationNetwork f57;

    /* renamed from: ｋ  reason: contains not printable characters */
    private final ISAdQualityAdType f58;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final double f59;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final String f60;

    public static class Builder {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private ISAdQualityMediationNetwork f61 = ISAdQualityMediationNetwork.UNKNOWN;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private ISAdQualityAdType f62 = ISAdQualityAdType.UNKNOWN;

        /* renamed from: ｋ  reason: contains not printable characters */
        private String f63;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private double f64;

        public ISAdQualityCustomMediationRevenue build() {
            return new ISAdQualityCustomMediationRevenue(this.f61, this.f62, this.f64, this.f63, (byte) 0);
        }

        public Builder setAdType(ISAdQualityAdType iSAdQualityAdType) {
            this.f62 = iSAdQualityAdType;
            return this;
        }

        public Builder setMediationNetwork(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
            this.f61 = iSAdQualityMediationNetwork;
            return this;
        }

        public Builder setPlacement(String str) {
            this.f63 = str;
            return this;
        }

        public Builder setRevenue(double d) {
            this.f64 = d;
            return this;
        }
    }

    public /* synthetic */ ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d, String str, byte b2) {
        this(iSAdQualityMediationNetwork, iSAdQualityAdType, d, str);
    }

    public ISAdQualityAdType getAdType() {
        return this.f58;
    }

    public ISAdQualityMediationNetwork getMediationNetwork() {
        return this.f57;
    }

    public String getPlacement() {
        return this.f60;
    }

    public double getRevenue() {
        return this.f59;
    }

    private ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d, String str) {
        this.f57 = iSAdQualityMediationNetwork;
        this.f58 = iSAdQualityAdType;
        this.f59 = d;
        this.f60 = str;
    }
}
