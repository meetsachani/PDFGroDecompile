package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.widget.Da;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class PLq {
    private uQ EM;
    private Da Eq;
    protected View Is = eV();
    private com.bytedance.sdk.openadsdk.core.eV.Da eV;
    protected Context vDE;

    public PLq(Context context) {
        this.vDE = context;
    }

    private View eV() {
        eV eVVar = new eV(this.vDE);
        eVVar.setGravity(1);
        eVVar.setOrientation(1);
        uQ uQVar = new uQ(this.vDE);
        this.EM = uQVar;
        uQVar.setId(520093745);
        int vDE2 = Ayh.vDE(this.vDE, 64.0f);
        eVVar.addView(this.EM, new LinearLayout.LayoutParams(vDE2, vDE2));
        com.bytedance.sdk.openadsdk.core.eV.Da da = new com.bytedance.sdk.openadsdk.core.eV.Da(this.vDE);
        this.eV = da;
        da.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Ayh.vDE(this.vDE, 219.0f), -2);
        layoutParams.topMargin = Ayh.vDE(this.vDE, 16.0f);
        this.eV.setLayoutParams(layoutParams);
        this.eV.setEllipsize(TextUtils.TruncateAt.END);
        this.eV.setGravity(17);
        this.eV.setMaxWidth(Ayh.vDE(this.vDE, 150.0f));
        this.eV.setMaxLines(2);
        this.eV.setTextColor(-1);
        this.eV.setTextSize(1, 16.0f);
        eVVar.addView(this.eV);
        this.Eq = new Da(this.vDE);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(Ayh.vDE(this.vDE, 219.0f), Ayh.vDE(this.vDE, 6.0f));
        layoutParams2.topMargin = Ayh.vDE(this.vDE, 32.0f);
        eVVar.addView(this.Eq, layoutParams2);
        return eVVar;
    }

    public void EM() {
        this.Is = null;
        this.vDE = null;
    }

    public com.bytedance.sdk.openadsdk.core.eV.Da Eq() {
        return this.eV;
    }

    public View Is() {
        return this.Is;
    }

    public uQ vDE() {
        return this.EM;
    }

    public void Is(int i) {
        this.Eq.setProgress(i);
    }
}
