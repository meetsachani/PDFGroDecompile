package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Eq extends EM {
    public Eq(Context context) {
        super(context);
        Is();
    }

    private void Is() {
        setVisibility(8);
        setId(YWK.Rr);
    }

    public void Is(int i, feP fep) {
        if (fep.sZy() || (fep.jEv() && fep.uQ())) {
            Ayh.Is((View) this, 0);
            vDE.Is().Is((int) Ayh.Is(getContext(), (float) i, true), (ImageView) this, fep);
        }
    }
}
