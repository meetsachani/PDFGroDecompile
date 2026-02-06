package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;

/* renamed from: com.inmobi.media.z4  reason: case insensitive filesystem */
public final class C6099z4 implements E4 {
    public long a;

    public final boolean a(View view, View view2, int i, Object obj) {
        if (view2 == null || view2.getVisibility() != 0) {
            return false;
        }
        Ya ya = null;
        if ((view != null ? view.getParent() : null) == null || !view2.isShown()) {
            return false;
        }
        if (view2 instanceof Ya) {
            ya = (Ya) view2;
        }
        if (ya == null) {
            return false;
        }
        if (ya.getPlacementType() != 1 && (ya.getHeight() <= 0 || ya.getWidth() <= 0)) {
            return false;
        }
        Rect rect = new Rect();
        if (!ya.getGlobalVisibleRect(rect)) {
            return false;
        }
        this.a = ((long) rect.height()) * ((long) rect.width());
        if (ya.getPlacementType() == 1) {
            ya.setConfiguredArea((long) (ya.getHeight() * ya.getWidth()));
        }
        if (ya.getArea() <= 0) {
            return false;
        }
        if (((long) 100) * this.a >= ya.getConfiguredArea() * ((long) i)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00d2, code lost:
        if (((android.graphics.drawable.ColorDrawable) r6).getColor() == 0) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d9, code lost:
        if (r5.getBackground() == null) goto L_0x00db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00dd, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f3, code lost:
        if (((android.graphics.drawable.ColorDrawable) r5).getColor() == 0) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fa, code lost:
        if (r5.getForeground() == null) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00fe, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0101, code lost:
        if (r5 != false) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0106, code lost:
        if (r5 != false) goto L_0x010a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x010d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x010e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(android.view.View r13, android.view.View r14, int r15) {
        /*
            r12 = this;
            java.lang.String r0 = "rootView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.lang.String r0 = "adView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            android.view.ViewParent r0 = r13.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x0015
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0023
            boolean r3 = r12.a(r0, r14, r15)
            if (r3 == 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r3 = r2
            goto L_0x0024
        L_0x0023:
            r3 = r1
        L_0x0024:
            if (r0 == 0) goto L_0x0112
            int r13 = r0.indexOfChild(r13)
            int r13 = r13 + r1
            int r4 = r0.getChildCount()
        L_0x002f:
            if (r13 >= r4) goto L_0x0112
            android.view.View r5 = r0.getChildAt(r13)
            java.lang.String r6 = "getChildAt(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r6 = r5.getVisibility()
            if (r6 != 0) goto L_0x010e
            boolean r6 = r14 instanceof com.inmobi.media.Ya
            if (r6 != 0) goto L_0x0046
            goto L_0x0108
        L_0x0046:
            boolean r6 = r5 instanceof com.inmobi.media.W6
            if (r6 == 0) goto L_0x004c
            goto L_0x010a
        L_0x004c:
            r6 = r14
            com.inmobi.media.Ya r6 = (com.inmobi.media.Ya) r6
            java.util.Map r7 = r6.getFriendlyViews()
            if (r7 == 0) goto L_0x005a
            boolean r7 = r7.containsKey(r5)
            goto L_0x005b
        L_0x005a:
            r7 = r2
        L_0x005b:
            if (r7 == 0) goto L_0x005f
            goto L_0x010a
        L_0x005f:
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r14.getGlobalVisibleRect(r7)
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r5.getGlobalVisibleRect(r8)
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            boolean r8 = r9.setIntersect(r7, r8)
            int r10 = r7.right
            int r11 = r7.left
            int r10 = r10 - r11
            int r11 = r7.bottom
            int r7 = r7.top
            int r11 = r11 - r7
            int r11 = r11 * r10
            int r7 = r9.right
            int r10 = r9.left
            int r7 = r7 - r10
            int r10 = r9.bottom
            int r9 = r9.top
            int r10 = r10 - r9
            int r10 = r10 * r7
            int r11 = r11 - r10
            long r6 = r6.getConfiguredArea()
            float r6 = (float) r6
            float r7 = (float) r15
            r9 = 100
            float r9 = (float) r9
            float r7 = r7 / r9
            float r7 = r7 * r6
            if (r8 == 0) goto L_0x010a
            float r6 = (float) r11
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L_0x010a
            float r6 = r5.getAlpha()
            r7 = 1050253722(0x3e99999a, float:0.3)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto L_0x00ad
            goto L_0x0103
        L_0x00ad:
            boolean r6 = r5 instanceof android.widget.ImageView
            if (r6 == 0) goto L_0x00bb
            r6 = r5
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            android.graphics.drawable.Drawable r6 = r6.getDrawable()
            if (r6 == 0) goto L_0x00bb
            goto L_0x0105
        L_0x00bb:
            android.graphics.drawable.Drawable r6 = r5.getBackground()
            boolean r6 = r6 instanceof android.graphics.drawable.ColorDrawable
            java.lang.String r7 = "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"
            if (r6 == 0) goto L_0x00d5
            android.graphics.drawable.Drawable r6 = r5.getBackground()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r7)
            android.graphics.drawable.ColorDrawable r6 = (android.graphics.drawable.ColorDrawable) r6
            int r6 = r6.getColor()
            if (r6 != 0) goto L_0x00dd
            goto L_0x00db
        L_0x00d5:
            android.graphics.drawable.Drawable r6 = r5.getBackground()
            if (r6 != 0) goto L_0x00dd
        L_0x00db:
            r6 = r1
            goto L_0x00de
        L_0x00dd:
            r6 = r2
        L_0x00de:
            android.graphics.drawable.Drawable r8 = r5.getForeground()
            boolean r8 = r8 instanceof android.graphics.drawable.ColorDrawable
            if (r8 == 0) goto L_0x00f6
            android.graphics.drawable.Drawable r5 = r5.getForeground()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r7)
            android.graphics.drawable.ColorDrawable r5 = (android.graphics.drawable.ColorDrawable) r5
            int r5 = r5.getColor()
            if (r5 != 0) goto L_0x00fe
            goto L_0x00fc
        L_0x00f6:
            android.graphics.drawable.Drawable r5 = r5.getForeground()
            if (r5 != 0) goto L_0x00fe
        L_0x00fc:
            r5 = r1
            goto L_0x00ff
        L_0x00fe:
            r5 = r2
        L_0x00ff:
            if (r6 == 0) goto L_0x0105
            if (r5 == 0) goto L_0x0105
        L_0x0103:
            r5 = r1
            goto L_0x0106
        L_0x0105:
            r5 = r2
        L_0x0106:
            if (r5 != 0) goto L_0x010a
        L_0x0108:
            r5 = r1
            goto L_0x010b
        L_0x010a:
            r5 = r2
        L_0x010b:
            if (r5 == 0) goto L_0x010e
            return r2
        L_0x010e:
            int r13 = r13 + 1
            goto L_0x002f
        L_0x0112:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6099z4.a(android.view.View, android.view.View, int):boolean");
    }
}
