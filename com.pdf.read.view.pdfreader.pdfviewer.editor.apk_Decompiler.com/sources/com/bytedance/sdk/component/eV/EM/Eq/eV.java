package com.bytedance.sdk.component.eV.EM.Eq;

import android.content.Context;
import com.bytedance.sdk.component.eV.EM;
import com.bytedance.sdk.component.eV.Eq;
import com.bytedance.sdk.component.eV.ID;
import com.bytedance.sdk.component.eV.eAq;
import com.bytedance.sdk.component.eV.feP;
import com.bytedance.sdk.component.eV.uQ;
import com.bytedance.sdk.component.eV.vDE;
import com.bytedance.sdk.component.eV.vZ;
import com.bytedance.sdk.component.eV.ySz;
import java.util.concurrent.ExecutorService;

public class eV implements vZ {
    private ySz Da;
    private uQ EM;
    private EM Eq;
    private eAq Is;
    private feP VH;
    private vDE bTR;
    private ID eV;
    private boolean nO;
    private Eq rJU;
    private ExecutorService vDE;

    public static class Is {
        /* access modifiers changed from: private */
        public ySz Da;
        /* access modifiers changed from: private */
        public uQ EM;
        /* access modifiers changed from: private */
        public EM Eq;
        /* access modifiers changed from: private */
        public eAq Is;
        /* access modifiers changed from: private */
        public feP VH;
        /* access modifiers changed from: private */
        public vDE bTR;
        /* access modifiers changed from: private */
        public ID eV;
        /* access modifiers changed from: private */
        public boolean nO;
        /* access modifiers changed from: private */
        public Eq rJU;
        /* access modifiers changed from: private */
        public ExecutorService vDE;

        public Is Is(vDE vde) {
            this.bTR = vde;
            return this;
        }

        public Is Is(feP fep) {
            this.VH = fep;
            return this;
        }

        public Is Is(ySz ysz) {
            this.Da = ysz;
            return this;
        }

        public Is Is(EM em) {
            this.Eq = em;
            return this;
        }

        public Is Is(boolean z) {
            this.nO = z;
            return this;
        }

        public eV Is() {
            return new eV(this);
        }
    }

    public vDE Da() {
        return this.bTR;
    }

    public EM EM() {
        return this.Eq;
    }

    public ySz Eq() {
        return this.Da;
    }

    public eAq Is() {
        return this.Is;
    }

    public feP VH() {
        return this.VH;
    }

    public Eq bTR() {
        return this.rJU;
    }

    public uQ eV() {
        return this.EM;
    }

    public boolean nO() {
        return this.nO;
    }

    public ID rJU() {
        return this.eV;
    }

    public ExecutorService vDE() {
        return this.vDE;
    }

    private eV(Is is) {
        this.Is = is.Is;
        this.vDE = is.vDE;
        this.Eq = is.Eq;
        this.EM = is.EM;
        this.eV = is.eV;
        this.rJU = is.rJU;
        this.bTR = is.bTR;
        this.Da = is.Da;
        this.VH = is.VH;
        this.nO = is.nO;
    }

    public static eV Is(Context context) {
        return new Is().Is();
    }
}
