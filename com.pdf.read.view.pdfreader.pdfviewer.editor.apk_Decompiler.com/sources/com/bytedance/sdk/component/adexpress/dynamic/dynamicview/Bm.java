package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.component.utils.iEF;

public class Bm extends rJU {
    public Bm(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        ImageView imageView = new ImageView(context);
        this.sWS = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (EM.vDE()) {
            this.Da = Math.max(dynamicRootView.getLogoUnionHeight(), this.Da);
        }
        addView(this.sWS, getWidgetLayoutParams());
    }

    public boolean VH() {
        super.VH();
        if (EM.vDE()) {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        DynamicRootView dynamicRootView = this.Bm;
        if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null || TextUtils.isEmpty(this.Bm.getRenderRequest().hi())) {
            setVisibility(8);
        } else {
            String hi = this.Bm.getRenderRequest().hi();
            if (hi.equals("logo")) {
                ((ImageView) this.sWS).setImageResource(iEF.EM(getContext(), "tt_ad_logo"));
            } else {
                nO eV = Is.Is().eV().Is(hi).Is(this.bTR).vDE(this.Da).EM(this.bTR).eV(this.Da);
                String Bm = this.Bm.getRenderRequest().Bm();
                if (!TextUtils.isEmpty(Bm)) {
                    eV.vDE(Bm);
                }
                eV.Is((ImageView) this.sWS);
            }
        }
        ((ImageView) this.sWS).setColorFilter(this.eAq.bTR(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
