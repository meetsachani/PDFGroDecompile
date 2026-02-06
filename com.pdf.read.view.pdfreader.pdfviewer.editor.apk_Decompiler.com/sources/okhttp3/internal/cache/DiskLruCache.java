package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.text.Regex;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DiskLruCache implements Closeable, Flushable {
    public static final long ANY_SEQUENCE_NUMBER = -1;
    @NotNull
    public static final String CLEAN = "CLEAN";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String DIRTY = "DIRTY";
    @NotNull
    public static final String JOURNAL_FILE = "journal";
    @NotNull
    public static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    @NotNull
    public static final String JOURNAL_FILE_TEMP = "journal.tmp";
    @NotNull
    public static final Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
    @NotNull
    public static final String MAGIC = "libcore.io.DiskLruCache";
    @NotNull
    public static final String READ = "READ";
    @NotNull
    public static final String REMOVE = "REMOVE";
    @NotNull
    public static final String VERSION_1 = "1";
    private final int appVersion;
    /* access modifiers changed from: private */
    public boolean civilizedFileSystem;
    @NotNull
    private final TaskQueue cleanupQueue;
    @NotNull
    private final DiskLruCache$cleanupTask$1 cleanupTask;
    private boolean closed;
    @NotNull
    private final File directory;
    @NotNull
    private final FileSystem fileSystem;
    /* access modifiers changed from: private */
    public boolean hasJournalErrors;
    /* access modifiers changed from: private */
    public boolean initialized;
    @NotNull
    private final File journalFile;
    @NotNull
    private final File journalFileBackup;
    @NotNull
    private final File journalFileTmp;
    /* access modifiers changed from: private */
    @Nullable
    public C8769OooO00o journalWriter;
    @NotNull
    private final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap<>(0, 0.75f, true);
    private long maxSize;
    /* access modifiers changed from: private */
    public boolean mostRecentRebuildFailed;
    /* access modifiers changed from: private */
    public boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    /* access modifiers changed from: private */
    public int redundantOpCount;
    private long size;
    private final int valueCount;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public final class Editor {
        private boolean done;
        @NotNull
        private final Entry entry;
        final /* synthetic */ DiskLruCache this$0;
        @Nullable
        private final boolean[] written;

        public Editor(@NotNull DiskLruCache diskLruCache, Entry entry2) {
            C8255OooO0o0.OooOOO0(diskLruCache, "this$0");
            C8255OooO0o0.OooOOO0(entry2, "entry");
            this.this$0 = diskLruCache;
            this.entry = entry2;
            this.written = entry2.getReadable$okhttp() ? null : new boolean[diskLruCache.getValueCount$okhttp()];
        }

        public final void abort() throws IOException {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (!this.done) {
                        if (C8255OooO0o0.OooO0o(getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
                            diskLruCache.completeEdit$okhttp(this, false);
                        }
                        this.done = true;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void commit() throws IOException {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (!this.done) {
                        if (C8255OooO0o0.OooO0o(getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
                            diskLruCache.completeEdit$okhttp(this, true);
                        }
                        this.done = true;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void detach$okhttp() {
            if (!C8255OooO0o0.OooO0o(this.entry.getCurrentEditor$okhttp(), this)) {
                return;
            }
            if (this.this$0.civilizedFileSystem) {
                this.this$0.completeEdit$okhttp(this, false);
            } else {
                this.entry.setZombie$okhttp(true);
            }
        }

        @NotNull
        public final Entry getEntry$okhttp() {
            return this.entry;
        }

        @Nullable
        public final boolean[] getWritten$okhttp() {
            return this.written;
        }

        /* JADX WARNING: type inference failed for: r4v6, types: [java.lang.Object, oOOO0O0O.oO0oooOO.OooOooO] */
        /* JADX WARNING: type inference failed for: r4v8, types: [java.lang.Object, oOOO0O0O.oO0oooOO.OooOooO] */
        /* JADX WARNING: Can't wrap try/catch for region: R(4:23|24|25|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
            r4 = new java.lang.Object();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005c, code lost:
            return r4;
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0056 */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final oOOO0O0O.oO0oooOO.C8797OooOooO newSink(int r4) {
            /*
                r3 = this;
                okhttp3.internal.cache.DiskLruCache r0 = r3.this$0
                monitor-enter(r0)
                boolean r1 = r3.done     // Catch:{ all -> 0x0032 }
                r2 = 1
                r1 = r1 ^ r2
                if (r1 == 0) goto L_0x005d
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.getEntry$okhttp()     // Catch:{ all -> 0x0032 }
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.getCurrentEditor$okhttp()     // Catch:{ all -> 0x0032 }
                boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)     // Catch:{ all -> 0x0032 }
                if (r1 != 0) goto L_0x001e
                oOOO0O0O.oO0oooOO.cWbN6pumKk r4 = new oOOO0O0O.oO0oooOO.cWbN6pumKk     // Catch:{ all -> 0x0032 }
                r4.<init>()     // Catch:{ all -> 0x0032 }
                monitor-exit(r0)
                return r4
            L_0x001e:
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.getEntry$okhttp()     // Catch:{ all -> 0x0032 }
                boolean r1 = r1.getReadable$okhttp()     // Catch:{ all -> 0x0032 }
                if (r1 != 0) goto L_0x0034
                boolean[] r1 = r3.getWritten$okhttp()     // Catch:{ all -> 0x0032 }
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ all -> 0x0032 }
                r1[r4] = r2     // Catch:{ all -> 0x0032 }
                goto L_0x0034
            L_0x0032:
                r4 = move-exception
                goto L_0x0069
            L_0x0034:
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r3.getEntry$okhttp()     // Catch:{ all -> 0x0032 }
                java.util.List r1 = r1.getDirtyFiles$okhttp()     // Catch:{ all -> 0x0032 }
                java.lang.Object r4 = r1.get(r4)     // Catch:{ all -> 0x0032 }
                java.io.File r4 = (java.io.File) r4     // Catch:{ all -> 0x0032 }
                okhttp3.internal.io.FileSystem r1 = r0.getFileSystem$okhttp()     // Catch:{ FileNotFoundException -> 0x0056 }
                oOOO0O0O.oO0oooOO.OooOooO r4 = r1.sink(r4)     // Catch:{ FileNotFoundException -> 0x0056 }
                okhttp3.internal.cache.FaultHidingSink r1 = new okhttp3.internal.cache.FaultHidingSink     // Catch:{ all -> 0x0032 }
                okhttp3.internal.cache.DiskLruCache$Editor$newSink$1$1 r2 = new okhttp3.internal.cache.DiskLruCache$Editor$newSink$1$1     // Catch:{ all -> 0x0032 }
                r2.<init>(r0, r3)     // Catch:{ all -> 0x0032 }
                r1.<init>(r4, r2)     // Catch:{ all -> 0x0032 }
                monitor-exit(r0)
                return r1
            L_0x0056:
                oOOO0O0O.oO0oooOO.cWbN6pumKk r4 = new oOOO0O0O.oO0oooOO.cWbN6pumKk     // Catch:{ all -> 0x0032 }
                r4.<init>()     // Catch:{ all -> 0x0032 }
                monitor-exit(r0)
                return r4
            L_0x005d:
                java.lang.String r4 = "Check failed."
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0032 }
                java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0032 }
                r1.<init>(r4)     // Catch:{ all -> 0x0032 }
                throw r1     // Catch:{ all -> 0x0032 }
            L_0x0069:
                monitor-exit(r0)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.newSink(int):oOOO0O0O.oO0oooOO.OooOooO");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
            return null;
         */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final oOOO0O0O.oO0oooOO.Oooo000 newSource(int r5) {
            /*
                r4 = this;
                okhttp3.internal.cache.DiskLruCache r0 = r4.this$0
                monitor-enter(r0)
                boolean r1 = r4.done     // Catch:{ all -> 0x0044 }
                r1 = r1 ^ 1
                if (r1 == 0) goto L_0x004a
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r4.getEntry$okhttp()     // Catch:{ all -> 0x0044 }
                boolean r1 = r1.getReadable$okhttp()     // Catch:{ all -> 0x0044 }
                r2 = 0
                if (r1 == 0) goto L_0x0048
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r4.getEntry$okhttp()     // Catch:{ all -> 0x0044 }
                okhttp3.internal.cache.DiskLruCache$Editor r1 = r1.getCurrentEditor$okhttp()     // Catch:{ all -> 0x0044 }
                boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r4)     // Catch:{ all -> 0x0044 }
                if (r1 == 0) goto L_0x0048
                okhttp3.internal.cache.DiskLruCache$Entry r1 = r4.getEntry$okhttp()     // Catch:{ all -> 0x0044 }
                boolean r1 = r1.getZombie$okhttp()     // Catch:{ all -> 0x0044 }
                if (r1 == 0) goto L_0x002d
                goto L_0x0048
            L_0x002d:
                okhttp3.internal.io.FileSystem r1 = r0.getFileSystem$okhttp()     // Catch:{ FileNotFoundException -> 0x0046 }
                okhttp3.internal.cache.DiskLruCache$Entry r3 = r4.getEntry$okhttp()     // Catch:{ FileNotFoundException -> 0x0046 }
                java.util.List r3 = r3.getCleanFiles$okhttp()     // Catch:{ FileNotFoundException -> 0x0046 }
                java.lang.Object r5 = r3.get(r5)     // Catch:{ FileNotFoundException -> 0x0046 }
                java.io.File r5 = (java.io.File) r5     // Catch:{ FileNotFoundException -> 0x0046 }
                oOOO0O0O.oO0oooOO.Oooo000 r2 = r1.source(r5)     // Catch:{ FileNotFoundException -> 0x0046 }
                goto L_0x0046
            L_0x0044:
                r5 = move-exception
                goto L_0x0056
            L_0x0046:
                monitor-exit(r0)
                return r2
            L_0x0048:
                monitor-exit(r0)
                return r2
            L_0x004a:
                java.lang.String r5 = "Check failed."
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0044 }
                java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0044 }
                r1.<init>(r5)     // Catch:{ all -> 0x0044 }
                throw r1     // Catch:{ all -> 0x0044 }
            L_0x0056:
                monitor-exit(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.Editor.newSource(int):oOOO0O0O.oO0oooOO.Oooo000");
        }
    }

    public final class Entry {
        @NotNull
        private final List<File> cleanFiles = new ArrayList();
        @Nullable
        private Editor currentEditor;
        @NotNull
        private final List<File> dirtyFiles = new ArrayList();
        @NotNull
        private final String key;
        @NotNull
        private final long[] lengths;
        private int lockingSourceCount;
        private boolean readable;
        private long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;
        private boolean zombie;

        public Entry(@NotNull DiskLruCache diskLruCache, String str) {
            C8255OooO0o0.OooOOO0(diskLruCache, "this$0");
            C8255OooO0o0.OooOOO0(str, "key");
            this.this$0 = diskLruCache;
            this.key = str;
            this.lengths = new long[diskLruCache.getValueCount$okhttp()];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int valueCount$okhttp = diskLruCache.getValueCount$okhttp();
            for (int i = 0; i < valueCount$okhttp; i++) {
                sb.append(i);
                this.cleanFiles.add(new File(this.this$0.getDirectory(), sb.toString()));
                sb.append(".tmp");
                this.dirtyFiles.add(new File(this.this$0.getDirectory(), sb.toString()));
                sb.setLength(length);
            }
        }

        private final Void invalidLengths(List<String> list) throws IOException {
            throw new IOException(C8255OooO0o0.OoooOoO(list, "unexpected journal line: "));
        }

        private final Oooo000 newSource(int i) {
            Oooo000 source = this.this$0.getFileSystem$okhttp().source(this.cleanFiles.get(i));
            if (this.this$0.civilizedFileSystem) {
                return source;
            }
            this.lockingSourceCount++;
            return new DiskLruCache$Entry$newSource$1(source, this.this$0, this);
        }

        @NotNull
        public final List<File> getCleanFiles$okhttp() {
            return this.cleanFiles;
        }

        @Nullable
        public final Editor getCurrentEditor$okhttp() {
            return this.currentEditor;
        }

        @NotNull
        public final List<File> getDirtyFiles$okhttp() {
            return this.dirtyFiles;
        }

        @NotNull
        public final String getKey$okhttp() {
            return this.key;
        }

        @NotNull
        public final long[] getLengths$okhttp() {
            return this.lengths;
        }

        public final int getLockingSourceCount$okhttp() {
            return this.lockingSourceCount;
        }

        public final boolean getReadable$okhttp() {
            return this.readable;
        }

        public final long getSequenceNumber$okhttp() {
            return this.sequenceNumber;
        }

        public final boolean getZombie$okhttp() {
            return this.zombie;
        }

        public final void setCurrentEditor$okhttp(@Nullable Editor editor) {
            this.currentEditor = editor;
        }

        public final void setLengths$okhttp(@NotNull List<String> list) throws IOException {
            C8255OooO0o0.OooOOO0(list, "strings");
            if (list.size() == this.this$0.getValueCount$okhttp()) {
                try {
                    int size = list.size();
                    int i = 0;
                    while (i < size) {
                        int i2 = i + 1;
                        this.lengths[i] = Long.parseLong(list.get(i));
                        i = i2;
                    }
                } catch (NumberFormatException unused) {
                    invalidLengths(list);
                    throw new KotlinNothingValueException();
                }
            } else {
                invalidLengths(list);
                throw new KotlinNothingValueException();
            }
        }

        public final void setLockingSourceCount$okhttp(int i) {
            this.lockingSourceCount = i;
        }

        public final void setReadable$okhttp(boolean z) {
            this.readable = z;
        }

        public final void setSequenceNumber$okhttp(long j) {
            this.sequenceNumber = j;
        }

        public final void setZombie$okhttp(boolean z) {
            this.zombie = z;
        }

        @Nullable
        public final Snapshot snapshot$okhttp() {
            DiskLruCache diskLruCache = this.this$0;
            if (Util.assertionsEnabled && !Thread.holdsLock(diskLruCache)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + diskLruCache);
            } else if (!this.readable) {
                return null;
            } else {
                if (!this.this$0.civilizedFileSystem && (this.currentEditor != null || this.zombie)) {
                    return null;
                }
                ArrayList<Oooo000> arrayList = new ArrayList<>();
                long[] jArr = (long[]) this.lengths.clone();
                try {
                    int valueCount$okhttp = this.this$0.getValueCount$okhttp();
                    for (int i = 0; i < valueCount$okhttp; i++) {
                        arrayList.add(newSource(i));
                    }
                    return new Snapshot(this.this$0, this.key, this.sequenceNumber, arrayList, jArr);
                } catch (FileNotFoundException unused) {
                    for (Oooo000 closeQuietly : arrayList) {
                        Util.closeQuietly((Closeable) closeQuietly);
                    }
                    try {
                        this.this$0.removeEntry$okhttp(this);
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            }
        }

        public final void writeLengths$okhttp(@NotNull C8769OooO00o oooO00o) throws IOException {
            C8255OooO0o0.OooOOO0(oooO00o, "writer");
            long[] jArr = this.lengths;
            int length = jArr.length;
            int i = 0;
            while (i < length) {
                long j = jArr[i];
                i++;
                oooO00o.writeByte(32).OoooO(j);
            }
        }
    }

    public final class Snapshot implements Closeable {
        @NotNull
        private final String key;
        @NotNull
        private final long[] lengths;
        private final long sequenceNumber;
        @NotNull
        private final List<Oooo000> sources;
        final /* synthetic */ DiskLruCache this$0;

        public Snapshot(@NotNull DiskLruCache diskLruCache, String str, @NotNull long j, @NotNull List<? extends Oooo000> list, long[] jArr) {
            C8255OooO0o0.OooOOO0(diskLruCache, "this$0");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(list, "sources");
            C8255OooO0o0.OooOOO0(jArr, "lengths");
            this.this$0 = diskLruCache;
            this.key = str;
            this.sequenceNumber = j;
            this.sources = list;
            this.lengths = jArr;
        }

        public void close() {
            for (Oooo000 closeQuietly : this.sources) {
                Util.closeQuietly((Closeable) closeQuietly);
            }
        }

        @Nullable
        public final Editor edit() throws IOException {
            return this.this$0.edit(this.key, this.sequenceNumber);
        }

        public final long getLength(int i) {
            return this.lengths[i];
        }

        @NotNull
        public final Oooo000 getSource(int i) {
            return this.sources.get(i);
        }

        @NotNull
        public final String key() {
            return this.key;
        }
    }

    public DiskLruCache(@NotNull FileSystem fileSystem2, @NotNull File file, int i, int i2, long j, @NotNull TaskRunner taskRunner) {
        C8255OooO0o0.OooOOO0(fileSystem2, "fileSystem");
        C8255OooO0o0.OooOOO0(file, "directory");
        C8255OooO0o0.OooOOO0(taskRunner, "taskRunner");
        this.fileSystem = fileSystem2;
        this.directory = file;
        this.appVersion = i;
        this.valueCount = i2;
        this.maxSize = j;
        this.cleanupQueue = taskRunner.newQueue();
        this.cleanupTask = new DiskLruCache$cleanupTask$1(this, C8255OooO0o0.OoooOoO(" Cache", Util.okHttpName));
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        } else if (i2 > 0) {
            this.journalFile = new File(file, JOURNAL_FILE);
            this.journalFileTmp = new File(file, JOURNAL_FILE_TEMP);
            this.journalFileBackup = new File(file, JOURNAL_FILE_BACKUP);
        } else {
            throw new IllegalArgumentException("valueCount <= 0".toString());
        }
    }

    private final synchronized void checkNotClosed() {
        if (!(!this.closed)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    public static /* synthetic */ Editor edit$default(DiskLruCache diskLruCache, String str, long j, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            j = ANY_SEQUENCE_NUMBER;
        }
        return diskLruCache.edit(str, j);
    }

    /* access modifiers changed from: private */
    public final boolean journalRebuildRequired() {
        int i = this.redundantOpCount;
        return i >= 2000 && i >= this.lruEntries.size();
    }

    private final C8769OooO00o newJournalWriter() throws FileNotFoundException {
        return SJowARcXwM.OooO0OO(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
    }

    private final void processJournal() throws IOException {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator<Entry> it2 = this.lruEntries.values().iterator();
        while (it2.hasNext()) {
            Entry next = it2.next();
            C8255OooO0o0.OooOO0o(next, "i.next()");
            Entry entry = next;
            int i = 0;
            if (entry.getCurrentEditor$okhttp() == null) {
                int i2 = this.valueCount;
                while (i < i2) {
                    this.size += entry.getLengths$okhttp()[i];
                    i++;
                }
            } else {
                entry.setCurrentEditor$okhttp((Editor) null);
                int i3 = this.valueCount;
                while (i < i3) {
                    this.fileSystem.delete(entry.getCleanFiles$okhttp().get(i));
                    this.fileSystem.delete(entry.getDirtyFiles$okhttp().get(i));
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:17|18|(1:20)(1:21)|22|23|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r11.redundantOpCount = r0 - getLruEntries$okhttp().size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0075, code lost:
        if (r2.Oooooo0() == false) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0077, code lost:
        rebuildJournal$okhttp();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007b, code lost:
        r11.journalWriter = newJournalWriter();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0081, code lost:
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0083, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b2, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00b3, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b6, code lost:
        throw r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0066 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:17:0x0066=Splitter:B:17:0x0066, B:25:0x0088=Splitter:B:25:0x0088} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void readJournal() throws java.io.IOException {
        /*
            r11 = this;
            java.lang.String r0 = ", "
            java.lang.String r1 = "unexpected journal header: ["
            okhttp3.internal.io.FileSystem r2 = r11.fileSystem
            java.io.File r3 = r11.journalFile
            oOOO0O0O.oO0oooOO.Oooo000 r2 = r2.source(r3)
            oOOO0O0O.oO0oooOO.OooOoOO r2 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r2)
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r5 = r2.OooOo0(r3)     // Catch:{ all -> 0x0064 }
            java.lang.String r6 = r2.OooOo0(r3)     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = r2.OooOo0(r3)     // Catch:{ all -> 0x0064 }
            java.lang.String r8 = r2.OooOo0(r3)     // Catch:{ all -> 0x0064 }
            java.lang.String r9 = r2.OooOo0(r3)     // Catch:{ all -> 0x0064 }
            java.lang.String r10 = MAGIC     // Catch:{ all -> 0x0064 }
            boolean r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r10, r5)     // Catch:{ all -> 0x0064 }
            if (r10 == 0) goto L_0x0088
            java.lang.String r10 = VERSION_1     // Catch:{ all -> 0x0064 }
            boolean r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r10, r6)     // Catch:{ all -> 0x0064 }
            if (r10 == 0) goto L_0x0088
            int r10 = r11.appVersion     // Catch:{ all -> 0x0064 }
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ all -> 0x0064 }
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r10, r7)     // Catch:{ all -> 0x0064 }
            if (r7 == 0) goto L_0x0088
            int r7 = r11.getValueCount$okhttp()     // Catch:{ all -> 0x0064 }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x0064 }
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)     // Catch:{ all -> 0x0064 }
            if (r7 == 0) goto L_0x0088
            int r7 = r9.length()     // Catch:{ all -> 0x0064 }
            if (r7 > 0) goto L_0x0088
            r0 = 0
        L_0x005a:
            java.lang.String r1 = r2.OooOo0(r3)     // Catch:{ EOFException -> 0x0066 }
            r11.readJournalLine(r1)     // Catch:{ EOFException -> 0x0066 }
            int r0 = r0 + 1
            goto L_0x005a
        L_0x0064:
            r0 = move-exception
            goto L_0x00b1
        L_0x0066:
            java.util.LinkedHashMap r1 = r11.getLruEntries$okhttp()     // Catch:{ all -> 0x0064 }
            int r1 = r1.size()     // Catch:{ all -> 0x0064 }
            int r0 = r0 - r1
            r11.redundantOpCount = r0     // Catch:{ all -> 0x0064 }
            boolean r0 = r2.Oooooo0()     // Catch:{ all -> 0x0064 }
            if (r0 != 0) goto L_0x007b
            r11.rebuildJournal$okhttp()     // Catch:{ all -> 0x0064 }
            goto L_0x0081
        L_0x007b:
            oOOO0O0O.oO0oooOO.OooO00o r0 = r11.newJournalWriter()     // Catch:{ all -> 0x0064 }
            r11.journalWriter = r0     // Catch:{ all -> 0x0064 }
        L_0x0081:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0064 }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)
            return
        L_0x0088:
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x0064 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0064 }
            r4.<init>(r1)     // Catch:{ all -> 0x0064 }
            r4.append(r5)     // Catch:{ all -> 0x0064 }
            r4.append(r0)     // Catch:{ all -> 0x0064 }
            r4.append(r6)     // Catch:{ all -> 0x0064 }
            r4.append(r0)     // Catch:{ all -> 0x0064 }
            r4.append(r8)     // Catch:{ all -> 0x0064 }
            r4.append(r0)     // Catch:{ all -> 0x0064 }
            r4.append(r9)     // Catch:{ all -> 0x0064 }
            r0 = 93
            r4.append(r0)     // Catch:{ all -> 0x0064 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0064 }
            r3.<init>(r0)     // Catch:{ all -> 0x0064 }
            throw r3     // Catch:{ all -> 0x0064 }
        L_0x00b1:
            throw r0     // Catch:{ all -> 0x00b2 }
        L_0x00b2:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.readJournal():void");
    }

    private final void readJournalLine(String str) throws IOException {
        String str2;
        int o00000OO = OooOO0.o00000OO(str, ' ', 0, false, 6);
        if (o00000OO != -1) {
            int i = o00000OO + 1;
            int o00000OO2 = OooOO0.o00000OO(str, ' ', i, false, 4);
            if (o00000OO2 == -1) {
                str2 = str.substring(i);
                C8255OooO0o0.OooOO0o(str2, "this as java.lang.String).substring(startIndex)");
                String str3 = REMOVE;
                if (o00000OO == str3.length() && C8337OooOOo0.o0ooOOo(str, str3, false)) {
                    this.lruEntries.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, o00000OO2);
                C8255OooO0o0.OooOO0o(str2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Entry entry = this.lruEntries.get(str2);
            if (entry == null) {
                entry = new Entry(this, str2);
                this.lruEntries.put(str2, entry);
            }
            if (o00000OO2 != -1) {
                String str4 = CLEAN;
                if (o00000OO == str4.length() && C8337OooOOo0.o0ooOOo(str, str4, false)) {
                    String substring = str.substring(o00000OO2 + 1);
                    C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                    List o0000OO0 = OooOO0.o0000OO0(substring, new char[]{' '});
                    entry.setReadable$okhttp(true);
                    entry.setCurrentEditor$okhttp((Editor) null);
                    entry.setLengths$okhttp(o0000OO0);
                    return;
                }
            }
            if (o00000OO2 == -1) {
                String str5 = DIRTY;
                if (o00000OO == str5.length() && C8337OooOOo0.o0ooOOo(str, str5, false)) {
                    entry.setCurrentEditor$okhttp(new Editor(this, entry));
                    return;
                }
            }
            if (o00000OO2 == -1) {
                String str6 = READ;
                if (o00000OO == str6.length() && C8337OooOOo0.o0ooOOo(str, str6, false)) {
                    return;
                }
            }
            throw new IOException(C8255OooO0o0.OoooOoO(str, "unexpected journal line: "));
        }
        throw new IOException(C8255OooO0o0.OoooOoO(str, "unexpected journal line: "));
    }

    private final boolean removeOldestEntry() {
        for (Entry next : this.lruEntries.values()) {
            if (!next.getZombie$okhttp()) {
                removeEntry$okhttp(next);
                return true;
            }
        }
        return false;
    }

    private final void validateKey(String str) {
        if (!LEGAL_KEY_PATTERN.matches(str)) {
            throw new IllegalArgumentException(OooOOO0.eyd3OXAZgV('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public synchronized void close() throws IOException {
        try {
            if (this.initialized) {
                if (!this.closed) {
                    Collection<Entry> values = this.lruEntries.values();
                    C8255OooO0o0.OooOO0o(values, "lruEntries.values");
                    int i = 0;
                    Object[] array = values.toArray(new Entry[0]);
                    if (array != null) {
                        Entry[] entryArr = (Entry[]) array;
                        int length = entryArr.length;
                        while (i < length) {
                            Entry entry = entryArr[i];
                            i++;
                            if (entry.getCurrentEditor$okhttp() != null) {
                                Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
                                if (currentEditor$okhttp != null) {
                                    currentEditor$okhttp.detach$okhttp();
                                }
                            }
                        }
                        trimToSize();
                        C8769OooO00o oooO00o = this.journalWriter;
                        C8255OooO0o0.OooOO0(oooO00o);
                        oooO00o.close();
                        this.journalWriter = null;
                        this.closed = true;
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            this.closed = true;
        } finally {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0135, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void completeEdit$okhttp(@org.jetbrains.annotations.NotNull okhttp3.internal.cache.DiskLruCache.Editor r10, boolean r11) throws java.io.IOException {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "editor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)     // Catch:{ all -> 0x0046 }
            okhttp3.internal.cache.DiskLruCache$Entry r0 = r10.getEntry$okhttp()     // Catch:{ all -> 0x0046 }
            okhttp3.internal.cache.DiskLruCache$Editor r1 = r0.getCurrentEditor$okhttp()     // Catch:{ all -> 0x0046 }
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r10)     // Catch:{ all -> 0x0046 }
            if (r1 == 0) goto L_0x0136
            r1 = 0
            if (r11 == 0) goto L_0x005e
            boolean r2 = r0.getReadable$okhttp()     // Catch:{ all -> 0x0046 }
            if (r2 != 0) goto L_0x005e
            int r2 = r9.valueCount     // Catch:{ all -> 0x0046 }
            r3 = r1
        L_0x0020:
            if (r3 >= r2) goto L_0x005e
            int r4 = r3 + 1
            boolean[] r5 = r10.getWritten$okhttp()     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)     // Catch:{ all -> 0x0046 }
            boolean r5 = r5[r3]     // Catch:{ all -> 0x0046 }
            if (r5 == 0) goto L_0x004b
            okhttp3.internal.io.FileSystem r5 = r9.fileSystem     // Catch:{ all -> 0x0046 }
            java.util.List r6 = r0.getDirtyFiles$okhttp()     // Catch:{ all -> 0x0046 }
            java.lang.Object r3 = r6.get(r3)     // Catch:{ all -> 0x0046 }
            java.io.File r3 = (java.io.File) r3     // Catch:{ all -> 0x0046 }
            boolean r3 = r5.exists(r3)     // Catch:{ all -> 0x0046 }
            if (r3 != 0) goto L_0x0049
            r10.abort()     // Catch:{ all -> 0x0046 }
            monitor-exit(r9)
            return
        L_0x0046:
            r10 = move-exception
            goto L_0x0142
        L_0x0049:
            r3 = r4
            goto L_0x0020
        L_0x004b:
            r10.abort()     // Catch:{ all -> 0x0046 }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0046 }
            java.lang.String r11 = "Newly created entry didn't create value for index "
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0046 }
            java.lang.String r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r0, r11)     // Catch:{ all -> 0x0046 }
            r10.<init>(r11)     // Catch:{ all -> 0x0046 }
            throw r10     // Catch:{ all -> 0x0046 }
        L_0x005e:
            int r10 = r9.valueCount     // Catch:{ all -> 0x0046 }
        L_0x0060:
            if (r1 >= r10) goto L_0x00ad
            int r2 = r1 + 1
            java.util.List r3 = r0.getDirtyFiles$okhttp()     // Catch:{ all -> 0x0046 }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x0046 }
            java.io.File r3 = (java.io.File) r3     // Catch:{ all -> 0x0046 }
            if (r11 == 0) goto L_0x00a6
            boolean r4 = r0.getZombie$okhttp()     // Catch:{ all -> 0x0046 }
            if (r4 != 0) goto L_0x00a6
            okhttp3.internal.io.FileSystem r4 = r9.fileSystem     // Catch:{ all -> 0x0046 }
            boolean r4 = r4.exists(r3)     // Catch:{ all -> 0x0046 }
            if (r4 == 0) goto L_0x00ab
            java.util.List r4 = r0.getCleanFiles$okhttp()     // Catch:{ all -> 0x0046 }
            java.lang.Object r4 = r4.get(r1)     // Catch:{ all -> 0x0046 }
            java.io.File r4 = (java.io.File) r4     // Catch:{ all -> 0x0046 }
            okhttp3.internal.io.FileSystem r5 = r9.fileSystem     // Catch:{ all -> 0x0046 }
            r5.rename(r3, r4)     // Catch:{ all -> 0x0046 }
            long[] r3 = r0.getLengths$okhttp()     // Catch:{ all -> 0x0046 }
            r5 = r3[r1]     // Catch:{ all -> 0x0046 }
            okhttp3.internal.io.FileSystem r3 = r9.fileSystem     // Catch:{ all -> 0x0046 }
            long r3 = r3.size(r4)     // Catch:{ all -> 0x0046 }
            long[] r7 = r0.getLengths$okhttp()     // Catch:{ all -> 0x0046 }
            r7[r1] = r3     // Catch:{ all -> 0x0046 }
            long r7 = r9.size     // Catch:{ all -> 0x0046 }
            long r7 = r7 - r5
            long r7 = r7 + r3
            r9.size = r7     // Catch:{ all -> 0x0046 }
            goto L_0x00ab
        L_0x00a6:
            okhttp3.internal.io.FileSystem r1 = r9.fileSystem     // Catch:{ all -> 0x0046 }
            r1.delete(r3)     // Catch:{ all -> 0x0046 }
        L_0x00ab:
            r1 = r2
            goto L_0x0060
        L_0x00ad:
            r10 = 0
            r0.setCurrentEditor$okhttp(r10)     // Catch:{ all -> 0x0046 }
            boolean r10 = r0.getZombie$okhttp()     // Catch:{ all -> 0x0046 }
            if (r10 == 0) goto L_0x00bc
            r9.removeEntry$okhttp(r0)     // Catch:{ all -> 0x0046 }
            monitor-exit(r9)
            return
        L_0x00bc:
            int r10 = r9.redundantOpCount     // Catch:{ all -> 0x0046 }
            r1 = 1
            int r10 = r10 + r1
            r9.redundantOpCount = r10     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oO0oooOO.OooO00o r10 = r9.journalWriter     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)     // Catch:{ all -> 0x0046 }
            boolean r2 = r0.getReadable$okhttp()     // Catch:{ all -> 0x0046 }
            r3 = 10
            r4 = 32
            if (r2 != 0) goto L_0x00f3
            if (r11 == 0) goto L_0x00d4
            goto L_0x00f3
        L_0x00d4:
            java.util.LinkedHashMap r11 = r9.getLruEntries$okhttp()     // Catch:{ all -> 0x0046 }
            java.lang.String r1 = r0.getKey$okhttp()     // Catch:{ all -> 0x0046 }
            r11.remove(r1)     // Catch:{ all -> 0x0046 }
            java.lang.String r11 = REMOVE     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oO0oooOO.OooO00o r11 = r10.OooOoO(r11)     // Catch:{ all -> 0x0046 }
            r11.writeByte(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r11 = r0.getKey$okhttp()     // Catch:{ all -> 0x0046 }
            r10.OooOoO(r11)     // Catch:{ all -> 0x0046 }
            r10.writeByte(r3)     // Catch:{ all -> 0x0046 }
            goto L_0x0118
        L_0x00f3:
            r0.setReadable$okhttp(r1)     // Catch:{ all -> 0x0046 }
            java.lang.String r1 = CLEAN     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oO0oooOO.OooO00o r1 = r10.OooOoO(r1)     // Catch:{ all -> 0x0046 }
            r1.writeByte(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r1 = r0.getKey$okhttp()     // Catch:{ all -> 0x0046 }
            r10.OooOoO(r1)     // Catch:{ all -> 0x0046 }
            r0.writeLengths$okhttp(r10)     // Catch:{ all -> 0x0046 }
            r10.writeByte(r3)     // Catch:{ all -> 0x0046 }
            if (r11 == 0) goto L_0x0118
            long r1 = r9.nextSequenceNumber     // Catch:{ all -> 0x0046 }
            r3 = 1
            long r3 = r3 + r1
            r9.nextSequenceNumber = r3     // Catch:{ all -> 0x0046 }
            r0.setSequenceNumber$okhttp(r1)     // Catch:{ all -> 0x0046 }
        L_0x0118:
            r10.flush()     // Catch:{ all -> 0x0046 }
            long r10 = r9.size     // Catch:{ all -> 0x0046 }
            long r0 = r9.maxSize     // Catch:{ all -> 0x0046 }
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L_0x0129
            boolean r10 = r9.journalRebuildRequired()     // Catch:{ all -> 0x0046 }
            if (r10 == 0) goto L_0x0134
        L_0x0129:
            okhttp3.internal.concurrent.TaskQueue r0 = r9.cleanupQueue     // Catch:{ all -> 0x0046 }
            okhttp3.internal.cache.DiskLruCache$cleanupTask$1 r1 = r9.cleanupTask     // Catch:{ all -> 0x0046 }
            r5 = 0
            r2 = 0
            r4 = 2
            okhttp3.internal.concurrent.TaskQueue.schedule$default(r0, r1, r2, r4, r5)     // Catch:{ all -> 0x0046 }
        L_0x0134:
            monitor-exit(r9)
            return
        L_0x0136:
            java.lang.String r10 = "Check failed."
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0046 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x0046 }
            r11.<init>(r10)     // Catch:{ all -> 0x0046 }
            throw r11     // Catch:{ all -> 0x0046 }
        L_0x0142:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.completeEdit$okhttp(okhttp3.internal.cache.DiskLruCache$Editor, boolean):void");
    }

    public final void delete() throws IOException {
        close();
        this.fileSystem.deleteContents(this.directory);
    }

    @Nullable
    public final Editor edit(@NotNull String str) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        return edit$default(this, str, 0, 2, (Object) null);
    }

    public final synchronized void evictAll() throws IOException {
        try {
            initialize();
            Collection<Entry> values = this.lruEntries.values();
            C8255OooO0o0.OooOO0o(values, "lruEntries.values");
            Object[] array = values.toArray(new Entry[0]);
            if (array != null) {
                Entry[] entryArr = (Entry[]) array;
                int length = entryArr.length;
                int i = 0;
                while (i < length) {
                    Entry entry = entryArr[i];
                    i++;
                    C8255OooO0o0.OooOO0o(entry, "entry");
                    removeEntry$okhttp(entry);
                }
                this.mostRecentTrimFailed = false;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        if (this.initialized) {
            checkNotClosed();
            trimToSize();
            C8769OooO00o oooO00o = this.journalWriter;
            C8255OooO0o0.OooOO0(oooO00o);
            oooO00o.flush();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0059, code lost:
        return r0;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized okhttp3.internal.cache.DiskLruCache.Snapshot get(@org.jetbrains.annotations.NotNull java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            monitor-enter(r7)
            java.lang.String r0 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)     // Catch:{ all -> 0x0056 }
            r7.initialize()     // Catch:{ all -> 0x0056 }
            r7.checkNotClosed()     // Catch:{ all -> 0x0056 }
            r7.validateKey(r8)     // Catch:{ all -> 0x0056 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r7.lruEntries     // Catch:{ all -> 0x0056 }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ all -> 0x0056 }
            okhttp3.internal.cache.DiskLruCache$Entry r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0     // Catch:{ all -> 0x0056 }
            r1 = 0
            if (r0 != 0) goto L_0x001c
            monitor-exit(r7)
            return r1
        L_0x001c:
            okhttp3.internal.cache.DiskLruCache$Snapshot r0 = r0.snapshot$okhttp()     // Catch:{ all -> 0x0056 }
            if (r0 != 0) goto L_0x0024
            monitor-exit(r7)
            return r1
        L_0x0024:
            int r1 = r7.redundantOpCount     // Catch:{ all -> 0x0056 }
            int r1 = r1 + 1
            r7.redundantOpCount = r1     // Catch:{ all -> 0x0056 }
            oOOO0O0O.oO0oooOO.OooO00o r1 = r7.journalWriter     // Catch:{ all -> 0x0056 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ all -> 0x0056 }
            java.lang.String r2 = READ     // Catch:{ all -> 0x0056 }
            oOOO0O0O.oO0oooOO.OooO00o r1 = r1.OooOoO(r2)     // Catch:{ all -> 0x0056 }
            r2 = 32
            oOOO0O0O.oO0oooOO.OooO00o r1 = r1.writeByte(r2)     // Catch:{ all -> 0x0056 }
            oOOO0O0O.oO0oooOO.OooO00o r8 = r1.OooOoO(r8)     // Catch:{ all -> 0x0056 }
            r1 = 10
            r8.writeByte(r1)     // Catch:{ all -> 0x0056 }
            boolean r8 = r7.journalRebuildRequired()     // Catch:{ all -> 0x0056 }
            if (r8 == 0) goto L_0x0058
            okhttp3.internal.concurrent.TaskQueue r1 = r7.cleanupQueue     // Catch:{ all -> 0x0056 }
            okhttp3.internal.cache.DiskLruCache$cleanupTask$1 r2 = r7.cleanupTask     // Catch:{ all -> 0x0056 }
            r6 = 0
            r3 = 0
            r5 = 2
            okhttp3.internal.concurrent.TaskQueue.schedule$default(r1, r2, r3, r5, r6)     // Catch:{ all -> 0x0056 }
            goto L_0x0058
        L_0x0056:
            r8 = move-exception
            goto L_0x005a
        L_0x0058:
            monitor-exit(r7)
            return r0
        L_0x005a:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.get(java.lang.String):okhttp3.internal.cache.DiskLruCache$Snapshot");
    }

    public final boolean getClosed$okhttp() {
        return this.closed;
    }

    @NotNull
    public final File getDirectory() {
        return this.directory;
    }

    @NotNull
    public final FileSystem getFileSystem$okhttp() {
        return this.fileSystem;
    }

    @NotNull
    public final LinkedHashMap<String, Entry> getLruEntries$okhttp() {
        return this.lruEntries;
    }

    public final synchronized long getMaxSize() {
        return this.maxSize;
    }

    public final int getValueCount$okhttp() {
        return this.valueCount;
    }

    public final synchronized void initialize() throws IOException {
        try {
            if (Util.assertionsEnabled) {
                if (!Thread.holdsLock(this)) {
                    throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
                }
            }
            if (!this.initialized) {
                if (this.fileSystem.exists(this.journalFileBackup)) {
                    if (this.fileSystem.exists(this.journalFile)) {
                        this.fileSystem.delete(this.journalFileBackup);
                    } else {
                        this.fileSystem.rename(this.journalFileBackup, this.journalFile);
                    }
                }
                this.civilizedFileSystem = Util.isCivilized(this.fileSystem, this.journalFileBackup);
                if (this.fileSystem.exists(this.journalFile)) {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                    return;
                }
                rebuildJournal$okhttp();
                this.initialized = true;
            }
        } catch (IOException e) {
            Platform platform = Platform.Companion.get();
            platform.log("DiskLruCache " + this.directory + " is corrupt: " + e.getMessage() + ", removing", 5, e);
            delete();
            this.closed = false;
        } catch (Throwable th) {
            this.closed = false;
            throw th;
        }
    }

    public final synchronized boolean isClosed() {
        return this.closed;
    }

    public final synchronized void rebuildJournal$okhttp() throws IOException {
        try {
            C8769OooO00o oooO00o = this.journalWriter;
            if (oooO00o != null) {
                oooO00o.close();
            }
            C8792OooOoO OooO0OO = SJowARcXwM.OooO0OO(this.fileSystem.sink(this.journalFileTmp));
            try {
                OooO0OO.OooOoO(MAGIC);
                OooO0OO.writeByte(10);
                OooO0OO.OooOoO(VERSION_1);
                OooO0OO.writeByte(10);
                OooO0OO.OoooO((long) this.appVersion);
                OooO0OO.writeByte(10);
                OooO0OO.OoooO((long) getValueCount$okhttp());
                OooO0OO.writeByte(10);
                OooO0OO.writeByte(10);
                for (Entry next : getLruEntries$okhttp().values()) {
                    if (next.getCurrentEditor$okhttp() != null) {
                        OooO0OO.OooOoO(DIRTY);
                        OooO0OO.writeByte(32);
                        OooO0OO.OooOoO(next.getKey$okhttp());
                        OooO0OO.writeByte(10);
                    } else {
                        OooO0OO.OooOoO(CLEAN);
                        OooO0OO.writeByte(32);
                        OooO0OO.OooOoO(next.getKey$okhttp());
                        next.writeLengths$okhttp(OooO0OO);
                        OooO0OO.writeByte(10);
                    }
                }
                Unit unit = Unit.INSTANCE;
                C8255OooO0o0.OooOOo0(OooO0OO, (Throwable) null);
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.rename(this.journalFile, this.journalFileBackup);
                }
                this.fileSystem.rename(this.journalFileTmp, this.journalFile);
                this.fileSystem.delete(this.journalFileBackup);
                this.journalWriter = newJournalWriter();
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
            } catch (Throwable th) {
                C8255OooO0o0.OooOOo0(OooO0OO, th);
                throw th;
            }
        } finally {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0030, code lost:
        return r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean remove(@org.jetbrains.annotations.NotNull java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r0 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)     // Catch:{ all -> 0x002d }
            r5.initialize()     // Catch:{ all -> 0x002d }
            r5.checkNotClosed()     // Catch:{ all -> 0x002d }
            r5.validateKey(r6)     // Catch:{ all -> 0x002d }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r5.lruEntries     // Catch:{ all -> 0x002d }
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x002d }
            okhttp3.internal.cache.DiskLruCache$Entry r6 = (okhttp3.internal.cache.DiskLruCache.Entry) r6     // Catch:{ all -> 0x002d }
            r0 = 0
            if (r6 != 0) goto L_0x001c
            monitor-exit(r5)
            return r0
        L_0x001c:
            boolean r6 = r5.removeEntry$okhttp(r6)     // Catch:{ all -> 0x002d }
            if (r6 == 0) goto L_0x002f
            long r1 = r5.size     // Catch:{ all -> 0x002d }
            long r3 = r5.maxSize     // Catch:{ all -> 0x002d }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x002f
            r5.mostRecentTrimFailed = r0     // Catch:{ all -> 0x002d }
            goto L_0x002f
        L_0x002d:
            r6 = move-exception
            goto L_0x0031
        L_0x002f:
            monitor-exit(r5)
            return r6
        L_0x0031:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.remove(java.lang.String):boolean");
    }

    public final boolean removeEntry$okhttp(@NotNull Entry entry) throws IOException {
        C8769OooO00o oooO00o;
        C8255OooO0o0.OooOOO0(entry, "entry");
        if (!this.civilizedFileSystem) {
            if (entry.getLockingSourceCount$okhttp() > 0 && (oooO00o = this.journalWriter) != null) {
                oooO00o.OooOoO(DIRTY);
                oooO00o.writeByte(32);
                oooO00o.OooOoO(entry.getKey$okhttp());
                oooO00o.writeByte(10);
                oooO00o.flush();
            }
            if (entry.getLockingSourceCount$okhttp() > 0 || entry.getCurrentEditor$okhttp() != null) {
                entry.setZombie$okhttp(true);
                return true;
            }
        }
        Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
        if (currentEditor$okhttp != null) {
            currentEditor$okhttp.detach$okhttp();
        }
        int i = this.valueCount;
        for (int i2 = 0; i2 < i; i2++) {
            this.fileSystem.delete(entry.getCleanFiles$okhttp().get(i2));
            this.size -= entry.getLengths$okhttp()[i2];
            entry.getLengths$okhttp()[i2] = 0;
        }
        this.redundantOpCount++;
        C8769OooO00o oooO00o2 = this.journalWriter;
        if (oooO00o2 != null) {
            oooO00o2.OooOoO(REMOVE);
            oooO00o2.writeByte(32);
            oooO00o2.OooOoO(entry.getKey$okhttp());
            oooO00o2.writeByte(10);
        }
        this.lruEntries.remove(entry.getKey$okhttp());
        if (journalRebuildRequired()) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, (Object) null);
        }
        return true;
    }

    public final void setClosed$okhttp(boolean z) {
        this.closed = z;
    }

    public final synchronized void setMaxSize(long j) {
        this.maxSize = j;
        if (this.initialized) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0, 2, (Object) null);
        }
    }

    public final synchronized long size() throws IOException {
        initialize();
        return this.size;
    }

    @NotNull
    public final synchronized Iterator<Snapshot> snapshots() throws IOException {
        initialize();
        return new DiskLruCache$snapshots$1(this);
    }

    public final void trimToSize() throws IOException {
        while (this.size > this.maxSize) {
            if (!removeOldestEntry()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        return null;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized okhttp3.internal.cache.DiskLruCache.Editor edit(@org.jetbrains.annotations.NotNull java.lang.String r10, long r11) throws java.io.IOException {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)     // Catch:{ all -> 0x0029 }
            r9.initialize()     // Catch:{ all -> 0x0029 }
            r9.checkNotClosed()     // Catch:{ all -> 0x0029 }
            r9.validateKey(r10)     // Catch:{ all -> 0x0029 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r0 = r9.lruEntries     // Catch:{ all -> 0x0029 }
            java.lang.Object r0 = r0.get(r10)     // Catch:{ all -> 0x0029 }
            okhttp3.internal.cache.DiskLruCache$Entry r0 = (okhttp3.internal.cache.DiskLruCache.Entry) r0     // Catch:{ all -> 0x0029 }
            long r1 = ANY_SEQUENCE_NUMBER     // Catch:{ all -> 0x0029 }
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L_0x002d
            if (r0 == 0) goto L_0x002b
            long r3 = r0.getSequenceNumber$okhttp()     // Catch:{ all -> 0x0029 }
            int r11 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r11 == 0) goto L_0x002d
            goto L_0x002b
        L_0x0029:
            r10 = move-exception
            goto L_0x0092
        L_0x002b:
            monitor-exit(r9)
            return r2
        L_0x002d:
            if (r0 != 0) goto L_0x0031
            r11 = r2
            goto L_0x0035
        L_0x0031:
            okhttp3.internal.cache.DiskLruCache$Editor r11 = r0.getCurrentEditor$okhttp()     // Catch:{ all -> 0x0029 }
        L_0x0035:
            if (r11 == 0) goto L_0x0039
            monitor-exit(r9)
            return r2
        L_0x0039:
            if (r0 == 0) goto L_0x0043
            int r11 = r0.getLockingSourceCount$okhttp()     // Catch:{ all -> 0x0029 }
            if (r11 == 0) goto L_0x0043
            monitor-exit(r9)
            return r2
        L_0x0043:
            boolean r11 = r9.mostRecentTrimFailed     // Catch:{ all -> 0x0029 }
            if (r11 != 0) goto L_0x0085
            boolean r11 = r9.mostRecentRebuildFailed     // Catch:{ all -> 0x0029 }
            if (r11 == 0) goto L_0x004c
            goto L_0x0085
        L_0x004c:
            oOOO0O0O.oO0oooOO.OooO00o r11 = r9.journalWriter     // Catch:{ all -> 0x0029 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)     // Catch:{ all -> 0x0029 }
            java.lang.String r12 = DIRTY     // Catch:{ all -> 0x0029 }
            oOOO0O0O.oO0oooOO.OooO00o r12 = r11.OooOoO(r12)     // Catch:{ all -> 0x0029 }
            r1 = 32
            oOOO0O0O.oO0oooOO.OooO00o r12 = r12.writeByte(r1)     // Catch:{ all -> 0x0029 }
            oOOO0O0O.oO0oooOO.OooO00o r12 = r12.OooOoO(r10)     // Catch:{ all -> 0x0029 }
            r1 = 10
            r12.writeByte(r1)     // Catch:{ all -> 0x0029 }
            r11.flush()     // Catch:{ all -> 0x0029 }
            boolean r11 = r9.hasJournalErrors     // Catch:{ all -> 0x0029 }
            if (r11 == 0) goto L_0x006f
            monitor-exit(r9)
            return r2
        L_0x006f:
            if (r0 != 0) goto L_0x007b
            okhttp3.internal.cache.DiskLruCache$Entry r0 = new okhttp3.internal.cache.DiskLruCache$Entry     // Catch:{ all -> 0x0029 }
            r0.<init>(r9, r10)     // Catch:{ all -> 0x0029 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.DiskLruCache$Entry> r11 = r9.lruEntries     // Catch:{ all -> 0x0029 }
            r11.put(r10, r0)     // Catch:{ all -> 0x0029 }
        L_0x007b:
            okhttp3.internal.cache.DiskLruCache$Editor r10 = new okhttp3.internal.cache.DiskLruCache$Editor     // Catch:{ all -> 0x0029 }
            r10.<init>(r9, r0)     // Catch:{ all -> 0x0029 }
            r0.setCurrentEditor$okhttp(r10)     // Catch:{ all -> 0x0029 }
            monitor-exit(r9)
            return r10
        L_0x0085:
            okhttp3.internal.concurrent.TaskQueue r3 = r9.cleanupQueue     // Catch:{ all -> 0x0029 }
            okhttp3.internal.cache.DiskLruCache$cleanupTask$1 r4 = r9.cleanupTask     // Catch:{ all -> 0x0029 }
            r8 = 0
            r5 = 0
            r7 = 2
            okhttp3.internal.concurrent.TaskQueue.schedule$default(r3, r4, r5, r7, r8)     // Catch:{ all -> 0x0029 }
            monitor-exit(r9)
            return r2
        L_0x0092:
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache.edit(java.lang.String, long):okhttp3.internal.cache.DiskLruCache$Editor");
    }
}
