package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.kd;
import com.ironsource.adqualitysdk.sdk.i.n;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class ISAdQualitySegment {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private final long f73;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private final Map<String, String> f74;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private double f75;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final AtomicBoolean f76;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final String f77;

    /* renamed from: ｋ  reason: contains not printable characters */
    private final int f78;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final String f79;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final int f80;

    public static class Builder {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private long f81 = 0;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private double f82 = -1.0d;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private AtomicBoolean f83 = null;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private Map<String, String> f84 = new HashMap();

        /* renamed from: ﻐ  reason: contains not printable characters */
        private int f85 = -1;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private String f86;

        /* renamed from: ｋ  reason: contains not printable characters */
        private double f87 = 999999.99d;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private int f88 = -1;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private String f89;

        public ISAdQualitySegment build() {
            return new ISAdQualitySegment(this.f89, this.f88, this.f86, this.f85, this.f83, this.f82, this.f81, new HashMap(this.f84), (byte) 0);
        }

        public Builder setAge(int i) {
            if (i == 0) {
                return this;
            }
            if (i <= 0 || i > 199) {
                StringBuilder sb = new StringBuilder("setAge( ");
                sb.append(i);
                sb.append(" ) age must be between 1-199");
                n.m3954("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f88 = i;
            }
            return this;
        }

        public Builder setCustomData(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            try {
                if (this.f84.size() >= 5) {
                    StringBuilder sb = new StringBuilder("setCustomData( ");
                    sb.append(str);
                    sb.append(" , ");
                    sb.append(str2);
                    sb.append(" ) limited to 5 custom values. Ignoring custom value.");
                    n.m3954("ISAdQualitySegment Builder", sb.toString());
                } else if (!kd.m3893(str) || !kd.m3893(str2) || !kd.m3884(str, 32) || !kd.m3884(str2, 32)) {
                    StringBuilder sb2 = new StringBuilder("setCustomData( ");
                    sb2.append(str);
                    sb2.append(" , ");
                    sb2.append(str2);
                    sb2.append(" ) key and value must be alphanumeric and 1-32 in length");
                    n.m3954("ISAdQualitySegment Builder", sb2.toString());
                } else {
                    this.f84.put("sgct_".concat(String.valueOf(str)), str2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return this;
        }

        public Builder setGender(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            Locale locale = Locale.ENGLISH;
            if (str.toLowerCase(locale).equals(IronSourceConstants.a.f4985b) || str.toLowerCase(locale).equals(IronSourceConstants.a.c)) {
                this.f86 = str.toLowerCase(locale);
            } else {
                StringBuilder sb = new StringBuilder("setGender( ");
                sb.append(str);
                sb.append(" ) is invalid");
                n.m3954("ISAdQualitySegment Builder", sb.toString());
            }
            return this;
        }

        public Builder setInAppPurchasesTotal(double d) {
            if (d < 0.0d || d >= this.f87) {
                StringBuilder sb = new StringBuilder("setIAPTotal( ");
                sb.append(d);
                sb.append(" ) iapt must be between 0-");
                sb.append(this.f87);
                n.m3954("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f82 = Math.floor(d * 100.0d) / 100.0d;
            }
            return this;
        }

        public Builder setIsPaying(boolean z) {
            if (this.f83 == null) {
                this.f83 = new AtomicBoolean();
            }
            this.f83.set(z);
            return this;
        }

        public Builder setLevel(int i) {
            if (i == 0) {
                return this;
            }
            if (i <= 0 || i >= 999999) {
                StringBuilder sb = new StringBuilder("setLevel( ");
                sb.append(i);
                sb.append(" ) level must be between 1-999999");
                n.m3954("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f85 = i;
            }
            return this;
        }

        public Builder setSegmentName(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if (!kd.m3893(str) || !kd.m3884(str, 32)) {
                StringBuilder sb = new StringBuilder("setSegmentName( ");
                sb.append(str);
                sb.append(" ) segment name must be alphanumeric and 1-32 in length");
                n.m3954("ISAdQualitySegment Builder", sb.toString());
            } else {
                this.f89 = str;
            }
            return this;
        }

        public Builder setUserCreationDate(long j) {
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i == 0) {
                return this;
            }
            if (i > 0) {
                this.f81 = j;
            } else {
                StringBuilder sb = new StringBuilder("setUserCreationDate( ");
                sb.append(j);
                sb.append(" ) is an invalid timestamp");
                n.m3954("ISAdQualitySegment Builder", sb.toString());
            }
            return this;
        }
    }

    public /* synthetic */ ISAdQualitySegment(String str, int i, String str2, int i2, AtomicBoolean atomicBoolean, double d, long j, Map map, byte b2) {
        this(str, i, str2, i2, atomicBoolean, d, j, map);
    }

    public int getAge() {
        return this.f78;
    }

    public Map<String, String> getCustomData() {
        return this.f74;
    }

    public String getGender() {
        return this.f77;
    }

    public double getInAppPurchasesTotal() {
        return this.f75;
    }

    public AtomicBoolean getIsPaying() {
        return this.f76;
    }

    public int getLevel() {
        return this.f80;
    }

    public String getName() {
        return this.f79;
    }

    public long getUserCreationDate() {
        return this.f73;
    }

    private ISAdQualitySegment(String str, int i, String str2, int i2, AtomicBoolean atomicBoolean, double d, long j, Map<String, String> map) {
        this.f79 = str;
        this.f78 = i;
        this.f77 = str2;
        this.f80 = i2;
        this.f76 = atomicBoolean;
        this.f75 = d;
        this.f73 = j;
        this.f74 = map;
    }
}
