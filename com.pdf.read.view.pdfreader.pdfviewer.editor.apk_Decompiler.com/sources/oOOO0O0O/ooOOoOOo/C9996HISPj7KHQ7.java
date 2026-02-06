package oOOO0O0O.ooOOoOoo;

import java.util.Objects;
import oOOO0O0O.oO0o0o00.C8143Wja3o2vx62;

/* renamed from: oOOO0O0O.ooOOoOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9996HISPj7KHQ7 implements C9997Wja3o2vx62, C9998eyd3OXAZgV {
    public volatile boolean o0000OO;
    public C8143Wja3o2vx62 o0000OO0;

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0016, code lost:
        return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int DxDJysLV5r() {
        /*
            r2 = this;
            boolean r0 = r2.o0000OO
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            monitor-enter(r2)
            boolean r0 = r2.o0000OO     // Catch:{ all -> 0x000d }
            if (r0 == 0) goto L_0x000f
            monitor-exit(r2)     // Catch:{ all -> 0x000d }
            return r1
        L_0x000d:
            r0 = move-exception
            goto L_0x0017
        L_0x000f:
            oOOO0O0O.oO0o0o00.Wja3o2vx62 r0 = r2.o0000OO0     // Catch:{ all -> 0x000d }
            if (r0 == 0) goto L_0x0015
            int r1 = r0.Wja3o2vx62     // Catch:{ all -> 0x000d }
        L_0x0015:
            monitor-exit(r2)     // Catch:{ all -> 0x000d }
            return r1
        L_0x0017:
            monitor-exit(r2)     // Catch:{ all -> 0x000d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7.DxDJysLV5r():int");
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.oO0o0o00.Wja3o2vx62, java.lang.Object] */
    public final boolean HISPj7KHQ7(C9997Wja3o2vx62 wja3o2vx62) {
        Objects.requireNonNull(wja3o2vx62, "disposable is null");
        if (!this.o0000OO) {
            synchronized (this) {
                try {
                    if (!this.o0000OO) {
                        C8143Wja3o2vx62 wja3o2vx622 = this.o0000OO0;
                        C8143Wja3o2vx62 wja3o2vx623 = wja3o2vx622;
                        if (wja3o2vx622 == null) {
                            ? obj = new Object();
                            int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            obj.HISPj7KHQ7 = numberOfLeadingZeros - 1;
                            obj.eyd3OXAZgV = (int) (0.75f * ((float) numberOfLeadingZeros));
                            obj.DxDJysLV5r = new Object[numberOfLeadingZeros];
                            this.o0000OO0 = obj;
                            wja3o2vx623 = obj;
                        }
                        wja3o2vx623.HISPj7KHQ7(wja3o2vx62);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        wja3o2vx62.dispose();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0049, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004b, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Wja3o2vx62(oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "disposable is null"
            java.util.Objects.requireNonNull(r8, r0)
            boolean r0 = r7.o0000OO
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            monitor-enter(r7)
            boolean r0 = r7.o0000OO     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x0014
            monitor-exit(r7)     // Catch:{ all -> 0x0012 }
            return r1
        L_0x0012:
            r8 = move-exception
            goto L_0x004c
        L_0x0014:
            oOOO0O0O.oO0o0o00.Wja3o2vx62 r0 = r7.o0000OO0     // Catch:{ all -> 0x0012 }
            if (r0 == 0) goto L_0x004a
            java.lang.Object[] r2 = r0.DxDJysLV5r     // Catch:{ all -> 0x0012 }
            int r3 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0012 }
            int r4 = r8.hashCode()     // Catch:{ all -> 0x0012 }
            r5 = -1640531527(0xffffffff9e3779b9, float:-9.713111E-21)
            int r4 = r4 * r5
            int r5 = r4 >>> 16
            r4 = r4 ^ r5
            r4 = r4 & r3
            r5 = r2[r4]     // Catch:{ all -> 0x0012 }
            if (r5 != 0) goto L_0x002d
            goto L_0x004a
        L_0x002d:
            boolean r5 = r5.equals(r8)     // Catch:{ all -> 0x0012 }
            r6 = 1
            if (r5 == 0) goto L_0x0038
            r0.Wja3o2vx62(r2, r4, r3)     // Catch:{ all -> 0x0012 }
            goto L_0x0048
        L_0x0038:
            int r4 = r4 + r6
            r4 = r4 & r3
            r5 = r2[r4]     // Catch:{ all -> 0x0012 }
            if (r5 != 0) goto L_0x003f
            goto L_0x004a
        L_0x003f:
            boolean r5 = r5.equals(r8)     // Catch:{ all -> 0x0012 }
            if (r5 == 0) goto L_0x0038
            r0.Wja3o2vx62(r2, r4, r3)     // Catch:{ all -> 0x0012 }
        L_0x0048:
            monitor-exit(r7)     // Catch:{ all -> 0x0012 }
            return r6
        L_0x004a:
            monitor-exit(r7)     // Catch:{ all -> 0x0012 }
            return r1
        L_0x004c:
            monitor-exit(r7)     // Catch:{ all -> 0x0012 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7.Wja3o2vx62(oOOO0O0O.ooOOoOoo.Wja3o2vx62):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        if (r1 != null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001a, code lost:
        r1 = r1.DxDJysLV5r;
        r3 = r1.length;
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001f, code lost:
        if (r5 >= r3) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0021, code lost:
        r6 = r1[r5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0025, code lost:
        if ((r6 instanceof oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62) == false) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        ((oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62) r6).dispose();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002e, code lost:
        oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0031, code lost:
        if (r2 == null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0033, code lost:
        r2 = new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0038, code lost:
        r2.add(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003e, code lost:
        if (r2 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0044, code lost:
        if (r2.size() != 1) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0050, code lost:
        throw io.reactivex.rxjava3.internal.util.HISPj7KHQ7.BsUTWEAMAI((java.lang.Throwable) r2.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0056, code lost:
        throw new io.reactivex.rxjava3.exceptions.CompositeException((java.lang.Iterable<? extends java.lang.Throwable>) r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void dispose() {
        /*
            r8 = this;
            boolean r0 = r8.o0000OO
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r8)
            boolean r0 = r8.o0000OO     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x000e
            monitor-exit(r8)     // Catch:{ all -> 0x000c }
            return
        L_0x000c:
            r0 = move-exception
            goto L_0x0058
        L_0x000e:
            r0 = 1
            r8.o0000OO = r0     // Catch:{ all -> 0x000c }
            oOOO0O0O.oO0o0o00.Wja3o2vx62 r1 = r8.o0000OO0     // Catch:{ all -> 0x000c }
            r2 = 0
            r8.o0000OO0 = r2     // Catch:{ all -> 0x000c }
            monitor-exit(r8)     // Catch:{ all -> 0x000c }
            if (r1 != 0) goto L_0x001a
            goto L_0x0057
        L_0x001a:
            java.lang.Object[] r1 = r1.DxDJysLV5r
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L_0x001f:
            if (r5 >= r3) goto L_0x003e
            r6 = r1[r5]
            boolean r7 = r6 instanceof oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62
            if (r7 == 0) goto L_0x003b
            oOOO0O0O.ooOOoOoo.Wja3o2vx62 r6 = (oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62) r6     // Catch:{ all -> 0x002d }
            r6.dispose()     // Catch:{ all -> 0x002d }
            goto L_0x003b
        L_0x002d:
            r6 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r6)
            if (r2 != 0) goto L_0x0038
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0038:
            r2.add(r6)
        L_0x003b:
            int r5 = r5 + 1
            goto L_0x001f
        L_0x003e:
            if (r2 == 0) goto L_0x0057
            int r1 = r2.size()
            if (r1 != r0) goto L_0x0051
            java.lang.Object r0 = r2.get(r4)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.RuntimeException r0 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.BsUTWEAMAI(r0)
            throw r0
        L_0x0051:
            io.reactivex.rxjava3.exceptions.CompositeException r0 = new io.reactivex.rxjava3.exceptions.CompositeException
            r0.<init>((java.lang.Iterable<? extends java.lang.Throwable>) r2)
            throw r0
        L_0x0057:
            return
        L_0x0058:
            monitor-exit(r8)     // Catch:{ all -> 0x000c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7.dispose():void");
    }

    public final void eyd3OXAZgV(C9997Wja3o2vx62 wja3o2vx62) {
        if (Wja3o2vx62(wja3o2vx62)) {
            wja3o2vx62.dispose();
        }
    }

    public final boolean isDisposed() {
        return this.o0000OO;
    }
}
