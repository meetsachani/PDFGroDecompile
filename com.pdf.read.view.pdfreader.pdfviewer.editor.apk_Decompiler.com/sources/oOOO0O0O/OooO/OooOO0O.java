package oOOO0O0O.OooO;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import com.ironsource.d9;
import java.util.HashMap;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

public final class OooOO0O extends C0387OooOoO {
    private static final String[] h = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> i = new OooO0o();
    private static final Property<OooOO0, PointF> j;
    private static final Property<OooOO0, PointF> k;
    private static final Property<View, PointF> l;
    private static final Property<View, PointF> m;
    private static final Property<View, PointF> n;
    private static C0383OooOOoo r = new Object();
    private int[] o = new int[2];
    private boolean p = false;
    private boolean q = false;

    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.OooO.OooOOoo, java.lang.Object] */
    static {
        Class<PointF> cls = PointF.class;
        j = new Wja3o2vx62("topLeft", 2, cls);
        k = new Wja3o2vx62("bottomRight", 3, cls);
        l = new Wja3o2vx62("bottomRight", 4, cls);
        m = new Wja3o2vx62("topLeft", 5, cls);
        n = new Wja3o2vx62(d9.h.L, 6, cls);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: android.animation.AnimatorSet} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v22, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v23, resolved type: android.animation.ObjectAnimator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v24, resolved type: android.animation.ObjectAnimator} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0252  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator HISPj7KHQ7(android.view.ViewGroup r19, oOOO0O0O.OooO.C0394Oooo00O r20, oOOO0O0O.OooO.C0394Oooo00O r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r5 = 0
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L_0x000f
            if (r3 != 0) goto L_0x0012
        L_0x000f:
            r1 = r7
            goto L_0x0266
        L_0x0012:
            java.util.HashMap r2 = r2.HISPj7KHQ7
            java.util.HashMap r8 = r3.HISPj7KHQ7
            java.lang.String r9 = "android:changeBounds:parent"
            java.lang.Object r10 = r2.get(r9)
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10
            java.lang.Object r9 = r8.get(r9)
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            if (r10 == 0) goto L_0x0028
            if (r9 != 0) goto L_0x002b
        L_0x0028:
            r1 = r7
            goto L_0x0266
        L_0x002b:
            android.view.View r3 = r3.Wja3o2vx62
            boolean r11 = r0.q
            if (r11 == 0) goto L_0x00d2
            oOOO0O0O.OooO.Oooo00O r11 = r0.OooOOO0(r10, r6)
            if (r11 != 0) goto L_0x003b
            if (r10 != r9) goto L_0x0041
            goto L_0x00d2
        L_0x003b:
            android.view.View r10 = r11.Wja3o2vx62
            if (r9 != r10) goto L_0x0041
            goto L_0x00d2
        L_0x0041:
            java.lang.String r4 = "android:changeBounds:windowX"
            java.lang.Object r9 = r2.get(r4)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            java.lang.String r10 = "android:changeBounds:windowY"
            java.lang.Object r2 = r2.get(r10)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r4 = r8.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r8 = r8.get(r10)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            if (r9 != r4) goto L_0x0075
            if (r2 == r8) goto L_0x0072
            goto L_0x0075
        L_0x0072:
            r1 = r7
            goto L_0x0266
        L_0x0075:
            int[] r10 = r0.o
            r1.getLocationInWindow(r10)
            int r10 = r3.getWidth()
            int r11 = r3.getHeight()
            android.graphics.Bitmap$Config r12 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r10, r11, r12)
            android.graphics.Canvas r11 = new android.graphics.Canvas
            r11.<init>(r10)
            r3.draw(r11)
            android.graphics.drawable.BitmapDrawable r11 = new android.graphics.drawable.BitmapDrawable
            r11.<init>(r10)
            float r10 = oOOO0O0O.OooO.eyd3OXAZgV.cWbN6pumKk(r3)
            r12 = 0
            oOOO0O0O.OooO.eyd3OXAZgV.HISPj7KHQ7(r3, r12)
            oOOO0O0O.OooO.HISPj7KHQ7 r12 = new oOOO0O0O.OooO.HISPj7KHQ7
            r12.<init>(r1)
            r12.HISPj7KHQ7(r11)
            oOOO0O0O.OooO.OooOOo r12 = r18.OooOooo()
            int[] r13 = r0.o
            r5 = r13[r5]
            int r9 = r9 - r5
            float r9 = (float) r9
            r6 = r13[r6]
            int r2 = r2 - r6
            float r2 = (float) r2
            int r4 = r4 - r5
            float r4 = (float) r4
            int r8 = r8 - r6
            float r5 = (float) r8
            android.graphics.Path r2 = r12.HISPj7KHQ7(r9, r2, r4, r5)
            android.util.Property<android.graphics.drawable.Drawable, android.graphics.PointF> r4 = i
            android.animation.PropertyValuesHolder r2 = android.animation.PropertyValuesHolder.ofObject(r4, r7, r2)
            android.animation.PropertyValuesHolder[] r2 = new android.animation.PropertyValuesHolder[]{r2}
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r11, r2)
            oOOO0O0O.OooO.OooO0oO r4 = new oOOO0O0O.OooO.OooO0oO
            r4.<init>(r1, r11, r3, r10)
            r2.addListener(r4)
            return r2
        L_0x00d2:
            java.lang.String r1 = "android:changeBounds:bounds"
            java.lang.Object r9 = r2.get(r1)
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            java.lang.Object r1 = r8.get(r1)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            int r10 = r9.left
            int r14 = r1.left
            int r11 = r9.top
            int r15 = r1.top
            int r12 = r9.right
            int r13 = r1.right
            int r9 = r9.bottom
            int r1 = r1.bottom
            int r5 = r12 - r10
            int r7 = r9 - r11
            int r4 = r13 - r14
            int r6 = r1 - r15
            r20 = r3
            java.lang.String r3 = "android:changeBounds:clip"
            java.lang.Object r2 = r2.get(r3)
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            java.lang.Object r3 = r8.get(r3)
            android.graphics.Rect r3 = (android.graphics.Rect) r3
            if (r5 == 0) goto L_0x010c
            if (r7 != 0) goto L_0x0110
        L_0x010c:
            if (r4 == 0) goto L_0x0121
            if (r6 == 0) goto L_0x0121
        L_0x0110:
            if (r10 != r14) goto L_0x0117
            if (r11 == r15) goto L_0x0115
            goto L_0x0117
        L_0x0115:
            r8 = 0
            goto L_0x0118
        L_0x0117:
            r8 = 1
        L_0x0118:
            if (r12 != r13) goto L_0x011c
            if (r9 == r1) goto L_0x0122
        L_0x011c:
            r17 = 1
            int r8 = r8 + 1
            goto L_0x0122
        L_0x0121:
            r8 = 0
        L_0x0122:
            if (r2 == 0) goto L_0x012e
            boolean r17 = r2.equals(r3)
            if (r17 == 0) goto L_0x012b
            goto L_0x012e
        L_0x012b:
            r17 = 1
            goto L_0x0133
        L_0x012e:
            if (r2 != 0) goto L_0x0135
            if (r3 == 0) goto L_0x0135
            goto L_0x012b
        L_0x0133:
            int r8 = r8 + 1
        L_0x0135:
            if (r8 <= 0) goto L_0x0265
            r19 = r3
            boolean r3 = r0.p
            if (r3 != 0) goto L_0x01c7
            r3 = r20
            oOOO0O0O.OooO.eyd3OXAZgV.eyd3OXAZgV(r3, r10, r11, r12, r9)
            r2 = 2
            if (r8 != r2) goto L_0x019f
            if (r5 != r4) goto L_0x0159
            if (r7 != r6) goto L_0x0159
            oOOO0O0O.OooO.OooOOo r1 = r18.OooOooo()
            float r2 = (float) r10
            float r4 = (float) r11
            float r5 = (float) r14
            float r6 = (float) r15
            android.graphics.Path r1 = r1.HISPj7KHQ7(r2, r4, r5, r6)
            android.util.Property<android.view.View, android.graphics.PointF> r2 = n
        L_0x0157:
            r4 = 0
            goto L_0x01c2
        L_0x0159:
            oOOO0O0O.OooO.OooOO0 r2 = new oOOO0O0O.OooO.OooOO0
            r2.<init>(r3)
            oOOO0O0O.OooO.OooOOo r4 = r18.OooOooo()
            float r5 = (float) r10
            float r6 = (float) r11
            float r7 = (float) r14
            float r8 = (float) r15
            android.graphics.Path r4 = r4.HISPj7KHQ7(r5, r6, r7, r8)
            android.util.Property<oOOO0O0O.OooO.OooOO0, android.graphics.PointF> r5 = j
            r6 = 0
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofObject(r2, r5, r6, r4)
            oOOO0O0O.OooO.OooOOo r5 = r18.OooOooo()
            float r7 = (float) r12
            float r8 = (float) r9
            float r9 = (float) r13
            float r1 = (float) r1
            android.graphics.Path r1 = r5.HISPj7KHQ7(r7, r8, r9, r1)
            android.util.Property<oOOO0O0O.OooO.OooOO0, android.graphics.PointF> r5 = k
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofObject(r2, r5, r6, r1)
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            r6 = 2
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r7 = 0
            r6[r7] = r4
            r4 = 1
            r6[r4] = r1
            r5.playTogether(r6)
            oOOO0O0O.OooO.OooO0oo r1 = new oOOO0O0O.OooO.OooO0oo
            r1.<init>(r2)
            r5.addListener(r1)
        L_0x019c:
            r4 = 1
            goto L_0x024a
        L_0x019f:
            if (r10 != r14) goto L_0x01b3
            if (r11 == r15) goto L_0x01a4
            goto L_0x01b3
        L_0x01a4:
            oOOO0O0O.OooO.OooOOo r2 = r18.OooOooo()
            float r4 = (float) r12
            float r5 = (float) r9
            float r6 = (float) r13
            float r1 = (float) r1
            android.graphics.Path r1 = r2.HISPj7KHQ7(r4, r5, r6, r1)
            android.util.Property<android.view.View, android.graphics.PointF> r2 = l
            goto L_0x0157
        L_0x01b3:
            oOOO0O0O.OooO.OooOOo r1 = r18.OooOooo()
            float r2 = (float) r10
            float r4 = (float) r11
            float r5 = (float) r14
            float r6 = (float) r15
            android.graphics.Path r1 = r1.HISPj7KHQ7(r2, r4, r5, r6)
            android.util.Property<android.view.View, android.graphics.PointF> r2 = m
            goto L_0x0157
        L_0x01c2:
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofObject(r3, r2, r4, r1)
            goto L_0x019c
        L_0x01c7:
            r3 = r20
            int r8 = java.lang.Math.max(r5, r4)
            int r8 = r8 + r10
            int r9 = java.lang.Math.max(r7, r6)
            int r9 = r9 + r11
            oOOO0O0O.OooO.eyd3OXAZgV.eyd3OXAZgV(r3, r10, r11, r8, r9)
            if (r10 != r14) goto L_0x01dd
            if (r11 == r15) goto L_0x01db
            goto L_0x01dd
        L_0x01db:
            r8 = 0
            goto L_0x01f0
        L_0x01dd:
            oOOO0O0O.OooO.OooOOo r8 = r18.OooOooo()
            float r9 = (float) r10
            float r10 = (float) r11
            float r11 = (float) r14
            float r12 = (float) r15
            android.graphics.Path r8 = r8.HISPj7KHQ7(r9, r10, r11, r12)
            android.util.Property<android.view.View, android.graphics.PointF> r9 = n
            r10 = 0
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofObject(r3, r9, r10, r8)
        L_0x01f0:
            if (r2 != 0) goto L_0x01f9
            android.graphics.Rect r2 = new android.graphics.Rect
            r9 = 0
            r2.<init>(r9, r9, r5, r7)
            goto L_0x01fa
        L_0x01f9:
            r9 = 0
        L_0x01fa:
            if (r19 != 0) goto L_0x0202
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>(r9, r9, r4, r6)
            goto L_0x0204
        L_0x0202:
            r5 = r19
        L_0x0204:
            boolean r4 = r2.equals(r5)
            if (r4 != 0) goto L_0x022d
            int r4 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            r3.setClipBounds(r2)
            oOOO0O0O.OooO.OooOOoo r4 = r
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
            java.lang.String r5 = "clipBounds"
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofObject(r3, r5, r4, r2)
            oOOO0O0O.OooO.OooO r2 = new oOOO0O0O.OooO.OooO
            r11 = r2
            r12 = r3
            r4 = r13
            r13 = r19
            r16 = r4
            r17 = r1
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r7.addListener(r2)
            goto L_0x022e
        L_0x022d:
            r7 = 0
        L_0x022e:
            if (r8 != 0) goto L_0x0233
            r5 = r7
            goto L_0x019c
        L_0x0233:
            if (r7 != 0) goto L_0x0238
            r5 = r8
            goto L_0x019c
        L_0x0238:
            android.animation.AnimatorSet r1 = new android.animation.AnimatorSet
            r1.<init>()
            r2 = 2
            android.animation.Animator[] r2 = new android.animation.Animator[r2]
            r4 = 0
            r2[r4] = r8
            r4 = 1
            r2[r4] = r7
            r1.playTogether(r2)
            r5 = r1
        L_0x024a:
            android.view.ViewParent r1 = r3.getParent()
            boolean r1 = r1 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x0264
            android.view.ViewParent r1 = r3.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            oOOO0O0O.OooO.C0396Oooo0O0.HISPj7KHQ7(r1, r4)
            oOOO0O0O.OooO.OooO0o0 r2 = new oOOO0O0O.OooO.OooO0o0
            r3 = 0
            r2.<init>(r1, r3)
            r0.OooO0O0(r2)
        L_0x0264:
            return r5
        L_0x0265:
            r1 = 0
        L_0x0266:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO.OooOO0O.HISPj7KHQ7(android.view.ViewGroup, oOOO0O0O.OooO.Oooo00O, oOOO0O0O.OooO.Oooo00O):android.animation.Animator");
    }

    public final void OooO0OO(C0394Oooo00O oooo00O) {
        Oooo0OO(oooo00O);
    }

    public final String[] OooOO0O() {
        return h;
    }

    public final void OooOOo0(C0394Oooo00O oooo00O) {
        Oooo0OO(oooo00O);
    }

    public final void Oooo0OO(C0394Oooo00O oooo00O) {
        View view = oooo00O.Wja3o2vx62;
        int i2 = C0456R7N8DF4OVS.HISPj7KHQ7;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            HashMap hashMap = oooo00O.HISPj7KHQ7;
            hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            hashMap.put("android:changeBounds:parent", oooo00O.Wja3o2vx62.getParent());
            if (this.q) {
                oooo00O.Wja3o2vx62.getLocationInWindow(this.o);
                hashMap.put("android:changeBounds:windowX", Integer.valueOf(this.o[0]));
                hashMap.put("android:changeBounds:windowY", Integer.valueOf(this.o[1]));
            }
            if (this.p) {
                hashMap.put("android:changeBounds:clip", view.getClipBounds());
            }
        }
    }
}
