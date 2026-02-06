package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import oOOO0O0O.o0O0OOOo.HISPj7KHQ7;

public class sWS {
    private Eq EM;
    private int Eq;
    private long Is;
    private feP eV;
    private String vDE;

    public static class Is {
        private int Da;
        private long EM = 0;
        private long Eq = 0;
        private long Is = 0;
        private boolean PLq = false;
        private int VH;
        private int bTR;
        private HISPj7KHQ7 eAq;
        private boolean eV = false;
        private int nO;
        private int rJU;
        private long vDE = 0;

        private void Bm() {
            long j = this.Eq;
            if (j > 0) {
                long j2 = this.Is;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.Is = j3;
                    if (j3 == 0) {
                        this.Is = j;
                    }
                }
            }
        }

        public int Da() {
            return this.Da;
        }

        public long EM() {
            return this.Eq;
        }

        public long Eq() {
            return this.vDE;
        }

        public long Is() {
            return this.EM;
        }

        public boolean PLq() {
            return this.PLq;
        }

        public int VH() {
            return this.VH;
        }

        public int bTR() {
            long j = this.Eq;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.Is * 100) / j), 100);
        }

        public boolean eAq() {
            return this.eV;
        }

        public int eV() {
            return this.rJU;
        }

        public int nO() {
            return this.nO;
        }

        public int rJU() {
            return this.bTR;
        }

        public long vDE() {
            return this.Is;
        }

        public HISPj7KHQ7 vZ() {
            return this.eAq;
        }

        public void EM(long j) {
            this.Eq = j;
            Bm();
        }

        public void Eq(long j) {
            this.vDE = j;
        }

        public void Is(long j) {
            this.EM = j;
        }

        public void vDE(long j) {
            this.Is = j;
            Bm();
        }

        public void Eq(int i) {
            this.Da = i;
        }

        public void Is(int i) {
            this.rJU = i;
        }

        public void EM(int i) {
            this.nO = i;
        }

        public void Is(boolean z) {
            this.eV = z;
        }

        public void vDE(int i) {
            this.bTR = i;
        }

        public void Is(HISPj7KHQ7 hISPj7KHQ7) {
            this.eAq = hISPj7KHQ7;
        }
    }

    public sWS(long j, String str, int i, Eq eq, feP fep) {
        this.Is = j;
        this.vDE = str;
        this.Eq = i;
        this.EM = eq;
        this.eV = fep;
    }

    public Eq EM() {
        return this.EM;
    }

    public int Eq() {
        return this.Eq;
    }

    public long Is() {
        return this.Is;
    }

    public feP eV() {
        return this.eV;
    }

    public String vDE() {
        return this.vDE;
    }
}
