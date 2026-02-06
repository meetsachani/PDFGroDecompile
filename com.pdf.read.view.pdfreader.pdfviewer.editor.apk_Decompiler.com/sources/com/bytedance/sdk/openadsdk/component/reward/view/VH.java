package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.eV.Eq;

public class VH extends Eq {
    private final Is Is;

    public VH(Is is) {
        super(is.oGK);
        this.Is = is;
        if (is.Pal == null && Build.VERSION.SDK_INT >= 35) {
            setFitsSystemWindows(true);
        }
    }

    public void Is(vDE vde) {
        RFEndCardBackUpLayout Da;
        vde.Is(this);
        if (!(this.Is.Is == 1 || (Da = vde.Da()) == null)) {
            addView(Da, new FrameLayout.LayoutParams(-1, -1));
        }
        Is(vde.VH(), this);
        Is(vde.nO(), this);
    }

    private void Is(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
