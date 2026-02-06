package oOOO0O0O.o0O00;

import android.os.StrictMode;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.moloco.sdk.acm.db.R7N8DF4OVS;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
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

public final class BsUTWEAMAI implements Closeable {
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    private final int appVersion;
    private final Callable<Void> cleanupCallable = new R7N8DF4OVS(this, 3);
    /* access modifiers changed from: private */
    public final File directory;
    private final File journalFile;
    private final File journalFileBackup;
    private final File journalFileTmp;
    /* access modifiers changed from: private */
    public Writer journalWriter;
    private final LinkedHashMap<String, eyd3OXAZgV> lruEntries = new LinkedHashMap<>(0, 0.75f, true);
    private long maxSize;
    private long nextSequenceNumber = 0;
    public final ThreadPoolExecutor o0000OO0 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new Object());
    /* access modifiers changed from: private */
    public int redundantOpCount;
    private long size = 0;
    /* access modifiers changed from: private */
    public final int valueCount;

    /* JADX WARNING: type inference failed for: r15v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public BsUTWEAMAI(File file, long j) {
        File file2 = file;
        this.directory = file2;
        this.appVersion = 1;
        this.journalFile = new File(file2, "journal");
        this.journalFileTmp = new File(file2, "journal.tmp");
        this.journalFileBackup = new File(file2, "journal.bkp");
        this.valueCount = 1;
        this.maxSize = j;
    }

    public static void OooO0oo(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void OooOOO(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void OooOOoo(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static BsUTWEAMAI Oooo000(File file, long j) {
        if (j > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    o000oOoO(file2, file3, false);
                }
            }
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(file, j);
            if (bsUTWEAMAI.journalFile.exists()) {
                try {
                    bsUTWEAMAI.Oooo0o0();
                    bsUTWEAMAI.Oooo00O();
                    return bsUTWEAMAI;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    bsUTWEAMAI.close();
                    SJowARcXwM.HISPj7KHQ7(bsUTWEAMAI.directory);
                }
            }
            file.mkdirs();
            BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(file, j);
            bsUTWEAMAI2.OoooO00();
            return bsUTWEAMAI2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OyIbF7L6XB(oOOO0O0O.o0O00.BsUTWEAMAI r9, oOOO0O0O.o0O00.Wja3o2vx62 r10, boolean r11) {
        /*
            monitor-enter(r9)
            oOOO0O0O.o0O00.eyd3OXAZgV r0 = r10.entry     // Catch:{ all -> 0x0031 }
            oOOO0O0O.o0O00.Wja3o2vx62 r1 = r0.currentEditor     // Catch:{ all -> 0x0031 }
            if (r1 != r10) goto L_0x010c
            r1 = 0
            if (r11 == 0) goto L_0x0051
            boolean r2 = r0.readable     // Catch:{ all -> 0x0031 }
            if (r2 != 0) goto L_0x0051
            r2 = r1
        L_0x0015:
            int r3 = r9.valueCount     // Catch:{ all -> 0x0031 }
            if (r2 >= r3) goto L_0x0051
            boolean[] r3 = r10.written     // Catch:{ all -> 0x0031 }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x0031 }
            if (r3 == 0) goto L_0x0037
            java.io.File[] r3 = r0.Wja3o2vx62     // Catch:{ all -> 0x0031 }
            r3 = r3[r2]     // Catch:{ all -> 0x0031 }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x0031 }
            if (r3 != 0) goto L_0x0034
            r10.HISPj7KHQ7()     // Catch:{ all -> 0x0031 }
            monitor-exit(r9)
            goto L_0x010b
        L_0x0031:
            r10 = move-exception
            goto L_0x0112
        L_0x0034:
            int r2 = r2 + 1
            goto L_0x0015
        L_0x0037:
            r10.HISPj7KHQ7()     // Catch:{ all -> 0x0031 }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0031 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x0031 }
            r11.<init>()     // Catch:{ all -> 0x0031 }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x0031 }
            r11.append(r2)     // Catch:{ all -> 0x0031 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0031 }
            r10.<init>(r11)     // Catch:{ all -> 0x0031 }
            throw r10     // Catch:{ all -> 0x0031 }
        L_0x0051:
            int r10 = r9.valueCount     // Catch:{ all -> 0x0031 }
            if (r1 >= r10) goto L_0x0085
            java.io.File[] r10 = r0.Wja3o2vx62     // Catch:{ all -> 0x0031 }
            r10 = r10[r1]     // Catch:{ all -> 0x0031 }
            if (r11 == 0) goto L_0x007f
            boolean r2 = r10.exists()     // Catch:{ all -> 0x0031 }
            if (r2 == 0) goto L_0x0082
            java.io.File[] r2 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0031 }
            r2 = r2[r1]     // Catch:{ all -> 0x0031 }
            r10.renameTo(r2)     // Catch:{ all -> 0x0031 }
            long[] r10 = r0.lengths     // Catch:{ all -> 0x0031 }
            r3 = r10[r1]     // Catch:{ all -> 0x0031 }
            long r5 = r2.length()     // Catch:{ all -> 0x0031 }
            long[] r10 = r0.lengths     // Catch:{ all -> 0x0031 }
            r10[r1] = r5     // Catch:{ all -> 0x0031 }
            long r7 = r9.size     // Catch:{ all -> 0x0031 }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.size = r7     // Catch:{ all -> 0x0031 }
            goto L_0x0082
        L_0x007f:
            OooOOO(r10)     // Catch:{ all -> 0x0031 }
        L_0x0082:
            int r1 = r1 + 1
            goto L_0x0051
        L_0x0085:
            int r10 = r9.redundantOpCount     // Catch:{ all -> 0x0031 }
            int r10 = r10 + 1
            r9.redundantOpCount = r10     // Catch:{ all -> 0x0031 }
            r10 = 0
            r0.currentEditor = r10     // Catch:{ all -> 0x0031 }
            boolean r10 = r0.readable     // Catch:{ all -> 0x0031 }
            r10 = r10 | r11
            r1 = 10
            r2 = 32
            if (r10 == 0) goto L_0x00cd
            r0.readable = true     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            java.lang.String r3 = "CLEAN"
            r10.append(r3)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            r10.append(r2)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            java.lang.String r2 = r0.key     // Catch:{ all -> 0x0031 }
            r10.append(r2)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            java.lang.String r2 = r0.OooO00o()     // Catch:{ all -> 0x0031 }
            r10.append(r2)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            r10.append(r1)     // Catch:{ all -> 0x0031 }
            if (r11 == 0) goto L_0x00f0
            long r10 = r9.nextSequenceNumber     // Catch:{ all -> 0x0031 }
            r1 = 1
            long r1 = r1 + r10
            r9.nextSequenceNumber = r1     // Catch:{ all -> 0x0031 }
            r0.sequenceNumber = r10     // Catch:{ all -> 0x0031 }
            goto L_0x00f0
        L_0x00cd:
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o0O00.eyd3OXAZgV> r10 = r9.lruEntries     // Catch:{ all -> 0x0031 }
            java.lang.String r11 = r0.key     // Catch:{ all -> 0x0031 }
            r10.remove(r11)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            java.lang.String r11 = "REMOVE"
            r10.append(r11)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            r10.append(r2)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            java.lang.String r11 = r0.key     // Catch:{ all -> 0x0031 }
            r10.append(r11)     // Catch:{ all -> 0x0031 }
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            r10.append(r1)     // Catch:{ all -> 0x0031 }
        L_0x00f0:
            java.io.Writer r10 = r9.journalWriter     // Catch:{ all -> 0x0031 }
            OooOOoo(r10)     // Catch:{ all -> 0x0031 }
            long r10 = r9.size     // Catch:{ all -> 0x0031 }
            long r0 = r9.maxSize     // Catch:{ all -> 0x0031 }
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L_0x0103
            boolean r10 = r9.OooOoOO()     // Catch:{ all -> 0x0031 }
            if (r10 == 0) goto L_0x010a
        L_0x0103:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.o0000OO0     // Catch:{ all -> 0x0031 }
            java.util.concurrent.Callable<java.lang.Void> r11 = r9.cleanupCallable     // Catch:{ all -> 0x0031 }
            r10.submit(r11)     // Catch:{ all -> 0x0031 }
        L_0x010a:
            monitor-exit(r9)
        L_0x010b:
            return
        L_0x010c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0031 }
            r10.<init>()     // Catch:{ all -> 0x0031 }
            throw r10     // Catch:{ all -> 0x0031 }
        L_0x0112:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00.BsUTWEAMAI.OyIbF7L6XB(oOOO0O0O.o0O00.BsUTWEAMAI, oOOO0O0O.o0O00.Wja3o2vx62, boolean):void");
    }

    public static void o000oOoO(File file, File file2, boolean z) {
        if (z) {
            OooOOO(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final Wja3o2vx62 OooOOOo(String str) {
        synchronized (this) {
            try {
                if (this.journalWriter != null) {
                    eyd3OXAZgV eyd3oxazgv = this.lruEntries.get(str);
                    if (eyd3oxazgv == null) {
                        eyd3oxazgv = new eyd3OXAZgV(this, str);
                        this.lruEntries.put(str, eyd3oxazgv);
                    } else if (eyd3oxazgv.currentEditor != null) {
                        return null;
                    }
                    Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this, eyd3oxazgv);
                    eyd3oxazgv.currentEditor = wja3o2vx62;
                    this.journalWriter.append(DIRTY);
                    this.journalWriter.append(' ');
                    this.journalWriter.append(str);
                    this.journalWriter.append(10);
                    OooOOoo(this.journalWriter);
                    return wja3o2vx62;
                }
                throw new IllegalStateException("cache is closed");
            } finally {
            }
        }
    }

    public final synchronized DxDJysLV5r OooOo0o(String str) {
        if (this.journalWriter != null) {
            eyd3OXAZgV eyd3oxazgv = this.lruEntries.get(str);
            if (eyd3oxazgv == null) {
                return null;
            }
            if (!eyd3oxazgv.readable) {
                return null;
            }
            for (File exists : eyd3oxazgv.HISPj7KHQ7) {
                if (!exists.exists()) {
                    return null;
                }
            }
            this.redundantOpCount++;
            this.journalWriter.append(READ);
            this.journalWriter.append(' ');
            this.journalWriter.append(str);
            this.journalWriter.append(10);
            if (OooOoOO()) {
                this.o0000OO0.submit(this.cleanupCallable);
            }
            return new DxDJysLV5r(str, eyd3oxazgv.sequenceNumber, eyd3oxazgv.HISPj7KHQ7, eyd3oxazgv.lengths);
        }
        throw new IllegalStateException("cache is closed");
    }

    public final boolean OooOoOO() {
        int i = this.redundantOpCount;
        return i >= 2000 && i >= this.lruEntries.size();
    }

    public final void Oooo00O() {
        OooOOO(this.journalFileTmp);
        Iterator<eyd3OXAZgV> it2 = this.lruEntries.values().iterator();
        while (it2.hasNext()) {
            eyd3OXAZgV next = it2.next();
            int i = 0;
            if (next.currentEditor == null) {
                while (i < this.valueCount) {
                    this.size += next.lengths[i];
                    i++;
                }
            } else {
                next.currentEditor = null;
                while (i < this.valueCount) {
                    OooOOO(next.HISPj7KHQ7[i]);
                    OooOOO(next.Wja3o2vx62[i]);
                    i++;
                }
                it2.remove();
            }
        }
    }

    public final void Oooo0o(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(REMOVE)) {
                    this.lruEntries.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            eyd3OXAZgV eyd3oxazgv = this.lruEntries.get(str2);
            if (eyd3oxazgv == null) {
                eyd3oxazgv = new eyd3OXAZgV(this, str2);
                this.lruEntries.put(str2, eyd3oxazgv);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(CLEAN)) {
                String[] split = str.substring(indexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                eyd3oxazgv.readable = true;
                eyd3oxazgv.currentEditor = null;
                eyd3OXAZgV.OyIbF7L6XB(eyd3oxazgv, split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(DIRTY)) {
                eyd3oxazgv.currentEditor = new Wja3o2vx62(this, eyd3oxazgv);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(READ)) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:17|18|(1:20)(1:21)|22|23|36) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r10.redundantOpCount = r1 - r10.lruEntries.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0070, code lost:
        if (r3.eyd3OXAZgV() != false) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0072, code lost:
        OoooO00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0076, code lost:
        r10.journalWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r10.journalFile, true), oOOO0O0O.o0O00.SJowARcXwM.HISPj7KHQ7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0090, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0063 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:27:0x0091=Splitter:B:27:0x0091, B:17:0x0063=Splitter:B:17:0x0063} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0o0() {
        /*
            r10 = this;
            r0 = 1
            java.lang.String r1 = ", "
            java.lang.String r2 = "unexpected journal header: ["
            oOOO0O0O.o0O00.cWbN6pumKk r3 = new oOOO0O0O.o0O00.cWbN6pumKk
            java.io.FileInputStream r4 = new java.io.FileInputStream
            java.io.File r5 = r10.journalFile
            r4.<init>(r5)
            java.nio.charset.Charset r5 = oOOO0O0O.o0O00.SJowARcXwM.HISPj7KHQ7
            r3.<init>(r4)
            java.lang.String r4 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0061 }
            java.lang.String r5 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0061 }
            java.lang.String r7 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = "libcore.io.DiskLruCache"
            boolean r9 = r9.equals(r4)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x0091
            java.lang.String r9 = "1"
            boolean r9 = r9.equals(r5)     // Catch:{ all -> 0x0061 }
            if (r9 == 0) goto L_0x0091
            int r9 = r10.appVersion     // Catch:{ all -> 0x0061 }
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch:{ all -> 0x0061 }
            boolean r6 = r9.equals(r6)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x0091
            int r6 = r10.valueCount     // Catch:{ all -> 0x0061 }
            java.lang.String r6 = java.lang.Integer.toString(r6)     // Catch:{ all -> 0x0061 }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x0091
            java.lang.String r6 = ""
            boolean r6 = r6.equals(r8)     // Catch:{ all -> 0x0061 }
            if (r6 == 0) goto L_0x0091
            r1 = 0
        L_0x0058:
            java.lang.String r2 = r3.DxDJysLV5r()     // Catch:{ EOFException -> 0x0063 }
            r10.Oooo0o(r2)     // Catch:{ EOFException -> 0x0063 }
            int r1 = r1 + r0
            goto L_0x0058
        L_0x0061:
            r0 = move-exception
            goto L_0x00ba
        L_0x0063:
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o0O00.eyd3OXAZgV> r2 = r10.lruEntries     // Catch:{ all -> 0x0061 }
            int r2 = r2.size()     // Catch:{ all -> 0x0061 }
            int r1 = r1 - r2
            r10.redundantOpCount = r1     // Catch:{ all -> 0x0061 }
            boolean r1 = r3.eyd3OXAZgV()     // Catch:{ all -> 0x0061 }
            if (r1 == 0) goto L_0x0076
            r10.OoooO00()     // Catch:{ all -> 0x0061 }
            goto L_0x008b
        L_0x0076:
            java.io.BufferedWriter r1 = new java.io.BufferedWriter     // Catch:{ all -> 0x0061 }
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x0061 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x0061 }
            java.io.File r5 = r10.journalFile     // Catch:{ all -> 0x0061 }
            r4.<init>(r5, r0)     // Catch:{ all -> 0x0061 }
            java.nio.charset.Charset r0 = oOOO0O0O.o0O00.SJowARcXwM.HISPj7KHQ7     // Catch:{ all -> 0x0061 }
            r2.<init>(r4, r0)     // Catch:{ all -> 0x0061 }
            r1.<init>(r2)     // Catch:{ all -> 0x0061 }
            r10.journalWriter = r1     // Catch:{ all -> 0x0061 }
        L_0x008b:
            r3.close()     // Catch:{ RuntimeException -> 0x008f, Exception -> 0x008e }
        L_0x008e:
            return
        L_0x008f:
            r0 = move-exception
            throw r0
        L_0x0091:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0061 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0061 }
            r6.<init>(r2)     // Catch:{ all -> 0x0061 }
            r6.append(r4)     // Catch:{ all -> 0x0061 }
            r6.append(r1)     // Catch:{ all -> 0x0061 }
            r6.append(r5)     // Catch:{ all -> 0x0061 }
            r6.append(r1)     // Catch:{ all -> 0x0061 }
            r6.append(r7)     // Catch:{ all -> 0x0061 }
            r6.append(r1)     // Catch:{ all -> 0x0061 }
            r6.append(r8)     // Catch:{ all -> 0x0061 }
            java.lang.String r1 = "]"
            r6.append(r1)     // Catch:{ all -> 0x0061 }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x0061 }
            r0.<init>(r1)     // Catch:{ all -> 0x0061 }
            throw r0     // Catch:{ all -> 0x0061 }
        L_0x00ba:
            r3.close()     // Catch:{ RuntimeException -> 0x00be, Exception -> 0x00bd }
        L_0x00bd:
            throw r0
        L_0x00be:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00.BsUTWEAMAI.Oooo0o0():void");
    }

    /* JADX INFO: finally extract failed */
    public final synchronized void OoooO00() {
        BufferedWriter bufferedWriter;
        try {
            Writer writer = this.journalWriter;
            if (writer != null) {
                OooO0oo(writer);
            }
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFileTmp), SJowARcXwM.HISPj7KHQ7));
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.appVersion));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.valueCount));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (eyd3OXAZgV next : this.lruEntries.values()) {
                if (next.currentEditor != null) {
                    bufferedWriter.write("DIRTY " + next.key + 10);
                } else {
                    bufferedWriter.write("CLEAN " + next.key + next.OooO00o() + 10);
                }
            }
            OooO0oo(bufferedWriter);
            if (this.journalFile.exists()) {
                o000oOoO(this.journalFile, this.journalFileBackup, true);
            }
            o000oOoO(this.journalFileTmp, this.journalFile, false);
            this.journalFileBackup.delete();
            this.journalWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFile, true), SJowARcXwM.HISPj7KHQ7));
        } catch (Throwable th) {
            OooO0oo(bufferedWriter);
            throw th;
        } finally {
        }
    }

    public final void OoooOoO() {
        while (this.size > this.maxSize) {
            String str = (String) this.lruEntries.entrySet().iterator().next().getKey();
            synchronized (this) {
                try {
                    if (this.journalWriter != null) {
                        eyd3OXAZgV eyd3oxazgv = this.lruEntries.get(str);
                        if (eyd3oxazgv != null) {
                            if (eyd3oxazgv.currentEditor == null) {
                                for (int i = 0; i < this.valueCount; i++) {
                                    File file = eyd3oxazgv.HISPj7KHQ7[i];
                                    if (file.exists()) {
                                        if (!file.delete()) {
                                            throw new IOException("failed to delete " + file);
                                        }
                                    }
                                    this.size -= eyd3oxazgv.lengths[i];
                                    eyd3oxazgv.lengths[i] = 0;
                                }
                                this.redundantOpCount++;
                                this.journalWriter.append(REMOVE);
                                this.journalWriter.append(' ');
                                this.journalWriter.append(str);
                                this.journalWriter.append(10);
                                this.lruEntries.remove(str);
                                if (OooOoOO()) {
                                    this.o0000OO0.submit(this.cleanupCallable);
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("cache is closed");
                    }
                } finally {
                }
            }
        }
    }

    public final synchronized void close() {
        try {
            if (this.journalWriter != null) {
                Iterator it2 = new ArrayList(this.lruEntries.values()).iterator();
                while (it2.hasNext()) {
                    eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) it2.next();
                    if (eyd3oxazgv.currentEditor != null) {
                        eyd3oxazgv.currentEditor.HISPj7KHQ7();
                    }
                }
                OoooOoO();
                OooO0oo(this.journalWriter);
                this.journalWriter = null;
            }
        } finally {
        }
    }
}
