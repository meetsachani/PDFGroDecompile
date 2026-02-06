package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0o.C3818HISPj7KHQ7;

public class Eq implements C3788BsUTWEAMAI {
    private Is.C0079Is Da;
    private boolean EM = true;
    private final C3816HISPj7KHQ7 Eq;
    private final Is Is;
    private long bTR;
    private long eV = 0;
    private boolean rJU = false;
    private final feP vDE;

    public static class Is implements eyd3OXAZgV {
        /* access modifiers changed from: private */
        public long Da;
        /* access modifiers changed from: private */
        public long EM;
        /* access modifiers changed from: private */
        public final bTR Eq;
        /* access modifiers changed from: private */
        public final long Is;
        private long VH;
        /* access modifiers changed from: private */
        public C3794eyd3OXAZgV bTR;
        /* access modifiers changed from: private */
        public int eV = 0;
        private CountDownTimer rJU;
        /* access modifiers changed from: private */
        public final C3816HISPj7KHQ7 vDE;

        public Is(long j, C3816HISPj7KHQ7 hISPj7KHQ7, bTR btr) {
            this.Is = j;
            this.vDE = hISPj7KHQ7;
            this.Eq = btr;
        }

        public long Bm() {
            return 0;
        }

        public boolean Da() {
            return this.eV == 0;
        }

        public int EM() {
            return 0;
        }

        public boolean Eq() {
            return false;
        }

        public boolean Is() {
            return false;
        }

        public void PLq() {
            if (this.eV != 1) {
                this.eV = 1;
                final long YWK = YWK();
                if (this.EM >= YWK) {
                    this.EM = 0;
                }
                final long j = YWK - this.EM;
                AnonymousClass1 r2 = new CountDownTimer(j, 200) {
                    public void onFinish() {
                        if (Is.this.bTR != null) {
                            C3794eyd3OXAZgV EM = Is.this.bTR;
                            long j = YWK;
                            EM.Is(j, j);
                        }
                        int unused = Is.this.eV = 4;
                        long unused2 = Is.this.Da = YWK;
                        long unused3 = Is.this.EM = YWK;
                        if (Is.this.bTR != null) {
                            Is.this.bTR.Is(Is.this.uQ(), 100);
                        }
                        sWS.Is is = new sWS.Is();
                        is.vDE(YWK);
                        is.EM(YWK);
                        is.Eq(Is.this.Bm());
                        is.EM(Is.this.sWS());
                        is.Is(Is.this.VH());
                        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.vDE(Is.this.vDE, is, Is.this.Eq);
                    }

                    public void onTick(long j) {
                        long Eq2 = (j - j) + Is.this.EM;
                        long unused = Is.this.Da = Eq2;
                        if (Is.this.bTR != null) {
                            Is.this.bTR.Is(Eq2, YWK);
                        }
                    }
                };
                this.rJU = r2;
                r2.start();
            }
        }

        public long VH() {
            return this.VH;
        }

        public long YWK() {
            return this.Is;
        }

        public boolean bTR() {
            return this.eV == 2;
        }

        public void eAq() {
            this.eV = 2;
            this.EM = this.Da;
            CountDownTimer countDownTimer = this.rJU;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.rJU = null;
            }
        }

        public int eV() {
            return 0;
        }

        public void nO() {
            this.Da = 0;
            PLq();
        }

        public int sWS() {
            return 0;
        }

        public long uQ() {
            return this.Da;
        }

        public void vZ() {
            this.eV = 0;
            CountDownTimer countDownTimer = this.rJU;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.rJU = null;
            }
            if (this.bTR != null) {
                this.bTR = null;
            }
        }

        public boolean rJU() {
            return this.eV == 1;
        }

        public boolean vDE() {
            return this.eV == 4;
        }

        public void vDE(long j) {
            this.EM = j;
        }

        public void Is(long j) {
            this.VH = j;
        }

        public void Is(C3794eyd3OXAZgV eyd3oxazgv) {
            this.bTR = eyd3oxazgv;
        }
    }

    public Eq(feP fep, bTR btr) {
        AnonymousClass1 r2 = new C3816HISPj7KHQ7() {
        };
        this.Eq = r2;
        this.vDE = fep;
        Wja3o2vx62 Zs = fep.Zs();
        long j = 10;
        long OooOo00 = Zs != null ? (long) Zs.OooOo00() : 10;
        if (OooOo00 <= 0) {
            Zs.OooO0o0(10.0d);
        } else {
            j = OooOo00;
        }
        this.Is = new Is(j * 1000, r2, btr);
    }

    public boolean Bm() {
        return false;
    }

    public int Da() {
        return 0;
    }

    public void EM() {
        this.Is.vZ();
    }

    public void Eq() {
        this.Is.PLq();
        sWS.Is is = new sWS.Is();
        is.vDE(rJU());
        is.EM(VH());
        is.Eq(bTR());
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.vDE(this.Eq, is);
        Is.C0079Is is2 = this.Da;
        if (is2 != null) {
            is2.Is(1);
        }
    }

    public boolean Is(float f) {
        return false;
    }

    public eyd3OXAZgV PLq() {
        return this.Is;
    }

    public long VH() {
        return this.Is.YWK();
    }

    public long YWK() {
        return this.bTR;
    }

    public long bTR() {
        return 0;
    }

    public C3793cWbN6pumKk eAq() {
        return null;
    }

    public void eV() {
        EM();
    }

    public int nO() {
        return C3818HISPj7KHQ7.HISPj7KHQ7(this.Is.Da, this.Is.Is);
    }

    public long rJU() {
        return this.Is.uQ();
    }

    public boolean sWS() {
        return false;
    }

    public C3816HISPj7KHQ7 uQ() {
        return this.Eq;
    }

    public void vDE() {
        this.Is.eAq();
        sWS.Is is = new sWS.Is();
        is.vDE(rJU());
        is.EM(VH());
        is.Eq(bTR());
        is.Is(YWK());
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(this.Eq, is);
        Is.C0079Is is2 = this.Da;
        if (is2 != null) {
            is2.Is(2);
        }
    }

    public boolean vZ() {
        return this.Is.vDE();
    }

    public void Is(long j) {
        this.bTR = j;
        Is is = this.Is;
        if (is != null) {
            is.Is(j);
        }
    }

    public void Is(boolean z, int i) {
        EM();
    }

    public boolean Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        this.rJU = eq.PLq();
        if (eq.nO() > 0) {
            this.Is.vDE(eq.nO());
        }
        boolean z = false;
        if (com.bytedance.sdk.openadsdk.feP.Is.Is("player_force_raw_url", 0) == 1) {
            z = true;
        }
        eq.vDE(z);
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(this.vDE, this.Eq, eq);
        this.Is.PLq();
        Is.C0079Is is = this.Da;
        if (is != null) {
            is.Is(1);
        }
        return true;
    }

    public void Is(boolean z, String str) {
        this.rJU = z;
    }

    public void Is(C3794eyd3OXAZgV eyd3oxazgv) {
        this.Is.Is(eyd3oxazgv);
    }

    public void Is(Is.C0079Is is) {
        this.Da = is;
    }

    public void Is() {
        this.Is.nO();
    }
}
