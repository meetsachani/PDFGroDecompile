package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class G1 extends F1 {
    public final BannerAdEventListener a;

    public G1(BannerAdEventListener bannerAdEventListener) {
        C8255OooO0o0.OooOOO0(bannerAdEventListener, "adEventListener");
        this.a = bannerAdEventListener;
    }

    public final void a(Object obj, Map map) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        C8255OooO0o0.OooOOO0(inMobiBanner, "ad");
        C8255OooO0o0.OooOOO0(map, "params");
        this.a.onAdClicked(inMobiBanner, map);
    }

    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        C8255OooO0o0.OooOOO0(inMobiBanner, "ad");
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiBanner, adMetaInfo);
    }

    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        C8255OooO0o0.OooOOO0(inMobiBanner, "ad");
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiBanner, adMetaInfo);
    }

    public final void a(Object obj) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        C8255OooO0o0.OooOOO0(inMobiBanner, "ad");
        this.a.onAdImpression(inMobiBanner);
    }

    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        C8255OooO0o0.OooOOO0(inMobiBanner, "ad");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        this.a.onAdLoadFailed(inMobiBanner, inMobiAdRequestStatus);
    }

    public final void a(Object obj, String str) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        C8255OooO0o0.OooOOO0(inMobiBanner, "ad");
        C8255OooO0o0.OooOOO0(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", new Class[]{BannerAdEventListener.class, InMobiBanner.class, String.class});
            C8255OooO0o0.OooOO0o(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), new Object[]{this.a, inMobiBanner, str});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
