package com.google.ads.mediation.line;

import com.five_corp.ad.AdLoader$LoadNativeAdCallback;
import com.five_corp.ad.FiveAdErrorCode;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoOptions;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class LineNativeAd$loadRtbAd$1 implements AdLoader$LoadNativeAdCallback {
    final /* synthetic */ LineNativeAd this$0;

    public LineNativeAd$loadRtbAd$1(LineNativeAd lineNativeAd) {
        this.this$0 = lineNativeAd;
    }

    public void onError(FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "adErrorCode");
        this.this$0.mediationNativeAdLoadCallback.onFailure(new AdError(fiveAdErrorCode.value, fiveAdErrorCode.name(), LineMediationAdapter.SDK_ERROR_DOMAIN));
    }

    public void onLoad(OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        this.this$0.nativeAd = oooO0OO;
        VideoOptions videoOptions = this.this$0.nativeAdOptions.getVideoOptions();
        if (videoOptions != null) {
            OooO0OO access$getNativeAd$p = this.this$0.nativeAd;
            if (access$getNativeAd$p != null) {
                access$getNativeAd$p.enableSound(!videoOptions.getStartMuted());
            } else {
                C8255OooO0o0.Ooooo00("nativeAd");
                throw null;
            }
        }
        HISPj7KHQ7.HISPj7KHQ7(this.this$0.adapterScope, (C9869SJowARcXwM) null, new LineNativeAd$loadRtbAd$1$onLoad$1(this.this$0, (C9872eyd3OXAZgV<? super LineNativeAd$loadRtbAd$1$onLoad$1>) null), 3);
    }
}
