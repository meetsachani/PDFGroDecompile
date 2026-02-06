package androidx.constraintlayout.core.widgets.analyzer;

import java.util.Iterator;
import oOOO0O0O.o000O0o0.C1407HISPj7KHQ7;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;

public final class eyd3OXAZgV extends SJowARcXwM {
    public final void BsUTWEAMAI() {
        R7N8DF4OVS r7n8df4ovs = this.Wja3o2vx62;
        if (r7n8df4ovs instanceof C1407HISPj7KHQ7) {
            int o00Ooo = ((C1407HISPj7KHQ7) r7n8df4ovs).o00Ooo();
            HISPj7KHQ7 hISPj7KHQ7 = this.SJowARcXwM;
            if (o00Ooo == 0 || o00Ooo == 1) {
                this.Wja3o2vx62.OooOoo = hISPj7KHQ7.cWbN6pumKk;
                return;
            }
            this.Wja3o2vx62.OooOooO = hISPj7KHQ7.cWbN6pumKk;
        }
    }

    public final void DxDJysLV5r() {
        R7N8DF4OVS r7n8df4ovs = this.Wja3o2vx62;
        if (r7n8df4ovs instanceof C1407HISPj7KHQ7) {
            HISPj7KHQ7 hISPj7KHQ7 = this.SJowARcXwM;
            hISPj7KHQ7.Wja3o2vx62 = true;
            C1407HISPj7KHQ7 hISPj7KHQ72 = (C1407HISPj7KHQ7) r7n8df4ovs;
            int o00Ooo = hISPj7KHQ72.o00Ooo();
            boolean o00Oo0 = hISPj7KHQ72.o00Oo0();
            int i = 0;
            if (o00Ooo == 0) {
                hISPj7KHQ7.BsUTWEAMAI = DependencyNode$Type.LEFT;
                while (i < hISPj7KHQ72.OoooO0) {
                    R7N8DF4OVS r7n8df4ovs2 = hISPj7KHQ72.OoooO00[i];
                    if (o00Oo0 || r7n8df4ovs2.OooOOO() != 8) {
                        HISPj7KHQ7 hISPj7KHQ73 = r7n8df4ovs2.DxDJysLV5r.SJowARcXwM;
                        hISPj7KHQ73.OooO0O0.add(hISPj7KHQ7);
                        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ73);
                    }
                    i++;
                }
                OooO0Oo(this.Wja3o2vx62.DxDJysLV5r.SJowARcXwM);
                OooO0Oo(this.Wja3o2vx62.DxDJysLV5r.OyIbF7L6XB);
            } else if (o00Ooo == 1) {
                hISPj7KHQ7.BsUTWEAMAI = DependencyNode$Type.RIGHT;
                while (i < hISPj7KHQ72.OoooO0) {
                    R7N8DF4OVS r7n8df4ovs3 = hISPj7KHQ72.OoooO00[i];
                    if (o00Oo0 || r7n8df4ovs3.OooOOO() != 8) {
                        HISPj7KHQ7 hISPj7KHQ74 = r7n8df4ovs3.DxDJysLV5r.OyIbF7L6XB;
                        hISPj7KHQ74.OooO0O0.add(hISPj7KHQ7);
                        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ74);
                    }
                    i++;
                }
                OooO0Oo(this.Wja3o2vx62.DxDJysLV5r.SJowARcXwM);
                OooO0Oo(this.Wja3o2vx62.DxDJysLV5r.OyIbF7L6XB);
            } else if (o00Ooo == 2) {
                hISPj7KHQ7.BsUTWEAMAI = DependencyNode$Type.TOP;
                while (i < hISPj7KHQ72.OoooO0) {
                    R7N8DF4OVS r7n8df4ovs4 = hISPj7KHQ72.OoooO00[i];
                    if (o00Oo0 || r7n8df4ovs4.OooOOO() != 8) {
                        HISPj7KHQ7 hISPj7KHQ75 = r7n8df4ovs4.BsUTWEAMAI.SJowARcXwM;
                        hISPj7KHQ75.OooO0O0.add(hISPj7KHQ7);
                        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ75);
                    }
                    i++;
                }
                OooO0Oo(this.Wja3o2vx62.BsUTWEAMAI.SJowARcXwM);
                OooO0Oo(this.Wja3o2vx62.BsUTWEAMAI.OyIbF7L6XB);
            } else if (o00Ooo == 3) {
                hISPj7KHQ7.BsUTWEAMAI = DependencyNode$Type.BOTTOM;
                while (i < hISPj7KHQ72.OoooO0) {
                    R7N8DF4OVS r7n8df4ovs5 = hISPj7KHQ72.OoooO00[i];
                    if (o00Oo0 || r7n8df4ovs5.OooOOO() != 8) {
                        HISPj7KHQ7 hISPj7KHQ76 = r7n8df4ovs5.BsUTWEAMAI.OyIbF7L6XB;
                        hISPj7KHQ76.OooO0O0.add(hISPj7KHQ7);
                        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ76);
                    }
                    i++;
                }
                OooO0Oo(this.Wja3o2vx62.BsUTWEAMAI.SJowARcXwM);
                OooO0Oo(this.Wja3o2vx62.BsUTWEAMAI.OyIbF7L6XB);
            }
        }
    }

    public final void HISPj7KHQ7(oOOO0O0O.o000O0oO.R7N8DF4OVS r7n8df4ovs) {
        C1407HISPj7KHQ7 hISPj7KHQ7 = (C1407HISPj7KHQ7) this.Wja3o2vx62;
        int o00Ooo = hISPj7KHQ7.o00Ooo();
        HISPj7KHQ7 hISPj7KHQ72 = this.SJowARcXwM;
        Iterator it2 = hISPj7KHQ72.OooO0OO.iterator();
        int i = 0;
        int i2 = -1;
        while (it2.hasNext()) {
            int i3 = ((HISPj7KHQ7) it2.next()).cWbN6pumKk;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (o00Ooo == 0 || o00Ooo == 2) {
            hISPj7KHQ72.DxDJysLV5r(hISPj7KHQ7.o00o0O() + i2);
        } else {
            hISPj7KHQ72.DxDJysLV5r(hISPj7KHQ7.o00o0O() + i);
        }
    }

    public final boolean OooO0O0() {
        return false;
    }

    public final void OooO0Oo(HISPj7KHQ7 hISPj7KHQ7) {
        HISPj7KHQ7 hISPj7KHQ72 = this.SJowARcXwM;
        hISPj7KHQ72.OooO0O0.add(hISPj7KHQ7);
        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ72);
    }

    public final void R7N8DF4OVS() {
        this.eyd3OXAZgV = null;
        this.SJowARcXwM.eyd3OXAZgV();
    }
}
