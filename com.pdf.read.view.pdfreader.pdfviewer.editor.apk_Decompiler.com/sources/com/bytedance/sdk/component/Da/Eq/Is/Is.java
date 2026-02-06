package com.bytedance.sdk.component.Da.Eq.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Eq.vDE;

public class Is {
    private long EM;
    private long Eq;
    private String Is;
    private long eV;
    private long rJU;
    private int vDE = 0;

    public long EM() {
        return this.EM;
    }

    public long Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public long eV() {
        return this.eV;
    }

    public long rJU() {
        return this.rJU;
    }

    public String toString() {
        return this.Is + " times=" + this.vDE + ",waitMaxTime=" + this.eV + ",runMaxTime=" + this.rJU + ",runTotalTime=" + this.EM + ",waitTotalTime=" + this.Eq;
    }

    public int vDE() {
        return this.vDE;
    }

    public void Is(vDE vde) {
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(this.Is)) {
                    this.Is = vde.vDE();
                }
                this.Eq += vde.rJU();
                this.EM += vde.bTR();
                this.eV = Math.max(this.eV, vde.rJU());
                this.rJU = Math.max(this.rJU, vde.bTR());
                this.vDE++;
            } catch (Throwable th) {
                throw th;
            }
        }
        vde.rJU();
        vde.bTR();
        toString();
    }
}
