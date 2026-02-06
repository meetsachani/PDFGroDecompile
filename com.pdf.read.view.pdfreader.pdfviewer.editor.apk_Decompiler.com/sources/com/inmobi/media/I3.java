package com.inmobi.media;

import java.io.Closeable;
import java.io.OutputStreamWriter;

public final class I3 {
    public final J3 a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean[] f4363b;
    public boolean c;
    public final /* synthetic */ L3 d;

    public I3(L3 l3, J3 j3) {
        this.d = l3;
        this.a = j3;
        this.f4363b = j3.c ? null : new boolean[l3.h];
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:5|(1:7)|10|11|12|13|14|15|16|17|18|19) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0035, code lost:
        return com.inmobi.media.L3.q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003d, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x001f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.OutputStream a(int r5) {
        /*
            r4 = this;
            com.inmobi.media.L3 r0 = r4.d
            monitor-enter(r0)
            com.inmobi.media.J3 r1 = r4.a     // Catch:{ all -> 0x0013 }
            com.inmobi.media.I3 r2 = r1.d     // Catch:{ all -> 0x0013 }
            if (r2 != r4) goto L_0x0036
            boolean r2 = r1.c     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            boolean[] r2 = r4.f4363b     // Catch:{ all -> 0x0013 }
            r3 = 1
            r2[r5] = r3     // Catch:{ all -> 0x0013 }
            goto L_0x0015
        L_0x0013:
            r5 = move-exception
            goto L_0x003c
        L_0x0015:
            java.io.File r5 = r1.b(r5)     // Catch:{ all -> 0x0013 }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x001f }
            r1.<init>(r5)     // Catch:{ FileNotFoundException -> 0x001f }
            goto L_0x002b
        L_0x001f:
            com.inmobi.media.L3 r1 = r4.d     // Catch:{ all -> 0x0013 }
            java.io.File r1 = r1.a     // Catch:{ all -> 0x0013 }
            r1.mkdirs()     // Catch:{ all -> 0x0013 }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0032 }
            r1.<init>(r5)     // Catch:{ FileNotFoundException -> 0x0032 }
        L_0x002b:
            com.inmobi.media.H3 r5 = new com.inmobi.media.H3     // Catch:{ all -> 0x0013 }
            r5.<init>(r4, r1)     // Catch:{ all -> 0x0013 }
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return r5
        L_0x0032:
            com.inmobi.media.G3 r5 = com.inmobi.media.L3.q     // Catch:{ all -> 0x0013 }
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return r5
        L_0x0036:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            r5.<init>()     // Catch:{ all -> 0x0013 }
            throw r5     // Catch:{ all -> 0x0013 }
        L_0x003c:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.I3.a(int):java.io.OutputStream");
    }

    public final void a(String str, int i) {
        OutputStreamWriter outputStreamWriter = null;
        try {
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(a(i), Wc.f4437b);
            try {
                outputStreamWriter2.write(str);
                Wc.a((Closeable) outputStreamWriter2);
            } catch (Throwable th) {
                th = th;
                outputStreamWriter = outputStreamWriter2;
                Wc.a((Closeable) outputStreamWriter);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            Wc.a((Closeable) outputStreamWriter);
            throw th;
        }
    }
}
