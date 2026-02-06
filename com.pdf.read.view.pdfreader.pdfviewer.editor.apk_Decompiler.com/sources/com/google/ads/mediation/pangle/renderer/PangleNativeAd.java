package com.google.ads.mediation.pangle.renderer;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleFactory;
import com.google.ads.mediation.pangle.PangleInitializer;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.PangleRequestHelper;
import com.google.ads.mediation.pangle.PangleSdkWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PangleNativeAd extends UnifiedNativeAdMapper {
    static final String ASSET_ID_ADCHOICES_TEXT_VIEW = "3012";
    static final double PANGLE_SDK_IMAGE_SCALE = 1.0d;
    /* access modifiers changed from: private */
    public final MediationNativeAdConfiguration adConfiguration;
    /* access modifiers changed from: private */
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> adLoadCallback;
    /* access modifiers changed from: private */
    public MediationNativeAdCallback callback;
    /* access modifiers changed from: private */
    public PAGNativeAd pagNativeAd;
    /* access modifiers changed from: private */
    public final PangleFactory pangleFactory;
    private final PangleInitializer pangleInitializer;
    /* access modifiers changed from: private */
    public final PangleSdkWrapper pangleSdkWrapper;

    public class PangleNativeMappedImage extends NativeAd.Image {
        private final Drawable drawable;
        private final Uri imageUri;
        private final double scale;

        public /* synthetic */ PangleNativeMappedImage(PangleNativeAd pangleNativeAd, Uri uri) {
            this((Drawable) null, uri, 1.0d);
        }

        @NonNull
        public Drawable getDrawable() {
            return this.drawable;
        }

        public double getScale() {
            return this.scale;
        }

        @NonNull
        public Uri getUri() {
            return this.imageUri;
        }

        private PangleNativeMappedImage(Drawable drawable2, Uri uri, double d) {
            this.drawable = drawable2;
            this.imageUri = uri;
            this.scale = d;
        }
    }

    public PangleNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, @NonNull PangleInitializer pangleInitializer2, @NonNull PangleSdkWrapper pangleSdkWrapper2, @NonNull PangleFactory pangleFactory2) {
        this.adConfiguration = mediationNativeAdConfiguration;
        this.adLoadCallback = mediationAdLoadCallback;
        this.pangleInitializer = pangleInitializer2;
        this.pangleSdkWrapper = pangleSdkWrapper2;
        this.pangleFactory = pangleFactory2;
    }

    /* access modifiers changed from: private */
    public void mapNativeAd(PAGNativeAd pAGNativeAd) {
        this.pagNativeAd = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        setHeadline(nativeAdData.getTitle());
        setBody(nativeAdData.getDescription());
        setCallToAction(nativeAdData.getButtonText());
        if (nativeAdData.getIcon() != null) {
            setIcon(new PangleNativeMappedImage(this, Uri.parse(nativeAdData.getIcon().getImageUrl())));
        }
        setOverrideClickHandling(true);
        setMediaView(nativeAdData.getMediaView());
        setAdChoicesContent(nativeAdData.getAdLogoView());
    }

    public void render() {
        Bundle serverParameters = this.adConfiguration.getServerParameters();
        final String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError createAdapterError = PangleConstants.createAdapterError(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, createAdapterError.toString());
            this.adLoadCallback.onFailure(createAdapterError);
            return;
        }
        final String bidResponse = this.adConfiguration.getBidResponse();
        this.pangleInitializer.initialize(this.adConfiguration.getContext(), serverParameters.getString("appid"), new PangleInitializer.Listener() {
            public void onInitializeError(@NonNull AdError adError) {
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                PangleNativeAd.this.adLoadCallback.onFailure(adError);
            }

            public void onInitializeSuccess() {
                PAGNativeRequest createPagNativeRequest = PangleNativeAd.this.pangleFactory.createPagNativeRequest();
                createPagNativeRequest.setAdString(bidResponse);
                PangleRequestHelper.setWatermarkString(createPagNativeRequest, bidResponse, PangleNativeAd.this.adConfiguration);
                PangleNativeAd.this.pangleSdkWrapper.loadNativeAd(string, createPagNativeRequest, new PAGNativeAdLoadListener() {
                    public void onError(int i, String str) {
                        AdError createSdkError = PangleConstants.createSdkError(i, str);
                        Log.w(PangleMediationAdapter.TAG, createSdkError.toString());
                        PangleNativeAd.this.adLoadCallback.onFailure(createSdkError);
                    }

                    public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                        PangleNativeAd.this.mapNativeAd(pAGNativeAd);
                        PangleNativeAd pangleNativeAd = PangleNativeAd.this;
                        pangleNativeAd.callback = (MediationNativeAdCallback) pangleNativeAd.adLoadCallback.onSuccess(PangleNativeAd.this);
                    }
                });
            }
        });
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        HashMap hashMap = new HashMap(map);
        hashMap.remove("3011");
        hashMap.remove(ASSET_ID_ADCHOICES_TEXT_VIEW);
        View view2 = (View) hashMap.get("3002");
        ArrayList arrayList = new ArrayList();
        if (view2 != null) {
            arrayList.add(view2);
        }
        this.pagNativeAd.registerViewForInteraction((ViewGroup) view, (List<View>) new ArrayList(hashMap.values()), (List<View>) arrayList, (View) null, (PAGNativeAdInteractionListener) new PAGNativeAdInteractionListener() {
            public void onAdClicked() {
                if (PangleNativeAd.this.callback != null) {
                    PangleNativeAd.this.callback.reportAdClicked();
                }
            }

            public void onAdDismissed() {
            }

            public void onAdShowed() {
                if (PangleNativeAd.this.callback != null) {
                    PangleNativeAd.this.callback.reportAdImpression();
                }
            }
        });
        getAdChoicesContent().setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                PangleNativeAd.this.pagNativeAd.showPrivacyActivity();
            }
        });
    }
}
