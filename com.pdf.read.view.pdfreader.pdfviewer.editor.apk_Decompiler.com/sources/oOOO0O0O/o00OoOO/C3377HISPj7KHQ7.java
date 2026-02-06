package oOOO0O0O.o00ooOO;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.util.Patterns;
import android.view.ViewGroup;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.impl.a1;
import com.applovin.impl.adview.a;
import com.applovin.impl.g0;
import com.applovin.impl.h2;
import com.applovin.impl.i;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.h;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.t2;
import com.applovin.impl.y1;
import com.applovin.impl.z1;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAd;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.suggestedevents.ViewOnClickListener;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.adselector.b;
import com.five_corp.ad.internal.beacon.f;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.hub.ad_instance.d;
import com.five_corp.ad.internal.n;
import com.google.ads.mediation.mintegral.MintegralMediationAdapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.ump.FormError;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C5834h;
import com.inmobi.media.C5848hd;
import com.inmobi.media.C5863id;
import com.inmobi.media.C6101z6;
import com.inmobi.media.G6;
import com.inmobi.media.S7;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter;
import com.ironsource.bt;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.ts;
import com.ironsource.vs;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o00O0OoO.C2183OooOOO0;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.OooO0O0;
import oOOO0O0O.o0OO0o00.OyIbF7L6XB;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0oO.C3995HISPj7KHQ7;
import oOOO0O0O.o0OO0oo0.C4000eyd3OXAZgV;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.o0OOOOo.C4024BsUTWEAMAI;
import oOOO0O0O.o0OOOOo.OooO00o;
import oOOO0O0O.o0OOOo.C4043OooO00o;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOOoOo.OooOO0;
import oOOO0O0O.o0OOoooO.C4501DxDJysLV5r;
import oOOO0O0O.o0OOoooO.C4503Wja3o2vx62;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3377HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C3377HISPj7KHQ7(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
        this.o0000OO = obj4;
    }

    public final void run() {
        C4024BsUTWEAMAI bsUTWEAMAI;
        switch (this.o0000OO0) {
            case 0:
                ((a1) this.o0000OOO).a((a) this.o0000OOo, (Activity) this.o0000OO, (String) this.o0000Oo0);
                return;
            case 1:
                ((h2) this.o0000OOO).a((ViewGroup) this.o0000OOo, (Activity) this.o0000OO, (AppLovinFullscreenAdViewObserver) this.o0000Oo0);
                return;
            case 2:
                ((i) this.o0000OOO).a((i.b) this.o0000OOo, (String) this.o0000Oo0, (String) this.o0000OO);
                return;
            case 3:
                l2.b((AppLovinAdViewEventListener) this.o0000OOO, (AppLovinAd) this.o0000OOo, (AppLovinAdView) this.o0000OO, (AppLovinAdViewDisplayErrorCode) this.o0000Oo0);
                return;
            case 4:
                ((z1) this.o0000OOO).a((String) this.o0000Oo0, (y1) this.o0000OOo, (JSONObject) this.o0000OO);
                return;
            case 5:
                ((MediationServiceImpl) this.o0000OOO).a((t2) this.o0000OOo, (Long) this.o0000OO, (MaxAdListener) this.o0000Oo0);
                return;
            case 6:
                ((h) this.o0000OOO).a((MaxAdapter.OnCompletionListener) this.o0000OOo, (MaxAdapterInitializationParameters) this.o0000Oo0, (Activity) this.o0000OO);
                return;
            case 7:
                ((h) this.o0000OOO).a((MaxAdapterResponseParameters) this.o0000OOo, (MaxAdFormat) this.o0000Oo0, (Activity) this.o0000OO);
                return;
            case 8:
                ((MaxFullscreenAdImpl) this.o0000OOO).a((Activity) this.o0000OO, (Context) this.o0000OOo, (com.applovin.impl.h) this.o0000Oo0);
                return;
            case 9:
                ((MaxFullscreenAdImpl) this.o0000OOO).a((String) this.o0000Oo0, (String) this.o0000OOo, (Activity) this.o0000OO);
                return;
            case 10:
                ((EventServiceImpl) this.o0000OOO).b((String) this.o0000Oo0, (Map) this.o0000OOo, (Map) this.o0000OO);
                return;
            case 11:
                ((c) this.o0000OOO).a((File) this.o0000OOo, (c.C0018c) this.o0000OO, (c.a) this.o0000Oo0);
                return;
            case 12:
                ((com.applovin.impl.privacy.cmp.a) this.o0000OOO).a((FormError) this.o0000OOo, (g0) this.o0000OO, (a.C0015a) this.o0000Oo0);
                return;
            case 13:
                ImageViewUtils.a((String) this.o0000Oo0, (k) this.o0000OOO, (ImageView) this.o0000OOo, (Uri) this.o0000OO);
                return;
            case 14:
                InAppPurchaseBillingClientWrapperV2V4.eyd3OXAZgV((InAppPurchaseBillingClientWrapperV2V4) this.o0000OOO, (InAppPurchaseUtils.IAPProductType) this.o0000OO, (List) this.o0000Oo0, (Runnable) this.o0000OOo);
                return;
            case 15:
                InAppPurchaseBillingClientWrapperV5V7.Wja3o2vx62((InAppPurchaseBillingClientWrapperV5V7) this.o0000OOO, (Runnable) this.o0000OOo, (InAppPurchaseUtils.IAPProductType) this.o0000OO, (ArrayList) ((List) this.o0000Oo0));
                return;
            case 16:
                ViewOnClickListener.HISPj7KHQ7((JSONObject) this.o0000OOO, (String) this.o0000Oo0, (ViewOnClickListener) this.o0000OOo, (String) this.o0000OO);
                return;
            case 17:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OOO;
                com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx622 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) wja3o2vx62.eyd3OXAZgV;
                Objects.requireNonNull(wja3o2vx622, "informationIconConfig cannot be null");
                String str = (String) this.o0000Oo0;
                if (str != null && Patterns.WEB_URL.matcher(str).matches()) {
                    new C1656OooO0o().HISPj7KHQ7().HISPj7KHQ7((Activity) this.o0000OO, Uri.parse(str));
                }
                C2183OooOOO0 oooOOO0 = (C2183OooOOO0) wja3o2vx622.o0000OOO;
                if (oooOOO0.o0000OO0 != null) {
                    bsUTWEAMAI = new C4024BsUTWEAMAI((Context) wja3o2vx62.HISPj7KHQ7);
                    bsUTWEAMAI.setWebViewClient(new WebViewClient());
                    bsUTWEAMAI.loadData(Base64.encodeToString(oooOOO0.o0000OO0.getBytes(), 0), "text/html", "base64");
                    bsUTWEAMAI.setHorizontalScrollBarEnabled(false);
                    bsUTWEAMAI.setVerticalScrollBarEnabled(false);
                } else {
                    bsUTWEAMAI = null;
                }
                Iterator it2 = ((C4017HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS).BsUTWEAMAI.OooOOOo().iterator();
                while (it2.hasNext()) {
                    HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) ((d) it2.next());
                    OooO00o oooO00o = hISPj7KHQ7.eyd3OXAZgV;
                    if (oooO00o != null) {
                        oOOO0O0O.oOOO0OO0.Wja3o2vx62.cWbN6pumKk(oooO00o.o0000OO.HISPj7KHQ7);
                        if (bsUTWEAMAI != null) {
                            oooO00o.addView(bsUTWEAMAI);
                        }
                    } else if (hISPj7KHQ7.OooOOO0 != null) {
                        int currentPositionMs = hISPj7KHQ7.SJowARcXwM.getCurrentPositionMs();
                        hISPj7KHQ7.HISPj7KHQ7(currentPositionMs);
                        oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx623 = hISPj7KHQ7.OooOOO0;
                        if (!wja3o2vx623.OooO0Oo.getAndSet(true)) {
                            wja3o2vx623.cWbN6pumKk.removeAllViews();
                            wja3o2vx623.OooO0O0 = null;
                            wja3o2vx623.OooO0OO = null;
                            wja3o2vx623.HISPj7KHQ7.finish();
                        }
                        hISPj7KHQ7.OooOOO0 = null;
                        double d = hISPj7KHQ7.OooOO0O;
                        C3981OooO0Oo oooO0Oo = hISPj7KHQ7.OooO0o;
                        oooO0Oo.HISPj7KHQ7.post(new OooO0O0(oooO0Oo, (long) currentPositionMs, d, 6));
                    }
                }
                ((SJowARcXwM) this.o0000OOo).BsUTWEAMAI();
                return;
            case 18:
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) this.o0000OOO;
                oOOO0O0O.o0OOOO0o.HISPj7KHQ7 DxDJysLV5r = ((R7N8DF4OVS) bsUTWEAMAI2.o0000OOO).DxDJysLV5r();
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000Oo0;
                ((Wja3o2vx62) bsUTWEAMAI2.o0000OOo).OooO00o(new C4000eyd3OXAZgV((C3975HISPj7KHQ7) null, (eyd3OXAZgV) this.o0000OOo, (g) this.o0000OO, cwbn6pumkk, DxDJysLV5r, 0, (Long) null, (f) null));
                ((C4017HISPj7KHQ7) bsUTWEAMAI2.o0000Oo0).Wja3o2vx62(cwbn6pumkk.HISPj7KHQ7.f4090b);
                return;
            case 19:
                ((MintegralMediationAdapter) this.o0000OOO).lambda$initialize$0((Map) this.o0000OOo, (Context) this.o0000OO, (InitializationCompleteCallback) this.o0000Oo0);
                return;
            case 20:
                oOOO0O0O.o0OOo000.HISPj7KHQ7.Wja3o2vx62((oOOO0O0O.o0OOo000.HISPj7KHQ7) this.o0000OOO, (C4095OooO0o0) ((C4099OooOOOo) this.o0000OOo), (C4043OooO00o) this.o0000OO, (oOOO0O0O.o0OOOoOo.OooO00o) ((OooOO0) this.o0000Oo0));
                return;
            case 21:
                C4501DxDJysLV5r dxDJysLV5r = (C4501DxDJysLV5r) this.o0000OOO;
                dxDJysLV5r.getClass();
                Iterator it3 = ((List) this.o0000OOo).iterator();
                cWbN6pumKk cwbn6pumkk2 = null;
                while (true) {
                    boolean hasNext = it3.hasNext();
                    b bVar = (b) this.o0000Oo0;
                    if (hasNext) {
                        C3995HISPj7KHQ7 hISPj7KHQ72 = (C3995HISPj7KHQ7) it3.next();
                        C3975HISPj7KHQ7 hISPj7KHQ73 = hISPj7KHQ72.HISPj7KHQ7;
                        oOOO0O0O.o0OO.BsUTWEAMAI bsUTWEAMAI3 = (oOOO0O0O.o0OO.BsUTWEAMAI) this.o0000OO;
                        C4023Wja3o2vx62 wja3o2vx624 = OyIbF7L6XB.HISPj7KHQ7(hISPj7KHQ73, ((OooO0OO) bsUTWEAMAI3.o0000OOO).HISPj7KHQ7.Wja3o2vx62, (g) bsUTWEAMAI3.o0000OO) ? new C4023Wja3o2vx62(true, (cWbN6pumKk) null, hISPj7KHQ72.HISPj7KHQ7) : new C4023Wja3o2vx62(false, new cWbN6pumKk(n.AD_CHECK_ERROR_LAST_FRESH_WIN_AD_NOT_LOADABLE, (String) null, (Throwable) null), (Object) null);
                        if (wja3o2vx624.o0000OO0) {
                            dxDJysLV5r.HISPj7KHQ7.eyd3OXAZgV((C3975HISPj7KHQ7) wja3o2vx624.o0000OOO, (String) null, (OooO0OO) bsUTWEAMAI3.o0000OOO, (g) bsUTWEAMAI3.o0000OO, new C4503Wja3o2vx62(dxDJysLV5r, bVar, 2), new C4503Wja3o2vx62(dxDJysLV5r, bVar, 3));
                            return;
                        }
                        cwbn6pumkk2 = (cWbN6pumKk) wja3o2vx624.o0000OO;
                    } else if (cwbn6pumkk2 != null) {
                        dxDJysLV5r.HISPj7KHQ7(bVar, cwbn6pumkk2);
                        return;
                    } else {
                        dxDJysLV5r.HISPj7KHQ7(bVar, new cWbN6pumKk(n.AD_CHECK_ERROR_WIN_AD_LIST_EMPTY, (String) null, (Throwable) null));
                        return;
                    }
                }
            case 22:
                ((UserMetadata) this.o0000OOO).lambda$setNewSession$0((String) this.o0000Oo0, (Map) this.o0000OOo, (List) this.o0000OO);
                return;
            case 23:
                G6.a((G6) this.o0000OOO, (Context) this.o0000OOo, (String) this.o0000Oo0, (C6101z6) this.o0000OO);
                return;
            case 24:
                S7.a((String) this.o0000Oo0, (S7) this.o0000OOO, (JSONObject) this.o0000OOo, (String) this.o0000OO);
                return;
            case 25:
                C5848hd.b((C5834h) this.o0000OOO, (AdConfig) this.o0000OOo, (C5863id) this.o0000OO, (C5810f5) this.o0000Oo0);
                return;
            case 26:
                InMobiSdk.a((Context) this.o0000OOO, (SdkInitializationListener) this.o0000OOo, (String) this.o0000Oo0, (JSONObject) this.o0000OO);
                return;
            case 27:
                bt.a((ts) this.o0000OOO, (Context) this.o0000OOo, (vs) this.o0000OO, (Context) this.o0000Oo0);
                return;
            case 28:
                IronSourceNativeAdAdapter.loadNativeAdForBidding$lambda$0((IronSourceNativeAdAdapter) this.o0000OOO, (JSONObject) this.o0000OOo, (NativeAdSmashListener) this.o0000OO, (String) this.o0000Oo0);
                return;
            default:
                LevelPlayNativeAd.a((LevelPlayNativeAd) this.o0000OOO, (AdapterNativeAdData) this.o0000OOo, (AdapterNativeAdViewBinder) this.o0000OO, (AdInfo) this.o0000Oo0);
                return;
        }
    }

    public /* synthetic */ C3377HISPj7KHQ7(int i, String str, Object obj, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000Oo0 = str;
        this.o0000OOo = obj2;
        this.o0000OO = obj3;
    }

    public /* synthetic */ C3377HISPj7KHQ7(Object obj, Activity activity, Object obj2, Object obj3, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = activity;
        this.o0000OOo = obj2;
        this.o0000Oo0 = obj3;
    }

    public /* synthetic */ C3377HISPj7KHQ7(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = obj3;
        this.o0000Oo0 = obj4;
    }

    public /* synthetic */ C3377HISPj7KHQ7(String str, Object obj, Object obj2, Comparable comparable, int i) {
        this.o0000OO0 = i;
        this.o0000Oo0 = str;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = comparable;
    }
}
