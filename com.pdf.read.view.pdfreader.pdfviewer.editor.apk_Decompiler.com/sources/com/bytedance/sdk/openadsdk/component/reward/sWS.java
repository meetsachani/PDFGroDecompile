package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.core.model.Is;

class sWS implements TTClientBidding {
    private final Da Is;

    public sWS(Context context, Is is, AdSlot adSlot) {
        this.Is = new Da(context, is, adSlot);
    }

    public Da Is() {
        return this.Is;
    }

    public void loss(Double d, String str, String str2) {
        this.Is.loss(d, str, str2);
    }

    public void vDE() {
        this.Is.Is();
    }

    public void win(Double d) {
        this.Is.win(d);
    }
}
