package com.vungle.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ironsource.d9;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0o.C7512Wja3o2vx62;
import oOOO0O0O.oO00oO0o.OooO0O0;
import oOOO0O0O.oO00oOo.C7536cWbN6pumKk;
import oOOO0O0O.oO00oOo0.OooO00o;
import oOOO0O0O.oO0OO00O.C7751OooO0Oo;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.OooOO0;
import oOOO0O0O.oO0OOOo0.C7818OooO0oo;
import oOOO0O0O.oO0OOOo0.C7823OooOOoo;
import oOOO0O0O.oO0OOOo0.C7824OooOo0;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.OooOo;
import oOOO0O0O.oO0OOOo0.OooOo00;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeAd extends BaseAd {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    @NotNull
    public static final OooOo00 Companion = new OooOo00((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "NativeAd";
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;
    @Nullable
    private C7536cWbN6pumKk adContentView;
    @Nullable
    private ImageView adIconView;
    private int adOptionsPosition;
    @Nullable
    private OooOo adOptionsView;
    @NotNull
    private final NativeAd$adPlayCallback$1 adPlayCallback;
    @Nullable
    private FrameLayout adRootView;
    /* access modifiers changed from: private */
    public float aspectRatio;
    @Nullable
    private Collection<? extends View> clickableViews;
    @NotNull
    private final C8218SJowARcXwM executors$delegate;
    @NotNull
    private final C8218SJowARcXwM imageLoader$delegate;
    @NotNull
    private final C8218SJowARcXwM impressionTracker$delegate;
    /* access modifiers changed from: private */
    @NotNull
    public final AtomicBoolean isInvisibleLogged;
    @Nullable
    private Map<String, String> nativeAdAssetMap;
    /* access modifiers changed from: private */
    @Nullable
    public NativeAdPresenter presenter;

    private NativeAd(Context context, String str, eyd3OXAZgV eyd3oxazgv) {
        super(context, str, eyd3oxazgv);
        this.imageLoader$delegate = HISPj7KHQ7.Wja3o2vx62(new NativeAd$imageLoader$2(this));
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        this.executors$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new NativeAd$special$$inlined$inject$1(context));
        this.impressionTracker$delegate = HISPj7KHQ7.Wja3o2vx62(new NativeAd$impressionTracker$2(context));
        this.isInvisibleLogged = new AtomicBoolean(false);
        this.adOptionsPosition = 1;
        this.adOptionsView = new OooOo(context);
        this.adPlayCallback = new NativeAd$adPlayCallback$1(this);
    }

    private final void createMediaAspectRatio() {
        getImageLoader().getImageSize(getMainImagePath(), new NativeAd$createMediaAspectRatio$1(this));
    }

    private final void displayImage(String str, ImageView imageView) {
        getImageLoader().displayImage(str, new NativeAd$displayImage$1(imageView));
    }

    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    /* access modifiers changed from: private */
    public final C7768HISPj7KHQ7 getExecutors() {
        return (C7768HISPj7KHQ7) this.executors$delegate.getValue();
    }

    private final C7751OooO0Oo getImageLoader() {
        return (C7751OooO0Oo) this.imageLoader$delegate.getValue();
    }

    private final OooOO0 getImpressionTracker() {
        return (OooOO0) this.impressionTracker$delegate.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_MAIN_IMAGE);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String getMainImagePath() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "MAIN_IMAGE"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getMainImagePath():java.lang.String");
    }

    /* access modifiers changed from: private */
    public final void logViewVisibleOnPlay() {
        String str = this.isInvisibleLogged.get() ? C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER : "2";
        SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), getLogEntry$vungle_ads_release(), str);
        OooO.Companion.d(TAG, "Log metric AD_VISIBILITY: ".concat(str));
    }

    /* renamed from: registerViewForInteraction$lambda-1  reason: not valid java name */
    private static final C9918DxDJysLV5r m4324registerViewForInteraction$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (C9918DxDJysLV5r) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    /* renamed from: registerViewForInteraction$lambda-2  reason: not valid java name */
    public static final void m4325registerViewForInteraction$lambda2(NativeAd nativeAd, View view) {
        C8255OooO0o0.OooOOO0(nativeAd, "this$0");
        NativeAdPresenter nativeAdPresenter = nativeAd.presenter;
        if (nativeAdPresenter != null) {
            nativeAdPresenter.processCommand("openPrivacy", nativeAd.getPrivacyUrl$vungle_ads_release());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: registerViewForInteraction$lambda-4$lambda-3  reason: not valid java name */
    public static final void m4326registerViewForInteraction$lambda4$lambda3(NativeAd nativeAd, View view) {
        C8255OooO0o0.OooOOO0(nativeAd, "this$0");
        NativeAdPresenter nativeAdPresenter = nativeAd.presenter;
        if (nativeAdPresenter != null) {
            nativeAdPresenter.processCommand(NativeAdPresenter.DOWNLOAD, nativeAd.getCtaUrl$vungle_ads_release());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_APP_DESCRIPTION);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getAdBodyText() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "APP_DESCRIPTION"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getAdBodyText():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_CTA_BUTTON_TEXT);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getAdCallToActionText() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "CTA_BUTTON_TEXT"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getAdCallToActionText():java.lang.String");
    }

    public final int getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_SPONSORED_BY);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getAdSponsoredText() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "SPONSORED_BY"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getAdSponsoredText():java.lang.String");
    }

    @Nullable
    public final Double getAdStarRating() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_APP_RATING_VALUE)) == null) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Double.valueOf(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_APP_NAME);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getAdTitle() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "APP_NAME"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getAdTitle():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_APP_ICON);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getAppIcon() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "APP_ICON"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getAppIcon():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_CTA_BUTTON_URL);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getCtaUrl$vungle_ads_release() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "CTA_BUTTON_URL"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getCtaUrl$vungle_ads_release():java.lang.String");
    }

    public final float getMediaAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_VUNGLE_PRIVACY_ICON_URL);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getPrivacyIconUrl$vungle_ads_release() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "VUNGLE_PRIVACY_ICON_URL"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getPrivacyIconUrl$vungle_ads_release():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_VUNGLE_PRIVACY_URL);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getPrivacyUrl$vungle_ads_release() {
        /*
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.nativeAdAssetMap
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "VUNGLE_PRIVACY_URL"
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.NativeAd.getPrivacyUrl$vungle_ads_release():java.lang.String");
    }

    public final boolean hasCallToAction() {
        return getCtaUrl$vungle_ads_release().length() > 0;
    }

    public void onAdLoaded$vungle_ads_release(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        super.onAdLoaded$vungle_ads_release(oooOo0);
        this.nativeAdAssetMap = oooOo0.getMRAIDArgsInMap();
        createMediaAspectRatio();
    }

    public final void performCTA() {
        NativeAdPresenter nativeAdPresenter = this.presenter;
        if (nativeAdPresenter != null) {
            nativeAdPresenter.processCommand(NativeAdPresenter.DOWNLOAD, getCtaUrl$vungle_ads_release());
        }
    }

    public final void registerViewForInteraction(@NotNull FrameLayout frameLayout, @NotNull C7536cWbN6pumKk cwbn6pumkk, @Nullable ImageView imageView, @Nullable Collection<? extends View> collection) {
        String str;
        C8255OooO0o0.OooOOO0(frameLayout, "rootView");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "mediaView");
        SJowARcXwM sJowARcXwM = SJowARcXwM.INSTANCE;
        SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getResponseToShowMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(sJowARcXwM, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markStart();
        getShowToFailMetric$vungle_ads_release().markStart();
        getShowToCloseMetric$vungle_ads_release().markStart();
        VungleError canPlayAd = getAdInternal$vungle_ads_release().canPlayAd(true);
        if (canPlayAd != null) {
            if (getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
                Map<String, String> map = this.nativeAdAssetMap;
                if (map != null) {
                    map.clear();
                }
            }
            C7818OooO0oo adListener = getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(this, canPlayAd);
                return;
            }
            return;
        }
        this.adRootView = frameLayout;
        this.adContentView = cwbn6pumkk;
        this.adIconView = imageView;
        this.clickableViews = collection;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new NativeAd$registerViewForInteraction$$inlined$inject$1(getContext()));
        Context context = getContext();
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C8255OooO0o0.OooOO0O(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.presenter.NativePresenterDelegate");
        this.presenter = new NativeAdPresenter(context, (OooO0O0) adInternal$vungle_ads_release, getAdInternal$vungle_ads_release().getAdvertisement(), m4324registerViewForInteraction$lambda1(HISPj7KHQ7));
        Map<String, String> map2 = this.nativeAdAssetMap;
        if (map2 == null || (str = map2.get(com.vungle.ads.internal.HISPj7KHQ7.TOKEN_OM_SDK_DATA)) == null) {
            str = "";
        }
        NativeAdPresenter nativeAdPresenter = this.presenter;
        if (nativeAdPresenter != null) {
            nativeAdPresenter.initOMTracker(str);
        }
        NativeAdPresenter nativeAdPresenter2 = this.presenter;
        if (nativeAdPresenter2 != null) {
            nativeAdPresenter2.startTracking(frameLayout);
        }
        NativeAdPresenter nativeAdPresenter3 = this.presenter;
        if (nativeAdPresenter3 != null) {
            nativeAdPresenter3.setEventListener(new C7512Wja3o2vx62(this.adPlayCallback, getAdInternal$vungle_ads_release().getPlacement()));
        }
        OooOo oooOo = this.adOptionsView;
        if (oooOo != null) {
            oooOo.setOnClickListener(new C7823OooOOoo(this, 0));
        }
        if (collection == null) {
            collection = C8368OooOo0o.Oooo0o0(cwbn6pumkk);
        }
        for (View onClickListener : collection) {
            onClickListener.setOnClickListener(new C7823OooOOoo(this, 1));
        }
        OooOo oooOo2 = this.adOptionsView;
        if (oooOo2 != null) {
            oooOo2.renderTo(frameLayout, this.adOptionsPosition);
        }
        getImpressionTracker().addView(frameLayout, new C7824OooOo0(this));
        displayImage(getMainImagePath(), cwbn6pumkk.getMainImage$vungle_ads_release());
        displayImage(getAppIcon(), imageView);
        String privacyIconUrl$vungle_ads_release = getPrivacyIconUrl$vungle_ads_release();
        OooOo oooOo3 = this.adOptionsView;
        displayImage(privacyIconUrl$vungle_ads_release, oooOo3 != null ? oooOo3.getPrivacyIcon$vungle_ads_release() : null);
        String watermark$vungle_ads_release = getAdConfig().getWatermark$vungle_ads_release();
        if (watermark$vungle_ads_release != null) {
            Context context2 = frameLayout.getContext();
            C8255OooO0o0.OooOO0o(context2, "rootView.context");
            OooO00o oooO00o = new OooO00o(context2, watermark$vungle_ads_release);
            frameLayout.addView(oooO00o);
            oooO00o.bringToFront();
        }
        getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markStart();
        NativeAdPresenter nativeAdPresenter4 = this.presenter;
        if (nativeAdPresenter4 != null) {
            nativeAdPresenter4.prepare();
        }
    }

    public final void setAdOptionsPosition(int i) {
        this.adOptionsPosition = i;
    }

    public final void unregisterView() {
        if (getAdInternal$vungle_ads_release().getAdState() != AdInternal.AdState.FINISHED) {
            Collection<? extends View> collection = this.clickableViews;
            if (collection != null) {
                for (View onClickListener : collection) {
                    onClickListener.setOnClickListener((View.OnClickListener) null);
                }
            }
            this.clickableViews = null;
            Map<String, String> map = this.nativeAdAssetMap;
            if (map != null) {
                map.clear();
            }
            getImpressionTracker().destroy();
            C7536cWbN6pumKk cwbn6pumkk = this.adContentView;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.destroy();
            }
            this.adContentView = null;
            OooOo oooOo = this.adOptionsView;
            if (oooOo != null) {
                oooOo.destroy();
            }
            this.adOptionsView = null;
            try {
                ImageView imageView = this.adIconView;
                Drawable drawable = imageView != null ? imageView.getDrawable() : null;
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            } catch (Exception e) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.w(TAG, "error msg: " + e.getLocalizedMessage());
            }
            ImageView imageView2 = this.adIconView;
            if (imageView2 != null) {
                imageView2.setImageDrawable((Drawable) null);
            }
            this.adIconView = null;
            NativeAdPresenter nativeAdPresenter = this.presenter;
            if (nativeAdPresenter != null) {
                nativeAdPresenter.detach();
            }
        }
    }

    @NotNull
    public com.vungle.ads.internal.HISPj7KHQ7 constructAdInternal$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new com.vungle.ads.internal.HISPj7KHQ7(context);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public NativeAd(@NotNull Context context, @NotNull String str) {
        this(context, str, new eyd3OXAZgV());
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
    }
}
