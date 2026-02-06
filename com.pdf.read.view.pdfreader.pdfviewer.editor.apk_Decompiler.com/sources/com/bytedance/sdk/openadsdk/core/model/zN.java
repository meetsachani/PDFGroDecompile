package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.Zgl;

public class zN {
    private long Da;
    private Zgl EM = Zgl.Eq();
    private Zgl Eq = Zgl.Eq();
    public boolean Is;
    private int PLq;
    private long VH;
    private long bTR;
    private long eV;
    private long nO;
    private long rJU;
    public long vDE;

    public int Da() {
        return this.PLq;
    }

    public long EM() {
        return this.bTR;
    }

    public long Eq() {
        return this.rJU;
    }

    public void Is(Zgl zgl, Zgl zgl2, int i, Zgl zgl3) {
        this.eV = zgl.Is(this.Eq);
        this.rJU = zgl2.Is(zgl);
        this.bTR = (long) i;
        this.Da = zgl3.Is(zgl2);
    }

    public long bTR() {
        return this.nO;
    }

    public long eV() {
        return this.Da;
    }

    public long rJU() {
        return this.VH;
    }

    public void vDE(Zgl zgl) {
        this.EM = zgl;
        this.VH = zgl.Is(this.Eq);
    }

    public long vDE() {
        return this.eV;
    }

    public void Is(Zgl zgl) {
        this.Eq = zgl;
    }

    public Zgl Is() {
        return this.Eq;
    }

    public void Is(long j) {
        this.nO = j;
    }

    public void Is(int i) {
        this.PLq = i;
    }
}
