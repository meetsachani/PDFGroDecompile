package com.bytedance.sdk.openadsdk.VH;

import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.VH;

public class eV implements Dv {
    private static int Is;
    private boolean EM;
    private long Eq;
    private final String eV;
    private long vDE = 0;

    public eV() {
        Is++;
        this.eV = "image_request_" + Is;
    }

    private String Eq(String str, VH vh) {
        return str;
    }

    public void Is(String str, VH vh) {
        if (!this.EM) {
            vh.Is();
            vh.vDE();
            vh.Eq();
            this.EM = true;
        }
        this.vDE = System.currentTimeMillis();
        Eq(str, vh);
    }

    public void vDE(String str, VH vh) {
        this.Eq += System.currentTimeMillis() - this.vDE;
        Eq(str, vh);
    }
}
