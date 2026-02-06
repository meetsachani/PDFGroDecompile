package com.applovin.impl.sdk.ad;

import android.os.Bundle;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.k;
import com.applovin.impl.t;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public final class c extends AppLovinAdImpl {
    private AppLovinAd d;
    private final t e;

    public c(t tVar, k kVar) {
        super(new JSONObject(), new JSONObject(), kVar);
        this.e = tVar;
    }

    private AppLovinAd d() {
        return (AppLovinAd) this.sdk.i().f(this.e);
    }

    private String e() {
        t adZone = getAdZone();
        if (adZone == null || adZone.i()) {
            return null;
        }
        return adZone.e();
    }

    public void a(AppLovinAd appLovinAd) {
        this.d = appLovinAd;
    }

    public AppLovinAd c() {
        AppLovinAd appLovinAd = this.d;
        return appLovinAd != null ? appLovinAd : d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        AppLovinAd c = c();
        return c != null ? c.equals(obj) : super.equals(obj);
    }

    public AppLovinAd f() {
        return this.d;
    }

    public s3 getAdEventTracker() {
        return null;
    }

    public long getAdIdNumber() {
        AppLovinAd c = c();
        if (c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) c).getAdIdNumber();
        }
        return 0;
    }

    public t getAdZone() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) c();
        return appLovinAdImpl != null ? appLovinAdImpl.getAdZone() : this.e;
    }

    public long getCreatedAtMillis() {
        AppLovinAd c = c();
        if (c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) c).getCreatedAtMillis();
        }
        return 0;
    }

    public Bundle getDirectDownloadParameters() {
        return new Bundle();
    }

    public String getDirectDownloadToken() {
        return null;
    }

    public String getOpenMeasurementContentUrl() {
        return null;
    }

    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    public List getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    public JSONObject getOriginalFullResponse() {
        AppLovinAd c = c();
        if (c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) c).getOriginalFullResponse();
        }
        return null;
    }

    public AppLovinAdSize getSize() {
        return getAdZone().f();
    }

    public AppLovinAdType getType() {
        return getAdZone().g();
    }

    public String getZoneId() {
        if (this.e.i()) {
            return null;
        }
        return this.e.e();
    }

    public int hashCode() {
        AppLovinAd c = c();
        return c != null ? c.hashCode() : super.hashCode();
    }

    public boolean isDirectDownloadEnabled() {
        return false;
    }

    public boolean isExpired() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) c();
        return appLovinAdImpl != null && appLovinAdImpl.isExpired();
    }

    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    public boolean isVideoAd() {
        AppLovinAd c = c();
        return (c instanceof AppLovinAdImpl) && ((AppLovinAdImpl) c).isVideoAd();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AppLovinAd{ #");
        sb.append(getAdIdNumber());
        sb.append(", adType=");
        sb.append(getType());
        sb.append(", adSize=");
        sb.append(getSize());
        sb.append(", zoneId='");
        return C2371HISPj7KHQ7.OooO0oO(sb, e(), "'}");
    }
}
