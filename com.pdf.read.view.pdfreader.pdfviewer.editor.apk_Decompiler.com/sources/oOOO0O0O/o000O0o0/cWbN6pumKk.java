package oOOO0O0O.o000O0o0;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o000O0oO.DxDJysLV5r;
import oOOO0O0O.o000O0oO.Wja3o2vx62;
import oOOO0O0O.o000O0oO.eyd3OXAZgV;

public final class cWbN6pumKk extends R7N8DF4OVS {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_LAYOUT = false;
    private static final int MAX_ITERATIONS = 8;
    public eyd3OXAZgV OoooO = null;
    public final DxDJysLV5r OoooO0 = new DxDJysLV5r(this);
    public ArrayList OoooO00 = new ArrayList();
    public final oOOO0O0O.o000O0oO.cWbN6pumKk OoooO0O = new oOOO0O0O.o000O0oO.cWbN6pumKk(this);
    public final oOOO0O0O.o000O0.DxDJysLV5r OoooOO0 = new oOOO0O0O.o000O0.DxDJysLV5r();
    public int OoooOOO;
    public int OoooOOo = 0;
    public int OoooOo0 = 0;
    public eyd3OXAZgV[] OoooOoO = new eyd3OXAZgV[4];
    public eyd3OXAZgV[] OoooOoo = new eyd3OXAZgV[4];
    public final HashSet Ooooo00 = new HashSet();
    public final Wja3o2vx62 Ooooo0o = new Object();
    private boolean mHeightMeasuredTooSmall = false;
    private WeakReference<DxDJysLV5r> mHorizontalWrapMax = null;
    private WeakReference<DxDJysLV5r> mHorizontalWrapMin = null;
    private boolean mIsRtl = false;
    private int mOptimizationLevel = 257;
    private int mPass;
    private WeakReference<DxDJysLV5r> mVerticalWrapMax = null;
    private WeakReference<DxDJysLV5r> mVerticalWrapMin = null;
    private boolean mWidthMeasuredTooSmall = false;
    public int o000oOoO;

    public static void o0ooOOo(R7N8DF4OVS r7n8df4ovs, eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62) {
        int i;
        int i2;
        if (eyd3oxazgv != null) {
            if (r7n8df4ovs.OooOOO() == 8 || (r7n8df4ovs instanceof OooO0O0) || (r7n8df4ovs instanceof C1407HISPj7KHQ7)) {
                wja3o2vx62.BsUTWEAMAI = 0;
                wja3o2vx62.R7N8DF4OVS = 0;
                return;
            }
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
            wja3o2vx62.HISPj7KHQ7 = constraintWidget$DimensionBehaviourArr[0];
            wja3o2vx62.Wja3o2vx62 = constraintWidget$DimensionBehaviourArr[1];
            wja3o2vx62.eyd3OXAZgV = r7n8df4ovs.OooOOOO();
            wja3o2vx62.DxDJysLV5r = r7n8df4ovs.OooO0Oo();
            wja3o2vx62.OyIbF7L6XB = false;
            wja3o2vx62.OooO00o = 0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = wja3o2vx62.HISPj7KHQ7;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
            boolean z2 = wja3o2vx62.Wja3o2vx62 == constraintWidget$DimensionBehaviour2;
            boolean z3 = z && r7n8df4ovs.OooOoOO > 0.0f;
            boolean z4 = z2 && r7n8df4ovs.OooOoOO > 0.0f;
            if (z && r7n8df4ovs.OooOOoo(0) && r7n8df4ovs.OooO00o == 0 && !z3) {
                wja3o2vx62.HISPj7KHQ7 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (z2 && r7n8df4ovs.OooO0O0 == 0) {
                    wja3o2vx62.HISPj7KHQ7 = ConstraintWidget$DimensionBehaviour.FIXED;
                }
                z = false;
            }
            if (z2 && r7n8df4ovs.OooOOoo(1) && r7n8df4ovs.OooO0O0 == 0 && !z4) {
                wja3o2vx62.Wja3o2vx62 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (z && r7n8df4ovs.OooO00o == 0) {
                    wja3o2vx62.Wja3o2vx62 = ConstraintWidget$DimensionBehaviour.FIXED;
                }
                z2 = false;
            }
            if (r7n8df4ovs.OooOooo()) {
                wja3o2vx62.HISPj7KHQ7 = ConstraintWidget$DimensionBehaviour.FIXED;
                z = false;
            }
            if (r7n8df4ovs.Oooo000()) {
                wja3o2vx62.Wja3o2vx62 = ConstraintWidget$DimensionBehaviour.FIXED;
                z2 = false;
            }
            int[] iArr = r7n8df4ovs.OooO0OO;
            if (z3) {
                if (iArr[0] == 4) {
                    wja3o2vx62.HISPj7KHQ7 = ConstraintWidget$DimensionBehaviour.FIXED;
                } else if (!z2) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = wja3o2vx62.Wja3o2vx62;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                        i2 = wja3o2vx62.DxDJysLV5r;
                    } else {
                        wja3o2vx62.HISPj7KHQ7 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        ((oOOO0O0O.o000O.cWbN6pumKk) eyd3oxazgv).Wja3o2vx62(r7n8df4ovs, wja3o2vx62);
                        i2 = wja3o2vx62.R7N8DF4OVS;
                    }
                    wja3o2vx62.HISPj7KHQ7 = constraintWidget$DimensionBehaviour4;
                    wja3o2vx62.eyd3OXAZgV = (int) (r7n8df4ovs.OooOoOO * ((float) i2));
                }
            }
            if (z4) {
                if (iArr[1] == 4) {
                    wja3o2vx62.Wja3o2vx62 = ConstraintWidget$DimensionBehaviour.FIXED;
                } else if (!z) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = wja3o2vx62.HISPj7KHQ7;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                        i = wja3o2vx62.eyd3OXAZgV;
                    } else {
                        wja3o2vx62.Wja3o2vx62 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        ((oOOO0O0O.o000O.cWbN6pumKk) eyd3oxazgv).Wja3o2vx62(r7n8df4ovs, wja3o2vx62);
                        i = wja3o2vx62.BsUTWEAMAI;
                    }
                    wja3o2vx62.Wja3o2vx62 = constraintWidget$DimensionBehaviour6;
                    if (r7n8df4ovs.OooOoo0 == -1) {
                        wja3o2vx62.DxDJysLV5r = (int) (((float) i) / r7n8df4ovs.OooOoOO);
                    } else {
                        wja3o2vx62.DxDJysLV5r = (int) (r7n8df4ovs.OooOoOO * ((float) i));
                    }
                }
            }
            ((oOOO0O0O.o000O.cWbN6pumKk) eyd3oxazgv).Wja3o2vx62(r7n8df4ovs, wja3o2vx62);
            r7n8df4ovs.Oooooo0(wja3o2vx62.BsUTWEAMAI);
            r7n8df4ovs.OoooOOO(wja3o2vx62.R7N8DF4OVS);
            r7n8df4ovs.o000oOoO(wja3o2vx62.SJowARcXwM);
            r7n8df4ovs.Oooo(wja3o2vx62.cWbN6pumKk);
            wja3o2vx62.OooO00o = 0;
        }
    }

    public final void OooOO0O(StringBuilder sb) {
        sb.append(this.cWbN6pumKk + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.OooOoO0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.OooOoO);
        sb.append("\n");
        Iterator it2 = this.OoooO00.iterator();
        while (it2.hasNext()) {
            ((R7N8DF4OVS) it2.next()).OooOO0O(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public final void Oooo0O0() {
        this.OoooOO0.OooOO0O();
        this.o000oOoO = 0;
        this.OoooOOO = 0;
        o0OOO0o();
    }

    public final void Oooo0o(R7N8DF4OVS r7n8df4ovs) {
        super.Oooo0o(r7n8df4ovs);
        int size = this.OoooO00.size();
        for (int i = 0; i < size; i++) {
            ((R7N8DF4OVS) this.OoooO00.get(i)).Oooo0o(r7n8df4ovs);
        }
    }

    public final void OoooooO(boolean z, boolean z2) {
        super.OoooooO(z, z2);
        int size = this.OoooO00.size();
        for (int i = 0; i < size; i++) {
            ((R7N8DF4OVS) this.OoooO00.get(i)).OoooooO(z, z2);
        }
    }

    public final void o00O0O(DxDJysLV5r dxDJysLV5r) {
        WeakReference<DxDJysLV5r> weakReference = this.mHorizontalWrapMax;
        if (weakReference == null || weakReference.get() == null || dxDJysLV5r.BsUTWEAMAI() > this.mHorizontalWrapMax.get().BsUTWEAMAI()) {
            this.mHorizontalWrapMax = new WeakReference<>(dxDJysLV5r);
        }
    }

    public final void o00Oo0(DxDJysLV5r dxDJysLV5r) {
        WeakReference<DxDJysLV5r> weakReference = this.mHorizontalWrapMin;
        if (weakReference == null || weakReference.get() == null || dxDJysLV5r.BsUTWEAMAI() > this.mHorizontalWrapMin.get().BsUTWEAMAI()) {
            this.mHorizontalWrapMin = new WeakReference<>(dxDJysLV5r);
        }
    }

    public final void o00Ooo(DxDJysLV5r dxDJysLV5r) {
        WeakReference<DxDJysLV5r> weakReference = this.mVerticalWrapMax;
        if (weakReference == null || weakReference.get() == null || dxDJysLV5r.BsUTWEAMAI() > this.mVerticalWrapMax.get().BsUTWEAMAI()) {
            this.mVerticalWrapMax = new WeakReference<>(dxDJysLV5r);
        }
    }

    public final void o00o0O(DxDJysLV5r dxDJysLV5r) {
        WeakReference<DxDJysLV5r> weakReference = this.mVerticalWrapMin;
        if (weakReference == null || weakReference.get() == null || dxDJysLV5r.BsUTWEAMAI() > this.mVerticalWrapMin.get().BsUTWEAMAI()) {
            this.mVerticalWrapMin = new WeakReference<>(dxDJysLV5r);
        }
    }

    public final boolean o00oO0O() {
        return this.mWidthMeasuredTooSmall;
    }

    public final boolean o00oO0o() {
        return this.mIsRtl;
    }

    public final int o00ooo() {
        return this.mOptimizationLevel;
    }

    public final void o0OO00O(int i) {
        this.mPass = i;
    }

    public final void o0OOO0o() {
        this.OoooO00.clear();
        super.Oooo0O0();
    }

    public final void o0Oo0oo(int i) {
        this.mOptimizationLevel = i;
        oOOO0O0O.o000O0.DxDJysLV5r.SJowARcXwM = o0ooOoO(512);
    }

    public final void o0OoOo0(R7N8DF4OVS r7n8df4ovs, int i) {
        if (i == 0) {
            int i2 = this.OoooOOo + 1;
            eyd3OXAZgV[] eyd3oxazgvArr = this.OoooOoo;
            if (i2 >= eyd3oxazgvArr.length) {
                this.OoooOoo = (eyd3OXAZgV[]) Arrays.copyOf(eyd3oxazgvArr, eyd3oxazgvArr.length * 2);
            }
            eyd3OXAZgV[] eyd3oxazgvArr2 = this.OoooOoo;
            int i3 = this.OoooOOo;
            eyd3oxazgvArr2[i3] = new eyd3OXAZgV(r7n8df4ovs, 0, this.mIsRtl);
            this.OoooOOo = i3 + 1;
        } else if (i == 1) {
            int i4 = this.OoooOo0 + 1;
            eyd3OXAZgV[] eyd3oxazgvArr3 = this.OoooOoO;
            if (i4 >= eyd3oxazgvArr3.length) {
                this.OoooOoO = (eyd3OXAZgV[]) Arrays.copyOf(eyd3oxazgvArr3, eyd3oxazgvArr3.length * 2);
            }
            eyd3OXAZgV[] eyd3oxazgvArr4 = this.OoooOoO;
            int i5 = this.OoooOo0;
            eyd3oxazgvArr4[i5] = new eyd3OXAZgV(r7n8df4ovs, 1, this.mIsRtl);
            this.OoooOo0 = i5 + 1;
        }
    }

    /* JADX WARNING: type inference failed for: r6v7, types: [boolean] */
    /* JADX WARNING: type inference failed for: r6v9 */
    /* JADX WARNING: type inference failed for: r6v10 */
    /* JADX WARNING: type inference failed for: r11v18, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x0475, code lost:
        r6 = r20;
        r4 = r21;
        r5 = r22;
        r2 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ca, code lost:
        r21 = r0;
        r20 = r4;
        r25 = r5;
        r22 = r7;
        r23 = r8;
        r7 = r9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x0443  */
    /* JADX WARNING: Removed duplicated region for block: B:238:0x0484  */
    /* JADX WARNING: Removed duplicated region for block: B:244:0x049c  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x04a2  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x04b8  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x04d1  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x04d3  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x04f2  */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x04f4  */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x04fe  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x051b  */
    /* JADX WARNING: Removed duplicated region for block: B:334:0x060b  */
    /* JADX WARNING: Removed duplicated region for block: B:340:0x063b  */
    /* JADX WARNING: Removed duplicated region for block: B:351:0x0661 A[LOOP:26: B:350:0x065f->B:351:0x0661, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:363:0x06c8  */
    /* JADX WARNING: Removed duplicated region for block: B:366:0x06e4  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x06f1  */
    /* JADX WARNING: Removed duplicated region for block: B:369:0x06f4  */
    /* JADX WARNING: Removed duplicated region for block: B:383:0x0731  */
    /* JADX WARNING: Removed duplicated region for block: B:384:0x0733  */
    /* JADX WARNING: Removed duplicated region for block: B:388:0x0740  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0ooOO0() {
        /*
            r26 = this;
            r1 = r26
            r2 = 0
            r1.OooOoo = r2
            r1.OooOooO = r2
            r1.mWidthMeasuredTooSmall = r2
            r1.mHeightMeasuredTooSmall = r2
            java.util.ArrayList r0 = r1.OoooO00
            int r3 = r0.size()
            int r0 = r26.OooOOOO()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r26.OooO0Oo()
            int r4 = java.lang.Math.max(r2, r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r5 = r1.OooOo0o
            r6 = 1
            r7 = r5[r6]
            r8 = r5[r2]
            int r9 = r1.mPass
            if (r9 != 0) goto L_0x0080
            int r9 = r1.mOptimizationLevel
            boolean r9 = oOOO0O0O.o000O0o0.C1408OooO0Oo.Wja3o2vx62(r9, r6)
            if (r9 == 0) goto L_0x0080
            oOOO0O0O.o000O0oO.eyd3OXAZgV r9 = r1.OoooO
            oOOO0O0O.o000O0oO.SJowARcXwM.cWbN6pumKk(r1, r9)
            r9 = r2
        L_0x003a:
            if (r9 >= r3) goto L_0x0080
            java.util.ArrayList r10 = r1.OoooO00
            java.lang.Object r10 = r10.get(r9)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r10 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r10
            boolean r11 = r10.OooOooO()
            if (r11 == 0) goto L_0x007d
            boolean r11 = r10 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r11 != 0) goto L_0x007d
            boolean r11 = r10 instanceof oOOO0O0O.o000O0o0.C1407HISPj7KHQ7
            if (r11 != 0) goto L_0x007d
            boolean r11 = r10 instanceof oOOO0O0O.o000O0o0.C1409OooO0o0
            if (r11 != 0) goto L_0x007d
            boolean r11 = r10.OooOoo()
            if (r11 != 0) goto L_0x007d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = r10.OooO0OO(r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = r10.OooO0OO(r6)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r11 != r13) goto L_0x0073
            int r11 = r10.OooO00o
            if (r11 == r6) goto L_0x0073
            if (r12 != r13) goto L_0x0073
            int r11 = r10.OooO0O0
            if (r11 == r6) goto L_0x0073
            goto L_0x007d
        L_0x0073:
            oOOO0O0O.o000O0oO.Wja3o2vx62 r11 = new oOOO0O0O.o000O0oO.Wja3o2vx62
            r11.<init>()
            oOOO0O0O.o000O0oO.eyd3OXAZgV r12 = r1.OoooO
            o0ooOOo(r10, r12, r11)
        L_0x007d:
            int r9 = r9 + 1
            goto L_0x003a
        L_0x0080:
            oOOO0O0O.o000O0.DxDJysLV5r r9 = r1.OoooOO0
            r11 = 2
            if (r3 <= r11) goto L_0x008c
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r8 == r12) goto L_0x0097
            if (r7 != r12) goto L_0x008c
            goto L_0x0097
        L_0x008c:
            r19 = r3
            r6 = r4
            r25 = r5
            r5 = r7
            r2 = r8
            r7 = r9
            r4 = r0
            goto L_0x04bd
        L_0x0097:
            int r12 = r1.mOptimizationLevel
            r13 = 1024(0x400, float:1.435E-42)
            boolean r12 = oOOO0O0O.o000O0o0.C1408OooO0Oo.Wja3o2vx62(r12, r13)
            if (r12 == 0) goto L_0x008c
            oOOO0O0O.o000O0oO.eyd3OXAZgV r12 = r1.OoooO
            java.util.ArrayList r13 = r1.OoooO00
            int r14 = r13.size()
            r15 = r2
        L_0x00aa:
            if (r15 >= r14) goto L_0x00e4
            java.lang.Object r16 = r13.get(r15)
            r11 = r16
            oOOO0O0O.o000O0o0.R7N8DF4OVS r11 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r11
            r10 = r5[r2]
            r2 = r5[r6]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r6 = r11.OooOo0o
            r19 = r3
            r17 = 0
            r3 = r6[r17]
            r18 = 1
            r6 = r6[r18]
            boolean r2 = oOOO0O0O.o000O0oO.OyIbF7L6XB.Wja3o2vx62(r10, r2, r3, r6)
            if (r2 != 0) goto L_0x00d7
        L_0x00ca:
            r21 = r0
            r20 = r4
            r25 = r5
            r22 = r7
            r23 = r8
            r7 = r9
            goto L_0x0475
        L_0x00d7:
            boolean r2 = r11 instanceof oOOO0O0O.o000O0o0.OyIbF7L6XB
            if (r2 == 0) goto L_0x00dc
            goto L_0x00ca
        L_0x00dc:
            int r15 = r15 + 1
            r3 = r19
            r2 = 0
            r6 = 1
            r11 = 2
            goto L_0x00aa
        L_0x00e4:
            r19 = r3
            r20 = r4
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r10 = 0
            r11 = 0
            r15 = 0
        L_0x00ef:
            if (r4 >= r14) goto L_0x01d4
            java.lang.Object r21 = r13.get(r4)
            r22 = r7
            r7 = r21
            oOOO0O0O.o000O0o0.R7N8DF4OVS r7 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r7
            r21 = r0
            r17 = 0
            r0 = r5[r17]
            r23 = r8
            r18 = 1
            r8 = r5[r18]
            r24 = r9
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r9 = r7.OooOo0o
            r25 = r5
            r5 = r9[r17]
            r9 = r9[r18]
            boolean r0 = oOOO0O0O.o000O0oO.OyIbF7L6XB.Wja3o2vx62(r0, r8, r5, r9)
            if (r0 != 0) goto L_0x011c
            oOOO0O0O.o000O0oO.Wja3o2vx62 r0 = r1.Ooooo0o
            o0ooOOo(r7, r12, r0)
        L_0x011c:
            boolean r0 = r7 instanceof oOOO0O0O.o000O0o0.OooO0O0
            if (r0 == 0) goto L_0x0144
            r5 = r7
            oOOO0O0O.o000O0o0.OooO0O0 r5 = (oOOO0O0O.o000O0o0.OooO0O0) r5
            int r8 = r5.ooOO()
            if (r8 != 0) goto L_0x0133
            if (r6 != 0) goto L_0x0130
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0130:
            r6.add(r5)
        L_0x0133:
            int r8 = r5.ooOO()
            r9 = 1
            if (r8 != r9) goto L_0x0144
            if (r2 != 0) goto L_0x0141
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0141:
            r2.add(r5)
        L_0x0144:
            boolean r5 = r7 instanceof oOOO0O0O.o000O0o0.OooO0OO
            if (r5 == 0) goto L_0x0188
            boolean r5 = r7 instanceof oOOO0O0O.o000O0o0.C1407HISPj7KHQ7
            if (r5 == 0) goto L_0x0171
            r5 = r7
            oOOO0O0O.o000O0o0.HISPj7KHQ7 r5 = (oOOO0O0O.o000O0o0.C1407HISPj7KHQ7) r5
            int r8 = r5.o00ooo()
            if (r8 != 0) goto L_0x015f
            if (r3 != 0) goto L_0x015c
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x015c:
            r3.add(r5)
        L_0x015f:
            int r8 = r5.o00ooo()
            r9 = 1
            if (r8 != r9) goto L_0x0188
            if (r10 != 0) goto L_0x016d
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x016d:
            r10.add(r5)
            goto L_0x0188
        L_0x0171:
            r5 = r7
            oOOO0O0O.o000O0o0.OooO0OO r5 = (oOOO0O0O.o000O0o0.OooO0OO) r5
            if (r3 != 0) goto L_0x017b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x017b:
            r3.add(r5)
            if (r10 != 0) goto L_0x0185
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x0185:
            r10.add(r5)
        L_0x0188:
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r7.OooOOO0
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r5.eyd3OXAZgV
            if (r5 != 0) goto L_0x01a4
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r7.OooOOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r5.eyd3OXAZgV
            if (r5 != 0) goto L_0x01a4
            if (r0 != 0) goto L_0x01a4
            boolean r5 = r7 instanceof oOOO0O0O.o000O0o0.C1407HISPj7KHQ7
            if (r5 != 0) goto L_0x01a4
            if (r11 != 0) goto L_0x01a1
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
        L_0x01a1:
            r11.add(r7)
        L_0x01a4:
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r7.OooOOO
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r5.eyd3OXAZgV
            if (r5 != 0) goto L_0x01c6
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r7.OooOOOo
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r5.eyd3OXAZgV
            if (r5 != 0) goto L_0x01c6
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r7.OooOOo0
            oOOO0O0O.o000O0o0.DxDJysLV5r r5 = r5.eyd3OXAZgV
            if (r5 != 0) goto L_0x01c6
            if (r0 != 0) goto L_0x01c6
            boolean r0 = r7 instanceof oOOO0O0O.o000O0o0.C1407HISPj7KHQ7
            if (r0 != 0) goto L_0x01c6
            if (r15 != 0) goto L_0x01c3
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
        L_0x01c3:
            r15.add(r7)
        L_0x01c6:
            int r4 = r4 + 1
            r0 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r5 = r25
            goto L_0x00ef
        L_0x01d4:
            r21 = r0
            r25 = r5
            r22 = r7
            r23 = r8
            r24 = r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r2 == 0) goto L_0x01fb
            java.util.Iterator r2 = r2.iterator()
        L_0x01e9:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x01fb
            java.lang.Object r4 = r2.next()
            oOOO0O0O.o000O0o0.OooO0O0 r4 = (oOOO0O0O.o000O0o0.OooO0O0) r4
            r5 = 0
            r7 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r4, r5, r0, r7)
            goto L_0x01e9
        L_0x01fb:
            r5 = 0
            r7 = 0
            if (r3 == 0) goto L_0x021c
            java.util.Iterator r2 = r3.iterator()
        L_0x0203:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x021c
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.OooO0OO r3 = (oOOO0O0O.o000O0o0.OooO0OO) r3
            oOOO0O0O.o000O0oO.OooO0OO r4 = oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r5, r0, r7)
            r3.o0OoOo0(r5, r0, r4)
            r4.HISPj7KHQ7(r0)
            r5 = 0
            r7 = 0
            goto L_0x0203
        L_0x021c:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x0244
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x0230:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0244
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 0
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x0230
        L_0x0244:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x026c
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x0258:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x026c
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 0
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x0258
        L_0x026c:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x0294
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x0280:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0294
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 0
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x0280
        L_0x0294:
            r4 = 0
            r5 = 0
            if (r11 == 0) goto L_0x02ac
            java.util.Iterator r2 = r11.iterator()
        L_0x029c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x02ac
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r3
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x029c
        L_0x02ac:
            if (r6 == 0) goto L_0x02c3
            java.util.Iterator r2 = r6.iterator()
        L_0x02b2:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x02c3
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.OooO0O0 r3 = (oOOO0O0O.o000O0o0.OooO0O0) r3
            r4 = 1
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x02b2
        L_0x02c3:
            r4 = 1
            if (r10 == 0) goto L_0x02e3
            java.util.Iterator r2 = r10.iterator()
        L_0x02ca:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x02e3
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.OooO0OO r3 = (oOOO0O0O.o000O0o0.OooO0OO) r3
            oOOO0O0O.o000O0oO.OooO0OO r6 = oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            r3.o0OoOo0(r4, r0, r6)
            r6.HISPj7KHQ7(r0)
            r4 = 1
            r5 = 0
            goto L_0x02ca
        L_0x02e3:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x030b
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x02f7:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x030b
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 1
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x02f7
        L_0x030b:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x0333
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x031f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0333
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 1
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x031f
        L_0x0333:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x035b
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x0347:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x035b
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 1
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x0347
        L_0x035b:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER
            oOOO0O0O.o000O0o0.DxDJysLV5r r2 = r1.OyIbF7L6XB(r2)
            java.util.HashSet r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x0383
            java.util.HashSet r2 = r2.DxDJysLV5r()
            java.util.Iterator r2 = r2.iterator()
        L_0x036f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0383
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.DxDJysLV5r r3 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r3
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = r3.HISPj7KHQ7
            r4 = 1
            r5 = 0
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x036f
        L_0x0383:
            r4 = 1
            r5 = 0
            if (r15 == 0) goto L_0x039b
            java.util.Iterator r2 = r15.iterator()
        L_0x038b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x039b
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r3
            oOOO0O0O.o000O0oO.OyIbF7L6XB.HISPj7KHQ7(r3, r4, r0, r5)
            goto L_0x038b
        L_0x039b:
            r2 = 0
        L_0x039c:
            if (r2 >= r14) goto L_0x03f3
            java.lang.Object r3 = r13.get(r2)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r3 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r3
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r3.OooOo0o
            r5 = 0
            r6 = r4[r5]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r5) goto L_0x03f0
            r6 = 1
            r4 = r4[r6]
            if (r4 != r5) goto L_0x03f0
            int r4 = r3.Oooo0oo
            int r5 = r0.size()
            r6 = 0
        L_0x03b9:
            if (r6 >= r5) goto L_0x03c9
            java.lang.Object r7 = r0.get(r6)
            oOOO0O0O.o000O0oO.OooO0OO r7 = (oOOO0O0O.o000O0oO.OooO0OO) r7
            int r8 = r7.Wja3o2vx62
            if (r4 != r8) goto L_0x03c6
            goto L_0x03ca
        L_0x03c6:
            int r6 = r6 + 1
            goto L_0x03b9
        L_0x03c9:
            r7 = 0
        L_0x03ca:
            int r3 = r3.Oooo
            int r4 = r0.size()
            r5 = 0
        L_0x03d1:
            if (r5 >= r4) goto L_0x03e1
            java.lang.Object r6 = r0.get(r5)
            oOOO0O0O.o000O0oO.OooO0OO r6 = (oOOO0O0O.o000O0oO.OooO0OO) r6
            int r8 = r6.Wja3o2vx62
            if (r3 != r8) goto L_0x03de
            goto L_0x03e2
        L_0x03de:
            int r5 = r5 + 1
            goto L_0x03d1
        L_0x03e1:
            r6 = 0
        L_0x03e2:
            if (r7 == 0) goto L_0x03f0
            if (r6 == 0) goto L_0x03f0
            r3 = 0
            r7.eyd3OXAZgV(r3, r6)
            r3 = 2
            r6.eyd3OXAZgV = r3
            r0.remove(r7)
        L_0x03f0:
            int r2 = r2 + 1
            goto L_0x039c
        L_0x03f3:
            int r2 = r0.size()
            r3 = 1
            if (r2 > r3) goto L_0x03fe
            r7 = r24
            goto L_0x0475
        L_0x03fe:
            r2 = 0
            r3 = r25[r2]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r3 != r2) goto L_0x0439
            java.util.Iterator r2 = r0.iterator()
            r3 = 0
            r4 = 0
        L_0x040b:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x042b
            java.lang.Object r5 = r2.next()
            oOOO0O0O.o000O0oO.OooO0OO r5 = (oOOO0O0O.o000O0oO.OooO0OO) r5
            int r6 = r5.eyd3OXAZgV
            r7 = 1
            if (r6 != r7) goto L_0x041d
            goto L_0x040b
        L_0x041d:
            r7 = r24
            r6 = 0
            int r8 = r5.Wja3o2vx62(r7, r6)
            if (r8 <= r4) goto L_0x0428
            r3 = r5
            r4 = r8
        L_0x0428:
            r24 = r7
            goto L_0x040b
        L_0x042b:
            r7 = r24
            if (r3 == 0) goto L_0x043b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r1.OoooOOo(r2)
            r1.Oooooo0(r4)
            r2 = 1
            goto L_0x043d
        L_0x0439:
            r7 = r24
        L_0x043b:
            r2 = 1
            r3 = 0
        L_0x043d:
            r4 = r25[r2]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r4 != r2) goto L_0x046f
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r4 = 0
        L_0x0449:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L_0x0464
            java.lang.Object r5 = r0.next()
            oOOO0O0O.o000O0oO.OooO0OO r5 = (oOOO0O0O.o000O0oO.OooO0OO) r5
            int r6 = r5.eyd3OXAZgV
            if (r6 != 0) goto L_0x045a
            goto L_0x0449
        L_0x045a:
            r6 = 1
            int r8 = r5.Wja3o2vx62(r7, r6)
            if (r8 <= r4) goto L_0x0449
            r2 = r5
            r4 = r8
            goto L_0x0449
        L_0x0464:
            if (r2 == 0) goto L_0x046f
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r1.OooooOO(r0)
            r1.OoooOOO(r4)
            goto L_0x0470
        L_0x046f:
            r2 = 0
        L_0x0470:
            if (r3 != 0) goto L_0x047e
            if (r2 == 0) goto L_0x0475
            goto L_0x047e
        L_0x0475:
            r6 = r20
            r4 = r21
            r5 = r22
            r2 = r23
            goto L_0x04bd
        L_0x047e:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            r2 = r23
            if (r2 != r0) goto L_0x049c
            int r3 = r26.OooOOOO()
            r4 = r21
            if (r4 >= r3) goto L_0x0495
            if (r4 <= 0) goto L_0x0495
            r1.Oooooo0(r4)
            r3 = 1
            r1.mWidthMeasuredTooSmall = r3
            goto L_0x049e
        L_0x0495:
            int r3 = r26.OooOOOO()
        L_0x0499:
            r5 = r22
            goto L_0x04a0
        L_0x049c:
            r4 = r21
        L_0x049e:
            r3 = r4
            goto L_0x0499
        L_0x04a0:
            if (r5 != r0) goto L_0x04b8
            int r0 = r26.OooO0Oo()
            r6 = r20
            if (r6 >= r0) goto L_0x04b3
            if (r6 <= 0) goto L_0x04b3
            r1.OoooOOO(r6)
            r4 = 1
            r1.mHeightMeasuredTooSmall = r4
            goto L_0x04ba
        L_0x04b3:
            int r4 = r26.OooO0Oo()
            goto L_0x04bb
        L_0x04b8:
            r6 = r20
        L_0x04ba:
            r4 = r6
        L_0x04bb:
            r0 = 1
            goto L_0x04c0
        L_0x04bd:
            r3 = r4
            r4 = r6
            r0 = 0
        L_0x04c0:
            r6 = 64
            boolean r8 = r1.o0ooOoO(r6)
            if (r8 != 0) goto L_0x04d3
            r8 = 128(0x80, float:1.794E-43)
            boolean r8 = r1.o0ooOoO(r8)
            if (r8 == 0) goto L_0x04d1
            goto L_0x04d3
        L_0x04d1:
            r8 = 0
            goto L_0x04d4
        L_0x04d3:
            r8 = 1
        L_0x04d4:
            r7.getClass()
            r9 = 0
            r7.DxDJysLV5r = r9
            int r10 = r1.mOptimizationLevel
            if (r10 == 0) goto L_0x04e4
            if (r8 == 0) goto L_0x04e4
            r8 = 1
            r7.DxDJysLV5r = r8
            goto L_0x04e5
        L_0x04e4:
            r8 = 1
        L_0x04e5:
            java.util.ArrayList r10 = r1.OoooO00
            r11 = r25[r9]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r11 == r12) goto L_0x04f4
            r11 = r25[r8]
            if (r11 != r12) goto L_0x04f2
            goto L_0x04f4
        L_0x04f2:
            r8 = r9
            goto L_0x04f5
        L_0x04f4:
            r8 = 1
        L_0x04f5:
            r1.OoooOOo = r9
            r1.OoooOo0 = r9
            r11 = r19
            r9 = 0
        L_0x04fc:
            if (r9 >= r11) goto L_0x0512
            java.util.ArrayList r12 = r1.OoooO00
            java.lang.Object r12 = r12.get(r9)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r12 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r12
            boolean r13 = r12 instanceof oOOO0O0O.o000O0o0.cWbN6pumKk
            if (r13 == 0) goto L_0x050f
            oOOO0O0O.o000O0o0.cWbN6pumKk r12 = (oOOO0O0O.o000O0o0.cWbN6pumKk) r12
            r12.o0ooOO0()
        L_0x050f:
            int r9 = r9 + 1
            goto L_0x04fc
        L_0x0512:
            boolean r9 = r1.o0ooOoO(r6)
            r12 = r0
            r0 = 0
            r13 = 1
        L_0x0519:
            if (r13 == 0) goto L_0x073a
            r14 = 1
            int r15 = r0 + 1
            r7.OooOO0O()     // Catch:{ Exception -> 0x053a }
            r14 = 0
            r1.OoooOOo = r14     // Catch:{ Exception -> 0x053a }
            r1.OoooOo0 = r14     // Catch:{ Exception -> 0x053a }
            r1.cWbN6pumKk(r7)     // Catch:{ Exception -> 0x053a }
            r0 = 0
        L_0x052a:
            if (r0 >= r11) goto L_0x0540
            java.util.ArrayList r14 = r1.OoooO00     // Catch:{ Exception -> 0x053a }
            java.lang.Object r14 = r14.get(r0)     // Catch:{ Exception -> 0x053a }
            oOOO0O0O.o000O0o0.R7N8DF4OVS r14 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r14     // Catch:{ Exception -> 0x053a }
            r14.cWbN6pumKk(r7)     // Catch:{ Exception -> 0x053a }
            int r0 = r0 + 1
            goto L_0x052a
        L_0x053a:
            r0 = move-exception
            r20 = r12
            r6 = 0
            goto L_0x05f1
        L_0x0540:
            r1.ooOO(r7)     // Catch:{ Exception -> 0x053a }
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mVerticalWrapMin     // Catch:{ Exception -> 0x0571 }
            r13 = 5
            if (r0 == 0) goto L_0x0575
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0571 }
            if (r0 == 0) goto L_0x0575
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mVerticalWrapMin     // Catch:{ Exception -> 0x0571 }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x0571 }
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r0     // Catch:{ Exception -> 0x0571 }
            oOOO0O0O.o000O0o0.DxDJysLV5r r14 = r1.OooOOO     // Catch:{ Exception -> 0x0571 }
            oOOO0O0O.o000O0.SJowARcXwM r14 = r7.OooO0O0(r14)     // Catch:{ Exception -> 0x0571 }
            oOOO0O0O.o000O0.DxDJysLV5r r6 = r1.OoooOO0     // Catch:{ Exception -> 0x0571 }
            oOOO0O0O.o000O0.SJowARcXwM r0 = r6.OooO0O0(r0)     // Catch:{ Exception -> 0x0571 }
            r20 = r12
            r12 = 0
            r6.R7N8DF4OVS(r0, r14, r12, r13)     // Catch:{ Exception -> 0x056c }
            r6 = 0
            r1.mVerticalWrapMin = r6     // Catch:{ Exception -> 0x056c }
            goto L_0x0577
        L_0x056c:
            r0 = move-exception
        L_0x056d:
            r6 = 0
        L_0x056e:
            r13 = 1
            goto L_0x05f1
        L_0x0571:
            r0 = move-exception
            r20 = r12
            goto L_0x056d
        L_0x0575:
            r20 = r12
        L_0x0577:
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mVerticalWrapMax     // Catch:{ Exception -> 0x056c }
            if (r0 == 0) goto L_0x059c
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x056c }
            if (r0 == 0) goto L_0x059c
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mVerticalWrapMax     // Catch:{ Exception -> 0x056c }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r0     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r1.OooOOOo     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.SJowARcXwM r6 = r7.OooO0O0(r6)     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.DxDJysLV5r r12 = r1.OoooOO0     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.SJowARcXwM r0 = r12.OooO0O0(r0)     // Catch:{ Exception -> 0x056c }
            r14 = 0
            r12.R7N8DF4OVS(r6, r0, r14, r13)     // Catch:{ Exception -> 0x056c }
            r6 = 0
            r1.mVerticalWrapMax = r6     // Catch:{ Exception -> 0x056c }
        L_0x059c:
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mHorizontalWrapMin     // Catch:{ Exception -> 0x056c }
            if (r0 == 0) goto L_0x05c1
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x056c }
            if (r0 == 0) goto L_0x05c1
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mHorizontalWrapMin     // Catch:{ Exception -> 0x056c }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r0     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r1.OooOOO0     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.SJowARcXwM r6 = r7.OooO0O0(r6)     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.DxDJysLV5r r12 = r1.OoooOO0     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.SJowARcXwM r0 = r12.OooO0O0(r0)     // Catch:{ Exception -> 0x056c }
            r14 = 0
            r12.R7N8DF4OVS(r0, r6, r14, r13)     // Catch:{ Exception -> 0x056c }
            r6 = 0
            r1.mHorizontalWrapMin = r6     // Catch:{ Exception -> 0x056c }
        L_0x05c1:
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mHorizontalWrapMax     // Catch:{ Exception -> 0x056c }
            if (r0 == 0) goto L_0x05eb
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x056c }
            if (r0 == 0) goto L_0x05eb
            java.lang.ref.WeakReference<oOOO0O0O.o000O0o0.DxDJysLV5r> r0 = r1.mHorizontalWrapMax     // Catch:{ Exception -> 0x056c }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0o0.DxDJysLV5r r0 = (oOOO0O0O.o000O0o0.DxDJysLV5r) r0     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0o0.DxDJysLV5r r6 = r1.OooOOOO     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.SJowARcXwM r6 = r7.OooO0O0(r6)     // Catch:{ Exception -> 0x056c }
            oOOO0O0O.o000O0.DxDJysLV5r r12 = r1.OoooOO0     // Catch:{ Exception -> 0x05e9 }
            oOOO0O0O.o000O0.SJowARcXwM r0 = r12.OooO0O0(r0)     // Catch:{ Exception -> 0x05e9 }
            r14 = 0
            r12.R7N8DF4OVS(r6, r0, r14, r13)     // Catch:{ Exception -> 0x05e9 }
            r6 = 0
            r1.mHorizontalWrapMax = r6     // Catch:{ Exception -> 0x05e7 }
            goto L_0x05ec
        L_0x05e7:
            r0 = move-exception
            goto L_0x056e
        L_0x05e9:
            r0 = move-exception
            goto L_0x056d
        L_0x05eb:
            r6 = 0
        L_0x05ec:
            r7.OooO0oO()     // Catch:{ Exception -> 0x05e7 }
            r13 = 1
            goto L_0x0607
        L_0x05f1:
            r0.printStackTrace()
            java.io.PrintStream r12 = java.lang.System.out
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r6 = "EXCEPTION : "
            r14.<init>(r6)
            r14.append(r0)
            java.lang.String r0 = r14.toString()
            r12.println(r0)
        L_0x0607:
            boolean[] r0 = oOOO0O0O.o000O0o0.C1408OooO0Oo.HISPj7KHQ7
            if (r13 == 0) goto L_0x063b
            r6 = 0
            r12 = 2
            r0[r12] = r6
            r6 = 64
            boolean r12 = r1.o0ooOoO(r6)
            r1.Ooooooo(r7, r12)
            java.util.ArrayList r13 = r1.OoooO00
            int r13 = r13.size()
            r14 = 0
            r19 = 0
        L_0x0621:
            if (r14 >= r13) goto L_0x0651
            java.util.ArrayList r6 = r1.OoooO00
            java.lang.Object r6 = r6.get(r14)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r6
            r6.Ooooooo(r7, r12)
            boolean r6 = r6.OooOo00()
            if (r6 == 0) goto L_0x0636
            r19 = 1
        L_0x0636:
            int r14 = r14 + 1
            r6 = 64
            goto L_0x0621
        L_0x063b:
            r1.Ooooooo(r7, r9)
            r6 = 0
        L_0x063f:
            if (r6 >= r11) goto L_0x064f
            java.util.ArrayList r12 = r1.OoooO00
            java.lang.Object r12 = r12.get(r6)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r12 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r12
            r12.Ooooooo(r7, r9)
            int r6 = r6 + 1
            goto L_0x063f
        L_0x064f:
            r19 = 0
        L_0x0651:
            r6 = 8
            if (r8 == 0) goto L_0x06b8
            if (r15 >= r6) goto L_0x06b8
            r12 = 2
            boolean r0 = r0[r12]
            if (r0 == 0) goto L_0x06b8
            r0 = 0
            r13 = 0
            r14 = 0
        L_0x065f:
            if (r0 >= r11) goto L_0x0686
            java.util.ArrayList r12 = r1.OoooO00
            java.lang.Object r12 = r12.get(r0)
            oOOO0O0O.o000O0o0.R7N8DF4OVS r12 = (oOOO0O0O.o000O0o0.R7N8DF4OVS) r12
            int r6 = r12.OooOoo
            int r23 = r12.OooOOOO()
            int r6 = r23 + r6
            int r13 = java.lang.Math.max(r13, r6)
            int r6 = r12.OooOooO
            int r12 = r12.OooO0Oo()
            int r12 = r12 + r6
            int r14 = java.lang.Math.max(r14, r12)
            int r0 = r0 + 1
            r6 = 8
            r12 = 2
            goto L_0x065f
        L_0x0686:
            int r0 = r1.Oooo000
            int r0 = java.lang.Math.max(r0, r13)
            int r6 = r1.Oooo00O
            int r6 = java.lang.Math.max(r6, r14)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r2 != r12) goto L_0x06a6
            int r13 = r26.OooOOOO()
            if (r13 >= r0) goto L_0x06a6
            r1.Oooooo0(r0)
            r13 = 0
            r25[r13] = r12
            r19 = 1
            r20 = 1
        L_0x06a6:
            if (r5 != r12) goto L_0x06b8
            int r0 = r26.OooO0Oo()
            if (r0 >= r6) goto L_0x06b8
            r1.OoooOOO(r6)
            r6 = 1
            r25[r6] = r12
            r19 = 1
            r20 = 1
        L_0x06b8:
            int r0 = r1.Oooo000
            int r6 = r26.OooOOOO()
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r26.OooOOOO()
            if (r0 <= r6) goto L_0x06d4
            r1.Oooooo0(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r6 = 0
            r25[r6] = r0
            r19 = 1
            r20 = 1
        L_0x06d4:
            int r0 = r1.Oooo00O
            int r6 = r26.OooO0Oo()
            int r0 = java.lang.Math.max(r0, r6)
            int r6 = r26.OooO0Oo()
            if (r0 <= r6) goto L_0x06f1
            r1.OoooOOO(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r6 = 1
            r25[r6] = r0
            r19 = r6
            r20 = r19
            goto L_0x06f2
        L_0x06f1:
            r6 = 1
        L_0x06f2:
            if (r20 != 0) goto L_0x072b
            r12 = 0
            r0 = r25[r12]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r0 != r13) goto L_0x0710
            if (r3 <= 0) goto L_0x0710
            int r0 = r26.OooOOOO()
            if (r0 <= r3) goto L_0x0710
            r1.mWidthMeasuredTooSmall = r6
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r25[r12] = r0
            r1.Oooooo0(r3)
            r19 = r6
            r20 = r19
        L_0x0710:
            r0 = r25[r6]
            if (r0 != r13) goto L_0x072b
            if (r4 <= 0) goto L_0x072b
            int r0 = r26.OooO0Oo()
            if (r0 <= r4) goto L_0x072b
            r1.mHeightMeasuredTooSmall = r6
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r25[r6] = r0
            r1.OoooOOO(r4)
            r0 = 8
            r12 = 1
            r19 = 1
            goto L_0x072f
        L_0x072b:
            r12 = r20
            r0 = 8
        L_0x072f:
            if (r15 <= r0) goto L_0x0733
            r13 = 0
            goto L_0x0735
        L_0x0733:
            r13 = r19
        L_0x0735:
            r0 = r15
            r6 = 64
            goto L_0x0519
        L_0x073a:
            r20 = r12
            r1.OoooO00 = r10
            if (r20 == 0) goto L_0x0746
            r3 = 0
            r25[r3] = r2
            r2 = 1
            r25[r2] = r5
        L_0x0746:
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r7.cWbN6pumKk
            r1.Oooo0o(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0o0.cWbN6pumKk.o0ooOO0():void");
    }

    public final boolean o0ooOoO(int i) {
        return (this.mOptimizationLevel & i) == i;
    }

    public final boolean oo000o() {
        return this.mHeightMeasuredTooSmall;
    }

    public final void oo0o0Oo(boolean z) {
        this.mIsRtl = z;
    }

    public final void ooOO(oOOO0O0O.o000O0.DxDJysLV5r dxDJysLV5r) {
        boolean o0ooOoO = o0ooOoO(64);
        Wja3o2vx62(dxDJysLV5r, o0ooOoO);
        int size = this.OoooO00.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) this.OoooO00.get(i);
            r7n8df4ovs.OoooOo0(0, false);
            r7n8df4ovs.OoooOo0(1, false);
            if (r7n8df4ovs instanceof C1407HISPj7KHQ7) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) this.OoooO00.get(i2);
                if (r7n8df4ovs2 instanceof C1407HISPj7KHQ7) {
                    ((C1407HISPj7KHQ7) r7n8df4ovs2).oo000o();
                }
            }
        }
        HashSet hashSet = this.Ooooo00;
        hashSet.clear();
        for (int i3 = 0; i3 < size; i3++) {
            R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) this.OoooO00.get(i3);
            r7n8df4ovs3.getClass();
            boolean z2 = r7n8df4ovs3 instanceof C1409OooO0o0;
            if (z2 || (r7n8df4ovs3 instanceof OooO0O0)) {
                if (z2) {
                    hashSet.add(r7n8df4ovs3);
                } else {
                    r7n8df4ovs3.Wja3o2vx62(dxDJysLV5r, o0ooOoO);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it2 = hashSet.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C1409OooO0o0 oooO0o0 = (C1409OooO0o0) ((R7N8DF4OVS) it2.next());
                int i4 = 0;
                while (true) {
                    if (i4 < oooO0o0.OoooO0) {
                        if (hashSet.contains(oooO0o0.OoooO00[i4])) {
                            oooO0o0.Wja3o2vx62(dxDJysLV5r, o0ooOoO);
                            hashSet.remove(oooO0o0);
                            break;
                        }
                        i4++;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    ((R7N8DF4OVS) it3.next()).Wja3o2vx62(dxDJysLV5r, o0ooOoO);
                }
                hashSet.clear();
            }
        }
        if (oOOO0O0O.o000O0.DxDJysLV5r.SJowARcXwM) {
            HashSet hashSet2 = new HashSet();
            for (int i5 = 0; i5 < size; i5++) {
                R7N8DF4OVS r7n8df4ovs4 = (R7N8DF4OVS) this.OoooO00.get(i5);
                r7n8df4ovs4.getClass();
                if (!(r7n8df4ovs4 instanceof C1409OooO0o0) && !(r7n8df4ovs4 instanceof OooO0O0)) {
                    hashSet2.add(r7n8df4ovs4);
                }
            }
            HISPj7KHQ7(this, dxDJysLV5r, hashSet2, this.OooOo0o[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator it4 = hashSet2.iterator();
            while (it4.hasNext()) {
                R7N8DF4OVS r7n8df4ovs5 = (R7N8DF4OVS) it4.next();
                C1408OooO0Oo.HISPj7KHQ7(this, dxDJysLV5r, r7n8df4ovs5);
                r7n8df4ovs5.Wja3o2vx62(dxDJysLV5r, o0ooOoO);
            }
        } else {
            for (int i6 = 0; i6 < size; i6++) {
                R7N8DF4OVS r7n8df4ovs6 = (R7N8DF4OVS) this.OoooO00.get(i6);
                if (r7n8df4ovs6 instanceof cWbN6pumKk) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs6.OooOo0o;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        r7n8df4ovs6.OoooOOo(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        r7n8df4ovs6.OooooOO(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    r7n8df4ovs6.Wja3o2vx62(dxDJysLV5r, o0ooOoO);
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        r7n8df4ovs6.OoooOOo(constraintWidget$DimensionBehaviour);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        r7n8df4ovs6.OooooOO(constraintWidget$DimensionBehaviour2);
                    }
                } else {
                    C1408OooO0Oo.HISPj7KHQ7(this, dxDJysLV5r, r7n8df4ovs6);
                    if (!(r7n8df4ovs6 instanceof C1409OooO0o0) && !(r7n8df4ovs6 instanceof OooO0O0)) {
                        r7n8df4ovs6.Wja3o2vx62(dxDJysLV5r, o0ooOoO);
                    }
                }
            }
        }
        if (this.OoooOOo > 0) {
            Wja3o2vx62.HISPj7KHQ7(this, dxDJysLV5r, (ArrayList) null, 0);
        }
        if (this.OoooOo0 > 0) {
            Wja3o2vx62.HISPj7KHQ7(this, dxDJysLV5r, (ArrayList) null, 1);
        }
    }
}
