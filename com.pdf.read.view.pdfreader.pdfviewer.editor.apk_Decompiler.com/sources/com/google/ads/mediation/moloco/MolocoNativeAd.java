package com.google.ads.mediation.moloco;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAd;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.NativeAd;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0OOOo0o.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoNativeAd extends NativeAdMapper implements AdLoad.Listener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String MEDIA_VIEW_TAG = "native_ad_media_view";
    @NotNull
    private final String adUnitId;
    @NotNull
    private final String bidResponse;
    @NotNull
    private final MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationNativeAdLoadCallback;
    @Nullable
    private NativeAd nativeAd;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ void getMEDIA_VIEW_TAG$annotations() {
        }

        @NotNull
        /* renamed from: newInstance-gIAlu-s  reason: not valid java name */
        public final Object m246newInstancegIAlus(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationNativeAdConfiguration, "mediationNativeAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationNativeAdLoadCallback");
            Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            String string = serverParameters.getString("ad_unit_id");
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(102, MolocoMediationAdapter.ERROR_MSG_MISSING_AD_UNIT, "com.google.ads.mediation.moloco");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String bidResponse = mediationNativeAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationNativeAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            return Result.m4391constructorimpl(new MolocoNativeAd(string, bidResponse, watermark, mediationAdLoadCallback, (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ MolocoNativeAd(String str, String str2, String str3, MediationAdLoadCallback mediationAdLoadCallback, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, str3, mediationAdLoadCallback);
    }

    public static /* synthetic */ void getNativeAd$moloco_release$annotations() {
    }

    /* access modifiers changed from: private */
    public static final Unit loadAd$lambda$0(MolocoNativeAd molocoNativeAd, NativeAd nativeAd2, MolocoAdError.AdCreateError adCreateError) {
        if (nativeAd2 == null) {
            molocoNativeAd.mediationNativeAdLoadCallback.onFailure(adCreateError != null ? new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk") : new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, "com.google.ads.mediation.moloco"));
            return Unit.INSTANCE;
        }
        molocoNativeAd.nativeAd = nativeAd2;
        nativeAd2.load(molocoNativeAd.bidResponse, molocoNativeAd);
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final void trackViews$lambda$11(MolocoNativeAd molocoNativeAd, View view) {
        NativeAd nativeAd2 = molocoNativeAd.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.handleGeneralAdClick();
        }
    }

    /* access modifiers changed from: private */
    public static final void trackViews$lambda$13$lambda$12(MolocoNativeAd molocoNativeAd, View view) {
        NativeAd nativeAd2 = molocoNativeAd.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.handleGeneralAdClick();
        }
    }

    public final void destroy() {
        NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.destroy();
        }
        this.nativeAd = null;
    }

    @Nullable
    public final NativeAd getNativeAd$moloco_release() {
        return this.nativeAd;
    }

    public void handleClick(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.handleGeneralAdClick();
        }
    }

    public final void loadAd() {
        Moloco.createNativeAd(this.adUnitId, this.watermark, new C4056HISPj7KHQ7(this, 1));
    }

    public void onAdLoadFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.mediationNativeAdLoadCallback.onFailure(new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk"));
    }

    public void onAdLoadSuccess(@NotNull MolocoAd molocoAd) {
        NativeAd.Assets assets;
        Drawable createFromPath;
        C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
        setOverrideClickHandling(true);
        NativeAd nativeAd2 = this.nativeAd;
        if (!(nativeAd2 == null || (assets = nativeAd2.getAssets()) == null)) {
            Float rating = assets.getRating();
            if (rating != null) {
                setStarRating(Double.valueOf((double) rating.floatValue()));
            }
            String sponsorText = assets.getSponsorText();
            if (sponsorText != null) {
                setAdvertiser(sponsorText);
            }
            setStore("Google Play");
            String title = assets.getTitle();
            if (title != null) {
                setHeadline(title);
            }
            String description = assets.getDescription();
            if (description != null) {
                setBody(description);
            }
            String callToActionText = assets.getCallToActionText();
            if (callToActionText != null) {
                setCallToAction(callToActionText);
            }
            Uri iconUri = assets.getIconUri();
            if (!(iconUri == null || (createFromPath = Drawable.createFromPath(iconUri.toString())) == null)) {
                setIcon(new MolocoNativeMappedImage(createFromPath, (Uri) null, 0.0d, 6, (C8263OyIbF7L6XB) null));
            }
            View mediaView = assets.getMediaView();
            if (mediaView != null) {
                mediaView.setTag(MEDIA_VIEW_TAG);
                setMediaView(mediaView);
            }
        }
        MediationNativeAdCallback onSuccess = this.mediationNativeAdLoadCallback.onSuccess(this);
        C8255OooO0o0.OooOO0o(onSuccess, "onSuccess(...)");
        MediationNativeAdCallback mediationNativeAdCallback = onSuccess;
        NativeAd nativeAd3 = this.nativeAd;
        if (nativeAd3 != null) {
            nativeAd3.setInteractionListener(new MolocoNativeAd$onAdLoadSuccess$2(mediationNativeAdCallback));
        }
    }

    public void recordImpression() {
        NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.handleImpression();
        }
    }

    public final void setNativeAd$moloco_release(@Nullable NativeAd nativeAd2) {
        this.nativeAd = nativeAd2;
    }

    public void trackViews(@NotNull View view, @NotNull Map<String, View> map, @NotNull Map<String, View> map2) {
        C8255OooO0o0.OooOOO0(view, "containerView");
        C8255OooO0o0.OooOOO0(map, "clickableAssetViews");
        C8255OooO0o0.OooOOO0(map2, "nonClickableAssetViews");
        view.setOnClickListener(new eyd3OXAZgV(this, 0));
        for (View onClickListener : map.values()) {
            onClickListener.setOnClickListener(new eyd3OXAZgV(this, 1));
        }
    }

    public static final class MolocoNativeMappedImage extends NativeAd.Image {
        @NotNull
        private final Drawable drawable;
        private final double scale;
        @NotNull
        private final Uri uri;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ MolocoNativeMappedImage(Drawable drawable2, Uri uri2, double d, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(drawable2, (i & 2) != 0 ? Uri.EMPTY : uri2, (i & 4) != 0 ? 1.0d : d);
        }

        @NotNull
        public Drawable getDrawable() {
            return this.drawable;
        }

        public double getScale() {
            return this.scale;
        }

        @NotNull
        public Uri getUri() {
            return this.uri;
        }

        public MolocoNativeMappedImage(@NotNull Drawable drawable2, @NotNull Uri uri2, double d) {
            C8255OooO0o0.OooOOO0(drawable2, "drawable");
            C8255OooO0o0.OooOOO0(uri2, ShareConstants.MEDIA_URI);
            this.drawable = drawable2;
            this.uri = uri2;
            this.scale = d;
        }
    }

    private MolocoNativeAd(String str, String str2, String str3, MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        this.adUnitId = str;
        this.bidResponse = str2;
        this.watermark = str3;
        this.mediationNativeAdLoadCallback = mediationAdLoadCallback;
    }
}
