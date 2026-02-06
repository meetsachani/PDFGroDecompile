package com.bytedance.adsdk.ugeno.VH.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.VH.EM.Eq;

public abstract class Is extends Eq {
    private int Zs = -16777216;

    public Is(Context context) {
        super(context);
    }

    private String vZ(String str) {
        String PLq = PLq(str);
        return TextUtils.isEmpty(PLq) ? "" : "local://".concat(String.valueOf(PLq));
    }

    public String Eq() {
        return "drawable";
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        str.getClass();
        if (str.equals("textColor")) {
            this.Zs = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
        }
    }

    public abstract String PLq(String str);

    public void vDE() {
        this.Is = vZ(this.Is);
        super.vDE();
        ((com.bytedance.adsdk.ugeno.VH.EM.Is) this.eV).setColorFilter(this.Zs);
        ((com.bytedance.adsdk.ugeno.VH.EM.Is) this.eV).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
