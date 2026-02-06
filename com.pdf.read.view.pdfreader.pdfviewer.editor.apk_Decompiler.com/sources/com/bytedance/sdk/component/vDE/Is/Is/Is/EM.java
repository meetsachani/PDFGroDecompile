package com.bytedance.sdk.component.vDE.Is.Is.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.vDE;

public class EM extends PLq {
    public rJU Da;
    public Is VH;

    public EM(PLq.Is is) {
        super(is);
        rJU rju = new rJU();
        this.Da = rju;
        this.VH = new Is(rju.vDE());
    }

    public com.bytedance.sdk.component.vDE.Is.EM Is() {
        return this.Da;
    }

    public vDE Is(eAq eaq) {
        eaq.Is(this);
        if (eaq.vDE() == null || eaq.vDE().Is() == null || TextUtils.isEmpty(eaq.vDE().Is().toString())) {
            return null;
        }
        if (Is.Is == null || !Is.Is.vDE() || !this.VH.eV() || "setting".equals(eaq.rJU())) {
            vDE vde = new vDE(eaq, this.Da);
            this.Da.Eq().add(vde);
            return vde;
        }
        vDE vde2 = new vDE(eaq, this.VH);
        this.VH.Eq().add(vde2);
        return vde2;
    }
}
