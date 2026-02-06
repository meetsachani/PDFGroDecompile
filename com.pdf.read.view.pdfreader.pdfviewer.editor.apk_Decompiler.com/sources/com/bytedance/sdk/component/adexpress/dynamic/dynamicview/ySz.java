package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import com.bytedance.sdk.component.utils.iEF;

public class ySz extends bTR implements Eq {
    public ySz(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        dynamicRootView.setTimeOutListener(this);
    }

    public void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (i != 0) {
            ((TextView) this.sWS).setText(" | ".concat(String.format(iEF.Is(EM.Is(), "tt_reward_full_skip_count_down"), new Object[]{Integer.valueOf(i)})));
        } else if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        requestLayout();
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.sWS).getText())) {
            setMeasuredDimension(0, this.Da);
        }
    }

    public void rJU() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.bTR, this.Da);
        int i = this.VH;
        layoutParams.leftMargin = i;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
