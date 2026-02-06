package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import com.bytedance.sdk.component.utils.iEF;

public class feP extends bTR implements Eq {
    private int[] Is;
    private int vDE;
    private int ySz;

    public feP(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        dynamicRootView.setTimeOutListener(this);
    }

    public void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        String Is2 = iEF.Is(EM.Is(), "tt_reward_screen_skip_tx");
        if (i == 0) {
            this.sWS.setVisibility(0);
            ((TextView) this.sWS).setText("| ".concat(String.valueOf(Is2)));
            this.sWS.measure(-2, -2);
            this.Is = new int[]{this.sWS.getMeasuredWidth() + 1, this.sWS.getMeasuredHeight()};
            View view = this.sWS;
            int[] iArr = this.Is;
            view.setLayoutParams(new FrameLayout.LayoutParams(iArr[0], iArr[1]));
            ((TextView) this.sWS).setGravity(17);
            ((TextView) this.sWS).setIncludeFontPadding(false);
            Is();
            this.sWS.setPadding(this.eAq.Eq(), this.vDE, this.eAq.EM(), this.ySz);
        }
        requestLayout();
    }

    public boolean VH() {
        super.VH();
        ((TextView) this.sWS).setText("");
        return true;
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.sWS).getText())) {
            setMeasuredDimension(0, this.Da);
        } else {
            setMeasuredDimension(this.bTR, this.Da);
        }
    }

    public void rJU() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.bTR, this.Da);
        layoutParams.gravity = 8388629;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    private void Is() {
        this.vDE = ((this.Da - ((int) bTR.Is(this.PLq, this.eAq.eV()))) / 2) - this.eAq.Is();
        this.ySz = 0;
    }
}
