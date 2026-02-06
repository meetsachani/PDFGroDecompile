package oOOO0O0O.OooO;

public abstract class Oooo000 {
    private static final boolean a = true;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f3627b = true;
    private static final boolean c = true;

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.widget.ImageView HISPj7KHQ7(android.view.View r18, android.view.ViewGroup r19, android.view.View r20) {
        /*
            r0 = r18
            r1 = r19
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            int r3 = r20.getScrollX()
            int r3 = -r3
            float r3 = (float) r3
            int r4 = r20.getScrollY()
            int r4 = -r4
            float r4 = (float) r4
            r2.setTranslate(r3, r4)
            oOOO0O0O.OooO.eyd3OXAZgV.DxDJysLV5r(r0, r2)
            oOOO0O0O.OooO.eyd3OXAZgV.R7N8DF4OVS(r1, r2)
            android.graphics.RectF r3 = new android.graphics.RectF
            int r4 = r18.getWidth()
            float r4 = (float) r4
            int r5 = r18.getHeight()
            float r5 = (float) r5
            r6 = 0
            r3.<init>(r6, r6, r4, r5)
            r2.mapRect(r3)
            float r4 = r3.left
            int r4 = java.lang.Math.round(r4)
            float r5 = r3.top
            int r5 = java.lang.Math.round(r5)
            float r6 = r3.right
            int r6 = java.lang.Math.round(r6)
            float r7 = r3.bottom
            int r7 = java.lang.Math.round(r7)
            android.widget.ImageView r8 = new android.widget.ImageView
            android.content.Context r9 = r18.getContext()
            r8.<init>(r9)
            android.widget.ImageView$ScaleType r9 = android.widget.ImageView.ScaleType.CENTER_CROP
            r8.setScaleType(r9)
            boolean r9 = a
            r10 = 0
            if (r9 == 0) goto L_0x006a
            boolean r9 = r18.isAttachedToWindow()
            r9 = r9 ^ 1
            if (r1 != 0) goto L_0x0065
            goto L_0x006b
        L_0x0065:
            boolean r11 = r19.isAttachedToWindow()
            goto L_0x006c
        L_0x006a:
            r9 = r10
        L_0x006b:
            r11 = r10
        L_0x006c:
            boolean r12 = f3627b
            r13 = 0
            if (r12 == 0) goto L_0x008e
            if (r9 == 0) goto L_0x008e
            if (r11 != 0) goto L_0x0077
            goto L_0x0102
        L_0x0077:
            android.view.ViewParent r10 = r18.getParent()
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10
            int r11 = r10.indexOfChild(r0)
            android.view.ViewGroupOverlay r14 = r19.getOverlay()
            r14.add(r0)
            r17 = r11
            r11 = r10
            r10 = r17
            goto L_0x008f
        L_0x008e:
            r11 = r13
        L_0x008f:
            float r14 = r3.width()
            int r14 = java.lang.Math.round(r14)
            float r15 = r3.height()
            int r15 = java.lang.Math.round(r15)
            if (r14 <= 0) goto L_0x00f4
            if (r15 <= 0) goto L_0x00f4
            int r13 = r14 * r15
            float r13 = (float) r13
            r16 = 1233125376(0x49800000, float:1048576.0)
            float r13 = r16 / r13
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.min(r1, r13)
            float r13 = (float) r14
            float r13 = r13 * r1
            int r13 = java.lang.Math.round(r13)
            float r14 = (float) r15
            float r14 = r14 * r1
            int r14 = java.lang.Math.round(r14)
            float r15 = r3.left
            float r15 = -r15
            float r3 = r3.top
            float r3 = -r3
            r2.postTranslate(r15, r3)
            r2.postScale(r1, r1)
            boolean r1 = c
            if (r1 == 0) goto L_0x00e3
            android.graphics.Picture r1 = new android.graphics.Picture
            r1.<init>()
            android.graphics.Canvas r3 = r1.beginRecording(r13, r14)
            r3.concat(r2)
            r0.draw(r3)
            r1.endRecording()
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createBitmap(r1)
            goto L_0x00f4
        L_0x00e3:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r13 = android.graphics.Bitmap.createBitmap(r13, r14, r1)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r13)
            r1.concat(r2)
            r0.draw(r1)
        L_0x00f4:
            if (r12 == 0) goto L_0x0102
            if (r9 == 0) goto L_0x0102
            android.view.ViewGroupOverlay r1 = r19.getOverlay()
            r1.remove(r0)
            r11.addView(r0, r10)
        L_0x0102:
            if (r13 == 0) goto L_0x0107
            r8.setImageBitmap(r13)
        L_0x0107:
            int r0 = r6 - r4
            r1 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r1)
            int r2 = r7 - r5
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
            r8.measure(r0, r1)
            r8.layout(r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO.Oooo000.HISPj7KHQ7(android.view.View, android.view.ViewGroup, android.view.View):android.widget.ImageView");
    }
}
