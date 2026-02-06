package coil.disk;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oOOO0.C3090DxDJysLV5r;
import oOOO0O0O.o00oOOO0.C3094R7N8DF4OVS;
import oOOO0O0O.o00oOOO0.C3097cWbN6pumKk;
import oOOO0O0O.o00oOOO0.C3098eyd3OXAZgV;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8777OooOO0;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements Closeable, Flushable {
    private static final String CLEAN = "CLEAN";
    private static final String DIRTY = "DIRTY";
    private static final Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
    private static final String READ = "READ";
    private static final String REMOVE = "REMOVE";
    public static final /* synthetic */ int o0000OO0 = 0;
    private final int appVersion = 1;
    private final C8365OooOo0 cleanupScope;
    /* access modifiers changed from: private */
    public boolean closed;
    /* access modifiers changed from: private */
    public final C8787OooOo directory;
    /* access modifiers changed from: private */
    public final C3094R7N8DF4OVS fileSystem;
    /* access modifiers changed from: private */
    public boolean hasJournalErrors;
    /* access modifiers changed from: private */
    public boolean initialized;
    private final C8787OooOo journalFile;
    private final C8787OooOo journalFileBackup;
    private final C8787OooOo journalFileTmp;
    /* access modifiers changed from: private */
    public C8769OooO00o journalWriter;
    private final LinkedHashMap<String, C3090DxDJysLV5r> lruEntries;
    private final long maxSize;
    /* access modifiers changed from: private */
    public boolean mostRecentRebuildFailed;
    /* access modifiers changed from: private */
    public boolean mostRecentTrimFailed;
    private int operationsSinceRewrite;
    private long size;
    /* access modifiers changed from: private */
    public final int valueCount = 2;

    /* JADX WARNING: type inference failed for: r4v13, types: [oOOO0O0O.oO0oooOO.OooOO0, oOOO0O0O.o00oOOO0.R7N8DF4OVS] */
    public HISPj7KHQ7(long j, eyd3OXAZgV eyd3oxazgv, C8768OooO oooO, C8787OooOo oooOo) {
        this.directory = oooOo;
        this.maxSize = j;
        if (j > 0) {
            this.journalFile = oooOo.cWbN6pumKk("journal");
            this.journalFileTmp = oooOo.cWbN6pumKk("journal.tmp");
            this.journalFileBackup = oooOo.cWbN6pumKk("journal.bkp");
            this.lruEntries = new LinkedHashMap<>(0, 0.75f, true);
            this.cleanupScope = C6887OooO0oo.HISPj7KHQ7(oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(eyd3oxazgv.limitedParallelism(1), OooO0O0.HISPj7KHQ7()));
            this.fileSystem = new C8777OooOO0(oooO);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(coil.disk.HISPj7KHQ7 r8, oOOO0O0O.o00oOOO0.C3098eyd3OXAZgV r9, boolean r10) {
        /*
            monitor-enter(r8)
            oOOO0O0O.o00oOOO0.DxDJysLV5r r0 = r9.BsUTWEAMAI()     // Catch:{ all -> 0x003d }
            oOOO0O0O.o00oOOO0.eyd3OXAZgV r1 = r0.Wja3o2vx62()     // Catch:{ all -> 0x003d }
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r9)     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0131
            r1 = 0
            if (r10 == 0) goto L_0x00aa
            boolean r2 = r0.SJowARcXwM()     // Catch:{ all -> 0x003d }
            if (r2 != 0) goto L_0x00aa
            int r2 = r8.valueCount     // Catch:{ all -> 0x003d }
            r3 = r1
        L_0x001b:
            if (r3 >= r2) goto L_0x0043
            boolean[] r4 = r9.R7N8DF4OVS()     // Catch:{ all -> 0x003d }
            boolean r4 = r4[r3]     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x0040
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r4 = r8.fileSystem     // Catch:{ all -> 0x003d }
            java.util.ArrayList r5 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x003d }
            java.lang.Object r5 = r5.get(r3)     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooOo r5 = (oOOO0O0O.oO0oooOO.C8787OooOo) r5     // Catch:{ all -> 0x003d }
            boolean r4 = r4.cWbN6pumKk(r5)     // Catch:{ all -> 0x003d }
            if (r4 != 0) goto L_0x0040
            r9.Wja3o2vx62(r1)     // Catch:{ all -> 0x003d }
            monitor-exit(r8)
            goto L_0x0130
        L_0x003d:
            r9 = move-exception
            goto L_0x013d
        L_0x0040:
            int r3 = r3 + 1
            goto L_0x001b
        L_0x0043:
            int r9 = r8.valueCount     // Catch:{ all -> 0x003d }
        L_0x0045:
            if (r1 >= r9) goto L_0x00c0
            java.util.ArrayList r2 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x003d }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooOo r2 = (oOOO0O0O.oO0oooOO.C8787OooOo) r2     // Catch:{ all -> 0x003d }
            java.util.ArrayList r3 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x003d }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooOo r3 = (oOOO0O0O.oO0oooOO.C8787OooOo) r3     // Catch:{ all -> 0x003d }
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r4 = r8.fileSystem     // Catch:{ all -> 0x003d }
            boolean r4 = r4.cWbN6pumKk(r2)     // Catch:{ all -> 0x003d }
            if (r4 == 0) goto L_0x0069
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r4 = r8.fileSystem     // Catch:{ all -> 0x003d }
            r4.Wja3o2vx62(r2, r3)     // Catch:{ all -> 0x003d }
            goto L_0x0082
        L_0x0069:
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r2 = r8.fileSystem     // Catch:{ all -> 0x003d }
            java.util.ArrayList r4 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x003d }
            java.lang.Object r4 = r4.get(r1)     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooOo r4 = (oOOO0O0O.oO0oooOO.C8787OooOo) r4     // Catch:{ all -> 0x003d }
            boolean r5 = r2.cWbN6pumKk(r4)     // Catch:{ all -> 0x003d }
            if (r5 != 0) goto L_0x0082
            oOOO0O0O.oO0oooOO.OooOooO r2 = r2.OooO0o0(r4)     // Catch:{ all -> 0x003d }
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r2)     // Catch:{ all -> 0x003d }
        L_0x0082:
            long[] r2 = r0.BsUTWEAMAI()     // Catch:{ all -> 0x003d }
            r4 = r2[r1]     // Catch:{ all -> 0x003d }
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r2 = r8.fileSystem     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooO0oo r2 = r2.OooO00o(r3)     // Catch:{ all -> 0x003d }
            java.lang.Long r2 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x003d }
            if (r2 == 0) goto L_0x0099
            long r2 = r2.longValue()     // Catch:{ all -> 0x003d }
            goto L_0x009b
        L_0x0099:
            r2 = 0
        L_0x009b:
            long[] r6 = r0.BsUTWEAMAI()     // Catch:{ all -> 0x003d }
            r6[r1] = r2     // Catch:{ all -> 0x003d }
            long r6 = r8.size     // Catch:{ all -> 0x003d }
            long r6 = r6 - r4
            long r6 = r6 + r2
            r8.size = r6     // Catch:{ all -> 0x003d }
            int r1 = r1 + 1
            goto L_0x0045
        L_0x00aa:
            int r9 = r8.valueCount     // Catch:{ all -> 0x003d }
        L_0x00ac:
            if (r1 >= r9) goto L_0x00c0
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r2 = r8.fileSystem     // Catch:{ all -> 0x003d }
            java.util.ArrayList r3 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x003d }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooOo r3 = (oOOO0O0O.oO0oooOO.C8787OooOo) r3     // Catch:{ all -> 0x003d }
            r2.R7N8DF4OVS(r3)     // Catch:{ all -> 0x003d }
            int r1 = r1 + 1
            goto L_0x00ac
        L_0x00c0:
            r9 = 0
            r0.OyIbF7L6XB(r9)     // Catch:{ all -> 0x003d }
            boolean r9 = r0.SJowARcXwM()     // Catch:{ all -> 0x003d }
            if (r9 == 0) goto L_0x00cf
            r8.o0Oo0oo(r0)     // Catch:{ all -> 0x003d }
            monitor-exit(r8)
            goto L_0x0130
        L_0x00cf:
            int r9 = r8.operationsSinceRewrite     // Catch:{ all -> 0x003d }
            int r9 = r9 + 1
            r8.operationsSinceRewrite = r9     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooO00o r9 = r8.journalWriter     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ all -> 0x003d }
            r1 = 10
            r2 = 32
            if (r10 != 0) goto L_0x0103
            boolean r10 = r0.cWbN6pumKk()     // Catch:{ all -> 0x003d }
            if (r10 == 0) goto L_0x00e7
            goto L_0x0103
        L_0x00e7:
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o00oOOO0.DxDJysLV5r> r10 = r8.lruEntries     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r0.DxDJysLV5r()     // Catch:{ all -> 0x003d }
            r10.remove(r3)     // Catch:{ all -> 0x003d }
            java.lang.String r10 = "REMOVE"
            r9.OooOoO(r10)     // Catch:{ all -> 0x003d }
            r9.writeByte(r2)     // Catch:{ all -> 0x003d }
            java.lang.String r10 = r0.DxDJysLV5r()     // Catch:{ all -> 0x003d }
            r9.OooOoO(r10)     // Catch:{ all -> 0x003d }
            r9.writeByte(r1)     // Catch:{ all -> 0x003d }
            goto L_0x011b
        L_0x0103:
            r0.OooO0OO()     // Catch:{ all -> 0x003d }
            java.lang.String r10 = "CLEAN"
            r9.OooOoO(r10)     // Catch:{ all -> 0x003d }
            r9.writeByte(r2)     // Catch:{ all -> 0x003d }
            java.lang.String r10 = r0.DxDJysLV5r()     // Catch:{ all -> 0x003d }
            r9.OooOoO(r10)     // Catch:{ all -> 0x003d }
            r0.OooO0o(r9)     // Catch:{ all -> 0x003d }
            r9.writeByte(r1)     // Catch:{ all -> 0x003d }
        L_0x011b:
            r9.flush()     // Catch:{ all -> 0x003d }
            long r9 = r8.size     // Catch:{ all -> 0x003d }
            long r0 = r8.maxSize     // Catch:{ all -> 0x003d }
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 > 0) goto L_0x012c
            boolean r9 = r8.Oooo0o()     // Catch:{ all -> 0x003d }
            if (r9 == 0) goto L_0x012f
        L_0x012c:
            r8.OoooO00()     // Catch:{ all -> 0x003d }
        L_0x012f:
            monitor-exit(r8)
        L_0x0130:
            return
        L_0x0131:
            java.lang.String r9 = "Check failed."
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x003d }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x003d }
            r10.<init>(r9)     // Catch:{ all -> 0x003d }
            throw r10     // Catch:{ all -> 0x003d }
        L_0x013d:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.disk.HISPj7KHQ7.Wja3o2vx62(coil.disk.HISPj7KHQ7, oOOO0O0O.o00oOOO0.eyd3OXAZgV, boolean):void");
    }

    public static void o000000(String str) {
        if (!LEGAL_KEY_PATTERN.matches(str)) {
            throw new IllegalArgumentException(OooOOO0.eyd3OXAZgV('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final void OooOoOO() {
        if (!(!this.closed)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    public final synchronized C3098eyd3OXAZgV Oooo000(String str) {
        OooOoOO();
        o000000(str);
        Oooo0o0();
        C3090DxDJysLV5r dxDJysLV5r = this.lruEntries.get(str);
        if ((dxDJysLV5r != null ? dxDJysLV5r.Wja3o2vx62() : null) != null) {
            return null;
        }
        if (dxDJysLV5r != null) {
            if (dxDJysLV5r.R7N8DF4OVS() != 0) {
                return null;
            }
        }
        if (!this.mostRecentTrimFailed) {
            if (!this.mostRecentRebuildFailed) {
                C8769OooO00o oooO00o = this.journalWriter;
                C8255OooO0o0.OooOO0(oooO00o);
                oooO00o.OooOoO(DIRTY);
                oooO00o.writeByte(32);
                oooO00o.OooOoO(str);
                oooO00o.writeByte(10);
                oooO00o.flush();
                if (this.hasJournalErrors) {
                    return null;
                }
                if (dxDJysLV5r == null) {
                    dxDJysLV5r = new C3090DxDJysLV5r(this, str);
                    this.lruEntries.put(str, dxDJysLV5r);
                }
                C3098eyd3OXAZgV eyd3oxazgv = new C3098eyd3OXAZgV(this, dxDJysLV5r);
                dxDJysLV5r.OyIbF7L6XB(eyd3oxazgv);
                return eyd3oxazgv;
            }
        }
        OoooO00();
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0045, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0047, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized oOOO0O0O.o00oOOO0.C3089BsUTWEAMAI Oooo00O(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            r3.OooOoOO()     // Catch:{ all -> 0x0042 }
            o000000(r4)     // Catch:{ all -> 0x0042 }
            r3.Oooo0o0()     // Catch:{ all -> 0x0042 }
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o00oOOO0.DxDJysLV5r> r0 = r3.lruEntries     // Catch:{ all -> 0x0042 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.o00oOOO0.DxDJysLV5r r0 = (oOOO0O0O.o00oOOO0.C3090DxDJysLV5r) r0     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0046
            oOOO0O0O.o00oOOO0.BsUTWEAMAI r0 = r0.OooO0o0()     // Catch:{ all -> 0x0042 }
            if (r0 != 0) goto L_0x001b
            goto L_0x0046
        L_0x001b:
            int r1 = r3.operationsSinceRewrite     // Catch:{ all -> 0x0042 }
            int r1 = r1 + 1
            r3.operationsSinceRewrite = r1     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oooOO.OooO00o r1 = r3.journalWriter     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ all -> 0x0042 }
            java.lang.String r2 = "READ"
            r1.OooOoO(r2)     // Catch:{ all -> 0x0042 }
            r2 = 32
            r1.writeByte(r2)     // Catch:{ all -> 0x0042 }
            r1.OooOoO(r4)     // Catch:{ all -> 0x0042 }
            r4 = 10
            r1.writeByte(r4)     // Catch:{ all -> 0x0042 }
            boolean r4 = r3.Oooo0o()     // Catch:{ all -> 0x0042 }
            if (r4 == 0) goto L_0x0044
            r3.OoooO00()     // Catch:{ all -> 0x0042 }
            goto L_0x0044
        L_0x0042:
            r4 = move-exception
            goto L_0x0049
        L_0x0044:
            monitor-exit(r3)
            return r0
        L_0x0046:
            monitor-exit(r3)
            r4 = 0
            return r4
        L_0x0049:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.disk.HISPj7KHQ7.Oooo00O(java.lang.String):oOOO0O0O.o00oOOO0.BsUTWEAMAI");
    }

    public final boolean Oooo0o() {
        return this.operationsSinceRewrite >= 2000;
    }

    public final synchronized void Oooo0o0() {
        try {
            if (!this.initialized) {
                this.fileSystem.R7N8DF4OVS(this.journalFileTmp);
                if (this.fileSystem.cWbN6pumKk(this.journalFileBackup)) {
                    if (this.fileSystem.cWbN6pumKk(this.journalFile)) {
                        this.fileSystem.R7N8DF4OVS(this.journalFileBackup);
                    } else {
                        this.fileSystem.Wja3o2vx62(this.journalFileBackup, this.journalFile);
                    }
                }
                if (this.fileSystem.cWbN6pumKk(this.journalFile)) {
                    o00ooo();
                    OoooOoO();
                    this.initialized = true;
                    return;
                }
                o00000o0();
                this.initialized = true;
            }
        } catch (IOException unused) {
            close();
            C5505OooOOO0.Oooooo(this.directory, this.fileSystem);
            this.closed = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void OoooO00() {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.cleanupScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new DiskLruCache$launchCleanup$1(this, (C9872eyd3OXAZgV<? super DiskLruCache$launchCleanup$1>) null), 3);
    }

    public final void OoooOoO() {
        Iterator<C3090DxDJysLV5r> it2 = this.lruEntries.values().iterator();
        long j = 0;
        while (it2.hasNext()) {
            C3090DxDJysLV5r next = it2.next();
            int i = 0;
            if (next.Wja3o2vx62() == null) {
                int i2 = this.valueCount;
                while (i < i2) {
                    j += next.BsUTWEAMAI()[i];
                    i++;
                }
            } else {
                next.OyIbF7L6XB((C3098eyd3OXAZgV) null);
                int i3 = this.valueCount;
                while (i < i3) {
                    this.fileSystem.R7N8DF4OVS((C8787OooOo) next.HISPj7KHQ7().get(i));
                    this.fileSystem.R7N8DF4OVS((C8787OooOo) next.eyd3OXAZgV().get(i));
                    i++;
                }
                it2.remove();
            }
        }
        this.size = j;
    }

    public final synchronized void close() {
        try {
            if (this.initialized) {
                if (!this.closed) {
                    Object[] array = this.lruEntries.values().toArray(new C3090DxDJysLV5r[0]);
                    C8255OooO0o0.OooOO0O(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    for (C3090DxDJysLV5r Wja3o2vx62 : (C3090DxDJysLV5r[]) array) {
                        C3098eyd3OXAZgV Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62();
                        if (Wja3o2vx622 != null) {
                            Wja3o2vx622.eyd3OXAZgV();
                        }
                    }
                    o0O0O00();
                    C6887OooO0oo.OooO0oo(this.cleanupScope, (CancellationException) null);
                    C8769OooO00o oooO00o = this.journalWriter;
                    C8255OooO0o0.OooOO0(oooO00o);
                    oooO00o.close();
                    this.journalWriter = null;
                    this.closed = true;
                    return;
                }
            }
            this.closed = true;
        } finally {
        }
    }

    public final synchronized void flush() {
        if (this.initialized) {
            OooOoOO();
            o0O0O00();
            C8769OooO00o oooO00o = this.journalWriter;
            C8255OooO0o0.OooOO0(oooO00o);
            oooO00o.flush();
        }
    }

    public final synchronized void o00000o0() {
        Throwable th;
        Unit unit;
        try {
            C8769OooO00o oooO00o = this.journalWriter;
            if (oooO00o != null) {
                oooO00o.close();
            }
            C8792OooOoO OooO0OO = SJowARcXwM.OooO0OO(this.fileSystem.OooO0o0(this.journalFileTmp));
            th = null;
            try {
                OooO0OO.OooOoO("libcore.io.DiskLruCache");
                OooO0OO.writeByte(10);
                OooO0OO.OooOoO("1");
                OooO0OO.writeByte(10);
                OooO0OO.OoooO((long) this.appVersion);
                OooO0OO.writeByte(10);
                OooO0OO.OoooO((long) this.valueCount);
                OooO0OO.writeByte(10);
                OooO0OO.writeByte(10);
                for (C3090DxDJysLV5r next : this.lruEntries.values()) {
                    if (next.Wja3o2vx62() != null) {
                        OooO0OO.OooOoO(DIRTY);
                        OooO0OO.writeByte(32);
                        OooO0OO.OooOoO(next.DxDJysLV5r());
                        OooO0OO.writeByte(10);
                    } else {
                        OooO0OO.OooOoO(CLEAN);
                        OooO0OO.writeByte(32);
                        OooO0OO.OooOoO(next.DxDJysLV5r());
                        next.OooO0o(OooO0OO);
                        OooO0OO.writeByte(10);
                    }
                }
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                unit = null;
                th = th3;
            }
            OooO0OO.close();
        } catch (Throwable th4) {
            throw th4;
        }
        if (th == null) {
            C8255OooO0o0.OooOO0(unit);
            if (this.fileSystem.cWbN6pumKk(this.journalFile)) {
                this.fileSystem.Wja3o2vx62(this.journalFile, this.journalFileBackup);
                this.fileSystem.Wja3o2vx62(this.journalFileTmp, this.journalFile);
                this.fileSystem.R7N8DF4OVS(this.journalFileBackup);
            } else {
                this.fileSystem.Wja3o2vx62(this.journalFileTmp, this.journalFile);
            }
            this.journalWriter = o000oOoO();
            this.operationsSinceRewrite = 0;
            this.hasJournalErrors = false;
            this.mostRecentRebuildFailed = false;
        } else {
            throw th;
        }
    }

    public final C8792OooOoO o000oOoO() {
        C3094R7N8DF4OVS r7n8df4ovs = this.fileSystem;
        C8787OooOo oooOo = this.journalFile;
        r7n8df4ovs.getClass();
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return SJowARcXwM.OooO0OO(new C3097cWbN6pumKk(r7n8df4ovs.HISPj7KHQ7(oooOo), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:17|18|(1:20)(1:21)|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r13.operationsSinceRewrite = r0 - r13.lruEntries.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0072, code lost:
        if (r2.Oooooo0() == false) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0074, code lost:
        o00000o0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0078, code lost:
        r13.journalWriter = o000oOoO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007e, code lost:
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0065 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00ooo() {
        /*
            r13 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            oOOO0O0O.o00oOOO0.R7N8DF4OVS r2 = r13.fileSystem
            oOOO0O0O.oO0oooOO.OooOo r3 = r13.journalFile
            oOOO0O0O.oO0oooOO.Oooo000 r2 = r2.OooO0o(r3)
            oOOO0O0O.oO0oooOO.OooOoOO r2 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r2)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5 = 0
            java.lang.String r6 = r2.OooOo0(r3)     // Catch:{ all -> 0x0063 }
            java.lang.String r7 = r2.OooOo0(r3)     // Catch:{ all -> 0x0063 }
            java.lang.String r8 = r2.OooOo0(r3)     // Catch:{ all -> 0x0063 }
            java.lang.String r9 = r2.OooOo0(r3)     // Catch:{ all -> 0x0063 }
            java.lang.String r10 = r2.OooOo0(r3)     // Catch:{ all -> 0x0063 }
            java.lang.String r11 = "libcore.io.DiskLruCache"
            boolean r11 = r11.equals(r6)     // Catch:{ all -> 0x0063 }
            if (r11 == 0) goto L_0x0081
            java.lang.String r11 = "1"
            boolean r11 = r11.equals(r7)     // Catch:{ all -> 0x0063 }
            if (r11 == 0) goto L_0x0081
            int r11 = r13.appVersion     // Catch:{ all -> 0x0063 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ all -> 0x0063 }
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r8)     // Catch:{ all -> 0x0063 }
            if (r11 == 0) goto L_0x0081
            int r11 = r13.valueCount     // Catch:{ all -> 0x0063 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ all -> 0x0063 }
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r9)     // Catch:{ all -> 0x0063 }
            if (r11 == 0) goto L_0x0081
            int r11 = r10.length()     // Catch:{ all -> 0x0063 }
            if (r11 > 0) goto L_0x0081
            r0 = 0
        L_0x0059:
            java.lang.String r1 = r2.OooOo0(r3)     // Catch:{ EOFException -> 0x0065 }
            r13.o0OOO0o(r1)     // Catch:{ EOFException -> 0x0065 }
            int r0 = r0 + 1
            goto L_0x0059
        L_0x0063:
            r0 = move-exception
            goto L_0x00b0
        L_0x0065:
            java.util.LinkedHashMap<java.lang.String, oOOO0O0O.o00oOOO0.DxDJysLV5r> r1 = r13.lruEntries     // Catch:{ all -> 0x0063 }
            int r1 = r1.size()     // Catch:{ all -> 0x0063 }
            int r0 = r0 - r1
            r13.operationsSinceRewrite = r0     // Catch:{ all -> 0x0063 }
            boolean r0 = r2.Oooooo0()     // Catch:{ all -> 0x0063 }
            if (r0 != 0) goto L_0x0078
            r13.o00000o0()     // Catch:{ all -> 0x0063 }
            goto L_0x007e
        L_0x0078:
            oOOO0O0O.oO0oooOO.OooOoO r0 = r13.o000oOoO()     // Catch:{ all -> 0x0063 }
            r13.journalWriter = r0     // Catch:{ all -> 0x0063 }
        L_0x007e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0063 }
            goto L_0x00b3
        L_0x0081:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x0063 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0063 }
            r4.<init>(r1)     // Catch:{ all -> 0x0063 }
            r4.append(r6)     // Catch:{ all -> 0x0063 }
            r4.append(r0)     // Catch:{ all -> 0x0063 }
            r4.append(r7)     // Catch:{ all -> 0x0063 }
            r4.append(r0)     // Catch:{ all -> 0x0063 }
            r4.append(r8)     // Catch:{ all -> 0x0063 }
            r4.append(r0)     // Catch:{ all -> 0x0063 }
            r4.append(r9)     // Catch:{ all -> 0x0063 }
            r4.append(r0)     // Catch:{ all -> 0x0063 }
            r4.append(r10)     // Catch:{ all -> 0x0063 }
            r0 = 93
            r4.append(r0)     // Catch:{ all -> 0x0063 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0063 }
            r3.<init>(r0)     // Catch:{ all -> 0x0063 }
            throw r3     // Catch:{ all -> 0x0063 }
        L_0x00b0:
            r12 = r5
            r5 = r0
            r0 = r12
        L_0x00b3:
            r2.close()     // Catch:{ all -> 0x00b7 }
            goto L_0x00bf
        L_0x00b7:
            r1 = move-exception
            if (r5 != 0) goto L_0x00bc
            r5 = r1
            goto L_0x00bf
        L_0x00bc:
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0O0(r5, r1)
        L_0x00bf:
            if (r5 != 0) goto L_0x00c5
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            return
        L_0x00c5:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.disk.HISPj7KHQ7.o00ooo():void");
    }

    public final void o0O0O00() {
        while (this.size > this.maxSize) {
            for (C3090DxDJysLV5r next : this.lruEntries.values()) {
                if (!next.SJowARcXwM()) {
                    o0Oo0oo(next);
                }
            }
            return;
        }
        this.mostRecentTrimFailed = false;
    }

    public final void o0OOO0o(String str) {
        String str2;
        int o00000OO = OooOO0.o00000OO(str, ' ', 0, false, 6);
        if (o00000OO != -1) {
            int i = o00000OO + 1;
            int o00000OO2 = OooOO0.o00000OO(str, ' ', i, false, 4);
            if (o00000OO2 == -1) {
                str2 = str.substring(i);
                C8255OooO0o0.OooOO0o(str2, "this as java.lang.String).substring(startIndex)");
                if (o00000OO == 6 && C8337OooOOo0.o0ooOOo(str, REMOVE, false)) {
                    this.lruEntries.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, o00000OO2);
                C8255OooO0o0.OooOO0o(str2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            LinkedHashMap<String, C3090DxDJysLV5r> linkedHashMap = this.lruEntries;
            C3090DxDJysLV5r dxDJysLV5r = linkedHashMap.get(str2);
            if (dxDJysLV5r == null) {
                dxDJysLV5r = new C3090DxDJysLV5r(this, str2);
                linkedHashMap.put(str2, dxDJysLV5r);
            }
            C3090DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
            if (o00000OO2 != -1 && o00000OO == 5 && C8337OooOOo0.o0ooOOo(str, CLEAN, false)) {
                String substring = str.substring(o00000OO2 + 1);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                List o0000OO02 = OooOO0.o0000OO0(substring, new char[]{' '});
                dxDJysLV5r2.OooO0OO();
                dxDJysLV5r2.OyIbF7L6XB((C3098eyd3OXAZgV) null);
                dxDJysLV5r2.OooO00o(o0000OO02);
            } else if (o00000OO2 == -1 && o00000OO == 5 && C8337OooOOo0.o0ooOOo(str, DIRTY, false)) {
                dxDJysLV5r2.OyIbF7L6XB(new C3098eyd3OXAZgV(this, dxDJysLV5r2));
            } else if (o00000OO2 != -1 || o00000OO != 4 || !C8337OooOOo0.o0ooOOo(str, READ, false)) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
        } else {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    public final void o0Oo0oo(C3090DxDJysLV5r dxDJysLV5r) {
        C8769OooO00o oooO00o;
        if (dxDJysLV5r.R7N8DF4OVS() > 0 && (oooO00o = this.journalWriter) != null) {
            oooO00o.OooOoO(DIRTY);
            oooO00o.writeByte(32);
            oooO00o.OooOoO(dxDJysLV5r.DxDJysLV5r());
            oooO00o.writeByte(10);
            oooO00o.flush();
        }
        if (dxDJysLV5r.R7N8DF4OVS() > 0 || dxDJysLV5r.Wja3o2vx62() != null) {
            dxDJysLV5r.OooO0Oo();
            return;
        }
        int i = this.valueCount;
        for (int i2 = 0; i2 < i; i2++) {
            this.fileSystem.R7N8DF4OVS((C8787OooOo) dxDJysLV5r.HISPj7KHQ7().get(i2));
            this.size -= dxDJysLV5r.BsUTWEAMAI()[i2];
            dxDJysLV5r.BsUTWEAMAI()[i2] = 0;
        }
        this.operationsSinceRewrite++;
        C8769OooO00o oooO00o2 = this.journalWriter;
        if (oooO00o2 != null) {
            oooO00o2.OooOoO(REMOVE);
            oooO00o2.writeByte(32);
            oooO00o2.OooOoO(dxDJysLV5r.DxDJysLV5r());
            oooO00o2.writeByte(10);
        }
        this.lruEntries.remove(dxDJysLV5r.DxDJysLV5r());
        if (Oooo0o()) {
            OoooO00();
        }
    }
}
