package com.applovin.impl;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.k2;
import com.applovin.impl.l;
import com.applovin.impl.mediation.debugger.ui.testmode.AdControlButton;
import com.applovin.impl.sdk.o;
import com.applovin.impl.v;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.facebook.login.cWbN6pumKk;
import com.ironsource.sv;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.List;
import oOOO0O0O.o00ooOO.C3380OooO0OO;

public abstract class k extends d3 implements AdControlButton.a, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, v.a {
    /* access modifiers changed from: private */
    public com.applovin.impl.sdk.k a;

    /* renamed from: b  reason: collision with root package name */
    private m f3338b;
    private v7 c;
    private l d;
    private MaxAdView e;
    private MaxInterstitialAd f;
    private MaxAppOpenAd g;
    private MaxRewardedAd h;
    /* access modifiers changed from: private */
    public MaxNativeAdView i;
    /* access modifiers changed from: private */
    public MaxNativeAdLoader j;
    /* access modifiers changed from: private */
    public MaxAd k;
    private q l;
    private List m;
    private ListView n;
    private View o;
    private AdControlButton p;
    private TextView q;
    private v r;

    public class a extends MaxNativeAdListener {
        public a() {
        }

        public void onNativeAdClicked(MaxAd maxAd) {
            k.this.onAdClicked(maxAd);
        }

        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            k.this.onAdLoadFailed(str, maxError);
        }

        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (k.this.k != null) {
                k.this.j.destroy(k.this.k);
            }
            MaxAd unused = k.this.k = maxAd;
            if (maxNativeAdView != null) {
                MaxNativeAdView unused2 = k.this.i = maxNativeAdView;
            } else {
                k kVar = k.this;
                com.applovin.impl.sdk.k unused3 = k.this.a;
                MaxNativeAdView unused4 = kVar.i = new MaxNativeAdView(MaxNativeAdView.MEDIUM_TEMPLATE_1, com.applovin.impl.sdk.k.o());
                k.this.j.render(k.this.i, maxAd);
            }
            k.this.onAdLoaded(maxAd);
        }
    }

    public com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(m mVar, n nVar, v7 v7Var, com.applovin.impl.sdk.k kVar) {
        List a2;
        this.a = kVar;
        this.f3338b = mVar;
        this.c = v7Var;
        this.m = kVar.s0().b();
        l lVar = new l(mVar, nVar, v7Var, this);
        this.d = lVar;
        lVar.a((k2.a) new cWbN6pumKk((Object) this, (Object) kVar, (Object) mVar, (Object) nVar));
        b();
        if (!mVar.f().f()) {
            return;
        }
        if ((v7Var == null || v7Var.b().d().D()) && (a2 = kVar.U().a(mVar.c())) != null && !a2.isEmpty()) {
            this.r = new v(a2, mVar.a(), getApplicationContext(), (v.a) this);
        }
    }

    public void onAdClicked(MaxAd maxAd) {
        a7.a(sv.f, maxAd, (Context) this);
    }

    public void onAdCollapsed(MaxAd maxAd) {
        a7.a("onAdCollapsed", maxAd, (Context) this);
    }

    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        this.p.setControlState(AdControlButton.b.LOAD);
        this.q.setText("");
        a7.a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), (Context) this);
    }

    public void onAdDisplayed(MaxAd maxAd) {
        a7.a("onAdDisplayed", maxAd, (Context) this);
    }

    public void onAdExpanded(MaxAd maxAd) {
        a7.a("onAdExpanded", maxAd, (Context) this);
    }

    public void onAdHidden(MaxAd maxAd) {
        a7.a("onAdHidden", maxAd, (Context) this);
    }

    public void onAdLoadFailed(String str, MaxError maxError) {
        this.p.setControlState(AdControlButton.b.LOAD);
        this.q.setText("");
        if (204 == maxError.getCode()) {
            a7.a("No Fill", "No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", (Context) this);
            return;
        }
        a7.a("", "Failed to load with error code: " + maxError.getCode(), (Context) this);
    }

    public void onAdLoaded(MaxAd maxAd) {
        TextView textView = this.q;
        textView.setText(maxAd.getNetworkName() + " ad loaded");
        this.p.setControlState(AdControlButton.b.SHOW);
        if (maxAd.getFormat().isAdViewAd()) {
            a((ViewGroup) this.e, maxAd.getFormat().getSize());
        } else if (MaxAdFormat.NATIVE == this.f3338b.a()) {
            a((ViewGroup) this.i, MaxAdFormat.MREC.getSize());
        }
    }

    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.e.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.g.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.h.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.j.setLocalExtraParameter("amazon_ad_response", dTBAdResponse);
        }
        a(maxAdFormat);
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        a7.a("onAdRevenuePaid", maxAd, (Context) this);
    }

    public void onClick(AdControlButton adControlButton) {
        if (this.a.s0().c()) {
            a7.a("Not Supported", "Ad loads are not supported while Test Mode is enabled. Please restart the app.", (Context) this);
        } else if (this.d.j() != this.f3338b.f()) {
            a7.a("Not Supported", "You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.", (Context) this);
        } else {
            MaxAdFormat a2 = this.f3338b.a();
            AdControlButton.b bVar = AdControlButton.b.LOAD;
            if (bVar == adControlButton.getControlState()) {
                adControlButton.setControlState(AdControlButton.b.LOADING);
                v vVar = this.r;
                if (vVar != null) {
                    vVar.a();
                } else {
                    a(a2);
                }
            } else if (AdControlButton.b.SHOW == adControlButton.getControlState()) {
                if (!a2.isAdViewAd() && a2 != MaxAdFormat.NATIVE) {
                    adControlButton.setControlState(bVar);
                }
                b(a2);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_ad_unit_detail_activity);
        setTitle(this.d.k());
        this.n = (ListView) findViewById(R.id.listView);
        this.o = findViewById(R.id.ad_presenter_view);
        this.p = (AdControlButton) findViewById(R.id.ad_control_button);
        this.q = (TextView) findViewById(R.id.status_textview);
        this.n.setAdapter(this.d);
        this.q.setText(a());
        this.q.setTypeface(Typeface.DEFAULT_BOLD);
        this.p.setOnClickListener(this);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setPadding(0, 10, 0, 0);
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setShadowLayer((float) 10, 0.0f, (float) -10, 855638016);
        shapeDrawable.setShape(new RectShape());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable});
        layerDrawable.setLayerInset(0, 0, 10, 0, 0);
        this.o.setBackground(layerDrawable);
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.c != null) {
            this.a.s0().a(this.m);
        }
        MaxAdView maxAdView = this.e;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.f;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxAppOpenAd maxAppOpenAd = this.g;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.h;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.j;
        if (maxNativeAdLoader != null) {
            MaxAd maxAd = this.k;
            if (maxAd != null) {
                maxNativeAdLoader.destroy(maxAd);
            }
            this.j.destroy();
        }
    }

    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        a7.a("onUserRewarded", maxAd, (Context) this);
    }

    private void b() {
        String c2 = this.f3338b.c();
        if (this.f3338b.a().isAdViewAd()) {
            MaxAdView maxAdView = new MaxAdView(c2, this.f3338b.a(), this.a.y0(), this);
            this.e = maxAdView;
            maxAdView.setExtraParameter("adaptive_banner", PdfBoolean.FALSE);
            this.e.setExtraParameter("disable_auto_retries", "true");
            this.e.setExtraParameter("disable_precache", "true");
            this.e.setExtraParameter("allow_pause_auto_refresh_immediately", "true");
            this.e.stopAutoRefresh();
            this.e.setListener(this);
        } else if (MaxAdFormat.INTERSTITIAL == this.f3338b.a()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(c2, this.a.y0(), this);
            this.f = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter("disable_auto_retries", "true");
            this.f.setListener(this);
        } else if (MaxAdFormat.APP_OPEN == this.f3338b.a()) {
            MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(c2, this.a.y0());
            this.g = maxAppOpenAd;
            maxAppOpenAd.setExtraParameter("disable_auto_retries", "true");
            this.g.setListener(this);
        } else if (MaxAdFormat.REWARDED == this.f3338b.a()) {
            MaxRewardedAd instance = MaxRewardedAd.getInstance(c2, this.a.y0(), this);
            this.h = instance;
            instance.setExtraParameter("disable_auto_retries", "true");
            this.h.setListener(this);
        } else if (MaxAdFormat.NATIVE == this.f3338b.a()) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(c2, this.a.y0(), this);
            this.j = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter("disable_auto_retries", "true");
            this.j.setNativeAdListener(new a());
            this.j.setRevenueListener(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.k kVar, m mVar, n nVar, d2 d2Var, j2 j2Var) {
        if (j2Var instanceof l.b) {
            d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new cWbN6pumKk((Object) j2Var, (Object) mVar, (Object) nVar, (Object) kVar));
        }
    }

    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.e.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.f.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.g.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.h.setLocalExtraParameter("amazon_ad_error", adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.j.setLocalExtraParameter("amazon_ad_error", adError);
        }
        a(maxAdFormat);
    }

    private void a(MaxAdFormat maxAdFormat) {
        StringBuilder sb = new StringBuilder("Loading live ");
        sb.append(maxAdFormat.getDisplayName());
        sb.append(" Ad from ");
        v7 v7Var = this.c;
        sb.append(v7Var != null ? v7Var.b().a() : this.d.j().c());
        o.g("MaxDebuggerAdUnitDetailActivity", sb.toString());
        if (this.c != null) {
            this.a.s0().a(this.c.b().b());
        }
        if (maxAdFormat.isAdViewAd()) {
            this.e.setPlacement("[Mediation Debugger Live Ad]");
            this.e.loadAd();
        } else if (MaxAdFormat.INTERSTITIAL == this.f3338b.a()) {
            this.f.loadAd();
        } else if (MaxAdFormat.APP_OPEN == this.f3338b.a()) {
            this.g.loadAd();
        } else if (MaxAdFormat.REWARDED == this.f3338b.a()) {
            this.h.loadAd();
        } else if (MaxAdFormat.NATIVE == this.f3338b.a()) {
            this.j.setPlacement("[Mediation Debugger Live Ad]");
            this.j.loadAd();
        } else {
            a7.a("Live ads currently unavailable for ad format", (Context) this);
        }
    }

    private void a(ViewGroup viewGroup, AppLovinSdkUtils.Size size) {
        if (this.l == null) {
            q qVar = new q(viewGroup, size, this);
            this.l = qVar;
            qVar.setOnDismissListener(new C3380OooO0OO(this, 0));
            this.l.show();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        this.l = null;
    }

    private void b(MaxAdFormat maxAdFormat) {
        StringBuilder sb = new StringBuilder("Showing live ");
        sb.append(maxAdFormat.getDisplayName());
        sb.append(" Ad from ");
        v7 v7Var = this.c;
        sb.append(v7Var != null ? v7Var.b().a() : this.d.j().c());
        o.g("MaxDebuggerAdUnitDetailActivity", sb.toString());
        if (maxAdFormat.isAdViewAd()) {
            a((ViewGroup) this.e, maxAdFormat.getSize());
        } else if (MaxAdFormat.INTERSTITIAL == this.f3338b.a()) {
            this.f.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.APP_OPEN == this.f3338b.a()) {
            this.g.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.REWARDED == this.f3338b.a()) {
            this.h.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.NATIVE == this.f3338b.a()) {
            a((ViewGroup) this.i, MaxAdFormat.MREC.getSize());
        }
    }

    private String a() {
        if (this.a.s0().c()) {
            return "Not supported while Test Mode is enabled";
        }
        if (this.d.j() != this.f3338b.f()) {
            return "This waterfall is not targeted for the current device";
        }
        return "Tap to load an ad";
    }
}
