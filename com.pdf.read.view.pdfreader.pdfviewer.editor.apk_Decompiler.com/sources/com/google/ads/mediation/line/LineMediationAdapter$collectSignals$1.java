package com.google.ads.mediation.line;

import com.five_corp.ad.AdLoader$CollectSignalCallback;
import com.five_corp.ad.FiveAdErrorCode;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineMediationAdapter$collectSignals$1 implements AdLoader$CollectSignalCallback {
    final /* synthetic */ SignalCallbacks $signalCallbacks;

    public LineMediationAdapter$collectSignals$1(SignalCallbacks signalCallbacks) {
        this.$signalCallbacks = signalCallbacks;
    }

    public void onCollect(String str) {
        C8255OooO0o0.OooOOO0(str, "signalString");
        this.$signalCallbacks.onSuccess(str);
    }

    public void onError(FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "fiveAdErrorCode");
        this.$signalCallbacks.onFailure(new AdError(fiveAdErrorCode.value, fiveAdErrorCode.name(), LineMediationAdapter.SDK_ERROR_DOMAIN));
    }
}
