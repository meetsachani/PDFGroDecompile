package oOOO0O0O.o00o0000;

/* renamed from: oOOO0O0O.o00o0000.OooOo0  reason: case insensitive filesystem */
public abstract class C2675OooOo0 {
    private static final boolean HAS_PICTURE_BITMAP = true;
    private static final int MAX_IMAGE_SIZE = 1048576;

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.widget.ImageView HISPj7KHQ7(android.view.View r13, android.view.ViewGroup r14, android.view.View r15) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            int r1 = r15.getScrollX()
            int r1 = -r1
            float r1 = (float) r1
            int r15 = r15.getScrollY()
            int r15 = -r15
            float r15 = (float) r15
            r0.setTranslate(r1, r15)
            oOOO0O0O.o00o0000.C2678OooOoO.cWbN6pumKk(r13, r0)
            oOOO0O0O.o00o0000.C2678OooOoO.SJowARcXwM(r14, r0)
            android.graphics.RectF r15 = new android.graphics.RectF
            int r1 = r13.getWidth()
            float r1 = (float) r1
            int r2 = r13.getHeight()
            float r2 = (float) r2
            r3 = 0
            r15.<init>(r3, r3, r1, r2)
            r0.mapRect(r15)
            float r1 = r15.left
            int r1 = java.lang.Math.round(r1)
            float r2 = r15.top
            int r2 = java.lang.Math.round(r2)
            float r3 = r15.right
            int r3 = java.lang.Math.round(r3)
            float r4 = r15.bottom
            int r4 = java.lang.Math.round(r4)
            android.widget.ImageView r5 = new android.widget.ImageView
            android.content.Context r6 = r13.getContext()
            r5.<init>(r6)
            android.widget.ImageView$ScaleType r6 = android.widget.ImageView.ScaleType.CENTER_CROP
            r5.setScaleType(r6)
            boolean r6 = r13.isAttachedToWindow()
            r7 = 1
            r6 = r6 ^ r7
            r8 = 0
            if (r14 == 0) goto L_0x0063
            boolean r9 = r14.isAttachedToWindow()
            if (r9 == 0) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r7 = r8
        L_0x0064:
            r9 = 0
            if (r6 == 0) goto L_0x007d
            if (r7 != 0) goto L_0x006b
            goto L_0x00ee
        L_0x006b:
            android.view.ViewParent r7 = r13.getParent()
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r8 = r7.indexOfChild(r13)
            android.view.ViewGroupOverlay r10 = r14.getOverlay()
            r10.add(r13)
            goto L_0x007e
        L_0x007d:
            r7 = r9
        L_0x007e:
            float r10 = r15.width()
            int r10 = java.lang.Math.round(r10)
            float r11 = r15.height()
            int r11 = java.lang.Math.round(r11)
            if (r10 <= 0) goto L_0x00e2
            if (r11 <= 0) goto L_0x00e2
            int r9 = r10 * r11
            float r9 = (float) r9
            r12 = 1233125376(0x49800000, float:1048576.0)
            float r12 = r12 / r9
            r9 = 1065353216(0x3f800000, float:1.0)
            float r9 = java.lang.Math.min(r9, r12)
            float r10 = (float) r10
            float r10 = r10 * r9
            int r10 = java.lang.Math.round(r10)
            float r11 = (float) r11
            float r11 = r11 * r9
            int r11 = java.lang.Math.round(r11)
            float r12 = r15.left
            float r12 = -r12
            float r15 = r15.top
            float r15 = -r15
            r0.postTranslate(r12, r15)
            r0.postScale(r9, r9)
            boolean r15 = HAS_PICTURE_BITMAP
            if (r15 == 0) goto L_0x00d1
            android.graphics.Picture r15 = new android.graphics.Picture
            r15.<init>()
            android.graphics.Canvas r9 = r15.beginRecording(r10, r11)
            r9.concat(r0)
            r13.draw(r9)
            r15.endRecording()
            android.graphics.Bitmap r9 = oOOO0O0O.o00o0000.OooOo00.HISPj7KHQ7(r15)
            goto L_0x00e2
        L_0x00d1:
            android.graphics.Bitmap$Config r15 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r10, r11, r15)
            android.graphics.Canvas r15 = new android.graphics.Canvas
            r15.<init>(r9)
            r15.concat(r0)
            r13.draw(r15)
        L_0x00e2:
            if (r6 == 0) goto L_0x00ee
            android.view.ViewGroupOverlay r14 = r14.getOverlay()
            r14.remove(r13)
            r7.addView(r13, r8)
        L_0x00ee:
            if (r9 == 0) goto L_0x00f3
            r5.setImageBitmap(r9)
        L_0x00f3:
            int r13 = r3 - r1
            r14 = 1073741824(0x40000000, float:2.0)
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r13, r14)
            int r15 = r4 - r2
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r14)
            r5.measure(r13, r14)
            r5.layout(r1, r2, r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.C2675OooOo0.HISPj7KHQ7(android.view.View, android.view.ViewGroup, android.view.View):android.widget.ImageView");
    }
}
