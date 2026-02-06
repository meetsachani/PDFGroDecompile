package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class rJU extends EM {
    private float Is;
    private int vDE;

    public rJU(Context context) {
        super(context);
        this.Is = 2.25f;
        this.vDE = 12;
        Is();
    }

    private void Is() {
        setBackground(EM.Is());
        setImageResource(iEF.EM(getContext(), "tt_close_btn"));
        int vDE2 = Ayh.vDE(getContext(), this.Is);
        setPadding(vDE2, vDE2, vDE2, vDE2);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    public static EM vDE(Context context) {
        return new rJU(context, 28, 5.0f);
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int vDE2 = Ayh.vDE(getContext(), (float) this.vDE);
            layoutParams.width = vDE2;
            layoutParams.height = vDE2;
        }
        super.setLayoutParams(layoutParams);
    }

    public rJU(Context context, int i, float f) {
        super(context);
        this.Is = f;
        this.vDE = i;
        Is();
    }

    public static EM Is(Context context) {
        return new rJU(context);
    }
}
