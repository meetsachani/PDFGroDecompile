package com.bytedance.sdk.component.Is;

import android.text.TextUtils;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class YWK {
    public final String Da;
    public final String EM;
    public final String Eq;
    public final int Is;
    public final String bTR;
    public final String eV;
    public final String rJU;
    public final String vDE;

    public static final class Is {
        /* access modifiers changed from: private */
        public String EM;
        /* access modifiers changed from: private */
        public String Eq;
        /* access modifiers changed from: private */
        public String Is;
        /* access modifiers changed from: private */
        public String bTR;
        /* access modifiers changed from: private */
        public String eV;
        /* access modifiers changed from: private */
        public String rJU;
        /* access modifiers changed from: private */
        public String vDE;

        private Is() {
        }

        public Is EM(String str) {
            this.EM = str;
            return this;
        }

        public Is Eq(String str) {
            this.Eq = str;
            return this;
        }

        public Is Is(String str) {
            this.Is = str;
            return this;
        }

        public Is bTR(String str) {
            this.bTR = str;
            return this;
        }

        public Is eV(String str) {
            this.eV = str;
            return this;
        }

        public Is rJU(String str) {
            this.rJU = str;
            return this;
        }

        public Is vDE(String str) {
            this.vDE = str;
            return this;
        }

        public YWK Is() {
            return new YWK(this);
        }
    }

    public static Is Is() {
        return new Is();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("methodName: ");
        sb.append(this.EM);
        sb.append(", params: ");
        sb.append(this.eV);
        sb.append(", callbackId: ");
        sb.append(this.rJU);
        sb.append(", type: ");
        sb.append(this.Eq);
        sb.append(", version: ");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.vDE, ", ");
    }

    private YWK(String str, int i) {
        this.vDE = null;
        this.Eq = null;
        this.EM = null;
        this.eV = null;
        this.rJU = str;
        this.bTR = null;
        this.Is = i;
        this.Da = null;
    }

    public static YWK Is(String str, int i) {
        return new YWK(str, i);
    }

    public static boolean Is(YWK ywk) {
        if (ywk == null || ywk.Is != 1 || TextUtils.isEmpty(ywk.EM) || TextUtils.isEmpty(ywk.eV)) {
            return true;
        }
        return false;
    }

    private YWK(Is is) {
        this.vDE = is.Is;
        this.Eq = is.vDE;
        this.EM = is.Eq;
        this.eV = is.EM;
        this.rJU = is.eV;
        this.bTR = is.rJU;
        this.Is = 1;
        this.Da = is.bTR;
    }
}
