package oOOO0O0O.OooO;

import java.util.HashMap;

public abstract class OooO0O0 extends C0387OooOoO {
    private static final String[] h = {"android:visibility:visibility", "android:visibility:parent"};
    private int i = 3;

    public static void Oooo0o(C0394Oooo00O oooo00O) {
        int visibility = oooo00O.Wja3o2vx62.getVisibility();
        HashMap hashMap = oooo00O.HISPj7KHQ7;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        hashMap.put("android:visibility:parent", oooo00O.Wja3o2vx62.getParent());
        int[] iArr = new int[2];
        oooo00O.Wja3o2vx62.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OooO.OooO00o, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006c, code lost:
        if (r9 == 0) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0076, code lost:
        if (r0.BsUTWEAMAI == null) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0086, code lost:
        if (r0.eyd3OXAZgV == 0) goto L_0x0088;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0058 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.OooO.OooO00o Oooo0o0(oOOO0O0O.OooO.C0394Oooo00O r8, oOOO0O0O.OooO.C0394Oooo00O r9) {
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
        L_0x004f:
            r0.R7N8DF4OVS = r2
            goto L_0x0055
        L_0x0052:
            r0.DxDJysLV5r = r3
            goto L_0x004f
        L_0x0055:
            r2 = 1
            if (r8 == 0) goto L_0x0079
            if (r9 == 0) goto L_0x0079
            int r8 = r0.eyd3OXAZgV
            int r9 = r0.DxDJysLV5r
            if (r8 != r9) goto L_0x0067
            android.view.ViewGroup r3 = r0.BsUTWEAMAI
            android.view.ViewGroup r4 = r0.R7N8DF4OVS
            if (r3 != r4) goto L_0x0067
            return r0
        L_0x0067:
            if (r8 == r9) goto L_0x006f
            if (r8 != 0) goto L_0x006c
            goto L_0x0088
        L_0x006c:
            if (r9 != 0) goto L_0x008c
            goto L_0x007f
        L_0x006f:
            android.view.ViewGroup r8 = r0.R7N8DF4OVS
            if (r8 != 0) goto L_0x0074
            goto L_0x0088
        L_0x0074:
            android.view.ViewGroup r8 = r0.BsUTWEAMAI
            if (r8 != 0) goto L_0x008c
            goto L_0x007f
        L_0x0079:
            if (r8 != 0) goto L_0x0082
            int r8 = r0.DxDJysLV5r
            if (r8 != 0) goto L_0x0082
        L_0x007f:
            r0.Wja3o2vx62 = r2
            goto L_0x008a
        L_0x0082:
            if (r9 != 0) goto L_0x008c
            int r8 = r0.eyd3OXAZgV
            if (r8 != 0) goto L_0x008c
        L_0x0088:
            r0.Wja3o2vx62 = r1
        L_0x008a:
            r0.HISPj7KHQ7 = r2
        L_0x008c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO.OooO0O0.Oooo0o0(oOOO0O0O.OooO.Oooo00O, oOOO0O0O.OooO.Oooo00O):oOOO0O0O.OooO.OooO00o");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0046, code lost:
        r13 = (java.lang.Float) r13.HISPj7KHQ7.get("android:fade:transitionAlpha");
     */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x013e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator HISPj7KHQ7(android.view.ViewGroup r12, oOOO0O0O.OooO.C0394Oooo00O r13, oOOO0O0O.OooO.C0394Oooo00O r14) {
        /*
            r11 = this;
            oOOO0O0O.OooO.OooO00o r0 = Oooo0o0(r13, r14)
            boolean r1 = r0.HISPj7KHQ7
            r2 = 0
            if (r1 == 0) goto L_0x0173
            android.view.ViewGroup r1 = r0.BsUTWEAMAI
            if (r1 != 0) goto L_0x0011
            android.view.ViewGroup r1 = r0.R7N8DF4OVS
            if (r1 == 0) goto L_0x0173
        L_0x0011:
            boolean r1 = r0.Wja3o2vx62
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r4 = "android:fade:transitionAlpha"
            r5 = 0
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L_0x0061
            int r12 = r11.i
            r12 = r12 & r7
            if (r12 != r7) goto L_0x0060
            if (r14 != 0) goto L_0x0024
            goto L_0x0060
        L_0x0024:
            if (r13 != 0) goto L_0x003f
            android.view.View r12 = r14.Wja3o2vx62
            android.view.ViewParent r12 = r12.getParent()
            android.view.View r12 = (android.view.View) r12
            oOOO0O0O.OooO.Oooo00O r0 = r11.OooOOO0(r12, r6)
            oOOO0O0O.OooO.Oooo00O r12 = r11.eyd3OXAZgV(r12, r6)
            oOOO0O0O.OooO.OooO00o r12 = Oooo0o0(r0, r12)
            boolean r12 = r12.HISPj7KHQ7
            if (r12 == 0) goto L_0x003f
            goto L_0x0060
        L_0x003f:
            android.view.View r12 = r14.Wja3o2vx62
            r14 = r11
            oOOO0O0O.OooO.OooOOO0 r14 = (oOOO0O0O.OooO.OooOOO0) r14
            if (r13 == 0) goto L_0x0055
            java.util.HashMap r13 = r13.HISPj7KHQ7
            java.lang.Object r13 = r13.get(r4)
            java.lang.Float r13 = (java.lang.Float) r13
            if (r13 == 0) goto L_0x0055
            float r13 = r13.floatValue()
            goto L_0x0056
        L_0x0055:
            r13 = r5
        L_0x0056:
            int r0 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r5 = r13
        L_0x005c:
            android.animation.ObjectAnimator r2 = r14.Oooo0oO(r12, r5, r3)
        L_0x0060:
            return r2
        L_0x0061:
            int r0 = r0.DxDJysLV5r
            int r1 = r11.i
            r8 = 2
            r1 = r1 & r8
            if (r1 == r8) goto L_0x006b
            goto L_0x0173
        L_0x006b:
            if (r13 == 0) goto L_0x0070
            android.view.View r1 = r13.Wja3o2vx62
            goto L_0x0071
        L_0x0070:
            r1 = r2
        L_0x0071:
            if (r14 == 0) goto L_0x0076
            android.view.View r14 = r14.Wja3o2vx62
            goto L_0x0077
        L_0x0076:
            r14 = r2
        L_0x0077:
            if (r14 == 0) goto L_0x0094
            android.view.ViewParent r9 = r14.getParent()
            if (r9 != 0) goto L_0x0080
            goto L_0x0094
        L_0x0080:
            r9 = 4
            if (r0 != r9) goto L_0x0084
            goto L_0x0086
        L_0x0084:
            if (r1 != r14) goto L_0x0088
        L_0x0086:
            r1 = r2
            goto L_0x00e1
        L_0x0088:
            boolean r14 = r11.o0000Oo0
            if (r14 == 0) goto L_0x008d
            goto L_0x00dd
        L_0x008d:
            android.view.ViewParent r14 = r1.getParent()
            android.view.View r14 = (android.view.View) r14
            goto L_0x00bf
        L_0x0094:
            if (r14 == 0) goto L_0x0098
            r1 = r14
            goto L_0x00dd
        L_0x0098:
            if (r1 == 0) goto L_0x00df
            android.view.ViewParent r14 = r1.getParent()
            if (r14 != 0) goto L_0x00a1
            goto L_0x00dd
        L_0x00a1:
            android.view.ViewParent r14 = r1.getParent()
            boolean r14 = r14 instanceof android.view.View
            if (r14 == 0) goto L_0x00df
            android.view.ViewParent r14 = r1.getParent()
            android.view.View r14 = (android.view.View) r14
            oOOO0O0O.OooO.Oooo00O r9 = r11.eyd3OXAZgV(r14, r7)
            oOOO0O0O.OooO.Oooo00O r10 = r11.OooOOO0(r14, r7)
            oOOO0O0O.OooO.OooO00o r9 = Oooo0o0(r9, r10)
            boolean r9 = r9.HISPj7KHQ7
            if (r9 != 0) goto L_0x00c4
        L_0x00bf:
            android.widget.ImageView r1 = oOOO0O0O.OooO.Oooo000.HISPj7KHQ7(r1, r12, r14)
            goto L_0x00dd
        L_0x00c4:
            android.view.ViewParent r9 = r14.getParent()
            if (r9 != 0) goto L_0x00dc
            int r14 = r14.getId()
            r9 = -1
            if (r14 == r9) goto L_0x00dc
            android.view.View r14 = r12.findViewById(r14)
            if (r14 == 0) goto L_0x00dc
            boolean r14 = r11.o0000Oo0
            if (r14 == 0) goto L_0x00dc
            goto L_0x00dd
        L_0x00dc:
            r1 = r2
        L_0x00dd:
            r14 = r2
            goto L_0x00e1
        L_0x00df:
            r14 = r2
            r1 = r14
        L_0x00e1:
            if (r1 == 0) goto L_0x013c
            if (r13 == 0) goto L_0x013c
            java.util.HashMap r13 = r13.HISPj7KHQ7
            java.lang.String r14 = "android:visibility:screenLocation"
            java.lang.Object r14 = r13.get(r14)
            int[] r14 = (int[]) r14
            r0 = r14[r6]
            r14 = r14[r7]
            int[] r2 = new int[r8]
            r12.getLocationOnScreen(r2)
            r6 = r2[r6]
            int r0 = r0 - r6
            int r6 = r1.getLeft()
            int r0 = r0 - r6
            r1.offsetLeftAndRight(r0)
            r0 = r2[r7]
            int r14 = r14 - r0
            int r0 = r1.getTop()
            int r14 = r14 - r0
            r1.offsetTopAndBottom(r14)
            oOOO0O0O.OooO.Oooo0 r14 = new oOOO0O0O.OooO.Oooo0
            r14.<init>(r12)
            r14.HISPj7KHQ7(r1)
            r12 = r11
            oOOO0O0O.OooO.OooOOO0 r12 = (oOOO0O0O.OooO.OooOOO0) r12
            oOOO0O0O.OooO.eyd3OXAZgV.SJowARcXwM(r1)
            java.lang.Object r13 = r13.get(r4)
            java.lang.Float r13 = (java.lang.Float) r13
            if (r13 == 0) goto L_0x0128
            float r3 = r13.floatValue()
        L_0x0128:
            android.animation.ObjectAnimator r2 = r12.Oooo0oO(r1, r3, r5)
            if (r2 != 0) goto L_0x0132
            r14.Wja3o2vx62(r1)
            goto L_0x0173
        L_0x0132:
            oOOO0O0O.OooO.SJowARcXwM r12 = new oOOO0O0O.OooO.SJowARcXwM
            r13 = 0
            r12.<init>((int) r13, (android.view.KeyEvent.Callback) r1, (java.lang.Object) r14)
            r2.addListener(r12)
            goto L_0x0173
        L_0x013c:
            if (r14 == 0) goto L_0x0173
            int r12 = r14.getVisibility()
            oOOO0O0O.OooO.eyd3OXAZgV.Wja3o2vx62(r14, r6)
            r1 = r11
            oOOO0O0O.OooO.OooOOO0 r1 = (oOOO0O0O.OooO.OooOOO0) r1
            oOOO0O0O.OooO.eyd3OXAZgV.SJowARcXwM(r14)
            if (r13 == 0) goto L_0x015b
            java.util.HashMap r13 = r13.HISPj7KHQ7
            java.lang.Object r13 = r13.get(r4)
            java.lang.Float r13 = (java.lang.Float) r13
            if (r13 == 0) goto L_0x015b
            float r3 = r13.floatValue()
        L_0x015b:
            android.animation.ObjectAnimator r2 = r1.Oooo0oO(r14, r3, r5)
            if (r2 == 0) goto L_0x0170
            oOOO0O0O.OooO.OyIbF7L6XB r12 = new oOOO0O0O.OooO.OyIbF7L6XB
            r12.<init>(r0, r14)
            r2.addListener(r12)
            r2.addPauseListener(r12)
            r11.OooO0O0(r12)
            goto L_0x0173
        L_0x0170:
            oOOO0O0O.OooO.eyd3OXAZgV.Wja3o2vx62(r14, r12)
        L_0x0173:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO.OooO0O0.HISPj7KHQ7(android.view.ViewGroup, oOOO0O0O.OooO.Oooo00O, oOOO0O0O.OooO.Oooo00O):android.animation.Animator");
    }

    public final boolean OooO(C0394Oooo00O oooo00O, C0394Oooo00O oooo00O2) {
        if (oooo00O == null && oooo00O2 == null) {
            return false;
        }
        if (oooo00O != null && oooo00O2 != null && oooo00O2.HISPj7KHQ7.containsKey("android:visibility:visibility") != oooo00O.HISPj7KHQ7.containsKey("android:visibility:visibility")) {
            return false;
        }
        OooO00o Oooo0o0 = Oooo0o0(oooo00O, oooo00O2);
        if (Oooo0o0.HISPj7KHQ7) {
            return Oooo0o0.eyd3OXAZgV == 0 || Oooo0o0.DxDJysLV5r == 0;
        }
        return false;
    }

    public final String[] OooOO0O() {
        return h;
    }

    public final void OooOOo0(C0394Oooo00O oooo00O) {
        Oooo0o(oooo00O);
    }

    public final void Oooo0OO(int i2) {
        this.i = i2;
    }
}
