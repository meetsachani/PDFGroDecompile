package com.vungle.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.ironsource.d9;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0O.C7504DxDJysLV5r;
import oOOO0O0O.oO00oOo.C7533R7N8DF4OVS;
import oOOO0O0O.oO00oOo0.OyIbF7L6XB;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOOO0;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.BsUTWEAMAI;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.OooOO0;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.C7851OoooOoO;
import oOOO0O0O.oO0OOOo0.C7852OoooOoo;
import oOOO0O0O.oO0OOOo0.C7853Ooooo00;
import oOOO0O0O.oO0OOOo0.C7854Ooooo0o;
import oOOO0O0O.oO0OOOo0.C7855OooooO0;
import oOOO0O0O.oO0OOOo0.C7856OooooOO;
import oOOO0O0O.oO0OOOo0.OooO00o;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VungleBannerView extends RelativeLayout {
    @NotNull
    public static final C7852OoooOoo Companion = new C7852OoooOoo((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "VungleBannerView";
    @Nullable
    private OooO00o adListener;
    @NotNull
    private final C7848OoooOOO adSize;
    @NotNull
    private final BsUTWEAMAI adViewImpl;
    @Nullable
    private C7533R7N8DF4OVS adWidget;
    private int calculatedPixelHeight;
    private int calculatedPixelWidth;
    @NotNull
    private final AtomicBoolean destroyed;
    @Nullable
    private oOOO0O0O.oO00oOo0.OooO00o imageView;
    @NotNull
    private final C8218SJowARcXwM impressionTracker$delegate;
    @NotNull
    private final AtomicBoolean isAdAttachedToWindow;
    @NotNull
    private final AtomicBoolean isAdDownloaded;
    @NotNull
    private final AtomicBoolean isInvisibleLogged;
    /* access modifiers changed from: private */
    public boolean isOnImpressionCalled;
    private boolean isReceiverRegistered;
    @NotNull
    private final String placementId;
    /* access modifiers changed from: private */
    @Nullable
    public MRAIDPresenter presenter;
    @NotNull
    private final AtomicBoolean presenterStarted;
    @NotNull
    private final OooOOO0 ringerModeReceiver = new OooOOO0();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleBannerView(@NotNull Context context, @NotNull String str, @NotNull C7848OoooOOO ooooOOO) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(ooooOOO, d9.h.O);
        this.placementId = str;
        this.adSize = ooooOOO;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(context, str, ooooOOO, new eyd3OXAZgV());
        this.adViewImpl = bsUTWEAMAI;
        this.destroyed = new AtomicBoolean(false);
        this.presenterStarted = new AtomicBoolean(false);
        this.isAdDownloaded = new AtomicBoolean(false);
        this.isAdAttachedToWindow = new AtomicBoolean(false);
        this.isInvisibleLogged = new AtomicBoolean(false);
        this.impressionTracker$delegate = HISPj7KHQ7.Wja3o2vx62(new VungleBannerView$impressionTracker$2(context));
        bsUTWEAMAI.setAdListener(new C7851OoooOoO(this));
    }

    /* access modifiers changed from: private */
    public final void checkHardwareAcceleration() {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.w(TAG, "hardwareAccelerated = " + isHardwareAccelerated());
        if (!isHardwareAccelerated()) {
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, Sdk$SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0, this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 10, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void finishAdInternal(boolean z) {
        if (!this.destroyed.get()) {
            this.destroyed.set(true);
            int i = (z ? 4 : 0) | 2;
            MRAIDPresenter mRAIDPresenter = this.presenter;
            if (mRAIDPresenter != null) {
                mRAIDPresenter.stop();
            }
            MRAIDPresenter mRAIDPresenter2 = this.presenter;
            if (mRAIDPresenter2 != null) {
                mRAIDPresenter2.detach(i);
            }
            getImpressionTracker().destroy();
            try {
                ViewParent parent = getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(this);
                }
                removeAllViews();
            } catch (Exception e) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.d(TAG, "Removing webView error: " + e);
            }
        }
    }

    private final OooOO0 getImpressionTracker() {
        return (OooOO0) this.impressionTracker$delegate.getValue();
    }

    public static /* synthetic */ void load$default(VungleBannerView vungleBannerView, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        vungleBannerView.load(str);
    }

    /* access modifiers changed from: private */
    public final void logViewInvisibleOnPlay() {
        if (!this.isInvisibleLogged.getAndSet(true)) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.d(TAG, "ImpressionTracker checked the banner view invisible on play. " + hashCode());
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.adViewImpl.getLogEntry$vungle_ads_release(), "1");
        }
    }

    /* access modifiers changed from: private */
    public final void logViewVisibleOnPlay() {
        String str = this.isInvisibleLogged.get() ? C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER : "2";
        SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.adViewImpl.getLogEntry$vungle_ads_release(), str);
        OooO.Companion.d(TAG, "Log metric AD_VISIBILITY: ".concat(str));
    }

    /* access modifiers changed from: private */
    public final void onBannerAdLoaded(BaseAd baseAd) {
        SJowARcXwM sJowARcXwM = SJowARcXwM.INSTANCE;
        SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.adViewImpl.getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markStart();
        VungleError canPlayAd = this.adViewImpl.getAdInternal$vungle_ads_release().canPlayAd(true);
        if (canPlayAd != null) {
            if (this.adViewImpl.getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                this.adViewImpl.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
            }
            OooO00o oooO00o = this.adListener;
            if (oooO00o != null) {
                oooO00o.onAdFailedToPlay(baseAd, canPlayAd);
                return;
            }
            return;
        }
        C7449OooOo0 advertisement = this.adViewImpl.getAdInternal$vungle_ads_release().getAdvertisement();
        o0000O00 placement = this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement();
        if (advertisement == null || placement == null) {
            OooO00o oooO00o2 = this.adListener;
            if (oooO00o2 != null) {
                oooO00o2.onAdFailedToPlay(baseAd, new AdNotLoadedCantPlay("Ad or Placement is null").setLogEntry$vungle_ads_release(this.adViewImpl.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                return;
            }
            return;
        }
        this.adViewImpl.getAdInternal$vungle_ads_release().cancelDownload$vungle_ads_release();
        try {
            willPresentAdView(advertisement, placement, getAdViewSize());
            this.adViewImpl.getResponseToShowMetric$vungle_ads_release().markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, this.adViewImpl.getResponseToShowMetric$vungle_ads_release(), this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            this.adViewImpl.getShowToCloseMetric$vungle_ads_release().markStart();
            this.adViewImpl.getShowToFailMetric$vungle_ads_release().markStart();
            this.isAdDownloaded.set(true);
            OooO00o oooO00o3 = this.adListener;
            if (oooO00o3 != null) {
                oooO00o3.onAdLoaded(baseAd);
            }
            renderAd();
        } catch (InstantiationException unused) {
        }
    }

    private final void renderAd() {
        if (this.destroyed.get()) {
            OooO.Companion.w(TAG, "renderAd() - destroyed");
        } else if (!this.isAdDownloaded.get()) {
            OooO.Companion.d(TAG, "renderAd() - not ready: not downloaded.");
        } else if (!this.isAdAttachedToWindow.get()) {
            OooO.Companion.d(TAG, "renderAd() - not ready: not attached.");
            logViewInvisibleOnPlay();
        } else {
            if (!this.presenterStarted.getAndSet(true)) {
                this.adViewImpl.getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markEnd();
                SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.adViewImpl.getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release(), this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
                this.adViewImpl.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markStart();
                MRAIDPresenter mRAIDPresenter = this.presenter;
                if (mRAIDPresenter != null) {
                    mRAIDPresenter.prepare();
                }
                getImpressionTracker().addView(this, new C7853Ooooo00(this));
            }
            C7533R7N8DF4OVS r7n8df4ovs = this.adWidget;
            if (r7n8df4ovs != null) {
                if (!C8255OooO0o0.OooO0o(r7n8df4ovs != null ? r7n8df4ovs.getParent() : null, this)) {
                    addView(this.adWidget, this.calculatedPixelWidth, this.calculatedPixelHeight);
                    oOOO0O0O.oO00oOo0.OooO00o oooO00o = this.imageView;
                    if (oooO00o != null) {
                        addView(oooO00o, this.calculatedPixelWidth, this.calculatedPixelHeight);
                        oOOO0O0O.oO00oOo0.OooO00o oooO00o2 = this.imageView;
                        if (oooO00o2 != null) {
                            oooO00o2.bringToFront();
                        }
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.calculatedPixelHeight;
                layoutParams.width = this.calculatedPixelWidth;
                requestLayout();
            }
        }
    }

    private final void setAdVisibility(boolean z) {
        MRAIDPresenter mRAIDPresenter;
        if (this.isOnImpressionCalled && !this.destroyed.get() && (mRAIDPresenter = this.presenter) != null) {
            mRAIDPresenter.setAdVisibility(z);
        }
    }

    private final void willPresentAdView(C7449OooOo0 oooOo0, o0000O00 o0000o00, C7848OoooOOO ooooOOO) throws InstantiationException {
        OooOo00 oooOo00 = OooOo00.INSTANCE;
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "context");
        this.calculatedPixelHeight = oooOo00.dpToPixels(context, ooooOOO.getHeight());
        Context context2 = getContext();
        C8255OooO0o0.OooOO0o(context2, "context");
        this.calculatedPixelWidth = oooOo00.dpToPixels(context2, ooooOOO.getWidth());
        C7856OooooOO oooooOO = new C7856OooooOO(this.adViewImpl.getAdPlayCallback$vungle_ads_release(), this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement());
        try {
            Context context3 = getContext();
            C8255OooO0o0.OooOO0o(context3, "context");
            C7533R7N8DF4OVS r7n8df4ovs = new C7533R7N8DF4OVS(context3);
            this.adWidget = r7n8df4ovs;
            r7n8df4ovs.setCloseDelegate(new C7854Ooooo0o(this));
            r7n8df4ovs.setOnViewTouchListener(new C7855OooooO0(this));
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            Context context4 = getContext();
            C8255OooO0o0.OooOO0o(context4, "context");
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleBannerView$willPresentAdView$$inlined$inject$1(context4));
            Context context5 = getContext();
            C8255OooO0o0.OooOO0o(context5, "context");
            oOOO0O0O.oO00oO0O.BsUTWEAMAI make = m4328willPresentAdView$lambda2(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleBannerView$willPresentAdView$$inlined$inject$2(context5))).make(oooOo0.omEnabled());
            Context context6 = getContext();
            C8255OooO0o0.OooOO0o(context6, "context");
            C8218SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleBannerView$willPresentAdView$$inlined$inject$3(context6));
            OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(oooOo0, o0000o00, ((R7N8DF4OVS) m4327willPresentAdView$lambda1(HISPj7KHQ7)).getOffloadExecutor(), (SignalManager) null, m4329willPresentAdView$lambda3(HISPj7KHQ72), 8, (C8263OyIbF7L6XB) null);
            this.ringerModeReceiver.setWebClient(oyIbF7L6XB);
            oyIbF7L6XB.setWebViewObserver(make);
            MRAIDPresenter mRAIDPresenter = new MRAIDPresenter(r7n8df4ovs, oooOo0, o0000o00, oyIbF7L6XB, ((R7N8DF4OVS) m4327willPresentAdView$lambda1(HISPj7KHQ7)).getJobExecutor(), make, this.adViewImpl.getAdInternal$vungle_ads_release().getBidPayload(), m4329willPresentAdView$lambda3(HISPj7KHQ72));
            mRAIDPresenter.setEventListener(oooooOO);
            this.presenter = mRAIDPresenter;
            String watermark$vungle_ads_release = getAdConfig().getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                Context context7 = getContext();
                C8255OooO0o0.OooOO0o(context7, "context");
                this.imageView = new oOOO0O0O.oO00oOo0.OooO00o(context7, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            oooooOO.onError(new AdCantPlayWithoutWebView().setLogEntry$vungle_ads_release(this.adViewImpl.getLogEntry$vungle_ads_release()).logError$vungle_ads_release(), this.placementId);
            throw e;
        }
    }

    /* renamed from: willPresentAdView$lambda-1  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4327willPresentAdView$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    /* renamed from: willPresentAdView$lambda-2  reason: not valid java name */
    private static final C7504DxDJysLV5r m4328willPresentAdView$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (C7504DxDJysLV5r) sJowARcXwM.getValue();
    }

    /* renamed from: willPresentAdView$lambda-3  reason: not valid java name */
    private static final C9918DxDJysLV5r m4329willPresentAdView$lambda3(C8218SJowARcXwM sJowARcXwM) {
        return (C9918DxDJysLV5r) sJowARcXwM.getValue();
    }

    public final void finishAd() {
        C7756OooOOOo.INSTANCE.runOnUiThread(new VungleBannerView$finishAd$1(this));
    }

    @NotNull
    public final eyd3OXAZgV getAdConfig() {
        return this.adViewImpl.getAdConfig();
    }

    @Nullable
    public final OooO00o getAdListener() {
        return this.adListener;
    }

    @NotNull
    public final C7848OoooOOO getAdSize() {
        return this.adSize;
    }

    @NotNull
    public final C7848OoooOOO getAdViewSize() {
        return this.adViewImpl.getAdViewSize();
    }

    @Nullable
    public final String getCreativeId() {
        return this.adViewImpl.getCreativeId();
    }

    @Nullable
    public final String getEventId() {
        return this.adViewImpl.getEventId();
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    public final void load(@Nullable String str) {
        this.adViewImpl.load(str);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d(TAG, "onAttachedToWindow(): " + hashCode());
        this.isAdAttachedToWindow.set(true);
        if (this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement() != null) {
            try {
                if (!this.isReceiverRegistered) {
                    getContext().registerReceiver(this.ringerModeReceiver, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                    this.isReceiverRegistered = true;
                    oooO0oo.d(TAG, "registerReceiver(): " + this.ringerModeReceiver.hashCode());
                }
            } catch (Exception e) {
                C7754OooO0oo oooO0oo2 = OooO.Companion;
                oooO0oo2.e(TAG, "registerReceiver error: " + e.getLocalizedMessage());
            }
        }
        renderAd();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d(TAG, "onDetachedFromWindow(): " + hashCode());
        this.isAdAttachedToWindow.set(false);
        if (this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement() != null) {
            try {
                if (this.isReceiverRegistered) {
                    getContext().unregisterReceiver(this.ringerModeReceiver);
                    this.isReceiverRegistered = false;
                }
            } catch (Exception e) {
                C7754OooO0oo oooO0oo2 = OooO.Companion;
                oooO0oo2.e(TAG, "unregisterReceiver error: " + e.getLocalizedMessage());
            }
        }
    }

    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAdVisibility(i == 0);
    }

    public final void setAdListener(@Nullable OooO00o oooO00o) {
        this.adListener = oooO00o;
    }
}
