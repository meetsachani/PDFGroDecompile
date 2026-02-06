package com.bytedance.adsdk.vDE.rJU;

import android.view.Choreographer;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.eV;

public class Eq extends Is implements Choreographer.FrameCallback {
    private float Da = -2.14748365E9f;
    private long EM = 0;
    private boolean Eq = false;
    protected boolean Is = false;
    private boolean PLq = false;
    private float VH = 2.14748365E9f;
    private int bTR = 0;
    private float eV = 0.0f;
    private bTR nO;
    private float rJU = 0.0f;
    private float vDE = 1.0f;

    private float Dv() {
        bTR btr = this.nO;
        if (btr == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / btr.eAq()) / Math.abs(this.vDE);
    }

    private void feP() {
        if (this.nO != null) {
            float f = this.rJU;
            if (f < this.Da || f > this.VH) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.Da), Float.valueOf(this.VH), Float.valueOf(this.rJU)}));
            }
        }
    }

    private boolean ySz() {
        return nO() < 0.0f;
    }

    public void Bm() {
        this.Is = true;
        uQ();
        this.EM = 0;
        if (ySz() && bTR() == sWS()) {
            Is(YWK());
        } else if (!ySz() && bTR() == YWK()) {
            Is(sWS());
        }
        eV();
    }

    public void Da() {
        this.nO = null;
        this.Da = -2.14748365E9f;
        this.VH = 2.14748365E9f;
    }

    public void EM(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.Is = false;
        }
    }

    public void Eq(boolean z) {
        this.PLq = z;
    }

    public void ID() {
        EM(true);
    }

    public void Is(bTR btr) {
        boolean z = this.nO == null;
        this.nO = btr;
        if (z) {
            Is(Math.max(this.Da, btr.rJU()), Math.min(this.VH, btr.bTR()));
        } else {
            Is((float) ((int) btr.rJU()), (float) ((int) btr.bTR()));
        }
        float f = this.rJU;
        this.rJU = 0.0f;
        this.eV = 0.0f;
        Is((float) ((int) f));
        Eq();
    }

    public void PLq() {
        this.Is = true;
        Is(ySz());
        Is((float) ((int) (ySz() ? YWK() : sWS())));
        this.EM = 0;
        this.bTR = 0;
        uQ();
    }

    public void VH() {
        Eq(-nO());
    }

    public float YWK() {
        bTR btr = this.nO;
        if (btr == null) {
            return 0.0f;
        }
        float f = this.VH;
        return f == 2.14748365E9f ? btr.bTR() : f;
    }

    public float bTR() {
        return this.rJU;
    }

    public void cancel() {
        vDE();
        ID();
    }

    public void doFrame(long j) {
        uQ();
        if (this.nO != null && isRunning()) {
            eV.Is("LottieValueAnimator#doFrame");
            long j2 = this.EM;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float Dv = ((float) j3) / Dv();
            float f = this.eV;
            if (ySz()) {
                Dv = -Dv;
            }
            float f2 = f + Dv;
            boolean z = !eV.Eq(f2, sWS(), YWK());
            float f3 = this.eV;
            float vDE2 = eV.vDE(f2, sWS(), YWK());
            this.eV = vDE2;
            if (this.PLq) {
                vDE2 = (float) Math.floor((double) vDE2);
            }
            this.rJU = vDE2;
            this.EM = j;
            if (!this.PLq || this.eV != f3) {
                Eq();
            }
            if (z) {
                if (getRepeatCount() == -1 || this.bTR < getRepeatCount()) {
                    Is();
                    this.bTR++;
                    if (getRepeatMode() == 2) {
                        this.Eq = !this.Eq;
                        VH();
                    } else {
                        float YWK = ySz() ? YWK() : sWS();
                        this.eV = YWK;
                        this.rJU = YWK;
                    }
                    this.EM = j;
                } else {
                    float sWS = this.vDE < 0.0f ? sWS() : YWK();
                    this.eV = sWS;
                    this.rJU = sWS;
                    ID();
                    vDE(ySz());
                }
            }
            feP();
            eV.vDE("LottieValueAnimator#doFrame");
        }
    }

    public void eAq() {
        ID();
        vDE(ySz());
    }

    public float getAnimatedFraction() {
        float sWS;
        float YWK;
        float sWS2;
        if (this.nO == null) {
            return 0.0f;
        }
        if (ySz()) {
            sWS = YWK() - this.rJU;
            YWK = YWK();
            sWS2 = sWS();
        } else {
            sWS = this.rJU - sWS();
            YWK = YWK();
            sWS2 = sWS();
        }
        return sWS / (YWK - sWS2);
    }

    public Object getAnimatedValue() {
        return Float.valueOf(rJU());
    }

    public long getDuration() {
        bTR btr = this.nO;
        if (btr == null) {
            return 0;
        }
        return (long) btr.eV();
    }

    public boolean isRunning() {
        return this.Is;
    }

    public float nO() {
        return this.vDE;
    }

    public float rJU() {
        bTR btr = this.nO;
        if (btr == null) {
            return 0.0f;
        }
        return (this.rJU - btr.rJU()) / (this.nO.bTR() - this.nO.rJU());
    }

    public float sWS() {
        bTR btr = this.nO;
        if (btr == null) {
            return 0.0f;
        }
        float f = this.Da;
        return f == -2.14748365E9f ? btr.rJU() : f;
    }

    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.Eq) {
            this.Eq = false;
            VH();
        }
    }

    public void uQ() {
        if (isRunning()) {
            EM(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void vDE(float f) {
        Is(this.Da, f);
    }

    public void vZ() {
        ID();
        EM();
    }

    public void Eq(float f) {
        this.vDE = f;
    }

    public void vDE() {
        super.vDE();
        vDE(ySz());
    }

    public void Is(float f) {
        if (this.eV != f) {
            float vDE2 = eV.vDE(f, sWS(), YWK());
            this.eV = vDE2;
            if (this.PLq) {
                vDE2 = (float) Math.floor((double) vDE2);
            }
            this.rJU = vDE2;
            this.EM = 0;
            Eq();
        }
    }

    public void Is(int i) {
        Is((float) i, (float) ((int) this.VH));
    }

    public void Is(float f, float f2) {
        if (f <= f2) {
            bTR btr = this.nO;
            float rJU2 = btr == null ? -3.4028235E38f : btr.rJU();
            bTR btr2 = this.nO;
            float bTR2 = btr2 == null ? Float.MAX_VALUE : btr2.bTR();
            float vDE2 = eV.vDE(f, rJU2, bTR2);
            float vDE3 = eV.vDE(f2, rJU2, bTR2);
            if (vDE2 != this.Da || vDE3 != this.VH) {
                this.Da = vDE2;
                this.VH = vDE3;
                Is((float) ((int) eV.vDE(this.rJU, vDE2, vDE3)));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f2 + ")");
    }
}
