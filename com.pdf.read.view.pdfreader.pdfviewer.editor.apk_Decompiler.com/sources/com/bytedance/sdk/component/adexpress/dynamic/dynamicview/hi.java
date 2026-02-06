package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.EM.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import java.util.Iterator;
import java.util.List;

public class hi extends rJU implements Eq {
    private boolean HO;
    int Is;
    private int feP = 0;
    boolean vDE;
    private int ySz;

    public hi(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        setTag(Integer.valueOf(getClickArea()));
        Is();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().SSI()) {
            View view = this.sWS;
            if (view != null) {
                view.setVisibility(8);
            }
            setVisibility(8);
        }
    }

    private void Is() {
        List<Da> PLq = this.vZ.PLq();
        if (PLq != null && PLq.size() > 0) {
            Iterator<Da> it2 = PLq.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Da next = it2.next();
                if (TextUtils.equals("skip-with-time-skip-btn", next.nO().vDE())) {
                    int Is2 = (int) bTR.Is(this.PLq, next.Da() + ((float) (EM.vDE() ? next.vZ() : 0)));
                    this.ySz = Is2;
                    this.Is = this.bTR - Is2;
                }
            }
            this.feP = this.bTR - this.Is;
        }
    }

    public boolean VH() {
        if (rJU.vDE(this.Bm.getRenderRequest().EM())) {
            return true;
        }
        super.VH();
        setPadding((int) bTR.Is(EM.Is(), (float) this.eAq.Eq()), (int) bTR.Is(EM.Is(), (float) this.eAq.vDE()), (int) bTR.Is(EM.Is(), (float) this.eAq.EM()), (int) bTR.Is(EM.Is(), (float) this.eAq.Is()));
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.HO && this.eAq != null) {
            setMeasuredDimension(this.ySz + ((int) bTR.Is(EM.Is(), (float) this.eAq.Eq())) + ((int) bTR.Is(EM.Is(), (float) this.eAq.EM())), this.Da);
        } else if (this.vDE) {
            setMeasuredDimension(this.bTR, this.Da);
        } else {
            setMeasuredDimension(this.Is, this.Da);
        }
    }

    public void rJU() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.vDE) {
            layoutParams.leftMargin = this.VH;
        } else {
            layoutParams.leftMargin = this.VH + this.feP;
        }
        if (this.HO && this.eAq != null) {
            layoutParams.leftMargin = ((this.VH + this.feP) - ((int) bTR.Is(EM.Is(), (float) this.eAq.Eq()))) - ((int) bTR.Is(EM.Is(), (float) this.eAq.EM()));
        }
        if (EM.vDE()) {
            layoutParams.topMargin = this.nO - ((int) bTR.Is(EM.Is(), (float) this.eAq.vDE()));
        } else {
            layoutParams.topMargin = this.nO;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (!z2 || this.HO == z2) {
            if (z && this.vDE != z) {
                this.vDE = z;
                rJU();
            }
            this.vDE = z;
            return;
        }
        this.HO = z2;
        rJU();
    }
}
