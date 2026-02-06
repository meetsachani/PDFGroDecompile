package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import java.lang.reflect.Method;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.v7  reason: case insensitive filesystem */
public final class C6046v7 extends C6032u7 {
    public final NativeAdEventListener a;

    public C6046v7(NativeAdEventListener nativeAdEventListener) {
        C8255OooO0o0.OooOOO0(nativeAdEventListener, "adEventListener");
        this.a = nativeAdEventListener;
    }

    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiNative, adMetaInfo);
    }

    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiNative, adMetaInfo);
    }

    public final void a(Object obj) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
        this.a.onAdImpression(inMobiNative);
    }

    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        this.a.onAdLoadFailed(inMobiNative, inMobiAdRequestStatus);
    }

    public final void a(Object obj, String str) {
        InMobiNative inMobiNative = (InMobiNative) obj;
        C8255OooO0o0.OooOOO0(inMobiNative, "ad");
        C8255OooO0o0.OooOOO0(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", new Class[]{NativeAdEventListener.class, InMobiNative.class, String.class});
            C8255OooO0o0.OooOO0o(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), new Object[]{this.a, inMobiNative, str});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
