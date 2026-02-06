package oOOO0O0O.o000O0oO;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import oOOO0O0O.o000O0o0.C1407HISPj7KHQ7;
import oOOO0O0O.o000O0o0.DxDJysLV5r;
import oOOO0O0O.o000O0o0.OooO0O0;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;
import oOOO0O0O.o000O0o0.cWbN6pumKk;

public abstract class SJowARcXwM {
    private static final boolean APPLY_MATCH_PARENT = false;
    private static final boolean DEBUG = false;
    private static final boolean EARLY_TERMINATION = true;
    private static int sHcount;
    private static Wja3o2vx62 sMeasure = new Object();
    private static int sVcount;

    public static void BsUTWEAMAI(int i, R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv) {
        float f = r7n8df4ovs.Oooo0;
        DxDJysLV5r dxDJysLV5r = r7n8df4ovs.OooOOO;
        int BsUTWEAMAI = dxDJysLV5r.eyd3OXAZgV.BsUTWEAMAI();
        DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs.OooOOOo;
        int BsUTWEAMAI2 = dxDJysLV5r2.eyd3OXAZgV.BsUTWEAMAI();
        int R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS() + BsUTWEAMAI;
        int R7N8DF4OVS2 = BsUTWEAMAI2 - dxDJysLV5r2.R7N8DF4OVS();
        if (BsUTWEAMAI == BsUTWEAMAI2) {
            f = 0.5f;
        } else {
            BsUTWEAMAI = R7N8DF4OVS;
            BsUTWEAMAI2 = R7N8DF4OVS2;
        }
        int OooO0Oo = r7n8df4ovs.OooO0Oo();
        int i2 = (BsUTWEAMAI2 - BsUTWEAMAI) - OooO0Oo;
        if (BsUTWEAMAI > BsUTWEAMAI2) {
            i2 = (BsUTWEAMAI - BsUTWEAMAI2) - OooO0Oo;
        }
        int i3 = (int) (i2 > 0 ? (f * ((float) i2)) + 0.5f : f * ((float) i2));
        int i4 = BsUTWEAMAI + i3;
        int i5 = i4 + OooO0Oo;
        if (BsUTWEAMAI > BsUTWEAMAI2) {
            i4 = BsUTWEAMAI - i3;
            i5 = i4 - OooO0Oo;
        }
        r7n8df4ovs.OoooOO0(i4, i5);
        SJowARcXwM(i + 1, r7n8df4ovs, eyd3oxazgv);
    }

    public static void DxDJysLV5r(int i, R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv, R7N8DF4OVS r7n8df4ovs2, boolean z) {
        float f = r7n8df4ovs2.Oooo00o;
        DxDJysLV5r dxDJysLV5r = r7n8df4ovs2.OooOOO0;
        int R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS() + dxDJysLV5r.eyd3OXAZgV.BsUTWEAMAI();
        DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs2.OooOOOO;
        int BsUTWEAMAI = dxDJysLV5r2.eyd3OXAZgV.BsUTWEAMAI() - dxDJysLV5r2.R7N8DF4OVS();
        if (BsUTWEAMAI >= R7N8DF4OVS) {
            int OooOOOO = r7n8df4ovs2.OooOOOO();
            if (r7n8df4ovs2.OooOOO() != 8) {
                int i2 = r7n8df4ovs2.OooO00o;
                if (i2 == 2) {
                    OooOOOO = (int) (r7n8df4ovs2.Oooo00o * 0.5f * ((float) (r7n8df4ovs instanceof cWbN6pumKk ? r7n8df4ovs.OooOOOO() : r7n8df4ovs.OooOo.OooOOOO())));
                } else if (i2 == 0) {
                    OooOOOO = BsUTWEAMAI - R7N8DF4OVS;
                }
                OooOOOO = Math.max(r7n8df4ovs2.OooO0Oo, OooOOOO);
                int i3 = r7n8df4ovs2.OooO0o0;
                if (i3 > 0) {
                    OooOOOO = Math.min(i3, OooOOOO);
                }
            }
            int i4 = R7N8DF4OVS + ((int) ((f * ((float) ((BsUTWEAMAI - R7N8DF4OVS) - OooOOOO))) + 0.5f));
            r7n8df4ovs2.OoooO(i4, OooOOOO + i4);
            Wja3o2vx62(i + 1, r7n8df4ovs2, eyd3oxazgv, z);
        }
    }

    public static boolean HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr[1];
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs.OooOo;
        cWbN6pumKk cwbn6pumkk = r7n8df4ovs2 != null ? (cWbN6pumKk) r7n8df4ovs2 : null;
        if (cwbn6pumkk != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = cwbn6pumkk.OooOo0o[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (cwbn6pumkk != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = cwbn6pumkk.OooOo0o[1];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour9 || r7n8df4ovs.OooOooo() || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && r7n8df4ovs.OooO00o == 0 && r7n8df4ovs.OooOoOO == 0.0f && r7n8df4ovs.OooOOoo(0)) || (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 && r7n8df4ovs.OooO00o == 1 && r7n8df4ovs.OooOo0(0, r7n8df4ovs.OooOOOO()));
        boolean z2 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour9 || r7n8df4ovs.Oooo000() || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && r7n8df4ovs.OooO0O0 == 0 && r7n8df4ovs.OooOoOO == 0.0f && r7n8df4ovs.OooOOoo(1)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && r7n8df4ovs.OooO0O0 == 1 && r7n8df4ovs.OooOo0(1, r7n8df4ovs.OooO0Oo()));
        if (r7n8df4ovs.OooOoOO <= 0.0f || (!z && !z2)) {
            return z && z2;
        }
        return true;
    }

    public static void R7N8DF4OVS(int i, R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv, R7N8DF4OVS r7n8df4ovs2) {
        float f = r7n8df4ovs2.Oooo0;
        DxDJysLV5r dxDJysLV5r = r7n8df4ovs2.OooOOO;
        int R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS() + dxDJysLV5r.eyd3OXAZgV.BsUTWEAMAI();
        DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs2.OooOOOo;
        int BsUTWEAMAI = dxDJysLV5r2.eyd3OXAZgV.BsUTWEAMAI() - dxDJysLV5r2.R7N8DF4OVS();
        if (BsUTWEAMAI >= R7N8DF4OVS) {
            int OooO0Oo = r7n8df4ovs2.OooO0Oo();
            if (r7n8df4ovs2.OooOOO() != 8) {
                int i2 = r7n8df4ovs2.OooO0O0;
                if (i2 == 2) {
                    OooO0Oo = (int) (f * 0.5f * ((float) (r7n8df4ovs instanceof cWbN6pumKk ? r7n8df4ovs.OooO0Oo() : r7n8df4ovs.OooOo.OooO0Oo())));
                } else if (i2 == 0) {
                    OooO0Oo = BsUTWEAMAI - R7N8DF4OVS;
                }
                OooO0Oo = Math.max(r7n8df4ovs2.OooO0oO, OooO0Oo);
                int i3 = r7n8df4ovs2.OooO0oo;
                if (i3 > 0) {
                    OooO0Oo = Math.min(i3, OooO0Oo);
                }
            }
            int i4 = R7N8DF4OVS + ((int) ((f * ((float) ((BsUTWEAMAI - R7N8DF4OVS) - OooO0Oo))) + 0.5f));
            r7n8df4ovs2.OoooOO0(i4, OooO0Oo + i4);
            SJowARcXwM(i + 1, r7n8df4ovs2, eyd3oxazgv);
        }
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v10, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r14v2, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v19, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007d, code lost:
        r8 = r15.eyd3OXAZgV;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0089, code lost:
        r8 = r14.eyd3OXAZgV;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void SJowARcXwM(int r16, oOOO0O0O.o000O0o0.R7N8DF4OVS r17, oOOO0O0O.o000O0oO.eyd3OXAZgV r18) {
        /*
            r0 = r17
            r1 = r18
            boolean r2 = r17.Oooo00O()
            if (r2 == 0) goto L_0x000b
            return
        L_0x000b:
            int r2 = sVcount
            r3 = 1
            int r2 = r2 + r3
            sVcount = r2
            boolean r2 = r0 instanceof oOOO0O0O.o000O0o0.cWbN6pumKk
            if (r2 != 0) goto L_0x0029
            boolean r2 = r17.OooOooO()
            if (r2 == 0) goto L_0x0029
            boolean r2 = HISPj7KHQ7(r17)
            if (r2 == 0) goto L_0x0029
            oOOO0O0O.o000O0oO.Wja3o2vx62 r2 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r2.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r0, r1, r2)
        L_0x0029:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r0.OyIbF7L6XB(r2)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r0.OyIbF7L6XB(r4)
            int r5 = r2.BsUTWEAMAI()
            int r6 = r4.BsUTWEAMAI()
            java.util.HashSet r7 = r2.DxDJysLV5r()
            r10 = 8
            if (r7 == 0) goto L_0x0119
            boolean r7 = r2.OooO00o()
            if (r7 == 0) goto L_0x0119
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x0053:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L_0x0119
            java.lang.Object r7 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r7 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r7
            oOOO0O0O.o000O0o0.R7N8DF4OVS r11 = r7.HISPj7KHQ7
            int r12 = r16 + 1
            boolean r13 = HISPj7KHQ7(r11)
            boolean r14 = r11.OooOooO()
            if (r14 == 0) goto L_0x0077
            if (r13 == 0) goto L_0x0077
            oOOO0O0O.o000O0oO.Wja3o2vx62 r14 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r14.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r11, r1, r14)
        L_0x0077:
            oOOO0O0O.o000O0o0.DxDJysLV5r r14 = r11.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r15 = r11.OooOOOo
            if (r7 != r14) goto L_0x0087
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = r15.eyd3OXAZgV
            if (r8 == 0) goto L_0x0087
            boolean r8 = r8.OooO00o()
            if (r8 != 0) goto L_0x0093
        L_0x0087:
            if (r7 != r15) goto L_0x0095
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = r14.eyd3OXAZgV
            if (r8 == 0) goto L_0x0095
            boolean r8 = r8.OooO00o()
            if (r8 == 0) goto L_0x0095
        L_0x0093:
            r8 = r3
            goto L_0x0096
        L_0x0095:
            r8 = 0
        L_0x0096:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r9 = r11.OooOo0o
            r9 = r9[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r9 != r3) goto L_0x00d4
            if (r13 == 0) goto L_0x00a1
            goto L_0x00d4
        L_0x00a1:
            if (r9 != r3) goto L_0x00da
            int r3 = r11.OooO0oo
            if (r3 < 0) goto L_0x00da
            int r3 = r11.OooO0oO
            if (r3 < 0) goto L_0x00da
            int r3 = r11.OooOOO()
            if (r3 == r10) goto L_0x00bc
            int r3 = r11.OooO0O0
            if (r3 != 0) goto L_0x00da
            float r3 = r11.OooOoOO
            r7 = 0
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x00da
        L_0x00bc:
            boolean r3 = r11.OooOoo0()
            if (r3 != 0) goto L_0x00da
            boolean r3 = r11.OooOoo()
            if (r3 != 0) goto L_0x00da
            if (r8 == 0) goto L_0x00da
            boolean r3 = r11.OooOoo0()
            if (r3 != 0) goto L_0x00da
            R7N8DF4OVS(r12, r0, r1, r11)
            goto L_0x00da
        L_0x00d4:
            boolean r3 = r11.OooOooO()
            if (r3 == 0) goto L_0x00dd
        L_0x00da:
            r3 = 1
            goto L_0x0053
        L_0x00dd:
            if (r7 != r14) goto L_0x00f4
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r15.eyd3OXAZgV
            if (r3 != 0) goto L_0x00f4
            int r3 = r14.R7N8DF4OVS()
            int r3 = r3 + r5
            int r7 = r11.OooO0Oo()
            int r7 = r7 + r3
            r11.OoooOO0(r3, r7)
            SJowARcXwM(r12, r11, r1)
            goto L_0x00da
        L_0x00f4:
            if (r7 != r15) goto L_0x010d
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r14.eyd3OXAZgV
            if (r3 != 0) goto L_0x010d
            int r3 = r15.R7N8DF4OVS()
            int r3 = r5 - r3
            int r7 = r11.OooO0Oo()
            int r7 = r3 - r7
            r11.OoooOO0(r7, r3)
            SJowARcXwM(r12, r11, r1)
            goto L_0x00da
        L_0x010d:
            if (r8 == 0) goto L_0x00da
            boolean r3 = r11.OooOoo0()
            if (r3 != 0) goto L_0x00da
            BsUTWEAMAI(r12, r11, r1)
            goto L_0x00da
        L_0x0119:
            boolean r2 = r0 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r2 == 0) goto L_0x011e
            return
        L_0x011e:
            java.util.HashSet r2 = r4.DxDJysLV5r()
            if (r2 == 0) goto L_0x0201
            boolean r2 = r4.OooO00o()
            if (r2 == 0) goto L_0x0201
            java.util.HashSet r2 = r4.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x0132:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0201
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r4 = r3.HISPj7KHQ7
            int r5 = r16 + 1
            boolean r7 = HISPj7KHQ7(r4)
            boolean r8 = r4.OooOooO()
            if (r8 == 0) goto L_0x0156
            if (r7 == 0) goto L_0x0156
            oOOO0O0O.o000O0oO.Wja3o2vx62 r8 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r8.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r4, r1, r8)
        L_0x0156:
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = r4.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r9 = r4.OooOOOo
            if (r3 != r8) goto L_0x0166
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r9.eyd3OXAZgV
            if (r11 == 0) goto L_0x0166
            boolean r11 = r11.OooO00o()
            if (r11 != 0) goto L_0x0172
        L_0x0166:
            if (r3 != r9) goto L_0x0174
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r8.eyd3OXAZgV
            if (r11 == 0) goto L_0x0174
            boolean r11 = r11.OooO00o()
            if (r11 == 0) goto L_0x0174
        L_0x0172:
            r11 = 1
            goto L_0x0175
        L_0x0174:
            r11 = 0
        L_0x0175:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r12 = r4.OooOo0o
            r13 = 1
            r12 = r12[r13]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r12 != r13) goto L_0x0180
            if (r7 == 0) goto L_0x0182
        L_0x0180:
            r7 = 0
            goto L_0x01ba
        L_0x0182:
            if (r12 != r13) goto L_0x019e
            int r3 = r4.OooO0oo
            if (r3 < 0) goto L_0x019e
            int r3 = r4.OooO0oO
            if (r3 < 0) goto L_0x019e
            int r3 = r4.OooOOO()
            if (r3 == r10) goto L_0x01a0
            int r3 = r4.OooO0O0
            if (r3 != 0) goto L_0x019e
            float r3 = r4.OooOoOO
            r7 = 0
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x0132
            goto L_0x01a1
        L_0x019e:
            r7 = 0
            goto L_0x0132
        L_0x01a0:
            r7 = 0
        L_0x01a1:
            boolean r3 = r4.OooOoo0()
            if (r3 != 0) goto L_0x0132
            boolean r3 = r4.OooOoo()
            if (r3 != 0) goto L_0x0132
            if (r11 == 0) goto L_0x0132
            boolean r3 = r4.OooOoo0()
            if (r3 != 0) goto L_0x0132
            R7N8DF4OVS(r5, r0, r1, r4)
            goto L_0x0132
        L_0x01ba:
            boolean r12 = r4.OooOooO()
            if (r12 == 0) goto L_0x01c2
            goto L_0x0132
        L_0x01c2:
            if (r3 != r8) goto L_0x01da
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r9.eyd3OXAZgV
            if (r12 != 0) goto L_0x01da
            int r3 = r8.R7N8DF4OVS()
            int r3 = r3 + r6
            int r8 = r4.OooO0Oo()
            int r8 = r8 + r3
            r4.OoooOO0(r3, r8)
            SJowARcXwM(r5, r4, r1)
            goto L_0x0132
        L_0x01da:
            if (r3 != r9) goto L_0x01f4
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r8.eyd3OXAZgV
            if (r3 != 0) goto L_0x01f4
            int r3 = r9.R7N8DF4OVS()
            int r3 = r6 - r3
            int r8 = r4.OooO0Oo()
            int r8 = r3 - r8
            r4.OoooOO0(r8, r3)
            SJowARcXwM(r5, r4, r1)
            goto L_0x0132
        L_0x01f4:
            if (r11 == 0) goto L_0x0132
            boolean r3 = r4.OooOoo0()
            if (r3 != 0) goto L_0x0132
            BsUTWEAMAI(r5, r4, r1)
            goto L_0x0132
        L_0x0201:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r0.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x0266
            boolean r3 = r2.OooO00o()
            if (r3 == 0) goto L_0x0266
            int r3 = r2.BsUTWEAMAI()
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x021f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0266
            java.lang.Object r4 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r4
            oOOO0O0O.o000O0o0.R7N8DF4OVS r5 = r4.HISPj7KHQ7
            r6 = 1
            int r7 = r16 + 1
            boolean r6 = HISPj7KHQ7(r5)
            boolean r8 = r5.OooOooO()
            if (r8 == 0) goto L_0x0244
            if (r6 == 0) goto L_0x0244
            oOOO0O0O.o000O0oO.Wja3o2vx62 r8 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r8.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r5, r1, r8)
        L_0x0244:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r8 = r5.OooOo0o
            r9 = 1
            r8 = r8[r9]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r8 != r10) goto L_0x024f
            if (r6 == 0) goto L_0x021f
        L_0x024f:
            boolean r6 = r5.OooOooO()
            if (r6 == 0) goto L_0x0256
            goto L_0x021f
        L_0x0256:
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r5.OooOOo0
            if (r4 != r6) goto L_0x021f
            int r4 = r4.R7N8DF4OVS()
            int r4 = r4 + r3
            r5.OoooO0O(r4)
            SJowARcXwM(r7, r5, r1)
            goto L_0x021f
        L_0x0266:
            r17.Oooo0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0oO.SJowARcXwM.SJowARcXwM(int, oOOO0O0O.o000O0o0.R7N8DF4OVS, oOOO0O0O.o000O0oO.eyd3OXAZgV):void");
    }

    /* JADX WARNING: type inference failed for: r10v6, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r15v5, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v15, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007e, code lost:
        r10 = r4.eyd3OXAZgV;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008a, code lost:
        r10 = r15.eyd3OXAZgV;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Wja3o2vx62(int r16, oOOO0O0O.o000O0o0.R7N8DF4OVS r17, oOOO0O0O.o000O0oO.eyd3OXAZgV r18, boolean r19) {
        /*
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r17.OooOo()
            if (r3 == 0) goto L_0x000d
            return
        L_0x000d:
            int r3 = sHcount
            r4 = 1
            int r3 = r3 + r4
            sHcount = r3
            boolean r3 = r0 instanceof oOOO0O0O.o000O0o0.cWbN6pumKk
            if (r3 != 0) goto L_0x002b
            boolean r3 = r17.OooOooO()
            if (r3 == 0) goto L_0x002b
            boolean r3 = HISPj7KHQ7(r17)
            if (r3 == 0) goto L_0x002b
            oOOO0O0O.o000O0oO.Wja3o2vx62 r3 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r3.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r0, r1, r3)
        L_0x002b:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = r0.OyIbF7L6XB(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r0.OyIbF7L6XB(r5)
            int r6 = r3.BsUTWEAMAI()
            int r7 = r5.BsUTWEAMAI()
            java.util.HashSet r8 = r3.DxDJysLV5r()
            r9 = 0
            if (r8 == 0) goto L_0x011d
            boolean r8 = r3.OooO00o()
            if (r8 == 0) goto L_0x011d
            java.util.HashSet r3 = r3.DxDJysLV5r()
            java.util.Iterator r3 = r3.iterator()
        L_0x0054:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L_0x011d
            java.lang.Object r8 = r3.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r8
            oOOO0O0O.o000O0o0.R7N8DF4OVS r12 = r8.HISPj7KHQ7
            int r13 = r16 + 1
            boolean r14 = HISPj7KHQ7(r12)
            boolean r15 = r12.OooOooO()
            if (r15 == 0) goto L_0x0078
            if (r14 == 0) goto L_0x0078
            oOOO0O0O.o000O0oO.Wja3o2vx62 r15 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r15.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r12, r1, r15)
        L_0x0078:
            oOOO0O0O.o000O0o0.DxDJysLV5r r15 = r12.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r12.OooOOOO
            if (r8 != r15) goto L_0x0088
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r4.eyd3OXAZgV
            if (r10 == 0) goto L_0x0088
            boolean r10 = r10.OooO00o()
            if (r10 != 0) goto L_0x0094
        L_0x0088:
            if (r8 != r4) goto L_0x0096
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r15.eyd3OXAZgV
            if (r10 == 0) goto L_0x0096
            boolean r10 = r10.OooO00o()
            if (r10 == 0) goto L_0x0096
        L_0x0094:
            r10 = 1
            goto L_0x0097
        L_0x0096:
            r10 = r9
        L_0x0097:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r11 = r12.OooOo0o
            r11 = r11[r9]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r11 != r9) goto L_0x00d7
            if (r14 == 0) goto L_0x00a2
            goto L_0x00d7
        L_0x00a2:
            if (r11 != r9) goto L_0x00dd
            int r4 = r12.OooO0o0
            if (r4 < 0) goto L_0x00dd
            int r4 = r12.OooO0Oo
            if (r4 < 0) goto L_0x00dd
            int r4 = r12.OooOOO()
            r8 = 8
            if (r4 == r8) goto L_0x00bf
            int r4 = r12.OooO00o
            if (r4 != 0) goto L_0x00dd
            float r4 = r12.OooOoOO
            r8 = 0
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x00dd
        L_0x00bf:
            boolean r4 = r12.OooOoO()
            if (r4 != 0) goto L_0x00dd
            boolean r4 = r12.OooOoo()
            if (r4 != 0) goto L_0x00dd
            if (r10 == 0) goto L_0x00dd
            boolean r4 = r12.OooOoO()
            if (r4 != 0) goto L_0x00dd
            DxDJysLV5r(r13, r0, r1, r12, r2)
            goto L_0x00dd
        L_0x00d7:
            boolean r9 = r12.OooOooO()
            if (r9 == 0) goto L_0x00e1
        L_0x00dd:
            r4 = 1
            r9 = 0
            goto L_0x0054
        L_0x00e1:
            if (r8 != r15) goto L_0x00f8
            oOOO0O0O.o000O0o0.DxDJysLV5r r9 = r4.eyd3OXAZgV
            if (r9 != 0) goto L_0x00f8
            int r4 = r15.R7N8DF4OVS()
            int r4 = r4 + r6
            int r8 = r12.OooOOOO()
            int r8 = r8 + r4
            r12.OoooO(r4, r8)
            Wja3o2vx62(r13, r12, r1, r2)
            goto L_0x00dd
        L_0x00f8:
            if (r8 != r4) goto L_0x0111
            oOOO0O0O.o000O0o0.DxDJysLV5r r8 = r15.eyd3OXAZgV
            if (r8 != 0) goto L_0x0111
            int r4 = r4.R7N8DF4OVS()
            int r4 = r6 - r4
            int r8 = r12.OooOOOO()
            int r8 = r4 - r8
            r12.OoooO(r8, r4)
            Wja3o2vx62(r13, r12, r1, r2)
            goto L_0x00dd
        L_0x0111:
            if (r10 == 0) goto L_0x00dd
            boolean r4 = r12.OooOoO()
            if (r4 != 0) goto L_0x00dd
            eyd3OXAZgV(r13, r12, r1, r2)
            goto L_0x00dd
        L_0x011d:
            boolean r3 = r0 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r3 == 0) goto L_0x0122
            return
        L_0x0122:
            java.util.HashSet r3 = r5.DxDJysLV5r()
            if (r3 == 0) goto L_0x020d
            boolean r3 = r5.OooO00o()
            if (r3 == 0) goto L_0x020d
            java.util.HashSet r3 = r5.DxDJysLV5r()
            java.util.Iterator r3 = r3.iterator()
        L_0x0136:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x020d
            java.lang.Object r4 = r3.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r4
            oOOO0O0O.o000O0o0.R7N8DF4OVS r5 = r4.HISPj7KHQ7
            r6 = 1
            int r8 = r16 + 1
            boolean r9 = HISPj7KHQ7(r5)
            boolean r10 = r5.OooOooO()
            if (r10 == 0) goto L_0x015b
            if (r9 == 0) goto L_0x015b
            oOOO0O0O.o000O0oO.Wja3o2vx62 r10 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r10.<init>()
            oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOOo(r5, r1, r10)
        L_0x015b:
            oOOO0O0O.o000O0o0.DxDJysLV5r r10 = r5.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r11 = r5.OooOOOO
            if (r4 != r10) goto L_0x016b
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r11.eyd3OXAZgV
            if (r12 == 0) goto L_0x016b
            boolean r12 = r12.OooO00o()
            if (r12 != 0) goto L_0x0177
        L_0x016b:
            if (r4 != r11) goto L_0x0179
            oOOO0O0O.o000O0o0.DxDJysLV5r r12 = r10.eyd3OXAZgV
            if (r12 == 0) goto L_0x0179
            boolean r12 = r12.OooO00o()
            if (r12 == 0) goto L_0x0179
        L_0x0177:
            r12 = r6
            goto L_0x017a
        L_0x0179:
            r12 = 0
        L_0x017a:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r13 = r5.OooOo0o
            r14 = 0
            r13 = r13[r14]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r15 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r13 != r15) goto L_0x0185
            if (r9 == 0) goto L_0x0189
        L_0x0185:
            r9 = 8
            r13 = 0
            goto L_0x01c6
        L_0x0189:
            if (r13 != r15) goto L_0x01c3
            int r4 = r5.OooO0o0
            if (r4 < 0) goto L_0x01c3
            int r4 = r5.OooO0Oo
            if (r4 < 0) goto L_0x01c3
            int r4 = r5.OooOOO()
            r9 = 8
            if (r4 == r9) goto L_0x01a9
            int r4 = r5.OooO00o
            if (r4 != 0) goto L_0x01a7
            float r4 = r5.OooOoOO
            r13 = 0
            int r4 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r4 != 0) goto L_0x0136
            goto L_0x01aa
        L_0x01a7:
            r13 = 0
            goto L_0x0136
        L_0x01a9:
            r13 = 0
        L_0x01aa:
            boolean r4 = r5.OooOoO()
            if (r4 != 0) goto L_0x0136
            boolean r4 = r5.OooOoo()
            if (r4 != 0) goto L_0x0136
            if (r12 == 0) goto L_0x0136
            boolean r4 = r5.OooOoO()
            if (r4 != 0) goto L_0x0136
            DxDJysLV5r(r8, r0, r1, r5, r2)
            goto L_0x0136
        L_0x01c3:
            r9 = 8
            goto L_0x01a7
        L_0x01c6:
            boolean r15 = r5.OooOooO()
            if (r15 == 0) goto L_0x01ce
            goto L_0x0136
        L_0x01ce:
            if (r4 != r10) goto L_0x01e6
            oOOO0O0O.o000O0o0.DxDJysLV5r r15 = r11.eyd3OXAZgV
            if (r15 != 0) goto L_0x01e6
            int r4 = r10.R7N8DF4OVS()
            int r4 = r4 + r7
            int r10 = r5.OooOOOO()
            int r10 = r10 + r4
            r5.OoooO(r4, r10)
            Wja3o2vx62(r8, r5, r1, r2)
            goto L_0x0136
        L_0x01e6:
            if (r4 != r11) goto L_0x0200
            oOOO0O0O.o000O0o0.DxDJysLV5r r4 = r10.eyd3OXAZgV
            if (r4 != 0) goto L_0x0200
            int r4 = r11.R7N8DF4OVS()
            int r4 = r7 - r4
            int r10 = r5.OooOOOO()
            int r10 = r4 - r10
            r5.OoooO(r10, r4)
            Wja3o2vx62(r8, r5, r1, r2)
            goto L_0x0136
        L_0x0200:
            if (r12 == 0) goto L_0x0136
            boolean r4 = r5.OooOoO()
            if (r4 != 0) goto L_0x0136
            eyd3OXAZgV(r8, r5, r1, r2)
            goto L_0x0136
        L_0x020d:
            r17.Oooo00o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0oO.SJowARcXwM.Wja3o2vx62(int, oOOO0O0O.o000O0o0.R7N8DF4OVS, oOOO0O0O.o000O0oO.eyd3OXAZgV, boolean):void");
    }

    public static void cWbN6pumKk(cWbN6pumKk cwbn6pumkk, eyd3OXAZgV eyd3oxazgv) {
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = cwbn6pumkk.OooOo0o;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
        sHcount = 0;
        sVcount = 0;
        cwbn6pumkk.Oooo0o0();
        ArrayList arrayList = cwbn6pumkk.OoooO00;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((R7N8DF4OVS) arrayList.get(i)).Oooo0o0();
        }
        boolean o00oO0o = cwbn6pumkk.o00oO0o();
        if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED) {
            cwbn6pumkk.OoooO(0, cwbn6pumkk.OooOOOO());
        } else {
            cwbn6pumkk.OooOOO0.OooO0oO(0);
            cwbn6pumkk.OooOoo = 0;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) arrayList.get(i2);
            if (r7n8df4ovs instanceof OooO0O0) {
                OooO0O0 oooO0O0 = (OooO0O0) r7n8df4ovs;
                if (oooO0O0.ooOO() == 1) {
                    int i3 = oooO0O0.OoooO0;
                    if (i3 != -1) {
                        oooO0O0.o00O0O(i3);
                    } else if (oooO0O0.OoooO0O != -1 && cwbn6pumkk.OooOooo()) {
                        oooO0O0.o00O0O(cwbn6pumkk.OooOOOO() - oooO0O0.OoooO0O);
                    } else if (cwbn6pumkk.OooOooo()) {
                        oooO0O0.o00O0O((int) ((oooO0O0.OoooO00 * ((float) cwbn6pumkk.OooOOOO())) + 0.5f));
                    }
                    z = true;
                }
            } else if ((r7n8df4ovs instanceof C1407HISPj7KHQ7) && ((C1407HISPj7KHQ7) r7n8df4ovs).o00ooo() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i4 = 0; i4 < size; i4++) {
                R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) arrayList.get(i4);
                if (r7n8df4ovs2 instanceof OooO0O0) {
                    OooO0O0 oooO0O02 = (OooO0O0) r7n8df4ovs2;
                    if (oooO0O02.ooOO() == 1) {
                        Wja3o2vx62(0, oooO0O02, eyd3oxazgv, o00oO0o);
                    }
                }
            }
        }
        Wja3o2vx62(0, cwbn6pumkk, eyd3oxazgv, o00oO0o);
        if (z2) {
            for (int i5 = 0; i5 < size; i5++) {
                R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) arrayList.get(i5);
                if (r7n8df4ovs3 instanceof C1407HISPj7KHQ7) {
                    C1407HISPj7KHQ7 hISPj7KHQ7 = (C1407HISPj7KHQ7) r7n8df4ovs3;
                    if (hISPj7KHQ7.o00ooo() == 0 && hISPj7KHQ7.o00O0O()) {
                        Wja3o2vx62(1, hISPj7KHQ7, eyd3oxazgv, o00oO0o);
                    }
                }
            }
        }
        if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED) {
            cwbn6pumkk.OoooOO0(0, cwbn6pumkk.OooO0Oo());
        } else {
            cwbn6pumkk.OooOOO.OooO0oO(0);
            cwbn6pumkk.OooOooO = 0;
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i6 = 0; i6 < size; i6++) {
            R7N8DF4OVS r7n8df4ovs4 = (R7N8DF4OVS) arrayList.get(i6);
            if (r7n8df4ovs4 instanceof OooO0O0) {
                OooO0O0 oooO0O03 = (OooO0O0) r7n8df4ovs4;
                if (oooO0O03.ooOO() == 0) {
                    int i7 = oooO0O03.OoooO0;
                    if (i7 != -1) {
                        oooO0O03.o00O0O(i7);
                    } else if (oooO0O03.OoooO0O != -1 && cwbn6pumkk.Oooo000()) {
                        oooO0O03.o00O0O(cwbn6pumkk.OooO0Oo() - oooO0O03.OoooO0O);
                    } else if (cwbn6pumkk.Oooo000()) {
                        oooO0O03.o00O0O((int) ((oooO0O03.OoooO00 * ((float) cwbn6pumkk.OooO0Oo())) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((r7n8df4ovs4 instanceof C1407HISPj7KHQ7) && ((C1407HISPj7KHQ7) r7n8df4ovs4).o00ooo() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i8 = 0; i8 < size; i8++) {
                R7N8DF4OVS r7n8df4ovs5 = (R7N8DF4OVS) arrayList.get(i8);
                if (r7n8df4ovs5 instanceof OooO0O0) {
                    OooO0O0 oooO0O04 = (OooO0O0) r7n8df4ovs5;
                    if (oooO0O04.ooOO() == 0) {
                        SJowARcXwM(1, oooO0O04, eyd3oxazgv);
                    }
                }
            }
        }
        SJowARcXwM(0, cwbn6pumkk, eyd3oxazgv);
        if (z4) {
            for (int i9 = 0; i9 < size; i9++) {
                R7N8DF4OVS r7n8df4ovs6 = (R7N8DF4OVS) arrayList.get(i9);
                if (r7n8df4ovs6 instanceof C1407HISPj7KHQ7) {
                    C1407HISPj7KHQ7 hISPj7KHQ72 = (C1407HISPj7KHQ7) r7n8df4ovs6;
                    if (hISPj7KHQ72.o00ooo() == 1 && hISPj7KHQ72.o00O0O()) {
                        SJowARcXwM(1, hISPj7KHQ72, eyd3oxazgv);
                    }
                }
            }
        }
        for (int i10 = 0; i10 < size; i10++) {
            R7N8DF4OVS r7n8df4ovs7 = (R7N8DF4OVS) arrayList.get(i10);
            if (r7n8df4ovs7.OooOooO() && HISPj7KHQ7(r7n8df4ovs7)) {
                cWbN6pumKk.o0ooOOo(r7n8df4ovs7, eyd3oxazgv, sMeasure);
                if (!(r7n8df4ovs7 instanceof OooO0O0)) {
                    Wja3o2vx62(0, r7n8df4ovs7, eyd3oxazgv, o00oO0o);
                    SJowARcXwM(0, r7n8df4ovs7, eyd3oxazgv);
                } else if (((OooO0O0) r7n8df4ovs7).ooOO() == 0) {
                    SJowARcXwM(0, r7n8df4ovs7, eyd3oxazgv);
                } else {
                    Wja3o2vx62(0, r7n8df4ovs7, eyd3oxazgv, o00oO0o);
                }
            }
        }
    }

    public static void eyd3OXAZgV(int i, R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv, boolean z) {
        float f = r7n8df4ovs.Oooo00o;
        DxDJysLV5r dxDJysLV5r = r7n8df4ovs.OooOOO0;
        int BsUTWEAMAI = dxDJysLV5r.eyd3OXAZgV.BsUTWEAMAI();
        DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs.OooOOOO;
        int BsUTWEAMAI2 = dxDJysLV5r2.eyd3OXAZgV.BsUTWEAMAI();
        int R7N8DF4OVS = dxDJysLV5r.R7N8DF4OVS() + BsUTWEAMAI;
        int R7N8DF4OVS2 = BsUTWEAMAI2 - dxDJysLV5r2.R7N8DF4OVS();
        if (BsUTWEAMAI == BsUTWEAMAI2) {
            f = 0.5f;
        } else {
            BsUTWEAMAI = R7N8DF4OVS;
            BsUTWEAMAI2 = R7N8DF4OVS2;
        }
        int OooOOOO = r7n8df4ovs.OooOOOO();
        int i2 = (BsUTWEAMAI2 - BsUTWEAMAI) - OooOOOO;
        if (BsUTWEAMAI > BsUTWEAMAI2) {
            i2 = (BsUTWEAMAI - BsUTWEAMAI2) - OooOOOO;
        }
        int i3 = ((int) (i2 > 0 ? (f * ((float) i2)) + 0.5f : f * ((float) i2))) + BsUTWEAMAI;
        int i4 = i3 + OooOOOO;
        if (BsUTWEAMAI > BsUTWEAMAI2) {
            i4 = i3 - OooOOOO;
        }
        r7n8df4ovs.OoooO(i3, i4);
        Wja3o2vx62(i + 1, r7n8df4ovs, eyd3oxazgv, z);
    }
}
