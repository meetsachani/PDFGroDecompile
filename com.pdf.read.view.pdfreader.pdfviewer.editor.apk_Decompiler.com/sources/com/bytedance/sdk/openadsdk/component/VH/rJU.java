package com.bytedance.sdk.openadsdk.component.VH;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class rJU extends Eq {
    private final YWK Bm;
    private final eV vZ;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rJU(Context context, feP fep) {
        super(context);
        Context context2 = context;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        eV eVVar = new eV(context2);
        this.vZ = eVVar;
        eVVar.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = Ayh.vDE(context2, 24.0f);
        layoutParams.topMargin = Ayh.vDE(context2, 56.0f);
        eVVar.setLayoutParams(layoutParams);
        eVVar.setClickable(false);
        eVVar.setGravity(16);
        eVVar.setOrientation(0);
        uQ uQVar = new uQ(context2);
        this.rJU = uQVar;
        uQVar.setId(520093759);
        this.rJU.setLayoutParams(new LinearLayout.LayoutParams(Ayh.vDE(context2, 24.0f), Ayh.vDE(context2, 24.0f)));
        Da da = new Da(context2);
        this.bTR = da;
        da.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = Ayh.vDE(context2, 8.0f);
        this.bTR.setLayoutParams(layoutParams2);
        Da da2 = this.bTR;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da2.setEllipsize(truncateAt);
        this.bTR.setMaxLines(2);
        this.bTR.setTextColor(Color.parseColor("#161823"));
        this.bTR.setTextSize(12.0f);
        bTR btr = new bTR(context2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(Ayh.vDE(context2, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = Ayh.vDE(context2, 24.0f);
        layoutParams3.rightMargin = Ayh.vDE(context2, 24.0f);
        btr.setLayoutParams(layoutParams3);
        uQ uQVar2 = new uQ(context2);
        this.VH = uQVar2;
        int i = com.bytedance.sdk.openadsdk.utils.YWK.sZy;
        uQVar2.setId(i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(Ayh.vDE(context2, 80.0f), Ayh.vDE(context2, 80.0f));
        layoutParams4.addRule(14);
        this.VH.setLayoutParams(layoutParams4);
        Da da3 = new Da(context2);
        this.nO = da3;
        int i2 = com.bytedance.sdk.openadsdk.utils.YWK.LCB;
        da3.setId(i2);
        this.nO.setTextSize(24.0f);
        this.nO.setTextColor(Color.parseColor("#161823"));
        this.nO.setGravity(17);
        this.nO.setMaxLines(1);
        this.nO.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i);
        layoutParams5.topMargin = Ayh.vDE(context2, 12.0f);
        layoutParams5.addRule(14);
        this.nO.setLayoutParams(layoutParams5);
        Da da4 = new Da(context2);
        this.PLq = da4;
        int i3 = com.bytedance.sdk.openadsdk.utils.YWK.jEv;
        da4.setId(i3);
        this.PLq.setTextSize(16.0f);
        this.PLq.setTextColor(Color.parseColor("#80161823"));
        this.PLq.setGravity(17);
        this.PLq.setMaxLines(2);
        this.PLq.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i2);
        layoutParams6.topMargin = Ayh.vDE(context2, 4.0f);
        layoutParams6.addRule(14);
        this.PLq.setLayoutParams(layoutParams6);
        YWK ywk = new YWK(context2);
        this.Bm = ywk;
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-2, -2, 14);
        BsUTWEAMAI.topMargin = Ayh.vDE(context2, 12.0f);
        ywk.setLayoutParams(BsUTWEAMAI);
        Da da5 = new Da(context2);
        this.eV = da5;
        da5.setId(520093717);
        this.eV.setBackground(PLq.Is(context2, "tt_reward_full_video_backup_btn_bg"));
        this.eV.setEllipsize(truncateAt);
        this.eV.setLines(1);
        this.eV.setGravity(17);
        this.eV.setTextColor(-1);
        this.eV.setTextSize(16.0f);
        this.eV.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context2, 44.0f));
        layoutParams7.addRule(3, i3);
        layoutParams7.topMargin = Ayh.vDE(context2, 54.0f);
        layoutParams7.addRule(14);
        this.eV.setLayoutParams(layoutParams7);
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, fep);
        this.EM = createPAGLogoViewByMaterial;
        createPAGLogoViewByMaterial.setId(520093757);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, Ayh.vDE(context2, 14.0f));
        layoutParams8.leftMargin = Ayh.vDE(context2, 16.0f);
        layoutParams8.bottomMargin = Ayh.vDE(context2, 24.0f);
        layoutParams8.addRule(12);
        this.EM.setLayoutParams(layoutParams8);
        addView(this.Da);
        eVVar.addView(this.rJU);
        eVVar.addView(this.bTR);
        addView(eVVar);
        btr.addView(this.VH);
        btr.addView(this.nO);
        btr.addView(this.PLq);
        btr.addView(ywk);
        btr.addView(this.eV);
        addView(btr);
        addView(this.EM);
    }

    public EM getAdIconView() {
        return null;
    }

    public Da getAdTitleTextView() {
        return null;
    }

    public YWK getScoreBar() {
        return this.Bm;
    }

    public View getUserInfo() {
        return this.vZ;
    }
}
