package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;

public final class BsUTWEAMAI extends SJowARcXwM {
    private static int[] sTempDimensions = new int[2];

    public BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs) {
        super(r7n8df4ovs);
        this.SJowARcXwM.BsUTWEAMAI = DependencyNode$Type.LEFT;
        this.OyIbF7L6XB.BsUTWEAMAI = DependencyNode$Type.RIGHT;
        this.R7N8DF4OVS = 0;
    }

    public static void OooO0Oo(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 == -1) {
            int i8 = (int) ((((float) i7) * f) + 0.5f);
            int i9 = (int) ((((float) i6) / f) + 0.5f);
            if (i8 <= i6) {
                iArr[0] = i8;
                iArr[1] = i7;
            } else if (i9 <= i7) {
                iArr[0] = i6;
                iArr[1] = i9;
            }
        } else if (i5 == 0) {
            iArr[0] = (int) ((((float) i7) * f) + 0.5f);
            iArr[1] = i7;
        } else if (i5 == 1) {
            iArr[0] = i6;
            iArr[1] = (int) ((((float) i6) * f) + 0.5f);
        }
    }

    public final void BsUTWEAMAI() {
        HISPj7KHQ7 hISPj7KHQ7 = this.SJowARcXwM;
        if (hISPj7KHQ7.OooO00o) {
            this.Wja3o2vx62.OooOoo = hISPj7KHQ7.cWbN6pumKk;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0081, code lost:
        r0 = r10.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r() {
        /*
            r10 = this;
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            boolean r1 = r0.HISPj7KHQ7
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r2 = r10.BsUTWEAMAI
            if (r1 == 0) goto L_0x000f
            int r0 = r0.OooOOOO()
            r2.DxDJysLV5r(r0)
        L_0x000f:
            boolean r0 = r2.OooO00o
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r1 = r10.OyIbF7L6XB
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = r10.SJowARcXwM
            r4 = 0
            if (r0 != 0) goto L_0x007b
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r5 = r0.OooOo0o
            r5 = r5[r4]
            r10.DxDJysLV5r = r5
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 == r6) goto L_0x00af
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            if (r5 != r6) goto L_0x006f
            oOOO0O0O.o000O0o0.R7N8DF4OVS r7 = r0.OooOo
            if (r7 == 0) goto L_0x006f
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r8 = r7.OooOo0o
            r8 = r8[r4]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            if (r8 == r9) goto L_0x0036
            if (r8 != r6) goto L_0x006f
        L_0x0036:
            int r0 = r7.OooOOOO()
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r4.OooOOO0
            int r4 = r4.R7N8DF4OVS()
            int r0 = r0 - r4
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r4.OooOOOO
            int r4 = r4.R7N8DF4OVS()
            int r0 = r0 - r4
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r4 = r7.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = r4.SJowARcXwM
            oOOO0O0O.o000O0o0.R7N8DF4OVS r5 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r5.OooOOO0
            int r5 = r5.R7N8DF4OVS()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r4, r5)
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r3 = r7.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = r3.OyIbF7L6XB
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r4.OooOOOO
            int r4 = r4.R7N8DF4OVS()
            int r4 = -r4
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r3, r4)
            r2.DxDJysLV5r(r0)
            return
        L_0x006f:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            if (r5 != r6) goto L_0x00af
            int r0 = r0.OooOOOO()
            r2.DxDJysLV5r(r0)
            goto L_0x00af
        L_0x007b:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            if (r0 != r5) goto L_0x00af
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r0.OooOo
            if (r6 == 0) goto L_0x00af
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r7 = r6.OooOo0o
            r7 = r7[r4]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            if (r7 == r8) goto L_0x0091
            if (r7 != r5) goto L_0x00af
        L_0x0091:
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r2 = r6.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r2 = r2.SJowARcXwM
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r0.OooOOO0
            int r0 = r0.R7N8DF4OVS()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r2, r0)
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r0 = r6.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r0.OyIbF7L6XB
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r2.OooOOOO
            int r2 = r2.R7N8DF4OVS()
            int r2 = -r2
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r0, r2)
            return
        L_0x00af:
            boolean r0 = r2.OooO00o
            r5 = 1
            if (r0 == 0) goto L_0x0188
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            boolean r6 = r0.HISPj7KHQ7
            if (r6 == 0) goto L_0x0188
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r6 = r0.OooOo0
            r7 = r6[r4]
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = r7.eyd3OXAZgV
            if (r8 == 0) goto L_0x0122
            r9 = r6[r5]
            oOOO0O0O.o000O0o0.DxDJysLV5r r9 = r9.eyd3OXAZgV
            if (r9 == 0) goto L_0x0122
            boolean r0 = r0.OooOoO()
            if (r0 == 0) goto L_0x00e9
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r4]
            int r0 = r0.R7N8DF4OVS()
            r3.R7N8DF4OVS = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r5]
            int r0 = r0.R7N8DF4OVS()
            int r0 = -r0
            r1.R7N8DF4OVS = r0
            goto L_0x0323
        L_0x00e9:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r4]
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r0)
            if (r0 == 0) goto L_0x0102
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r2 = r2.OooOo0
            r2 = r2[r4]
            int r2 = r2.R7N8DF4OVS()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r0, r2)
        L_0x0102:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r5]
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r0)
            if (r0 == 0) goto L_0x011c
            oOOO0O0O.o000O0o0.R7N8DF4OVS r2 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r2 = r2.OooOo0
            r2 = r2[r5]
            int r2 = r2.R7N8DF4OVS()
            int r2 = -r2
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r0, r2)
        L_0x011c:
            r3.Wja3o2vx62 = r5
            r1.Wja3o2vx62 = r5
            goto L_0x0323
        L_0x0122:
            if (r8 == 0) goto L_0x013e
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r7)
            if (r0 == 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r5 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r5 = r5.OooOo0
            r4 = r5[r4]
            int r4 = r4.R7N8DF4OVS()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r0, r4)
            int r0 = r2.cWbN6pumKk
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r3, r0)
            goto L_0x0323
        L_0x013e:
            r4 = r6[r5]
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r4.eyd3OXAZgV
            if (r6 == 0) goto L_0x0160
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r4)
            if (r0 == 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r4 = r4.OooOo0
            r4 = r4[r5]
            int r4 = r4.R7N8DF4OVS()
            int r4 = -r4
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r0, r4)
            int r0 = r2.cWbN6pumKk
            int r0 = -r0
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r1, r0)
            goto L_0x0323
        L_0x0160:
            boolean r4 = r0 instanceof oOOO0O0O.o000O0o0.OooO0OO
            if (r4 != 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.OooOo
            if (r4 == 0) goto L_0x0323
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r0.OyIbF7L6XB(r4)
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = r0.eyd3OXAZgV
            if (r0 != 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.OooOo
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r4 = r4.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = r4.SJowARcXwM
            int r0 = r0.OooOOOo()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r4, r0)
            int r0 = r2.cWbN6pumKk
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r3, r0)
            goto L_0x0323
        L_0x0188:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r10.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r6) goto L_0x0281
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            int r6 = r0.OooO00o
            r7 = 2
            if (r6 == r7) goto L_0x0262
            r7 = 3
            if (r6 == r7) goto L_0x019a
            goto L_0x0281
        L_0x019a:
            int r6 = r0.OooO0O0
            if (r6 != r7) goto L_0x0227
            r3.HISPj7KHQ7 = r10
            r1.HISPj7KHQ7 = r10
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r6 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r7 = r6.SJowARcXwM
            r7.HISPj7KHQ7 = r10
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r6 = r6.OyIbF7L6XB
            r6.HISPj7KHQ7 = r10
            r2.HISPj7KHQ7 = r10
            boolean r0 = r0.OooOoo0()
            if (r0 == 0) goto L_0x01fc
            java.util.ArrayList r0 = r2.OooO0OO
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r6 = r6.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r6.BsUTWEAMAI
            r0.add(r6)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r0 = r0.BsUTWEAMAI
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r0.BsUTWEAMAI
            r6.HISPj7KHQ7 = r10
            java.util.ArrayList r6 = r2.OooO0OO
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r0.SJowARcXwM
            r6.add(r0)
            java.util.ArrayList r0 = r2.OooO0OO
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r6 = r6.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r6 = r6.OyIbF7L6XB
            r0.add(r6)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r0.SJowARcXwM
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r0.OyIbF7L6XB
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            goto L_0x0281
        L_0x01fc:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            boolean r0 = r0.OooOoO()
            if (r0 == 0) goto L_0x021b
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r0 = r0.BsUTWEAMAI
            java.util.ArrayList r0 = r0.OooO0OO
            r0.add(r2)
            java.util.ArrayList r0 = r2.OooO0O0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r6 = r6.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r6.BsUTWEAMAI
            r0.add(r6)
            goto L_0x0281
        L_0x021b:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r0 = r0.BsUTWEAMAI
            java.util.ArrayList r0 = r0.OooO0OO
            r0.add(r2)
            goto L_0x0281
        L_0x0227:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r0 = r0.BsUTWEAMAI
            java.util.ArrayList r6 = r2.OooO0OO
            r6.add(r0)
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r0.SJowARcXwM
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r0.OyIbF7L6XB
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            r2.Wja3o2vx62 = r5
            java.util.ArrayList r0 = r2.OooO0O0
            r0.add(r3)
            java.util.ArrayList r0 = r2.OooO0O0
            r0.add(r1)
            java.util.ArrayList r0 = r3.OooO0OO
            r0.add(r2)
            java.util.ArrayList r0 = r1.OooO0OO
            r0.add(r2)
            goto L_0x0281
        L_0x0262:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r0.OooOo
            if (r0 != 0) goto L_0x0267
            goto L_0x0281
        L_0x0267:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r0 = r0.BsUTWEAMAI
            java.util.ArrayList r6 = r2.OooO0OO
            r6.add(r0)
            java.util.ArrayList r0 = r0.OooO0O0
            r0.add(r2)
            r2.Wja3o2vx62 = r5
            java.util.ArrayList r0 = r2.OooO0O0
            r0.add(r3)
            java.util.ArrayList r0 = r2.OooO0O0
            r0.add(r1)
        L_0x0281:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r6 = r0.OooOo0
            r7 = r6[r4]
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = r7.eyd3OXAZgV
            if (r8 == 0) goto L_0x02d5
            r9 = r6[r5]
            oOOO0O0O.o000O0o0.DxDJysLV5r r9 = r9.eyd3OXAZgV
            if (r9 == 0) goto L_0x02d5
            boolean r0 = r0.OooOoO()
            if (r0 == 0) goto L_0x02b2
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r4]
            int r0 = r0.R7N8DF4OVS()
            r3.R7N8DF4OVS = r0
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r5]
            int r0 = r0.R7N8DF4OVS()
            int r0 = -r0
            r1.R7N8DF4OVS = r0
            goto L_0x0323
        L_0x02b2:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r0 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r0 = r0.OooOo0
            r0 = r0[r4]
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r0)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r1 = r1.OooOo0
            r1 = r1[r5]
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r1 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r1)
            if (r0 == 0) goto L_0x02cb
            r0.Wja3o2vx62(r10)
        L_0x02cb:
            if (r1 == 0) goto L_0x02d0
            r1.Wja3o2vx62(r10)
        L_0x02d0:
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r0 = androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.CENTER
            r10.OooO00o = r0
            goto L_0x0323
        L_0x02d5:
            if (r8 == 0) goto L_0x02ee
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r7)
            if (r0 == 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r6 = r6.OooOo0
            r4 = r6[r4]
            int r4 = r4.R7N8DF4OVS()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r0, r4)
            r10.eyd3OXAZgV(r1, r3, r5, r2)
            goto L_0x0323
        L_0x02ee:
            r4 = r6[r5]
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r4.eyd3OXAZgV
            if (r6 == 0) goto L_0x030d
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.SJowARcXwM(r4)
            if (r0 == 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r10.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r[] r4 = r4.OooOo0
            r4 = r4[r5]
            int r4 = r4.R7N8DF4OVS()
            int r4 = -r4
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r1, r0, r4)
            r0 = -1
            r10.eyd3OXAZgV(r3, r1, r0, r2)
            goto L_0x0323
        L_0x030d:
            boolean r4 = r0 instanceof oOOO0O0O.o000O0o0.OooO0OO
            if (r4 != 0) goto L_0x0323
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.OooOo
            if (r4 == 0) goto L_0x0323
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r4 = r4.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = r4.SJowARcXwM
            int r0 = r0.OooOOOo()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM.Wja3o2vx62(r3, r4, r0)
            r10.eyd3OXAZgV(r1, r3, r5, r2)
        L_0x0323:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI.DxDJysLV5r():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0257, code lost:
        if (r15 != 1) goto L_0x02b2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o000O0oO.R7N8DF4OVS r23) {
        /*
            r22 = this;
            r0 = r22
            int[] r1 = androidx.constraintlayout.core.widgets.analyzer.DxDJysLV5r.HISPj7KHQ7
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType r2 = r0.OooO00o
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 0
            r3 = 3
            if (r1 == r3) goto L_0x0396
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r1 = r0.BsUTWEAMAI
            boolean r4 = r1.OooO00o
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r5 = r0.SJowARcXwM
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r6 = r0.OyIbF7L6XB
            r7 = 1056964608(0x3f000000, float:0.5)
            r8 = 1
            if (r4 != 0) goto L_0x02b2
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r0.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r4 != r9) goto L_0x02b2
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.Wja3o2vx62
            int r9 = r4.OooO00o
            r10 = 2
            if (r9 == r10) goto L_0x029b
            if (r9 == r3) goto L_0x002e
            goto L_0x02b2
        L_0x002e:
            int r9 = r4.OooO0O0
            r10 = -1
            if (r9 == 0) goto L_0x0067
            if (r9 != r3) goto L_0x0036
            goto L_0x0067
        L_0x0036:
            int r3 = r4.OooOoo0
            if (r3 == r10) goto L_0x0058
            if (r3 == 0) goto L_0x004d
            if (r3 == r8) goto L_0x0040
            r3 = r2
            goto L_0x0062
        L_0x0040:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            int r3 = r3.cWbN6pumKk
            float r3 = (float) r3
            float r4 = r4.OooOoOO
        L_0x0049:
            float r3 = r3 * r4
        L_0x004a:
            float r3 = r3 + r7
            int r3 = (int) r3
            goto L_0x0062
        L_0x004d:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            int r3 = r3.cWbN6pumKk
            float r3 = (float) r3
            float r4 = r4.OooOoOO
            float r3 = r3 / r4
            goto L_0x004a
        L_0x0058:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            int r3 = r3.cWbN6pumKk
            float r3 = (float) r3
            float r4 = r4.OooOoOO
            goto L_0x0049
        L_0x0062:
            r1.DxDJysLV5r(r3)
            goto L_0x02b2
        L_0x0067:
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r9 = r3.SJowARcXwM
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = r3.OyIbF7L6XB
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r4.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r11.eyd3OXAZgV
            if (r11 == 0) goto L_0x0075
            r11 = r8
            goto L_0x0076
        L_0x0075:
            r11 = r2
        L_0x0076:
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r4.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r12.eyd3OXAZgV
            if (r12 == 0) goto L_0x007e
            r12 = r8
            goto L_0x007f
        L_0x007e:
            r12 = r2
        L_0x007f:
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r4.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r13.eyd3OXAZgV
            if (r13 == 0) goto L_0x0087
            r13 = r8
            goto L_0x0088
        L_0x0087:
            r13 = r2
        L_0x0088:
            oOOO0O0O.o000O0o0.DxDJysLV5r r14 = r4.OooOOOo
            oOOO0O0O.o000O0o0.DxDJysLV5r r14 = r14.eyd3OXAZgV
            if (r14 == 0) goto L_0x0090
            r14 = r8
            goto L_0x0091
        L_0x0090:
            r14 = r2
        L_0x0091:
            int r15 = r4.OooOoo0
            if (r11 == 0) goto L_0x01b6
            if (r12 == 0) goto L_0x01b6
            if (r13 == 0) goto L_0x01b6
            if (r14 == 0) goto L_0x01b6
            float r4 = r4.OooOoOO
            boolean r10 = r9.OooO00o
            if (r10 == 0) goto L_0x00f6
            boolean r10 = r3.OooO00o
            if (r10 == 0) goto L_0x00f6
            boolean r7 = r5.eyd3OXAZgV
            if (r7 == 0) goto L_0x00f5
            boolean r7 = r6.eyd3OXAZgV
            if (r7 != 0) goto L_0x00ae
            goto L_0x00f5
        L_0x00ae:
            java.util.ArrayList r7 = r5.OooO0OO
            java.lang.Object r7 = r7.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r7 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r7
            int r7 = r7.cWbN6pumKk
            int r5 = r5.R7N8DF4OVS
            int r16 = r7 + r5
            java.util.ArrayList r5 = r6.OooO0OO
            java.lang.Object r5 = r5.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r5 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r5
            int r5 = r5.cWbN6pumKk
            int r6 = r6.R7N8DF4OVS
            int r17 = r5 - r6
            int r5 = r9.cWbN6pumKk
            int r6 = r9.R7N8DF4OVS
            int r18 = r5 + r6
            int r5 = r3.cWbN6pumKk
            int r3 = r3.R7N8DF4OVS
            int r19 = r5 - r3
            int[] r3 = sTempDimensions
            r10 = r15
            r15 = r3
            r20 = r4
            r21 = r10
            OooO0Oo(r15, r16, r17, r18, r19, r20, r21)
            int[] r3 = sTempDimensions
            r2 = r3[r2]
            r1.DxDJysLV5r(r2)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r1 = r1.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r1 = r1.BsUTWEAMAI
            int[] r2 = sTempDimensions
            r2 = r2[r8]
            r1.DxDJysLV5r(r2)
        L_0x00f5:
            return
        L_0x00f6:
            r10 = r15
            boolean r11 = r5.OooO00o
            java.util.ArrayList r12 = r9.OooO0OO
            if (r11 == 0) goto L_0x014f
            boolean r11 = r6.OooO00o
            if (r11 == 0) goto L_0x014f
            boolean r11 = r9.eyd3OXAZgV
            if (r11 == 0) goto L_0x014e
            boolean r11 = r3.eyd3OXAZgV
            if (r11 != 0) goto L_0x010a
            goto L_0x014e
        L_0x010a:
            int r11 = r5.cWbN6pumKk
            int r13 = r5.R7N8DF4OVS
            int r16 = r11 + r13
            int r11 = r6.cWbN6pumKk
            int r13 = r6.R7N8DF4OVS
            int r17 = r11 - r13
            java.lang.Object r11 = r12.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r11 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r11
            int r11 = r11.cWbN6pumKk
            int r13 = r9.R7N8DF4OVS
            int r18 = r11 + r13
            java.util.ArrayList r11 = r3.OooO0OO
            java.lang.Object r11 = r11.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r11 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r11
            int r11 = r11.cWbN6pumKk
            int r13 = r3.R7N8DF4OVS
            int r19 = r11 - r13
            int[] r15 = sTempDimensions
            r20 = r4
            r21 = r10
            OooO0Oo(r15, r16, r17, r18, r19, r20, r21)
            int[] r11 = sTempDimensions
            r11 = r11[r2]
            r1.DxDJysLV5r(r11)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r11 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r11 = r11.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r11 = r11.BsUTWEAMAI
            int[] r13 = sTempDimensions
            r13 = r13[r8]
            r11.DxDJysLV5r(r13)
            goto L_0x014f
        L_0x014e:
            return
        L_0x014f:
            boolean r11 = r5.eyd3OXAZgV
            if (r11 == 0) goto L_0x01b5
            boolean r11 = r6.eyd3OXAZgV
            if (r11 == 0) goto L_0x01b5
            boolean r11 = r9.eyd3OXAZgV
            if (r11 == 0) goto L_0x01b5
            boolean r11 = r3.eyd3OXAZgV
            if (r11 != 0) goto L_0x0160
            goto L_0x01b5
        L_0x0160:
            java.util.ArrayList r11 = r5.OooO0OO
            java.lang.Object r11 = r11.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r11 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r11
            int r11 = r11.cWbN6pumKk
            int r13 = r5.R7N8DF4OVS
            int r16 = r11 + r13
            java.util.ArrayList r11 = r6.OooO0OO
            java.lang.Object r11 = r11.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r11 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r11
            int r11 = r11.cWbN6pumKk
            int r13 = r6.R7N8DF4OVS
            int r17 = r11 - r13
            java.lang.Object r11 = r12.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r11 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r11
            int r11 = r11.cWbN6pumKk
            int r9 = r9.R7N8DF4OVS
            int r18 = r11 + r9
            java.util.ArrayList r9 = r3.OooO0OO
            java.lang.Object r9 = r9.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r9 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r9
            int r9 = r9.cWbN6pumKk
            int r3 = r3.R7N8DF4OVS
            int r19 = r9 - r3
            int[] r15 = sTempDimensions
            r20 = r4
            r21 = r10
            OooO0Oo(r15, r16, r17, r18, r19, r20, r21)
            int[] r3 = sTempDimensions
            r3 = r3[r2]
            r1.DxDJysLV5r(r3)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r3.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            int[] r4 = sTempDimensions
            r4 = r4[r8]
            r3.DxDJysLV5r(r4)
            goto L_0x02b2
        L_0x01b5:
            return
        L_0x01b6:
            if (r11 == 0) goto L_0x022a
            if (r13 == 0) goto L_0x022a
            boolean r3 = r5.eyd3OXAZgV
            if (r3 == 0) goto L_0x0229
            boolean r3 = r6.eyd3OXAZgV
            if (r3 != 0) goto L_0x01c3
            goto L_0x0229
        L_0x01c3:
            float r3 = r4.OooOoOO
            java.util.ArrayList r4 = r5.OooO0OO
            java.lang.Object r4 = r4.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r4
            int r4 = r4.cWbN6pumKk
            int r9 = r5.R7N8DF4OVS
            int r4 = r4 + r9
            java.util.ArrayList r9 = r6.OooO0OO
            java.lang.Object r9 = r9.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r9 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r9
            int r9 = r9.cWbN6pumKk
            int r11 = r6.R7N8DF4OVS
            int r9 = r9 - r11
            if (r15 == r10) goto L_0x0208
            if (r15 == 0) goto L_0x0208
            if (r15 == r8) goto L_0x01e7
            goto L_0x02b2
        L_0x01e7:
            int r9 = r9 - r4
            int r4 = r0.cWbN6pumKk(r9, r2)
            float r9 = (float) r4
            float r9 = r9 / r3
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.cWbN6pumKk(r9, r8)
            if (r9 == r10) goto L_0x01fa
            float r4 = (float) r10
            float r4 = r4 * r3
            float r4 = r4 + r7
            int r4 = (int) r4
        L_0x01fa:
            r1.DxDJysLV5r(r4)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r3.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            r3.DxDJysLV5r(r10)
            goto L_0x02b2
        L_0x0208:
            int r9 = r9 - r4
            int r4 = r0.cWbN6pumKk(r9, r2)
            float r9 = (float) r4
            float r9 = r9 * r3
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.cWbN6pumKk(r9, r8)
            if (r9 == r10) goto L_0x021b
            float r4 = (float) r10
            float r4 = r4 / r3
            float r4 = r4 + r7
            int r4 = (int) r4
        L_0x021b:
            r1.DxDJysLV5r(r4)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = r3.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            r3.DxDJysLV5r(r10)
            goto L_0x02b2
        L_0x0229:
            return
        L_0x022a:
            if (r12 == 0) goto L_0x02b2
            if (r14 == 0) goto L_0x02b2
            boolean r11 = r9.eyd3OXAZgV
            if (r11 == 0) goto L_0x029a
            boolean r11 = r3.eyd3OXAZgV
            if (r11 != 0) goto L_0x0237
            goto L_0x029a
        L_0x0237:
            float r4 = r4.OooOoOO
            java.util.ArrayList r11 = r9.OooO0OO
            java.lang.Object r11 = r11.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r11 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r11
            int r11 = r11.cWbN6pumKk
            int r9 = r9.R7N8DF4OVS
            int r11 = r11 + r9
            java.util.ArrayList r9 = r3.OooO0OO
            java.lang.Object r9 = r9.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r9 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r9
            int r9 = r9.cWbN6pumKk
            int r3 = r3.R7N8DF4OVS
            int r9 = r9 - r3
            if (r15 == r10) goto L_0x027a
            if (r15 == 0) goto L_0x025a
            if (r15 == r8) goto L_0x027a
            goto L_0x02b2
        L_0x025a:
            int r9 = r9 - r11
            int r3 = r0.cWbN6pumKk(r9, r8)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.cWbN6pumKk(r9, r2)
            if (r9 == r10) goto L_0x026d
            float r3 = (float) r10
            float r3 = r3 / r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x026d:
            r1.DxDJysLV5r(r10)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r4 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r4 = r4.BsUTWEAMAI
            r4.DxDJysLV5r(r3)
            goto L_0x02b2
        L_0x027a:
            int r9 = r9 - r11
            int r3 = r0.cWbN6pumKk(r9, r8)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.cWbN6pumKk(r9, r2)
            if (r9 == r10) goto L_0x028d
            float r3 = (float) r10
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x028d:
            r1.DxDJysLV5r(r10)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.Wja3o2vx62
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r4 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r4 = r4.BsUTWEAMAI
            r4.DxDJysLV5r(r3)
            goto L_0x02b2
        L_0x029a:
            return
        L_0x029b:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r4.OooOo
            if (r3 == 0) goto L_0x02b2
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r3 = r3.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r3 = r3.BsUTWEAMAI
            boolean r9 = r3.OooO00o
            if (r9 == 0) goto L_0x02b2
            float r4 = r4.OooO0o
            int r3 = r3.cWbN6pumKk
            float r3 = (float) r3
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
            r1.DxDJysLV5r(r3)
        L_0x02b2:
            boolean r3 = r5.eyd3OXAZgV
            if (r3 == 0) goto L_0x0395
            boolean r3 = r6.eyd3OXAZgV
            if (r3 != 0) goto L_0x02bc
            goto L_0x0395
        L_0x02bc:
            boolean r3 = r5.OooO00o
            if (r3 == 0) goto L_0x02c9
            boolean r3 = r6.OooO00o
            if (r3 == 0) goto L_0x02c9
            boolean r3 = r1.OooO00o
            if (r3 == 0) goto L_0x02c9
            return
        L_0x02c9:
            boolean r3 = r1.OooO00o
            if (r3 != 0) goto L_0x0305
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r0.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r4) goto L_0x0305
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r0.Wja3o2vx62
            int r4 = r3.OooO00o
            if (r4 != 0) goto L_0x0305
            boolean r3 = r3.OooOoO()
            if (r3 != 0) goto L_0x0305
            java.util.ArrayList r3 = r5.OooO0OO
            java.lang.Object r3 = r3.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r3
            java.util.ArrayList r4 = r6.OooO0OO
            java.lang.Object r2 = r4.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r2 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r2
            int r3 = r3.cWbN6pumKk
            int r4 = r5.R7N8DF4OVS
            int r3 = r3 + r4
            int r2 = r2.cWbN6pumKk
            int r4 = r6.R7N8DF4OVS
            int r2 = r2 + r4
            int r4 = r2 - r3
            r5.DxDJysLV5r(r3)
            r6.DxDJysLV5r(r2)
            r1.DxDJysLV5r(r4)
            return
        L_0x0305:
            boolean r3 = r1.OooO00o
            if (r3 != 0) goto L_0x0357
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r0.DxDJysLV5r
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r4) goto L_0x0357
            int r3 = r0.HISPj7KHQ7
            if (r3 != r8) goto L_0x0357
            java.util.ArrayList r3 = r5.OooO0OO
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0357
            java.util.ArrayList r3 = r6.OooO0OO
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0357
            java.util.ArrayList r3 = r5.OooO0OO
            java.lang.Object r3 = r3.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r3
            java.util.ArrayList r4 = r6.OooO0OO
            java.lang.Object r4 = r4.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r4
            int r3 = r3.cWbN6pumKk
            int r8 = r5.R7N8DF4OVS
            int r3 = r3 + r8
            int r4 = r4.cWbN6pumKk
            int r8 = r6.R7N8DF4OVS
            int r4 = r4 + r8
            int r4 = r4 - r3
            int r3 = r1.OooO0Oo
            int r3 = java.lang.Math.min(r4, r3)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r0.Wja3o2vx62
            int r8 = r4.OooO0o0
            int r4 = r4.OooO0Oo
            int r3 = java.lang.Math.max(r4, r3)
            if (r8 <= 0) goto L_0x0354
            int r3 = java.lang.Math.min(r8, r3)
        L_0x0354:
            r1.DxDJysLV5r(r3)
        L_0x0357:
            boolean r3 = r1.OooO00o
            if (r3 != 0) goto L_0x035c
            return
        L_0x035c:
            java.util.ArrayList r3 = r5.OooO0OO
            java.lang.Object r3 = r3.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r3
            java.util.ArrayList r4 = r6.OooO0OO
            java.lang.Object r2 = r4.get(r2)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r2 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r2
            int r4 = r3.cWbN6pumKk
            int r8 = r5.R7N8DF4OVS
            int r8 = r8 + r4
            int r9 = r2.cWbN6pumKk
            int r10 = r6.R7N8DF4OVS
            int r10 = r10 + r9
            oOOO0O0O.o000O0o0.R7N8DF4OVS r11 = r0.Wja3o2vx62
            float r11 = r11.Oooo00o
            if (r3 != r2) goto L_0x037e
            r11 = r7
            goto L_0x0380
        L_0x037e:
            r4 = r8
            r9 = r10
        L_0x0380:
            int r9 = r9 - r4
            int r2 = r1.cWbN6pumKk
            int r9 = r9 - r2
            float r2 = (float) r4
            float r2 = r2 + r7
            float r3 = (float) r9
            float r3 = r3 * r11
            float r3 = r3 + r2
            int r2 = (int) r3
            r5.DxDJysLV5r(r2)
            int r2 = r5.cWbN6pumKk
            int r1 = r1.cWbN6pumKk
            int r2 = r2 + r1
            r6.DxDJysLV5r(r2)
        L_0x0395:
            return
        L_0x0396:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r1 = r0.Wja3o2vx62
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r1.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r1 = r1.OooOOOO
            r0.OooO0OO(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI.HISPj7KHQ7(oOOO0O0O.o000O0oO.R7N8DF4OVS):void");
    }

    public final boolean OooO0O0() {
        return this.DxDJysLV5r != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.Wja3o2vx62.OooO00o == 0;
    }

    public final void OooO0o0() {
        this.cWbN6pumKk = false;
        HISPj7KHQ7 hISPj7KHQ7 = this.SJowARcXwM;
        hISPj7KHQ7.eyd3OXAZgV();
        hISPj7KHQ7.OooO00o = false;
        HISPj7KHQ7 hISPj7KHQ72 = this.OyIbF7L6XB;
        hISPj7KHQ72.eyd3OXAZgV();
        hISPj7KHQ72.OooO00o = false;
        this.BsUTWEAMAI.OooO00o = false;
    }

    public final void R7N8DF4OVS() {
        this.eyd3OXAZgV = null;
        this.SJowARcXwM.eyd3OXAZgV();
        this.OyIbF7L6XB.eyd3OXAZgV();
        this.BsUTWEAMAI.eyd3OXAZgV();
        this.cWbN6pumKk = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.Wja3o2vx62.OooO0O0();
    }
}
