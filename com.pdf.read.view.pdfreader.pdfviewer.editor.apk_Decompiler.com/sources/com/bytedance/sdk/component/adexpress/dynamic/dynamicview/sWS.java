package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.EM.rJU;
import com.bytedance.sdk.component.adexpress.rJU.nO;
import oOOO0O0O.o000ooo0.OooOOO0;

public class sWS extends rJU {
    String Is;
    Da vDE;

    public sWS(Context context, DynamicRootView dynamicRootView, Da da, String str) {
        super(context, dynamicRootView, da);
        this.Is = str;
        this.vDE = da;
        nO lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private nO getLottieView() {
        Da da = this.vZ;
        if (da == null || da.nO() == null || this.PLq == null || TextUtils.isEmpty(this.Is)) {
            return null;
        }
        rJU eV = this.vZ.nO().eV();
        String fbV = eV != null ? eV.fbV() : "";
        if (TextUtils.isEmpty(fbV)) {
            return null;
        }
        String OooO0Oo = OooOOO0.OooO0Oo(new StringBuilder(), this.Is, "static/lotties/", fbV, ".json");
        nO nOVar = new nO(this.PLq);
        nOVar.setImageLottieTosPath(OooO0Oo);
        nOVar.Da();
        return nOVar;
    }
}
