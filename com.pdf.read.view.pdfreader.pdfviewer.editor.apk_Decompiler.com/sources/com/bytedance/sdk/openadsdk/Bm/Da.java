package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Da extends nO {
    public Da(Context context) {
        this(context, (AttributeSet) null);
    }

    public com.bytedance.sdk.openadsdk.core.eV.Da EM(Context context) {
        com.bytedance.sdk.openadsdk.core.eV.Da EM = super.EM(context);
        EM.setBackground(PLq.Is(context, "tt_download_corner_bg"));
        EM.setTextSize(2, 15.0f);
        return EM;
    }

    public void Is(Context context) {
        int vDE = Ayh.vDE(context, 10.0f);
        int vDE2 = Ayh.vDE(context, 16.0f);
        int vDE3 = Ayh.vDE(context, 15.0f);
        int vDE4 = Ayh.vDE(context, 20.0f);
        bTR btr = new bTR(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        btr.setLayoutParams(layoutParams);
        addView(btr);
        Eq eV = eV(context);
        this.Is = eV;
        eV.setId(YWK.Zs);
        this.Is.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        btr.addView(this.Is);
        EM rJU = rJU(context);
        this.vDE = rJU;
        rJU.setId(YWK.rQ);
        this.vDE.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        btr.addView(this.vDE);
        bTR btr2 = new bTR(context);
        int i = YWK.Xr;
        btr2.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = vDE3;
        layoutParams2.leftMargin = vDE3;
        layoutParams2.bottomMargin = vDE3;
        layoutParams2.setMarginEnd(vDE3);
        layoutParams2.setMarginStart(vDE3);
        btr2.setBackgroundColor(Color.parseColor("#26000000"));
        btr2.setLayoutParams(layoutParams2);
        btr.addView(btr2);
        uQ bTR = bTR(context);
        this.Eq = bTR;
        int i2 = YWK.uiI;
        bTR.setId(i2);
        int vDE5 = Ayh.vDE(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(vDE5, vDE5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.Eq.setLayoutParams(layoutParams3);
        btr2.addView(this.Eq);
        com.bytedance.sdk.openadsdk.core.eV.Da vDE6 = vDE(context);
        this.EM = vDE6;
        vDE6.setId(YWK.YOp);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = vDE4;
        layoutParams4.setMarginStart(vDE4);
        layoutParams4.addRule(1, i2);
        layoutParams4.addRule(17, i2);
        this.EM.setLayoutParams(layoutParams4);
        btr2.addView(this.EM);
        com.bytedance.sdk.openadsdk.core.eV.Da EM = EM(context);
        this.rJU = EM;
        EM.setId(YWK.CM);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 100.0f), Ayh.vDE(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = vDE;
        layoutParams5.setMarginEnd(vDE);
        this.rJU.setLayoutParams(layoutParams5);
        btr2.addView(this.rJU);
        PAGLogoView Da = Da(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i);
        layoutParams6.leftMargin = vDE2;
        layoutParams6.bottomMargin = vDE;
        Da.setLayoutParams(layoutParams6);
        btr.addView(Da);
    }

    public com.bytedance.sdk.openadsdk.core.eV.Da vDE(Context context) {
        com.bytedance.sdk.openadsdk.core.eV.Da vDE = super.vDE(context);
        vDE.setGravity(16);
        vDE.setMaxWidth(Ayh.vDE(context, 250.0f));
        vDE.setTextColor(-1);
        vDE.setTextSize(2, 17.0f);
        vDE.setText("APP NAME");
        return vDE;
    }

    public Da(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Da(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
