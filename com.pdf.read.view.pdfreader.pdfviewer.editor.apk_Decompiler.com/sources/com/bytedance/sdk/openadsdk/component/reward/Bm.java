package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.core.model.Is;

class Bm implements TTClientBidding {
    private final rJU Is;

    public Bm(Context context, Is is) {
        this.Is = new rJU(context, is);
    }

    public rJU Is() {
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

    public void Is(boolean z) {
        this.Is.Is(z);
    }
}
