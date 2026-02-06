package oOOO0O0O.o00o0000;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.HashMap;
import oOOO0O0O.OooO.Wja3o2vx62;

public final class R7N8DF4OVS extends OooOOO {
    private static final Property<View, PointF> BOTTOM_RIGHT_ONLY_PROPERTY;
    private static final Property<BsUTWEAMAI, PointF> BOTTOM_RIGHT_PROPERTY;
    private static final Property<View, PointF> POSITION_PROPERTY;
    private static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
    private static final String PROPNAME_CLIP = "android:changeBounds:clip";
    private static final String PROPNAME_PARENT = "android:changeBounds:parent";
    private static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
    private static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
    private static final Property<View, PointF> TOP_LEFT_ONLY_PROPERTY;
    private static final Property<BsUTWEAMAI, PointF> TOP_LEFT_PROPERTY;
    private static final C2669OooO0oo sRectEvaluator = new Object();
    private static final String[] sTransitionProperties = {PROPNAME_BOUNDS, PROPNAME_CLIP, PROPNAME_PARENT, PROPNAME_WINDOW_X, PROPNAME_WINDOW_Y};
    private boolean mResizeClip = false;

    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.o00o0000.OooO0oo, java.lang.Object] */
    static {
        Class<PointF> cls = PointF.class;
        TOP_LEFT_PROPERTY = new Wja3o2vx62("topLeft", 8, cls);
        BOTTOM_RIGHT_PROPERTY = new Wja3o2vx62("bottomRight", 9, cls);
        BOTTOM_RIGHT_ONLY_PROPERTY = new Wja3o2vx62("bottomRight", 10, cls);
        TOP_LEFT_ONLY_PROPERTY = new Wja3o2vx62("topLeft", 11, cls);
        POSITION_PROPERTY = new Wja3o2vx62(d9.h.L, 12, cls);
    }

    public final void DxDJysLV5r(C2676OooOo0O oooOo0O) {
        Oooo0O0(oooOo0O);
    }

    /* JADX WARNING: type inference failed for: r3v8, types: [android.animation.ObjectAnimator, android.animation.Animator] */
    /* JADX WARNING: type inference failed for: r2v14, types: [android.animation.ObjectAnimator] */
    /* JADX WARNING: type inference failed for: r1v15, types: [android.animation.ObjectAnimator] */
    /* JADX WARNING: type inference failed for: r1v18, types: [android.animation.ObjectAnimator] */
    /* JADX WARNING: type inference failed for: r1v25, types: [android.animation.ObjectAnimator] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator OooO0O0(android.view.ViewGroup r25, oOOO0O0O.o00o0000.C2676OooOo0O r26, oOOO0O0O.o00o0000.C2676OooOo0O r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r2 = r27
            if (r1 == 0) goto L_0x000a
            if (r2 != 0) goto L_0x000e
        L_0x000a:
            r1 = r0
            r0 = 0
            goto L_0x01f7
        L_0x000e:
            java.util.HashMap r1 = r1.HISPj7KHQ7
            java.util.HashMap r7 = r2.HISPj7KHQ7
            java.lang.String r8 = "android:changeBounds:parent"
            java.lang.Object r9 = r1.get(r8)
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            java.lang.Object r8 = r7.get(r8)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            if (r9 == 0) goto L_0x0024
            if (r8 != 0) goto L_0x0028
        L_0x0024:
            r1 = r0
            r0 = 0
            goto L_0x01f7
        L_0x0028:
            java.lang.String r8 = "android:changeBounds:bounds"
            java.lang.Object r9 = r1.get(r8)
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            java.lang.Object r8 = r7.get(r8)
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            int r15 = r9.left
            int r14 = r8.left
            int r13 = r9.top
            int r12 = r8.top
            int r11 = r9.right
            int r10 = r8.right
            int r9 = r9.bottom
            int r8 = r8.bottom
            int r6 = r11 - r15
            int r4 = r9 - r13
            int r3 = r10 - r14
            int r5 = r8 - r12
            java.lang.String r2 = "android:changeBounds:clip"
            java.lang.Object r1 = r1.get(r2)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r2 = r7.get(r2)
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            if (r6 == 0) goto L_0x0060
            if (r4 != 0) goto L_0x0064
        L_0x0060:
            if (r3 == 0) goto L_0x0075
            if (r5 == 0) goto L_0x0075
        L_0x0064:
            if (r15 != r14) goto L_0x006b
            if (r13 == r12) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r7 = 0
            goto L_0x006c
        L_0x006b:
            r7 = 1
        L_0x006c:
            if (r11 != r10) goto L_0x0070
            if (r9 == r8) goto L_0x0076
        L_0x0070:
            r16 = 1
            int r7 = r7 + 1
            goto L_0x0076
        L_0x0075:
            r7 = 0
        L_0x0076:
            if (r1 == 0) goto L_0x0082
            boolean r16 = r1.equals(r2)
            if (r16 == 0) goto L_0x007f
            goto L_0x0082
        L_0x007f:
            r16 = 1
            goto L_0x0087
        L_0x0082:
            if (r1 != 0) goto L_0x0089
            if (r2 == 0) goto L_0x0089
            goto L_0x007f
        L_0x0087:
            int r7 = r7 + 1
        L_0x0089:
            if (r7 <= 0) goto L_0x01f5
            r26 = r2
            boolean r2 = r0.mResizeClip
            r0 = r27
            android.view.View r0 = r0.Wja3o2vx62
            if (r2 != 0) goto L_0x012a
            oOOO0O0O.o00o0000.C2678OooOoO.DxDJysLV5r(r0, r15, r13, r11, r9)
            r1 = 2
            if (r7 != r1) goto L_0x00ff
            if (r6 != r3) goto L_0x00b7
            if (r4 != r5) goto L_0x00b7
            oOOO0O0O.o00o0000.OooO0oO r1 = r24.OooO0oo()
            float r2 = (float) r15
            float r3 = (float) r13
            float r4 = (float) r14
            float r5 = (float) r12
            android.graphics.Path r1 = r1.HISPj7KHQ7(r2, r3, r4, r5)
            android.util.Property<android.view.View, android.graphics.PointF> r2 = POSITION_PROPERTY
            android.animation.ObjectAnimator r1 = oOOO0O0O.o00o0000.OooO0o.HISPj7KHQ7(r0, r2, r1)
        L_0x00b1:
            r2 = 1
            r3 = r1
            r1 = r24
            goto L_0x01d7
        L_0x00b7:
            oOOO0O0O.o00o0000.BsUTWEAMAI r1 = new oOOO0O0O.o00o0000.BsUTWEAMAI
            r1.<init>(r0)
            oOOO0O0O.o00o0000.OooO0oO r2 = r24.OooO0oo()
            float r3 = (float) r15
            float r4 = (float) r13
            float r5 = (float) r14
            float r6 = (float) r12
            android.graphics.Path r2 = r2.HISPj7KHQ7(r3, r4, r5, r6)
            android.util.Property<oOOO0O0O.o00o0000.BsUTWEAMAI, android.graphics.PointF> r3 = TOP_LEFT_PROPERTY
            android.animation.ObjectAnimator r2 = oOOO0O0O.o00o0000.OooO0o.HISPj7KHQ7(r1, r3, r2)
            oOOO0O0O.o00o0000.OooO0oO r3 = r24.OooO0oo()
            float r4 = (float) r11
            float r5 = (float) r9
            float r6 = (float) r10
            float r7 = (float) r8
            android.graphics.Path r3 = r3.HISPj7KHQ7(r4, r5, r6, r7)
            android.util.Property<oOOO0O0O.o00o0000.BsUTWEAMAI, android.graphics.PointF> r4 = BOTTOM_RIGHT_PROPERTY
            android.animation.ObjectAnimator r3 = oOOO0O0O.o00o0000.OooO0o.HISPj7KHQ7(r1, r4, r3)
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            r5 = 2
            android.animation.Animator[] r5 = new android.animation.Animator[r5]
            r6 = 0
            r5[r6] = r2
            r2 = 1
            r5[r2] = r3
            r4.playTogether(r5)
            oOOO0O0O.o00o0000.Wja3o2vx62 r2 = new oOOO0O0O.o00o0000.Wja3o2vx62
            r2.<init>(r1)
            r4.addListener(r2)
            r2 = 1
            r1 = r24
            r3 = r4
            goto L_0x01d7
        L_0x00ff:
            if (r15 != r14) goto L_0x0117
            if (r13 == r12) goto L_0x0104
            goto L_0x0117
        L_0x0104:
            oOOO0O0O.o00o0000.OooO0oO r1 = r24.OooO0oo()
            float r2 = (float) r11
            float r3 = (float) r9
            float r4 = (float) r10
            float r5 = (float) r8
            android.graphics.Path r1 = r1.HISPj7KHQ7(r2, r3, r4, r5)
            android.util.Property<android.view.View, android.graphics.PointF> r2 = BOTTOM_RIGHT_ONLY_PROPERTY
            android.animation.ObjectAnimator r1 = oOOO0O0O.o00o0000.OooO0o.HISPj7KHQ7(r0, r2, r1)
            goto L_0x00b1
        L_0x0117:
            oOOO0O0O.o00o0000.OooO0oO r1 = r24.OooO0oo()
            float r2 = (float) r15
            float r3 = (float) r13
            float r4 = (float) r14
            float r5 = (float) r12
            android.graphics.Path r1 = r1.HISPj7KHQ7(r2, r3, r4, r5)
            android.util.Property<android.view.View, android.graphics.PointF> r2 = TOP_LEFT_ONLY_PROPERTY
            android.animation.ObjectAnimator r1 = oOOO0O0O.o00o0000.OooO0o.HISPj7KHQ7(r0, r2, r1)
            goto L_0x00b1
        L_0x012a:
            int r2 = java.lang.Math.max(r6, r3)
            int r7 = java.lang.Math.max(r4, r5)
            int r2 = r2 + r15
            int r7 = r7 + r13
            oOOO0O0O.o00o0000.C2678OooOoO.DxDJysLV5r(r0, r15, r13, r2, r7)
            if (r15 != r14) goto L_0x0144
            if (r13 == r12) goto L_0x013c
            goto L_0x0144
        L_0x013c:
            r16 = r10
            r17 = r11
            r18 = r13
            r2 = 0
            goto L_0x015c
        L_0x0144:
            oOOO0O0O.o00o0000.OooO0oO r2 = r24.OooO0oo()
            float r7 = (float) r15
            r16 = r10
            float r10 = (float) r13
            r17 = r11
            float r11 = (float) r14
            r18 = r13
            float r13 = (float) r12
            android.graphics.Path r2 = r2.HISPj7KHQ7(r7, r10, r11, r13)
            android.util.Property<android.view.View, android.graphics.PointF> r7 = POSITION_PROPERTY
            android.animation.ObjectAnimator r2 = oOOO0O0O.o00o0000.OooO0o.HISPj7KHQ7(r0, r7, r2)
        L_0x015c:
            if (r1 != 0) goto L_0x0160
            r13 = 1
            goto L_0x0161
        L_0x0160:
            r13 = 0
        L_0x0161:
            if (r13 == 0) goto L_0x016a
            android.graphics.Rect r1 = new android.graphics.Rect
            r7 = 0
            r1.<init>(r7, r7, r6, r4)
            goto L_0x016b
        L_0x016a:
            r7 = 0
        L_0x016b:
            if (r26 != 0) goto L_0x016f
            r4 = 1
            goto L_0x0170
        L_0x016f:
            r4 = r7
        L_0x0170:
            if (r4 == 0) goto L_0x0178
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r7, r7, r3, r5)
            goto L_0x017a
        L_0x0178:
            r6 = r26
        L_0x017a:
            boolean r3 = r1.equals(r6)
            if (r3 != 0) goto L_0x01ba
            r0.setClipBounds(r1)
            oOOO0O0O.o00o0000.OooO0oo r3 = sRectEvaluator
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r6}
            java.lang.String r7 = "clipBounds"
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofObject(r0, r7, r3, r5)
            oOOO0O0O.o00o0000.eyd3OXAZgV r5 = new oOOO0O0O.o00o0000.eyd3OXAZgV
            r7 = r16
            r10 = r5
            r19 = r17
            r11 = r0
            r21 = r12
            r12 = r1
            r1 = r18
            r20 = r14
            r14 = r6
            r6 = r15
            r15 = r4
            r16 = r6
            r17 = r1
            r18 = r19
            r19 = r9
            r22 = r7
            r23 = r8
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r3.addListener(r5)
            r1 = r24
            r1.HISPj7KHQ7(r5)
            r6 = r3
            goto L_0x01bd
        L_0x01ba:
            r1 = r24
            r6 = 0
        L_0x01bd:
            if (r2 != 0) goto L_0x01c2
            r3 = r6
        L_0x01c0:
            r2 = 1
            goto L_0x01d7
        L_0x01c2:
            if (r6 != 0) goto L_0x01c6
            r3 = r2
            goto L_0x01c0
        L_0x01c6:
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            r4 = 2
            android.animation.Animator[] r4 = new android.animation.Animator[r4]
            r5 = 0
            r4[r5] = r2
            r2 = 1
            r4[r2] = r6
            r3.playTogether(r4)
        L_0x01d7:
            android.view.ViewParent r4 = r0.getParent()
            boolean r4 = r4 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x01f4
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            oOOO0O0O.o00o0000.C2679OooOoO0.HISPj7KHQ7(r0, r2)
            oOOO0O0O.o00o0000.OooOOO r2 = r24.OooO()
            oOOO0O0O.o00o0000.DxDJysLV5r r4 = new oOOO0O0O.o00o0000.DxDJysLV5r
            r4.<init>(r0)
            r2.HISPj7KHQ7(r4)
        L_0x01f4:
            return r3
        L_0x01f5:
            r1 = r0
            r0 = 0
        L_0x01f7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.R7N8DF4OVS.OooO0O0(android.view.ViewGroup, oOOO0O0O.o00o0000.OooOo0O, oOOO0O0O.o00o0000.OooOo0O):android.animation.Animator");
    }

    public final String[] OooOOO() {
        return sTransitionProperties;
    }

    public final void Oooo0O0(C2676OooOo0O oooOo0O) {
        View view = oooOo0O.Wja3o2vx62;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            HashMap hashMap = oooOo0O.HISPj7KHQ7;
            hashMap.put(PROPNAME_BOUNDS, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            hashMap.put(PROPNAME_PARENT, oooOo0O.Wja3o2vx62.getParent());
            if (this.mResizeClip) {
                hashMap.put(PROPNAME_CLIP, view.getClipBounds());
            }
        }
    }

    public final void cWbN6pumKk(C2676OooOo0O oooOo0O) {
        Rect rect;
        Oooo0O0(oooOo0O);
        if (this.mResizeClip && (rect = (Rect) oooOo0O.Wja3o2vx62.getTag(R.id.transition_clip)) != null) {
            oooOo0O.HISPj7KHQ7.put(PROPNAME_CLIP, rect);
        }
    }
}
