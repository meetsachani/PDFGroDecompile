package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import com.bytedance.sdk.component.utils.iEF;

public class zN extends rJU implements Eq {
    private boolean Is;

    public zN(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        if (dynamicRootView.getRenderRequest() != null) {
            this.Is = dynamicRootView.getRenderRequest().vZ();
        }
        this.bTR = this.Da;
        ImageView imageView = new ImageView(context);
        this.sWS = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(this.sWS, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().SSI()) {
            this.sWS.setVisibility(8);
            setVisibility(8);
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
        Drawable drawable;
        super.VH();
        ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable Is2 = com.bytedance.sdk.component.adexpress.EM.Eq.Is(getContext(), this.eAq);
        if (Is2 != null) {
            ((ImageView) this.sWS).setBackground(Is2);
        }
        if (this.Is) {
            drawable = iEF.Eq(getContext(), "tt_close_btn");
        } else {
            drawable = iEF.Eq(getContext(), "tt_skip_btn");
            if (drawable != null) {
                drawable.setAutoMirrored(true);
            }
        }
        if (drawable != null) {
            ((ImageView) this.sWS).setImageDrawable(drawable);
        }
        setVisibility(8);
        return true;
    }
}
