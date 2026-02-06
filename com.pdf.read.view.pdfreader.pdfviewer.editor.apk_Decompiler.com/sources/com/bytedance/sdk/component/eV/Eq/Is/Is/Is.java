package com.bytedance.sdk.component.eV.Eq.Is.Is;

import android.util.Log;
import com.bytedance.sdk.component.utils.nO;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class Is implements Closeable {
    public static final OutputStream Eq = new OutputStream() {
        public void write(int i) throws IOException {
        }
    };
    static final Pattern Is = Pattern.compile("[a-z0-9_-]{1,120}");
    /* access modifiers changed from: private */
    public int Bm;
    private final int Da;
    /* access modifiers changed from: private */
    public final File EM;
    private long PLq = 0;
    private long VH;
    private long YWK = 0;
    private final File bTR;
    /* access modifiers changed from: private */
    public Writer eAq;
    private final File eV;
    /* access modifiers changed from: private */
    public final int nO;
    private final File rJU;
    private long sWS = -1;
    private final Callable<Void> uQ = new Callable<Void>() {
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
            return null;
         */
        /* renamed from: Is */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Void call() throws java.lang.Exception {
            /*
                r4 = this;
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r0 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this
                monitor-enter(r0)
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this     // Catch:{ all -> 0x000e }
                java.io.Writer r1 = r1.eAq     // Catch:{ all -> 0x000e }
                r2 = 0
                if (r1 != 0) goto L_0x0010
                monitor-exit(r0)     // Catch:{ all -> 0x000e }
                return r2
            L_0x000e:
                r1 = move-exception
                goto L_0x002a
            L_0x0010:
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this     // Catch:{ all -> 0x000e }
                r1.Da()     // Catch:{ all -> 0x000e }
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this     // Catch:{ all -> 0x000e }
                boolean r1 = r1.rJU()     // Catch:{ all -> 0x000e }
                if (r1 == 0) goto L_0x0028
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this     // Catch:{ all -> 0x000e }
                r1.eV()     // Catch:{ all -> 0x000e }
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this     // Catch:{ all -> 0x000e }
                r3 = 0
                int unused = r1.Bm = r3     // Catch:{ all -> 0x000e }
            L_0x0028:
                monitor-exit(r0)     // Catch:{ all -> 0x000e }
                return r2
            L_0x002a:
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.AnonymousClass1.call():java.lang.Void");
        }
    };
    final ExecutorService vDE;
    private final LinkedHashMap<String, vDE> vZ = new LinkedHashMap<>(0, 0.75f, true);

    public final class Eq implements Closeable {
        private final InputStream[] EM;
        private final long Eq;
        private final long[] eV;
        private final String vDE;

        public InputStream Is(int i) {
            return this.EM[i];
        }

        public void close() {
            for (InputStream Is2 : this.EM) {
                nO.Is(Is2);
            }
        }

        private Eq(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.vDE = str;
            this.Eq = j;
            this.EM = inputStreamArr;
            this.eV = jArr;
        }
    }

    /* renamed from: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is  reason: collision with other inner class name */
    public final class C0054Is {
        /* access modifiers changed from: private */
        public boolean EM;
        /* access modifiers changed from: private */
        public final boolean[] Eq;
        private boolean eV;
        /* access modifiers changed from: private */
        public final vDE vDE;

        /* renamed from: com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is$Is  reason: collision with other inner class name */
        public class C0055Is extends FilterOutputStream {
            public void close() {
                try {
                    this.out.close();
                } catch (IOException unused) {
                    boolean unused2 = C0054Is.this.EM = true;
                }
            }

            public void flush() {
                try {
                    this.out.flush();
                } catch (IOException unused) {
                    boolean unused2 = C0054Is.this.EM = true;
                }
            }

            public void write(int i) {
                try {
                    this.out.write(i);
                } catch (IOException unused) {
                    boolean unused2 = C0054Is.this.EM = true;
                }
            }

            private C0055Is(OutputStream outputStream) {
                super(outputStream);
            }

            public void write(byte[] bArr, int i, int i2) {
                try {
                    this.out.write(bArr, i, i2);
                } catch (IOException unused) {
                    boolean unused2 = C0054Is.this.EM = true;
                }
            }
        }

        private C0054Is(vDE vde) {
            this.vDE = vde;
            this.Eq = vde.EM ? null : new boolean[Is.this.nO];
        }

        public void vDE() throws IOException {
            Is.this.Is(this, false);
        }

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0031 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.io.OutputStream Is(int r4) throws java.io.IOException {
            /*
                r3 = this;
                if (r4 < 0) goto L_0x0053
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r0 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this
                int r0 = r0.nO
                if (r4 >= r0) goto L_0x0053
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r0 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this
                monitor-enter(r0)
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r1 = r3.vDE     // Catch:{ all -> 0x0023 }
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is r1 = r1.eV     // Catch:{ all -> 0x0023 }
                if (r1 != r3) goto L_0x004b
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r1 = r3.vDE     // Catch:{ all -> 0x0023 }
                boolean r1 = r1.EM     // Catch:{ all -> 0x0023 }
                if (r1 != 0) goto L_0x0025
                boolean[] r1 = r3.Eq     // Catch:{ all -> 0x0023 }
                r2 = 1
                r1[r4] = r2     // Catch:{ all -> 0x0023 }
                goto L_0x0025
            L_0x0023:
                r4 = move-exception
                goto L_0x0051
            L_0x0025:
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r1 = r3.vDE     // Catch:{ all -> 0x0023 }
                java.io.File r4 = r1.vDE((int) r4)     // Catch:{ all -> 0x0023 }
                java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0031 }
                r1.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0031 }
                goto L_0x003f
            L_0x0031:
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this     // Catch:{ all -> 0x0023 }
                java.io.File r1 = r1.EM     // Catch:{ all -> 0x0023 }
                r1.mkdirs()     // Catch:{ all -> 0x0023 }
                java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x0047 }
                r1.<init>(r4)     // Catch:{ FileNotFoundException -> 0x0047 }
            L_0x003f:
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is$Is r4 = new com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is$Is     // Catch:{ all -> 0x0023 }
                r2 = 0
                r4.<init>(r1)     // Catch:{ all -> 0x0023 }
                monitor-exit(r0)     // Catch:{ all -> 0x0023 }
                return r4
            L_0x0047:
                java.io.OutputStream r4 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Eq     // Catch:{ all -> 0x0023 }
                monitor-exit(r0)     // Catch:{ all -> 0x0023 }
                return r4
            L_0x004b:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0023 }
                r4.<init>()     // Catch:{ all -> 0x0023 }
                throw r4     // Catch:{ all -> 0x0023 }
            L_0x0051:
                monitor-exit(r0)
                throw r4
            L_0x0053:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Expected index "
                java.lang.String r2 = " to be greater than 0 and less than the maximum value count of "
                java.lang.StringBuilder r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r4, r1, r2)
                com.bytedance.sdk.component.eV.Eq.Is.Is.Is r1 = com.bytedance.sdk.component.eV.Eq.Is.Is.Is.this
                int r1 = r1.nO
                r4.append(r1)
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.C0054Is.Is(int):java.io.OutputStream");
        }

        public void Is() throws IOException {
            if (this.EM) {
                Is.this.Is(this, false);
                Is.this.Eq(this.vDE.vDE);
            } else {
                Is.this.Is(this, true);
            }
            this.eV = true;
        }
    }

    public final class vDE {
        /* access modifiers changed from: private */
        public boolean EM;
        /* access modifiers changed from: private */
        public final long[] Eq;
        /* access modifiers changed from: private */
        public C0054Is eV;
        /* access modifiers changed from: private */
        public long rJU;
        /* access modifiers changed from: private */
        public final String vDE;

        private vDE(String str) {
            this.vDE = str;
            this.Eq = new long[Is.this.nO];
        }

        private IOException vDE(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File vDE(int i) {
            File rJU2 = Is.this.EM;
            return new File(rJU2, this.vDE + "." + i + ".tmp");
        }

        public String Is() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long append : this.Eq) {
                sb.append(' ');
                sb.append(append);
            }
            return sb.toString();
        }

        /* access modifiers changed from: private */
        public void Is(String[] strArr) throws IOException {
            if (strArr.length == Is.this.nO) {
                int i = 0;
                while (i < strArr.length) {
                    try {
                        this.Eq[i] = Long.parseLong(strArr[i]);
                        i++;
                    } catch (NumberFormatException unused) {
                        throw vDE(strArr);
                    }
                }
                return;
            }
            throw vDE(strArr);
        }

        public File Is(int i) {
            File rJU2 = Is.this.EM;
            return new File(rJU2, this.vDE + "." + i);
        }
    }

    private Is(File file, int i, int i2, long j, ExecutorService executorService) {
        this.EM = file;
        this.Da = i;
        this.eV = new File(file, "journal");
        this.rJU = new File(file, "journal.tmp");
        this.bTR = new File(file, "journal.bkp");
        this.nO = i2;
        this.VH = j;
        this.vDE = executorService;
    }

    /* access modifiers changed from: private */
    public void Da() throws IOException {
        long j = this.VH;
        long j2 = this.sWS;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.PLq > j) {
            Eq((String) this.vZ.entrySet().iterator().next().getKey());
        }
        this.sWS = -1;
    }

    private void bTR() {
        if (this.eAq == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized void close() throws IOException {
        try {
            if (this.eAq != null) {
                Iterator it2 = new ArrayList(this.vZ.values()).iterator();
                while (it2.hasNext()) {
                    vDE vde = (vDE) it2.next();
                    if (vde.eV != null) {
                        vde.eV.vDE();
                    }
                }
                Da();
                this.eAq.close();
                this.eAq = null;
            }
        } finally {
        }
    }

    private void EM(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.vZ.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            vDE vde = this.vZ.get(str2);
            if (vde == null) {
                vde = new vDE(str2);
                this.vZ.put(str2, vde);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                boolean unused = vde.EM = true;
                C0054Is unused2 = vde.eV = null;
                vde.Is(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                C0054Is unused3 = vde.eV = new C0054Is(vde);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:17|18|(1:20)(1:21)|22|23) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r9.Bm = r0 - r9.vZ.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
        if (r1.vDE() != false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        eV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0074, code lost:
        r9.eAq = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r9.eV, true), com.bytedance.sdk.component.eV.Eq.Is.Is.EM.Is));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008d, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0061 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0061=Splitter:B:17:0x0061, B:24:0x008e=Splitter:B:24:0x008e} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Eq() throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = ", "
            com.bytedance.sdk.component.eV.Eq.Is.Is.Eq r1 = new com.bytedance.sdk.component.eV.Eq.Is.Is.Eq
            java.io.FileInputStream r2 = new java.io.FileInputStream
            java.io.File r3 = r9.eV
            r2.<init>(r3)
            java.nio.charset.Charset r3 = com.bytedance.sdk.component.eV.Eq.Is.Is.EM.Is
            r1.<init>(r2, r3)
            java.lang.String r2 = r1.Is()     // Catch:{ all -> 0x005f }
            java.lang.String r3 = r1.Is()     // Catch:{ all -> 0x005f }
            java.lang.String r4 = r1.Is()     // Catch:{ all -> 0x005f }
            java.lang.String r5 = r1.Is()     // Catch:{ all -> 0x005f }
            java.lang.String r6 = r1.Is()     // Catch:{ all -> 0x005f }
            java.lang.String r7 = "libcore.io.DiskLruCache"
            boolean r7 = r7.equals(r2)     // Catch:{ all -> 0x005f }
            if (r7 == 0) goto L_0x008e
            java.lang.String r7 = "1"
            boolean r7 = r7.equals(r3)     // Catch:{ all -> 0x005f }
            if (r7 == 0) goto L_0x008e
            int r7 = r9.Da     // Catch:{ all -> 0x005f }
            java.lang.String r7 = java.lang.Integer.toString(r7)     // Catch:{ all -> 0x005f }
            boolean r4 = r7.equals(r4)     // Catch:{ all -> 0x005f }
            if (r4 == 0) goto L_0x008e
            int r4 = r9.nO     // Catch:{ all -> 0x005f }
            java.lang.String r4 = java.lang.Integer.toString(r4)     // Catch:{ all -> 0x005f }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x005f }
            if (r4 == 0) goto L_0x008e
            java.lang.String r4 = ""
            boolean r4 = r4.equals(r6)     // Catch:{ all -> 0x005f }
            if (r4 == 0) goto L_0x008e
            r0 = 0
        L_0x0055:
            java.lang.String r2 = r1.Is()     // Catch:{ EOFException -> 0x0061 }
            r9.EM((java.lang.String) r2)     // Catch:{ EOFException -> 0x0061 }
            int r0 = r0 + 1
            goto L_0x0055
        L_0x005f:
            r0 = move-exception
            goto L_0x00b9
        L_0x0061:
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r2 = r9.vZ     // Catch:{ all -> 0x005f }
            int r2 = r2.size()     // Catch:{ all -> 0x005f }
            int r0 = r0 - r2
            r9.Bm = r0     // Catch:{ all -> 0x005f }
            boolean r0 = r1.vDE()     // Catch:{ all -> 0x005f }
            if (r0 == 0) goto L_0x0074
            r9.eV()     // Catch:{ all -> 0x005f }
            goto L_0x008a
        L_0x0074:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x005f }
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x005f }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x005f }
            java.io.File r4 = r9.eV     // Catch:{ all -> 0x005f }
            r5 = 1
            r3.<init>(r4, r5)     // Catch:{ all -> 0x005f }
            java.nio.charset.Charset r4 = com.bytedance.sdk.component.eV.Eq.Is.Is.EM.Is     // Catch:{ all -> 0x005f }
            r2.<init>(r3, r4)     // Catch:{ all -> 0x005f }
            r0.<init>(r2)     // Catch:{ all -> 0x005f }
            r9.eAq = r0     // Catch:{ all -> 0x005f }
        L_0x008a:
            com.bytedance.sdk.component.utils.nO.Is(r1)
            return
        L_0x008e:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x005f }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x005f }
            java.lang.String r8 = "unexpected journal header: ["
            r7.<init>(r8)     // Catch:{ all -> 0x005f }
            r7.append(r2)     // Catch:{ all -> 0x005f }
            r7.append(r0)     // Catch:{ all -> 0x005f }
            r7.append(r3)     // Catch:{ all -> 0x005f }
            r7.append(r0)     // Catch:{ all -> 0x005f }
            r7.append(r5)     // Catch:{ all -> 0x005f }
            r7.append(r0)     // Catch:{ all -> 0x005f }
            r7.append(r6)     // Catch:{ all -> 0x005f }
            java.lang.String r0 = "]"
            r7.append(r0)     // Catch:{ all -> 0x005f }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x005f }
            r4.<init>(r0)     // Catch:{ all -> 0x005f }
            throw r4     // Catch:{ all -> 0x005f }
        L_0x00b9:
            com.bytedance.sdk.component.utils.nO.Is(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Eq():void");
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    public synchronized void eV() throws IOException {
        BufferedWriter bufferedWriter;
        try {
            Writer writer = this.eAq;
            if (writer != null) {
                writer.close();
            }
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.rJU), EM.Is));
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.Da));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.nO));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (vDE next : this.vZ.values()) {
                if (next.eV != null) {
                    bufferedWriter.write("DIRTY " + next.vDE + 10);
                } else {
                    bufferedWriter.write("CLEAN " + next.vDE + next.Is() + 10);
                }
            }
            bufferedWriter.close();
            if (this.eV.exists()) {
                Is(this.eV, this.bTR, true);
            }
            Is(this.rJU, this.eV, false);
            this.bTR.delete();
            this.eAq = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.eV, true), EM.Is));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        } finally {
        }
    }

    /* access modifiers changed from: private */
    public boolean rJU() {
        int i = this.Bm;
        return i >= 2000 && i >= this.vZ.size();
    }

    public C0054Is vDE(String str) throws IOException {
        return Is(str, -1);
    }

    public void vDE() throws IOException {
        close();
        EM.Is(this.EM);
    }

    public static Is Is(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    Is(file2, file3, false);
                }
            }
            Is is = new Is(file, i, i2, j, executorService);
            if (is.eV.exists()) {
                try {
                    is.Eq();
                    is.EM();
                    return is;
                } catch (IOException e) {
                    Log.w("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                    is.vDE();
                }
            }
            file.mkdirs();
            Is is2 = new Is(file, i, i2, j, executorService);
            is2.eV();
            return is2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0087, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0089, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean Eq(java.lang.String r7) throws java.io.IOException {
        /*
            r6 = this;
            monitor-enter(r6)
            r6.bTR()     // Catch:{ all -> 0x003e }
            r6.eV((java.lang.String) r7)     // Catch:{ all -> 0x003e }
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r0 = r6.vZ     // Catch:{ all -> 0x003e }
            java.lang.Object r0 = r0.get(r7)     // Catch:{ all -> 0x003e }
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r0 = (com.bytedance.sdk.component.eV.Eq.Is.Is.Is.vDE) r0     // Catch:{ all -> 0x003e }
            r1 = 0
            if (r0 == 0) goto L_0x0088
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is r2 = r0.eV     // Catch:{ all -> 0x003e }
            if (r2 == 0) goto L_0x0019
            goto L_0x0088
        L_0x0019:
            int r2 = r6.nO     // Catch:{ all -> 0x003e }
            if (r1 >= r2) goto L_0x0056
            java.io.File r2 = r0.Is((int) r1)     // Catch:{ all -> 0x003e }
            boolean r3 = r2.exists()     // Catch:{ all -> 0x003e }
            if (r3 == 0) goto L_0x0040
            boolean r3 = r2.delete()     // Catch:{ all -> 0x003e }
            if (r3 == 0) goto L_0x002e
            goto L_0x0040
        L_0x002e:
            java.io.IOException r7 = new java.io.IOException     // Catch:{ all -> 0x003e }
            java.lang.String r0 = "failed to delete "
            java.lang.String r1 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x003e }
            java.lang.String r0 = r0.concat(r1)     // Catch:{ all -> 0x003e }
            r7.<init>(r0)     // Catch:{ all -> 0x003e }
            throw r7     // Catch:{ all -> 0x003e }
        L_0x003e:
            r7 = move-exception
            goto L_0x008a
        L_0x0040:
            long r2 = r6.PLq     // Catch:{ all -> 0x003e }
            long[] r4 = r0.Eq     // Catch:{ all -> 0x003e }
            r4 = r4[r1]     // Catch:{ all -> 0x003e }
            long r2 = r2 - r4
            r6.PLq = r2     // Catch:{ all -> 0x003e }
            long[] r2 = r0.Eq     // Catch:{ all -> 0x003e }
            r3 = 0
            r2[r1] = r3     // Catch:{ all -> 0x003e }
            int r1 = r1 + 1
            goto L_0x0019
        L_0x0056:
            int r0 = r6.Bm     // Catch:{ all -> 0x003e }
            r1 = 1
            int r0 = r0 + r1
            r6.Bm = r0     // Catch:{ all -> 0x003e }
            java.io.Writer r0 = r6.eAq     // Catch:{ all -> 0x003e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x003e }
            java.lang.String r3 = "REMOVE "
            r2.<init>(r3)     // Catch:{ all -> 0x003e }
            r2.append(r7)     // Catch:{ all -> 0x003e }
            r3 = 10
            r2.append(r3)     // Catch:{ all -> 0x003e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x003e }
            r0.append(r2)     // Catch:{ all -> 0x003e }
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r0 = r6.vZ     // Catch:{ all -> 0x003e }
            r0.remove(r7)     // Catch:{ all -> 0x003e }
            boolean r7 = r6.rJU()     // Catch:{ all -> 0x003e }
            if (r7 == 0) goto L_0x0086
            java.util.concurrent.ExecutorService r7 = r6.vDE     // Catch:{ all -> 0x003e }
            java.util.concurrent.Callable<java.lang.Void> r0 = r6.uQ     // Catch:{ all -> 0x003e }
            r7.submit(r0)     // Catch:{ all -> 0x003e }
        L_0x0086:
            monitor-exit(r6)
            return r1
        L_0x0088:
            monitor-exit(r6)
            return r1
        L_0x008a:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Eq(java.lang.String):boolean");
    }

    private void EM() throws IOException {
        Is(this.rJU);
        Iterator<vDE> it2 = this.vZ.values().iterator();
        while (it2.hasNext()) {
            vDE next = it2.next();
            int i = 0;
            if (next.eV == null) {
                while (i < this.nO) {
                    this.PLq += next.Eq[i];
                    i++;
                }
            } else {
                C0054Is unused = next.eV = null;
                while (i < this.nO) {
                    Is(next.Is(i));
                    Is(next.vDE(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    private static void Is(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void Is(File file, File file2, boolean z) throws IOException {
        if (z) {
            Is(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void eV(String str) {
        if (!Is.matcher(str).matches()) {
            throw new IllegalArgumentException(OooOOO0.OooO00o("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:33|34|29|28) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r11.Bm++;
        r11.eAq.append("READ " + r12 + 10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0058, code lost:
        if (rJU() == false) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
        r11.vDE.submit(r11.uQ);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0073, code lost:
        return new com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Eq(r11, r12, com.bytedance.sdk.component.eV.Eq.Is.Is.Is.vDE.eV(r0), r8, com.bytedance.sdk.component.eV.Eq.Is.Is.Is.vDE.vDE(r0), (com.bytedance.sdk.component.eV.Eq.Is.Is.Is.AnonymousClass1) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0083, code lost:
        return null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x0074 */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Eq Is(java.lang.String r12) throws java.io.IOException {
        /*
            r11 = this;
            monitor-enter(r11)
            r11.bTR()     // Catch:{ all -> 0x0034 }
            r11.eV((java.lang.String) r12)     // Catch:{ all -> 0x0034 }
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r0 = r11.vZ     // Catch:{ all -> 0x0034 }
            java.lang.Object r0 = r0.get(r12)     // Catch:{ all -> 0x0034 }
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r0 = (com.bytedance.sdk.component.eV.Eq.Is.Is.Is.vDE) r0     // Catch:{ all -> 0x0034 }
            r1 = 0
            if (r0 != 0) goto L_0x0014
            monitor-exit(r11)
            return r1
        L_0x0014:
            boolean r2 = r0.EM     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x001c
            monitor-exit(r11)
            return r1
        L_0x001c:
            int r2 = r11.nO     // Catch:{ all -> 0x0034 }
            java.io.InputStream[] r8 = new java.io.InputStream[r2]     // Catch:{ all -> 0x0034 }
            r2 = 0
            r3 = r2
        L_0x0022:
            int r4 = r11.nO     // Catch:{ FileNotFoundException -> 0x0074 }
            if (r3 >= r4) goto L_0x0036
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0074 }
            java.io.File r5 = r0.Is((int) r3)     // Catch:{ FileNotFoundException -> 0x0074 }
            r4.<init>(r5)     // Catch:{ FileNotFoundException -> 0x0074 }
            r8[r3] = r4     // Catch:{ FileNotFoundException -> 0x0074 }
            int r3 = r3 + 1
            goto L_0x0022
        L_0x0034:
            r12 = move-exception
            goto L_0x0084
        L_0x0036:
            int r1 = r11.Bm     // Catch:{ all -> 0x0034 }
            int r1 = r1 + 1
            r11.Bm = r1     // Catch:{ all -> 0x0034 }
            java.io.Writer r1 = r11.eAq     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            java.lang.String r3 = "READ "
            r2.<init>(r3)     // Catch:{ all -> 0x0034 }
            r2.append(r12)     // Catch:{ all -> 0x0034 }
            r3 = 10
            r2.append(r3)     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0034 }
            r1.append(r2)     // Catch:{ all -> 0x0034 }
            boolean r1 = r11.rJU()     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0061
            java.util.concurrent.ExecutorService r1 = r11.vDE     // Catch:{ all -> 0x0034 }
            java.util.concurrent.Callable<java.lang.Void> r2 = r11.uQ     // Catch:{ all -> 0x0034 }
            r1.submit(r2)     // Catch:{ all -> 0x0034 }
        L_0x0061:
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Eq r1 = new com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Eq     // Catch:{ all -> 0x0034 }
            long r6 = r0.rJU     // Catch:{ all -> 0x0034 }
            long[] r9 = r0.Eq     // Catch:{ all -> 0x0034 }
            r10 = 0
            r3 = r1
            r4 = r11
            r5 = r12
            r3.<init>(r5, r6, r8, r9)     // Catch:{ all -> 0x0034 }
            monitor-exit(r11)
            return r1
        L_0x0074:
            int r12 = r11.nO     // Catch:{ all -> 0x0034 }
            if (r2 >= r12) goto L_0x0082
            r12 = r8[r2]     // Catch:{ all -> 0x0034 }
            if (r12 == 0) goto L_0x0082
            com.bytedance.sdk.component.utils.nO.Is(r12)     // Catch:{ all -> 0x0034 }
            int r2 = r2 + 1
            goto L_0x0074
        L_0x0082:
            monitor-exit(r11)
            return r1
        L_0x0084:
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Is(java.lang.String):com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Eq");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized com.bytedance.sdk.component.eV.Eq.Is.Is.Is.C0054Is Is(java.lang.String r6, long r7) throws java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.bTR()     // Catch:{ all -> 0x0021 }
            r5.eV((java.lang.String) r6)     // Catch:{ all -> 0x0021 }
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r0 = r5.vZ     // Catch:{ all -> 0x0021 }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ all -> 0x0021 }
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r0 = (com.bytedance.sdk.component.eV.Eq.Is.Is.Is.vDE) r0     // Catch:{ all -> 0x0021 }
            r1 = -1
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L_0x0025
            if (r0 == 0) goto L_0x0023
            long r3 = r0.rJU     // Catch:{ all -> 0x0021 }
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x0025
            goto L_0x0023
        L_0x0021:
            r6 = move-exception
            goto L_0x0061
        L_0x0023:
            monitor-exit(r5)
            return r2
        L_0x0025:
            if (r0 != 0) goto L_0x0032
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r0 = new com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE     // Catch:{ all -> 0x0021 }
            r0.<init>(r6)     // Catch:{ all -> 0x0021 }
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r7 = r5.vZ     // Catch:{ all -> 0x0021 }
            r7.put(r6, r0)     // Catch:{ all -> 0x0021 }
            goto L_0x003a
        L_0x0032:
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is r7 = r0.eV     // Catch:{ all -> 0x0021 }
            if (r7 == 0) goto L_0x003a
            monitor-exit(r5)
            return r2
        L_0x003a:
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is r7 = new com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is     // Catch:{ all -> 0x0021 }
            r7.<init>(r0)     // Catch:{ all -> 0x0021 }
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is.C0054Is unused = r0.eV = r7     // Catch:{ all -> 0x0021 }
            java.io.Writer r8 = r5.eAq     // Catch:{ all -> 0x0021 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0021 }
            java.lang.String r1 = "DIRTY "
            r0.<init>(r1)     // Catch:{ all -> 0x0021 }
            r0.append(r6)     // Catch:{ all -> 0x0021 }
            r6 = 10
            r0.append(r6)     // Catch:{ all -> 0x0021 }
            java.lang.String r6 = r0.toString()     // Catch:{ all -> 0x0021 }
            r8.write(r6)     // Catch:{ all -> 0x0021 }
            java.io.Writer r6 = r5.eAq     // Catch:{ all -> 0x0021 }
            r6.flush()     // Catch:{ all -> 0x0021 }
            monitor-exit(r5)
            return r7
        L_0x0061:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Is(java.lang.String, long):com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ff, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void Is(com.bytedance.sdk.component.eV.Eq.Is.Is.Is.C0054Is r10, boolean r11) throws java.io.IOException {
        /*
            r9 = this;
            monitor-enter(r9)
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE r0 = r10.vDE     // Catch:{ all -> 0x0030 }
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is r1 = r0.eV     // Catch:{ all -> 0x0030 }
            if (r1 != r10) goto L_0x0100
            r1 = 0
            if (r11 == 0) goto L_0x0049
            boolean r2 = r0.EM     // Catch:{ all -> 0x0030 }
            if (r2 != 0) goto L_0x0049
            r2 = r1
        L_0x0015:
            int r3 = r9.nO     // Catch:{ all -> 0x0030 }
            if (r2 >= r3) goto L_0x0049
            boolean[] r3 = r10.Eq     // Catch:{ all -> 0x0030 }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x0030 }
            if (r3 == 0) goto L_0x0036
            java.io.File r3 = r0.vDE((int) r2)     // Catch:{ all -> 0x0030 }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0030 }
            if (r3 != 0) goto L_0x0033
            r10.vDE()     // Catch:{ all -> 0x0030 }
            monitor-exit(r9)
            return
        L_0x0030:
            r10 = move-exception
            goto L_0x0106
        L_0x0033:
            int r2 = r2 + 1
            goto L_0x0015
        L_0x0036:
            r10.vDE()     // Catch:{ all -> 0x0030 }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0030 }
            java.lang.String r11 = "Newly created entry didn't create value for index "
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch:{ all -> 0x0030 }
            java.lang.String r11 = r11.concat(r0)     // Catch:{ all -> 0x0030 }
            r10.<init>(r11)     // Catch:{ all -> 0x0030 }
            throw r10     // Catch:{ all -> 0x0030 }
        L_0x0049:
            int r10 = r9.nO     // Catch:{ all -> 0x0030 }
            if (r1 >= r10) goto L_0x007d
            java.io.File r10 = r0.vDE((int) r1)     // Catch:{ all -> 0x0030 }
            if (r11 == 0) goto L_0x0077
            boolean r2 = r10.exists()     // Catch:{ all -> 0x0030 }
            if (r2 == 0) goto L_0x007a
            java.io.File r2 = r0.Is((int) r1)     // Catch:{ all -> 0x0030 }
            r10.renameTo(r2)     // Catch:{ all -> 0x0030 }
            long[] r10 = r0.Eq     // Catch:{ all -> 0x0030 }
            r3 = r10[r1]     // Catch:{ all -> 0x0030 }
            long r5 = r2.length()     // Catch:{ all -> 0x0030 }
            long[] r10 = r0.Eq     // Catch:{ all -> 0x0030 }
            r10[r1] = r5     // Catch:{ all -> 0x0030 }
            long r7 = r9.PLq     // Catch:{ all -> 0x0030 }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.PLq = r7     // Catch:{ all -> 0x0030 }
            goto L_0x007a
        L_0x0077:
            Is((java.io.File) r10)     // Catch:{ all -> 0x0030 }
        L_0x007a:
            int r1 = r1 + 1
            goto L_0x0049
        L_0x007d:
            int r10 = r9.Bm     // Catch:{ all -> 0x0030 }
            r1 = 1
            int r10 = r10 + r1
            r9.Bm = r10     // Catch:{ all -> 0x0030 }
            r10 = 0
            com.bytedance.sdk.component.eV.Eq.Is.Is.Is.C0054Is unused = r0.eV = r10     // Catch:{ all -> 0x0030 }
            boolean r10 = r0.EM     // Catch:{ all -> 0x0030 }
            r10 = r10 | r11
            r2 = 10
            if (r10 == 0) goto L_0x00c1
            boolean unused = r0.EM = r1     // Catch:{ all -> 0x0030 }
            java.io.Writer r10 = r9.eAq     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = "CLEAN "
            r1.<init>(r3)     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r0.vDE     // Catch:{ all -> 0x0030 }
            r1.append(r3)     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r0.Is()     // Catch:{ all -> 0x0030 }
            r1.append(r3)     // Catch:{ all -> 0x0030 }
            r1.append(r2)     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0030 }
            r10.write(r1)     // Catch:{ all -> 0x0030 }
            if (r11 == 0) goto L_0x00e4
            long r10 = r9.YWK     // Catch:{ all -> 0x0030 }
            r1 = 1
            long r1 = r1 + r10
            r9.YWK = r1     // Catch:{ all -> 0x0030 }
            long unused = r0.rJU = r10     // Catch:{ all -> 0x0030 }
            goto L_0x00e4
        L_0x00c1:
            java.util.LinkedHashMap<java.lang.String, com.bytedance.sdk.component.eV.Eq.Is.Is.Is$vDE> r10 = r9.vZ     // Catch:{ all -> 0x0030 }
            java.lang.String r11 = r0.vDE     // Catch:{ all -> 0x0030 }
            r10.remove(r11)     // Catch:{ all -> 0x0030 }
            java.io.Writer r10 = r9.eAq     // Catch:{ all -> 0x0030 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0030 }
            java.lang.String r1 = "REMOVE "
            r11.<init>(r1)     // Catch:{ all -> 0x0030 }
            java.lang.String r0 = r0.vDE     // Catch:{ all -> 0x0030 }
            r11.append(r0)     // Catch:{ all -> 0x0030 }
            r11.append(r2)     // Catch:{ all -> 0x0030 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0030 }
            r10.write(r11)     // Catch:{ all -> 0x0030 }
        L_0x00e4:
            java.io.Writer r10 = r9.eAq     // Catch:{ all -> 0x0030 }
            r10.flush()     // Catch:{ all -> 0x0030 }
            long r10 = r9.PLq     // Catch:{ all -> 0x0030 }
            long r0 = r9.VH     // Catch:{ all -> 0x0030 }
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L_0x00f7
            boolean r10 = r9.rJU()     // Catch:{ all -> 0x0030 }
            if (r10 == 0) goto L_0x00fe
        L_0x00f7:
            java.util.concurrent.ExecutorService r10 = r9.vDE     // Catch:{ all -> 0x0030 }
            java.util.concurrent.Callable<java.lang.Void> r11 = r9.uQ     // Catch:{ all -> 0x0030 }
            r10.submit(r11)     // Catch:{ all -> 0x0030 }
        L_0x00fe:
            monitor-exit(r9)
            return
        L_0x0100:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0030 }
            r10.<init>()     // Catch:{ all -> 0x0030 }
            throw r10     // Catch:{ all -> 0x0030 }
        L_0x0106:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.Eq.Is.Is.Is.Is(com.bytedance.sdk.component.eV.Eq.Is.Is.Is$Is, boolean):void");
    }

    public synchronized void Is() throws IOException {
        bTR();
        Da();
        this.eAq.flush();
    }
}
