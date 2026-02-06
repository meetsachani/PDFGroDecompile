package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.Eq.vDE;
import com.bytedance.sdk.openadsdk.component.reward.bTR;
import com.bytedance.sdk.openadsdk.component.reward.eV;
import com.bytedance.sdk.openadsdk.component.reward.nO;
import com.bytedance.sdk.openadsdk.component.reward.vZ;

public class TTC3Proxy {
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x0007 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r1) {
        /*
            com.bytedance.sdk.openadsdk.component.reward.vZ r0 = com.bytedance.sdk.openadsdk.component.reward.vZ.Is((android.content.Context) r1)     // Catch:{ all -> 0x0007 }
            r0.Is()     // Catch:{ all -> 0x0007 }
        L_0x0007:
            com.bytedance.sdk.openadsdk.component.reward.eV r1 = com.bytedance.sdk.openadsdk.component.reward.eV.Is((android.content.Context) r1)     // Catch:{ all -> 0x000e }
            r1.Is()     // Catch:{ all -> 0x000e }
        L_0x000e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.TTC3Proxy.a(android.content.Context):void");
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        eV.Is(context).Is(adSlot, (PAGInterstitialAdLoadListener) new vDE(pAGInterstitialAdLoadListener));
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        vZ.Is(context).Is(adSlot, (PAGRewardedAdLoadListener) new bTR(pAGRewardedAdLoadListener));
    }

    public static void verityPlayable(String str, int i, String str2, String str3, String str4) {
        nO.Is(str, i, str2, str3, str4);
    }
}
