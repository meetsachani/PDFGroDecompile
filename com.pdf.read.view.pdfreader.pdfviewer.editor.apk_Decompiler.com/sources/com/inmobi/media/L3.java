package com.inmobi.media;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class L3 implements Closeable {
    public static final Pattern p = Pattern.compile("[a-z0-9_-]{1,64}");
    public static final G3 q = new G3();
    public final File a;

    /* renamed from: b  reason: collision with root package name */
    public final File f4376b;
    public final File c;
    public final File d;
    public final int e;
    public final long f;
    public final Bd g;
    public final int h;
    public long i = 0;
    public BufferedWriter j;
    public final LinkedHashMap k = new LinkedHashMap(0, 0.75f, true);
    public int l;
    public long m = 0;
    public final ThreadPoolExecutor n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final F3 o = new F3(this);

    public L3(File file, long j2, Bd bd) {
        File file2 = file;
        this.a = file2;
        this.e = 1;
        this.f4376b = new File(file2, "journal");
        this.c = new File(file2, "journal.tmp");
        this.d = new File(file2, "journal.bkp");
        this.h = 2;
        this.f = j2;
        this.g = bd;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.inmobi.media.L3 r9, com.inmobi.media.I3 r10, boolean r11) {
        /*
            monitor-enter(r9)
            com.inmobi.media.J3 r0 = r10.a     // Catch:{ all -> 0x002b }
            com.inmobi.media.I3 r1 = r0.d     // Catch:{ all -> 0x002b }
            if (r1 != r10) goto L_0x0118
            r1 = 0
            if (r11 == 0) goto L_0x004a
            boolean r2 = r0.c     // Catch:{ all -> 0x002b }
            if (r2 != 0) goto L_0x004a
            r2 = r1
        L_0x000f:
            int r3 = r9.h     // Catch:{ all -> 0x002b }
            if (r2 >= r3) goto L_0x004a
            boolean[] r3 = r10.f4363b     // Catch:{ all -> 0x002b }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0031
            java.io.File r3 = r0.b(r2)     // Catch:{ all -> 0x002b }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x002e
            com.inmobi.media.L3 r11 = r10.d     // Catch:{ all -> 0x002b }
            a(r11, r10, r1)     // Catch:{ all -> 0x002b }
            monitor-exit(r9)
            goto L_0x0117
        L_0x002b:
            r10 = move-exception
            goto L_0x0120
        L_0x002e:
            int r2 = r2 + 1
            goto L_0x000f
        L_0x0031:
            com.inmobi.media.L3 r11 = r10.d     // Catch:{ all -> 0x002b }
            a(r11, r10, r1)     // Catch:{ all -> 0x002b }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002b }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.<init>(r0)     // Catch:{ all -> 0x002b }
            r11.append(r2)     // Catch:{ all -> 0x002b }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x002b }
            r10.<init>(r11)     // Catch:{ all -> 0x002b }
            throw r10     // Catch:{ all -> 0x002b }
        L_0x004a:
            r10 = r1
        L_0x004b:
            int r2 = r9.h     // Catch:{ all -> 0x002b }
            if (r10 >= r2) goto L_0x008b
            java.io.File r2 = r0.b(r10)     // Catch:{ all -> 0x002b }
            if (r11 == 0) goto L_0x0075
            boolean r3 = r2.exists()     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0088
            java.io.File r3 = r0.a(r10)     // Catch:{ all -> 0x002b }
            r2.renameTo(r3)     // Catch:{ all -> 0x002b }
            long[] r2 = r0.f4368b     // Catch:{ all -> 0x002b }
            r4 = r2[r10]     // Catch:{ all -> 0x002b }
            long r2 = r3.length()     // Catch:{ all -> 0x002b }
            long[] r6 = r0.f4368b     // Catch:{ all -> 0x002b }
            r6[r10] = r2     // Catch:{ all -> 0x002b }
            long r6 = r9.i     // Catch:{ all -> 0x002b }
            long r6 = r6 - r4
            long r6 = r6 + r2
            r9.i = r6     // Catch:{ all -> 0x002b }
            goto L_0x0088
        L_0x0075:
            boolean r3 = r2.exists()     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0088
            boolean r2 = r2.delete()     // Catch:{ all -> 0x002b }
            if (r2 == 0) goto L_0x0082
            goto L_0x0088
        L_0x0082:
            java.io.IOException r10 = new java.io.IOException     // Catch:{ all -> 0x002b }
            r10.<init>()     // Catch:{ all -> 0x002b }
            throw r10     // Catch:{ all -> 0x002b }
        L_0x0088:
            int r10 = r10 + 1
            goto L_0x004b
        L_0x008b:
            int r10 = r9.l     // Catch:{ all -> 0x002b }
            r2 = 1
            int r10 = r10 + r2
            r9.l = r10     // Catch:{ all -> 0x002b }
            r10 = 0
            r0.d = r10     // Catch:{ all -> 0x002b }
            boolean r10 = r0.c     // Catch:{ all -> 0x002b }
            r10 = r10 | r11
            r3 = 10
            if (r10 == 0) goto L_0x00dd
            r0.c = r2     // Catch:{ all -> 0x002b }
            java.io.BufferedWriter r10 = r9.j     // Catch:{ all -> 0x002b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            java.lang.String r4 = "CLEAN "
            r2.<init>(r4)     // Catch:{ all -> 0x002b }
            java.lang.String r4 = r0.a     // Catch:{ all -> 0x002b }
            r2.append(r4)     // Catch:{ all -> 0x002b }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            r4.<init>()     // Catch:{ all -> 0x002b }
            long[] r0 = r0.f4368b     // Catch:{ all -> 0x002b }
            int r5 = r0.length     // Catch:{ all -> 0x002b }
        L_0x00b3:
            if (r1 >= r5) goto L_0x00c2
            r6 = r0[r1]     // Catch:{ all -> 0x002b }
            r8 = 32
            r4.append(r8)     // Catch:{ all -> 0x002b }
            r4.append(r6)     // Catch:{ all -> 0x002b }
            int r1 = r1 + 1
            goto L_0x00b3
        L_0x00c2:
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x002b }
            r2.append(r0)     // Catch:{ all -> 0x002b }
            r2.append(r3)     // Catch:{ all -> 0x002b }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x002b }
            r10.write(r0)     // Catch:{ all -> 0x002b }
            if (r11 == 0) goto L_0x00fc
            long r10 = r9.m     // Catch:{ all -> 0x002b }
            r0 = 1
            long r10 = r10 + r0
            r9.m = r10     // Catch:{ all -> 0x002b }
            goto L_0x00fc
        L_0x00dd:
            java.util.LinkedHashMap r10 = r9.k     // Catch:{ all -> 0x002b }
            java.lang.String r11 = r0.a     // Catch:{ all -> 0x002b }
            r10.remove(r11)     // Catch:{ all -> 0x002b }
            java.io.BufferedWriter r10 = r9.j     // Catch:{ all -> 0x002b }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            java.lang.String r1 = "REMOVE "
            r11.<init>(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r0 = r0.a     // Catch:{ all -> 0x002b }
            r11.append(r0)     // Catch:{ all -> 0x002b }
            r11.append(r3)     // Catch:{ all -> 0x002b }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x002b }
            r10.write(r11)     // Catch:{ all -> 0x002b }
        L_0x00fc:
            java.io.BufferedWriter r10 = r9.j     // Catch:{ all -> 0x002b }
            r10.flush()     // Catch:{ all -> 0x002b }
            long r10 = r9.i     // Catch:{ all -> 0x002b }
            long r0 = r9.f     // Catch:{ all -> 0x002b }
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L_0x010f
            boolean r10 = r9.a()     // Catch:{ all -> 0x002b }
            if (r10 == 0) goto L_0x0116
        L_0x010f:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.n     // Catch:{ all -> 0x002b }
            com.inmobi.media.F3 r11 = r9.o     // Catch:{ all -> 0x002b }
            r10.submit(r11)     // Catch:{ all -> 0x002b }
        L_0x0116:
            monitor-exit(r9)
        L_0x0117:
            return
        L_0x0118:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002b }
            java.lang.String r11 = "CurrentEditor of Entry didn't match with CurrentEditor instance."
            r10.<init>(r11)     // Catch:{ all -> 0x002b }
            throw r10     // Catch:{ all -> 0x002b }
        L_0x0120:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L3.a(com.inmobi.media.L3, com.inmobi.media.I3, boolean):void");
    }

    public final void b() {
        File file = this.c;
        if (!file.exists() || file.delete()) {
            Iterator it2 = this.k.values().iterator();
            while (it2.hasNext()) {
                J3 j3 = (J3) it2.next();
                int i2 = 0;
                if (j3.d == null) {
                    while (i2 < this.h) {
                        this.i += j3.f4368b[i2];
                        i2++;
                    }
                } else {
                    j3.d = null;
                    while (i2 < this.h) {
                        File a2 = j3.a(i2);
                        if (!a2.exists() || a2.delete()) {
                            File b2 = j3.b(i2);
                            if (!b2.exists() || b2.delete()) {
                                i2++;
                            } else {
                                throw new IOException();
                            }
                        } else {
                            throw new IOException();
                        }
                    }
                    it2.remove();
                }
            }
            return;
        }
        throw new IOException();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:17|18|19|20) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r9.l = r0 - r9.k.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006f, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0063 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:21:0x0070=Splitter:B:21:0x0070, B:17:0x0063=Splitter:B:17:0x0063} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r9 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            com.inmobi.media.Yb r2 = new com.inmobi.media.Yb
            java.io.FileInputStream r3 = new java.io.FileInputStream
            java.io.File r4 = r9.f4376b
            r3.<init>(r4)
            java.nio.charset.Charset r4 = com.inmobi.media.Wc.a
            r2.<init>(r3, r4)
            java.lang.String r3 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r4 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r7 = r2.a()     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = "libcore.io.DiskLruCache"
            boolean r8 = r8.equals(r3)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0070
            java.lang.String r8 = "1"
            boolean r8 = r8.equals(r4)     // Catch:{ all -> 0x0061 }
            if (r8 == 0) goto L_0x0070
            int r8 = r9.e     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = java.lang.Integer.toString(r8)     // Catch:{ all -> 0x0061 }
            boolean r5 = r8.equals(r5)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0070
            int r5 = r9.h     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = java.lang.Integer.toString(r5)     // Catch:{ all -> 0x0061 }
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0070
            java.lang.String r5 = ""
            boolean r5 = r5.equals(r7)     // Catch:{ all -> 0x0061 }
            if (r5 == 0) goto L_0x0070
            r0 = 0
        L_0x0057:
            java.lang.String r1 = r2.a()     // Catch:{ EOFException -> 0x0063 }
            r9.c(r1)     // Catch:{ EOFException -> 0x0063 }
            int r0 = r0 + 1
            goto L_0x0057
        L_0x0061:
            r0 = move-exception
            goto L_0x0099
        L_0x0063:
            java.util.LinkedHashMap r1 = r9.k     // Catch:{ all -> 0x0061 }
            int r1 = r1.size()     // Catch:{ all -> 0x0061 }
            int r0 = r0 - r1
            r9.l = r0     // Catch:{ all -> 0x0061 }
            com.inmobi.media.Wc.a((java.io.Closeable) r2)
            return
        L_0x0070:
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
        L_0x0099:
            com.inmobi.media.Wc.a((java.io.Closeable) r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L3.c():void");
    }

    public final synchronized void close() {
        try {
            if (this.j != null) {
                Iterator it2 = new ArrayList(this.k.values()).iterator();
                while (it2.hasNext()) {
                    I3 i3 = ((J3) it2.next()).d;
                    if (i3 != null) {
                        a(i3.d, i3, false);
                    }
                }
                while (this.i > this.f) {
                    d((String) ((Map.Entry) this.k.entrySet().iterator().next()).getKey());
                }
                this.j.close();
                this.j = null;
            }
        } finally {
        }
    }

    public final synchronized void d() {
        BufferedWriter bufferedWriter;
        try {
            BufferedWriter bufferedWriter2 = this.j;
            if (bufferedWriter2 != null) {
                bufferedWriter2.close();
            }
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), Wc.a));
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.h));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (J3 j3 : this.k.values()) {
                if (j3.d != null) {
                    bufferedWriter.write("DIRTY " + j3.a + 10);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("CLEAN ");
                    sb.append(j3.a);
                    StringBuilder sb2 = new StringBuilder();
                    for (long append : j3.f4368b) {
                        sb2.append(' ');
                        sb2.append(append);
                    }
                    sb.append(sb2.toString());
                    sb.append(10);
                    bufferedWriter.write(sb.toString());
                }
            }
            bufferedWriter.close();
            if (this.f4376b.exists()) {
                File file = this.f4376b;
                File file2 = this.d;
                if (file2.exists()) {
                    if (!file2.delete()) {
                        throw new IOException();
                    }
                }
                if (!file.renameTo(file2)) {
                    throw new IOException();
                }
            }
            if (this.c.renameTo(this.f4376b)) {
                this.d.delete();
                this.j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f4376b, true), Wc.a));
            } else {
                throw new IOException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i2);
            if (indexOf2 == -1) {
                str2 = str.substring(i2);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.k.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, indexOf2);
            }
            J3 j3 = (J3) this.k.get(str2);
            if (j3 == null) {
                j3 = new J3(this, str2);
                this.k.put(str2, j3);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                j3.c = true;
                j3.d = null;
                if (split.length == j3.e.h) {
                    int i3 = 0;
                    while (i3 < split.length) {
                        try {
                            j3.f4368b[i3] = Long.parseLong(split[i3]);
                            i3++;
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                j3.d = new I3(this, j3);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:32|33|(1:35)|53|(3:40|41|36)|42|43) */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r7.l++;
        r7.j.append("READ " + r8 + 10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
        if (a() == false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0063, code lost:
        r7.n.submit(r7.o);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0070, code lost:
        return new com.inmobi.media.K3(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0073, code lost:
        if (r7.g != null) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0075, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, "key");
        r8 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(new kotlin.Pair("urlKey", r8));
        r4 = com.inmobi.media.C5862ic.a;
        com.inmobi.media.C5862ic.b("ResourceDiskCacheFileMissing", r8, com.inmobi.media.C5922mc.SDK);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0094, code lost:
        if (r3 < r7.h) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009a, code lost:
        com.inmobi.media.Wc.a((java.io.Closeable) r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x009d, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a1, code lost:
        return null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0071 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.inmobi.media.K3 b(java.lang.String r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.io.BufferedWriter r0 = r7.j     // Catch:{ all -> 0x003c }
            if (r0 == 0) goto L_0x00bb
            java.util.regex.Pattern r0 = p     // Catch:{ all -> 0x003c }
            java.util.regex.Matcher r0 = r0.matcher(r8)     // Catch:{ all -> 0x003c }
            boolean r0 = r0.matches()     // Catch:{ all -> 0x003c }
            if (r0 == 0) goto L_0x00a2
            java.util.LinkedHashMap r0 = r7.k     // Catch:{ all -> 0x003c }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ all -> 0x003c }
            com.inmobi.media.J3 r0 = (com.inmobi.media.J3) r0     // Catch:{ all -> 0x003c }
            r1 = 0
            if (r0 != 0) goto L_0x001e
            monitor-exit(r7)
            return r1
        L_0x001e:
            boolean r2 = r0.c     // Catch:{ all -> 0x003c }
            if (r2 != 0) goto L_0x0024
            monitor-exit(r7)
            return r1
        L_0x0024:
            int r2 = r7.h     // Catch:{ all -> 0x003c }
            java.io.InputStream[] r2 = new java.io.InputStream[r2]     // Catch:{ all -> 0x003c }
            r3 = 0
            r4 = r3
        L_0x002a:
            int r5 = r7.h     // Catch:{ FileNotFoundException -> 0x0071 }
            if (r4 >= r5) goto L_0x003f
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0071 }
            java.io.File r6 = r0.a(r4)     // Catch:{ FileNotFoundException -> 0x0071 }
            r5.<init>(r6)     // Catch:{ FileNotFoundException -> 0x0071 }
            r2[r4] = r5     // Catch:{ FileNotFoundException -> 0x0071 }
            int r4 = r4 + 1
            goto L_0x002a
        L_0x003c:
            r8 = move-exception
            goto L_0x00c3
        L_0x003f:
            int r0 = r7.l     // Catch:{ all -> 0x003c }
            int r0 = r0 + 1
            r7.l = r0     // Catch:{ all -> 0x003c }
            java.io.BufferedWriter r0 = r7.j     // Catch:{ all -> 0x003c }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x003c }
            java.lang.String r3 = "READ "
            r1.<init>(r3)     // Catch:{ all -> 0x003c }
            r1.append(r8)     // Catch:{ all -> 0x003c }
            r8 = 10
            r1.append(r8)     // Catch:{ all -> 0x003c }
            java.lang.String r8 = r1.toString()     // Catch:{ all -> 0x003c }
            r0.append(r8)     // Catch:{ all -> 0x003c }
            boolean r8 = r7.a()     // Catch:{ all -> 0x003c }
            if (r8 == 0) goto L_0x006a
            java.util.concurrent.ThreadPoolExecutor r8 = r7.n     // Catch:{ all -> 0x003c }
            com.inmobi.media.F3 r0 = r7.o     // Catch:{ all -> 0x003c }
            r8.submit(r0)     // Catch:{ all -> 0x003c }
        L_0x006a:
            com.inmobi.media.K3 r8 = new com.inmobi.media.K3     // Catch:{ all -> 0x003c }
            r8.<init>(r2)     // Catch:{ all -> 0x003c }
            monitor-exit(r7)
            return r8
        L_0x0071:
            com.inmobi.media.Bd r0 = r7.g     // Catch:{ all -> 0x003c }
            if (r0 == 0) goto L_0x0092
            java.lang.String r0 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)     // Catch:{ all -> 0x003c }
            java.lang.String r0 = "ResourceDiskCacheFileMissing"
            java.lang.String r4 = "urlKey"
            kotlin.Pair r5 = new kotlin.Pair     // Catch:{ all -> 0x003c }
            r5.<init>(r4, r8)     // Catch:{ all -> 0x003c }
            kotlin.Pair[] r8 = new kotlin.Pair[]{r5}     // Catch:{ all -> 0x003c }
            java.util.LinkedHashMap r8 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r8)     // Catch:{ all -> 0x003c }
            com.inmobi.media.ic r4 = com.inmobi.media.C5862ic.a     // Catch:{ all -> 0x003c }
            com.inmobi.media.mc r4 = com.inmobi.media.C5922mc.SDK     // Catch:{ all -> 0x003c }
            com.inmobi.media.C5862ic.b(r0, r8, r4)     // Catch:{ all -> 0x003c }
        L_0x0092:
            int r8 = r7.h     // Catch:{ all -> 0x003c }
            if (r3 >= r8) goto L_0x00a0
            r8 = r2[r3]     // Catch:{ all -> 0x003c }
            if (r8 == 0) goto L_0x00a0
            com.inmobi.media.Wc.a((java.io.Closeable) r8)     // Catch:{ all -> 0x003c }
            int r3 = r3 + 1
            goto L_0x0092
        L_0x00a0:
            monitor-exit(r7)
            return r1
        L_0x00a2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x003c }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x003c }
            java.lang.String r2 = "keys must match regex [a-z0-9_-]{1,64}: \""
            r1.<init>(r2)     // Catch:{ all -> 0x003c }
            r1.append(r8)     // Catch:{ all -> 0x003c }
            java.lang.String r8 = "\""
            r1.append(r8)     // Catch:{ all -> 0x003c }
            java.lang.String r8 = r1.toString()     // Catch:{ all -> 0x003c }
            r0.<init>(r8)     // Catch:{ all -> 0x003c }
            throw r0     // Catch:{ all -> 0x003c }
        L_0x00bb:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x003c }
            java.lang.String r0 = "cache is closed"
            r8.<init>(r0)     // Catch:{ all -> 0x003c }
            throw r8     // Catch:{ all -> 0x003c }
        L_0x00c3:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L3.b(java.lang.String):com.inmobi.media.K3");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d5, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d7, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void d(java.lang.String r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.io.BufferedWriter r0 = r8.j     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x00f1
            java.util.regex.Pattern r0 = p     // Catch:{ all -> 0x0050 }
            java.util.regex.Matcher r0 = r0.matcher(r9)     // Catch:{ all -> 0x0050 }
            boolean r0 = r0.matches()     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x00d8
            java.util.LinkedHashMap r0 = r8.k     // Catch:{ all -> 0x0050 }
            java.lang.Object r0 = r0.get(r9)     // Catch:{ all -> 0x0050 }
            com.inmobi.media.J3 r0 = (com.inmobi.media.J3) r0     // Catch:{ all -> 0x0050 }
            if (r0 == 0) goto L_0x00d6
            com.inmobi.media.I3 r1 = r0.d     // Catch:{ all -> 0x0050 }
            if (r1 == 0) goto L_0x0021
            goto L_0x00d6
        L_0x0021:
            r1 = 0
        L_0x0022:
            int r2 = r8.h     // Catch:{ all -> 0x0050 }
            if (r1 >= r2) goto L_0x00a4
            java.io.File r2 = r0.a(r1)     // Catch:{ all -> 0x0050 }
            com.inmobi.media.Bd r3 = r8.g     // Catch:{ all -> 0x0050 }
            if (r3 == 0) goto L_0x0072
            java.lang.String r3 = "file"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)     // Catch:{ all -> 0x0050 }
            if (r9 == 0) goto L_0x0072
            if (r1 != 0) goto L_0x0072
            java.lang.String r3 = ""
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0053 }
            r4.<init>(r2)     // Catch:{ Exception -> 0x0053 }
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x0053 }
            java.nio.charset.Charset r6 = com.inmobi.media.Wc.f4437b     // Catch:{ Exception -> 0x0053 }
            r5.<init>(r4, r6)     // Catch:{ Exception -> 0x0053 }
            java.lang.String r4 = com.inmobi.media.Wc.a((java.io.InputStreamReader) r5)     // Catch:{ Exception -> 0x0053 }
            java.lang.String r5 = "readFully(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)     // Catch:{ Exception -> 0x0053 }
            r3 = r4
            goto L_0x0053
        L_0x0050:
            r9 = move-exception
            goto L_0x00f9
        L_0x0053:
            java.lang.String r4 = "ResourceDiskCacheFileEvicted"
            java.lang.String r5 = "urlKey"
            kotlin.Pair r6 = new kotlin.Pair     // Catch:{ all -> 0x0050 }
            r6.<init>(r5, r9)     // Catch:{ all -> 0x0050 }
            java.lang.String r5 = "url"
            kotlin.Pair r7 = new kotlin.Pair     // Catch:{ all -> 0x0050 }
            r7.<init>(r5, r3)     // Catch:{ all -> 0x0050 }
            kotlin.Pair[] r3 = new kotlin.Pair[]{r6, r7}     // Catch:{ all -> 0x0050 }
            java.util.LinkedHashMap r3 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r3)     // Catch:{ all -> 0x0050 }
            com.inmobi.media.ic r5 = com.inmobi.media.C5862ic.a     // Catch:{ all -> 0x0050 }
            com.inmobi.media.mc r5 = com.inmobi.media.C5922mc.SDK     // Catch:{ all -> 0x0050 }
            com.inmobi.media.C5862ic.b(r4, r3, r5)     // Catch:{ all -> 0x0050 }
        L_0x0072:
            boolean r3 = r2.exists()     // Catch:{ all -> 0x0050 }
            if (r3 == 0) goto L_0x0093
            boolean r3 = r2.delete()     // Catch:{ all -> 0x0050 }
            if (r3 == 0) goto L_0x007f
            goto L_0x0093
        L_0x007f:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ all -> 0x0050 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0050 }
            java.lang.String r1 = "failed to delete "
            r0.<init>(r1)     // Catch:{ all -> 0x0050 }
            r0.append(r2)     // Catch:{ all -> 0x0050 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0050 }
            r9.<init>(r0)     // Catch:{ all -> 0x0050 }
            throw r9     // Catch:{ all -> 0x0050 }
        L_0x0093:
            long r2 = r8.i     // Catch:{ all -> 0x0050 }
            long[] r4 = r0.f4368b     // Catch:{ all -> 0x0050 }
            r5 = r4[r1]     // Catch:{ all -> 0x0050 }
            long r2 = r2 - r5
            r8.i = r2     // Catch:{ all -> 0x0050 }
            r2 = 0
            r4[r1] = r2     // Catch:{ all -> 0x0050 }
            int r1 = r1 + 1
            goto L_0x0022
        L_0x00a4:
            int r0 = r8.l     // Catch:{ all -> 0x0050 }
            int r0 = r0 + 1
            r8.l = r0     // Catch:{ all -> 0x0050 }
            java.io.BufferedWriter r0 = r8.j     // Catch:{ all -> 0x0050 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0050 }
            java.lang.String r2 = "REMOVE "
            r1.<init>(r2)     // Catch:{ all -> 0x0050 }
            r1.append(r9)     // Catch:{ all -> 0x0050 }
            r2 = 10
            r1.append(r2)     // Catch:{ all -> 0x0050 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0050 }
            r0.append(r1)     // Catch:{ all -> 0x0050 }
            java.util.LinkedHashMap r0 = r8.k     // Catch:{ all -> 0x0050 }
            r0.remove(r9)     // Catch:{ all -> 0x0050 }
            boolean r9 = r8.a()     // Catch:{ all -> 0x0050 }
            if (r9 == 0) goto L_0x00d4
            java.util.concurrent.ThreadPoolExecutor r9 = r8.n     // Catch:{ all -> 0x0050 }
            com.inmobi.media.F3 r0 = r8.o     // Catch:{ all -> 0x0050 }
            r9.submit(r0)     // Catch:{ all -> 0x0050 }
        L_0x00d4:
            monitor-exit(r8)
            return
        L_0x00d6:
            monitor-exit(r8)
            return
        L_0x00d8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0050 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0050 }
            java.lang.String r2 = "keys must match regex [a-z0-9_-]{1,64}: \""
            r1.<init>(r2)     // Catch:{ all -> 0x0050 }
            r1.append(r9)     // Catch:{ all -> 0x0050 }
            java.lang.String r9 = "\""
            r1.append(r9)     // Catch:{ all -> 0x0050 }
            java.lang.String r9 = r1.toString()     // Catch:{ all -> 0x0050 }
            r0.<init>(r9)     // Catch:{ all -> 0x0050 }
            throw r0     // Catch:{ all -> 0x0050 }
        L_0x00f1:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0050 }
            java.lang.String r0 = "cache is closed"
            r9.<init>(r0)     // Catch:{ all -> 0x0050 }
            throw r9     // Catch:{ all -> 0x0050 }
        L_0x00f9:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L3.d(java.lang.String):void");
    }

    public final I3 a(String str) {
        synchronized (this) {
            try {
                if (this.j == null) {
                    throw new IllegalStateException("cache is closed");
                } else if (p.matcher(str).matches()) {
                    J3 j3 = (J3) this.k.get(str);
                    if (j3 == null) {
                        j3 = new J3(this, str);
                        this.k.put(str, j3);
                    } else if (j3.d != null) {
                        return null;
                    }
                    I3 i3 = new I3(this, j3);
                    j3.d = i3;
                    BufferedWriter bufferedWriter = this.j;
                    bufferedWriter.write("DIRTY " + str + 10);
                    this.j.flush();
                    return i3;
                } else {
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
                }
            } finally {
            }
        }
    }

    public final boolean a() {
        int i2 = this.l;
        return i2 >= 2000 && i2 >= this.k.size();
    }
}
