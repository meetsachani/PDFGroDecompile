package com.bytedance.sdk.openadsdk.core.eAq.EM;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O0OOO0.Wja3o2vx62;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.HISPj7KHQ7;
import oOOO0O0O.o0O0Oo.C3801BsUTWEAMAI;

public class Eq extends C3801BsUTWEAMAI {
    private final Is EM;
    /* access modifiers changed from: private */
    public int Eq = 1;
    /* access modifiers changed from: private */
    public final List<vDE> Is = Collections.synchronizedList(new ArrayList());
    /* access modifiers changed from: private */
    public int vDE = 1;

    public interface vDE extends Wja3o2vx62 {
        /* synthetic */ void EM(eyd3OXAZgV eyd3oxazgv);

        /* synthetic */ void Eq(eyd3OXAZgV eyd3oxazgv);

        void Is(int i, int i2);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, int i);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, long j);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, long j, long j2);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7);

        /* synthetic */ void Is(eyd3OXAZgV eyd3oxazgv, boolean z);

        /* synthetic */ void eV(eyd3OXAZgV eyd3oxazgv);

        /* synthetic */ void vDE(eyd3OXAZgV eyd3oxazgv);

        /* synthetic */ void vDE(eyd3OXAZgV eyd3oxazgv, int i);
    }

    public Eq() {
        Is is = new Is();
        this.EM = is;
        super.Is((Wja3o2vx62) is);
        Is(500);
    }

    public static /* synthetic */ int Is(Eq eq) {
        int i = eq.Eq;
        eq.Eq = i + 1;
        return i;
    }

    public long YWK() {
        return super.YWK() * ((long) this.vDE);
    }

    public long uQ() {
        long uQ = super.uQ();
        return this.vDE == 1 ? uQ : (((long) (this.Eq - 1)) * super.YWK()) + uQ;
    }

    public int ySz() {
        return this.Eq;
    }

    public class Is implements Wja3o2vx62 {
        private Is() {
        }

        public void EM(eyd3OXAZgV eyd3oxazgv) {
            for (vDE EM : Eq.this.Is) {
                EM.EM(eyd3oxazgv);
            }
        }

        public void Eq(eyd3OXAZgV eyd3oxazgv) {
            for (vDE Eq : Eq.this.Is) {
                Eq.Eq(eyd3oxazgv);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv) {
            Eq.Is(Eq.this);
            if (Eq.this.Eq <= Eq.this.vDE) {
                for (vDE Is2 : Eq.this.Is) {
                    Is2.Is(Eq.this.Eq, Eq.this.vDE);
                }
                Eq.this.VH();
                return;
            }
            for (vDE Is3 : Eq.this.Is) {
                Is3.Is(eyd3oxazgv);
            }
        }

        public void eV(eyd3OXAZgV eyd3oxazgv) {
            for (vDE eV : Eq.this.Is) {
                eV.eV(eyd3oxazgv);
            }
        }

        public void vDE(eyd3OXAZgV eyd3oxazgv) {
            for (vDE vDE : Eq.this.Is) {
                vDE.vDE(eyd3oxazgv);
            }
        }

        public void vDE(eyd3OXAZgV eyd3oxazgv, int i) {
            for (vDE vDE : Eq.this.Is) {
                vDE.vDE(eyd3oxazgv, i);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, long j) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, j);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, hISPj7KHQ7);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, boolean z) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, z);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, i, i2);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i, int i2, int i3) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, i, i2, i3);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, int i) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, i);
            }
        }

        public void Is(eyd3OXAZgV eyd3oxazgv, long j, long j2) {
            for (vDE Is2 : Eq.this.Is) {
                Is2.Is(eyd3oxazgv, j, j2);
            }
        }
    }

    public void Eq(int i) {
        this.vDE = Math.max(1, i);
    }

    public void Is(Wja3o2vx62 wja3o2vx62) {
        if (!(wja3o2vx62 instanceof vDE)) {
            super.Is(wja3o2vx62);
        } else if (!this.Is.contains(wja3o2vx62)) {
            this.Is.add((vDE) wja3o2vx62);
        }
    }
}
