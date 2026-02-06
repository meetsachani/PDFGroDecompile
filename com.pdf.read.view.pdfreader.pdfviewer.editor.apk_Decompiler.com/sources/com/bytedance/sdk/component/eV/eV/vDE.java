package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.rJU;

public class vDE implements VH {
    private byte[] Is;
    private rJU vDE;

    public vDE(byte[] bArr, rJU rju) {
        this.Is = bArr;
        this.vDE = rju;
    }

    public void Is(Eq eq) {
        VH vh;
        int eAq = eq.eAq();
        eq.Is(this.Is.length);
        if (eAq != 2) {
            if (eAq != 3) {
                boolean vDE2 = com.bytedance.sdk.component.utils.rJU.vDE(this.Is);
                if (vDE2) {
                    vh = new vZ(this.Is, this.vDE, vDE2);
                } else if (com.bytedance.sdk.component.utils.rJU.Is(this.Is)) {
                    vh = new eV(this.Is, this.vDE);
                } else {
                    vh = new vZ(this.Is, this.vDE, vDE2);
                }
            } else {
                byte[] bArr = this.Is;
                vh = new vZ(bArr, this.vDE, com.bytedance.sdk.component.utils.rJU.vDE(bArr));
            }
        } else if (com.bytedance.sdk.component.utils.rJU.Is(this.Is)) {
            vh = new eV(this.Is, this.vDE);
        } else if (this.vDE == null) {
            vh = new PLq();
        } else {
            vh = new Da(1001, "not image format", (Throwable) null);
        }
        eq.Is(vh);
    }

    public String Is() {
        return "image_type";
    }
}
