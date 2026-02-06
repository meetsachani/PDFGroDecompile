package com.artifex.sonui;

import android.content.Context;
import android.widget.BaseAdapter;

public class j extends BaseAdapter {
    private final k[] a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3969b;
    private int c;

    public j(Context context, k[] kVarArr, int i) {
        this.a = kVarArr;
        this.f3969b = context;
        this.c = i;
    }

    public int getCount() {
        return this.a.length;
    }

    public Object getItem(int i) {
        return this.a[i];
    }

    public long getItemId(int i) {
        return (long) i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0091 A[SYNTHETIC, Splitter:B:19:0x0091] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b9 A[Catch:{ IOException -> 0x003c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View getView(int r19, android.view.View r20, android.view.ViewGroup r21) {
        /*
            r18 = this;
            r1 = r18
            com.artifex.sonui.k[] r0 = r1.a
            r2 = r0[r19]
            r0 = 0
            if (r20 != 0) goto L_0x001a
            android.content.Context r3 = r1.f3969b
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            java.lang.String r4 = "sodk_editor_vis_explorer_entry"
            int r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.o00Oo0(r4)
            android.view.View r3 = r3.inflate(r4, r0)
            goto L_0x001c
        L_0x001a:
            r3 = r20
        L_0x001c:
            java.lang.String r4 = "image"
            int r4 = oOOO0O0O.o0ooO00o.C6676OooO0o.ooOO(r4)
            android.view.View r4 = r3.findViewById(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            android.graphics.Bitmap r5 = r2.e
            if (r5 != 0) goto L_0x014b
            java.lang.String r5 = r2.f3970b     // Catch:{ IOException -> 0x003c }
            boolean r5 = com.artifex.solib.a.b((java.lang.String) r5)     // Catch:{ IOException -> 0x003c }
            if (r5 == 0) goto L_0x003f
            com.artifex.solib.m r5 = new com.artifex.solib.m     // Catch:{ IOException -> 0x003c }
            java.lang.String r6 = r2.f3970b     // Catch:{ IOException -> 0x003c }
            r5.<init>(r6)     // Catch:{ IOException -> 0x003c }
            goto L_0x005d
        L_0x003c:
            r0 = move-exception
            goto L_0x0148
        L_0x003f:
            android.content.Context r5 = r1.f3969b     // Catch:{ IOException -> 0x003c }
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch:{ IOException -> 0x003c }
            java.lang.String r6 = r2.f3970b     // Catch:{ IOException -> 0x003c }
            java.io.InputStream r5 = r5.open(r6)     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)     // Catch:{ IOException -> 0x003c }
            if (r5 != 0) goto L_0x0061
            android.content.Context r5 = r1.f3969b     // Catch:{ IOException -> 0x003c }
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch:{ IOException -> 0x003c }
            java.lang.String r6 = "no-thumb.png"
            java.io.InputStream r5 = r5.open(r6)     // Catch:{ IOException -> 0x003c }
        L_0x005d:
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r5)     // Catch:{ IOException -> 0x003c }
        L_0x0061:
            android.content.Context r6 = r1.f3969b     // Catch:{ IOException -> 0x003c }
            android.content.res.Resources r6 = r6.getResources()     // Catch:{ IOException -> 0x003c }
            java.lang.String r7 = "sodk_editor_explorer_grid_image_height"
            int r7 = oOOO0O0O.o0ooO00o.C6676OooO0o.Ooooooo(r7)     // Catch:{ IOException -> 0x003c }
            int r6 = r6.getDimensionPixelSize(r7)     // Catch:{ IOException -> 0x003c }
            double r6 = (double) r6     // Catch:{ IOException -> 0x003c }
            int r8 = r5.getHeight()     // Catch:{ IOException -> 0x003c }
            double r8 = (double) r8
            java.lang.Double.isNaN(r6)
            java.lang.Double.isNaN(r8)
            java.lang.Double.isNaN(r6)
            java.lang.Double.isNaN(r8)
            java.lang.Double.isNaN(r6)
            java.lang.Double.isNaN(r8)
            double r6 = r6 / r8
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r9 = 1
            if (r8 >= 0) goto L_0x00b9
            int r8 = r5.getHeight()     // Catch:{ IOException -> 0x003c }
            double r14 = (double) r8
            java.lang.Double.isNaN(r14)
            r10 = r14
            r12 = r14
            r16 = r6
            double r10 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.HISPj7KHQ7(r10, r12, r14, r16)
            int r8 = (int) r10
            int r10 = r5.getWidth()     // Catch:{ IOException -> 0x003c }
            double r14 = (double) r10
            java.lang.Double.isNaN(r14)
            r10 = r14
            r12 = r14
            r16 = r14
            r14 = r6
            double r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.HISPj7KHQ7(r10, r12, r14, r16)
            int r6 = (int) r6
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createScaledBitmap(r5, r6, r8, r9)     // Catch:{ IOException -> 0x003c }
            goto L_0x00bf
        L_0x00b9:
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r5 = r5.copy(r6, r9)     // Catch:{ IOException -> 0x003c }
        L_0x00bf:
            r2.e = r5     // Catch:{ IOException -> 0x003c }
            java.lang.String r5 = r2.a     // Catch:{ IOException -> 0x003c }
            int r5 = com.artifex.sonui.editor.Utilities.iconForDocType(r5)     // Catch:{ IOException -> 0x003c }
            android.content.Context r6 = r1.f3969b     // Catch:{ IOException -> 0x003c }
            android.graphics.drawable.Drawable r5 = r6.getDrawable(r5)     // Catch:{ IOException -> 0x003c }
            int r6 = r5.getIntrinsicWidth()     // Catch:{ IOException -> 0x003c }
            int r7 = r5.getIntrinsicHeight()     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r6, r7, r8)     // Catch:{ IOException -> 0x003c }
            android.graphics.Canvas r7 = new android.graphics.Canvas     // Catch:{ IOException -> 0x003c }
            r7.<init>(r6)     // Catch:{ IOException -> 0x003c }
            int r8 = r7.getWidth()     // Catch:{ IOException -> 0x003c }
            int r10 = r7.getHeight()     // Catch:{ IOException -> 0x003c }
            r11 = 0
            r5.setBounds(r11, r11, r8, r10)     // Catch:{ IOException -> 0x003c }
            r5.draw(r7)     // Catch:{ IOException -> 0x003c }
            int r5 = r6.getWidth()     // Catch:{ IOException -> 0x003c }
            int r5 = r5 * 3
            int r5 = r5 / 4
            int r7 = r6.getHeight()     // Catch:{ IOException -> 0x003c }
            int r7 = r7 * 3
            int r7 = r7 / 4
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createScaledBitmap(r6, r5, r7, r9)     // Catch:{ IOException -> 0x003c }
            android.graphics.Canvas r6 = new android.graphics.Canvas     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r7 = r2.e     // Catch:{ IOException -> 0x003c }
            r6.<init>(r7)     // Catch:{ IOException -> 0x003c }
            android.graphics.Paint r15 = new android.graphics.Paint     // Catch:{ IOException -> 0x003c }
            r15.<init>()     // Catch:{ IOException -> 0x003c }
            r7 = -7829368(0xffffffffff888888, float:NaN)
            r15.setColor(r7)     // Catch:{ IOException -> 0x003c }
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.STROKE     // Catch:{ IOException -> 0x003c }
            r15.setStyle(r7)     // Catch:{ IOException -> 0x003c }
            r7 = 1065353216(0x3f800000, float:1.0)
            r15.setStrokeWidth(r7)     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r7 = r2.e     // Catch:{ IOException -> 0x003c }
            int r7 = r7.getWidth()     // Catch:{ IOException -> 0x003c }
            int r7 = r7 - r9
            float r13 = (float) r7     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r7 = r2.e     // Catch:{ IOException -> 0x003c }
            int r7 = r7.getHeight()     // Catch:{ IOException -> 0x003c }
            int r7 = r7 - r9
            float r14 = (float) r7     // Catch:{ IOException -> 0x003c }
            r11 = 1065353216(0x3f800000, float:1.0)
            r12 = 1065353216(0x3f800000, float:1.0)
            r10 = r6
            r10.drawRect(r11, r12, r13, r14, r15)     // Catch:{ IOException -> 0x003c }
            android.graphics.Bitmap r7 = r2.e     // Catch:{ IOException -> 0x003c }
            int r7 = r7.getWidth()     // Catch:{ IOException -> 0x003c }
            int r8 = r5.getWidth()     // Catch:{ IOException -> 0x003c }
            int r7 = r7 - r8
            float r7 = (float) r7     // Catch:{ IOException -> 0x003c }
            r8 = 0
            r6.drawBitmap(r5, r7, r8, r0)     // Catch:{ IOException -> 0x003c }
            goto L_0x014b
        L_0x0148:
            r0.printStackTrace()
        L_0x014b:
            android.graphics.Bitmap r0 = r2.e
            r4.setImageBitmap(r0)
            java.lang.String r0 = "title"
            int r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.ooOO(r0)
            android.view.View r0 = r3.findViewById(r0)
            com.artifex.sonui.editor.SOTextView r0 = (com.artifex.sonui.editor.SOTextView) r0
            if (r0 == 0) goto L_0x0168
            java.lang.String r2 = r2.c
            r0.setText(r2)
            int r2 = r1.c
            r0.setTextColor(r2)
        L_0x0168:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.j.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
