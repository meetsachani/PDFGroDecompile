package com.bytedance.sdk.openadsdk.component.VH;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class bTR extends com.bytedance.sdk.openadsdk.core.eV.bTR {
    private final Da Eq;
    private final EM Is;
    private final EM vDE;

    public bTR(@NonNull Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int vDE2 = Ayh.vDE(context, 12.0f);
        int vDE3 = Ayh.vDE(context, 16.0f);
        int vDE4 = Ayh.vDE(context, 20.0f);
        int vDE5 = Ayh.vDE(context, 24.0f);
        int vDE6 = Ayh.vDE(context, 28.0f);
        EM em = new EM(context);
        this.Is = em;
        em.setId(520093713);
        int vDE7 = Ayh.vDE(getContext(), 5.0f);
        em.setPadding(vDE7, vDE7, vDE7, vDE7);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        em.setScaleType(scaleType);
        em.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
        em.setImageResource(iEF.EM(uQ.Is(), "tt_reward_full_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(vDE6, vDE6);
        layoutParams.topMargin = vDE4;
        layoutParams.leftMargin = vDE3;
        layoutParams.setMarginStart(vDE3);
        em.setLayoutParams(layoutParams);
        EM em2 = new EM(context);
        this.vDE = em2;
        em2.setId(520093714);
        em2.setPadding(vDE7, vDE7, vDE7, vDE7);
        em2.setScaleType(scaleType);
        em2.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
        em2.setImageResource(iEF.EM(uQ.Is(), "tt_close_btn"));
        if (em2.getDrawable() != null) {
            em2.getDrawable().setAutoMirrored(true);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(vDE6, vDE6);
        layoutParams2.topMargin = vDE4;
        layoutParams2.rightMargin = vDE3;
        layoutParams2.setMarginEnd(vDE3);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        em2.setLayoutParams(layoutParams2);
        em2.setVisibility(4);
        Da da = new Da(context);
        this.Eq = da;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, vDE5);
        layoutParams3.topMargin = vDE4;
        layoutParams3.rightMargin = vDE3;
        layoutParams3.addRule(11);
        layoutParams3.setMarginEnd(vDE3);
        layoutParams3.addRule(21);
        da.setLayoutParams(layoutParams3);
        da.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.vDE());
        da.setGravity(17);
        da.setPadding(vDE2, 0, vDE2, 0);
        da.setTextColor(-1);
        da.setTextSize(1, 14.0f);
        da.setVisibility(4);
        addView(em);
        addView(da);
        addView(em2);
    }

    public Da getTopCountDown() {
        return this.Eq;
    }

    public View getTopDislike() {
        return this.Is;
    }

    public EM getTopSkip() {
        return this.vDE;
    }
}
