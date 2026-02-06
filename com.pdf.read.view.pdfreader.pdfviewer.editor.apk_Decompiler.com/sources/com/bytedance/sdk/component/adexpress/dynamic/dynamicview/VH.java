package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.Eq;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.utils.iEF;

public class VH extends rJU {
    public VH(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull Da da) {
        super(context, dynamicRootView, da);
        if (EM.vDE()) {
            this.sWS = new ImageView(context);
        } else {
            this.sWS = new com.bytedance.sdk.component.adexpress.rJU.VH(context);
        }
        this.sWS.setTag(3);
        addView(this.sWS, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.sWS);
    }

    public boolean VH() {
        super.VH();
        if (EM.vDE()) {
            Drawable Is = Eq.Is(getContext(), this.eAq);
            if (Is != null) {
                this.sWS.setBackground(Is);
            }
            int EM = iEF.EM(getContext(), "tt_close_btn");
            if (EM > 0) {
                ((ImageView) this.sWS).setImageResource(EM);
            }
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int Is2 = (int) bTR.Is(this.PLq, this.eAq.uQ());
        View view = this.sWS;
        if (view instanceof com.bytedance.sdk.component.adexpress.rJU.VH) {
            ((com.bytedance.sdk.component.adexpress.rJU.VH) view).setRadius((int) bTR.Is(this.PLq, this.eAq.sWS()));
            ((com.bytedance.sdk.component.adexpress.rJU.VH) this.sWS).setStrokeWidth(Is2);
            ((com.bytedance.sdk.component.adexpress.rJU.VH) this.sWS).setStrokeColor(this.eAq.YWK());
            ((com.bytedance.sdk.component.adexpress.rJU.VH) this.sWS).setBgColor(this.eAq.zN());
            ((com.bytedance.sdk.component.adexpress.rJU.VH) this.sWS).setDislikeColor(this.eAq.bTR());
            ((com.bytedance.sdk.component.adexpress.rJU.VH) this.sWS).setDislikeWidth((int) bTR.Is(this.PLq, 1.0f));
        }
        return true;
    }
}
