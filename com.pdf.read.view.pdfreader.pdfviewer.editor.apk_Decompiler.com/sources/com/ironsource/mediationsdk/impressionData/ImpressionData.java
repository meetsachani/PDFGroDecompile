package com.ironsource.mediationsdk.impressionData;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import java.text.DecimalFormat;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
public class ImpressionData {
    public static final String IMPRESSION_DATA_KEY_ABTEST = "ab";
    public static final String IMPRESSION_DATA_KEY_AD_FORMAT = "adFormat";
    public static final String IMPRESSION_DATA_KEY_AD_NETWORK = "adNetwork";
    public static final String IMPRESSION_DATA_KEY_AD_UNIT = "adUnit";
    public static final String IMPRESSION_DATA_KEY_AUCTION_ID = "auctionId";
    public static final String IMPRESSION_DATA_KEY_COUNTRY = "country";
    public static final String IMPRESSION_DATA_KEY_CREATIVE_ID = "creativeId";
    public static final String IMPRESSION_DATA_KEY_ENCRYPTED_CPM = "encryptedCPM";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_ID = "instanceId";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_NAME = "instanceName";
    public static final String IMPRESSION_DATA_KEY_LIFETIME_REVENUE = "lifetimeRevenue";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID = "mediationAdUnitId";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME = "mediationAdUnitName";
    public static final String IMPRESSION_DATA_KEY_PLACEMENT = "placement";
    public static final String IMPRESSION_DATA_KEY_PRECISION = "precision";
    public static final String IMPRESSION_DATA_KEY_REVENUE = "revenue";
    public static final String IMPRESSION_DATA_KEY_SEGMENT_NAME = "segmentName";
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private String f4955b = null;
    private String c = null;
    private String d = null;
    private String e = null;
    private String f = null;
    private String g = null;
    private String h = null;
    private String i = null;
    private String j = null;
    private String k = null;
    private String l = null;
    private String m = null;
    private Double n = null;
    private String o = null;
    private Double p = null;
    private String q = null;
    private String r = null;
    private DecimalFormat s = new DecimalFormat("#.#####");

    public ImpressionData(@NotNull ImpressionData impressionData) {
        this.a = impressionData.a;
        this.f4955b = impressionData.f4955b;
        this.c = impressionData.c;
        this.d = impressionData.d;
        this.e = impressionData.e;
        this.f = impressionData.f;
        this.g = impressionData.g;
        this.h = impressionData.h;
        this.i = impressionData.i;
        this.j = impressionData.j;
        this.k = impressionData.k;
        this.l = impressionData.l;
        this.m = impressionData.m;
        this.o = impressionData.o;
        this.q = impressionData.q;
        this.p = impressionData.p;
        this.n = impressionData.n;
        this.r = impressionData.r;
    }

    public String getAb() {
        return this.h;
    }

    public String getAdFormat() {
        return this.f;
    }

    public String getAdNetwork() {
        return this.k;
    }

    @Deprecated
    public String getAdUnit() {
        return this.c;
    }

    public JSONObject getAllData() {
        return this.a;
    }

    public String getAuctionId() {
        return this.f4955b;
    }

    public String getCountry() {
        return this.g;
    }

    public String getCreativeId() {
        return this.r;
    }

    public String getEncryptedCPM() {
        return this.q;
    }

    public String getInstanceId() {
        return this.m;
    }

    public String getInstanceName() {
        return this.l;
    }

    @Deprecated
    public Double getLifetimeRevenue() {
        return this.p;
    }

    public String getMediationAdUnitId() {
        return this.e;
    }

    public String getMediationAdUnitName() {
        return this.d;
    }

    public String getPlacement() {
        return this.j;
    }

    public String getPrecision() {
        return this.o;
    }

    public Double getRevenue() {
        return this.n;
    }

    public String getSegmentName() {
        return this.i;
    }

    public void replaceMacroForPlacementWithValue(String str, String str2) {
        String str3 = this.j;
        if (str3 != null) {
            String replace = str3.replace(str, str2);
            this.j = replace;
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                try {
                    jSONObject.put("placement", replace);
                } catch (JSONException e2) {
                    q9.d().a((Throwable) e2);
                    IronLog.INTERNAL.error(e2.toString());
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("auctionId: '");
        sb.append(this.f4955b);
        sb.append("', adUnit: '");
        sb.append(this.c);
        sb.append("', mediationAdUnitName: '");
        sb.append(this.d);
        sb.append("', mediationAdUnitId: '");
        sb.append(this.e);
        sb.append("', adFormat: '");
        sb.append(this.f);
        sb.append("', country: '");
        sb.append(this.g);
        sb.append("', ab: '");
        sb.append(this.h);
        sb.append("', segmentName: '");
        sb.append(this.i);
        sb.append("', placement: '");
        sb.append(this.j);
        sb.append("', adNetwork: '");
        sb.append(this.k);
        sb.append("', instanceName: '");
        sb.append(this.l);
        sb.append("', instanceId: '");
        sb.append(this.m);
        sb.append("', revenue: ");
        Double d2 = this.n;
        String str = null;
        sb.append(d2 == null ? null : this.s.format(d2));
        sb.append(", precision: '");
        sb.append(this.o);
        sb.append("', lifetimeRevenue: ");
        Double d3 = this.p;
        if (d3 != null) {
            str = this.s.format(d3);
        }
        sb.append(str);
        sb.append(", encryptedCPM: '");
        sb.append(this.q);
        sb.append("', creativeId: '");
        return OooOOO0.OooO0OO(sb, this.r, '\'');
    }

    public ImpressionData(JSONObject jSONObject) {
        Double d2 = null;
        if (jSONObject != null) {
            try {
                this.a = jSONObject;
                this.f4955b = jSONObject.optString("auctionId", (String) null);
                this.c = jSONObject.optString("adUnit", (String) null);
                this.d = jSONObject.optString("mediationAdUnitName", (String) null);
                this.e = jSONObject.optString("mediationAdUnitId", (String) null);
                this.f = jSONObject.optString("adFormat", (String) null);
                this.g = jSONObject.optString("country", (String) null);
                this.h = jSONObject.optString("ab", (String) null);
                this.i = jSONObject.optString("segmentName", (String) null);
                this.j = jSONObject.optString("placement", (String) null);
                this.k = jSONObject.optString("adNetwork", (String) null);
                this.l = jSONObject.optString("instanceName", (String) null);
                this.m = jSONObject.optString("instanceId", (String) null);
                this.o = jSONObject.optString("precision", (String) null);
                this.q = jSONObject.optString("encryptedCPM", (String) null);
                this.r = jSONObject.optString("creativeId", (String) null);
                double optDouble = jSONObject.optDouble(IMPRESSION_DATA_KEY_LIFETIME_REVENUE);
                this.p = Double.isNaN(optDouble) ? null : Double.valueOf(optDouble);
                double optDouble2 = jSONObject.optDouble("revenue");
                if (!Double.isNaN(optDouble2)) {
                    d2 = Double.valueOf(optDouble2);
                }
                this.n = d2;
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("error parsing impression " + e2.getMessage());
            }
        }
    }
}
