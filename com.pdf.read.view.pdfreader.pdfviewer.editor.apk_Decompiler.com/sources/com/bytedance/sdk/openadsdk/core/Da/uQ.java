package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class uQ extends Is {
    private FrameLayout Bm;
    private FrameLayout Is;
    private ySz vZ;

    public uQ(@NonNull Context context) {
        super(context);
        this.vDE = context;
    }

    private void Eq() {
        Eq eq = new Eq(this.vDE);
        this.Is = eq;
        addView(eq, new FrameLayout.LayoutParams(-1, -1));
        Eq eq2 = new Eq(this.vDE);
        this.Bm = eq2;
        this.Is.addView(eq2, new FrameLayout.LayoutParams(-1, -1));
        this.Bm.removeAllViews();
    }

    private void vDE() {
        this.bTR = Ayh.vDE(this.vDE, (float) this.vZ.getExpectExpressWidth());
        this.Da = Ayh.vDE(this.vDE, (float) this.vZ.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.bTR, this.Da);
        }
        layoutParams.width = this.bTR;
        layoutParams.height = this.Da;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.Eq.Pal();
        Eq();
    }

    public void Is(feP fep, ySz ysz, ViewGroup viewGroup) {
        if (fep != null) {
            setBackgroundColor(-1);
            this.Eq = fep;
            this.vZ = ysz;
            if (fep.WE() == 7) {
                this.rJU = "rewarded_video";
            } else {
                this.rJU = "fullscreen_interstitial_ad";
            }
            vDE();
            if (ID.Eq(fep)) {
                this.vZ.addView(this, new ViewGroup.LayoutParams(-1, -1));
            } else {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                this.vZ.addView(this, layoutParams);
            }
            int i = YWK.Uy;
            View findViewById = viewGroup.findViewById(i);
            if (findViewById != null) {
                Object tag = findViewById.getTag(i);
                if (tag instanceof String) {
                    String str = (String) tag;
                    if (!TextUtils.isEmpty(str)) {
                        vDE.Is().Is(str, findViewById);
                    }
                }
            }
        }
    }

    public View getBackupContainerBackgroundView() {
        return this.Is;
    }

    public FrameLayout getVideoContainer() {
        return this.Bm;
    }

    public void Is(View view, int i, Bm bm) {
        ySz ysz = this.vZ;
        if (ysz != null) {
            ysz.Is(view, i, (com.bytedance.sdk.component.adexpress.Eq) bm);
        }
    }
}
