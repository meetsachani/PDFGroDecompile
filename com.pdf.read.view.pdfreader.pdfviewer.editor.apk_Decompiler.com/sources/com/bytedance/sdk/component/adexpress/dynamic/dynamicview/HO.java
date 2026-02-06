package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import java.util.List;

public class HO extends rJU implements Eq {
    private int Is;
    private int vDE;
    private int ySz;

    public HO(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        Is();
    }

    public void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.ySz = i;
    }

    public boolean VH() {
        setBackground(getBackgroundDrawable());
        setPadding((int) bTR.Is(EM.Is(), (float) this.eAq.Eq()), (int) bTR.Is(EM.Is(), (float) this.eAq.vDE()), (int) bTR.Is(EM.Is(), (float) this.eAq.EM()), (int) bTR.Is(EM.Is(), (float) this.eAq.Is()));
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.ySz == 0) {
            setMeasuredDimension(this.vDE, this.Da);
        } else {
            setMeasuredDimension(this.Is, this.Da);
        }
    }

    public void rJU() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.VH;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.nO;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    private void Is() {
        List<Da> PLq = this.vZ.PLq();
        if (PLq != null && PLq.size() > 0) {
            for (Da next : PLq) {
                if (next.nO().Is() == 21) {
                    this.Is = (int) (((float) this.bTR) - bTR.Is(this.PLq, next.Da()));
                }
                if (next.nO().Is() == 20) {
                    this.vDE = (int) (((float) this.bTR) - bTR.Is(this.PLq, next.Da()));
                }
            }
        }
    }
}
