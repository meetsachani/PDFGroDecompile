package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.common.rJU;
import com.bytedance.sdk.openadsdk.component.bTR;
import com.bytedance.sdk.openadsdk.component.bTR.Is;

public class TTC2Proxy {
    private TTC2Proxy() {
    }

    public static void a(Context context) {
        Is.Is(context);
    }

    public static void load(Context context, AdSlot adSlot, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener, int i) {
        adSlot.setDurationSlotType(3);
        bTR.Is(context).Is(adSlot, (rJU) pAGAppOpenAdLoadListener, i);
    }
}
