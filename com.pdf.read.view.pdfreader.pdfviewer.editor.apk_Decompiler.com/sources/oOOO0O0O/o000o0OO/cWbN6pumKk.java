package oOOO0O0O.o000O0oO;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI;
import androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7;
import androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM;
import androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o000O0o0.DxDJysLV5r;
import oOOO0O0O.o000O0o0.OooO0O0;
import oOOO0O0O.o000O0o0.OooO0OO;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class cWbN6pumKk {
    private static final boolean DEBUG = false;
    private static final boolean USE_GROUPS = true;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    private oOOO0O0O.o000O0o0.cWbN6pumKk mContainer;
    private Wja3o2vx62 mMeasure = new Object();
    private eyd3OXAZgV mMeasurer = null;
    private boolean mNeedBuildGraph = true;
    private boolean mNeedRedoMeasures = true;
    private ArrayList<OooO0O0> mRunGroups = new ArrayList<>();
    private ArrayList<SJowARcXwM> mRuns = new ArrayList<>();
    private oOOO0O0O.o000O0o0.cWbN6pumKk mWidgetcontainer;

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o000O0oO.Wja3o2vx62, java.lang.Object] */
    public cWbN6pumKk(oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk) {
        this.mWidgetcontainer = cwbn6pumkk;
        this.mContainer = cwbn6pumkk;
    }

    public final boolean BsUTWEAMAI(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.mNeedBuildGraph || this.mNeedRedoMeasures) {
            Iterator it2 = this.mWidgetcontainer.OoooO00.iterator();
            while (it2.hasNext()) {
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
                r7n8df4ovs.SJowARcXwM();
                r7n8df4ovs.HISPj7KHQ7 = false;
                r7n8df4ovs.DxDJysLV5r.OooO0o0();
                r7n8df4ovs.BsUTWEAMAI.OooO0Oo();
            }
            this.mWidgetcontainer.SJowARcXwM();
            oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk = this.mWidgetcontainer;
            cwbn6pumkk.HISPj7KHQ7 = false;
            cwbn6pumkk.DxDJysLV5r.OooO0o0();
            this.mWidgetcontainer.BsUTWEAMAI.OooO0Oo();
            this.mNeedRedoMeasures = false;
        }
        Wja3o2vx62(this.mContainer);
        oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk2 = this.mWidgetcontainer;
        cwbn6pumkk2.OooOoo = 0;
        cwbn6pumkk2.OooOooO = 0;
        ConstraintWidget$DimensionBehaviour OooO0OO = cwbn6pumkk2.OooO0OO(0);
        ConstraintWidget$DimensionBehaviour OooO0OO2 = this.mWidgetcontainer.OooO0OO(1);
        if (this.mNeedBuildGraph) {
            eyd3OXAZgV();
        }
        int OooOOOo = this.mWidgetcontainer.OooOOOo();
        int OooOOo0 = this.mWidgetcontainer.OooOOo0();
        this.mWidgetcontainer.DxDJysLV5r.SJowARcXwM.DxDJysLV5r(OooOOOo);
        this.mWidgetcontainer.BsUTWEAMAI.SJowARcXwM.DxDJysLV5r(OooOOo0);
        OooO0OO();
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (OooO0OO == constraintWidget$DimensionBehaviour || OooO0OO2 == constraintWidget$DimensionBehaviour) {
            if (z) {
                Iterator<SJowARcXwM> it3 = this.mRuns.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (!it3.next().OooO0O0()) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z && OooO0OO == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                this.mWidgetcontainer.OoooOOo(ConstraintWidget$DimensionBehaviour.FIXED);
                oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk3 = this.mWidgetcontainer;
                cwbn6pumkk3.Oooooo0(DxDJysLV5r(cwbn6pumkk3, 0));
                oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk4 = this.mWidgetcontainer;
                cwbn6pumkk4.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(cwbn6pumkk4.OooOOOO());
            }
            if (z && OooO0OO2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                this.mWidgetcontainer.OooooOO(ConstraintWidget$DimensionBehaviour.FIXED);
                oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk5 = this.mWidgetcontainer;
                cwbn6pumkk5.OoooOOO(DxDJysLV5r(cwbn6pumkk5, 1));
                oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk6 = this.mWidgetcontainer;
                cwbn6pumkk6.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(cwbn6pumkk6.OooO0Oo());
            }
        }
        oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk7 = this.mWidgetcontainer;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = cwbn6pumkk7.OooOo0o[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.FIXED;
        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            int OooOOOO = cwbn6pumkk7.OooOOOO() + OooOOOo;
            this.mWidgetcontainer.DxDJysLV5r.OyIbF7L6XB.DxDJysLV5r(OooOOOO);
            this.mWidgetcontainer.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(OooOOOO - OooOOOo);
            OooO0OO();
            oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk8 = this.mWidgetcontainer;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = cwbn6pumkk8.OooOo0o[1];
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int OooO0Oo = cwbn6pumkk8.OooO0Oo() + OooOOo0;
                this.mWidgetcontainer.BsUTWEAMAI.OyIbF7L6XB.DxDJysLV5r(OooO0Oo);
                this.mWidgetcontainer.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(OooO0Oo - OooOOo0);
            }
            OooO0OO();
            z2 = true;
        } else {
            z2 = false;
        }
        Iterator<SJowARcXwM> it4 = this.mRuns.iterator();
        while (it4.hasNext()) {
            SJowARcXwM next = it4.next();
            if (next.Wja3o2vx62 != this.mWidgetcontainer || next.cWbN6pumKk) {
                next.BsUTWEAMAI();
            }
        }
        Iterator<SJowARcXwM> it5 = this.mRuns.iterator();
        while (true) {
            if (!it5.hasNext()) {
                z3 = true;
                break;
            }
            SJowARcXwM next2 = it5.next();
            if ((z2 || next2.Wja3o2vx62 != this.mWidgetcontainer) && (!next2.SJowARcXwM.OooO00o || ((!next2.OyIbF7L6XB.OooO00o && !(next2 instanceof OooO00o)) || (!next2.BsUTWEAMAI.OooO00o && !(next2 instanceof BsUTWEAMAI) && !(next2 instanceof OooO00o))))) {
                break;
            }
        }
        this.mWidgetcontainer.OoooOOo(OooO0OO);
        this.mWidgetcontainer.OooooOO(OooO0OO2);
        return z3;
    }

    public final int DxDJysLV5r(oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk, int i) {
        ArrayList arrayList;
        int i2;
        int i3;
        long j;
        float f;
        oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        int i4 = i;
        ArrayList arrayList2 = this.HISPj7KHQ7;
        int size = arrayList2.size();
        int i5 = 0;
        long j2 = 0;
        while (i5 < size) {
            SJowARcXwM sJowARcXwM = ((OooO0O0) arrayList2.get(i5)).HISPj7KHQ7;
            if (!(sJowARcXwM instanceof BsUTWEAMAI) ? i4 != 0 ? (sJowARcXwM instanceof androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk) : (sJowARcXwM instanceof BsUTWEAMAI) : ((BsUTWEAMAI) sJowARcXwM).R7N8DF4OVS == i4) {
                HISPj7KHQ7 hISPj7KHQ7 = (i4 == 0 ? cwbn6pumkk2.DxDJysLV5r : cwbn6pumkk2.BsUTWEAMAI).SJowARcXwM;
                HISPj7KHQ7 hISPj7KHQ72 = (i4 == 0 ? cwbn6pumkk2.DxDJysLV5r : cwbn6pumkk2.BsUTWEAMAI).OyIbF7L6XB;
                boolean contains = sJowARcXwM.SJowARcXwM.OooO0OO.contains(hISPj7KHQ7);
                HISPj7KHQ7 hISPj7KHQ73 = sJowARcXwM.OyIbF7L6XB;
                boolean contains2 = hISPj7KHQ73.OooO0OO.contains(hISPj7KHQ72);
                long OooO00o = sJowARcXwM.OooO00o();
                HISPj7KHQ7 hISPj7KHQ74 = sJowARcXwM.SJowARcXwM;
                if (!contains || !contains2) {
                    arrayList = arrayList2;
                    i3 = size;
                    i2 = i5;
                    j = contains ? Math.max(OooO0O0.Wja3o2vx62(hISPj7KHQ74, (long) hISPj7KHQ74.R7N8DF4OVS), ((long) hISPj7KHQ74.R7N8DF4OVS) + OooO00o) : contains2 ? Math.max(-OooO0O0.HISPj7KHQ7(hISPj7KHQ73, (long) hISPj7KHQ73.R7N8DF4OVS), ((long) (-hISPj7KHQ73.R7N8DF4OVS)) + OooO00o) : (sJowARcXwM.OooO00o() + ((long) hISPj7KHQ74.R7N8DF4OVS)) - ((long) hISPj7KHQ73.R7N8DF4OVS);
                } else {
                    long Wja3o2vx62 = OooO0O0.Wja3o2vx62(hISPj7KHQ74, 0);
                    ArrayList arrayList3 = arrayList2;
                    i3 = size;
                    long HISPj7KHQ72 = OooO0O0.HISPj7KHQ7(hISPj7KHQ73, 0);
                    long j3 = Wja3o2vx62 - OooO00o;
                    int i6 = hISPj7KHQ73.R7N8DF4OVS;
                    arrayList = arrayList3;
                    i2 = i5;
                    if (j3 >= ((long) (-i6))) {
                        j3 += (long) i6;
                    }
                    long j4 = (long) hISPj7KHQ74.R7N8DF4OVS;
                    long j5 = ((-HISPj7KHQ72) - OooO00o) - j4;
                    if (j5 >= j4) {
                        j5 -= j4;
                    }
                    R7N8DF4OVS r7n8df4ovs = sJowARcXwM.Wja3o2vx62;
                    if (i4 == 0) {
                        f = r7n8df4ovs.Oooo00o;
                    } else if (i4 == 1) {
                        f = r7n8df4ovs.Oooo0;
                    } else {
                        r7n8df4ovs.getClass();
                        f = -1.0f;
                    }
                    float f2 = (float) (f > 0.0f ? (long) ((((float) j3) / (1.0f - f)) + (((float) j5) / f)) : 0);
                    j = (((long) hISPj7KHQ74.R7N8DF4OVS) + ((((long) ((f2 * f) + 0.5f)) + OooO00o) + ((long) C2371HISPj7KHQ7.Wja3o2vx62(1.0f, f, f2, 0.5f)))) - ((long) hISPj7KHQ73.R7N8DF4OVS);
                }
            } else {
                arrayList = arrayList2;
                i3 = size;
                i2 = i5;
                j = 0;
            }
            j2 = Math.max(j2, j);
            i5 = i2 + 1;
            cwbn6pumkk2 = cwbn6pumkk;
            size = i3;
            arrayList2 = arrayList;
        }
        return (int) j2;
    }

    /* JADX WARNING: type inference failed for: r10v2, types: [oOOO0O0O.o000O0oO.OooO0O0, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r7, int r8, java.util.ArrayList r9, oOOO0O0O.o000O0oO.OooO0O0 r10) {
        /*
            r6 = this;
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM r7 = r7.DxDJysLV5r
            oOOO0O0O.o000O0oO.OooO0O0 r0 = r7.eyd3OXAZgV
            if (r0 != 0) goto L_0x00df
            oOOO0O0O.o000O0o0.cWbN6pumKk r0 = r6.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r1 = r0.DxDJysLV5r
            if (r7 == r1) goto L_0x00df
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r0 = r0.BsUTWEAMAI
            if (r7 != r0) goto L_0x0012
            goto L_0x00df
        L_0x0012:
            if (r10 != 0) goto L_0x0028
            oOOO0O0O.o000O0oO.OooO0O0 r10 = new oOOO0O0O.o000O0oO.OooO0O0
            r10.<init>()
            r0 = 0
            r10.HISPj7KHQ7 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.Wja3o2vx62 = r0
            r10.HISPj7KHQ7 = r7
            r9.add(r10)
        L_0x0028:
            r7.eyd3OXAZgV = r10
            java.util.ArrayList r0 = r10.Wja3o2vx62
            r0.add(r7)
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = r7.SJowARcXwM
            java.util.ArrayList r1 = r0.OooO0O0
            java.util.Iterator r1 = r1.iterator()
        L_0x0037:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x004d
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o000O0oO.R7N8DF4OVS r2 = (oOOO0O0O.o000O0oO.R7N8DF4OVS) r2
            boolean r3 = r2 instanceof androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7
            if (r3 == 0) goto L_0x0037
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r2 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r2
            r6.HISPj7KHQ7(r2, r8, r9, r10)
            goto L_0x0037
        L_0x004d:
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r1 = r7.OyIbF7L6XB
            java.util.ArrayList r2 = r1.OooO0O0
            java.util.Iterator r2 = r2.iterator()
        L_0x0055:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x006b
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000O0oO.R7N8DF4OVS r3 = (oOOO0O0O.o000O0oO.R7N8DF4OVS) r3
            boolean r4 = r3 instanceof androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7
            if (r4 == 0) goto L_0x0055
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r3
            r6.HISPj7KHQ7(r3, r8, r9, r10)
            goto L_0x0055
        L_0x006b:
            r2 = 1
            if (r8 != r2) goto L_0x0093
            boolean r3 = r7 instanceof androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk
            if (r3 == 0) goto L_0x0093
            r3 = r7
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r3 = (androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk) r3
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = r3.OooO0O0
            java.util.ArrayList r3 = r3.OooO0O0
            java.util.Iterator r3 = r3.iterator()
        L_0x007d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0093
            java.lang.Object r4 = r3.next()
            oOOO0O0O.o000O0oO.R7N8DF4OVS r4 = (oOOO0O0O.o000O0oO.R7N8DF4OVS) r4
            boolean r5 = r4 instanceof androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7
            if (r5 == 0) goto L_0x007d
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r4
            r6.HISPj7KHQ7(r4, r8, r9, r10)
            goto L_0x007d
        L_0x0093:
            java.util.ArrayList r0 = r0.OooO0OO
            java.util.Iterator r0 = r0.iterator()
        L_0x0099:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00a9
            java.lang.Object r3 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r3 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r3
            r6.HISPj7KHQ7(r3, r8, r9, r10)
            goto L_0x0099
        L_0x00a9:
            java.util.ArrayList r0 = r1.OooO0OO
            java.util.Iterator r0 = r0.iterator()
        L_0x00af:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00bf
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r1 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r1
            r6.HISPj7KHQ7(r1, r8, r9, r10)
            goto L_0x00af
        L_0x00bf:
            if (r8 != r2) goto L_0x00df
            boolean r0 = r7 instanceof androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk
            if (r0 == 0) goto L_0x00df
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r7 = (androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk) r7
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r7 = r7.OooO0O0
            java.util.ArrayList r7 = r7.OooO0OO
            java.util.Iterator r7 = r7.iterator()
        L_0x00cf:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x00df
            java.lang.Object r0 = r7.next()
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r0 = (androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7) r0
            r6.HISPj7KHQ7(r0, r8, r9, r10)
            goto L_0x00cf
        L_0x00df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0oO.cWbN6pumKk.HISPj7KHQ7(androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7, int, java.util.ArrayList, oOOO0O0O.o000O0oO.OooO0O0):void");
    }

    public final void OooO00o() {
        this.mNeedRedoMeasures = true;
    }

    public final void OooO0O0(R7N8DF4OVS r7n8df4ovs, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i2) {
        Wja3o2vx62 wja3o2vx62 = this.mMeasure;
        wja3o2vx62.HISPj7KHQ7 = constraintWidget$DimensionBehaviour;
        wja3o2vx62.Wja3o2vx62 = constraintWidget$DimensionBehaviour2;
        wja3o2vx62.eyd3OXAZgV = i;
        wja3o2vx62.DxDJysLV5r = i2;
        ((oOOO0O0O.o000O.cWbN6pumKk) this.mMeasurer).Wja3o2vx62(r7n8df4ovs, wja3o2vx62);
        r7n8df4ovs.Oooooo0(this.mMeasure.BsUTWEAMAI);
        r7n8df4ovs.OoooOOO(this.mMeasure.R7N8DF4OVS);
        r7n8df4ovs.o000oOoO(this.mMeasure.SJowARcXwM);
        r7n8df4ovs.Oooo(this.mMeasure.cWbN6pumKk);
    }

    public final void OooO0OO() {
        C1410HISPj7KHQ7 hISPj7KHQ7;
        Iterator it2 = this.mWidgetcontainer.OoooO00.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            if (!r7n8df4ovs.HISPj7KHQ7) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
                boolean z = false;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i = r7n8df4ovs.OooO00o;
                int i2 = r7n8df4ovs.OooO0O0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                boolean z2 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i == 1);
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1)) {
                    z = true;
                }
                Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI;
                boolean z3 = wja3o2vx62.OooO00o;
                Wja3o2vx62 wja3o2vx622 = r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI;
                boolean z4 = wja3o2vx622.OooO00o;
                if (z3 && z4) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                    OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour4, wja3o2vx62.cWbN6pumKk, constraintWidget$DimensionBehaviour4, wja3o2vx622.cWbN6pumKk);
                    r7n8df4ovs.HISPj7KHQ7 = true;
                } else if (z3 && z) {
                    OooO0O0(r7n8df4ovs, ConstraintWidget$DimensionBehaviour.FIXED, wja3o2vx62.cWbN6pumKk, constraintWidget$DimensionBehaviour3, wja3o2vx622.cWbN6pumKk);
                    if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.OooO0Oo = r7n8df4ovs.OooO0Oo();
                    } else {
                        r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                        r7n8df4ovs.HISPj7KHQ7 = true;
                    }
                } else if (z4 && z2) {
                    OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour3, wja3o2vx62.cWbN6pumKk, ConstraintWidget$DimensionBehaviour.FIXED, wja3o2vx622.cWbN6pumKk);
                    if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.OooO0Oo = r7n8df4ovs.OooOOOO();
                    } else {
                        r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                        r7n8df4ovs.HISPj7KHQ7 = true;
                    }
                }
                if (r7n8df4ovs.HISPj7KHQ7 && (hISPj7KHQ7 = r7n8df4ovs.BsUTWEAMAI.OooO0OO) != null) {
                    hISPj7KHQ7.DxDJysLV5r(r7n8df4ovs.OooOooo);
                }
            }
        }
    }

    public final void OooO0Oo(eyd3OXAZgV eyd3oxazgv) {
        this.mMeasurer = eyd3oxazgv;
    }

    public final void OyIbF7L6XB() {
        this.mNeedBuildGraph = true;
    }

    public final void R7N8DF4OVS() {
        if (this.mNeedBuildGraph) {
            Iterator it2 = this.mWidgetcontainer.OoooO00.iterator();
            while (it2.hasNext()) {
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
                r7n8df4ovs.SJowARcXwM();
                r7n8df4ovs.HISPj7KHQ7 = false;
                BsUTWEAMAI bsUTWEAMAI = r7n8df4ovs.DxDJysLV5r;
                bsUTWEAMAI.BsUTWEAMAI.OooO00o = false;
                bsUTWEAMAI.cWbN6pumKk = false;
                bsUTWEAMAI.OooO0o0();
                androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk cwbn6pumkk = r7n8df4ovs.BsUTWEAMAI;
                cwbn6pumkk.BsUTWEAMAI.OooO00o = false;
                cwbn6pumkk.cWbN6pumKk = false;
                cwbn6pumkk.OooO0Oo();
            }
            this.mWidgetcontainer.SJowARcXwM();
            oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk2 = this.mWidgetcontainer;
            cwbn6pumkk2.HISPj7KHQ7 = false;
            BsUTWEAMAI bsUTWEAMAI2 = cwbn6pumkk2.DxDJysLV5r;
            bsUTWEAMAI2.BsUTWEAMAI.OooO00o = false;
            bsUTWEAMAI2.cWbN6pumKk = false;
            bsUTWEAMAI2.OooO0o0();
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk cwbn6pumkk3 = this.mWidgetcontainer.BsUTWEAMAI;
            cwbn6pumkk3.BsUTWEAMAI.OooO00o = false;
            cwbn6pumkk3.cWbN6pumKk = false;
            cwbn6pumkk3.OooO0Oo();
            eyd3OXAZgV();
        }
        Wja3o2vx62(this.mContainer);
        oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk4 = this.mWidgetcontainer;
        cwbn6pumkk4.OooOoo = 0;
        cwbn6pumkk4.OooOooO = 0;
        cwbn6pumkk4.DxDJysLV5r.SJowARcXwM.DxDJysLV5r(0);
        this.mWidgetcontainer.BsUTWEAMAI.SJowARcXwM.DxDJysLV5r(0);
    }

    public final void SJowARcXwM(SJowARcXwM sJowARcXwM, int i, ArrayList arrayList) {
        HISPj7KHQ7 hISPj7KHQ7;
        Iterator it2 = sJowARcXwM.SJowARcXwM.OooO0O0.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            hISPj7KHQ7 = sJowARcXwM.OyIbF7L6XB;
            if (!hasNext) {
                break;
            }
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            if (r7n8df4ovs instanceof HISPj7KHQ7) {
                HISPj7KHQ7((HISPj7KHQ7) r7n8df4ovs, i, arrayList, (OooO0O0) null);
            } else if (r7n8df4ovs instanceof SJowARcXwM) {
                HISPj7KHQ7(((SJowARcXwM) r7n8df4ovs).SJowARcXwM, i, arrayList, (OooO0O0) null);
            }
        }
        Iterator it3 = hISPj7KHQ7.OooO0O0.iterator();
        while (it3.hasNext()) {
            R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) it3.next();
            if (r7n8df4ovs2 instanceof HISPj7KHQ7) {
                HISPj7KHQ7((HISPj7KHQ7) r7n8df4ovs2, i, arrayList, (OooO0O0) null);
            } else if (r7n8df4ovs2 instanceof SJowARcXwM) {
                HISPj7KHQ7(((SJowARcXwM) r7n8df4ovs2).OyIbF7L6XB, i, arrayList, (OooO0O0) null);
            }
        }
        if (i == 1) {
            Iterator it4 = ((androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk) sJowARcXwM).OooO0O0.OooO0O0.iterator();
            while (it4.hasNext()) {
                R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) it4.next();
                if (r7n8df4ovs3 instanceof HISPj7KHQ7) {
                    HISPj7KHQ7((HISPj7KHQ7) r7n8df4ovs3, i, arrayList, (OooO0O0) null);
                }
            }
        }
    }

    public final void Wja3o2vx62(oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        int i;
        oOOO0O0O.o000O0o0.cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Iterator it2 = cwbn6pumkk2.OoooO00.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = r7n8df4ovs.OooOo0o;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr[1];
            if (r7n8df4ovs.OooOOO() == 8) {
                r7n8df4ovs.HISPj7KHQ7 = true;
            } else {
                float f = r7n8df4ovs.OooO0o;
                if (f < 1.0f && constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    r7n8df4ovs.OooO00o = 2;
                }
                float f2 = r7n8df4ovs.OooO;
                if (f2 < 1.0f && constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    r7n8df4ovs.OooO0O0 = 2;
                }
                if (r7n8df4ovs.OooOoOO > 0.0f) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7 && (constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        r7n8df4ovs.OooO00o = 3;
                    } else if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7 && (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        r7n8df4ovs.OooO0O0 = 3;
                    } else if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7 && constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) {
                        if (r7n8df4ovs.OooO00o == 0) {
                            r7n8df4ovs.OooO00o = 3;
                        }
                        if (r7n8df4ovs.OooO0O0 == 0) {
                            r7n8df4ovs.OooO0O0 = 3;
                        }
                    }
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                DxDJysLV5r dxDJysLV5r = r7n8df4ovs.OooOOOO;
                DxDJysLV5r dxDJysLV5r2 = r7n8df4ovs.OooOOO0;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour8 && r7n8df4ovs.OooO00o == 1 && (dxDJysLV5r2.eyd3OXAZgV == null || dxDJysLV5r.eyd3OXAZgV == null)) {
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                DxDJysLV5r dxDJysLV5r3 = r7n8df4ovs.OooOOOo;
                DxDJysLV5r dxDJysLV5r4 = r7n8df4ovs.OooOOO;
                if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour8 && r7n8df4ovs.OooO0O0 == 1 && (dxDJysLV5r4.eyd3OXAZgV == null || dxDJysLV5r3.eyd3OXAZgV == null)) {
                    constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviour6;
                BsUTWEAMAI bsUTWEAMAI = r7n8df4ovs.DxDJysLV5r;
                bsUTWEAMAI.DxDJysLV5r = constraintWidget$DimensionBehaviour5;
                int i2 = r7n8df4ovs.OooO00o;
                bsUTWEAMAI.HISPj7KHQ7 = i2;
                androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk cwbn6pumkk3 = r7n8df4ovs.BsUTWEAMAI;
                cwbn6pumkk3.DxDJysLV5r = constraintWidget$DimensionBehaviour9;
                int i3 = r7n8df4ovs.OooO0O0;
                cwbn6pumkk3.HISPj7KHQ7 = i3;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if ((constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10 || constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour9 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT)) {
                    int OooOOOO = r7n8df4ovs.OooOOOO();
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour10) {
                        int OooOOOO2 = (cwbn6pumkk.OooOOOO() - dxDJysLV5r2.DxDJysLV5r) - dxDJysLV5r.DxDJysLV5r;
                        OooOOOO = OooOOOO2;
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    int OooO0Oo = r7n8df4ovs.OooO0Oo();
                    if (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour10) {
                        int OooO0Oo2 = (cwbn6pumkk.OooO0Oo() - dxDJysLV5r4.DxDJysLV5r) - dxDJysLV5r3.DxDJysLV5r;
                        constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
                        i = OooO0Oo2;
                    } else {
                        i = OooO0Oo;
                    }
                    OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour5, OooOOOO, constraintWidget$DimensionBehaviour9, i);
                    r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                    r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                    r7n8df4ovs.HISPj7KHQ7 = true;
                } else {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = cwbn6pumkk2.OooOo0o;
                    DxDJysLV5r[] dxDJysLV5rArr = r7n8df4ovs.OooOo0;
                    if (constraintWidget$DimensionBehaviour5 != constraintWidget$DimensionBehaviour8 || (constraintWidget$DimensionBehaviour9 != (constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour9 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour9;
                    } else if (i2 == 3) {
                        if (constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour4) {
                            OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour4, 0);
                        }
                        int OooO0Oo3 = r7n8df4ovs.OooO0Oo();
                        int i4 = (int) ((((float) OooO0Oo3) * r7n8df4ovs.OooOoOO) + 0.5f);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.FIXED;
                        OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour11, i4, constraintWidget$DimensionBehaviour11, OooO0Oo3);
                        r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                        r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                        r7n8df4ovs.HISPj7KHQ7 = true;
                    } else if (i2 == 1) {
                        OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour9, 0);
                        r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.OooO0Oo = r7n8df4ovs.OooOOOO();
                    } else {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour9;
                        if (i2 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = constraintWidget$DimensionBehaviourArr2[0];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour13 || constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour10) {
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour13;
                                OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour14, (int) ((f * ((float) cwbn6pumkk.OooOOOO())) + 0.5f), constraintWidget$DimensionBehaviour, r7n8df4ovs.OooO0Oo());
                                r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                                r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                                r7n8df4ovs.HISPj7KHQ7 = true;
                            }
                        } else if (dxDJysLV5rArr[0].eyd3OXAZgV == null || dxDJysLV5rArr[1].eyd3OXAZgV == null) {
                            OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour, 0);
                            r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                            r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                            r7n8df4ovs.HISPj7KHQ7 = true;
                        }
                    }
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour8 && (constraintWidget$DimensionBehaviour5 == (constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        if (i3 == 3) {
                            if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) {
                                OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour3, 0, constraintWidget$DimensionBehaviour3, 0);
                            }
                            int OooOOOO3 = r7n8df4ovs.OooOOOO();
                            float f3 = r7n8df4ovs.OooOoOO;
                            if (r7n8df4ovs.OooOoo0 == -1) {
                                f3 = 1.0f / f3;
                            }
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = ConstraintWidget$DimensionBehaviour.FIXED;
                            OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour15, OooOOOO3, constraintWidget$DimensionBehaviour15, (int) ((((float) OooOOOO3) * f3) + 0.5f));
                            r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                            r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                            r7n8df4ovs.HISPj7KHQ7 = true;
                        } else if (i3 == 1) {
                            OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour3, 0);
                            r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.OooO0Oo = r7n8df4ovs.OooO0Oo();
                        } else if (i3 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = constraintWidget$DimensionBehaviourArr2[1];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour16 == constraintWidget$DimensionBehaviour17 || constraintWidget$DimensionBehaviour16 == constraintWidget$DimensionBehaviour10) {
                                OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour5, r7n8df4ovs.OooOOOO(), constraintWidget$DimensionBehaviour17, (int) ((f2 * ((float) cwbn6pumkk.OooO0Oo())) + 0.5f));
                                r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                                r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                                r7n8df4ovs.HISPj7KHQ7 = true;
                            }
                        } else if (dxDJysLV5rArr[2].eyd3OXAZgV == null || dxDJysLV5rArr[3].eyd3OXAZgV == null) {
                            OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour3, 0, constraintWidget$DimensionBehaviour, 0);
                            r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                            r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                            r7n8df4ovs.HISPj7KHQ7 = true;
                        }
                    }
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour8 && constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour8) {
                        if (i2 == 1 || i3 == 1) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            OooO0O0(r7n8df4ovs, constraintWidget$DimensionBehaviour18, 0, constraintWidget$DimensionBehaviour18, 0);
                            r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.OooO0Oo = r7n8df4ovs.OooOOOO();
                            r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.OooO0Oo = r7n8df4ovs.OooO0Oo();
                        } else if (i3 == 2 && i2 == 2 && constraintWidget$DimensionBehaviourArr2[0] == (constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.FIXED) && constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour2) {
                            R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = constraintWidget$DimensionBehaviour2;
                            OooO0O0(r7n8df4ovs2, constraintWidget$DimensionBehaviour19, (int) ((f * ((float) cwbn6pumkk.OooOOOO())) + 0.5f), constraintWidget$DimensionBehaviour2, (int) ((f2 * ((float) cwbn6pumkk.OooO0Oo())) + 0.5f));
                            r7n8df4ovs.DxDJysLV5r.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooOOOO());
                            r7n8df4ovs.BsUTWEAMAI.BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs.OooO0Oo());
                            r7n8df4ovs.HISPj7KHQ7 = true;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x013e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cWbN6pumKk(int r10, boolean r11) {
        /*
            r9 = this;
            oOOO0O0O.o000O0o0.cWbN6pumKk r0 = r9.mWidgetcontainer
            r1 = 0
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = r0.OooO0OO(r1)
            oOOO0O0O.o000O0o0.cWbN6pumKk r2 = r9.mWidgetcontainer
            r3 = 1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = r2.OooO0OO(r3)
            oOOO0O0O.o000O0o0.cWbN6pumKk r4 = r9.mWidgetcontainer
            int r4 = r4.OooOOOo()
            oOOO0O0O.o000O0o0.cWbN6pumKk r5 = r9.mWidgetcontainer
            int r5 = r5.OooOOo0()
            if (r11 == 0) goto L_0x0088
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r0 == r6) goto L_0x0022
            if (r2 != r6) goto L_0x0088
        L_0x0022:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM> r6 = r9.mRuns
            java.util.Iterator r6 = r6.iterator()
        L_0x0028:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x003f
            java.lang.Object r7 = r6.next()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM r7 = (androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM) r7
            int r8 = r7.R7N8DF4OVS
            if (r8 != r10) goto L_0x0028
            boolean r7 = r7.OooO0O0()
            if (r7 != 0) goto L_0x0028
            r11 = r1
        L_0x003f:
            if (r10 != 0) goto L_0x0065
            if (r11 == 0) goto L_0x0088
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r0 != r11) goto L_0x0088
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r11.OoooOOo(r6)
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            int r6 = r9.DxDJysLV5r(r11, r1)
            r11.Oooooo0(r6)
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r6 = r11.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r6.BsUTWEAMAI
            int r11 = r11.OooOOOO()
            r6.DxDJysLV5r(r11)
            goto L_0x0088
        L_0x0065:
            if (r11 == 0) goto L_0x0088
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r2 != r11) goto L_0x0088
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r11.OooooOO(r6)
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            int r6 = r9.DxDJysLV5r(r11, r3)
            r11.OoooOOO(r6)
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r6 = r11.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r6 = r6.BsUTWEAMAI
            int r11 = r11.OooO0Oo()
            r6.DxDJysLV5r(r11)
        L_0x0088:
            if (r10 != 0) goto L_0x00b2
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r5 = r11.OooOo0o
            r5 = r5[r1]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            if (r5 == r6) goto L_0x0098
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            if (r5 != r6) goto L_0x00c1
        L_0x0098:
            int r11 = r11.OooOOOO()
            int r11 = r11 + r4
            oOOO0O0O.o000O0o0.cWbN6pumKk r5 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r5 = r5.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r5 = r5.OyIbF7L6XB
            r5.DxDJysLV5r(r11)
            oOOO0O0O.o000O0o0.cWbN6pumKk r5 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.BsUTWEAMAI r5 = r5.DxDJysLV5r
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r5 = r5.BsUTWEAMAI
            int r11 = r11 - r4
            r5.DxDJysLV5r(r11)
        L_0x00b0:
            r11 = r3
            goto L_0x00dc
        L_0x00b2:
            oOOO0O0O.o000O0o0.cWbN6pumKk r11 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r11.OooOo0o
            r4 = r4[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            if (r4 == r6) goto L_0x00c3
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            if (r4 != r6) goto L_0x00c1
            goto L_0x00c3
        L_0x00c1:
            r11 = r1
            goto L_0x00dc
        L_0x00c3:
            int r11 = r11.OooO0Oo()
            int r11 = r11 + r5
            oOOO0O0O.o000O0o0.cWbN6pumKk r4 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r4 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r4 = r4.OyIbF7L6XB
            r4.DxDJysLV5r(r11)
            oOOO0O0O.o000O0o0.cWbN6pumKk r4 = r9.mWidgetcontainer
            androidx.constraintlayout.core.widgets.analyzer.cWbN6pumKk r4 = r4.BsUTWEAMAI
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r4 = r4.BsUTWEAMAI
            int r11 = r11 - r5
            r4.DxDJysLV5r(r11)
            goto L_0x00b0
        L_0x00dc:
            r9.OooO0OO()
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM> r4 = r9.mRuns
            java.util.Iterator r4 = r4.iterator()
        L_0x00e5:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0105
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM r5 = (androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM) r5
            int r6 = r5.R7N8DF4OVS
            if (r6 == r10) goto L_0x00f6
            goto L_0x00e5
        L_0x00f6:
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r5.Wja3o2vx62
            oOOO0O0O.o000O0o0.cWbN6pumKk r7 = r9.mWidgetcontainer
            if (r6 != r7) goto L_0x0101
            boolean r6 = r5.cWbN6pumKk
            if (r6 != 0) goto L_0x0101
            goto L_0x00e5
        L_0x0101:
            r5.BsUTWEAMAI()
            goto L_0x00e5
        L_0x0105:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM> r4 = r9.mRuns
            java.util.Iterator r4 = r4.iterator()
        L_0x010b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x013e
            java.lang.Object r5 = r4.next()
            androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM r5 = (androidx.constraintlayout.core.widgets.analyzer.SJowARcXwM) r5
            int r6 = r5.R7N8DF4OVS
            if (r6 == r10) goto L_0x011c
            goto L_0x010b
        L_0x011c:
            if (r11 != 0) goto L_0x0125
            oOOO0O0O.o000O0o0.R7N8DF4OVS r6 = r5.Wja3o2vx62
            oOOO0O0O.o000O0o0.cWbN6pumKk r7 = r9.mWidgetcontainer
            if (r6 != r7) goto L_0x0125
            goto L_0x010b
        L_0x0125:
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r6 = r5.SJowARcXwM
            boolean r6 = r6.OooO00o
            if (r6 != 0) goto L_0x012c
            goto L_0x013f
        L_0x012c:
            androidx.constraintlayout.core.widgets.analyzer.HISPj7KHQ7 r6 = r5.OyIbF7L6XB
            boolean r6 = r6.OooO00o
            if (r6 != 0) goto L_0x0133
            goto L_0x013f
        L_0x0133:
            boolean r6 = r5 instanceof oOOO0O0O.o000O0oO.BsUTWEAMAI
            if (r6 != 0) goto L_0x010b
            androidx.constraintlayout.core.widgets.analyzer.Wja3o2vx62 r5 = r5.BsUTWEAMAI
            boolean r5 = r5.OooO00o
            if (r5 != 0) goto L_0x010b
            goto L_0x013f
        L_0x013e:
            r1 = r3
        L_0x013f:
            oOOO0O0O.o000O0o0.cWbN6pumKk r10 = r9.mWidgetcontainer
            r10.OoooOOo(r0)
            oOOO0O0O.o000O0o0.cWbN6pumKk r10 = r9.mWidgetcontainer
            r10.OooooOO(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0oO.cWbN6pumKk.cWbN6pumKk(int, boolean):boolean");
    }

    public final void eyd3OXAZgV() {
        ArrayList<SJowARcXwM> arrayList = this.mRuns;
        arrayList.clear();
        this.mContainer.DxDJysLV5r.R7N8DF4OVS();
        this.mContainer.BsUTWEAMAI.R7N8DF4OVS();
        arrayList.add(this.mContainer.DxDJysLV5r);
        arrayList.add(this.mContainer.BsUTWEAMAI);
        Iterator it2 = this.mContainer.OoooO00.iterator();
        HashSet hashSet = null;
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            if (r7n8df4ovs instanceof OooO0O0) {
                SJowARcXwM sJowARcXwM = new SJowARcXwM(r7n8df4ovs);
                r7n8df4ovs.DxDJysLV5r.R7N8DF4OVS();
                r7n8df4ovs.BsUTWEAMAI.R7N8DF4OVS();
                sJowARcXwM.R7N8DF4OVS = ((OooO0O0) r7n8df4ovs).ooOO();
                arrayList.add(sJowARcXwM);
            } else {
                if (r7n8df4ovs.OooOoO()) {
                    if (r7n8df4ovs.Wja3o2vx62 == null) {
                        r7n8df4ovs.Wja3o2vx62 = new BsUTWEAMAI(r7n8df4ovs, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(r7n8df4ovs.Wja3o2vx62);
                } else {
                    arrayList.add(r7n8df4ovs.DxDJysLV5r);
                }
                if (r7n8df4ovs.OooOoo0()) {
                    if (r7n8df4ovs.eyd3OXAZgV == null) {
                        r7n8df4ovs.eyd3OXAZgV = new BsUTWEAMAI(r7n8df4ovs, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(r7n8df4ovs.eyd3OXAZgV);
                } else {
                    arrayList.add(r7n8df4ovs.BsUTWEAMAI);
                }
                if (r7n8df4ovs instanceof OooO0OO) {
                    arrayList.add(new SJowARcXwM(r7n8df4ovs));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<SJowARcXwM> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            it3.next().R7N8DF4OVS();
        }
        Iterator<SJowARcXwM> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            SJowARcXwM next = it4.next();
            if (next.Wja3o2vx62 != this.mContainer) {
                next.DxDJysLV5r();
            }
        }
        ArrayList arrayList2 = this.HISPj7KHQ7;
        arrayList2.clear();
        SJowARcXwM(this.mWidgetcontainer.DxDJysLV5r, 0, arrayList2);
        SJowARcXwM(this.mWidgetcontainer.BsUTWEAMAI, 1, arrayList2);
        this.mNeedBuildGraph = false;
    }
}
