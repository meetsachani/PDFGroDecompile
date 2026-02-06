package oOOO0O0O.o000O0oO;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;
import oOOO0O0O.o000O0o0.cWbN6pumKk;

public final class DxDJysLV5r {
    private static final boolean DEBUG = false;
    private static final boolean DO_NOT_USE = false;
    private static final int MODE_SHIFT = 30;
    private cWbN6pumKk mConstraintWidgetContainer;
    private Wja3o2vx62 mMeasure = new Object();
    private final ArrayList<R7N8DF4OVS> mVariableDimensionsWidgets = new ArrayList<>();

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    public DxDJysLV5r(cWbN6pumKk cwbn6pumkk) {
        this.mConstraintWidgetContainer = cwbn6pumkk;
    }

    public final void DxDJysLV5r(cWbN6pumKk cwbn6pumkk) {
        this.mVariableDimensionsWidgets.clear();
        int size = cwbn6pumkk.OoooO00.size();
        for (int i = 0; i < size; i++) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) cwbn6pumkk.OoooO00.get(i);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                this.mVariableDimensionsWidgets.add(r7n8df4ovs);
            }
        }
        cwbn6pumkk.OoooO0O.OyIbF7L6XB();
    }

    public final boolean HISPj7KHQ7(int i, R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv) {
        Wja3o2vx62 wja3o2vx62 = this.mMeasure;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
        wja3o2vx62.HISPj7KHQ7 = constraintWidget$DimensionBehaviourArr[0];
        wja3o2vx62.Wja3o2vx62 = constraintWidget$DimensionBehaviourArr[1];
        wja3o2vx62.eyd3OXAZgV = r7n8df4ovs.OooOOOO();
        this.mMeasure.DxDJysLV5r = r7n8df4ovs.OooO0Oo();
        Wja3o2vx62 wja3o2vx622 = this.mMeasure;
        wja3o2vx622.OyIbF7L6XB = false;
        wja3o2vx622.OooO00o = i;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = wja3o2vx622.HISPj7KHQ7;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z2 = wja3o2vx622.Wja3o2vx62 == constraintWidget$DimensionBehaviour2;
        boolean z3 = z && r7n8df4ovs.OooOoOO > 0.0f;
        boolean z4 = z2 && r7n8df4ovs.OooOoOO > 0.0f;
        int[] iArr = r7n8df4ovs.OooO0OO;
        if (z3 && iArr[0] == 4) {
            wja3o2vx622.HISPj7KHQ7 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (z4 && iArr[1] == 4) {
            wja3o2vx622.Wja3o2vx62 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ((oOOO0O0O.o000O.cWbN6pumKk) eyd3oxazgv).Wja3o2vx62(r7n8df4ovs, wja3o2vx622);
        r7n8df4ovs.Oooooo0(this.mMeasure.BsUTWEAMAI);
        r7n8df4ovs.OoooOOO(this.mMeasure.R7N8DF4OVS);
        r7n8df4ovs.o000oOoO(this.mMeasure.SJowARcXwM);
        r7n8df4ovs.Oooo(this.mMeasure.cWbN6pumKk);
        Wja3o2vx62 wja3o2vx623 = this.mMeasure;
        wja3o2vx623.OooO00o = 0;
        return wja3o2vx623.OyIbF7L6XB;
    }

    public final void Wja3o2vx62(cWbN6pumKk cwbn6pumkk, int i, int i2, int i3) {
        cwbn6pumkk.getClass();
        int i4 = cwbn6pumkk.Oooo000;
        int i5 = cwbn6pumkk.Oooo00O;
        cwbn6pumkk.Oooo000 = 0;
        cwbn6pumkk.Oooo00O = 0;
        cwbn6pumkk.Oooooo0(i2);
        cwbn6pumkk.OoooOOO(i3);
        if (i4 < 0) {
            cwbn6pumkk.Oooo000 = 0;
        } else {
            cwbn6pumkk.Oooo000 = i4;
        }
        if (i5 < 0) {
            cwbn6pumkk.Oooo00O = 0;
        } else {
            cwbn6pumkk.Oooo00O = i5;
        }
        this.mConstraintWidgetContainer.o0OO00O(i);
        this.mConstraintWidgetContainer.o0ooOO0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:130:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x01b5 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o000O0o0.cWbN6pumKk r18, int r19, int r20, int r21, int r22, int r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r22
            oOOO0O0O.o000O0oO.eyd3OXAZgV r5 = r1.OoooO
            java.util.ArrayList r6 = r1.OoooO00
            int r6 = r6.size()
            int r7 = r18.OooOOOO()
            int r8 = r18.OooO0Oo()
            r9 = 128(0x80, float:1.794E-43)
            boolean r9 = oOOO0O0O.o000O0o0.C1408OooO0Oo.Wja3o2vx62(r2, r9)
            r10 = 0
            r11 = 1
            r12 = 64
            if (r9 != 0) goto L_0x002f
            boolean r2 = oOOO0O0O.o000O0o0.C1408OooO0Oo.Wja3o2vx62(r2, r12)
            if (r2 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r2 = r10
            goto L_0x0030
        L_0x002f:
            r2 = r11
        L_0x0030:
            if (r2 == 0) goto L_0x0088
            r14 = r10
        L_0x0033:
            if (r14 >= r6) goto L_0x0088
            java.util.ArrayList r15 = r1.OoooO00
            java.lang.Object r15 = r15.get(r14)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r15 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r15
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r12 = r15.OooOo0o
            r13 = r12[r10]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r13 != r10) goto L_0x0047
            r13 = r11
            goto L_0x0048
        L_0x0047:
            r13 = 0
        L_0x0048:
            r12 = r12[r11]
            if (r12 != r10) goto L_0x004e
            r10 = r11
            goto L_0x004f
        L_0x004e:
            r10 = 0
        L_0x004f:
            if (r13 == 0) goto L_0x005c
            if (r10 == 0) goto L_0x005c
            float r10 = r15.OooOoOO
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 <= 0) goto L_0x005c
            r10 = r11
            goto L_0x005d
        L_0x005c:
            r10 = 0
        L_0x005d:
            boolean r12 = r15.OooOoO()
            if (r12 == 0) goto L_0x0067
            if (r10 == 0) goto L_0x0067
        L_0x0065:
            r2 = 0
            goto L_0x0088
        L_0x0067:
            boolean r12 = r15.OooOoo0()
            if (r12 == 0) goto L_0x0070
            if (r10 == 0) goto L_0x0070
            goto L_0x0065
        L_0x0070:
            boolean r10 = r15 instanceof oOOO0O0O.o000O0o0.C1409OooO0o0
            if (r10 == 0) goto L_0x0075
            goto L_0x0065
        L_0x0075:
            boolean r10 = r15.OooOoO()
            if (r10 != 0) goto L_0x0065
            boolean r10 = r15.OooOoo0()
            if (r10 == 0) goto L_0x0082
            goto L_0x0065
        L_0x0082:
            int r14 = r14 + 1
            r10 = 0
            r12 = 64
            goto L_0x0033
        L_0x0088:
            r10 = 1073741824(0x40000000, float:2.0)
            if (r3 != r10) goto L_0x008e
            if (r4 == r10) goto L_0x0090
        L_0x008e:
            if (r9 == 0) goto L_0x0092
        L_0x0090:
            r12 = r11
            goto L_0x0093
        L_0x0092:
            r12 = 0
        L_0x0093:
            r2 = r2 & r12
            r12 = 2
            if (r2 == 0) goto L_0x0100
            int r13 = r18.OooO0oo()
            r14 = r21
            int r13 = java.lang.Math.min(r13, r14)
            int r14 = r18.OooO0oO()
            r15 = r23
            int r14 = java.lang.Math.min(r14, r15)
            if (r3 != r10) goto L_0x00bb
            int r15 = r18.OooOOOO()
            if (r15 == r13) goto L_0x00bb
            r1.Oooooo0(r13)
            oOOO0O0O.o000O0oO.cWbN6pumKk r13 = r1.OoooO0O
            r13.OyIbF7L6XB()
        L_0x00bb:
            if (r4 != r10) goto L_0x00cb
            int r13 = r18.OooO0Oo()
            if (r13 == r14) goto L_0x00cb
            r1.OoooOOO(r14)
            oOOO0O0O.o000O0oO.cWbN6pumKk r13 = r1.OoooO0O
            r13.OyIbF7L6XB()
        L_0x00cb:
            oOOO0O0O.o000O0oO.cWbN6pumKk r13 = r1.OoooO0O
            if (r3 != r10) goto L_0x00d7
            if (r4 != r10) goto L_0x00d7
            boolean r9 = r13.BsUTWEAMAI(r9)
            r14 = r12
            goto L_0x00f0
        L_0x00d7:
            r13.R7N8DF4OVS()
            if (r3 != r10) goto L_0x00e3
            r14 = 0
            boolean r15 = r13.cWbN6pumKk(r14, r9)
            r14 = r11
            goto L_0x00e5
        L_0x00e3:
            r15 = r11
            r14 = 0
        L_0x00e5:
            if (r4 != r10) goto L_0x00ef
            boolean r9 = r13.cWbN6pumKk(r11, r9)
            r9 = r9 & r15
            int r14 = r14 + 1
            goto L_0x00f0
        L_0x00ef:
            r9 = r15
        L_0x00f0:
            if (r9 == 0) goto L_0x0102
            if (r3 != r10) goto L_0x00f6
            r3 = r11
            goto L_0x00f7
        L_0x00f6:
            r3 = 0
        L_0x00f7:
            if (r4 != r10) goto L_0x00fb
            r4 = r11
            goto L_0x00fc
        L_0x00fb:
            r4 = 0
        L_0x00fc:
            r1.OoooooO(r3, r4)
            goto L_0x0102
        L_0x0100:
            r9 = 0
            r14 = 0
        L_0x0102:
            if (r9 == 0) goto L_0x0106
            if (r14 == r12) goto L_0x03a8
        L_0x0106:
            int r3 = r18.o00ooo()
            if (r6 <= 0) goto L_0x01ed
            java.util.ArrayList r4 = r1.OoooO00
            int r4 = r4.size()
            r9 = 64
            boolean r9 = r1.o0ooOoO(r9)
            oOOO0O0O.o000O0oO.eyd3OXAZgV r10 = r1.OoooO
            r14 = 0
        L_0x011b:
            if (r14 >= r4) goto L_0x01bf
            java.util.ArrayList r13 = r1.OoooO00
            java.lang.Object r13 = r13.get(r14)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r13 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r13
            boolean r15 = r13 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r15 == 0) goto L_0x0130
        L_0x0129:
            r20 = r4
            r21 = r9
            r11 = 0
            goto L_0x01b5
        L_0x0130:
            boolean r15 = r13 instanceof oOOO0O0O.o000O0o0.C1407HISPj7KHQ7
            if (r15 == 0) goto L_0x0135
            goto L_0x0129
        L_0x0135:
            boolean r15 = r13.OooOoo()
            if (r15 == 0) goto L_0x013c
            goto L_0x0129
        L_0x013c:
            if (r9 == 0) goto L_0x0153
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r15 = r13.DxDJysLV5r
            if (r15 == 0) goto L_0x0153
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r12 = r13.BsUTWEAMAI
            if (r12 == 0) goto L_0x0153
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r15 = r15.BsUTWEAMAI
            boolean r15 = r15.OooO00o
            if (r15 == 0) goto L_0x0153
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r12 = r12.BsUTWEAMAI
            boolean r12 = r12.OooO00o
            if (r12 == 0) goto L_0x0153
            goto L_0x0129
        L_0x0153:
            r12 = 0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = r13.OooO0OO(r12)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = r13.OooO0OO(r11)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            r20 = r4
            if (r15 != r11) goto L_0x0171
            int r4 = r13.OooO00o
            r21 = r9
            r9 = 1
            if (r4 == r9) goto L_0x0174
            if (r12 != r11) goto L_0x0174
            int r4 = r13.OooO0O0
            if (r4 == r9) goto L_0x0174
            r4 = r9
            goto L_0x0175
        L_0x0171:
            r21 = r9
            r9 = 1
        L_0x0174:
            r4 = 0
        L_0x0175:
            if (r4 != 0) goto L_0x01a4
            boolean r16 = r1.o0ooOoO(r9)
            if (r16 == 0) goto L_0x01a4
            boolean r9 = r13 instanceof oOOO0O0O.o000O0o0.C1409OooO0o0
            if (r9 != 0) goto L_0x01a4
            if (r15 != r11) goto L_0x0190
            int r9 = r13.OooO00o
            if (r9 != 0) goto L_0x0190
            if (r12 == r11) goto L_0x0190
            boolean r9 = r13.OooOoO()
            if (r9 != 0) goto L_0x0190
            r4 = 1
        L_0x0190:
            if (r12 != r11) goto L_0x019f
            int r9 = r13.OooO0O0
            if (r9 != 0) goto L_0x019f
            if (r15 == r11) goto L_0x019f
            boolean r9 = r13.OooOoO()
            if (r9 != 0) goto L_0x019f
            r4 = 1
        L_0x019f:
            if (r15 == r11) goto L_0x01a6
            if (r12 != r11) goto L_0x01a4
            goto L_0x01a6
        L_0x01a4:
            r11 = 0
            goto L_0x01ae
        L_0x01a6:
            float r9 = r13.OooOoOO
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 <= 0) goto L_0x01ae
            r4 = 1
        L_0x01ae:
            if (r4 == 0) goto L_0x01b1
            goto L_0x01b5
        L_0x01b1:
            r4 = 0
            r0.HISPj7KHQ7(r4, r13, r10)
        L_0x01b5:
            int r14 = r14 + 1
            r4 = r20
            r9 = r21
            r11 = 1
            r12 = 2
            goto L_0x011b
        L_0x01bf:
            oOOO0O0O.o000O.cWbN6pumKk r10 = (oOOO0O0O.o000O.cWbN6pumKk) r10
            androidx.constraintlayout.widget.ConstraintLayout r4 = r10.HISPj7KHQ7
            int r9 = r4.getChildCount()
            r14 = 0
        L_0x01c8:
            if (r14 >= r9) goto L_0x01d0
            r4.getChildAt(r14)
            int r14 = r14 + 1
            goto L_0x01c8
        L_0x01d0:
            java.util.ArrayList r9 = r4.mConstraintHelpers
            int r9 = r9.size()
            if (r9 <= 0) goto L_0x01ed
            r14 = 0
        L_0x01db:
            if (r14 >= r9) goto L_0x01ed
            java.util.ArrayList r10 = r4.mConstraintHelpers
            java.lang.Object r10 = r10.get(r14)
            oOOO0O0O.o000O.eyd3OXAZgV r10 = (oOOO0O0O.o000O.eyd3OXAZgV) r10
            r10.getClass()
            int r14 = r14 + 1
            goto L_0x01db
        L_0x01ed:
            r17.DxDJysLV5r(r18)
            java.util.ArrayList<oOOO0O0O.o000O0o0.R7N8DF4OVS> r4 = r0.mVariableDimensionsWidgets
            int r4 = r4.size()
            r14 = 0
            if (r6 <= 0) goto L_0x01fc
            r0.Wja3o2vx62(r1, r14, r7, r8)
        L_0x01fc:
            if (r4 <= 0) goto L_0x03a4
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r6 = r1.OooOo0o
            r9 = r6[r14]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r9 != r10) goto L_0x0209
            r9 = 1
        L_0x0207:
            r11 = 1
            goto L_0x020b
        L_0x0209:
            r9 = r14
            goto L_0x0207
        L_0x020b:
            r6 = r6[r11]
            if (r6 != r10) goto L_0x0211
            r6 = 1
            goto L_0x0212
        L_0x0211:
            r6 = r14
        L_0x0212:
            int r10 = r18.OooOOOO()
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r0.mConstraintWidgetContainer
            int r11 = r11.Oooo000
            int r10 = java.lang.Math.max(r10, r11)
            int r11 = r18.OooO0Oo()
            oOOO0O0O.o000O0o0.cWbN6pumKk r12 = r0.mConstraintWidgetContainer
            int r12 = r12.Oooo00O
            int r11 = java.lang.Math.max(r11, r12)
            r12 = r14
            r13 = r12
        L_0x022c:
            if (r12 >= r4) goto L_0x02be
            java.util.ArrayList<oOOO0O0O.o000O0o0.R7N8DF4OVS> r15 = r0.mVariableDimensionsWidgets
            java.lang.Object r15 = r15.get(r12)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r15 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r15
            boolean r14 = r15 instanceof oOOO0O0O.o000O0o0.C1409OooO0o0
            if (r14 != 0) goto L_0x023e
            r19 = r3
            goto L_0x02b5
        L_0x023e:
            int r14 = r15.OooOOOO()
            r19 = r3
            int r3 = r15.OooO0Oo()
            r1 = 1
            boolean r16 = r0.HISPj7KHQ7(r1, r15, r5)
            r1 = r13 | r16
            int r13 = r15.OooOOOO()
            r20 = r1
            int r1 = r15.OooO0Oo()
            if (r13 == r14) goto L_0x0282
            r15.Oooooo0(r13)
            if (r9 == 0) goto L_0x027f
            int r13 = r15.OooOOOo()
            int r14 = r15.OooOoO0
            int r13 = r13 + r14
            if (r13 <= r10) goto L_0x027f
            int r13 = r15.OooOOOo()
            int r14 = r15.OooOoO0
            int r13 = r13 + r14
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r14 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            oOOO0O0O.o000O0o0.DxDJysLV5r r14 = r15.OyIbF7L6XB(r14)
            int r14 = r14.R7N8DF4OVS()
            int r14 = r14 + r13
            int r10 = java.lang.Math.max(r10, r14)
        L_0x027f:
            r13 = r10
            r10 = 1
            goto L_0x0285
        L_0x0282:
            r13 = r10
            r10 = r20
        L_0x0285:
            if (r1 == r3) goto L_0x02ac
            r15.OoooOOO(r1)
            if (r6 == 0) goto L_0x02ab
            int r1 = r15.OooOOo0()
            int r3 = r15.OooOoO
            int r1 = r1 + r3
            if (r1 <= r11) goto L_0x02ab
            int r1 = r15.OooOOo0()
            int r3 = r15.OooOoO
            int r1 = r1 + r3
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r15.OyIbF7L6XB(r3)
            int r3 = r3.R7N8DF4OVS()
            int r3 = r3 + r1
            int r11 = java.lang.Math.max(r11, r3)
        L_0x02ab:
            r10 = 1
        L_0x02ac:
            oOOO0O0O.o000O0o0.OooO0o0 r15 = (oOOO0O0O.o000O0o0.C1409OooO0o0) r15
            boolean r1 = r15.o0ooOOo()
            r1 = r1 | r10
            r10 = r13
            r13 = r1
        L_0x02b5:
            int r12 = r12 + 1
            r1 = r18
            r3 = r19
            r14 = 0
            goto L_0x022c
        L_0x02be:
            r19 = r3
            r1 = 2
            r14 = 0
        L_0x02c2:
            if (r14 >= r1) goto L_0x039f
            r3 = 0
        L_0x02c5:
            if (r3 >= r4) goto L_0x038a
            java.util.ArrayList<oOOO0O0O.o000O0o0.R7N8DF4OVS> r12 = r0.mVariableDimensionsWidgets
            java.lang.Object r12 = r12.get(r3)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r12 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r12
            boolean r15 = r12 instanceof oOOO0O0O.o000O0o0.OooO0OO
            if (r15 == 0) goto L_0x02d7
            boolean r15 = r12 instanceof oOOO0O0O.o000O0o0.C1409OooO0o0
            if (r15 == 0) goto L_0x02fc
        L_0x02d7:
            boolean r15 = r12 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r15 == 0) goto L_0x02dc
            goto L_0x02fc
        L_0x02dc:
            int r15 = r12.OooOOO()
            r1 = 8
            if (r15 != r1) goto L_0x02e5
            goto L_0x02fc
        L_0x02e5:
            if (r2 == 0) goto L_0x02f8
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r1 = r12.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r1 = r1.BsUTWEAMAI
            boolean r1 = r1.OooO00o
            if (r1 == 0) goto L_0x02f8
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r1 = r12.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r1 = r1.BsUTWEAMAI
            boolean r1 = r1.OooO00o
            if (r1 == 0) goto L_0x02f8
            goto L_0x02fc
        L_0x02f8:
            boolean r1 = r12 instanceof oOOO0O0O.o000O0o0.C1409OooO0o0
            if (r1 == 0) goto L_0x0302
        L_0x02fc:
            r16 = r2
            r20 = r4
            goto L_0x0381
        L_0x0302:
            int r1 = r12.OooOOOO()
            int r15 = r12.OooO0Oo()
            r16 = r2
            int r2 = r12.OooOooo
            r20 = r4
            r4 = 1
            if (r14 != r4) goto L_0x0314
            r4 = 2
        L_0x0314:
            boolean r4 = r0.HISPj7KHQ7(r4, r12, r5)
            r4 = r4 | r13
            int r13 = r12.OooOOOO()
            r21 = r4
            int r4 = r12.OooO0Oo()
            if (r13 == r1) goto L_0x034b
            r12.Oooooo0(r13)
            if (r9 == 0) goto L_0x0349
            int r1 = r12.OooOOOo()
            int r13 = r12.OooOoO0
            int r1 = r1 + r13
            if (r1 <= r10) goto L_0x0349
            int r1 = r12.OooOOOo()
            int r13 = r12.OooOoO0
            int r1 = r1 + r13
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r13 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            oOOO0O0O.o000O0o0.DxDJysLV5r r13 = r12.OyIbF7L6XB(r13)
            int r13 = r13.R7N8DF4OVS()
            int r13 = r13 + r1
            int r10 = java.lang.Math.max(r10, r13)
        L_0x0349:
            r1 = 1
            goto L_0x034d
        L_0x034b:
            r1 = r21
        L_0x034d:
            if (r4 == r15) goto L_0x0374
            r12.OoooOOO(r4)
            if (r6 == 0) goto L_0x0373
            int r1 = r12.OooOOo0()
            int r4 = r12.OooOoO
            int r1 = r1 + r4
            if (r1 <= r11) goto L_0x0373
            int r1 = r12.OooOOo0()
            int r4 = r12.OooOoO
            int r1 = r1 + r4
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r12.OyIbF7L6XB(r4)
            int r4 = r4.R7N8DF4OVS()
            int r4 = r4 + r1
            int r11 = java.lang.Math.max(r11, r4)
        L_0x0373:
            r1 = 1
        L_0x0374:
            boolean r4 = r12.OooOOo()
            if (r4 == 0) goto L_0x0380
            int r4 = r12.OooOooo
            if (r2 == r4) goto L_0x0380
            r13 = 1
            goto L_0x0381
        L_0x0380:
            r13 = r1
        L_0x0381:
            int r3 = r3 + 1
            r4 = r20
            r2 = r16
            r1 = 2
            goto L_0x02c5
        L_0x038a:
            r16 = r2
            r20 = r4
            if (r13 == 0) goto L_0x039f
            int r14 = r14 + 1
            r1 = r18
            r0.Wja3o2vx62(r1, r14, r7, r8)
            r4 = r20
            r2 = r16
            r1 = 2
            r13 = 0
            goto L_0x02c2
        L_0x039f:
            r1 = r18
            r2 = r19
            goto L_0x03a5
        L_0x03a4:
            r2 = r3
        L_0x03a5:
            r1.o0Oo0oo(r2)
        L_0x03a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0oO.DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.o000O0o0.cWbN6pumKk, int, int, int, int, int):void");
    }
}
