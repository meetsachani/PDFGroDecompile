package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class m implements d {

    /* renamed from: b  reason: collision with root package name */
    final LinkedHashMap<String, Bitmap> f6868b;
    private final int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public m(int i) {
        if (i > 0) {
            this.c = i;
            this.f6868b = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("Max size must be positive.");
    }

    public final int a() {
        int i;
        synchronized (this) {
            i = this.d;
        }
        return i;
    }

    public final int b() {
        int i;
        synchronized (this) {
            i = this.c;
        }
        return i;
    }

    public final void c() {
        synchronized (this) {
            d();
        }
    }

    public final void d() {
        a(-1);
    }

    public m(Context context) {
        this(ag.c(context));
    }

    public Bitmap a(String str) {
        if (str != null) {
            synchronized (this) {
                try {
                    Bitmap bitmap = this.f6868b.get(str);
                    if (bitmap != null) {
                        this.g++;
                        return bitmap;
                    }
                    this.h++;
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            throw new NullPointerException("key == null");
        }
    }

    public final void b(String str) {
        synchronized (this) {
            try {
                int length = str.length();
                Iterator<Map.Entry<String, Bitmap>> it2 = this.f6868b.entrySet().iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    String str2 = (String) next.getKey();
                    Bitmap bitmap = (Bitmap) next.getValue();
                    int indexOf = str2.indexOf(10);
                    if (indexOf == length && str2.substring(0, indexOf).equals(str)) {
                        it2.remove();
                        this.d -= ag.a(bitmap);
                        z = true;
                    }
                }
                if (z) {
                    a(this.c);
                }
            } finally {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0073, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(int r4) {
        /*
            r3 = this;
        L_0x0000:
            monitor-enter(r3)
            int r0 = r3.d     // Catch:{ all -> 0x0012 }
            if (r0 < 0) goto L_0x0055
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.f6868b     // Catch:{ all -> 0x0012 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            int r0 = r3.d     // Catch:{ all -> 0x0012 }
            if (r0 != 0) goto L_0x0055
            goto L_0x0014
        L_0x0012:
            r4 = move-exception
            goto L_0x0074
        L_0x0014:
            int r0 = r3.d     // Catch:{ all -> 0x0012 }
            if (r0 <= r4) goto L_0x0053
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.f6868b     // Catch:{ all -> 0x0012 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0021
            goto L_0x0053
        L_0x0021:
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r0 = r3.f6868b     // Catch:{ all -> 0x0012 }
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0012 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0012 }
            java.lang.Object r0 = r0.next()     // Catch:{ all -> 0x0012 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0012 }
            java.lang.Object r1 = r0.getKey()     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0012 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0012 }
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch:{ all -> 0x0012 }
            java.util.LinkedHashMap<java.lang.String, android.graphics.Bitmap> r2 = r3.f6868b     // Catch:{ all -> 0x0012 }
            r2.remove(r1)     // Catch:{ all -> 0x0012 }
            int r1 = r3.d     // Catch:{ all -> 0x0012 }
            int r0 = com.squareup.picasso.ag.a((android.graphics.Bitmap) r0)     // Catch:{ all -> 0x0012 }
            int r1 = r1 - r0
            r3.d = r1     // Catch:{ all -> 0x0012 }
            int r0 = r3.f     // Catch:{ all -> 0x0012 }
            int r0 = r0 + 1
            r3.f = r0     // Catch:{ all -> 0x0012 }
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            goto L_0x0000
        L_0x0053:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            return
        L_0x0055:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0012 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0012 }
            r0.<init>()     // Catch:{ all -> 0x0012 }
            java.lang.Class r1 = r3.getClass()     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = r1.getName()     // Catch:{ all -> 0x0012 }
            r0.append(r1)     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch:{ all -> 0x0012 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0012 }
            r4.<init>(r0)     // Catch:{ all -> 0x0012 }
            throw r4     // Catch:{ all -> 0x0012 }
        L_0x0074:
            monitor-exit(r3)     // Catch:{ all -> 0x0012 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.m.a(int):void");
    }

    public void a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        synchronized (this) {
            try {
                this.e++;
                this.d += ag.a(bitmap);
                Bitmap put = this.f6868b.put(str, bitmap);
                if (put != null) {
                    this.d -= ag.a(put);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        a(this.c);
    }
}
