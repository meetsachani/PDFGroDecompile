package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.EM.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq;
import com.bytedance.sdk.component.adexpress.dynamic.eV.PLq;
import com.bytedance.sdk.component.utils.iEF;

public class SSI extends bTR implements Eq {
    private boolean Is;
    private boolean vDE;
    private boolean ySz;

    public SSI(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(da.nO().vDE())) {
            dynamicRootView.setTimedown(this.Da);
        }
    }

    public void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        String str = "";
        if (z2 || this.ySz) {
            ((TextView) this.sWS).setText(str);
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.Bm.getRenderRequest().Is() && rJU.vDE(this.Bm.getRenderRequest().EM())) {
            if (EM.vDE()) {
                ((TextView) this.sWS).setText(i + "s");
            } else {
                ((TextView) this.sWS).setText(String.format(iEF.Is(EM.Is(), "tt_reward_full_skip"), new Object[]{Integer.valueOf(i)}));
            }
            this.Is = true;
        } else if (EM.vDE() && !"open_ad".equals(this.Bm.getRenderRequest().EM()) && this.Bm.getRenderRequest().Is()) {
            this.ySz = true;
            setVisibility(8);
        } else if ("timedown".equals(this.vZ.nO().vDE())) {
            ((TextView) this.sWS).setText(charSequence);
        } else {
            ((TextView) this.sWS).setText(charSequence + "s");
            this.vDE = true;
            if (this.Is) {
                CharSequence text = ((TextView) this.sWS).getText();
                if (text != null) {
                    str = text.toString();
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (bTR.Is(EM.Is(), (float) (this.eAq.EM() + this.eAq.Eq())) + ((float) PLq.vDE(str, this.eAq.eV(), true)[0])), this.Da);
                layoutParams.gravity = 8388629;
                this.sWS.setLayoutParams(layoutParams);
                this.Is = false;
                requestLayout();
            }
        }
    }

    public boolean VH() {
        super.VH();
        if (rJU.vDE(this.Bm.getRenderRequest().EM())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.vZ.nO().vDE())) {
            ((TextView) this.sWS).setText(String.valueOf((int) Double.parseDouble(this.eAq.nO())));
            return true;
        }
        ((TextView) this.sWS).setText(((int) Double.parseDouble(this.eAq.nO())) + "s");
        return true;
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.sWS).getText())) {
            setMeasuredDimension(0, this.Da);
        }
    }

    public void rJU() {
        if (TextUtils.equals("skip-with-countdowns-video-countdown", this.vZ.nO().vDE()) || TextUtils.equals("skip-with-time-countdown", this.vZ.nO().vDE())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.bTR, this.Da);
            layoutParams.gravity = 8388627;
            if (EM.vDE()) {
                layoutParams.leftMargin = this.VH;
            }
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            setLayoutParams(layoutParams);
            return;
        }
        super.rJU();
    }
}
