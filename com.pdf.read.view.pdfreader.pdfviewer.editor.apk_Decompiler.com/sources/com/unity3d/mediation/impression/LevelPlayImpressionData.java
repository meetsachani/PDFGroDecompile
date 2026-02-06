package com.unity3d.mediation.impression;

import java.text.DecimalFormat;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class LevelPlayImpressionData {
    @NotNull
    public static final a Companion = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String IMPRESSION_DATA_KEY_ABTEST = "ab";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_AD_FORMAT = "adFormat";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_AD_NETWORK = "adNetwork";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_AUCTION_ID = "auctionId";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_COUNTRY = "country";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_CREATIVE_ID = "creativeId";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_ENCRYPTED_CPM = "encryptedCPM";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_INSTANCE_ID = "instanceId";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_INSTANCE_NAME = "instanceName";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID = "mediationAdUnitId";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME = "mediationAdUnitName";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_PLACEMENT = "placement";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_PRECISION = "precision";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_REVENUE = "revenue";
    @NotNull
    public static final String IMPRESSION_DATA_KEY_SEGMENT_NAME = "segmentName";
    @NotNull
    private final JSONObject a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final DecimalFormat f6906b = new DecimalFormat("#.#####");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public LevelPlayImpressionData(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "allData");
        this.a = jSONObject;
    }

    @Nullable
    public final String getAb() {
        String optString = this.a.optString("ab", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getAdFormat() {
        String optString = this.a.optString("adFormat", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getAdNetwork() {
        String optString = this.a.optString("adNetwork", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @NotNull
    public final JSONObject getAllData() {
        return this.a;
    }

    @Nullable
    public final String getAuctionId() {
        String optString = this.a.optString("auctionId", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getCountry() {
        String optString = this.a.optString("country", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getCreativeId() {
        String optString = this.a.optString("creativeId", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getEncryptedCPM() {
        String optString = this.a.optString("encryptedCPM", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getInstanceId() {
        String optString = this.a.optString("instanceId", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getInstanceName() {
        String optString = this.a.optString("instanceName", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getMediationAdUnitId() {
        String optString = this.a.optString("mediationAdUnitId", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getMediationAdUnitName() {
        String optString = this.a.optString("mediationAdUnitName", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getPlacement() {
        String optString = this.a.optString("placement", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final String getPrecision() {
        String optString = this.a.optString("precision", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @Nullable
    public final Double getRevenue() {
        double optDouble = this.a.optDouble("revenue");
        Double valueOf = Double.valueOf(optDouble);
        if (!Double.isNaN(optDouble)) {
            return valueOf;
        }
        return null;
    }

    @Nullable
    public final String getSegmentName() {
        String optString = this.a.optString("segmentName", "");
        C8255OooO0o0.OooOO0o(optString, "it");
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("auctionId: '");
        sb.append(getAuctionId());
        sb.append("', mediationAdUnitName: '");
        sb.append(getMediationAdUnitName());
        sb.append("', mediationAdUnitId: '");
        sb.append(getMediationAdUnitId());
        sb.append("', adFormat: '");
        sb.append(getAdFormat());
        sb.append("', country: '");
        sb.append(getCountry());
        sb.append("', ab: '");
        sb.append(getAb());
        sb.append("', segmentName: '");
        sb.append(getSegmentName());
        sb.append("', placement: '");
        sb.append(getPlacement());
        sb.append("', adNetwork: '");
        sb.append(getAdNetwork());
        sb.append("', instanceName: '");
        sb.append(getInstanceName());
        sb.append("', instanceId: '");
        sb.append(getInstanceId());
        sb.append("', revenue: ");
        sb.append(getRevenue() == null ? null : this.f6906b.format(getRevenue()));
        sb.append(", precision: '");
        sb.append(getPrecision());
        sb.append("', encryptedCPM: '");
        sb.append(getEncryptedCPM());
        sb.append("', creativeId: '");
        sb.append(getCreativeId());
        sb.append('\'');
        return sb.toString();
    }
}
