package com.artifex.solib;

import android.graphics.Bitmap;
import android.graphics.Rect;

public class SOBitmap implements Comparable<SOBitmap> {
    protected static int a;

    /* renamed from: b  reason: collision with root package name */
    protected int f3642b;
    protected Bitmap bitmap;
    protected Rect rect;

    /* renamed from: com.artifex.solib.SOBitmap$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.artifex.solib.SOBitmap$Type[] r0 = com.artifex.solib.SOBitmap.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.artifex.solib.SOBitmap$Type r1 = com.artifex.solib.SOBitmap.Type.RGB555     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.artifex.solib.SOBitmap$Type r1 = com.artifex.solib.SOBitmap.Type.RGB565     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.artifex.solib.SOBitmap$Type r1 = com.artifex.solib.SOBitmap.Type.A8     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.artifex.solib.SOBitmap$Type r1 = com.artifex.solib.SOBitmap.Type.RGBA8888     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.solib.SOBitmap.AnonymousClass1.<clinit>():void");
        }
    }

    public enum Type {
        A8,
        RGB555,
        RGB565,
        RGBA8888
    }

    public SOBitmap() {
    }

    private native void nativeMergePixels(Bitmap bitmap2, int i, int i2, int i3, int i4, Bitmap bitmap3, Bitmap bitmap4, int i5, int i6, int i7, int i8);

    /* renamed from: a */
    public int compareTo(SOBitmap sOBitmap) {
        Bitmap bitmap2 = this.bitmap;
        int byteCount = bitmap2 == null ? 0 : bitmap2.getByteCount();
        Bitmap bitmap3 = sOBitmap.bitmap;
        int byteCount2 = bitmap3 == null ? 0 : bitmap3.getByteCount();
        if (byteCount > byteCount2) {
            return 1;
        }
        if (byteCount < byteCount2) {
            return -1;
        }
        int i = this.f3642b;
        int i2 = sOBitmap.f3642b;
        if (i > i2) {
            return 1;
        }
        return i < i2 ? -1 : 0;
    }

    public Rect b() {
        return this.rect;
    }

    public int c() {
        Rect rect2 = this.rect;
        return rect2.right - rect2.left;
    }

    public int d() {
        Rect rect2 = this.rect;
        return rect2.bottom - rect2.top;
    }

    public void e() {
        if (!this.bitmap.isRecycled()) {
            this.bitmap.recycle();
        }
    }

    public SOBitmap(int i, int i2) {
        this(i, i2, Type.RGB565);
    }

    public Bitmap a() {
        return this.bitmap;
    }

    public SOBitmap(int i, int i2, Type type) {
        int i3 = a + 1;
        a = i3;
        this.f3642b = i3;
        int i4 = AnonymousClass1.a[type.ordinal()];
        this.bitmap = Bitmap.createBitmap(i, i2, i4 != 3 ? i4 != 4 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888 : Bitmap.Config.ALPHA_8);
        this.rect = new Rect(0, 0, i, i2);
    }

    public void a(SOBitmap sOBitmap, SOBitmap sOBitmap2) {
        if (sOBitmap == null || sOBitmap2 == null) {
            throw null;
        } else if (!this.rect.equals(sOBitmap2.rect)) {
            throw new IllegalArgumentException("alphaCombine's source bitmaps must have identical dimensions");
        } else if (a().getConfig() != Bitmap.Config.RGB_565) {
            throw new IllegalArgumentException("alphaCombine's source bitmap must be RGB_565 format");
        } else if (sOBitmap2.a().getConfig() != Bitmap.Config.ALPHA_8) {
            throw new IllegalArgumentException("alphaCombine's source alpha mask must be ALPHA_8 format");
        } else if (sOBitmap.a().getConfig() == Bitmap.Config.ARGB_8888) {
            Rect b2 = sOBitmap.b();
            Bitmap bitmap2 = sOBitmap.bitmap;
            int i = b2.left;
            int i2 = b2.top;
            int width = b2.width();
            int height = b2.height();
            Bitmap bitmap3 = this.bitmap;
            Bitmap bitmap4 = sOBitmap2.bitmap;
            Rect rect2 = this.rect;
            nativeMergePixels(bitmap2, i, i2, width, height, bitmap3, bitmap4, rect2.left, rect2.top, rect2.width(), this.rect.height());
        } else {
            throw new IllegalArgumentException("alphaCombine's destination bitmap must be ARGB_8888 format");
        }
    }

    public SOBitmap(SOBitmap sOBitmap, int i, int i2, int i3, int i4) {
        this.f3642b = sOBitmap.f3642b;
        this.bitmap = sOBitmap.bitmap;
        this.rect = new Rect(i, i2, i3, i4);
    }
}
