package oOOO0O0O.o000O0oO;

import java.util.ArrayList;
import oOOO0O0O.o000O0o0.DxDJysLV5r;
import oOOO0O0O.o000O0o0.OooO0O0;
import oOOO0O0O.o000O0o0.OooO0OO;
import oOOO0O0O.o000O0o0.R7N8DF4OVS;

public abstract class OyIbF7L6XB {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_GROUPING = false;
    private static final boolean FORCE_USE = true;

    public static OooO0OO HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, int i, ArrayList arrayList, OooO0OO oooO0OO) {
        int i2;
        int i3 = i == 0 ? r7n8df4ovs.Oooo0oo : r7n8df4ovs.Oooo;
        int i4 = 0;
        if (i3 != -1 && (oooO0OO == null || i3 != oooO0OO.Wja3o2vx62)) {
            int i5 = 0;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                OooO0OO oooO0OO2 = (OooO0OO) arrayList.get(i5);
                if (oooO0OO2.Wja3o2vx62 == i3) {
                    if (oooO0OO != null) {
                        oooO0OO.eyd3OXAZgV(i, oooO0OO2);
                        arrayList.remove(oooO0OO);
                    }
                    oooO0OO = oooO0OO2;
                } else {
                    i5++;
                }
            }
        } else if (i3 != -1) {
            return oooO0OO;
        }
        if (oooO0OO == null) {
            if (r7n8df4ovs instanceof OooO0OO) {
                OooO0OO oooO0OO3 = (OooO0OO) r7n8df4ovs;
                int i6 = 0;
                while (true) {
                    if (i6 >= oooO0OO3.OoooO0) {
                        i2 = -1;
                        break;
                    }
                    R7N8DF4OVS r7n8df4ovs2 = oooO0OO3.OoooO00[i6];
                    if ((i == 0 && (i2 = r7n8df4ovs2.Oooo0oo) != -1) || (i == 1 && (i2 = r7n8df4ovs2.Oooo) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i2 != -1) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= arrayList.size()) {
                            break;
                        }
                        OooO0OO oooO0OO4 = (OooO0OO) arrayList.get(i7);
                        if (oooO0OO4.Wja3o2vx62 == i2) {
                            oooO0OO = oooO0OO4;
                            break;
                        }
                        i7++;
                    }
                }
            }
            if (oooO0OO == null) {
                oooO0OO = new OooO0OO(i);
            }
            arrayList.add(oooO0OO);
        }
        ArrayList arrayList2 = oooO0OO.HISPj7KHQ7;
        if (!arrayList2.contains(r7n8df4ovs)) {
            arrayList2.add(r7n8df4ovs);
            if (r7n8df4ovs instanceof OooO0O0) {
                OooO0O0 oooO0O0 = (OooO0O0) r7n8df4ovs;
                DxDJysLV5r o0OoOo0 = oooO0O0.o0OoOo0();
                if (oooO0O0.ooOO() == 0) {
                    i4 = 1;
                }
                o0OoOo0.eyd3OXAZgV(i4, arrayList, oooO0OO);
            }
            int i8 = oooO0OO.Wja3o2vx62;
            if (i == 0) {
                r7n8df4ovs.Oooo0oo = i8;
                r7n8df4ovs.OooOOO0.eyd3OXAZgV(i, arrayList, oooO0OO);
                r7n8df4ovs.OooOOOO.eyd3OXAZgV(i, arrayList, oooO0OO);
            } else {
                r7n8df4ovs.Oooo = i8;
                r7n8df4ovs.OooOOO.eyd3OXAZgV(i, arrayList, oooO0OO);
                r7n8df4ovs.OooOOo0.eyd3OXAZgV(i, arrayList, oooO0OO);
                r7n8df4ovs.OooOOOo.eyd3OXAZgV(i, arrayList, oooO0OO);
            }
            r7n8df4ovs.OooOo00.eyd3OXAZgV(i, arrayList, oooO0OO);
        }
        return oooO0OO;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r3 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean Wja3o2vx62(androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8) {
        /*
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.FIXED
            r1 = 1
            r2 = 0
            if (r7 == r0) goto L_0x0013
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r7 == r3) goto L_0x0013
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            if (r7 != r4) goto L_0x0011
            if (r5 == r3) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r5 = r2
            goto L_0x0014
        L_0x0013:
            r5 = r1
        L_0x0014:
            if (r8 == r0) goto L_0x0023
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r7 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.WRAP_CONTENT
            if (r8 == r7) goto L_0x0023
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_PARENT
            if (r8 != r0) goto L_0x0021
            if (r6 == r7) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r6 = r2
            goto L_0x0024
        L_0x0023:
            r6 = r1
        L_0x0024:
            if (r5 != 0) goto L_0x002a
            if (r6 == 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            return r2
        L_0x002a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O0oO.OyIbF7L6XB.Wja3o2vx62(androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour):boolean");
    }
}
