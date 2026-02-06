package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.vDE;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class PAGLogoView extends LinearLayout {
    protected int containerHeight;
    private EM mAdLogo;
    private Da mAdText;

    public PAGLogoView(Context context) {
        this(context, (AttributeSet) null);
    }

    public static PAGLogoView createPAGLogoViewByMaterial(Context context, feP fep) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.initData(fep);
        return pAGLogoView;
    }

    private void initView(Context context) {
        int vDE = Ayh.vDE(context, 2.0f);
        this.containerHeight = Ayh.vDE(getContext(), 12.0f);
        this.mAdLogo = new EM(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Ayh.vDE(context, 14.0f), Ayh.vDE(context, 6.0f));
        layoutParams.leftMargin = vDE;
        this.mAdLogo.setLayoutParams(layoutParams);
        this.mAdLogo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.mAdText = new Da(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.containerHeight);
        layoutParams2.leftMargin = vDE;
        layoutParams2.rightMargin = vDE;
        this.mAdText.setLayoutParams(layoutParams2);
        this.mAdText.setTextSize(1, 8.0f);
        this.mAdText.setGravity(17);
        this.mAdText.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(this.mAdLogo);
        addView(this.mAdText);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius((float) vDE);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    public void initData(feP fep) {
        if (fep != null) {
            initData(fep.ff());
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = this.containerHeight;
        super.setLayoutParams(VH.Is(this, layoutParams));
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void initData(vDE vde) {
        if (vde != null) {
            if (vde.eV()) {
                this.mAdLogo.setImageDrawable(iEF.Eq(uQ.Is(), "tt_ad_logo"));
            } else {
                String Is = vde.Is();
                if (TextUtils.isEmpty(Is)) {
                    this.mAdLogo.setVisibility(8);
                } else {
                    if (Is.contains("logo")) {
                        this.mAdLogo.setImageDrawable(iEF.Eq(uQ.Is(), "tt_ad_logo"));
                    } else {
                        com.bytedance.sdk.openadsdk.VH.EM.Is(Is).Eq(1).Is((ImageView) this.mAdLogo);
                    }
                    this.mAdLogo.setVisibility(0);
                }
            }
            String vDE = vde.vDE();
            if (vde.eV()) {
                this.mAdText.setText(iEF.Is(uQ.Is(), "tt_logo_en"));
            } else if (TextUtils.isEmpty(vDE)) {
                this.mAdText.setVisibility(8);
            } else {
                this.mAdText.setText(vDE);
                this.mAdText.setVisibility(0);
            }
        }
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        initView(context);
    }
}
