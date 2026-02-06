package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public final class R7N8DF4OVS extends C0366OooOOo {
    public static void OooOO0(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!viewGroup.isTransitionGroup()) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        OooOO0(childAt, arrayList);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    public static void OooOO0O(C0798eyd3OXAZgV eyd3oxazgv, View view) {
        int i = C1550OoooOo0.HISPj7KHQ7;
        String R7N8DF4OVS = C1545OoooO00.R7N8DF4OVS(view);
        if (R7N8DF4OVS != null) {
            eyd3oxazgv.put(R7N8DF4OVS, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    OooOO0O(eyd3oxazgv, childAt);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r11v2, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r7v57, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r13v30, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r15v13, types: [oOOO0O0O.o000OoOO.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v85, types: [oOOO0O0O.o000OoOO.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0595  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x05a0  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x05b0  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x05c2  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x07d3  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x08a6  */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x0984 A[LOOP:24: B:277:0x097e->B:279:0x0984, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x09a7  */
    /* JADX WARNING: Removed duplicated region for block: B:357:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(java.util.ArrayList r37, boolean r38) {
        /*
            r36 = this;
            r6 = r36
            r0 = r38
            java.util.Iterator r2 = r37.iterator()
        L_0x0008:
            boolean r3 = r2.hasNext()
            java.lang.String r5 = "operation.fragment.mView"
            if (r3 == 0) goto L_0x0034
            java.lang.Object r3 = r2.next()
            r8 = r3
            oOOO0O0O.o000ooo0.Oooo0 r8 = (oOOO0O0O.o000ooo0.Oooo0) r8
            oOOO0O0O.o000ooo0.Oooo000 r9 = androidx.fragment.app.SpecialEffectsController$Operation$State.Companion
            androidx.fragment.app.Fragment r10 = r8.R7N8DF4OVS()
            android.view.View r10 = r10.mView
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r5)
            r9.getClass()
            androidx.fragment.app.SpecialEffectsController$Operation$State r9 = oOOO0O0O.o000ooo0.Oooo000.HISPj7KHQ7(r10)
            androidx.fragment.app.SpecialEffectsController$Operation$State r10 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE
            if (r9 != r10) goto L_0x0008
            androidx.fragment.app.SpecialEffectsController$Operation$State r8 = r8.BsUTWEAMAI()
            if (r8 == r10) goto L_0x0008
            goto L_0x0035
        L_0x0034:
            r3 = 0
        L_0x0035:
            r8 = r3
            oOOO0O0O.o000ooo0.Oooo0 r8 = (oOOO0O0O.o000ooo0.Oooo0) r8
            int r2 = r37.size()
            r3 = r37
            java.util.ListIterator r2 = r3.listIterator(r2)
        L_0x0042:
            boolean r9 = r2.hasPrevious()
            if (r9 == 0) goto L_0x006c
            java.lang.Object r9 = r2.previous()
            r10 = r9
            oOOO0O0O.o000ooo0.Oooo0 r10 = (oOOO0O0O.o000ooo0.Oooo0) r10
            oOOO0O0O.o000ooo0.Oooo000 r11 = androidx.fragment.app.SpecialEffectsController$Operation$State.Companion
            androidx.fragment.app.Fragment r12 = r10.R7N8DF4OVS()
            android.view.View r12 = r12.mView
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r12, r5)
            r11.getClass()
            androidx.fragment.app.SpecialEffectsController$Operation$State r11 = oOOO0O0O.o000ooo0.Oooo000.HISPj7KHQ7(r12)
            androidx.fragment.app.SpecialEffectsController$Operation$State r12 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE
            if (r11 == r12) goto L_0x0042
            androidx.fragment.app.SpecialEffectsController$Operation$State r10 = r10.BsUTWEAMAI()
            if (r10 != r12) goto L_0x0042
            goto L_0x006d
        L_0x006c:
            r9 = 0
        L_0x006d:
            oOOO0O0O.o000ooo0.Oooo0 r9 = (oOOO0O0O.o000ooo0.Oooo0) r9
            r10 = 2
            boolean r2 = androidx.fragment.app.OooOO0O.OoooOo0(r10)
            java.lang.String r11 = " to "
            java.lang.String r12 = "FragmentManager"
            if (r2 == 0) goto L_0x0091
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r13 = "Executing operations from "
            r2.<init>(r13)
            r2.append(r8)
            r2.append(r11)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            android.util.Log.v(r12, r2)
        L_0x0091:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = oOOO0O0O.oO0oO0.OooOO0.o0000ooO(r37)
            java.lang.Object r15 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r37)
            oOOO0O0O.o000ooo0.Oooo0 r15 = (oOOO0O0O.o000ooo0.Oooo0) r15
            androidx.fragment.app.Fragment r15 = r15.R7N8DF4OVS()
            java.util.Iterator r16 = r37.iterator()
        L_0x00ad:
            boolean r17 = r16.hasNext()
            if (r17 == 0) goto L_0x00eb
            java.lang.Object r17 = r16.next()
            oOOO0O0O.o000ooo0.Oooo0 r17 = (oOOO0O0O.o000ooo0.Oooo0) r17
            androidx.fragment.app.Fragment r10 = r17.R7N8DF4OVS()
            oOOO0O0O.o000ooo0.OooO0OO r10 = r10.mAnimationInfo
            oOOO0O0O.o000ooo0.OooO0OO r4 = r15.mAnimationInfo
            int r4 = r4.Wja3o2vx62
            r10.Wja3o2vx62 = r4
            androidx.fragment.app.Fragment r4 = r17.R7N8DF4OVS()
            oOOO0O0O.o000ooo0.OooO0OO r4 = r4.mAnimationInfo
            oOOO0O0O.o000ooo0.OooO0OO r10 = r15.mAnimationInfo
            int r10 = r10.eyd3OXAZgV
            r4.eyd3OXAZgV = r10
            androidx.fragment.app.Fragment r4 = r17.R7N8DF4OVS()
            oOOO0O0O.o000ooo0.OooO0OO r4 = r4.mAnimationInfo
            oOOO0O0O.o000ooo0.OooO0OO r10 = r15.mAnimationInfo
            int r10 = r10.DxDJysLV5r
            r4.DxDJysLV5r = r10
            androidx.fragment.app.Fragment r4 = r17.R7N8DF4OVS()
            oOOO0O0O.o000ooo0.OooO0OO r4 = r4.mAnimationInfo
            oOOO0O0O.o000ooo0.OooO0OO r10 = r15.mAnimationInfo
            int r10 = r10.BsUTWEAMAI
            r4.BsUTWEAMAI = r10
            r10 = 2
            goto L_0x00ad
        L_0x00eb:
            java.util.Iterator r3 = r37.iterator()
        L_0x00ef:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x012f
            java.lang.Object r4 = r3.next()
            oOOO0O0O.o000ooo0.Oooo0 r4 = (oOOO0O0O.o000ooo0.Oooo0) r4
            oOOO0O0O.o000OoOO.eyd3OXAZgV r15 = new oOOO0O0O.o000OoOO.eyd3OXAZgV
            r15.<init>()
            r4.OooO00o(r15)
            androidx.fragment.app.DxDJysLV5r r7 = new androidx.fragment.app.DxDJysLV5r
            r7.<init>(r4, r15, r0)
            r2.add(r7)
            oOOO0O0O.o000OoOO.eyd3OXAZgV r7 = new oOOO0O0O.o000OoOO.eyd3OXAZgV
            r7.<init>()
            r4.OooO00o(r7)
            oOOO0O0O.o000ooo0.Wja3o2vx62 r15 = new oOOO0O0O.o000ooo0.Wja3o2vx62
            if (r0 == 0) goto L_0x011d
            if (r4 != r8) goto L_0x011b
        L_0x0119:
            r10 = 1
            goto L_0x0120
        L_0x011b:
            r10 = 0
            goto L_0x0120
        L_0x011d:
            if (r4 != r9) goto L_0x011b
            goto L_0x0119
        L_0x0120:
            r15.<init>(r4, r7, r0, r10)
            r13.add(r15)
            androidx.fragment.app.eyd3OXAZgV r7 = new androidx.fragment.app.eyd3OXAZgV
            r7.<init>(r14, r4, r6)
            r4.HISPj7KHQ7(r7)
            goto L_0x00ef
        L_0x012f:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r13.iterator()
        L_0x013d:
            boolean r15 = r4.hasNext()
            if (r15 == 0) goto L_0x0155
            java.lang.Object r15 = r4.next()
            r17 = r15
            oOOO0O0O.o000ooo0.Wja3o2vx62 r17 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r17
            boolean r17 = r17.DxDJysLV5r()
            if (r17 != 0) goto L_0x013d
            r3.add(r15)
            goto L_0x013d
        L_0x0155:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L_0x015e:
            boolean r15 = r3.hasNext()
            if (r15 == 0) goto L_0x0176
            java.lang.Object r15 = r3.next()
            r17 = r15
            oOOO0O0O.o000ooo0.Wja3o2vx62 r17 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r17
            oOOO0O0O.o000ooo0.OooOoo r17 = r17.BsUTWEAMAI()
            if (r17 == 0) goto L_0x015e
            r4.add(r15)
            goto L_0x015e
        L_0x0176:
            java.util.Iterator r3 = r4.iterator()
            r4 = 0
        L_0x017b:
            boolean r15 = r3.hasNext()
            if (r15 == 0) goto L_0x01c3
            java.lang.Object r15 = r3.next()
            oOOO0O0O.o000ooo0.Wja3o2vx62 r15 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r15
            oOOO0O0O.o000ooo0.OooOoo r1 = r15.BsUTWEAMAI()
            if (r4 == 0) goto L_0x01c1
            if (r1 != r4) goto L_0x0190
            goto L_0x01c1
        L_0x0190:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "
            r0.<init>(r1)
            oOOO0O0O.o000ooo0.Oooo0 r1 = r15.Wja3o2vx62()
            androidx.fragment.app.Fragment r1 = r1.R7N8DF4OVS()
            r0.append(r1)
            java.lang.String r1 = " returned Transition "
            r0.append(r1)
            java.lang.Object r1 = r15.SJowARcXwM()
            r0.append(r1)
            java.lang.String r1 = " which uses a different Transition type than other Fragments."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x01c1:
            r4 = r1
            goto L_0x017b
        L_0x01c3:
            if (r4 != 0) goto L_0x01f1
            java.util.Iterator r0 = r13.iterator()
        L_0x01c9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01e2
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o000ooo0.Wja3o2vx62 r1 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r1
            oOOO0O0O.o000ooo0.Oooo0 r3 = r1.Wja3o2vx62()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r7.put(r3, r4)
            r1.HISPj7KHQ7()
            goto L_0x01c9
        L_0x01e2:
            r27 = r2
            r6 = r7
            r17 = r8
            r33 = r9
            r26 = r11
            r30 = r14
        L_0x01ed:
            r7 = 0
            r8 = 1
            goto L_0x07b1
        L_0x01f1:
            android.view.View r1 = new android.view.View
            android.view.ViewGroup r3 = r36.OooO0o0()
            android.content.Context r3 = r3.getContext()
            r1.<init>(r3)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r26 = r11
            oOOO0O0O.OoooOo0.eyd3OXAZgV r11 = new oOOO0O0O.OoooOo0.eyd3OXAZgV
            r6 = 0
            r11.<init>((int) r6)
            java.util.Iterator r6 = r13.iterator()
            r27 = r2
            r2 = 0
            r25 = 0
            r28 = 0
        L_0x0220:
            boolean r19 = r6.hasNext()
            if (r19 == 0) goto L_0x04aa
            java.lang.Object r19 = r6.next()
            oOOO0O0O.o000ooo0.Wja3o2vx62 r19 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r19
            boolean r20 = r19.OyIbF7L6XB()
            if (r20 == 0) goto L_0x049e
            if (r8 == 0) goto L_0x049e
            if (r9 == 0) goto L_0x049e
            java.lang.Object r2 = r19.cWbN6pumKk()
            java.lang.Object r2 = r4.R7N8DF4OVS(r2)
            java.lang.Object r2 = r4.OooO(r2)
            androidx.fragment.app.Fragment r19 = r9.R7N8DF4OVS()
            r29 = r6
            java.util.ArrayList r6 = r19.getSharedElementSourceNames()
            r30 = r14
            java.lang.String r14 = "lastIn.fragment.sharedElementSourceNames"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r14)
            androidx.fragment.app.Fragment r14 = r8.R7N8DF4OVS()
            java.util.ArrayList r14 = r14.getSharedElementSourceNames()
            r31 = r5
            java.lang.String r5 = "firstOut.fragment.sharedElementSourceNames"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r5)
            androidx.fragment.app.Fragment r5 = r8.R7N8DF4OVS()
            java.util.ArrayList r5 = r5.getSharedElementTargetNames()
            r32 = r13
            java.lang.String r13 = "firstOut.fragment.sharedElementTargetNames"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r13)
            int r13 = r5.size()
            r33 = r7
            r7 = 0
        L_0x0278:
            if (r7 >= r13) goto L_0x0297
            r19 = r13
            java.lang.Object r13 = r5.get(r7)
            int r13 = r6.indexOf(r13)
            r20 = r5
            r5 = -1
            if (r13 == r5) goto L_0x0290
            java.lang.Object r5 = r14.get(r7)
            r6.set(r13, r5)
        L_0x0290:
            r5 = 1
            int r7 = r7 + r5
            r13 = r19
            r5 = r20
            goto L_0x0278
        L_0x0297:
            androidx.fragment.app.Fragment r5 = r9.R7N8DF4OVS()
            java.util.ArrayList r5 = r5.getSharedElementTargetNames()
            java.lang.String r7 = "lastIn.fragment.sharedElementTargetNames"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r7)
            if (r0 != 0) goto L_0x02bb
            androidx.fragment.app.Fragment r7 = r8.R7N8DF4OVS()
            r7.getExitTransitionCallback()
            androidx.fragment.app.Fragment r7 = r9.R7N8DF4OVS()
            r7.getEnterTransitionCallback()
            kotlin.Pair r7 = new kotlin.Pair
            r13 = 0
            r7.<init>(r13, r13)
            goto L_0x02cf
        L_0x02bb:
            r13 = 0
            androidx.fragment.app.Fragment r7 = r8.R7N8DF4OVS()
            r7.getEnterTransitionCallback()
            androidx.fragment.app.Fragment r7 = r9.R7N8DF4OVS()
            r7.getExitTransitionCallback()
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r13, r13)
        L_0x02cf:
            java.lang.Object r13 = r7.component1()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r13)
            java.lang.Object r7 = r7.component2()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r7)
            int r7 = r6.size()
            r13 = 0
        L_0x02e2:
            if (r13 >= r7) goto L_0x02fc
            java.lang.Object r14 = r6.get(r13)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r19 = r5.get(r13)
            r20 = r7
            r7 = r19
            java.lang.String r7 = (java.lang.String) r7
            r11.put(r14, r7)
            r7 = 1
            int r13 = r13 + r7
            r7 = r20
            goto L_0x02e2
        L_0x02fc:
            r7 = 2
            boolean r13 = androidx.fragment.app.OooOO0O.OoooOo0(r7)
            if (r13 == 0) goto L_0x0357
            java.lang.String r7 = ">>> entering view names <<<"
            android.util.Log.v(r12, r7)
            java.util.Iterator r7 = r5.iterator()
        L_0x030c:
            boolean r13 = r7.hasNext()
            java.lang.String r14 = "Name: "
            if (r13 == 0) goto L_0x032e
            java.lang.Object r13 = r7.next()
            java.lang.String r13 = (java.lang.String) r13
            r19 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r14)
            r7.append(r13)
            java.lang.String r7 = r7.toString()
            android.util.Log.v(r12, r7)
            r7 = r19
            goto L_0x030c
        L_0x032e:
            java.lang.String r7 = ">>> exiting view names <<<"
            android.util.Log.v(r12, r7)
            java.util.Iterator r7 = r6.iterator()
        L_0x0337:
            boolean r13 = r7.hasNext()
            if (r13 == 0) goto L_0x0357
            java.lang.Object r13 = r7.next()
            java.lang.String r13 = (java.lang.String) r13
            r19 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r14)
            r7.append(r13)
            java.lang.String r7 = r7.toString()
            android.util.Log.v(r12, r7)
            r7 = r19
            goto L_0x0337
        L_0x0357:
            oOOO0O0O.OoooOo0.eyd3OXAZgV r7 = new oOOO0O0O.OoooOo0.eyd3OXAZgV
            r13 = 0
            r7.<init>((int) r13)
            androidx.fragment.app.Fragment r13 = r8.R7N8DF4OVS()
            android.view.View r13 = r13.mView
            java.lang.String r14 = "firstOut.fragment.mView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r14)
            OooOO0O(r7, r13)
            r7.OooO0o(r6)
            java.util.Set r13 = r7.keySet()
            r11.OooO0o(r13)
            oOOO0O0O.OoooOo0.eyd3OXAZgV r13 = new oOOO0O0O.OoooOo0.eyd3OXAZgV
            r14 = 0
            r13.<init>((int) r14)
            androidx.fragment.app.Fragment r14 = r9.R7N8DF4OVS()
            android.view.View r14 = r14.mView
            r34 = r12
            java.lang.String r12 = "lastIn.fragment.mView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r12)
            OooOO0O(r13, r14)
            r13.OooO0o(r5)
            java.util.Collection r12 = r11.values()
            r13.OooO0o(r12)
            oOOO0O0O.o000ooo0.OooOoo0 r12 = oOOO0O0O.o000ooo0.C1844OooOoO.HISPj7KHQ7
            int r12 = r11.size()
            r14 = 1
            int r12 = r12 - r14
            r14 = -1
        L_0x039e:
            if (r14 >= r12) goto L_0x03b4
            java.lang.Object r17 = r11.OooO0OO(r12)
            r14 = r17
            java.lang.String r14 = (java.lang.String) r14
            boolean r14 = r13.containsKey(r14)
            if (r14 != 0) goto L_0x03b1
            r11.OooO00o(r12)
        L_0x03b1:
            r14 = -1
            int r12 = r12 + r14
            goto L_0x039e
        L_0x03b4:
            java.util.Set r12 = r11.keySet()
            java.util.Set r17 = r7.entrySet()
            androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1 r14 = new androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
            r14.<init>(r12)
            r12 = r17
            java.util.AbstractSet r12 = (java.util.AbstractSet) r12
            r17 = r1
            r1 = 0
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0OO00O(r12, r14, r1)
            java.util.Collection r12 = r11.values()
            java.util.Set r14 = r13.entrySet()
            androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1 r1 = new androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
            r1.<init>(r12)
            java.util.AbstractSet r14 = (java.util.AbstractSet) r14
            r12 = 0
            oOOO0O0O.oO0oO0.C8182OooOOOo.o0OO00O(r14, r1, r12)
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L_0x03fb
            r15.clear()
            r10.clear()
            r1 = r17
            r6 = r29
            r14 = r30
            r5 = r31
            r13 = r32
            r7 = r33
            r12 = r34
            r2 = 0
            goto L_0x0220
        L_0x03fb:
            androidx.fragment.app.Fragment r1 = r9.R7N8DF4OVS()
            androidx.fragment.app.Fragment r12 = r8.R7N8DF4OVS()
            java.lang.String r14 = "inFragment"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r14)
            java.lang.String r14 = "outFragment"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r14)
            if (r0 == 0) goto L_0x0413
            r12.getEnterTransitionCallback()
            goto L_0x0416
        L_0x0413:
            r1.getEnterTransitionCallback()
        L_0x0416:
            android.view.ViewGroup r1 = r36.OooO0o0()
            oOOO0O0O.o000ooo0.HISPj7KHQ7 r12 = new oOOO0O0O.o000ooo0.HISPj7KHQ7
            r12.<init>(r9, r8, r0, r13)
            oOOO0O0O.o000Oooo.C1528OooOoO0.HISPj7KHQ7(r1, r12)
            java.util.Collection r1 = r7.values()
            r15.addAll(r1)
            boolean r1 = r6.isEmpty()
            r12 = 1
            r1 = r1 ^ r12
            if (r1 == 0) goto L_0x0443
            r1 = 0
            java.lang.Object r6 = r6.get(r1)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r1 = r7.get(r6)
            android.view.View r1 = (android.view.View) r1
            r4.OooO0Oo(r1, r2)
            r28 = r1
        L_0x0443:
            java.util.Collection r1 = r13.values()
            r10.addAll(r1)
            boolean r1 = r5.isEmpty()
            r6 = 1
            r1 = r1 ^ r6
            if (r1 == 0) goto L_0x0473
            r1 = 0
            java.lang.Object r5 = r5.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r13.get(r5)
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L_0x0473
            android.view.ViewGroup r5 = r36.OooO0o0()
            com.facebook.bolts.SJowARcXwM r6 = new com.facebook.bolts.SJowARcXwM
            r7 = 6
            r6.<init>(r4, r7, r1, r3)
            oOOO0O0O.o000Oooo.C1528OooOoO0.HISPj7KHQ7(r5, r6)
            r1 = r17
            r25 = 1
            goto L_0x0475
        L_0x0473:
            r1 = r17
        L_0x0475:
            r4.OooO0oO(r2, r1, r15)
            r21 = 0
            r22 = 0
            r19 = r4
            r20 = r2
            r23 = r2
            r24 = r10
            r19.OooO0OO(r20, r21, r22, r23, r24)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r6 = r33
            r6.put(r8, r5)
            r6.put(r9, r5)
        L_0x0491:
            r7 = r6
            r6 = r29
            r14 = r30
            r5 = r31
            r13 = r32
            r12 = r34
            goto L_0x0220
        L_0x049e:
            r31 = r5
            r29 = r6
            r6 = r7
            r34 = r12
            r32 = r13
            r30 = r14
            goto L_0x0491
        L_0x04aa:
            r31 = r5
            r6 = r7
            r34 = r12
            r32 = r13
            r30 = r14
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r32.iterator()
            r7 = 0
            r12 = 0
        L_0x04be:
            boolean r13 = r5.hasNext()
            if (r13 == 0) goto L_0x05c7
            java.lang.Object r13 = r5.next()
            oOOO0O0O.o000ooo0.Wja3o2vx62 r13 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r13
            boolean r14 = r13.DxDJysLV5r()
            if (r14 == 0) goto L_0x04df
            oOOO0O0O.o000ooo0.Oooo0 r14 = r13.Wja3o2vx62()
            r38 = r5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r6.put(r14, r5)
            r13.HISPj7KHQ7()
            goto L_0x0504
        L_0x04df:
            r38 = r5
            java.lang.Object r5 = r13.SJowARcXwM()
            java.lang.Object r5 = r4.R7N8DF4OVS(r5)
            oOOO0O0O.o000ooo0.Oooo0 r14 = r13.Wja3o2vx62()
            if (r2 == 0) goto L_0x04f6
            if (r14 == r8) goto L_0x04f3
            if (r14 != r9) goto L_0x04f6
        L_0x04f3:
            r17 = 1
            goto L_0x04f8
        L_0x04f6:
            r17 = 0
        L_0x04f8:
            if (r5 != 0) goto L_0x0507
            if (r17 != 0) goto L_0x0504
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r6.put(r14, r5)
            r13.HISPj7KHQ7()
        L_0x0504:
            r5 = r38
            goto L_0x04be
        L_0x0507:
            r29 = r11
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r33 = r9
            androidx.fragment.app.Fragment r9 = r14.R7N8DF4OVS()
            android.view.View r9 = r9.mView
            r35 = r2
            r2 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r2)
            OooOO0(r9, r11)
            if (r17 == 0) goto L_0x0537
            if (r14 != r8) goto L_0x052e
            java.util.Set r9 = oOOO0O0O.oO0oO0.OooOO0.o000OoO(r15)
            java.util.Collection r9 = (java.util.Collection) r9
            r11.removeAll(r9)
            goto L_0x0537
        L_0x052e:
            java.util.Set r9 = oOOO0O0O.oO0oO0.OooOO0.o000OoO(r10)
            java.util.Collection r9 = (java.util.Collection) r9
            r11.removeAll(r9)
        L_0x0537:
            boolean r9 = r11.isEmpty()
            if (r9 == 0) goto L_0x0545
            r4.HISPj7KHQ7(r1, r5)
            r17 = r1
        L_0x0542:
            r31 = r2
            goto L_0x058d
        L_0x0545:
            r4.Wja3o2vx62(r5, r11)
            r23 = 0
            r24 = 0
            r19 = r4
            r20 = r5
            r21 = r5
            r22 = r11
            r19.OooO0OO(r20, r21, r22, r23, r24)
            androidx.fragment.app.SpecialEffectsController$Operation$State r9 = r14.BsUTWEAMAI()
            r17 = r1
            androidx.fragment.app.SpecialEffectsController$Operation$State r1 = androidx.fragment.app.SpecialEffectsController$Operation$State.GONE
            if (r9 != r1) goto L_0x0542
            r9 = r30
            r9.remove(r14)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r11)
            r31 = r2
            androidx.fragment.app.Fragment r2 = r14.R7N8DF4OVS()
            android.view.View r2 = r2.mView
            r1.remove(r2)
            androidx.fragment.app.Fragment r2 = r14.R7N8DF4OVS()
            android.view.View r2 = r2.mView
            r4.OooO0O0(r5, r2, r1)
            android.view.ViewGroup r1 = r36.OooO0o0()
            com.facebook.appevents.DxDJysLV5r r2 = new com.facebook.appevents.DxDJysLV5r
            r9 = 20
            r2.<init>(r11, r9)
            oOOO0O0O.o000Oooo.C1528OooOoO0.HISPj7KHQ7(r1, r2)
        L_0x058d:
            androidx.fragment.app.SpecialEffectsController$Operation$State r1 = r14.BsUTWEAMAI()
            androidx.fragment.app.SpecialEffectsController$Operation$State r2 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE
            if (r1 != r2) goto L_0x05a0
            r0.addAll(r11)
            if (r25 == 0) goto L_0x059d
            r4.OooO0o0(r5, r3)
        L_0x059d:
            r1 = r28
            goto L_0x05a5
        L_0x05a0:
            r1 = r28
            r4.OooO0Oo(r1, r5)
        L_0x05a5:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r6.put(r14, r2)
            boolean r2 = r13.OooO00o()
            if (r2 == 0) goto L_0x05c2
            java.lang.Object r7 = r4.OooO00o(r7, r5)
        L_0x05b4:
            r5 = r38
            r28 = r1
            r1 = r17
            r11 = r29
            r9 = r33
            r2 = r35
            goto L_0x04be
        L_0x05c2:
            java.lang.Object r12 = r4.OooO00o(r12, r5)
            goto L_0x05b4
        L_0x05c7:
            r33 = r9
            r29 = r11
            java.lang.Object r1 = r4.OyIbF7L6XB(r7, r12, r2)
            if (r1 != 0) goto L_0x05d7
            r17 = r8
            r12 = r34
            goto L_0x01ed
        L_0x05d7:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r5 = r32.iterator()
        L_0x05e0:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x05f7
            java.lang.Object r7 = r5.next()
            r9 = r7
            oOOO0O0O.o000ooo0.Wja3o2vx62 r9 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r9
            boolean r9 = r9.DxDJysLV5r()
            if (r9 != 0) goto L_0x05e0
            r3.add(r7)
            goto L_0x05e0
        L_0x05f7:
            java.util.Iterator r3 = r3.iterator()
        L_0x05fb:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x0677
            java.lang.Object r5 = r3.next()
            oOOO0O0O.o000ooo0.Wja3o2vx62 r5 = (oOOO0O0O.o000ooo0.C1858Wja3o2vx62) r5
            java.lang.Object r7 = r5.SJowARcXwM()
            oOOO0O0O.o000ooo0.Oooo0 r9 = r5.Wja3o2vx62()
            r11 = r33
            if (r2 == 0) goto L_0x0619
            if (r9 == r8) goto L_0x0617
            if (r9 != r11) goto L_0x0619
        L_0x0617:
            r12 = 1
            goto L_0x061a
        L_0x0619:
            r12 = 0
        L_0x061a:
            if (r7 != 0) goto L_0x0622
            if (r12 == 0) goto L_0x061f
            goto L_0x0622
        L_0x061f:
            r12 = r34
            goto L_0x0672
        L_0x0622:
            android.view.ViewGroup r7 = r36.OooO0o0()
            int r12 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            boolean r7 = r7.isLaidOut()
            if (r7 != 0) goto L_0x065b
            r7 = 2
            boolean r12 = androidx.fragment.app.OooOO0O.OoooOo0(r7)
            if (r12 == 0) goto L_0x0655
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r12 = "SpecialEffectsController: Container "
            r7.<init>(r12)
            android.view.ViewGroup r12 = r36.OooO0o0()
            r7.append(r12)
            java.lang.String r12 = " has not been laid out. Completing operation "
            r7.append(r12)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r12 = r34
            android.util.Log.v(r12, r7)
            goto L_0x0657
        L_0x0655:
            r12 = r34
        L_0x0657:
            r5.HISPj7KHQ7()
            goto L_0x0672
        L_0x065b:
            r12 = r34
            oOOO0O0O.o000ooo0.Oooo0 r7 = r5.Wja3o2vx62()
            r7.getClass()
            oOOO0O0O.o000OoOO.eyd3OXAZgV r7 = r5.eyd3OXAZgV()
            com.facebook.HISPj7KHQ7 r13 = new com.facebook.HISPj7KHQ7
            r14 = 16
            r13.<init>(r14, r5, r9)
            r4.OooO0o(r1, r7, r13)
        L_0x0672:
            r33 = r11
            r34 = r12
            goto L_0x05fb
        L_0x0677:
            r11 = r33
            r12 = r34
            android.view.ViewGroup r3 = r36.OooO0o0()
            int r5 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            boolean r3 = r3.isLaidOut()
            if (r3 != 0) goto L_0x068d
            r17 = r8
            r33 = r11
            goto L_0x01ed
        L_0x068d:
            r3 = 4
            oOOO0O0O.o000ooo0.C1844OooOoO.HISPj7KHQ7(r3, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r5 = r10.size()
            r7 = 0
        L_0x069b:
            if (r7 >= r5) goto L_0x06b3
            java.lang.Object r9 = r10.get(r7)
            android.view.View r9 = (android.view.View) r9
            int r13 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            java.lang.String r13 = oOOO0O0O.o000Oooo.C1545OoooO00.R7N8DF4OVS(r9)
            r3.add(r13)
            r13 = 0
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0o0(r9, r13)
            r9 = 1
            int r7 = r7 + r9
            goto L_0x069b
        L_0x06b3:
            r7 = 2
            boolean r5 = androidx.fragment.app.OooOO0O.OoooOo0(r7)
            if (r5 == 0) goto L_0x072b
            java.lang.String r5 = ">>>>> Beginning transition <<<<<"
            android.util.Log.v(r12, r5)
            java.lang.String r5 = ">>>>> SharedElementFirstOutViews <<<<<"
            android.util.Log.v(r12, r5)
            java.util.Iterator r5 = r15.iterator()
        L_0x06c8:
            boolean r7 = r5.hasNext()
            java.lang.String r9 = " Name: "
            java.lang.String r13 = "View: "
            if (r7 == 0) goto L_0x06f7
            java.lang.Object r7 = r5.next()
            java.lang.String r14 = "sharedElementFirstOutViews"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r14)
            android.view.View r7 = (android.view.View) r7
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r13)
            r14.append(r7)
            r14.append(r9)
            java.lang.String r7 = oOOO0O0O.o000Oooo.C1545OoooO00.R7N8DF4OVS(r7)
            r14.append(r7)
            java.lang.String r7 = r14.toString()
            android.util.Log.v(r12, r7)
            goto L_0x06c8
        L_0x06f7:
            java.lang.String r5 = ">>>>> SharedElementLastInViews <<<<<"
            android.util.Log.v(r12, r5)
            java.util.Iterator r5 = r10.iterator()
        L_0x0700:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x072b
            java.lang.Object r7 = r5.next()
            java.lang.String r14 = "sharedElementLastInViews"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r14)
            android.view.View r7 = (android.view.View) r7
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r13)
            r14.append(r7)
            r14.append(r9)
            java.lang.String r7 = oOOO0O0O.o000Oooo.C1545OoooO00.R7N8DF4OVS(r7)
            r14.append(r7)
            java.lang.String r7 = r14.toString()
            android.util.Log.v(r12, r7)
            goto L_0x0700
        L_0x072b:
            android.view.ViewGroup r5 = r36.OooO0o0()
            r4.eyd3OXAZgV(r5, r1)
            android.view.ViewGroup r1 = r36.OooO0o0()
            int r5 = r10.size()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r9 = 0
        L_0x0740:
            if (r9 >= r5) goto L_0x078f
            java.lang.Object r13 = r15.get(r9)
            android.view.View r13 = (android.view.View) r13
            int r14 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            java.lang.String r14 = oOOO0O0O.o000Oooo.C1545OoooO00.R7N8DF4OVS(r13)
            r7.add(r14)
            if (r14 != 0) goto L_0x0759
            r17 = r8
            r33 = r11
        L_0x0757:
            r8 = 1
            goto L_0x0789
        L_0x0759:
            r33 = r11
            r11 = 0
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0o0(r13, r11)
            r13 = r29
            java.lang.Object r17 = r13.get(r14)
            r11 = r17
            java.lang.String r11 = (java.lang.String) r11
            r29 = r13
            r13 = 0
        L_0x076c:
            r17 = r8
            if (r13 >= r5) goto L_0x0757
            java.lang.Object r8 = r3.get(r13)
            boolean r8 = r11.equals(r8)
            if (r8 == 0) goto L_0x0784
            java.lang.Object r8 = r10.get(r13)
            android.view.View r8 = (android.view.View) r8
            oOOO0O0O.o000Oooo.C1545OoooO00.OooO0o0(r8, r14)
            goto L_0x0757
        L_0x0784:
            r8 = 1
            int r13 = r13 + r8
            r8 = r17
            goto L_0x076c
        L_0x0789:
            int r9 = r9 + r8
            r8 = r17
            r11 = r33
            goto L_0x0740
        L_0x078f:
            r17 = r8
            r33 = r11
            r8 = 1
            oOOO0O0O.OooOO0.OooOo0o r9 = new oOOO0O0O.OooOO0.OooOo0o
            r25 = 1
            r19 = r9
            r20 = r5
            r21 = r10
            r22 = r3
            r23 = r15
            r24 = r7
            r19.<init>(r20, r21, r22, r23, r24, r25)
            oOOO0O0O.o000Oooo.C1528OooOoO0.HISPj7KHQ7(r1, r9)
            r7 = 0
            oOOO0O0O.o000ooo0.C1844OooOoO.HISPj7KHQ7(r7, r0)
            r4.OooO0oo(r2, r15, r10)
        L_0x07b1:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r9 = r6.containsValue(r0)
            android.view.ViewGroup r0 = r36.OooO0o0()
            android.content.Context r10 = r0.getContext()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r13 = r27.iterator()
            r0 = r7
        L_0x07c9:
            boolean r1 = r13.hasNext()
            java.lang.String r14 = " has started."
            java.lang.String r2 = "context"
            if (r1 == 0) goto L_0x089a
            java.lang.Object r1 = r13.next()
            r15 = r1
            androidx.fragment.app.DxDJysLV5r r15 = (androidx.fragment.app.DxDJysLV5r) r15
            boolean r1 = r15.DxDJysLV5r()
            if (r1 == 0) goto L_0x07e4
            r15.HISPj7KHQ7()
            goto L_0x07c9
        L_0x07e4:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r2)
            oOOO0O0O.o000ooo0.OooO0o0 r1 = r15.BsUTWEAMAI(r10)
            if (r1 != 0) goto L_0x07f1
            r15.HISPj7KHQ7()
            goto L_0x07c9
        L_0x07f1:
            android.animation.Animator r5 = r1.Wja3o2vx62
            if (r5 != 0) goto L_0x07f9
            r11.add(r15)
            goto L_0x07c9
        L_0x07f9:
            oOOO0O0O.o000ooo0.Oooo0 r4 = r15.Wja3o2vx62()
            androidx.fragment.app.Fragment r1 = r4.R7N8DF4OVS()
            java.lang.Object r2 = r6.get(r4)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r3)
            if (r2 == 0) goto L_0x082e
            r2 = 2
            boolean r3 = androidx.fragment.app.OooOO0O.OoooOo0(r2)
            if (r3 == 0) goto L_0x082a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Ignoring Animator set on "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = " as this Fragment was involved in a Transition."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            android.util.Log.v(r12, r1)
        L_0x082a:
            r15.HISPj7KHQ7()
            goto L_0x07c9
        L_0x082e:
            androidx.fragment.app.SpecialEffectsController$Operation$State r0 = r4.BsUTWEAMAI()
            androidx.fragment.app.SpecialEffectsController$Operation$State r2 = androidx.fragment.app.SpecialEffectsController$Operation$State.GONE
            if (r0 != r2) goto L_0x0838
            r3 = r8
            goto L_0x0839
        L_0x0838:
            r3 = r7
        L_0x0839:
            r2 = r30
            if (r3 == 0) goto L_0x0840
            r2.remove(r4)
        L_0x0840:
            android.view.View r1 = r1.mView
            android.view.ViewGroup r0 = r36.OooO0o0()
            r0.startViewTransition(r1)
            oOOO0O0O.o000ooo0.eyd3OXAZgV r0 = new oOOO0O0O.o000ooo0.eyd3OXAZgV
            r37 = r0
            r38 = r1
            r1 = r36
            r16 = r2
            r2 = r38
            r18 = r4
            r7 = r5
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r7.addListener(r0)
            r0 = r38
            r7.setTarget(r0)
            r7.start()
            r0 = 2
            boolean r1 = androidx.fragment.app.OooOO0O.OoooOo0(r0)
            if (r1 == 0) goto L_0x0885
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Animator from operation "
            r0.<init>(r1)
            r1 = r18
            r0.append(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r12, r0)
            goto L_0x0887
        L_0x0885:
            r1 = r18
        L_0x0887:
            oOOO0O0O.o000OoOO.eyd3OXAZgV r0 = r15.eyd3OXAZgV()
            com.facebook.login.BsUTWEAMAI r2 = new com.facebook.login.BsUTWEAMAI
            r3 = 3
            r2.<init>(r3, r7, r1)
            r0.eyd3OXAZgV(r2)
            r0 = r8
            r30 = r16
            r7 = 0
            goto L_0x07c9
        L_0x089a:
            r16 = r30
            java.util.Iterator r1 = r11.iterator()
        L_0x08a0:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0978
            java.lang.Object r3 = r1.next()
            androidx.fragment.app.DxDJysLV5r r3 = (androidx.fragment.app.DxDJysLV5r) r3
            oOOO0O0O.o000ooo0.Oooo0 r4 = r3.Wja3o2vx62()
            androidx.fragment.app.Fragment r5 = r4.R7N8DF4OVS()
            java.lang.String r6 = "Ignoring Animation set on "
            if (r9 == 0) goto L_0x08d7
            r7 = 2
            boolean r4 = androidx.fragment.app.OooOO0O.OoooOo0(r7)
            if (r4 == 0) goto L_0x08d3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r5 = " as Animations cannot run alongside Transitions."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r12, r4)
        L_0x08d3:
            r3.HISPj7KHQ7()
            goto L_0x08a0
        L_0x08d7:
            if (r0 == 0) goto L_0x08f8
            r7 = 2
            boolean r4 = androidx.fragment.app.OooOO0O.OoooOo0(r7)
            if (r4 == 0) goto L_0x08f4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r5 = " as Animations cannot run alongside Animators."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r12, r4)
        L_0x08f4:
            r3.HISPj7KHQ7()
            goto L_0x08a0
        L_0x08f8:
            android.view.View r5 = r5.mView
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r2)
            oOOO0O0O.o000ooo0.OooO0o0 r6 = r3.BsUTWEAMAI(r10)
            java.lang.String r7 = "Required value was null."
            if (r6 == 0) goto L_0x096c
            android.view.animation.Animation r6 = r6.HISPj7KHQ7
            if (r6 == 0) goto L_0x0960
            androidx.fragment.app.SpecialEffectsController$Operation$State r7 = r4.BsUTWEAMAI()
            androidx.fragment.app.SpecialEffectsController$Operation$State r8 = androidx.fragment.app.SpecialEffectsController$Operation$State.REMOVED
            if (r7 == r8) goto L_0x091a
            r5.startAnimation(r6)
            r3.HISPj7KHQ7()
            r8 = r36
            goto L_0x0952
        L_0x091a:
            android.view.ViewGroup r7 = r36.OooO0o0()
            r7.startViewTransition(r5)
            oOOO0O0O.o000ooo0.OooO0o r7 = new oOOO0O0O.o000ooo0.OooO0o
            android.view.ViewGroup r8 = r36.OooO0o0()
            r7.<init>(r6, r8, r5)
            oOOO0O0O.o000ooo0.DxDJysLV5r r6 = new oOOO0O0O.o000ooo0.DxDJysLV5r
            r8 = r36
            r6.<init>(r4, r8, r5, r3)
            r7.setAnimationListener(r6)
            r5.startAnimation(r7)
            r6 = 2
            boolean r7 = androidx.fragment.app.OooOO0O.OoooOo0(r6)
            if (r7 == 0) goto L_0x0952
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Animation from operation "
            r6.<init>(r7)
            r6.append(r4)
            r6.append(r14)
            java.lang.String r6 = r6.toString()
            android.util.Log.v(r12, r6)
        L_0x0952:
            oOOO0O0O.o000OoOO.eyd3OXAZgV r6 = r3.eyd3OXAZgV()
            com.facebook.login.cWbN6pumKk r7 = new com.facebook.login.cWbN6pumKk
            r7.<init>((java.lang.Object) r5, (java.lang.Object) r8, (java.lang.Object) r3, (java.lang.Object) r4)
            r6.eyd3OXAZgV(r7)
            goto L_0x08a0
        L_0x0960:
            r8 = r36
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r7.toString()
            r0.<init>(r1)
            throw r0
        L_0x096c:
            r8 = r36
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r7.toString()
            r0.<init>(r1)
            throw r0
        L_0x0978:
            r8 = r36
            java.util.Iterator r0 = r16.iterator()
        L_0x097e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x099d
            java.lang.Object r1 = r0.next()
            oOOO0O0O.o000ooo0.Oooo0 r1 = (oOOO0O0O.o000ooo0.Oooo0) r1
            androidx.fragment.app.Fragment r2 = r1.R7N8DF4OVS()
            android.view.View r2 = r2.mView
            androidx.fragment.app.SpecialEffectsController$Operation$State r1 = r1.BsUTWEAMAI()
            java.lang.String r3 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            r1.applyState(r2)
            goto L_0x097e
        L_0x099d:
            r16.clear()
            r0 = 2
            boolean r0 = androidx.fragment.app.OooOO0O.OoooOo0(r0)
            if (r0 == 0) goto L_0x09c4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Completed executing operations from "
            r0.<init>(r1)
            r3 = r17
            r0.append(r3)
            r1 = r26
            r0.append(r1)
            r9 = r33
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r12, r0)
        L_0x09c4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.R7N8DF4OVS.SJowARcXwM(java.util.ArrayList, boolean):void");
    }
}
