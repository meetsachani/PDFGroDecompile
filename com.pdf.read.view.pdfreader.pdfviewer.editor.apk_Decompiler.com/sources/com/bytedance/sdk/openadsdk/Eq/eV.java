package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.Eq.nO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class eV extends com.bytedance.sdk.openadsdk.core.eV.eV implements View.OnClickListener, nO.Eq {
    public static FilterWord Eq = new FilterWord("100:3", "BAD");
    public static FilterWord Is = new FilterWord("100:1", "GOOD");
    public static FilterWord vDE = new FilterWord("100:2", "NOT_BAD");
    private final nO EM;
    private final int bTR;
    private FilterWord eV;
    private StateListDrawable rJU;

    public eV(@NonNull Context context, int i, nO nOVar) {
        super(context);
        this.bTR = i;
        this.EM = nOVar;
        if (nOVar != null) {
            nOVar.Is((nO.Eq) this);
        }
        Is(i);
        Is();
        vDE();
    }

    private void Is(int i) {
        if (i == 1) {
            this.eV = Is;
        } else if (i == 2) {
            this.eV = vDE;
        } else if (i == 3) {
            this.eV = Eq;
        }
    }

    private void vDE() {
        Da da = new Da(getContext());
        da.setTextSize((float) (this.EM.VH() ? 40 : 30));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, Ayh.vDE(getContext(), 12.0f), 0, Ayh.vDE(getContext(), this.EM.VH() ? 8.0f : 4.0f));
        addView(da, layoutParams);
        Is is = new Is(getContext());
        is.setTextSize((float) (this.EM.VH() ? 17 : 12));
        is.setTextColor(-16777216);
        is.setMaxLines(1);
        is.setSingleLine();
        is.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(0, 0, 0, Ayh.vDE(getContext(), 12.0f));
        addView(is, layoutParams2);
        int i = this.bTR;
        if (i == 1) {
            da.setText("😍");
            is.setText(iEF.Is(getContext(), "tt_good"));
        } else if (i == 2) {
            is.setText(iEF.Is(getContext(), "tt_not_bad"));
            da.setText("😐");
        } else if (i == 3) {
            is.setText(iEF.Is(getContext(), "tt_bad"));
            da.setText("😡");
        }
    }

    public void onClick(View view) {
        if (isSelected()) {
            this.EM.Is(nO.Is);
        } else {
            this.EM.Is(this.eV);
        }
    }

    private void Is() {
        if (this.rJU == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((float) Ayh.vDE(getContext(), 12.0f));
            gradientDrawable.setColor(Color.parseColor("#F8F8F8"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setStroke(Ayh.vDE(getContext(), 2.0f), Color.parseColor("#FE2C55"));
            gradientDrawable2.setCornerRadius((float) Ayh.vDE(getContext(), 12.0f));
            gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.rJU = stateListDrawable;
            stateListDrawable.addState(new int[]{16842913}, gradientDrawable2);
            this.rJU.addState(new int[0], gradientDrawable);
        }
        setBackground(this.rJU);
        setSelected(false);
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setOnClickListener(this);
    }

    public void Is(FilterWord filterWord) {
        FilterWord filterWord2;
        if (filterWord != null && (filterWord2 = this.eV) != null) {
            setSelected(filterWord.equals(filterWord2));
        }
    }
}
