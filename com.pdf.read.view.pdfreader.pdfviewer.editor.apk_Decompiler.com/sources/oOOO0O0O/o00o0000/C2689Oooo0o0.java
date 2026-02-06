package oOOO0O0O.o00o0000;

import android.view.View;
import java.util.HashMap;
import oOOO0O0O.OooO.OooO00o;

/* renamed from: oOOO0O0O.o00o0000.Oooo0o0  reason: case insensitive filesystem */
public abstract class C2689Oooo0o0 extends OooOOO {
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private static final String[] sTransitionProperties = {"android:visibility:visibility", PROPNAME_PARENT};
    private int mMode = 3;

    public static void Oooo0O0(C2676OooOo0O oooOo0O) {
        int visibility = oooOo0O.Wja3o2vx62.getVisibility();
        HashMap hashMap = oooOo0O.HISPj7KHQ7;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = oooOo0O.Wja3o2vx62;
        hashMap.put(PROPNAME_PARENT, view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OooO.OooO00o, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.OooO.OooO00o Oooo0OO(oOOO0O0O.o00o0000.C2676OooOo0O r8, oOOO0O0O.o00o0000.C2676OooOo0O r9) {
        /*
            oOOO0O0O.OooO.OooO00o r0 = new oOOO0O0O.OooO.OooO00o
            r0.<init>()
            r1 = 0
            r0.HISPj7KHQ7 = r1
            r0.Wja3o2vx62 = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L_0x002f
            java.util.HashMap r6 = r8.HISPj7KHQ7
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x002f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.eyd3OXAZgV = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.BsUTWEAMAI = r6
            goto L_0x0033
        L_0x002f:
            r0.eyd3OXAZgV = r3
            r0.BsUTWEAMAI = r2
        L_0x0033:
            if (r9 == 0) goto L_0x0052
            java.util.HashMap r6 = r9.HISPj7KHQ7
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x0052
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.DxDJysLV5r = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.R7N8DF4OVS = r2
            goto L_0x0056
        L_0x0052:
            r0.DxDJysLV5r = r3
            r0.R7N8DF4OVS = r2
        L_0x0056:
            r2 = 1
            if (r8 == 0) goto L_0x008a
            if (r9 == 0) goto L_0x008a
            int r8 = r0.eyd3OXAZgV
            int r9 = r0.DxDJysLV5r
            if (r8 != r9) goto L_0x0068
            android.view.ViewGroup r3 = r0.BsUTWEAMAI
            android.view.ViewGroup r4 = r0.R7N8DF4OVS
            if (r3 != r4) goto L_0x0068
            return r0
        L_0x0068:
            if (r8 == r9) goto L_0x0078
            if (r8 != 0) goto L_0x0071
            r0.Wja3o2vx62 = r1
            r0.HISPj7KHQ7 = r2
            goto L_0x009f
        L_0x0071:
            if (r9 != 0) goto L_0x009f
            r0.Wja3o2vx62 = r2
            r0.HISPj7KHQ7 = r2
            goto L_0x009f
        L_0x0078:
            android.view.ViewGroup r8 = r0.R7N8DF4OVS
            if (r8 != 0) goto L_0x0081
            r0.Wja3o2vx62 = r1
            r0.HISPj7KHQ7 = r2
            goto L_0x009f
        L_0x0081:
            android.view.ViewGroup r8 = r0.BsUTWEAMAI
            if (r8 != 0) goto L_0x009f
            r0.Wja3o2vx62 = r2
            r0.HISPj7KHQ7 = r2
            goto L_0x009f
        L_0x008a:
            if (r8 != 0) goto L_0x0095
            int r8 = r0.DxDJysLV5r
            if (r8 != 0) goto L_0x0095
            r0.Wja3o2vx62 = r2
            r0.HISPj7KHQ7 = r2
            goto L_0x009f
        L_0x0095:
            if (r9 != 0) goto L_0x009f
            int r8 = r0.eyd3OXAZgV
            if (r8 != 0) goto L_0x009f
            r0.Wja3o2vx62 = r1
            r0.HISPj7KHQ7 = r2
        L_0x009f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.C2689Oooo0o0.Oooo0OO(oOOO0O0O.o00o0000.OooOo0O, oOOO0O0O.o00o0000.OooOo0O):oOOO0O0O.OooO.OooO00o");
    }

    public final void DxDJysLV5r(C2676OooOo0O oooOo0O) {
        Oooo0O0(oooOo0O);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0045, code lost:
        if (Oooo0OO(OooO0oO(r3, false), OooOOOO(r3, false)).HISPj7KHQ7 != false) goto L_0x0047;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator OooO0O0(android.view.ViewGroup r17, oOOO0O0O.o00o0000.C2676OooOo0O r18, oOOO0O0O.o00o0000.C2676OooOo0O r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            oOOO0O0O.OooO.OooO00o r4 = Oooo0OO(r18, r19)
            boolean r5 = r4.HISPj7KHQ7
            if (r5 == 0) goto L_0x0019
            android.view.ViewGroup r5 = r4.BsUTWEAMAI
            if (r5 != 0) goto L_0x001c
            android.view.ViewGroup r5 = r4.R7N8DF4OVS
            if (r5 == 0) goto L_0x0019
            goto L_0x001c
        L_0x0019:
            r1 = 0
            goto L_0x0182
        L_0x001c:
            boolean r5 = r4.Wja3o2vx62
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r9 = 0
            r10 = 1
            if (r5 == 0) goto L_0x0058
            int r1 = r0.mMode
            r1 = r1 & r10
            if (r1 != r10) goto L_0x0047
            if (r3 != 0) goto L_0x002d
            goto L_0x0047
        L_0x002d:
            android.view.View r1 = r3.Wja3o2vx62
            if (r2 != 0) goto L_0x0049
            android.view.ViewParent r3 = r1.getParent()
            android.view.View r3 = (android.view.View) r3
            oOOO0O0O.o00o0000.OooOo0O r4 = r0.OooO0oO(r3, r9)
            oOOO0O0O.o00o0000.OooOo0O r3 = r0.OooOOOO(r3, r9)
            oOOO0O0O.OooO.OooO00o r3 = Oooo0OO(r4, r3)
            boolean r3 = r3.HISPj7KHQ7
            if (r3 == 0) goto L_0x0049
        L_0x0047:
            r6 = 0
            goto L_0x0057
        L_0x0049:
            r3 = r0
            oOOO0O0O.o00o0000.SJowARcXwM r3 = (oOOO0O0O.o00o0000.SJowARcXwM) r3
            oOOO0O0O.o00o0000.C2678OooOoO.eyd3OXAZgV()
            float r2 = oOOO0O0O.o00o0000.SJowARcXwM.Oooo0oO(r2, r8)
            android.animation.ObjectAnimator r6 = r3.Oooo0o(r1, r2, r7)
        L_0x0057:
            return r6
        L_0x0058:
            int r4 = r4.DxDJysLV5r
            int r5 = r0.mMode
            r11 = 2
            r5 = r5 & r11
            if (r5 == r11) goto L_0x0063
        L_0x0060:
            r6 = 0
            goto L_0x0181
        L_0x0063:
            if (r2 != 0) goto L_0x0066
            goto L_0x0060
        L_0x0066:
            if (r3 == 0) goto L_0x006b
            android.view.View r5 = r3.Wja3o2vx62
            goto L_0x006c
        L_0x006b:
            r5 = 0
        L_0x006c:
            android.view.View r12 = r2.Wja3o2vx62
            r13 = 2131363340(0x7f0a060c, float:1.8346486E38)
            java.lang.Object r14 = r12.getTag(r13)
            android.view.View r14 = (android.view.View) r14
            if (r14 == 0) goto L_0x007d
            r5 = r10
            r6 = 0
            goto L_0x00db
        L_0x007d:
            if (r5 == 0) goto L_0x0094
            android.view.ViewParent r14 = r5.getParent()
            if (r14 != 0) goto L_0x0086
            goto L_0x0094
        L_0x0086:
            r14 = 4
            if (r4 != r14) goto L_0x008a
            goto L_0x008c
        L_0x008a:
            if (r12 != r5) goto L_0x0090
        L_0x008c:
            r14 = r5
            r15 = r9
            r5 = 0
            goto L_0x0098
        L_0x0090:
            r15 = r10
            r5 = 0
        L_0x0092:
            r14 = 0
            goto L_0x0098
        L_0x0094:
            if (r5 == 0) goto L_0x0090
            r15 = r9
            goto L_0x0092
        L_0x0098:
            if (r15 == 0) goto L_0x00c6
            android.view.ViewParent r15 = r12.getParent()
            if (r15 != 0) goto L_0x00a4
            r5 = r9
            r6 = r14
            r14 = r12
            goto L_0x00db
        L_0x00a4:
            android.view.ViewParent r15 = r12.getParent()
            boolean r15 = r15 instanceof android.view.View
            if (r15 == 0) goto L_0x00c6
            android.view.ViewParent r15 = r12.getParent()
            android.view.View r15 = (android.view.View) r15
            oOOO0O0O.o00o0000.OooOo0O r6 = r0.OooOOOO(r15, r10)
            oOOO0O0O.o00o0000.OooOo0O r13 = r0.OooO0oO(r15, r10)
            oOOO0O0O.OooO.OooO00o r6 = Oooo0OO(r6, r13)
            boolean r6 = r6.HISPj7KHQ7
            if (r6 != 0) goto L_0x00ca
            android.widget.ImageView r5 = oOOO0O0O.o00o0000.C2675OooOo0.HISPj7KHQ7(r12, r1, r15)
        L_0x00c6:
            r6 = r14
            r14 = r5
            r5 = r9
            goto L_0x00db
        L_0x00ca:
            int r6 = r15.getId()
            android.view.ViewParent r13 = r15.getParent()
            if (r13 != 0) goto L_0x00c6
            r13 = -1
            if (r6 == r13) goto L_0x00c6
            r1.findViewById(r6)
            goto L_0x00c6
        L_0x00db:
            if (r14 == 0) goto L_0x014b
            if (r5 != 0) goto L_0x010f
            java.util.HashMap r4 = r2.HISPj7KHQ7
            java.lang.String r6 = "android:visibility:screenLocation"
            java.lang.Object r4 = r4.get(r6)
            int[] r4 = (int[]) r4
            r6 = r4[r9]
            r4 = r4[r10]
            int[] r11 = new int[r11]
            r1.getLocationOnScreen(r11)
            r9 = r11[r9]
            int r6 = r6 - r9
            int r9 = r14.getLeft()
            int r6 = r6 - r9
            r14.offsetLeftAndRight(r6)
            r6 = r11[r10]
            int r4 = r4 - r6
            int r6 = r14.getTop()
            int r4 = r4 - r6
            r14.offsetTopAndBottom(r4)
            android.view.ViewGroupOverlay r4 = r17.getOverlay()
            r4.add(r14)
        L_0x010f:
            r4 = r0
            oOOO0O0O.o00o0000.SJowARcXwM r4 = (oOOO0O0O.o00o0000.SJowARcXwM) r4
            oOOO0O0O.o00o0000.C2678OooOoO.eyd3OXAZgV()
            float r2 = oOOO0O0O.o00o0000.SJowARcXwM.Oooo0oO(r2, r7)
            android.animation.ObjectAnimator r6 = r4.Oooo0o(r14, r2, r8)
            if (r6 != 0) goto L_0x0126
            float r2 = oOOO0O0O.o00o0000.SJowARcXwM.Oooo0oO(r3, r7)
            oOOO0O0O.o00o0000.C2678OooOoO.BsUTWEAMAI(r14, r2)
        L_0x0126:
            if (r5 != 0) goto L_0x0181
            if (r6 != 0) goto L_0x0132
            android.view.ViewGroupOverlay r1 = r17.getOverlay()
            r1.remove(r14)
            goto L_0x0181
        L_0x0132:
            r2 = 2131363340(0x7f0a060c, float:1.8346486E38)
            r12.setTag(r2, r14)
            oOOO0O0O.o00o0000.Oooo0OO r2 = new oOOO0O0O.o00o0000.Oooo0OO
            r2.<init>(r0, r1, r14, r12)
            r6.addListener(r2)
            r6.addPauseListener(r2)
            oOOO0O0O.o00o0000.OooOOO r1 = r16.OooO()
            r1.HISPj7KHQ7(r2)
            goto L_0x0181
        L_0x014b:
            if (r6 == 0) goto L_0x0060
            int r1 = r6.getVisibility()
            oOOO0O0O.o00o0000.C2678OooOoO.R7N8DF4OVS(r6, r9)
            r5 = r0
            oOOO0O0O.o00o0000.SJowARcXwM r5 = (oOOO0O0O.o00o0000.SJowARcXwM) r5
            oOOO0O0O.o00o0000.C2678OooOoO.eyd3OXAZgV()
            float r2 = oOOO0O0O.o00o0000.SJowARcXwM.Oooo0oO(r2, r7)
            android.animation.ObjectAnimator r2 = r5.Oooo0o(r6, r2, r8)
            if (r2 != 0) goto L_0x016b
            float r3 = oOOO0O0O.o00o0000.SJowARcXwM.Oooo0oO(r3, r7)
            oOOO0O0O.o00o0000.C2678OooOoO.BsUTWEAMAI(r6, r3)
        L_0x016b:
            if (r2 == 0) goto L_0x017d
            oOOO0O0O.o00o0000.Oooo0O0 r1 = new oOOO0O0O.o00o0000.Oooo0O0
            r1.<init>(r4, r6)
            r2.addListener(r1)
            oOOO0O0O.o00o0000.OooOOO r3 = r16.OooO()
            r3.HISPj7KHQ7(r1)
            goto L_0x0180
        L_0x017d:
            oOOO0O0O.o00o0000.C2678OooOoO.R7N8DF4OVS(r6, r1)
        L_0x0180:
            r6 = r2
        L_0x0181:
            return r6
        L_0x0182:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.C2689Oooo0o0.OooO0O0(android.view.ViewGroup, oOOO0O0O.o00o0000.OooOo0O, oOOO0O0O.o00o0000.OooOo0O):android.animation.Animator");
    }

    public final String[] OooOOO() {
        return sTransitionProperties;
    }

    public final boolean OooOOOo(C2676OooOo0O oooOo0O, C2676OooOo0O oooOo0O2) {
        if (oooOo0O == null && oooOo0O2 == null) {
            return false;
        }
        if (oooOo0O != null && oooOo0O2 != null && oooOo0O2.HISPj7KHQ7.containsKey("android:visibility:visibility") != oooOo0O.HISPj7KHQ7.containsKey("android:visibility:visibility")) {
            return false;
        }
        OooO00o Oooo0OO = Oooo0OO(oooOo0O, oooOo0O2);
        if (Oooo0OO.HISPj7KHQ7) {
            return Oooo0OO.eyd3OXAZgV == 0 || Oooo0OO.DxDJysLV5r == 0;
        }
        return false;
    }

    public final void Oooo0o0(int i) {
        this.mMode = i;
    }
}
