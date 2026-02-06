package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Bm extends bTR {
    public Bm(Context context) {
        this(context, (AttributeSet) null);
    }

    private void Is(Context context) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int vDE = Ayh.vDE(context, 60.0f);
        Eq eq = new Eq(context);
        eq.setId(YWK.rmy);
        eq.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        eq.setBackgroundColor(0);
        addView(eq);
        EM em = new EM(context);
        em.setId(YWK.sBS);
        em.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        em.setScaleType(ImageView.ScaleType.CENTER_CROP);
        eq.addView(em);
        rJU rju = new rJU(context);
        rju.setId(YWK.zA);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(vDE, vDE);
        layoutParams.gravity = 17;
        rju.setLayoutParams(layoutParams);
        rju.setIndeterminateDrawable(PLq.Is(context, "tt_video_loading_progress_bar"));
        eq.addView(rju);
        EM em2 = new EM(context);
        em2.setId(YWK.Kc);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        em2.setLayoutParams(layoutParams2);
        em2.setScaleType(ImageView.ScaleType.CENTER);
        em2.setImageDrawable(PLq.Is(context, "tt_play_movebar_textpage"));
        em2.setVisibility(8);
        addView(em2);
        eAq eaq = new eAq(context);
        eaq.setId(YWK.tm);
        eaq.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(eaq);
    }

    public Bm(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Bm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Is(context);
    }
}
