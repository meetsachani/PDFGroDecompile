package com.bytedance.sdk.component.rJU.Is.Is;

import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.vDE.Is;
import com.bytedance.sdk.component.rJU.Is.Is.vDE.Eq;
import com.bytedance.sdk.component.rJU.Is.Is.vDE.bTR;
import com.bytedance.sdk.component.rJU.Is.Is.vDE.eV;
import com.bytedance.sdk.component.rJU.Is.Is.vDE.vDE;
import com.bytedance.sdk.component.rJU.Is.vDE.EM;
import java.util.List;
import java.util.Queue;

public class rJU implements EM {
    private Queue<String> Bm;
    private Is Da;
    private vDE EM;
    private com.bytedance.sdk.component.rJU.Is.Is.vDE.Is Eq;
    eV Is = Da.bTR().EM();
    private Is PLq;
    private Is VH;
    private com.bytedance.sdk.component.rJU.Is.Is.vDE.rJU bTR;
    private Is eAq;
    private bTR eV;
    private Is nO;
    private Eq rJU;
    private eV vDE;
    private Is vZ;

    public rJU(Queue<String> queue) {
        this.Bm = queue;
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
            Is eAq2 = Da.bTR().eAq();
            this.Da = eAq2;
            this.vDE = new eV(eAq2, queue);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
            if (Da.bTR().nO() != null) {
                this.nO = Da.bTR().nO();
            } else {
                this.nO = Da.bTR().vZ();
            }
            this.EM = new vDE(this.nO, queue);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
            Is vZ2 = Da.bTR().vZ();
            this.VH = vZ2;
            this.Eq = new com.bytedance.sdk.component.rJU.Is.Is.vDE.Is(vZ2, queue);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
            Is vZ3 = Da.bTR().vZ();
            this.PLq = vZ3;
            this.eV = new bTR(vZ3, queue);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
            Is Bm2 = Da.bTR().Bm();
            this.eAq = Bm2;
            this.rJU = new Eq(Bm2, queue);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
            Is sWS = Da.bTR().sWS();
            this.vZ = sWS;
            this.bTR = new com.bytedance.sdk.component.rJU.Is.Is.vDE.rJU(sWS, queue);
        }
    }

    public void Is(int i, long j) {
    }

    public void Is(com.bytedance.sdk.component.rJU.Is.EM.Is is, int i) {
        try {
            byte EM2 = is.EM();
            byte eV2 = is.eV();
            if (EM2 == 0 && eV2 == 1 && com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
                this.vDE.Is(is);
            } else if (EM2 == 3 && eV2 == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
                this.EM.Is(is);
            } else if (EM2 == 0 && eV2 == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
                this.Eq.Is(is);
            } else if (EM2 == 1 && eV2 == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
                this.eV.Is(is);
            } else if (EM2 == 1 && eV2 == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
                this.rJU.Is(is);
            } else if (EM2 == 2 && eV2 == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
                this.bTR.Is(is);
            }
        } catch (Throwable unused) {
        }
    }

    public void Is(int i, List<com.bytedance.sdk.component.rJU.Is.EM.Is> list) {
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.rJU.Is.EM.Is is = list.get(0);
            byte eV2 = is.eV();
            byte EM2 = is.EM();
            if (EM2 == 0 && eV2 == 1 && com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
                this.vDE.Is(i, list);
            } else if (EM2 == 3 && eV2 == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
                this.EM.Is(i, list);
            } else if (EM2 == 0 && eV2 == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
                this.Eq.Is(i, list);
            } else if (EM2 == 1 && eV2 == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
                this.eV.Is(i, list);
            } else if (EM2 == 1 && eV2 == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
                this.rJU.Is(i, list);
            } else if (EM2 == 2 && eV2 == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
                this.bTR.Is(i, list);
            }
        }
    }

    public List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is(int i, int i2, List<String> list) {
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is2;
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is3;
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is4;
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is5;
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is6;
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is7;
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is() && this.vDE.vDE(i, i2) && (Is7 = this.vDE.Is(i, i2)) != null && Is7.size() != 0) {
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(EM.EM.ID(), 1);
            return Is7;
        } else if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV() && this.EM.vDE(i, i2) && (Is6 = this.EM.Is(i, i2)) != null && Is6.size() != 0) {
            return Is6;
        } else {
            if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE() && this.Eq.vDE(i, i2) && (Is5 = this.Eq.Is(i, i2)) != null && Is5.size() != 0) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(EM.EM.Dv(), 1);
                return Is5;
            } else if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq() && this.eV.vDE(i, i2) && (Is4 = this.eV.Is(i, i2)) != null && Is4.size() != 0) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(EM.EM.ySz(), 1);
                return Is4;
            } else if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM() && this.rJU.vDE(i, i2) && (Is3 = this.rJU.Is(i, i2)) != null && Is3.size() != 0) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(EM.EM.feP(), 1);
                return Is3;
            } else if (!com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU() || !this.bTR.vDE(i, i2) || (Is2 = this.bTR.Is(i, i2)) == null || Is2.size() == 0) {
                return null;
            } else {
                return Is2;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007e, code lost:
        r3 = r1.bTR;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0082, code lost:
        r0 = r1.vZ;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Is(int r2, boolean r3) {
        /*
            r1 = this;
            boolean r3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()
            if (r3 == 0) goto L_0x0018
            com.bytedance.sdk.component.rJU.Is.Is.vDE.eV r3 = r1.vDE
            if (r3 == 0) goto L_0x0018
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.Da
            if (r0 == 0) goto L_0x0018
            int r0 = r0.Is()
            boolean r3 = r3.vDE(r2, r0)
            if (r3 != 0) goto L_0x0090
        L_0x0018:
            boolean r3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()
            if (r3 == 0) goto L_0x0030
            com.bytedance.sdk.component.rJU.Is.Is.vDE.vDE r3 = r1.EM
            if (r3 == 0) goto L_0x0030
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.nO
            if (r0 == 0) goto L_0x0030
            int r0 = r0.Is()
            boolean r3 = r3.vDE(r2, r0)
            if (r3 != 0) goto L_0x0090
        L_0x0030:
            boolean r3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()
            if (r3 == 0) goto L_0x0048
            com.bytedance.sdk.component.rJU.Is.Is.vDE.Is r3 = r1.Eq
            if (r3 == 0) goto L_0x0048
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.VH
            if (r0 == 0) goto L_0x0048
            int r0 = r0.Is()
            boolean r3 = r3.vDE(r2, r0)
            if (r3 != 0) goto L_0x0090
        L_0x0048:
            boolean r3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()
            if (r3 == 0) goto L_0x0060
            com.bytedance.sdk.component.rJU.Is.Is.vDE.bTR r3 = r1.eV
            if (r3 == 0) goto L_0x0060
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.PLq
            if (r0 == 0) goto L_0x0060
            int r0 = r0.Is()
            boolean r3 = r3.vDE(r2, r0)
            if (r3 != 0) goto L_0x0090
        L_0x0060:
            boolean r3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()
            if (r3 == 0) goto L_0x0078
            com.bytedance.sdk.component.rJU.Is.Is.vDE.Eq r3 = r1.rJU
            if (r3 == 0) goto L_0x0078
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.eAq
            if (r0 == 0) goto L_0x0078
            int r0 = r0.Is()
            boolean r3 = r3.vDE(r2, r0)
            if (r3 != 0) goto L_0x0090
        L_0x0078:
            boolean r3 = com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()
            if (r3 == 0) goto L_0x0092
            com.bytedance.sdk.component.rJU.Is.Is.vDE.rJU r3 = r1.bTR
            if (r3 == 0) goto L_0x0092
            com.bytedance.sdk.component.rJU.Is.EM.vDE.Is r0 = r1.vZ
            if (r0 == 0) goto L_0x0092
            int r0 = r0.Is()
            boolean r2 = r3.vDE(r2, r0)
            if (r2 == 0) goto L_0x0092
        L_0x0090:
            r2 = 1
            return r2
        L_0x0092:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.Is.rJU.Is(int, boolean):boolean");
    }
}
