package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class M5 extends L5 {
    public final InterstitialAdEventListener a;

    public M5(InterstitialAdEventListener interstitialAdEventListener) {
        C8255OooO0o0.OooOOO0(interstitialAdEventListener, "adEventListener");
        this.a = interstitialAdEventListener;
    }

    public final void a(Object obj, Map map) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "ad");
        C8255OooO0o0.OooOOO0(map, "params");
        this.a.onAdClicked(inMobiInterstitial, map);
    }

    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "ad");
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiInterstitial, adMetaInfo);
    }

    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "ad");
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiInterstitial, adMetaInfo);
    }

    public final void a(Object obj) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "ad");
        this.a.onAdImpression(inMobiInterstitial);
    }

    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "ad");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        this.a.onAdLoadFailed(inMobiInterstitial, inMobiAdRequestStatus);
    }

    public final void a(Object obj, String str) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "ad");
        C8255OooO0o0.OooOOO0(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", new Class[]{InterstitialAdEventListener.class, InMobiInterstitial.class, String.class});
            C8255OooO0o0.OooOO0o(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), new Object[]{this.a, inMobiInterstitial, str});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
