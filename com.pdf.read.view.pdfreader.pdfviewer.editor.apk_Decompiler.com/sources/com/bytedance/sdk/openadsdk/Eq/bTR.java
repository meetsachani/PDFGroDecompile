package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class bTR extends LinearLayout {
    private final nO Eq;
    private final FilterWord Is;
    private Da vDE;

    public bTR(Context context, FilterWord filterWord, nO nOVar) {
        super(context);
        setOrientation(1);
        this.Is = filterWord;
        this.Eq = nOVar;
        Is();
    }

    private void Eq() {
        String name = this.Is.getName();
        Da da = new Da(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = Ayh.vDE(getContext(), 12.0f);
        layoutParams.gravity = 17;
        da.setGravity(17);
        da.setText(name);
        da.setTextColor(Color.argb(85, 22, 24, 35));
        da.setTextSize((float) (this.Eq.VH() ? 14 : 10));
        addView(da, layoutParams);
    }

    private void Is() {
        Eq();
        vDE();
    }

    private void vDE() {
        this.vDE = new Da(getContext(), this.Eq);
        new LinearLayout.LayoutParams(-1, -2);
        this.vDE.Is(this.Is.getOptions());
        addView(this.vDE);
    }
}
