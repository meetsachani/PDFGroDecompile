package com.bytedance.sdk.openadsdk.core.nO.vDE;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.VH.rJU.Is;

public class vDE extends com.bytedance.adsdk.ugeno.VH.rJU.vDE {
    private String qd;
    private String rQ;

    public vDE(Context context) {
        super(context);
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        str.getClass();
        if (str.equals("before")) {
            this.qd = str2;
        } else if (str.equals("after")) {
            this.rQ = str2;
        }
    }

    public void PLq(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            str = "";
        }
        if (TextUtils.isEmpty(this.rQ) || TextUtils.equals(this.rQ, "null")) {
            this.rQ = "";
        }
        if (TextUtils.isEmpty(this.qd) || TextUtils.equals(this.qd, "null")) {
            this.qd = "";
        }
        String str2 = this.qd + str + this.rQ;
        this.Is = str2;
        ((Is) this.eV).setText(str2);
        try {
            float f = this.Tf ? this.hi : this.SSI;
            float f2 = this.JB ? this.zN : this.SSI;
            float measureText = ((Is) this.eV).getPaint().measureText(this.Is);
            if (measureText >= 0.0f) {
                eV((int) (f + measureText + f2));
            }
        } catch (Throwable unused) {
        }
    }

    public void vDE() {
        super.vDE();
        if (TextUtils.isEmpty(this.rQ) || TextUtils.equals(this.rQ, "null")) {
            this.rQ = "";
        }
        if (TextUtils.isEmpty(this.qd) || TextUtils.equals(this.qd, "null")) {
            this.qd = "";
        }
        String str = this.qd + this.rQ;
        this.Is = str;
        ((Is) this.eV).setText(str);
        ((Is) this.eV).setGravity(17);
    }
}
