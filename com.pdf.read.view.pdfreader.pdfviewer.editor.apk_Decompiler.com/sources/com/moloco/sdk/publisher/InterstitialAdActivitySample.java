package com.moloco.sdk.publisher;

import android.app.Activity;
import android.os.Bundle;
import android.os.PersistableBundle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

final class InterstitialAdActivitySample extends Activity {
    /* access modifiers changed from: private */
    public InterstitialAd interstitialAd;

    public void onCreate(@Nullable Bundle bundle, @Nullable PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
        Moloco.createInterstitial$default("MOLOCO_ADUNIT_ID", (String) null, new InterstitialAdActivitySample$onCreate$1(this), 2, (Object) null);
    }

    public void onDestroy() {
        super.onDestroy();
        InterstitialAd interstitialAd2 = this.interstitialAd;
        if (interstitialAd2 != null) {
            interstitialAd2.destroy();
        } else {
            C8255OooO0o0.Ooooo00("interstitialAd");
            throw null;
        }
    }
}
