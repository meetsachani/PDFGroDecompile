package oOOO0O0O.o00ooOO;

import android.content.SharedPreferences;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.a;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.k2;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.h;
import com.applovin.impl.q5;
import com.applovin.impl.s4;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.b;
import com.applovin.impl.sdk.f;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.t5;
import com.applovin.impl.y0;
import com.applovin.impl.y7;
import com.applovin.impl.z4;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.facebook.appevents.codeless.CodelessMatcher;
import com.facebook.appevents.suggestedevents.ViewObserver;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.widget.ToolTipPopup;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.Map;
import oOOO0O0O.o0OO.OooO0O0;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOO.C4021HISPj7KHQ7;
import oOOO0O0O.o0OOo00.OooO0OO;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo0O.o00000O;
import oOOO0O0O.o0OOo0OO.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00ooOO.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C3381OooO0Oo implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3381OooO0Oo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((k2) this.o0000OO).notifyDataSetChanged();
                return;
            case 1:
                ((SharedPreferences.Editor) this.o0000OO).commit();
                return;
            case 2:
                ((q5) this.o0000OO).e();
                return;
            case 3:
                ((s4) this.o0000OO).c();
                return;
            case 4:
                ((t5) this.o0000OO).e();
                return;
            case 5:
                ((a) this.o0000OO).b();
                return;
            case 6:
                ((y0) this.o0000OO).notifyDataSetChanged();
                return;
            case 7:
                ((y7) this.o0000OO).a();
                return;
            case 8:
                ((z4) this.o0000OO).h();
                return;
            case 9:
                ((AppLovinFullscreenActivity) this.o0000OO).c();
                return;
            case 10:
                ((h) this.o0000OO).l();
                return;
            case 11:
                AppLovinBroadcastManager.sendBroadcastSync((CommunicatorMessageImpl) this.o0000OO, (Map<String, Object>) null);
                return;
            case 12:
                ((MaxFullscreenAdImpl) this.o0000OO).b();
                return;
            case 13:
                ((MaxFullscreenAdImpl.b) this.o0000OO).a();
                return;
            case 14:
                ((b) this.o0000OO).c();
                return;
            case 15:
                ((f) this.o0000OO).i();
                return;
            case 16:
                ((l) this.o0000OO).S();
                return;
            case 17:
                ((AppLovinNativeAdImpl) this.o0000OO).lambda$unregisterViewsForInteraction$0();
                return;
            case 18:
                ((com.applovin.impl.sdk.network.b) this.o0000OO).e();
                return;
            case 19:
                ((MaxAdPlacer) this.o0000OO).b();
                return;
            case 20:
                ((MaxNativeAdView) this.o0000OO).a();
                return;
            case 21:
                CodelessMatcher codelessMatcher = (CodelessMatcher) this.o0000OO;
                CodelessMatcher.Companion companion = CodelessMatcher.Companion;
                Class<CodelessMatcher> cls = CodelessMatcher.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(codelessMatcher, "this$0");
                        codelessMatcher.HISPj7KHQ7();
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            case 22:
                ViewObserver.HISPj7KHQ7((ViewObserver) this.o0000OO);
                return;
            case 23:
                ((OooO0O0) this.o0000OO).HISPj7KHQ7();
                return;
            case 24:
                ToolTipPopup toolTipPopup = (ToolTipPopup) this.o0000OO;
                ToolTipPopup.Companion companion2 = ToolTipPopup.Companion;
                Class<ToolTipPopup> cls2 = ToolTipPopup.class;
                if (!CrashShieldHandler.isObjectCrashing(cls2)) {
                    try {
                        C8255OooO0o0.OooOOO0(toolTipPopup, "this$0");
                        toolTipPopup.dismiss();
                        return;
                    } catch (Throwable th2) {
                        CrashShieldHandler.handleThrowable(th2, cls2);
                        return;
                    }
                } else {
                    return;
                }
            case 25:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OO;
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) wja3o2vx62.o0000OOO;
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.Wja3o2vx62(0, new cWbN6pumKk(n.AD_ACTIVITY_LAUNCHER_TIMEOUT, (String) null, (Throwable) null));
                    wja3o2vx62.o0000OOO = null;
                    return;
                }
                return;
            case 26:
                C4021HISPj7KHQ7 hISPj7KHQ72 = (C4021HISPj7KHQ7) this.o0000OO;
                long j = hISPj7KHQ72.eyd3OXAZgV;
                hISPj7KHQ72.Wja3o2vx62.getClass();
                if (j >= System.currentTimeMillis()) {
                    synchronized (hISPj7KHQ72.BsUTWEAMAI) {
                        try {
                            if (hISPj7KHQ72.R7N8DF4OVS != null) {
                                hISPj7KHQ72.HISPj7KHQ7.postDelayed(new C3381OooO0Oo(hISPj7KHQ72, 26), hISPj7KHQ72.DxDJysLV5r);
                                return;
                            }
                            return;
                        } catch (Throwable th3) {
                            while (true) {
                                throw th3;
                                break;
                            }
                        }
                    }
                } else {
                    synchronized (hISPj7KHQ72.BsUTWEAMAI) {
                        try {
                            com.five_corp.ad.internal.time.b bVar = hISPj7KHQ72.R7N8DF4OVS;
                            if (bVar != null) {
                                hISPj7KHQ72.R7N8DF4OVS = null;
                                hISPj7KHQ72.cWbN6pumKk = true;
                                bVar.a();
                                return;
                            }
                            return;
                        } catch (Throwable th4) {
                            while (true) {
                                throw th4;
                                break;
                            }
                        }
                    }
                }
            case 27:
                ((OooO) ((OooO0OO) this.o0000OO).guard).Oooo000(new R7N8DF4OVS((OooO0OO) this.o0000OO, 13));
                return;
            case 28:
                ((o00000O) this.o0000OO).cWbN6pumKk();
                return;
            default:
                SJowARcXwM.OooOoo0((SJowARcXwM) this.o0000OO);
                return;
        }
    }
}
