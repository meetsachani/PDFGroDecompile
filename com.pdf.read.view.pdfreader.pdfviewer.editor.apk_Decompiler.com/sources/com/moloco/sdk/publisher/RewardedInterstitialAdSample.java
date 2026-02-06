package com.moloco.sdk.publisher;

import android.app.Activity;
import android.os.Bundle;
import android.os.PersistableBundle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

final class RewardedInterstitialAdSample extends Activity {
    /* access modifiers changed from: private */
    public RewardedInterstitialAd rewardedInterstitialAd;

    public void onCreate(@Nullable Bundle bundle, @Nullable PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
        Moloco.createRewardedInterstitial("MOLOCO_ADUNIT_ID", (String) null, new RewardedInterstitialAdSample$onCreate$1(this));
    }

    public void onDestroy() {
        super.onDestroy();
        RewardedInterstitialAd rewardedInterstitialAd2 = this.rewardedInterstitialAd;
        if (rewardedInterstitialAd2 != null) {
            rewardedInterstitialAd2.destroy();
        } else {
            C8255OooO0o0.Ooooo00("rewardedInterstitialAd");
            throw null;
        }
    }
}
