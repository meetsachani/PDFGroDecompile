package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import oOOO0O0O.o000O0o0.DxDJysLV5r;
import oOOO0O0O.o000O0oO.C1411OooO0Oo;
import oOOO0O0O.o000O0oO.OooO0O0;
import oOOO0O0O.o000O0oO.R7N8DF4OVS;

public abstract class SJowARcXwM implements R7N8DF4OVS {
    public final Wja3o2vx62 BsUTWEAMAI = new Wja3o2vx62(this);
    public ConstraintWidget$DimensionBehaviour DxDJysLV5r;
    public int HISPj7KHQ7;
    public WidgetRun$RunType OooO00o = WidgetRun$RunType.NONE;
    public final HISPj7KHQ7 OyIbF7L6XB = new HISPj7KHQ7(this);
    public int R7N8DF4OVS = 0;
    public final HISPj7KHQ7 SJowARcXwM = new HISPj7KHQ7(this);
    public oOOO0O0O.o000O0o0.R7N8DF4OVS Wja3o2vx62;
    public boolean cWbN6pumKk = false;
    public OooO0O0 eyd3OXAZgV;

    public SJowARcXwM(oOOO0O0O.o000O0o0.R7N8DF4OVS r7n8df4ovs) {
        this.Wja3o2vx62 = r7n8df4ovs;
    }

    public static HISPj7KHQ7 OyIbF7L6XB(DxDJysLV5r dxDJysLV5r, int i) {
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r.eyd3OXAZgV;
        if (dxDJysLV5r2 == null) {
            return null;
        }
        oOOO0O0O.o000O0o0.R7N8DF4OVS r7n8df4ovs = dxDJysLV5r2.HISPj7KHQ7;
        SJowARcXwM sJowARcXwM = i == 0 ? r7n8df4ovs.DxDJysLV5r : r7n8df4ovs.BsUTWEAMAI;
        int i2 = C1411OooO0Oo.HISPj7KHQ7[dxDJysLV5r2.Wja3o2vx62.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return sJowARcXwM.OyIbF7L6XB;
        }
        return sJowARcXwM.SJowARcXwM;
    }

    public static HISPj7KHQ7 SJowARcXwM(DxDJysLV5r dxDJysLV5r) {
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r.eyd3OXAZgV;
        if (dxDJysLV5r2 == null) {
            return null;
        }
        int i = C1411OooO0Oo.HISPj7KHQ7[dxDJysLV5r2.Wja3o2vx62.ordinal()];
        oOOO0O0O.o000O0o0.R7N8DF4OVS r7n8df4ovs = dxDJysLV5r2.HISPj7KHQ7;
        if (i == 1) {
            return r7n8df4ovs.DxDJysLV5r.SJowARcXwM;
        }
        if (i == 2) {
            return r7n8df4ovs.DxDJysLV5r.OyIbF7L6XB;
        }
        if (i == 3) {
            return r7n8df4ovs.BsUTWEAMAI.SJowARcXwM;
        }
        if (i == 4) {
            return r7n8df4ovs.BsUTWEAMAI.OooO0O0;
        }
        if (i != 5) {
            return null;
        }
        return r7n8df4ovs.BsUTWEAMAI.OyIbF7L6XB;
    }

    public static void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, int i) {
        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ72);
        hISPj7KHQ7.R7N8DF4OVS = i;
        hISPj7KHQ72.OooO0O0.add(hISPj7KHQ7);
    }

    public abstract void BsUTWEAMAI();

    public abstract void DxDJysLV5r();

    public long OooO00o() {
        Wja3o2vx62 wja3o2vx62 = this.BsUTWEAMAI;
        if (wja3o2vx62.OooO00o) {
            return (long) wja3o2vx62.cWbN6pumKk;
        }
        return 0;
    }

    public abstract boolean OooO0O0();

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0053, code lost:
        if (r10.HISPj7KHQ7 == 3) goto L_0x00b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO(oOOO0O0O.o000O0o0.DxDJysLV5r r13, oOOO0O0O.o000O0o0.DxDJysLV5r r14, int r15) {
        /*
            r12 = this;
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = SJowARcXwM(r13)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r1 = SJowARcXwM(r14)
            boolean r2 = r0.OooO00o
            if (r2 == 0) goto L_0x00eb
            boolean r2 = r1.OooO00o
            if (r2 != 0) goto L_0x0012
            goto L_0x00eb
        L_0x0012:
            int r2 = r0.cWbN6pumKk
            int r13 = r13.R7N8DF4OVS()
            int r13 = r13 + r2
            int r2 = r1.cWbN6pumKk
            int r14 = r14.R7N8DF4OVS()
            int r2 = r2 - r14
            int r14 = r2 - r13
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r12.BsUTWEAMAI
            boolean r4 = r3.OooO00o
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r4 != 0) goto L_0x00b2
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r12.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r4 != r6) goto L_0x00b2
            int r4 = r12.HISPj7KHQ7
            if (r4 == 0) goto L_0x00ab
            r7 = 1
            if (r4 == r7) goto L_0x009d
            r8 = 2
            if (r4 == r8) goto L_0x0075
            r8 = 3
            if (r4 == r8) goto L_0x003f
            goto L_0x00b2
        L_0x003f:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r12.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r9 = r4.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = r9.DxDJysLV5r
            if (r10 != r6) goto L_0x0056
            int r10 = r9.HISPj7KHQ7
            if (r10 != r8) goto L_0x0056
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r10 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r10.DxDJysLV5r
            if (r11 != r6) goto L_0x0056
            int r6 = r10.HISPj7KHQ7
            if (r6 != r8) goto L_0x0056
            goto L_0x00b2
        L_0x0056:
            if (r15 != 0) goto L_0x005a
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r9 = r4.BsUTWEAMAI
        L_0x005a:
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r9.BsUTWEAMAI
            boolean r8 = r6.OooO00o
            if (r8 == 0) goto L_0x00b2
            float r4 = r4.OooOoOO
            if (r15 != r7) goto L_0x006b
            int r6 = r6.cWbN6pumKk
            float r6 = (float) r6
            float r6 = r6 / r4
            float r6 = r6 + r5
            int r4 = (int) r6
            goto L_0x0071
        L_0x006b:
            int r6 = r6.cWbN6pumKk
            float r6 = (float) r6
            float r4 = r4 * r6
            float r4 = r4 + r5
            int r4 = (int) r4
        L_0x0071:
            r3.DxDJysLV5r(r4)
            goto L_0x00b2
        L_0x0075:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r12.Wja3o2vx62
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r4.OooOo
            if (r6 == 0) goto L_0x00b2
            if (r15 != 0) goto L_0x0080
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r6 = r6.DxDJysLV5r
            goto L_0x0082
        L_0x0080:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r6 = r6.BsUTWEAMAI
        L_0x0082:
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r6.BsUTWEAMAI
            boolean r7 = r6.OooO00o
            if (r7 == 0) goto L_0x00b2
            if (r15 != 0) goto L_0x008d
            float r4 = r4.OooO0o
            goto L_0x008f
        L_0x008d:
            float r4 = r4.OooO
        L_0x008f:
            int r6 = r6.cWbN6pumKk
            float r6 = (float) r6
            float r6 = r6 * r4
            float r6 = r6 + r5
            int r4 = (int) r6
            int r4 = r12.cWbN6pumKk(r4, r15)
            r3.DxDJysLV5r(r4)
            goto L_0x00b2
        L_0x009d:
            int r4 = r3.OooO0Oo
            int r4 = r12.cWbN6pumKk(r4, r15)
            int r4 = java.lang.Math.min(r4, r14)
            r3.DxDJysLV5r(r4)
            goto L_0x00b2
        L_0x00ab:
            int r4 = r12.cWbN6pumKk(r14, r15)
            r3.DxDJysLV5r(r4)
        L_0x00b2:
            boolean r4 = r3.OooO00o
            if (r4 != 0) goto L_0x00b7
            return
        L_0x00b7:
            int r4 = r3.cWbN6pumKk
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r6 = r12.OyIbF7L6XB
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r7 = r12.SJowARcXwM
            if (r4 != r14) goto L_0x00c6
            r7.DxDJysLV5r(r13)
            r6.DxDJysLV5r(r2)
            return
        L_0x00c6:
            if (r15 != 0) goto L_0x00cd
            oOOO0O0O.o000O0o0.R7N8DF4OVS r14 = r12.Wja3o2vx62
            float r14 = r14.Oooo00o
            goto L_0x00d1
        L_0x00cd:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r14 = r12.Wja3o2vx62
            float r14 = r14.Oooo0
        L_0x00d1:
            if (r0 != r1) goto L_0x00d8
            int r13 = r0.cWbN6pumKk
            int r2 = r1.cWbN6pumKk
            r14 = r5
        L_0x00d8:
            int r2 = r2 - r13
            int r2 = r2 - r4
            float r13 = (float) r13
            float r13 = r13 + r5
            float r15 = (float) r2
            float r15 = r15 * r14
            float r15 = r15 + r13
            int r13 = (int) r15
            r7.DxDJysLV5r(r13)
            int r13 = r7.cWbN6pumKk
            int r14 = r3.cWbN6pumKk
            int r13 = r13 + r14
            r6.DxDJysLV5r(r13)
        L_0x00eb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.OooO0OO(oOOO0O0O.o000O0o0.DxDJysLV5r, oOOO0O0O.o000O0o0.DxDJysLV5r, int):void");
    }

    public abstract void R7N8DF4OVS();

    public final int cWbN6pumKk(int i, int i2) {
        int i3;
        if (i2 == 0) {
            oOOO0O0O.o000O0o0.R7N8DF4OVS r7n8df4ovs = this.Wja3o2vx62;
            int i4 = r7n8df4ovs.OooO0o0;
            i3 = Math.max(r7n8df4ovs.OooO0Oo, i);
            if (i4 > 0) {
                i3 = Math.min(i4, i);
            }
            if (i3 == i) {
                return i;
            }
        } else {
            oOOO0O0O.o000O0o0.R7N8DF4OVS r7n8df4ovs2 = this.Wja3o2vx62;
            int i5 = r7n8df4ovs2.OooO0oo;
            int max = Math.max(r7n8df4ovs2.OooO0oO, i);
            if (i5 > 0) {
                max = Math.min(i5, i);
            }
            if (i3 == i) {
                return i;
            }
        }
        return i3;
    }

    public final void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, int i, Wja3o2vx62 wja3o2vx62) {
        hISPj7KHQ7.OooO0OO.add(hISPj7KHQ72);
        hISPj7KHQ7.OooO0OO.add(this.BsUTWEAMAI);
        hISPj7KHQ7.SJowARcXwM = i;
        hISPj7KHQ7.OyIbF7L6XB = wja3o2vx62;
        hISPj7KHQ72.OooO0O0.add(hISPj7KHQ7);
        wja3o2vx62.OooO0O0.add(hISPj7KHQ7);
    }
}
