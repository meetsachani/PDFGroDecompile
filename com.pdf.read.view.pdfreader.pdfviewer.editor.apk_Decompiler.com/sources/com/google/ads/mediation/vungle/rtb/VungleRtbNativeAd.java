package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleError;
import java.util.ArrayList;
import java.util.Map;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oOo.C7536cWbN6pumKk;
import oOOO0O0O.oO0OOOo0.C7825OooOo0O;

public class VungleRtbNativeAd extends UnifiedNativeAdMapper implements C7825OooOo0O {
    private final MediationNativeAdConfiguration adConfiguration;
    /* access modifiers changed from: private */
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> adLoadCallback;
    /* access modifiers changed from: private */
    public String adMarkup;
    /* access modifiers changed from: private */
    public C7536cWbN6pumKk mediaView;
    /* access modifiers changed from: private */
    public NativeAd nativeAd;
    private MediationNativeAdCallback nativeAdCallback;
    /* access modifiers changed from: private */
    public final VungleFactory vungleFactory;

    public static class VungleNativeMappedImage extends NativeAd.Image {
        private Uri imageUri;

        public VungleNativeMappedImage(Uri uri) {
            this.imageUri = uri;
        }

        public Drawable getDrawable() {
            return null;
        }

        public double getScale() {
            return 1.0d;
        }

        public Uri getUri() {
            return this.imageUri;
        }
    }

    public VungleRtbNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory2) {
        this.adConfiguration = mediationNativeAdConfiguration;
        this.adLoadCallback = mediationAdLoadCallback;
        this.vungleFactory = vungleFactory2;
    }

    private void mapNativeAd() {
        setHeadline(this.nativeAd.getAdTitle());
        setBody(this.nativeAd.getAdBodyText());
        setCallToAction(this.nativeAd.getAdCallToActionText());
        Double adStarRating = this.nativeAd.getAdStarRating();
        if (adStarRating != null) {
            setStarRating(adStarRating);
        }
        setAdvertiser(this.nativeAd.getAdSponsoredText());
        setMediaView(this.mediaView);
        String appIcon = this.nativeAd.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith(C7449OooOo0.FILE_SCHEME)) {
            setIcon(new VungleNativeMappedImage(Uri.parse(appIcon)));
        }
        if (TextUtils.isEmpty(this.adMarkup)) {
            setOverrideImpressionRecording(true);
        }
        setOverrideClickHandling(true);
    }

    public void onAdClicked(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.nativeAdCallback;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.nativeAdCallback.onAdOpened();
        }
    }

    public void onAdEnd(@NonNull BaseAd baseAd) {
    }

    public void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
        this.adLoadCallback.onFailure(VungleMediationAdapter.getAdError(vungleError));
    }

    public void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    public void onAdImpression(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.nativeAdCallback;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    public void onAdLeftApplication(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.nativeAdCallback;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdLeftApplication();
        }
    }

    public void onAdLoaded(@NonNull BaseAd baseAd) {
        mapNativeAd();
        this.nativeAdCallback = this.adLoadCallback.onSuccess(this);
    }

    public void onAdStart(@NonNull BaseAd baseAd) {
    }

    public void render() {
        final int i;
        int i2;
        Bundle serverParameters = this.adConfiguration.getServerParameters();
        NativeAdOptions nativeAdOptions = this.adConfiguration.getNativeAdOptions();
        Context context = this.adConfiguration.getContext();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            this.adLoadCallback.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError2.toString());
            this.adLoadCallback.onFailure(adError2);
            return;
        }
        this.adMarkup = this.adConfiguration.getBidResponse();
        int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
        if (adChoicesPlacement != 0) {
            if (adChoicesPlacement == 2) {
                i = 3;
            } else if (adChoicesPlacement != 3) {
                i2 = 1;
            } else {
                i = 2;
            }
            final String watermark = this.adConfiguration.getWatermark();
            final Context context2 = context;
            VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() {
                public void onInitializeError(AdError adError) {
                    Log.d(VungleMediationAdapter.TAG, adError.toString());
                    VungleRtbNativeAd.this.adLoadCallback.onFailure(adError);
                }

                public void onInitializeSuccess() {
                    VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                    vungleRtbNativeAd.nativeAd = vungleRtbNativeAd.vungleFactory.createNativeAd(context2, string2);
                    VungleRtbNativeAd.this.nativeAd.setAdOptionsPosition(i);
                    VungleRtbNativeAd.this.nativeAd.setAdListener(VungleRtbNativeAd.this);
                    VungleRtbNativeAd.this.mediaView = new C7536cWbN6pumKk(context2);
                    if (!TextUtils.isEmpty(watermark)) {
                        VungleRtbNativeAd.this.nativeAd.getAdConfig().setWatermark(watermark);
                    }
                    VungleRtbNativeAd.this.nativeAd.load(VungleRtbNativeAd.this.adMarkup);
                }
            });
        }
        i2 = 0;
        i = i2;
        final String watermark2 = this.adConfiguration.getWatermark();
        final Context context22 = context;
        VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() {
            public void onInitializeError(AdError adError) {
                Log.d(VungleMediationAdapter.TAG, adError.toString());
                VungleRtbNativeAd.this.adLoadCallback.onFailure(adError);
            }

            public void onInitializeSuccess() {
                VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                vungleRtbNativeAd.nativeAd = vungleRtbNativeAd.vungleFactory.createNativeAd(context22, string2);
                VungleRtbNativeAd.this.nativeAd.setAdOptionsPosition(i);
                VungleRtbNativeAd.this.nativeAd.setAdListener(VungleRtbNativeAd.this);
                VungleRtbNativeAd.this.mediaView = new C7536cWbN6pumKk(context22);
                if (!TextUtils.isEmpty(watermark2)) {
                    VungleRtbNativeAd.this.nativeAd.getAdConfig().setWatermark(watermark2);
                }
                VungleRtbNativeAd.this.nativeAd.load(VungleRtbNativeAd.this.adMarkup);
            }
        });
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        super.trackViews(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "trackViews()");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            com.vungle.ads.NativeAd nativeAd2 = this.nativeAd;
            if (nativeAd2 != null && nativeAd2.canPlayAd().booleanValue()) {
                View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
                if (!(childAt instanceof FrameLayout)) {
                    Log.d(str, "Vungle requires a FrameLayout to render the native ad.");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ImageView imageView = null;
                KeyEvent.Callback callback = null;
                for (Map.Entry next : map.entrySet()) {
                    arrayList.add((View) next.getValue());
                    if (((String) next.getKey()).equals("3003")) {
                        callback = (View) next.getValue();
                    }
                }
                if (callback instanceof ImageView) {
                    imageView = (ImageView) callback;
                } else {
                    Log.d(VungleMediationAdapter.TAG, "The view to display a Vungle native icon image is not a type of ImageView, so it can't be registered for click events.");
                }
                this.nativeAd.registerViewForInteraction((FrameLayout) childAt, this.mediaView, imageView, arrayList);
            }
        }
    }

    public void untrackView(@NonNull View view) {
        super.untrackView(view);
        Log.d(VungleMediationAdapter.TAG, "untrackView()");
        com.vungle.ads.NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.unregisterView();
        }
    }
}
