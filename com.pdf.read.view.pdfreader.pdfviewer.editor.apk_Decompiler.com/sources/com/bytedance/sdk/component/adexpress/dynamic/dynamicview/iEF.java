package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;

public class iEF extends rJU {
    public iEF(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        View view = new View(context);
        this.sWS = view;
        addView(view, getWidgetLayoutParams());
    }

    public boolean VH() {
        super.VH();
        this.sWS.setBackgroundColor(this.eAq.zN());
        return true;
    }
}
