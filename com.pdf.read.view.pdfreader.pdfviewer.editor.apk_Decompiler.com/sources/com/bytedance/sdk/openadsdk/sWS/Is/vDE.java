package com.bytedance.sdk.openadsdk.sWS.Is;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;

public class vDE {
    private int Da = 0;
    private int EM;
    private String Eq;
    private String Is;
    private int VH = 0;
    private int bTR;
    private boolean eV;
    private String rJU;
    private feP vDE;

    public int Da() {
        return this.Da;
    }

    public int EM() {
        return this.EM;
    }

    public String Eq() {
        feP fep;
        if (TextUtils.isEmpty(this.Eq) && (fep = this.vDE) != null) {
            this.Eq = sp.Is(fep);
        }
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public int VH() {
        return this.VH;
    }

    public int bTR() {
        return this.bTR;
    }

    public boolean eV() {
        return this.eV;
    }

    public String rJU() {
        return this.rJU;
    }

    public feP vDE() {
        return this.vDE;
    }

    public void EM(int i) {
        this.VH = i;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(String str) {
        this.Eq = str;
    }

    public void Is(feP fep) {
        this.vDE = fep;
    }

    public void vDE(int i) {
        this.bTR = i;
    }

    public void Is(int i) {
        this.EM = i;
    }

    public void Eq(String str) {
        this.rJU = str;
    }

    public void Is(boolean z) {
        this.eV = z;
    }

    public void Eq(int i) {
        this.Da = i;
    }
}
