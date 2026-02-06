package oOOO0O0O.o00oOoOO;

/* renamed from: oOOO0O0O.o00oOoOO.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C3168SJowARcXwM {
    private static final int DEFAULT_SIZE = 512;

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOO0o(r9, r1, oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r2) ? r0.getWidth() : oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.cWbN6pumKk(r7.Wja3o2vx62(), r8), oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r2) ? r0.getHeight() : oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.cWbN6pumKk(r7.HISPj7KHQ7(), r8), r8) == 1.0d) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap HISPj7KHQ7(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, oOOO0O0O.o00oOo0o.C3153cWbN6pumKk r7, coil.size.Scale r8, boolean r9) {
        /*
            boolean r0 = r5 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L_0x005a
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            android.graphics.Bitmap$Config r1 = r0.getConfig()
            if (r6 == 0) goto L_0x0018
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r2) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            r2 = r6
            goto L_0x001a
        L_0x0018:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x001a:
            if (r1 != r2) goto L_0x005a
            if (r9 == 0) goto L_0x001f
            goto L_0x0059
        L_0x001f:
            int r9 = r0.getWidth()
            int r1 = r0.getHeight()
            oOOO0O0O.o00oOo0o.cWbN6pumKk r2 = oOOO0O0O.o00oOo0o.C3153cWbN6pumKk.HISPj7KHQ7
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r2)
            if (r3 == 0) goto L_0x0034
            int r3 = r0.getWidth()
            goto L_0x003c
        L_0x0034:
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r3 = r7.Wja3o2vx62()
            int r3 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.cWbN6pumKk(r3, r8)
        L_0x003c:
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r2)
            if (r2 == 0) goto L_0x0047
            int r2 = r0.getHeight()
            goto L_0x004f
        L_0x0047:
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r2 = r7.HISPj7KHQ7()
            int r2 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.cWbN6pumKk(r2, r8)
        L_0x004f:
            double r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOO0o(r9, r1, r3, r2, r8)
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r9 != 0) goto L_0x005a
        L_0x0059:
            return r0
        L_0x005a:
            android.graphics.drawable.Drawable r5 = r5.mutate()
            int r9 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7
            boolean r9 = r5 instanceof android.graphics.drawable.BitmapDrawable
            r0 = 0
            if (r9 == 0) goto L_0x0069
            r1 = r5
            android.graphics.drawable.BitmapDrawable r1 = (android.graphics.drawable.BitmapDrawable) r1
            goto L_0x006a
        L_0x0069:
            r1 = r0
        L_0x006a:
            if (r1 == 0) goto L_0x0077
            android.graphics.Bitmap r1 = r1.getBitmap()
            if (r1 == 0) goto L_0x0077
            int r1 = r1.getWidth()
            goto L_0x007b
        L_0x0077:
            int r1 = r5.getIntrinsicWidth()
        L_0x007b:
            r2 = 512(0x200, float:7.175E-43)
            if (r1 <= 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r1 = r2
        L_0x0081:
            if (r9 == 0) goto L_0x0086
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
        L_0x0086:
            if (r0 == 0) goto L_0x0093
            android.graphics.Bitmap r9 = r0.getBitmap()
            if (r9 == 0) goto L_0x0093
            int r9 = r9.getHeight()
            goto L_0x0097
        L_0x0093:
            int r9 = r5.getIntrinsicHeight()
        L_0x0097:
            if (r9 <= 0) goto L_0x009a
            r2 = r9
        L_0x009a:
            oOOO0O0O.o00oOo0o.cWbN6pumKk r9 = oOOO0O0O.o00oOo0o.C3153cWbN6pumKk.HISPj7KHQ7
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r9)
            if (r0 == 0) goto L_0x00a4
            r0 = r1
            goto L_0x00ac
        L_0x00a4:
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r0 = r7.Wja3o2vx62()
            int r0 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.cWbN6pumKk(r0, r8)
        L_0x00ac:
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r9)
            if (r9 == 0) goto L_0x00b4
            r7 = r2
            goto L_0x00bc
        L_0x00b4:
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r7 = r7.HISPj7KHQ7()
            int r7 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.cWbN6pumKk(r7, r8)
        L_0x00bc:
            double r7 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOO0o(r1, r2, r0, r7, r8)
            double r0 = (double) r1
            double r0 = r0 * r7
            int r9 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooO(r0)
            double r0 = (double) r2
            double r7 = r7 * r0
            int r7 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooO(r7)
            if (r6 == 0) goto L_0x00d2
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.HARDWARE
            if (r6 != r8) goto L_0x00d4
        L_0x00d2:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x00d4:
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r9, r7, r6)
            java.lang.String r8 = "createBitmap(width, height, config)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r8)
            android.graphics.Rect r8 = r5.getBounds()
            int r0 = r8.left
            int r1 = r8.top
            int r2 = r8.right
            int r8 = r8.bottom
            r3 = 0
            r5.setBounds(r3, r3, r9, r7)
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            r5.draw(r7)
            r5.setBounds(r0, r1, r2, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOoOO.C3168SJowARcXwM.HISPj7KHQ7(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, oOOO0O0O.o00oOo0o.cWbN6pumKk, coil.size.Scale, boolean):android.graphics.Bitmap");
    }
}
