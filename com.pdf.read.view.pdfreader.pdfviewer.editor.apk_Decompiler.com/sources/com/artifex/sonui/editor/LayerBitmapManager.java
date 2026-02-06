package com.artifex.sonui.editor;

import com.artifex.solib.SOBitmap;
import java.util.TreeSet;

public class LayerBitmapManager {
    final long a;

    /* renamed from: b  reason: collision with root package name */
    long f3841b;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    private int n = 0;
    private int o = 0;
    private int p = 0;
    private int q = 0;
    private int r = 0;
    private MemoryInfoProvider s = null;
    private TreeSet<SOBitmap> t = new TreeSet<>();
    private TreeSet<SOBitmap> u = new TreeSet<>();
    private TreeSet<SOBitmap> v = new TreeSet<>();

    /* renamed from: com.artifex.sonui.editor.LayerBitmapManager$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3842b;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        static {
            /*
                com.artifex.solib.SOBitmap$Type[] r0 = com.artifex.solib.SOBitmap.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3842b = r0
                r1 = 1
                com.artifex.solib.SOBitmap$Type r2 = com.artifex.solib.SOBitmap.Type.A8     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f3842b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.artifex.solib.SOBitmap$Type r3 = com.artifex.solib.SOBitmap.Type.RGB565     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f3842b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.artifex.solib.SOBitmap$Type r4 = com.artifex.solib.SOBitmap.Type.RGBA8888     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                android.graphics.Bitmap$Config[] r3 = android.graphics.Bitmap.Config.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                a = r3
                android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ALPHA_8     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = a     // Catch:{ NoSuchFieldError -> 0x0043 }
                android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGB_565     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x004d }
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.LayerBitmapManager.AnonymousClass1.<clinit>():void");
        }
    }

    public LayerBitmapManager() {
        long maxMemory = Runtime.getRuntime().maxMemory() / 6;
        this.a = maxMemory;
        this.f3841b = maxMemory;
    }

    private long a(int i2, SOBitmap.Type type) {
        int i3 = AnonymousClass1.f3842b[type.ordinal()];
        int i4 = 2;
        if (i3 != 2) {
            i4 = i3 != 3 ? 1 : 4;
        }
        return (long) (i2 * i2 * i4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0069, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x007a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addToCache(com.artifex.solib.SOBitmap r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            if (r6 != 0) goto L_0x0005
            monitor-exit(r5)
            return
        L_0x0005:
            android.graphics.Bitmap r0 = r6.a()     // Catch:{ all -> 0x002b }
            if (r0 == 0) goto L_0x0079
            boolean r1 = r0.isRecycled()     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x0012
            goto L_0x0079
        L_0x0012:
            int[] r1 = com.artifex.sonui.editor.LayerBitmapManager.AnonymousClass1.a     // Catch:{ all -> 0x002b }
            android.graphics.Bitmap r2 = r6.a()     // Catch:{ all -> 0x002b }
            android.graphics.Bitmap$Config r2 = r2.getConfig()     // Catch:{ all -> 0x002b }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x002b }
            r1 = r1[r2]     // Catch:{ all -> 0x002b }
            r2 = 1
            if (r1 == r2) goto L_0x0030
            r3 = 2
            if (r1 == r3) goto L_0x002d
            java.util.TreeSet<com.artifex.solib.SOBitmap> r1 = r5.t     // Catch:{ all -> 0x002b }
            goto L_0x0032
        L_0x002b:
            r6 = move-exception
            goto L_0x007b
        L_0x002d:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r1 = r5.u     // Catch:{ all -> 0x002b }
            goto L_0x0032
        L_0x0030:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r1 = r5.v     // Catch:{ all -> 0x002b }
        L_0x0032:
            if (r1 != 0) goto L_0x0036
            monitor-exit(r5)
            return
        L_0x0036:
            int r3 = r0.getByteCount()     // Catch:{ all -> 0x002b }
            boolean r3 = r5.a((int) r3, (java.util.TreeSet<com.artifex.solib.SOBitmap>) r1)     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x006a
            r6.e()     // Catch:{ all -> 0x002b }
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()     // Catch:{ all -> 0x002b }
            r6.gc()     // Catch:{ all -> 0x002b }
            int r6 = r5.o     // Catch:{ all -> 0x002b }
            int r6 = r6 + r2
            r5.o = r6     // Catch:{ all -> 0x002b }
            java.util.TreeSet<com.artifex.solib.SOBitmap> r6 = r5.t     // Catch:{ all -> 0x002b }
            if (r1 != r6) goto L_0x0059
            int r6 = r5.p     // Catch:{ all -> 0x002b }
            int r6 = r6 + r2
            r5.p = r6     // Catch:{ all -> 0x002b }
            goto L_0x0068
        L_0x0059:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r6 = r5.u     // Catch:{ all -> 0x002b }
            if (r1 != r6) goto L_0x0063
            int r6 = r5.q     // Catch:{ all -> 0x002b }
            int r6 = r6 + r2
            r5.q = r6     // Catch:{ all -> 0x002b }
            goto L_0x0068
        L_0x0063:
            int r6 = r5.r     // Catch:{ all -> 0x002b }
            int r6 = r6 + r2
            r5.r = r6     // Catch:{ all -> 0x002b }
        L_0x0068:
            monitor-exit(r5)
            return
        L_0x006a:
            r1.add(r6)     // Catch:{ all -> 0x002b }
            long r1 = r5.f3841b     // Catch:{ all -> 0x002b }
            int r6 = r0.getByteCount()     // Catch:{ all -> 0x002b }
            long r3 = (long) r6     // Catch:{ all -> 0x002b }
            long r1 = r1 - r3
            r5.f3841b = r1     // Catch:{ all -> 0x002b }
            monitor-exit(r5)
            return
        L_0x0079:
            monitor-exit(r5)
            return
        L_0x007b:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.LayerBitmapManager.addToCache(com.artifex.solib.SOBitmap):void");
    }

    public void clearAllBitmaps() {
        synchronized (this) {
            try {
                TreeSet<SOBitmap> treeSet = this.t;
                if (treeSet != null) {
                    a(treeSet);
                }
                TreeSet<SOBitmap> treeSet2 = this.u;
                if (treeSet2 != null) {
                    a(treeSet2);
                }
                if (this.u != null) {
                    a(this.v);
                }
                Runtime.getRuntime().gc();
                this.c = 0;
                this.g = 0;
                this.k = 0;
                this.o = 0;
                this.m = 0;
                this.e = 0;
                this.q = 0;
                this.i = 0;
                this.n = 0;
                this.f = 0;
                this.r = 0;
                this.j = 0;
                this.l = 0;
                this.d = 0;
                this.p = 0;
                this.h = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dispose() {
        synchronized (this) {
            clearAllBitmaps();
            this.t = null;
            this.u = null;
            this.v = null;
            this.s = null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00ad, code lost:
        return null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002c A[Catch:{ all -> 0x0057 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.artifex.solib.SOBitmap get(int r11, com.artifex.solib.SOBitmap.Type r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            int r0 = r11 * r11
            int[] r1 = com.artifex.sonui.editor.LayerBitmapManager.AnonymousClass1.f3842b     // Catch:{ all -> 0x0057 }
            int r2 = r12.ordinal()     // Catch:{ all -> 0x0057 }
            r1 = r1[r2]     // Catch:{ all -> 0x0057 }
            r2 = 1
            if (r1 == r2) goto L_0x0017
            r3 = 2
            if (r1 == r3) goto L_0x0014
            java.util.TreeSet<com.artifex.solib.SOBitmap> r1 = r10.t     // Catch:{ all -> 0x0057 }
            goto L_0x0019
        L_0x0014:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r1 = r10.u     // Catch:{ all -> 0x0057 }
            goto L_0x0019
        L_0x0017:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r1 = r10.v     // Catch:{ all -> 0x0057 }
        L_0x0019:
            r3 = 0
            if (r1 != 0) goto L_0x001e
            monitor-exit(r10)
            return r3
        L_0x001e:
            boolean r4 = r1.isEmpty()     // Catch:{ all -> 0x0057 }
            if (r4 != 0) goto L_0x0029
            java.lang.Object r4 = r1.first()     // Catch:{ all -> 0x0057 }
            goto L_0x0079
        L_0x0029:
            r4 = r3
        L_0x002a:
            if (r4 == 0) goto L_0x007c
            android.graphics.Bitmap r5 = r4.a()     // Catch:{ all -> 0x0057 }
            int r6 = r5.getWidth()     // Catch:{ all -> 0x0057 }
            int r7 = r5.getHeight()     // Catch:{ all -> 0x0057 }
            int r6 = r6 * r7
            if (r0 > r6) goto L_0x0075
            r1.remove(r4)     // Catch:{ all -> 0x0057 }
            long r6 = r10.f3841b     // Catch:{ all -> 0x0057 }
            int r12 = r5.getByteCount()     // Catch:{ all -> 0x0057 }
            long r8 = (long) r12     // Catch:{ all -> 0x0057 }
            long r6 = r6 + r8
            r10.f3841b = r6     // Catch:{ all -> 0x0057 }
            int r12 = r10.c     // Catch:{ all -> 0x0057 }
            int r12 = r12 + r2
            r10.c = r12     // Catch:{ all -> 0x0057 }
            java.util.TreeSet<com.artifex.solib.SOBitmap> r12 = r10.t     // Catch:{ all -> 0x0057 }
            if (r1 != r12) goto L_0x0059
            int r12 = r10.d     // Catch:{ all -> 0x0057 }
            int r12 = r12 + r2
            r10.d = r12     // Catch:{ all -> 0x0057 }
            goto L_0x0068
        L_0x0057:
            r11 = move-exception
            goto L_0x00b5
        L_0x0059:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r12 = r10.u     // Catch:{ all -> 0x0057 }
            if (r1 != r12) goto L_0x0063
            int r12 = r10.e     // Catch:{ all -> 0x0057 }
            int r12 = r12 + r2
            r10.e = r12     // Catch:{ all -> 0x0057 }
            goto L_0x0068
        L_0x0063:
            int r12 = r10.f     // Catch:{ all -> 0x0057 }
            int r12 = r12 + r2
            r10.f = r12     // Catch:{ all -> 0x0057 }
        L_0x0068:
            com.artifex.solib.SOBitmap r12 = new com.artifex.solib.SOBitmap     // Catch:{ all -> 0x0057 }
            r2 = 0
            r3 = 0
            r0 = r12
            r1 = r4
            r4 = r11
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0057 }
            monitor-exit(r10)
            return r12
        L_0x0075:
            java.lang.Object r4 = r1.higher(r4)     // Catch:{ all -> 0x0057 }
        L_0x0079:
            com.artifex.solib.SOBitmap r4 = (com.artifex.solib.SOBitmap) r4     // Catch:{ all -> 0x0057 }
            goto L_0x002a
        L_0x007c:
            r10.a((int) r0, (java.util.TreeSet<com.artifex.solib.SOBitmap>) r1)     // Catch:{ all -> 0x0057 }
            com.artifex.sonui.editor.MemoryInfoProvider r0 = r10.s     // Catch:{ all -> 0x0057 }
            if (r0 == 0) goto L_0x00ae
            long r4 = r10.a((int) r11, (com.artifex.solib.SOBitmap.Type) r12)     // Catch:{ all -> 0x0057 }
            boolean r0 = r0.checkMemoryAvailable(r4)     // Catch:{ all -> 0x0057 }
            if (r0 == 0) goto L_0x008e
            goto L_0x00ae
        L_0x008e:
            int r11 = r10.k     // Catch:{ all -> 0x0057 }
            int r11 = r11 + r2
            r10.k = r11     // Catch:{ all -> 0x0057 }
            java.util.TreeSet<com.artifex.solib.SOBitmap> r11 = r10.t     // Catch:{ all -> 0x0057 }
            if (r1 != r11) goto L_0x009d
            int r11 = r10.l     // Catch:{ all -> 0x0057 }
            int r11 = r11 + r2
            r10.l = r11     // Catch:{ all -> 0x0057 }
            goto L_0x00ac
        L_0x009d:
            java.util.TreeSet<com.artifex.solib.SOBitmap> r11 = r10.u     // Catch:{ all -> 0x0057 }
            if (r1 != r11) goto L_0x00a7
            int r11 = r10.m     // Catch:{ all -> 0x0057 }
            int r11 = r11 + r2
            r10.m = r11     // Catch:{ all -> 0x0057 }
            goto L_0x00ac
        L_0x00a7:
            int r11 = r10.n     // Catch:{ all -> 0x0057 }
            int r11 = r11 + r2
            r10.n = r11     // Catch:{ all -> 0x0057 }
        L_0x00ac:
            monitor-exit(r10)
            return r3
        L_0x00ae:
            com.artifex.solib.SOBitmap r0 = new com.artifex.solib.SOBitmap     // Catch:{ all -> 0x0057 }
            r0.<init>(r11, r11, r12)     // Catch:{ all -> 0x0057 }
            monitor-exit(r10)
            return r0
        L_0x00b5:
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.LayerBitmapManager.get(int, com.artifex.solib.SOBitmap$Type):com.artifex.solib.SOBitmap");
    }

    public void setMemoryInfoProvider(MemoryInfoProvider memoryInfoProvider) {
        this.s = memoryInfoProvider;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0036, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0004, code lost:
        if (r6.isEmpty() == false) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        if (r0 == null) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r6.remove(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r0.a().isRecycled() == false) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
        r5.f3841b += (long) r0.a().getByteCount();
        r0.e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002d, code lost:
        if (r6.isEmpty() != false) goto L_0x0007;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002f, code lost:
        r0 = r6.first();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.util.TreeSet<com.artifex.solib.SOBitmap> r6) {
        /*
            r5 = this;
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L_0x0007
            goto L_0x002f
        L_0x0007:
            r0 = 0
        L_0x0008:
            if (r0 == 0) goto L_0x0036
            r6.remove(r0)
            android.graphics.Bitmap r1 = r0.a()
            boolean r1 = r1.isRecycled()
            if (r1 == 0) goto L_0x0018
            goto L_0x0029
        L_0x0018:
            long r1 = r5.f3841b
            android.graphics.Bitmap r3 = r0.a()
            int r3 = r3.getByteCount()
            long r3 = (long) r3
            long r1 = r1 + r3
            r5.f3841b = r1
            r0.e()
        L_0x0029:
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L_0x0007
        L_0x002f:
            java.lang.Object r0 = r6.first()
            com.artifex.solib.SOBitmap r0 = (com.artifex.solib.SOBitmap) r0
            goto L_0x0008
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.LayerBitmapManager.a(java.util.TreeSet):void");
    }

    private boolean a(int i2, TreeSet<SOBitmap> treeSet) {
        boolean z = false;
        while (!treeSet.isEmpty() && ((long) i2) > this.f3841b) {
            SOBitmap first = treeSet.first();
            treeSet.remove(first);
            this.f3841b += (long) first.a().getByteCount();
            first.e();
            this.g++;
            if (treeSet == this.t) {
                this.h++;
            } else if (treeSet == this.u) {
                this.i++;
            } else {
                this.j++;
            }
            z = true;
        }
        if (z) {
            Runtime.getRuntime().gc();
        }
        return ((long) i2) <= this.f3841b;
    }
}
