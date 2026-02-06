package oOOO0O0O.OooOO0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import oOOO0O0O.OooO.C0382OooOOo0;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooOO0.OooOOo  reason: case insensitive filesystem */
public abstract class C0410OooOOo {
    private static final int[] INVERSE_OPS = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8};
    private static final C0417OooOoO0 PLATFORM_IMPL = new Object();
    private static final C0417OooOoO0 SUPPORT_IMPL;

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OooOO0.OooOoO0, java.lang.Object] */
    static {
        C0417OooOoO0 oooOoO0 = null;
        try {
            oooOoO0 = C0382OooOOo0.class.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        SUPPORT_IMPL = oooOoO0;
    }

    public static C0450Wja3o2vx62 BsUTWEAMAI(C0450Wja3o2vx62 wja3o2vx62, Object obj, C0411OooOOo0 oooOOo0) {
        if (wja3o2vx62.isEmpty() || obj == null) {
            wja3o2vx62.clear();
            return null;
        }
        cWbN6pumKk cwbn6pumkk = oooOOo0.HISPj7KHQ7;
        C0450Wja3o2vx62 wja3o2vx622 = new C0450Wja3o2vx62();
        C0417OooOoO0.SJowARcXwM(wja3o2vx622, cwbn6pumkk.BsUTWEAMAI());
        eyd3OXAZgV eyd3oxazgv = oooOOo0.eyd3OXAZgV;
        wja3o2vx622.HISPj7KHQ7(oooOOo0.Wja3o2vx62 ? eyd3oxazgv.OooO0oo : eyd3oxazgv.OooO0oO);
        wja3o2vx62.HISPj7KHQ7(wja3o2vx622.keySet());
        return wja3o2vx622;
    }

    public static C0450Wja3o2vx62 DxDJysLV5r(C0450Wja3o2vx62 wja3o2vx62, Object obj, C0411OooOOo0 oooOOo0) {
        View BsUTWEAMAI = oooOOo0.DxDJysLV5r.BsUTWEAMAI();
        if (wja3o2vx62.isEmpty() || obj == null || BsUTWEAMAI == null) {
            wja3o2vx62.clear();
            return null;
        }
        C0450Wja3o2vx62 wja3o2vx622 = new C0450Wja3o2vx62();
        C0417OooOoO0.SJowARcXwM(wja3o2vx622, BsUTWEAMAI);
        eyd3OXAZgV eyd3oxazgv = oooOOo0.R7N8DF4OVS;
        ArrayList arrayList = oooOOo0.BsUTWEAMAI ? eyd3oxazgv.OooO0oO : eyd3oxazgv.OooO0oo;
        if (arrayList != null) {
            wja3o2vx622.HISPj7KHQ7(arrayList);
            wja3o2vx622.HISPj7KHQ7(wja3o2vx62.values());
        }
        OyIbF7L6XB(wja3o2vx62, wja3o2vx622);
        return wja3o2vx622;
    }

    public static void HISPj7KHQ7(ArrayList arrayList, C0450Wja3o2vx62 wja3o2vx62, Collection collection) {
        for (int size = wja3o2vx62.size() - 1; size >= 0; size--) {
            View view = (View) wja3o2vx62.valueAt(size);
            if (collection.contains(C0456R7N8DF4OVS.Wja3o2vx62(view))) {
                arrayList.add(view);
            }
        }
    }

    public static void OooO00o(C0417OooOoO0 oooOoO0, Object obj, Object obj2, C0450Wja3o2vx62 wja3o2vx62, boolean z, eyd3OXAZgV eyd3oxazgv) {
        ArrayList arrayList = eyd3oxazgv.OooO0oO;
        if (arrayList != null && !arrayList.isEmpty()) {
            View view = (View) wja3o2vx62.get((String) (z ? eyd3oxazgv.OooO0oo : eyd3oxazgv.OooO0oO).get(0));
            oooOoO0.OooO0oO(view, obj);
            if (obj2 != null) {
                oooOoO0.OooO0oO(view, obj2);
            }
        }
    }

    public static void OooO0O0(int i, ArrayList arrayList) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((View) arrayList.get(size)).setVisibility(i);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0271 A[LOOP:6: B:120:0x026f->B:121:0x0271, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x02a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooO0OO(android.supportv1.v4.app.Wja3o2vx62 r39, java.util.ArrayList r40, java.util.ArrayList r41, int r42, int r43, boolean r44) {
        /*
            r0 = r39
            r1 = r40
            r2 = r41
            r3 = r44
            r5 = 0
            int r6 = r0.o0000o0O
            r7 = 1
            if (r6 >= r7) goto L_0x000f
            return
        L_0x000f:
            android.util.SparseArray r6 = new android.util.SparseArray
            r6.<init>()
            r9 = r42
            r8 = r43
        L_0x0018:
            if (r9 >= r8) goto L_0x0064
            java.lang.Object r10 = r1.get(r9)
            oOOO0O0O.OooOO0.eyd3OXAZgV r10 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r10
            java.lang.Object r11 = r2.get(r9)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x004c
            android.supportv1.v4.app.Wja3o2vx62 r11 = r10.OooO00o
            oOOO0O0O.OooOO0.OooOO0 r11 = r11.o0000OoO
            boolean r11 = r11.eyd3OXAZgV()
            if (r11 != 0) goto L_0x0037
            goto L_0x0062
        L_0x0037:
            java.util.ArrayList r11 = r10.OooO0OO
            int r12 = r11.size()
            int r12 = r12 - r7
        L_0x003e:
            if (r12 < 0) goto L_0x0062
            java.lang.Object r13 = r11.get(r12)
            oOOO0O0O.OooOO0.Wja3o2vx62 r13 = (oOOO0O0O.OooOO0.Wja3o2vx62) r13
            Wja3o2vx62(r10, r13, r6, r7, r3)
            int r12 = r12 + -1
            goto L_0x003e
        L_0x004c:
            java.util.ArrayList r11 = r10.OooO0OO
            int r11 = r11.size()
            r12 = r5
        L_0x0053:
            if (r12 >= r11) goto L_0x0062
            java.util.ArrayList r13 = r10.OooO0OO
            java.lang.Object r13 = r13.get(r12)
            oOOO0O0O.OooOO0.Wja3o2vx62 r13 = (oOOO0O0O.OooOO0.Wja3o2vx62) r13
            Wja3o2vx62(r10, r13, r6, r5, r3)
            int r12 = r12 + r7
            goto L_0x0053
        L_0x0062:
            int r9 = r9 + r7
            goto L_0x0018
        L_0x0064:
            int r9 = r6.size()
            if (r9 == 0) goto L_0x04aa
            android.view.View r9 = new android.view.View
            oOOO0O0O.OooOO0.OooO0OO r10 = r0.o0000oOo
            android.content.Context r10 = r10.BsUTWEAMAI()
            r9.<init>(r10)
            int r15 = r6.size()
            r14 = r5
        L_0x007a:
            if (r14 >= r15) goto L_0x04aa
            int r10 = r6.keyAt(r14)
            oOOO0O0O.OooOo0.Wja3o2vx62 r13 = new oOOO0O0O.OooOo0.Wja3o2vx62
            r13.<init>()
            r11 = r8
        L_0x0086:
            int r11 = r11 - r7
            r12 = r42
            if (r11 < r12) goto L_0x00f1
            java.lang.Object r16 = r1.get(r11)
            r4 = r16
            oOOO0O0O.OooOO0.eyd3OXAZgV r4 = (oOOO0O0O.OooOO0.eyd3OXAZgV) r4
            boolean r16 = r4.SJowARcXwM(r10)
            if (r16 != 0) goto L_0x009a
            goto L_0x00ea
        L_0x009a:
            java.lang.Object r16 = r2.get(r11)
            java.lang.Boolean r16 = (java.lang.Boolean) r16
            boolean r16 = r16.booleanValue()
            java.util.ArrayList r5 = r4.OooO0oO
            if (r5 == 0) goto L_0x00ea
            int r5 = r5.size()
            java.util.ArrayList r7 = r4.OooO0oO
            java.util.ArrayList r4 = r4.OooO0oo
            if (r16 == 0) goto L_0x00b3
            goto L_0x00b8
        L_0x00b3:
            r38 = r7
            r7 = r4
            r4 = r38
        L_0x00b8:
            r1 = 0
        L_0x00b9:
            if (r1 >= r5) goto L_0x00ea
            java.lang.Object r16 = r4.get(r1)
            r2 = r16
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r16 = r7.get(r1)
            r17 = r4
            r4 = r16
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r16 = r13.remove(r4)
            r18 = r5
            r5 = r16
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L_0x00de
            r13.put(r2, r5)
        L_0x00dc:
            r2 = 1
            goto L_0x00e2
        L_0x00de:
            r13.put(r2, r4)
            goto L_0x00dc
        L_0x00e2:
            int r1 = r1 + r2
            r2 = r41
            r4 = r17
            r5 = r18
            goto L_0x00b9
        L_0x00ea:
            r1 = r40
            r2 = r41
            r5 = 0
            r7 = 1
            goto L_0x0086
        L_0x00f1:
            java.lang.Object r1 = r6.valueAt(r14)
            oOOO0O0O.OooOO0.OooOOo0 r1 = (oOOO0O0O.OooOO0.C0411OooOOo0) r1
            if (r3 == 0) goto L_0x0310
            oOOO0O0O.OooOO0.OooOO0 r2 = r0.o0000OoO
            boolean r2 = r2.eyd3OXAZgV()
            if (r2 == 0) goto L_0x010a
            oOOO0O0O.OooOO0.OooOO0 r2 = r0.o0000OoO
            android.view.View r2 = r2.Wja3o2vx62(r10)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto L_0x010b
        L_0x010a:
            r2 = 0
        L_0x010b:
            if (r2 != 0) goto L_0x0115
        L_0x010d:
            r32 = r6
            r33 = r14
            r34 = r15
            goto L_0x0306
        L_0x0115:
            oOOO0O0O.OooOO0.cWbN6pumKk r4 = r1.DxDJysLV5r
            oOOO0O0O.OooOO0.cWbN6pumKk r5 = r1.HISPj7KHQ7
            oOOO0O0O.OooOO0.OooOoO0 r7 = R7N8DF4OVS(r5, r4)
            if (r7 != 0) goto L_0x0120
            goto L_0x010d
        L_0x0120:
            boolean r10 = r1.BsUTWEAMAI
            boolean r11 = r1.Wja3o2vx62
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r32 = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r4 != 0) goto L_0x0134
            r8 = 0
            goto L_0x0146
        L_0x0134:
            if (r10 == 0) goto L_0x0141
            oOOO0O0O.OooOO0.R7N8DF4OVS r10 = r4.o0000OO
            if (r10 != 0) goto L_0x013b
            goto L_0x0141
        L_0x013b:
            java.lang.Object r8 = oOOO0O0O.OooOO0.cWbN6pumKk.o000OoOo
            java.lang.Object r10 = r10.cWbN6pumKk
            if (r10 != r8) goto L_0x0142
        L_0x0141:
            r10 = 0
        L_0x0142:
            java.lang.Object r8 = r7.cWbN6pumKk(r10)
        L_0x0146:
            if (r5 != 0) goto L_0x014a
            r10 = 0
            goto L_0x015c
        L_0x014a:
            if (r11 == 0) goto L_0x0157
            oOOO0O0O.OooOO0.R7N8DF4OVS r10 = r5.o0000OO
            if (r10 != 0) goto L_0x0151
            goto L_0x0157
        L_0x0151:
            java.lang.Object r10 = r10.SJowARcXwM
            java.lang.Object r11 = oOOO0O0O.OooOO0.cWbN6pumKk.o000OoOo
            if (r10 != r11) goto L_0x0158
        L_0x0157:
            r10 = 0
        L_0x0158:
            java.lang.Object r10 = r7.cWbN6pumKk(r10)
        L_0x015c:
            oOOO0O0O.OooOO0.cWbN6pumKk r11 = r1.DxDJysLV5r
            oOOO0O0O.OooOO0.cWbN6pumKk r12 = r1.HISPj7KHQ7
            r33 = r14
            if (r11 == 0) goto L_0x016f
            android.view.View r14 = r11.BsUTWEAMAI()
            r34 = r15
            r15 = 0
            r14.setVisibility(r15)
            goto L_0x0171
        L_0x016f:
            r34 = r15
        L_0x0171:
            if (r11 == 0) goto L_0x0175
            if (r12 != 0) goto L_0x017a
        L_0x0175:
            r36 = r3
            r22 = r4
            goto L_0x01d0
        L_0x017a:
            boolean r14 = r1.BsUTWEAMAI
            boolean r15 = r13.isEmpty()
            if (r15 == 0) goto L_0x0184
            r0 = 0
            goto L_0x019a
        L_0x0184:
            if (r14 == 0) goto L_0x0191
            oOOO0O0O.OooOO0.R7N8DF4OVS r15 = r12.o0000OO
            if (r15 != 0) goto L_0x018b
            goto L_0x0191
        L_0x018b:
            java.lang.Object r0 = oOOO0O0O.OooOO0.cWbN6pumKk.o000OoOo
            java.lang.Object r15 = r15.OyIbF7L6XB
            if (r15 != r0) goto L_0x0192
        L_0x0191:
            r15 = 0
        L_0x0192:
            java.lang.Object r0 = r7.cWbN6pumKk(r15)
            java.lang.Object r0 = r7.OooOO0O(r0)
        L_0x019a:
            oOOO0O0O.OooOo0.Wja3o2vx62 r15 = BsUTWEAMAI(r13, r0, r1)
            r22 = r4
            oOOO0O0O.OooOo0.Wja3o2vx62 r4 = DxDJysLV5r(r13, r0, r1)
            boolean r16 = r13.isEmpty()
            if (r16 == 0) goto L_0x01b6
            if (r15 == 0) goto L_0x01af
            r15.clear()
        L_0x01af:
            if (r4 == 0) goto L_0x01b4
            r4.clear()
        L_0x01b4:
            r0 = 0
            goto L_0x01c8
        L_0x01b6:
            r16 = r0
            java.util.Set r0 = r13.keySet()
            HISPj7KHQ7(r6, r15, r0)
            java.util.Collection r0 = r13.values()
            HISPj7KHQ7(r3, r4, r0)
            r0 = r16
        L_0x01c8:
            if (r8 != 0) goto L_0x01d4
            if (r10 != 0) goto L_0x01d4
            if (r0 != 0) goto L_0x01d4
            r36 = r3
        L_0x01d0:
            r35 = r13
            r0 = 0
            goto L_0x0225
        L_0x01d4:
            eyd3OXAZgV(r11, r12, r14)
            if (r0 == 0) goto L_0x0209
            r3.add(r9)
            r7.OooO(r0, r9, r6)
            r35 = r13
            boolean r13 = r1.Wja3o2vx62
            r36 = r3
            oOOO0O0O.OooOO0.eyd3OXAZgV r3 = r1.eyd3OXAZgV
            r16 = r7
            r17 = r0
            r18 = r10
            r19 = r15
            r20 = r13
            r21 = r3
            OooO00o(r16, r17, r18, r19, r20, r21)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            android.view.View r1 = SJowARcXwM(r4, r1, r8, r14)
            if (r1 == 0) goto L_0x0204
            r7.OooO0oo(r8, r3)
        L_0x0204:
            r29 = r1
            r31 = r3
            goto L_0x0211
        L_0x0209:
            r36 = r3
            r35 = r13
            r29 = 0
            r31 = 0
        L_0x0211:
            oOOO0O0O.OooOO0.OooOOOO r1 = new oOOO0O0O.OooOO0.OooOOOO
            r24 = r1
            r25 = r11
            r26 = r12
            r27 = r14
            r28 = r4
            r30 = r7
            r24.<init>(r25, r26, r27, r28, r29, r30, r31)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r2, r1)
        L_0x0225:
            if (r8 != 0) goto L_0x022d
            if (r0 != 0) goto L_0x022d
            if (r10 != 0) goto L_0x022d
            goto L_0x0306
        L_0x022d:
            java.util.ArrayList r1 = cWbN6pumKk(r7, r10, r5, r6, r9)
            r3 = r22
            r4 = r36
            java.util.ArrayList r3 = cWbN6pumKk(r7, r8, r3, r4, r9)
            r11 = 4
            OooO0O0(r11, r3)
            java.lang.Object r11 = r7.OooO0O0(r10, r8, r0)
            if (r5 == 0) goto L_0x0265
            if (r10 == 0) goto L_0x0265
            boolean r12 = r5.o0000OO0
            if (r12 == 0) goto L_0x0265
            boolean r12 = r5.o0000oo0
            if (r12 == 0) goto L_0x0265
            boolean r12 = r5.o0000ooO
            if (r12 == 0) goto L_0x0265
            r12 = 1
            r5.OooOOo0(r12)
            android.view.View r12 = r5.o000OOoO
            r7.OooO0o0(r10, r12, r1)
            android.view.ViewGroup r5 = r5.o0000o0
            oOOO0O0O.OooOO0.OooOOO0 r12 = new oOOO0O0O.OooOO0.OooOOO0
            r13 = 0
            r12.<init>(r13, r1)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r5, r12)
        L_0x0265:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r12 = r4.size()
            r13 = 0
        L_0x026f:
            if (r13 >= r12) goto L_0x0287
            java.lang.Object r14 = r4.get(r13)
            android.view.View r14 = (android.view.View) r14
            int r15 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            java.lang.String r15 = r14.getTransitionName()
            r5.add(r15)
            r15 = 0
            r14.setTransitionName(r15)
            r14 = 1
            int r13 = r13 + r14
            goto L_0x026f
        L_0x0287:
            r24 = r7
            r25 = r11
            r26 = r8
            r27 = r3
            r28 = r10
            r29 = r1
            r30 = r0
            r31 = r4
            r24.OooO0o(r25, r26, r27, r28, r29, r30, r31)
            r7.eyd3OXAZgV(r2, r11)
            int r1 = r4.size()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r10 = 0
        L_0x02a7:
            if (r10 >= r1) goto L_0x02e9
            java.lang.Object r11 = r6.get(r10)
            android.view.View r11 = (android.view.View) r11
            int r12 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            java.lang.String r12 = r11.getTransitionName()
            r8.add(r12)
            if (r12 != 0) goto L_0x02be
            r13 = r35
        L_0x02bc:
            r15 = 1
            goto L_0x02e5
        L_0x02be:
            r15 = 0
            r11.setTransitionName(r15)
            r13 = r35
            java.lang.Object r11 = r13.get(r12)
            java.lang.String r11 = (java.lang.String) r11
            r14 = 0
        L_0x02cb:
            if (r14 >= r1) goto L_0x02bc
            java.lang.Object r15 = r5.get(r14)
            boolean r15 = r11.equals(r15)
            if (r15 == 0) goto L_0x02e1
            java.lang.Object r11 = r4.get(r14)
            android.view.View r11 = (android.view.View) r11
            r11.setTransitionName(r12)
            goto L_0x02bc
        L_0x02e1:
            r15 = 1
            int r14 = r14 + r15
            r15 = 0
            goto L_0x02cb
        L_0x02e5:
            int r10 = r10 + r15
            r35 = r13
            goto L_0x02a7
        L_0x02e9:
            oOOO0O0O.OooOO0.OooOo0o r10 = new oOOO0O0O.OooOO0.OooOo0o
            r22 = 0
            r16 = r10
            r17 = r1
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r2, r10)
            r1 = 0
            OooO0O0(r1, r3)
            r7.OooOO0(r0, r6, r4)
        L_0x0306:
            r26 = r33
            r1 = r34
            r5 = 1
            r6 = 0
            r28 = 0
            goto L_0x0497
        L_0x0310:
            r32 = r6
            r33 = r14
            r34 = r15
            oOOO0O0O.OooOO0.OooOO0 r2 = r0.o0000OoO
            boolean r2 = r2.eyd3OXAZgV()
            if (r2 == 0) goto L_0x0329
            oOOO0O0O.OooOO0.OooOO0 r2 = r0.o0000OoO
            android.view.View r2 = r2.Wja3o2vx62(r10)
            r15 = r2
            android.view.ViewGroup r15 = (android.view.ViewGroup) r15
            r2 = r15
            goto L_0x032a
        L_0x0329:
            r2 = 0
        L_0x032a:
            if (r2 != 0) goto L_0x032d
            goto L_0x0306
        L_0x032d:
            oOOO0O0O.OooOO0.cWbN6pumKk r3 = r1.DxDJysLV5r
            oOOO0O0O.OooOO0.cWbN6pumKk r4 = r1.HISPj7KHQ7
            oOOO0O0O.OooOO0.OooOoO0 r5 = R7N8DF4OVS(r4, r3)
            if (r5 != 0) goto L_0x0338
            goto L_0x0306
        L_0x0338:
            boolean r6 = r1.BsUTWEAMAI
            boolean r7 = r1.Wja3o2vx62
            if (r3 != 0) goto L_0x0340
            r6 = 0
            goto L_0x0352
        L_0x0340:
            if (r6 == 0) goto L_0x034d
            oOOO0O0O.OooOO0.R7N8DF4OVS r6 = r3.o0000OO
            if (r6 != 0) goto L_0x0347
            goto L_0x034d
        L_0x0347:
            java.lang.Object r8 = oOOO0O0O.OooOO0.cWbN6pumKk.o000OoOo
            java.lang.Object r15 = r6.cWbN6pumKk
            if (r15 != r8) goto L_0x034e
        L_0x034d:
            r15 = 0
        L_0x034e:
            java.lang.Object r6 = r5.cWbN6pumKk(r15)
        L_0x0352:
            if (r4 != 0) goto L_0x0356
            r7 = 0
            goto L_0x0369
        L_0x0356:
            if (r7 == 0) goto L_0x0363
            oOOO0O0O.OooOO0.R7N8DF4OVS r7 = r4.o0000OO
            if (r7 != 0) goto L_0x035d
            goto L_0x0363
        L_0x035d:
            java.lang.Object r15 = r7.SJowARcXwM
            java.lang.Object r7 = oOOO0O0O.OooOO0.cWbN6pumKk.o000OoOo
            if (r15 != r7) goto L_0x0364
        L_0x0363:
            r15 = 0
        L_0x0364:
            java.lang.Object r15 = r5.cWbN6pumKk(r15)
            r7 = r15
        L_0x0369:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            oOOO0O0O.OooOO0.cWbN6pumKk r11 = r1.DxDJysLV5r
            oOOO0O0O.OooOO0.cWbN6pumKk r10 = r1.HISPj7KHQ7
            if (r11 == 0) goto L_0x037b
            if (r10 != 0) goto L_0x0387
        L_0x037b:
            r27 = r12
            r37 = r13
            r26 = r33
            r1 = r34
            r28 = 0
            goto L_0x0433
        L_0x0387:
            boolean r15 = r1.BsUTWEAMAI
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L_0x0391
            r0 = 0
            goto L_0x03a7
        L_0x0391:
            if (r15 == 0) goto L_0x039e
            oOOO0O0O.OooOO0.R7N8DF4OVS r14 = r10.o0000OO
            if (r14 != 0) goto L_0x0398
            goto L_0x039e
        L_0x0398:
            java.lang.Object r0 = oOOO0O0O.OooOO0.cWbN6pumKk.o000OoOo
            java.lang.Object r14 = r14.OyIbF7L6XB
            if (r14 != r0) goto L_0x039f
        L_0x039e:
            r14 = 0
        L_0x039f:
            java.lang.Object r0 = r5.cWbN6pumKk(r14)
            java.lang.Object r0 = r5.OooOO0O(r0)
        L_0x03a7:
            oOOO0O0O.OooOo0.Wja3o2vx62 r17 = BsUTWEAMAI(r13, r0, r1)
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L_0x03b3
            r0 = 0
            goto L_0x03ba
        L_0x03b3:
            java.util.Collection r14 = r17.values()
            r8.addAll(r14)
        L_0x03ba:
            if (r6 != 0) goto L_0x03cd
            if (r7 != 0) goto L_0x03cd
            if (r0 != 0) goto L_0x03cd
            r27 = r12
            r37 = r13
            r26 = r33
            r1 = r34
            r0 = 0
            r28 = 0
            goto L_0x0435
        L_0x03cd:
            eyd3OXAZgV(r11, r10, r15)
            if (r0 == 0) goto L_0x03fa
            android.graphics.Rect r14 = new android.graphics.Rect
            r14.<init>()
            r5.OooO(r0, r9, r8)
            r20 = r10
            boolean r10 = r1.Wja3o2vx62
            r21 = r11
            oOOO0O0O.OooOO0.eyd3OXAZgV r11 = r1.eyd3OXAZgV
            r22 = r12
            r12 = r14
            r14 = r5
            r24 = r15
            r15 = r0
            r16 = r7
            r18 = r10
            r19 = r11
            OooO00o(r14, r15, r16, r17, r18, r19)
            if (r6 == 0) goto L_0x03f7
            r5.OooO0oo(r6, r12)
        L_0x03f7:
            r25 = r12
            goto L_0x0404
        L_0x03fa:
            r20 = r10
            r21 = r11
            r22 = r12
            r24 = r15
            r25 = 0
        L_0x0404:
            oOOO0O0O.OooOO0.OooOOOo r15 = new oOOO0O0O.OooOO0.OooOOOo
            r18 = r20
            r10 = r15
            r17 = r21
            r11 = r5
            r14 = r22
            r12 = r13
            r37 = r13
            r13 = r0
            r27 = r14
            r26 = r33
            r14 = r1
            r23 = r0
            r0 = r15
            r1 = r34
            r28 = 0
            r15 = r27
            r16 = r9
            r19 = r24
            r20 = r8
            r21 = r6
            r22 = r25
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r2, r0)
            r0 = r23
            goto L_0x0435
        L_0x0433:
            r0 = r28
        L_0x0435:
            if (r6 != 0) goto L_0x043e
            if (r0 != 0) goto L_0x043e
            if (r7 != 0) goto L_0x043e
            r5 = 1
            r6 = 0
            goto L_0x0497
        L_0x043e:
            java.util.ArrayList r4 = cWbN6pumKk(r5, r7, r4, r8, r9)
            if (r4 == 0) goto L_0x044a
            boolean r8 = r4.isEmpty()
            if (r8 == 0) goto L_0x044c
        L_0x044a:
            r7 = r28
        L_0x044c:
            r5.HISPj7KHQ7(r9, r6)
            java.lang.Object r8 = r5.OooO0O0(r7, r6, r0)
            java.util.ArrayList r22 = new java.util.ArrayList
            r22.<init>()
            r14 = r5
            r15 = r8
            r16 = r6
            r17 = r22
            r18 = r7
            r19 = r4
            r20 = r0
            r21 = r27
            r14.OooO0o(r15, r16, r17, r18, r19, r20, r21)
            oOOO0O0O.OooOO0.OooOOO r0 = new oOOO0O0O.OooOO0.OooOOO
            r10 = r0
            r11 = r6
            r12 = r5
            r13 = r9
            r14 = r3
            r15 = r27
            r16 = r22
            r17 = r4
            r18 = r7
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r2, r0)
            oOOO0O0O.OooOO0.OooOo r0 = new oOOO0O0O.OooOO0.OooOo
            r4 = r27
            r3 = r37
            r6 = 0
            r0.<init>(r4, r3, r6)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r2, r0)
            r5.eyd3OXAZgV(r2, r8)
            oOOO0O0O.OooOO0.OooOo r0 = new oOOO0O0O.OooOO0.OooOo
            r5 = 1
            r0.<init>(r4, r3, r5)
            oOOO0O0O.OooOO0.C0419OooOoo.HISPj7KHQ7(r2, r0)
        L_0x0497:
            int r14 = r26 + 1
            r0 = r39
            r2 = r41
            r8 = r43
            r3 = r44
            r15 = r1
            r7 = r5
            r5 = r6
            r6 = r32
            r1 = r40
            goto L_0x007a
        L_0x04aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOO0.C0410OooOOo.OooO0OO(android.supportv1.v4.app.Wja3o2vx62, java.util.ArrayList, java.util.ArrayList, int, int, boolean):void");
    }

    public static void OyIbF7L6XB(C0450Wja3o2vx62 wja3o2vx62, C0450Wja3o2vx62 wja3o2vx622) {
        for (int size = wja3o2vx62.size() - 1; size >= 0; size--) {
            if (!wja3o2vx622.containsKey((String) wja3o2vx62.valueAt(size))) {
                wja3o2vx62.removeAt(size);
            }
        }
    }

    public static C0417OooOoO0 R7N8DF4OVS(cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2) {
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList arrayList = new ArrayList();
        if (cwbn6pumkk != null) {
            R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
            if (r7n8df4ovs == null || (obj2 = r7n8df4ovs.SJowARcXwM) == cWbN6pumKk.o000OoOo) {
                obj2 = null;
            }
            if (obj2 != null) {
                arrayList.add(obj2);
            }
            R7N8DF4OVS r7n8df4ovs2 = cwbn6pumkk.o0000OO;
            if (r7n8df4ovs2 == null || (obj3 = r7n8df4ovs2.OyIbF7L6XB) == cWbN6pumKk.o000OoOo) {
                obj3 = null;
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        if (cwbn6pumkk2 != null) {
            R7N8DF4OVS r7n8df4ovs3 = cwbn6pumkk2.o0000OO;
            if (r7n8df4ovs3 == null || (obj = r7n8df4ovs3.cWbN6pumKk) == cWbN6pumKk.o000OoOo) {
                obj = null;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C0417OooOoO0 oooOoO0 = PLATFORM_IMPL;
        int i = 0;
        if (oooOoO0 != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                if (oooOoO0.BsUTWEAMAI(arrayList.get(i2))) {
                    i2++;
                }
            }
            return oooOoO0;
        }
        C0417OooOoO0 oooOoO02 = SUPPORT_IMPL;
        if (oooOoO02 != null) {
            int size2 = arrayList.size();
            while (i < size2) {
                if (oooOoO02.BsUTWEAMAI(arrayList.get(i))) {
                    i++;
                }
            }
            return oooOoO02;
        }
        if (oooOoO0 == null && oooOoO02 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static View SJowARcXwM(C0450Wja3o2vx62 wja3o2vx62, C0411OooOOo0 oooOOo0, Object obj, boolean z) {
        ArrayList arrayList;
        eyd3OXAZgV eyd3oxazgv = oooOOo0.R7N8DF4OVS;
        if (obj == null || wja3o2vx62 == null || (arrayList = eyd3oxazgv.OooO0oO) == null || arrayList.isEmpty()) {
            return null;
        }
        return (View) wja3o2vx62.get((String) (z ? eyd3oxazgv.OooO0oO : eyd3oxazgv.OooO0oo).get(0));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: oOOO0O0O.OooOO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: oOOO0O0O.OooOO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: oOOO0O0O.OooOO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: oOOO0O0O.OooOO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: oOOO0O0O.OooOO0.OooOOo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: oOOO0O0O.OooOO0.OooOOo0} */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0038, code lost:
        if (r6.o0000OO0 != false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0074, code lost:
        r12 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0086, code lost:
        if (r6.o0000oo0 == false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0088, code lost:
        r12 = true;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:99:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Wja3o2vx62(oOOO0O0O.OooOO0.eyd3OXAZgV r11, oOOO0O0O.OooOO0.Wja3o2vx62 r12, android.util.SparseArray r13, boolean r14, boolean r15) {
        /*
            oOOO0O0O.OooOO0.cWbN6pumKk r6 = r12.DxDJysLV5r
            if (r6 != 0) goto L_0x0005
            return
        L_0x0005:
            int r7 = r6.o0000o0O
            if (r7 != 0) goto L_0x000a
            return
        L_0x000a:
            if (r14 == 0) goto L_0x0013
            int[] r0 = INVERSE_OPS
            int r12 = r12.HISPj7KHQ7
            r12 = r0[r12]
            goto L_0x0015
        L_0x0013:
            int r12 = r12.HISPj7KHQ7
        L_0x0015:
            r0 = 1
            r1 = 0
            if (r12 == r0) goto L_0x007b
            r2 = 3
            if (r12 == r2) goto L_0x0056
            r2 = 4
            if (r12 == r2) goto L_0x003e
            r2 = 5
            if (r12 == r2) goto L_0x002c
            r2 = 6
            if (r12 == r2) goto L_0x0056
            r2 = 7
            if (r12 == r2) goto L_0x007b
            r12 = r1
            r2 = r12
            goto L_0x008c
        L_0x002c:
            if (r15 == 0) goto L_0x003b
            boolean r12 = r6.o0000ooO
            if (r12 == 0) goto L_0x008a
            boolean r12 = r6.o0000oo0
            if (r12 != 0) goto L_0x008a
            boolean r12 = r6.o0000OO0
            if (r12 == 0) goto L_0x008a
            goto L_0x0088
        L_0x003b:
            boolean r12 = r6.o0000oo0
            goto L_0x008b
        L_0x003e:
            if (r15 == 0) goto L_0x004d
            boolean r12 = r6.o0000ooO
            if (r12 == 0) goto L_0x0076
            boolean r12 = r6.o0000OO0
            if (r12 == 0) goto L_0x0076
            boolean r12 = r6.o0000oo0
            if (r12 == 0) goto L_0x0076
            goto L_0x0074
        L_0x004d:
            boolean r12 = r6.o0000OO0
            if (r12 == 0) goto L_0x0076
            boolean r12 = r6.o0000oo0
            if (r12 != 0) goto L_0x0076
            goto L_0x0074
        L_0x0056:
            boolean r12 = r6.o0000OO0
            if (r15 == 0) goto L_0x006e
            if (r12 != 0) goto L_0x0076
            android.view.View r12 = r6.o000OOoO
            if (r12 == 0) goto L_0x0076
            int r12 = r12.getVisibility()
            if (r12 != 0) goto L_0x0076
            float r12 = r6.o000O0
            r2 = 0
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 < 0) goto L_0x0076
            goto L_0x0074
        L_0x006e:
            if (r12 == 0) goto L_0x0076
            boolean r12 = r6.o0000oo0
            if (r12 != 0) goto L_0x0076
        L_0x0074:
            r12 = r0
            goto L_0x0077
        L_0x0076:
            r12 = r1
        L_0x0077:
            r8 = r12
            r12 = r0
            r2 = r1
            goto L_0x008f
        L_0x007b:
            if (r15 == 0) goto L_0x0080
            boolean r12 = r6.o000O0O
            goto L_0x008b
        L_0x0080:
            boolean r12 = r6.o0000OO0
            if (r12 != 0) goto L_0x008a
            boolean r12 = r6.o0000oo0
            if (r12 != 0) goto L_0x008a
        L_0x0088:
            r12 = r0
            goto L_0x008b
        L_0x008a:
            r12 = r1
        L_0x008b:
            r2 = r0
        L_0x008c:
            r8 = r1
            r1 = r12
            r12 = r8
        L_0x008f:
            java.lang.Object r3 = r13.get(r7)
            oOOO0O0O.OooOO0.OooOOo0 r3 = (oOOO0O0O.OooOO0.C0411OooOOo0) r3
            if (r1 == 0) goto L_0x00a7
            if (r3 != 0) goto L_0x00a1
            oOOO0O0O.OooOO0.OooOOo0 r3 = new oOOO0O0O.OooOO0.OooOOo0
            r3.<init>()
            r13.put(r7, r3)
        L_0x00a1:
            r3.DxDJysLV5r = r6
            r3.BsUTWEAMAI = r14
            r3.R7N8DF4OVS = r11
        L_0x00a7:
            r9 = r3
            r10 = 0
            if (r15 != 0) goto L_0x00cf
            if (r2 == 0) goto L_0x00cf
            if (r9 == 0) goto L_0x00b5
            oOOO0O0O.OooOO0.cWbN6pumKk r1 = r9.HISPj7KHQ7
            if (r1 != r6) goto L_0x00b5
            r9.HISPj7KHQ7 = r10
        L_0x00b5:
            int r1 = r6.o000O
            if (r1 >= r0) goto L_0x00cf
            android.supportv1.v4.app.Wja3o2vx62 r1 = r11.OooO00o
            int r2 = r1.o0000o0O
            if (r2 < r0) goto L_0x00cf
            boolean r0 = r11.OooO0o
            if (r0 != 0) goto L_0x00cf
            r1.Oooo00O(r6)
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r1
            r1 = r6
            r0.Oooo0o0(r1, r2, r3, r4, r5)
        L_0x00cf:
            if (r8 == 0) goto L_0x00e7
            if (r9 == 0) goto L_0x00d7
            oOOO0O0O.OooOO0.cWbN6pumKk r0 = r9.HISPj7KHQ7
            if (r0 != 0) goto L_0x00e7
        L_0x00d7:
            if (r9 != 0) goto L_0x00e1
            oOOO0O0O.OooOO0.OooOOo0 r9 = new oOOO0O0O.OooOO0.OooOOo0
            r9.<init>()
            r13.put(r7, r9)
        L_0x00e1:
            r9.HISPj7KHQ7 = r6
            r9.Wja3o2vx62 = r14
            r9.eyd3OXAZgV = r11
        L_0x00e7:
            if (r15 != 0) goto L_0x00f3
            if (r12 == 0) goto L_0x00f3
            if (r9 == 0) goto L_0x00f3
            oOOO0O0O.OooOO0.cWbN6pumKk r11 = r9.DxDJysLV5r
            if (r11 != r6) goto L_0x00f3
            r9.DxDJysLV5r = r10
        L_0x00f3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOO0.C0410OooOOo.Wja3o2vx62(oOOO0O0O.OooOO0.eyd3OXAZgV, oOOO0O0O.OooOO0.Wja3o2vx62, android.util.SparseArray, boolean, boolean):void");
    }

    public static ArrayList cWbN6pumKk(C0417OooOoO0 oooOoO0, Object obj, cWbN6pumKk cwbn6pumkk, ArrayList arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        View view2 = cwbn6pumkk.o000OOoO;
        if (view2 != null) {
            C0417OooOoO0.R7N8DF4OVS(view2, arrayList2);
        }
        arrayList2.removeAll(arrayList);
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        oooOoO0.Wja3o2vx62(obj, arrayList2);
        return arrayList2;
    }

    public static void eyd3OXAZgV(cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2, boolean z) {
        if (z) {
            cwbn6pumkk2.getClass();
        } else {
            cwbn6pumkk.getClass();
        }
    }
}
