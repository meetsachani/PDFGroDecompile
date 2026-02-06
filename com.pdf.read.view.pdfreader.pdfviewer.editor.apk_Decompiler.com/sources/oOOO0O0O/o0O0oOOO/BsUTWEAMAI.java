package oOOO0O0O.o0O0oOOO;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.moloco.sdk.acm.db.R7N8DF4OVS;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class BsUTWEAMAI implements Closeable {
    public static final Pattern o0000OO = Pattern.compile("[a-z0-9_-]{1,64}");
    /* access modifiers changed from: private */
    public static final OutputStream p = new C3931HISPj7KHQ7(0);
    /* access modifiers changed from: private */
    public final File c;
    private final File d;
    private final File e;
    private final File f;
    private final int g;
    private long h;
    /* access modifiers changed from: private */
    public final int i;
    private long j = 0;
    /* access modifiers changed from: private */
    public Writer k;
    private final LinkedHashMap<String, C3933eyd3OXAZgV> l = new LinkedHashMap<>(0, 0.75f, true);
    /* access modifiers changed from: private */
    public int m;
    private long n = 0;
    private final Callable<Void> o = new R7N8DF4OVS(this, 6);
    public final ThreadPoolExecutor o0000OO0 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public BsUTWEAMAI(File file, long j2) {
        File file2 = file;
        this.c = file2;
        this.g = 1;
        this.d = new File(file2, "journal");
        this.e = new File(file2, "journal.tmp");
        this.f = new File(file2, "journal.bkp");
        this.i = 1;
        this.h = j2;
    }

    public static void OooO0O0(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void OooO0oo(File file, File file2, boolean z) {
        if (z) {
            OooO0O0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void OooOOOo(BsUTWEAMAI bsUTWEAMAI, C3932Wja3o2vx62 wja3o2vx62, boolean z) {
        synchronized (bsUTWEAMAI) {
            C3933eyd3OXAZgV Wja3o2vx62 = wja3o2vx62.f4129b;
            if (Wja3o2vx62.e == wja3o2vx62) {
                if (z && !Wja3o2vx62.d) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= bsUTWEAMAI.i) {
                            break;
                        } else if (!wja3o2vx62.c[i2]) {
                            OooOOOo(wja3o2vx62.HISPj7KHQ7, wja3o2vx62, false);
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                        } else if (!Wja3o2vx62.SJowARcXwM(i2).exists()) {
                            OooOOOo(wja3o2vx62.HISPj7KHQ7, wja3o2vx62, false);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                for (int i3 = 0; i3 < bsUTWEAMAI.i; i3++) {
                    File SJowARcXwM = Wja3o2vx62.SJowARcXwM(i3);
                    if (!z) {
                        OooO0O0(SJowARcXwM);
                    } else if (SJowARcXwM.exists()) {
                        File HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(i3);
                        SJowARcXwM.renameTo(HISPj7KHQ7);
                        long j2 = Wja3o2vx62.c[i3];
                        long length = HISPj7KHQ7.length();
                        Wja3o2vx62.c[i3] = length;
                        bsUTWEAMAI.j = (bsUTWEAMAI.j - j2) + length;
                    }
                }
                bsUTWEAMAI.m++;
                Wja3o2vx62.e = null;
                if (Wja3o2vx62.d || z) {
                    Wja3o2vx62.d = true;
                    bsUTWEAMAI.k.write("CLEAN " + Wja3o2vx62.f4130b + Wja3o2vx62.Wja3o2vx62() + 10);
                    if (z) {
                        long j3 = bsUTWEAMAI.n;
                        bsUTWEAMAI.n = 1 + j3;
                        Wja3o2vx62.f = j3;
                    }
                } else {
                    bsUTWEAMAI.l.remove(Wja3o2vx62.f4130b);
                    bsUTWEAMAI.k.write("REMOVE " + Wja3o2vx62.f4130b + 10);
                }
                bsUTWEAMAI.k.flush();
                if (bsUTWEAMAI.j > bsUTWEAMAI.h || bsUTWEAMAI.o00ooo()) {
                    bsUTWEAMAI.o0000OO0.submit(bsUTWEAMAI.o);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public static void OoooO00(String str) {
        if (!o0000OO.matcher(str).matches()) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooOOO0("keys must match regex [a-z0-9_-]{1,64}: \"", str, "\"").toString());
        }
    }

    public static BsUTWEAMAI OyIbF7L6XB(File file, long j2) {
        if (j2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    OooO0oo(file2, file3, false);
                }
            }
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(file, j2);
            if (bsUTWEAMAI.d.exists()) {
                try {
                    bsUTWEAMAI.Oooo000();
                    bsUTWEAMAI.Oooo0o();
                    bsUTWEAMAI.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(bsUTWEAMAI.d, true), cWbN6pumKk.HISPj7KHQ7));
                    return bsUTWEAMAI;
                } catch (IOException e2) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    bsUTWEAMAI.OooOo0o();
                }
            }
            file.mkdirs();
            BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(file, j2);
            bsUTWEAMAI2.OoooOoO();
            return bsUTWEAMAI2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:35|36|(3:37|38|53)|39|31|30) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r9.m++;
        r9.k.append("READ " + r10 + 10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005c, code lost:
        if (o00ooo() == false) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
        r9.o0000OO0.submit(r9.o);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0065, code lost:
        r3 = new oOOO0O0O.o0O0oOOO.DxDJysLV5r(r10, r0.f, r7, r0.c);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0075, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0089, code lost:
        return null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x0076 */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x007e A[SYNTHETIC, Splitter:B:35:0x007e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O0oOOO.DxDJysLV5r DxDJysLV5r(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.io.Writer r0 = r9.k     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x008a
            OoooO00(r10)     // Catch:{ all -> 0x0035 }
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o0O0oOOO.eyd3OXAZgV> r0 = r9.l     // Catch:{ all -> 0x0035 }
            java.lang.Object r0 = r0.get(r10)     // Catch:{ all -> 0x0035 }
            oOOO0O0O.o0O0oOOO.eyd3OXAZgV r0 = (oOOO0O0O.o0O0oOOO.C3933eyd3OXAZgV) r0     // Catch:{ all -> 0x0035 }
            r1 = 0
            if (r0 != 0) goto L_0x0015
            monitor-exit(r9)
            return r1
        L_0x0015:
            boolean r2 = r0.d     // Catch:{ all -> 0x0035 }
            if (r2 != 0) goto L_0x001d
            monitor-exit(r9)
            return r1
        L_0x001d:
            int r2 = r9.i     // Catch:{ all -> 0x0035 }
            java.io.InputStream[] r7 = new java.io.InputStream[r2]     // Catch:{ all -> 0x0035 }
            r2 = 0
            r3 = r2
        L_0x0023:
            int r4 = r9.i     // Catch:{ FileNotFoundException -> 0x0076 }
            if (r3 >= r4) goto L_0x0037
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0076 }
            java.io.File r5 = r0.HISPj7KHQ7(r3)     // Catch:{ FileNotFoundException -> 0x0076 }
            r4.<init>(r5)     // Catch:{ FileNotFoundException -> 0x0076 }
            r7[r3] = r4     // Catch:{ FileNotFoundException -> 0x0076 }
            int r3 = r3 + 1
            goto L_0x0023
        L_0x0035:
            r10 = move-exception
            goto L_0x0092
        L_0x0037:
            int r1 = r9.m     // Catch:{ all -> 0x0035 }
            int r1 = r1 + 1
            r9.m = r1     // Catch:{ all -> 0x0035 }
            java.io.Writer r1 = r9.k     // Catch:{ all -> 0x0035 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0035 }
            r2.<init>()     // Catch:{ all -> 0x0035 }
            java.lang.String r3 = "READ "
            r2.append(r3)     // Catch:{ all -> 0x0035 }
            r2.append(r10)     // Catch:{ all -> 0x0035 }
            r3 = 10
            r2.append(r3)     // Catch:{ all -> 0x0035 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0035 }
            r1.append(r2)     // Catch:{ all -> 0x0035 }
            boolean r1 = r9.o00ooo()     // Catch:{ all -> 0x0035 }
            if (r1 == 0) goto L_0x0065
            java.util.concurrent.ThreadPoolExecutor r1 = r9.o0000OO0     // Catch:{ all -> 0x0035 }
            java.util.concurrent.Callable<java.lang.Void> r2 = r9.o     // Catch:{ all -> 0x0035 }
            r1.submit(r2)     // Catch:{ all -> 0x0035 }
        L_0x0065:
            oOOO0O0O.o0O0oOOO.DxDJysLV5r r1 = new oOOO0O0O.o0O0oOOO.DxDJysLV5r     // Catch:{ all -> 0x0035 }
            long r5 = r0.f     // Catch:{ all -> 0x0035 }
            long[] r8 = r0.c     // Catch:{ all -> 0x0035 }
            r3 = r1
            r4 = r10
            r3.<init>(r4, r5, r7, r8)     // Catch:{ all -> 0x0035 }
            monitor-exit(r9)
            return r1
        L_0x0076:
            int r10 = r9.i     // Catch:{ all -> 0x0035 }
            if (r2 >= r10) goto L_0x0088
            r10 = r7[r2]
            if (r10 == 0) goto L_0x0088
            java.nio.charset.Charset r0 = oOOO0O0O.o0O0oOOO.cWbN6pumKk.HISPj7KHQ7     // Catch:{ all -> 0x0035 }
            r10.close()     // Catch:{ RuntimeException -> 0x0086, Exception -> 0x0083 }
        L_0x0083:
            int r2 = r2 + 1
            goto L_0x0076
        L_0x0086:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x0035 }
        L_0x0088:
            monitor-exit(r9)
            return r1
        L_0x008a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = "cache is closed"
            r10.<init>(r0)     // Catch:{ all -> 0x0035 }
            throw r10     // Catch:{ all -> 0x0035 }
        L_0x0092:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oOOO.BsUTWEAMAI.DxDJysLV5r(java.lang.String):oOOO0O0O.o0O0oOOO.DxDJysLV5r");
    }

    public final C3932Wja3o2vx62 OooOOoo(String str) {
        synchronized (this) {
            try {
                if (this.k != null) {
                    OoooO00(str);
                    C3933eyd3OXAZgV eyd3oxazgv = this.l.get(str);
                    if (eyd3oxazgv == null) {
                        eyd3oxazgv = new C3933eyd3OXAZgV(this, str);
                        this.l.put(str, eyd3oxazgv);
                    } else if (eyd3oxazgv.e != null) {
                        return null;
                    }
                    C3932Wja3o2vx62 wja3o2vx62 = new C3932Wja3o2vx62(this, eyd3oxazgv);
                    eyd3oxazgv.e = wja3o2vx62;
                    Writer writer = this.k;
                    writer.write("DIRTY " + str + 10);
                    this.k.flush();
                    return wja3o2vx62;
                }
                throw new IllegalStateException("cache is closed");
            } finally {
            }
        }
    }

    public final void OooOo0o() {
        close();
        cWbN6pumKk.HISPj7KHQ7(this.c);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0093, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0095, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoOO(java.lang.String r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.io.Writer r0 = r6.k     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x0096
            OoooO00(r7)     // Catch:{ all -> 0x0047 }
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o0O0oOOO.eyd3OXAZgV> r0 = r6.l     // Catch:{ all -> 0x0047 }
            java.lang.Object r0 = r0.get(r7)     // Catch:{ all -> 0x0047 }
            oOOO0O0O.o0O0oOOO.eyd3OXAZgV r0 = (oOOO0O0O.o0O0oOOO.C3933eyd3OXAZgV) r0     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x0094
            oOOO0O0O.o0O0oOOO.Wja3o2vx62 r1 = r0.e     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x001a
            goto L_0x0094
        L_0x001a:
            r1 = 0
        L_0x001b:
            int r2 = r6.i     // Catch:{ all -> 0x0047 }
            if (r1 >= r2) goto L_0x005f
            java.io.File r2 = r0.HISPj7KHQ7(r1)     // Catch:{ all -> 0x0047 }
            boolean r3 = r2.exists()     // Catch:{ all -> 0x0047 }
            if (r3 == 0) goto L_0x0049
            boolean r3 = r2.delete()     // Catch:{ all -> 0x0047 }
            if (r3 == 0) goto L_0x0030
            goto L_0x0049
        L_0x0030:
            java.io.IOException r7 = new java.io.IOException     // Catch:{ all -> 0x0047 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r0.<init>()     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = "failed to delete "
            r0.append(r1)     // Catch:{ all -> 0x0047 }
            r0.append(r2)     // Catch:{ all -> 0x0047 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0047 }
            r7.<init>(r0)     // Catch:{ all -> 0x0047 }
            throw r7     // Catch:{ all -> 0x0047 }
        L_0x0047:
            r7 = move-exception
            goto L_0x009e
        L_0x0049:
            long r2 = r6.j     // Catch:{ all -> 0x0047 }
            long[] r4 = r0.c     // Catch:{ all -> 0x0047 }
            r4 = r4[r1]     // Catch:{ all -> 0x0047 }
            long r2 = r2 - r4
            r6.j = r2     // Catch:{ all -> 0x0047 }
            long[] r2 = r0.c     // Catch:{ all -> 0x0047 }
            r3 = 0
            r2[r1] = r3     // Catch:{ all -> 0x0047 }
            int r1 = r1 + 1
            goto L_0x001b
        L_0x005f:
            int r0 = r6.m     // Catch:{ all -> 0x0047 }
            int r0 = r0 + 1
            r6.m = r0     // Catch:{ all -> 0x0047 }
            java.io.Writer r0 = r6.k     // Catch:{ all -> 0x0047 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r1.<init>()     // Catch:{ all -> 0x0047 }
            java.lang.String r2 = "REMOVE "
            r1.append(r2)     // Catch:{ all -> 0x0047 }
            r1.append(r7)     // Catch:{ all -> 0x0047 }
            r2 = 10
            r1.append(r2)     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0047 }
            r0.append(r1)     // Catch:{ all -> 0x0047 }
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o0O0oOOO.eyd3OXAZgV> r0 = r6.l     // Catch:{ all -> 0x0047 }
            r0.remove(r7)     // Catch:{ all -> 0x0047 }
            boolean r7 = r6.o00ooo()     // Catch:{ all -> 0x0047 }
            if (r7 == 0) goto L_0x0092
            java.util.concurrent.ThreadPoolExecutor r7 = r6.o0000OO0     // Catch:{ all -> 0x0047 }
            java.util.concurrent.Callable<java.lang.Void> r0 = r6.o     // Catch:{ all -> 0x0047 }
            r7.submit(r0)     // Catch:{ all -> 0x0047 }
        L_0x0092:
            monitor-exit(r6)
            return
        L_0x0094:
            monitor-exit(r6)
            return
        L_0x0096:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0047 }
            java.lang.String r0 = "cache is closed"
            r7.<init>(r0)     // Catch:{ all -> 0x0047 }
            throw r7     // Catch:{ all -> 0x0047 }
        L_0x009e:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oOOO.BsUTWEAMAI.OooOoOO(java.lang.String):void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:17|18|19|20|33) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r9.m = r0 - r9.l.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0070, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0071, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0063 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:24:0x0072=Splitter:B:24:0x0072, B:17:0x0063=Splitter:B:17:0x0063} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo000() {
        /*
            r9 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            oOOO0O0O.o0O0oOOO.R7N8DF4OVS r2 = new oOOO0O0O.o0O0oOOO.R7N8DF4OVS
            java.io.FileInputStream r3 = new java.io.FileInputStream
            java.io.File r4 = r9.d
            r3.<init>(r4)
            java.nio.charset.Charset r4 = oOOO0O0O.o0O0oOOO.cWbN6pumKk.HISPj7KHQ7
            r2.<init>(r3)
            java.lang.String r3 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0061 }
            java.lang.String r4 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0061 }
            java.lang.String r7 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = "libcore.io.DiskLruCache"
            boolean r8 = r8.equals(r3)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0072
            java.lang.String r8 = "1"
            boolean r8 = r8.equals(r4)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0072
            int r8 = r9.g     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = java.lang.Integer.toString(r8)     // Catch:{ all -> 0x0061 }
            boolean r5 = r8.equals(r5)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0072
            int r5 = r9.i     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = java.lang.Integer.toString(r5)     // Catch:{ all -> 0x0061 }
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0072
            java.lang.String r5 = ""
            boolean r5 = r5.equals(r7)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0072
            r0 = 0
        L_0x0057:
            java.lang.String r1 = r2.Wja3o2vx62()     // Catch:{ EOFException -> 0x0063 }
            r9.Oooo00O(r1)     // Catch:{ EOFException -> 0x0063 }
            int r0 = r0 + 1
            goto L_0x0057
        L_0x0061:
            r0 = move-exception
            goto L_0x009b
        L_0x0063:
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o0O0oOOO.eyd3OXAZgV> r1 = r9.l     // Catch:{ all -> 0x0061 }
            int r1 = r1.size()     // Catch:{ all -> 0x0061 }
            int r0 = r0 - r1
            r9.m = r0     // Catch:{ all -> 0x0061 }
            r2.close()     // Catch:{ RuntimeException -> 0x0070, Exception -> 0x006f }
        L_0x006f:
            return
        L_0x0070:
            r0 = move-exception
            throw r0
        L_0x0072:
            java.io.IOException r5 = new java.io.IOException     // Catch:{ all -> 0x0061 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            r8.<init>(r1)     // Catch:{ all -> 0x0061 }
            r8.append(r3)     // Catch:{ all -> 0x0061 }
            r8.append(r0)     // Catch:{ all -> 0x0061 }
            r8.append(r4)     // Catch:{ all -> 0x0061 }
            r8.append(r0)     // Catch:{ all -> 0x0061 }
            r8.append(r6)     // Catch:{ all -> 0x0061 }
            r8.append(r0)     // Catch:{ all -> 0x0061 }
            r8.append(r7)     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = "]"
            r8.append(r0)     // Catch:{ all -> 0x0061 }
            java.lang.String r0 = r8.toString()     // Catch:{ all -> 0x0061 }
            r5.<init>(r0)     // Catch:{ all -> 0x0061 }
            throw r5     // Catch:{ all -> 0x0061 }
        L_0x009b:
            r2.close()     // Catch:{ RuntimeException -> 0x009f, Exception -> 0x009e }
        L_0x009e:
            throw r0
        L_0x009f:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oOOO.BsUTWEAMAI.Oooo000():void");
    }

    public final void Oooo00O(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i2);
            if (indexOf2 == -1) {
                str2 = str.substring(i2);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.l.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, indexOf2);
            }
            C3933eyd3OXAZgV eyd3oxazgv = this.l.get(str2);
            if (eyd3oxazgv == null) {
                eyd3oxazgv = new C3933eyd3OXAZgV(this, str2);
                this.l.put(str2, eyd3oxazgv);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                eyd3oxazgv.d = true;
                eyd3oxazgv.e = null;
                C3933eyd3OXAZgV.cWbN6pumKk(eyd3oxazgv, split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                eyd3oxazgv.e = new C3932Wja3o2vx62(this, eyd3oxazgv);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    public final void Oooo0o() {
        OooO0O0(this.e);
        Iterator<C3933eyd3OXAZgV> it2 = this.l.values().iterator();
        while (it2.hasNext()) {
            C3933eyd3OXAZgV next = it2.next();
            int i2 = 0;
            if (next.e == null) {
                while (i2 < this.i) {
                    this.j += next.c[i2];
                    i2++;
                }
            } else {
                next.e = null;
                while (i2 < this.i) {
                    OooO0O0(next.HISPj7KHQ7(i2));
                    OooO0O0(next.SJowARcXwM(i2));
                    i2++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final void OoooOoO() {
        BufferedWriter bufferedWriter;
        StringBuilder sb;
        String Wja3o2vx62;
        synchronized (this) {
            try {
                Writer writer = this.k;
                if (writer != null) {
                    writer.close();
                }
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.e), cWbN6pumKk.HISPj7KHQ7));
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.g));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.i));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (C3933eyd3OXAZgV next : this.l.values()) {
                    if (next.e != null) {
                        sb = new StringBuilder();
                        sb.append("DIRTY ");
                        Wja3o2vx62 = next.f4130b;
                    } else {
                        sb = new StringBuilder();
                        sb.append("CLEAN ");
                        sb.append(next.f4130b);
                        Wja3o2vx62 = next.Wja3o2vx62();
                    }
                    sb.append(Wja3o2vx62);
                    sb.append(10);
                    bufferedWriter.write(sb.toString());
                }
                bufferedWriter.close();
                if (this.d.exists()) {
                    OooO0oo(this.d, this.f, true);
                }
                OooO0oo(this.e, this.d, false);
                this.f.delete();
                this.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d, true), cWbN6pumKk.HISPj7KHQ7));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final File Wja3o2vx62() {
        return this.c;
    }

    public final void close() {
        synchronized (this) {
            try {
                if (this.k != null) {
                    Iterator it2 = new ArrayList(this.l.values()).iterator();
                    while (it2.hasNext()) {
                        C3933eyd3OXAZgV eyd3oxazgv = (C3933eyd3OXAZgV) it2.next();
                        if (eyd3oxazgv.e != null) {
                            C3932Wja3o2vx62 eyd3OXAZgV = eyd3oxazgv.e;
                            OooOOOo(eyd3OXAZgV.HISPj7KHQ7, eyd3OXAZgV, false);
                        }
                    }
                    o0OOO0o();
                    this.k.close();
                    this.k = null;
                }
            } finally {
            }
        }
    }

    public final boolean o00ooo() {
        int i2 = this.m;
        return i2 >= 2000 && i2 >= this.l.size();
    }

    public final void o0OOO0o() {
        while (this.j > this.h) {
            OooOoOO((String) this.l.entrySet().iterator().next().getKey());
        }
    }
}
