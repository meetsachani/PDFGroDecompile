package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class sWS extends bTR {
    public sWS(Context context) {
        this(context, (AttributeSet) null);
    }

    private void Is(Context context) {
        setId(YWK.sLi);
        setBackgroundColor(Color.parseColor("#00000000"));
        setGravity(16);
        setVisibility(8);
        Da da = new Da(context);
        int i = YWK.bx;
        da.setId(i);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        da.setLayoutParams(layoutParams);
        da.setIncludeFontPadding(false);
        da.setText(iEF.Is(context, "tt_video_without_wifi_tips"));
        da.setTextColor(Color.parseColor("#cacaca"));
        da.setTextSize(2, 14.0f);
        addView(da);
        bTR btr = new bTR(context);
        btr.setId(YWK.kGI);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, i);
        layoutParams2.addRule(13);
        btr.setLayoutParams(layoutParams2);
        addView(btr);
        EM em = new EM(context);
        em.setId(YWK.FfN);
        int vDE = Ayh.vDE(context, 44.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(vDE, vDE);
        layoutParams3.addRule(15);
        em.setLayoutParams(layoutParams3);
        em.setImageDrawable(iEF.Eq(context, "tt_new_play_video"));
        em.setScaleType(ImageView.ScaleType.FIT_XY);
        btr.addView(em);
    }

    public sWS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public sWS(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Is(context);
    }
}
