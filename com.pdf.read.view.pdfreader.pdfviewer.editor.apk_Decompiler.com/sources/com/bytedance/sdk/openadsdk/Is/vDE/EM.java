package com.bytedance.sdk.openadsdk.Is.vDE;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class EM implements PAGNativeAdData {
    private final Is Is;

    public EM(Is is) {
        this.Is = is;
    }

    public View getAdChoicesView() {
        Is is = this.Is;
        if (is != null) {
            return is.PLq();
        }
        return null;
    }

    public View getAdLogoView() {
        Is is = this.Is;
        if (is != null) {
            return is.nO();
        }
        return null;
    }

    public String getButtonText() {
        Is is = this.Is;
        if (is != null) {
            return is.rJU();
        }
        return null;
    }

    public String getDescription() {
        Is is = this.Is;
        if (is != null) {
            return is.eV();
        }
        return null;
    }

    public PAGImageItem getIcon() {
        Is is = this.Is;
        if (is != null) {
            return is.Eq();
        }
        return null;
    }

    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        return feP.eV(this.Is.Is) ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    public PAGMediaView getMediaView() {
        Is is = this.Is;
        if (is != null) {
            return is.bTR();
        }
        return null;
    }

    public String getTitle() {
        Is is = this.Is;
        if (is != null) {
            return is.EM();
        }
        return null;
    }
}
