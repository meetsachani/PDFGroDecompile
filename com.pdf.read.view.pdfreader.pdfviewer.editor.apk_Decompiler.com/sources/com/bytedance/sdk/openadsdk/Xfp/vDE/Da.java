package com.bytedance.sdk.openadsdk.Xfp.vDE;

import android.view.View;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class Da extends vDE {
    private int EM = 0;

    public Da(Integer num, View view, feP fep, eV.Is is) {
        super(num, view, fep, 2000, is);
    }

    public void EM() {
        super.EM();
    }

    public boolean Eq() {
        return rJU.Is(this.Is.get(), this.vDE.sYD()) && this.EM == 1;
    }

    public void Is() {
        if (this.EM == 1) {
            super.Is();
        }
    }

    public boolean eAq() {
        int i = this.EM;
        boolean z = i == 2 || i == 0;
        if (z) {
            this.Eq.set(false);
        }
        return !z || super.eAq();
    }

    public int rJU() {
        return 200;
    }

    public void vDE(int i) {
        if (!VH()) {
            if (i == 6 || i == 5) {
                this.EM = 0;
                Da();
            }
            if (i == 3 || i == 2) {
                this.EM = 2;
                Da();
            }
            if (this.EM != 1 && i == 0) {
                this.EM = 1;
                Is();
            }
        }
    }
}
