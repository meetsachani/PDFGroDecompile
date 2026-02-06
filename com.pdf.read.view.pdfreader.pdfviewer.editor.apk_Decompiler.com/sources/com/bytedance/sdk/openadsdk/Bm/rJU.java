package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class rJU extends nO {
    public rJU(Context context) {
        this(context, (AttributeSet) null);
    }

    public Da EM(Context context) {
        Da EM = super.EM(context);
        EM.setBackground(PLq.Is(context, "tt_download_corner_bg"));
        EM.setTextSize(2, 8.0f);
        return EM;
    }

    public Da Eq(Context context) {
        Da Eq = super.Eq(context);
        Eq.setGravity(16);
        Eq.setMaxWidth(Ayh.vDE(context, 53.0f));
        Eq.setTextColor(-1);
        Eq.setTextSize(2, 8.0f);
        return Eq;
    }

    public void Is(Context context) {
        int vDE = Ayh.vDE(context, 10.0f);
        int vDE2 = Ayh.vDE(context, 5.0f);
        int vDE3 = Ayh.vDE(context, 6.0f);
        int vDE4 = Ayh.vDE(context, 16.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context, 48.0f));
        layoutParams2.setMargins(vDE2, vDE2, vDE2, vDE2);
        layoutParams2.addRule(12);
        btr2.setBackgroundColor(Color.parseColor("#26000000"));
        btr2.setGravity(16);
        btr2.setLayoutParams(layoutParams2);
        btr.addView(btr2);
        uQ bTR = bTR(context);
        this.Eq = bTR;
        int i2 = YWK.uiI;
        bTR.setId(i2);
        int vDE5 = Ayh.vDE(context, 25.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(vDE5, vDE5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.Eq.setLayoutParams(layoutParams3);
        btr2.addView(this.Eq);
        eV eVVar = new eV(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i2);
        layoutParams4.addRule(1, i2);
        eVVar.setLayoutParams(layoutParams4);
        eVVar.setGravity(16);
        eVVar.setOrientation(1);
        btr2.addView(eVVar);
        Da vDE6 = vDE(context);
        this.EM = vDE6;
        vDE6.setId(YWK.YOp);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = vDE3;
        layoutParams5.setMarginStart(vDE3);
        this.EM.setLayoutParams(layoutParams5);
        eVVar.addView(this.EM);
        Da Eq = Eq(context);
        this.eV = Eq;
        Eq.setId(YWK.qd);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = vDE3;
        layoutParams6.setMarginStart(vDE3);
        this.eV.setLayoutParams(layoutParams6);
        eVVar.addView(this.eV);
        Da EM = EM(context);
        this.rJU = EM;
        EM.setId(YWK.CM);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        this.rJU.setLayoutParams(layoutParams7);
        int vDE7 = Ayh.vDE(context, 4.0f);
        this.rJU.setPadding(vDE7, vDE7, vDE7, vDE7);
        btr2.addView(this.rJU);
        PAGLogoView Da = Da(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i);
        layoutParams8.leftMargin = vDE4;
        layoutParams8.bottomMargin = vDE;
        Da.setLayoutParams(layoutParams8);
        btr.addView(Da);
    }

    public Da vDE(Context context) {
        Da vDE = super.vDE(context);
        vDE.setGravity(16);
        vDE.setMaxWidth(Ayh.vDE(context, 53.0f));
        vDE.setTextColor(-1);
        vDE.setTextSize(2, 10.0f);
        return vDE;
    }

    public rJU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public rJU(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
