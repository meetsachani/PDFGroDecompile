package com.bytedance.sdk.openadsdk.sWS.Is;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Is {
    int Bm;
    float Da;
    String Dv = "";
    float EM;
    float Eq;
    int ID = -1;
    String Is;
    float PLq;
    float VH;
    float YWK;
    float bTR;
    float eAq;
    float eV;
    int nO;
    int rJU;
    String sWS;
    int uQ;
    int vDE;
    float vZ;

    /* renamed from: com.bytedance.sdk.openadsdk.sWS.Is.Is$Is  reason: collision with other inner class name */
    public static class C0090Is {
        Is Is = new Is();

        public C0090Is Da(float f) {
            this.Is.Da(f);
            return this;
        }

        public C0090Is EM(float f) {
            this.Is.EM(f);
            return this;
        }

        public C0090Is Eq(float f) {
            this.Is.Eq(f);
            return this;
        }

        public C0090Is Is(String str) {
            this.Is.vDE(str);
            return this;
        }

        public C0090Is VH(float f) {
            this.Is.VH(f);
            return this;
        }

        public C0090Is bTR(float f) {
            this.Is.bTR(f);
            return this;
        }

        public C0090Is eV(float f) {
            this.Is.eV(f);
            return this;
        }

        public C0090Is nO(float f) {
            this.Is.nO(f);
            return this;
        }

        public C0090Is rJU(float f) {
            this.Is.rJU(f);
            return this;
        }

        public C0090Is vDE(float f) {
            this.Is.vDE(f);
            return this;
        }

        public C0090Is Eq(int i) {
            this.Is.rJU(i);
            return this;
        }

        public C0090Is Is(int i) {
            this.Is.vDE(i);
            return this;
        }

        public C0090Is vDE(int i) {
            this.Is.eV(i);
            return this;
        }

        public C0090Is Is(float f) {
            this.Is.Is(f);
            return this;
        }

        public C0090Is vDE(String str) {
            this.Is.Eq(str);
            return this;
        }

        public Is Is() {
            return this.Is;
        }
    }

    public float Bm() {
        return this.eAq;
    }

    public int Da() {
        return this.rJU;
    }

    public int Dv() {
        return this.uQ;
    }

    public int EM() {
        return this.vDE;
    }

    public String Eq() {
        return this.Is;
    }

    public float ID() {
        return this.YWK;
    }

    public int Is() {
        return this.ID;
    }

    public float PLq() {
        return this.VH;
    }

    public float VH() {
        return this.bTR;
    }

    public int YWK() {
        return this.Bm;
    }

    public float bTR() {
        return this.eV;
    }

    public int eAq() {
        return this.nO;
    }

    public float eV() {
        return this.Eq;
    }

    public float nO() {
        return this.Da;
    }

    public float rJU() {
        return this.EM;
    }

    public BigDecimal sWS() {
        return new BigDecimal((double) this.vZ).setScale(3, RoundingMode.HALF_UP);
    }

    public String uQ() {
        return this.sWS;
    }

    public String vDE() {
        return this.Dv;
    }

    public float vZ() {
        return this.PLq;
    }

    public void Da(float f) {
        this.eAq = f;
    }

    public void EM(float f) {
        this.bTR = f;
    }

    public void Eq(float f) {
        this.eV = f;
    }

    public void Is(int i) {
        this.ID = i;
    }

    public void VH(float f) {
        this.vZ = f;
    }

    public void bTR(float f) {
        this.PLq = f;
    }

    public void eV(float f) {
        this.Da = f;
    }

    public void nO(float f) {
        this.YWK = f;
    }

    public void rJU(float f) {
        this.VH = f;
    }

    public void vDE(String str) {
        this.Is = str;
    }

    public void EM(int i) {
        this.nO = i;
    }

    public void Eq(int i) {
        this.rJU = i;
    }

    public void Is(String str) {
        this.Dv = str;
    }

    public void eV(int i) {
        this.Bm = i;
    }

    public void rJU(int i) {
        this.uQ = i;
    }

    public void vDE(int i) {
        this.vDE = i;
    }

    public void Eq(String str) {
        this.sWS = str;
    }

    public void Is(float f) {
        this.Eq = f;
    }

    public void vDE(float f) {
        this.EM = f;
    }
}
