package com.vungle.ads;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.ironsource.d9;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0O.BsUTWEAMAI;
import oOOO0O0O.oO00oO0O.C7504DxDJysLV5r;
import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO00oOo.C7533R7N8DF4OVS;
import oOOO0O0O.oO00oOo0.OooO00o;
import oOOO0O0O.oO00oOo0.OyIbF7L6XB;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.OooOO0;
import oOOO0O0O.oO0OOOo0.C7815OooO0Oo;
import oOOO0O0O.oO0OOOo0.C7816OooO0o0;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.OooO0O0;
import oOOO0O0O.oO0OOOo0.OooO0OO;
import oOOO0O0O.oO0OOOo0.OooO0o;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannerView extends RelativeLayout {
    @NotNull
    public static final C7815OooO0Oo Companion = new C7815OooO0Oo((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "BannerView";
    @Nullable
    private C7533R7N8DF4OVS adWidget;
    @NotNull
    private final C7449OooOo0 advertisement;
    private int calculatedPixelHeight;
    private int calculatedPixelWidth;
    @NotNull
    private final AtomicBoolean destroyed = new AtomicBoolean(false);
    @Nullable
    private OooO00o imageView;
    @NotNull
    private final C8218SJowARcXwM impressionTracker$delegate;
    /* access modifiers changed from: private */
    @NotNull
    public final AtomicBoolean isInvisibleLogged = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public boolean isOnImpressionCalled;
    @NotNull
    private final o0000O00 placement;
    /* access modifiers changed from: private */
    @Nullable
    public MRAIDPresenter presenter;
    @NotNull
    private final AtomicBoolean presenterStarted = new AtomicBoolean(false);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BannerView(@NotNull Context context, @NotNull o0000O00 o0000o00, @NotNull C7449OooOo0 oooOo0, @NotNull C7848OoooOOO ooooOOO, @NotNull eyd3OXAZgV eyd3oxazgv, @NotNull C7513eyd3OXAZgV eyd3oxazgv2, @Nullable BidPayload bidPayload) throws InstantiationException {
        super(context);
        Context context2 = context;
        o0000O00 o0000o002 = o0000o00;
        C7449OooOo0 oooOo02 = oooOo0;
        C7513eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv2;
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(o0000o002, "placement");
        C8255OooO0o0.OooOOO0(oooOo02, "advertisement");
        C8255OooO0o0.OooOOO0(ooooOOO, d9.h.O);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
        C8255OooO0o0.OooOOO0(eyd3oxazgv3, "adPlayCallback");
        this.placement = o0000o002;
        this.advertisement = oooOo02;
        this.impressionTracker$delegate = HISPj7KHQ7.Wja3o2vx62(new BannerView$impressionTracker$2(context2));
        OooOo00 oooOo00 = OooOo00.INSTANCE;
        this.calculatedPixelHeight = oooOo00.dpToPixels(context2, ooooOOO.getHeight());
        this.calculatedPixelWidth = oooOo00.dpToPixels(context2, ooooOOO.getWidth());
        C7816OooO0o0 oooO0o0 = new C7816OooO0o0(eyd3oxazgv3, o0000o002);
        try {
            C7533R7N8DF4OVS r7n8df4ovs = new C7533R7N8DF4OVS(context2);
            this.adWidget = r7n8df4ovs;
            r7n8df4ovs.setCloseDelegate(new OooO0O0(this));
            r7n8df4ovs.setOnViewTouchListener(new OooO0OO(this));
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new BannerView$special$$inlined$inject$1(context2));
            BsUTWEAMAI make = m4322_init_$lambda2(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new BannerView$special$$inlined$inject$2(context2))).make(oooOo0.omEnabled());
            C8218SJowARcXwM HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new BannerView$special$$inlined$inject$3(context2));
            OyIbF7L6XB oyIbF7L6XB = r2;
            BsUTWEAMAI bsUTWEAMAI = make;
            OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB(oooOo0, o0000o00, ((R7N8DF4OVS) m4321_init_$lambda1(HISPj7KHQ7)).getOffloadExecutor(), (SignalManager) null, m4323_init_$lambda3(HISPj7KHQ72), 8, (C8263OyIbF7L6XB) null);
            OyIbF7L6XB oyIbF7L6XB3 = oyIbF7L6XB;
            oyIbF7L6XB3.setWebViewObserver(bsUTWEAMAI);
            MRAIDPresenter mRAIDPresenter = r2;
            MRAIDPresenter mRAIDPresenter2 = new MRAIDPresenter(r7n8df4ovs, oooOo0, o0000o00, oyIbF7L6XB3, ((R7N8DF4OVS) m4321_init_$lambda1(HISPj7KHQ7)).getJobExecutor(), bsUTWEAMAI, bidPayload, m4323_init_$lambda3(HISPj7KHQ72));
            mRAIDPresenter.setEventListener(oooO0o0);
            this.presenter = mRAIDPresenter;
            String watermark$vungle_ads_release = eyd3oxazgv.getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                this.imageView = new OooO00o(context2, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            oooO0o0.onError(new AdCantPlayWithoutWebView().setLogEntry$vungle_ads_release(this.advertisement.getLogEntry$vungle_ads_release()).logError$vungle_ads_release(), this.placement.getReferenceId());
            throw e;
        }
    }

    /* renamed from: _init_$lambda-1  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4321_init_$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    /* renamed from: _init_$lambda-2  reason: not valid java name */
    private static final C7504DxDJysLV5r m4322_init_$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (C7504DxDJysLV5r) sJowARcXwM.getValue();
    }

    /* renamed from: _init_$lambda-3  reason: not valid java name */
    private static final C9918DxDJysLV5r m4323_init_$lambda3(C8218SJowARcXwM sJowARcXwM) {
        return (C9918DxDJysLV5r) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    public final void checkHardwareAcceleration() {
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.w(TAG, "hardwareAccelerated = " + isHardwareAccelerated());
        if (!isHardwareAccelerated()) {
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, Sdk$SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0, this.advertisement.getLogEntry$vungle_ads_release(), (String) null, 10, (Object) null);
        }
    }

    private final OooOO0 getImpressionTracker() {
        return (OooOO0) this.impressionTracker$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final void logViewVisibleOnPlay() {
        String str = this.isInvisibleLogged.get() ? C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER : "2";
        SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.advertisement.getLogEntry$vungle_ads_release(), str);
        OooO.Companion.d(TAG, "Log metric AD_VISIBILITY: ".concat(str));
    }

    private final void renderAd() {
        C7533R7N8DF4OVS r7n8df4ovs = this.adWidget;
        if (r7n8df4ovs != null) {
            if (!C8255OooO0o0.OooO0o(r7n8df4ovs != null ? r7n8df4ovs.getParent() : null, this)) {
                addView(this.adWidget, this.calculatedPixelWidth, this.calculatedPixelHeight);
                OooO00o oooO00o = this.imageView;
                if (oooO00o != null) {
                    addView(oooO00o, this.calculatedPixelWidth, this.calculatedPixelHeight);
                    OooO00o oooO00o2 = this.imageView;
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

    private final void setAdVisibility(boolean z) {
        MRAIDPresenter mRAIDPresenter;
        if (this.isOnImpressionCalled && !this.destroyed.get() && (mRAIDPresenter = this.presenter) != null) {
            mRAIDPresenter.setAdVisibility(z);
        }
    }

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

    @NotNull
    public final C7449OooOo0 getAdvertisement() {
        return this.advertisement;
    }

    @NotNull
    public final o0000O00 getPlacement() {
        return this.placement;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooO.Companion.d(TAG, "onAttachedToWindow()");
        if (!this.presenterStarted.getAndSet(true)) {
            MRAIDPresenter mRAIDPresenter = this.presenter;
            if (mRAIDPresenter != null) {
                mRAIDPresenter.prepare();
            }
            getImpressionTracker().addView(this, new OooO0o(this));
        }
        renderAd();
    }

    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAdVisibility(i == 0);
    }
}
