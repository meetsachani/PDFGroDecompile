package com.bytedance.sdk.openadsdk.ySz.Is;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class vDE extends Is {
    private final FrameLayout EM;
    /* access modifiers changed from: private */
    public rJU Eq;
    private FrameLayout eV;
    private String rJU;
    /* access modifiers changed from: private */
    public volatile boolean vDE;

    public vDE(Context context, feP fep, int i, boolean z, FrameLayout frameLayout, String str) {
        super(context, fep, i, z, frameLayout);
        this.EM = frameLayout;
        this.rJU = str;
        vDE(false);
        int Eq2 = Ayh.Eq(context);
        int eV2 = Ayh.eV(context);
        if (i == 1) {
            if (Eq2 <= eV2) {
                this.Is.layout(0, 0, Eq2, eV2);
                return;
            }
        } else if (i != 2) {
            return;
        } else {
            if (Eq2 > eV2) {
                this.Is.layout(0, 0, Eq2, eV2);
                return;
            }
        }
        this.Is.layout(0, 0, eV2, Eq2);
    }

    public String Da() {
        return this.rJU;
    }

    public void bTR() {
        super.Is(true, (rJU) new rJU() {
            public void Is() {
                if (vDE.this.Eq != null) {
                    vDE.this.Eq.Is();
                } else {
                    boolean unused = vDE.this.vDE = true;
                }
            }
        });
    }

    public void Is(FrameLayout frameLayout, rJU rju) {
        this.eV = frameLayout;
        frameLayout.addView(this.EM);
        this.Eq = rju;
        if (this.vDE) {
            this.Eq.Is();
        }
    }

    public void Is() {
        this.eV.setVisibility(0);
        super.Is();
    }
}
