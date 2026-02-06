package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.google.ads.mediation.inmobi.ImageDownloaderAsyncTask;
import com.google.ads.mediation.inmobi.renderers.InMobiNativeAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class InMobiUnifiedNativeAdMapper extends UnifiedNativeAdMapper {
    /* access modifiers changed from: private */
    public final InMobiNativeAd inMobiNativeAd;
    /* access modifiers changed from: private */
    public final InMobiNativeWrapper inMobiNativeWrapper;
    private final boolean isOnlyURL;
    /* access modifiers changed from: private */
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback;

    public InMobiUnifiedNativeAdMapper(@NonNull InMobiNativeWrapper inMobiNativeWrapper2, Boolean bool, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback2, InMobiNativeAd inMobiNativeAd2) {
        this.inMobiNativeWrapper = inMobiNativeWrapper2;
        this.isOnlyURL = bool.booleanValue();
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.inMobiNativeAd = inMobiNativeAd2;
        setOverrideImpressionRecording(true);
    }

    public void handleClick(View view) {
        this.inMobiNativeWrapper.reportAdClickAndOpenLandingPage();
    }

    public void mapUnifiedNativeAd(final Context context) {
        if (!InMobiAdapterUtils.isValidNativeAd(this.inMobiNativeWrapper)) {
            AdError createAdapterError = InMobiConstants.createAdapterError(107, "InMobi native ad returned with a missing asset.");
            Log.w(InMobiMediationAdapter.TAG, createAdapterError.toString());
            this.mediationAdLoadCallback.onFailure(createAdapterError);
            return;
        }
        setHeadline(this.inMobiNativeWrapper.getAdTitle());
        setBody(this.inMobiNativeWrapper.getAdDescription());
        setCallToAction(this.inMobiNativeWrapper.getAdCtaText());
        try {
            URL url = new URL(this.inMobiNativeWrapper.getAdIconUrl());
            final Uri parse = Uri.parse(url.toURI().toString());
            HashMap hashMap = new HashMap();
            String adLandingPageUrl = this.inMobiNativeWrapper.getAdLandingPageUrl();
            Bundle bundle = new Bundle();
            bundle.putString(InMobiNetworkValues.LANDING_URL, adLandingPageUrl);
            setExtras(bundle);
            boolean z = false;
            if (!this.isOnlyURL) {
                hashMap.put("icon_key", url);
            } else {
                setIcon(new InMobiNativeMappedImage((Drawable) null, parse, 1.0d));
                ArrayList arrayList = new ArrayList();
                arrayList.add(new InMobiNativeMappedImage(new ColorDrawable(0), (Uri) null, 1.0d));
                setImages(arrayList);
            }
            if (this.inMobiNativeWrapper.getCustomAdContent() != null) {
                JSONObject customAdContent = this.inMobiNativeWrapper.getCustomAdContent();
                try {
                    if (customAdContent.has("rating")) {
                        setStarRating(Double.valueOf(Double.parseDouble(customAdContent.getString("rating"))));
                    }
                    if (customAdContent.has("price")) {
                        setPrice(customAdContent.getString("price"));
                    }
                } catch (JSONException unused) {
                    Log.w(InMobiMediationAdapter.TAG, "InMobi custom native ad content payload could not be parsed. The returned native ad will not have star rating or price values.");
                }
                if (customAdContent.has("package_name")) {
                    setStore("Google Play");
                } else {
                    setStore("Others");
                }
            }
            final ClickInterceptorRelativeLayout clickInterceptorRelativeLayout = new ClickInterceptorRelativeLayout(context);
            clickInterceptorRelativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            clickInterceptorRelativeLayout.setGravity(17);
            clickInterceptorRelativeLayout.post(new Runnable() {
                public void run() {
                    InMobiNativeWrapper Wja3o2vx62 = InMobiUnifiedNativeAdMapper.this.inMobiNativeWrapper;
                    Context context = context;
                    RelativeLayout relativeLayout = clickInterceptorRelativeLayout;
                    View primaryViewOfWidth = Wja3o2vx62.getPrimaryViewOfWidth(context, (View) null, relativeLayout, Integer.valueOf(relativeLayout.getWidth()));
                    if (primaryViewOfWidth != null) {
                        clickInterceptorRelativeLayout.addView(primaryViewOfWidth);
                        int i = primaryViewOfWidth.getLayoutParams().height;
                        if (i > 0) {
                            InMobiUnifiedNativeAdMapper.this.setMediaContentAspectRatio(((float) primaryViewOfWidth.getLayoutParams().width) / ((float) i));
                        }
                    }
                }
            });
            setMediaView(clickInterceptorRelativeLayout);
            if (this.inMobiNativeWrapper.isVideo() != null) {
                z = this.inMobiNativeWrapper.isVideo().booleanValue();
            }
            setHasVideoContent(z);
            if (!this.isOnlyURL) {
                new ImageDownloaderAsyncTask(new ImageDownloaderAsyncTask.DrawableDownloadListener() {
                    public void onDownloadFailure() {
                        AdError createAdapterError = InMobiConstants.createAdapterError(109, "InMobi SDK failed to download native ad image assets.");
                        Log.w(InMobiMediationAdapter.TAG, createAdapterError.toString());
                        InMobiUnifiedNativeAdMapper.this.mediationAdLoadCallback.onFailure(createAdapterError);
                    }

                    public void onDownloadSuccess(HashMap<String, Drawable> hashMap) {
                        Drawable drawable = hashMap.get("icon_key");
                        InMobiUnifiedNativeAdMapper.this.setIcon(new InMobiNativeMappedImage(drawable, parse, 1.0d));
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new InMobiNativeMappedImage(new ColorDrawable(0), (Uri) null, 1.0d));
                        InMobiUnifiedNativeAdMapper.this.setImages(arrayList);
                        if (drawable == null || InMobiUnifiedNativeAdMapper.this.mediationAdLoadCallback == null) {
                            AdError createAdapterError = InMobiConstants.createAdapterError(109, "InMobi SDK failed to download native ad image assets.");
                            Log.w(InMobiMediationAdapter.TAG, createAdapterError.toString());
                            InMobiUnifiedNativeAdMapper.this.mediationAdLoadCallback.onFailure(createAdapterError);
                            return;
                        }
                        InMobiUnifiedNativeAdMapper.this.inMobiNativeAd.mediationNativeAdCallback = (MediationNativeAdCallback) InMobiUnifiedNativeAdMapper.this.mediationAdLoadCallback.onSuccess(InMobiUnifiedNativeAdMapper.this);
                    }
                }).execute(new Object[]{hashMap});
                return;
            }
            MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback2 = this.mediationAdLoadCallback;
            if (mediationAdLoadCallback2 != null) {
                this.inMobiNativeAd.mediationNativeAdCallback = mediationAdLoadCallback2.onSuccess(this);
            }
        } catch (MalformedURLException | URISyntaxException e) {
            AdError createAdapterError2 = InMobiConstants.createAdapterError(108, e.getLocalizedMessage());
            Log.w(InMobiMediationAdapter.TAG, createAdapterError2.toString());
            this.mediationAdLoadCallback.onFailure(createAdapterError2);
        }
    }

    public void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        this.inMobiNativeWrapper.resume();
    }

    public void untrackView(View view) {
        this.inMobiNativeWrapper.pause();
    }
}
