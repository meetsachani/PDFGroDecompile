package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import java.util.HashMap;

public class e {
    private static HashMap<String, Class> d = new HashMap<>();
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private Object f5752b;
    private WindVaneWebView c;

    public e(Context context, WindVaneWebView windVaneWebView) {
        this.a = context;
        this.c = windVaneWebView;
        a();
    }

    public void a(Context context) {
        this.a = context;
    }

    public void a(Object obj) {
        this.f5752b = obj;
    }

    private Object a(String str, WindVaneWebView windVaneWebView, Context context) {
        Class cls = d.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!g.class.isAssignableFrom(cls)) {
                return null;
            }
            g gVar = (g) cls.newInstance();
            gVar.initialize(context, windVaneWebView);
            gVar.initialize(this.f5752b, windVaneWebView);
            return gVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(String str, Class cls) {
        if (d == null) {
            d = new HashMap<>();
        }
        d.put(str, cls);
    }

    public Object a(String str) {
        if (d == null) {
            d = new HashMap<>();
        }
        return a(str, this.c, this.a);
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0031 */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0037 A[Catch:{ Exception -> 0x0044 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
            r2 = this;
            java.lang.Class<com.mbridge.msdk.interstitial.signalcommon.interstitial> r0 = com.mbridge.msdk.interstitial.signalcommon.interstitial.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.a     // Catch:{ ClassNotFoundException -> 0x0007 }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x0007 }
        L_0x0007:
            java.lang.Class<com.mbridge.msdk.video.signal.communication.RewardSignal> r0 = com.mbridge.msdk.video.signal.communication.RewardSignal.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.f5739b     // Catch:{ ClassNotFoundException -> 0x000e }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x000e }
        L_0x000e:
            java.lang.Class<com.mbridge.msdk.video.signal.communication.VideoCommunication> r0 = com.mbridge.msdk.video.signal.communication.VideoCommunication.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.c     // Catch:{ ClassNotFoundException -> 0x0015 }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x0015 }
        L_0x0015:
            java.lang.Class<com.mbridge.msdk.mbsignalcommon.mraid.MraidSignalCommunication> r0 = com.mbridge.msdk.mbsignalcommon.mraid.MraidSignalCommunication.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.e     // Catch:{ ClassNotFoundException -> 0x001c }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x001c }
        L_0x001c:
            java.lang.Class<com.mbridge.msdk.mbsignalcommon.communication.BannerSignalPlugin> r0 = com.mbridge.msdk.mbsignalcommon.communication.BannerSignalPlugin.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.f     // Catch:{ ClassNotFoundException -> 0x0023 }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x0023 }
        L_0x0023:
            java.lang.Class<com.mbridge.msdk.splash.signal.SplashSignal> r0 = com.mbridge.msdk.splash.signal.SplashSignal.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.g     // Catch:{ ClassNotFoundException -> 0x002a }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x002a }
        L_0x002a:
            java.lang.Class<com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebGLCheckSignal> r0 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebGLCheckSignal.class
            java.lang.String r1 = com.mbridge.msdk.mbsignalcommon.base.e.h     // Catch:{ ClassNotFoundException -> 0x0031 }
            r2.a(r1, r0)     // Catch:{ ClassNotFoundException -> 0x0031 }
        L_0x0031:
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ Exception -> 0x0044 }
            if (r0 == 0) goto L_0x0044
            java.lang.String r0 = "com.mbridge.msdk.mbsignalcommon.confirmation.bridge.ConfirmationJsBridgePlugin"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x0044 }
            java.lang.String r1 = r0.getSimpleName()     // Catch:{ Exception -> 0x0044 }
            r2.a(r1, r0)     // Catch:{ Exception -> 0x0044 }
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbsignalcommon.windvane.e.a():void");
    }
}
