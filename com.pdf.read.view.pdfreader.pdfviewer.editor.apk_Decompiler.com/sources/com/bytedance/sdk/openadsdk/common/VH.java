package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class VH extends RelativeLayout {
    public VH(Context context) {
        super(context);
        Is();
    }

    private void Is() {
        setId(YWK.cW);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, Ayh.vDE(context, 44.0f)));
        EM em = new EM(context);
        int i = YWK.fbV;
        em.setId(i);
        em.setClickable(true);
        em.setFocusable(true);
        em.setPadding(Ayh.vDE(context, 12.0f), Ayh.vDE(context, 14.0f), Ayh.vDE(context, 12.0f), Ayh.vDE(context, 14.0f));
        em.setImageResource(iEF.EM(context, "tt_ad_xmark"));
        addView(em, new RelativeLayout.LayoutParams(Ayh.vDE(context, 40.0f), Ayh.vDE(context, 44.0f)));
        EM em2 = new EM(context);
        int i2 = YWK.mKm;
        em2.setId(i2);
        em2.setPadding(Ayh.vDE(context, 8.0f), Ayh.vDE(context, 10.0f), Ayh.vDE(context, 8.0f), Ayh.vDE(context, 10.0f));
        em2.setImageResource(iEF.EM(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Ayh.vDE(context, 40.0f), Ayh.vDE(context, 44.0f));
        layoutParams.addRule(11);
        addView(em2, layoutParams);
        Da da = new Da(context);
        da.setId(YWK.zcA);
        da.setSingleLine(true);
        da.setEllipsize(TextUtils.TruncateAt.END);
        da.setGravity(17);
        da.setTextColor(Color.parseColor("#222222"));
        da.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 191.0f), Ayh.vDE(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i2);
        layoutParams2.addRule(1, i);
        int vDE = Ayh.vDE(context, 10.0f);
        layoutParams2.leftMargin = vDE;
        layoutParams2.rightMargin = vDE;
        addView(da, layoutParams2);
        rJU rju = new rJU(context, (AttributeSet) null, 16973855);
        rju.setId(YWK.AE);
        rju.setProgress(1);
        rju.setProgressDrawable(PLq.Is(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context, 2.0f));
        layoutParams3.addRule(12);
        addView(rju, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }
}
