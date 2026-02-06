package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import com.bytedance.sdk.component.utils.iEF;

public class aW extends rJU implements Eq {
    private boolean Is;

    public aW(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        this.bTR = this.Da;
        ImageView imageView = new ImageView(context);
        this.sWS = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.sWS, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().SSI()) {
                this.sWS.setVisibility(8);
                setVisibility(8);
            }
            this.Is = dynamicRootView.getRenderRequest().vZ();
        }
    }

    public void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }

    public boolean VH() {
        super.VH();
        View view = this.sWS;
        if (view != null) {
            ((ImageView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable Is2 = com.bytedance.sdk.component.adexpress.EM.Eq.Is(getContext(), this.eAq);
            if (Is2 != null) {
                ((ImageView) this.sWS).setBackground(Is2);
            }
            Drawable Eq = this.Is ? iEF.Eq(getContext(), "tt_close_btn") : iEF.Eq(getContext(), "tt_skip_btn");
            if (Eq != null) {
                Eq.setAutoMirrored(true);
                ((ImageView) this.sWS).setImageDrawable(Eq);
            }
            int Is3 = (int) bTR.Is(this.PLq, (float) this.eAq.vDE());
            this.sWS.setPadding(Is3, Is3, Is3, Is3);
        }
        setVisibility(8);
        return true;
    }
}
