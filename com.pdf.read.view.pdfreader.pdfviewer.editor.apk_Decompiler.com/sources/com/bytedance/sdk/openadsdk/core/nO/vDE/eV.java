package com.bytedance.sdk.openadsdk.core.nO.vDE;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.model.vDE;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

public class eV extends Eq<FrameLayout> {
    public eV(Context context) {
        super(context);
    }

    /* renamed from: Eq */
    public FrameLayout Is() {
        FrameLayout frameLayout = new FrameLayout(this.vDE);
        vDE vde = new vDE();
        vde.Is(true);
        PAGLogoView pAGLogoView = new PAGLogoView(this.vDE);
        pAGLogoView.initData(vde);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    public void vDE() {
        super.vDE();
    }
}
