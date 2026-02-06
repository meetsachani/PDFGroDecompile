package com.facebook.internal;

import com.facebook.FacebookSdk;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.internal.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidParameterException;
import java.util.Date;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class FileLruCache {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String HEADER_CACHEKEY_KEY = "key";
    @NotNull
    private static final String HEADER_CACHE_CONTENT_TAG_KEY = "tag";
    /* access modifiers changed from: private */
    public static final String TAG = "FileLruCache";
    /* access modifiers changed from: private */
    @NotNull
    public static final AtomicLong bufferIndex = new AtomicLong();
    private final Condition condition;
    @NotNull
    private final File directory;
    private boolean isTrimInProgress;
    private boolean isTrimPending;
    /* access modifiers changed from: private */
    @NotNull
    public final AtomicLong lastClearCacheTime = new AtomicLong(0);
    @NotNull
    private final Limits limits;
    @NotNull
    private final ReentrantLock lock;
    @NotNull
    private final String tag;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public final String getTAG() {
            return FileLruCache.TAG;
        }
    }

    public static final class Limits {
        private int byteCount = 1048576;
        private int fileCount = 1024;

        public final int getByteCount() {
            return this.byteCount;
        }

        public final int getFileCount() {
            return this.fileCount;
        }

        public final void setByteCount(int i) {
            if (i >= 0) {
                this.byteCount = i;
                return;
            }
            throw new InvalidParameterException("Cache byte-count limit must be >= 0");
        }

        public final void setFileCount(int i) {
            if (i >= 0) {
                this.fileCount = i;
                return;
            }
            throw new InvalidParameterException("Cache file count limit must be >= 0");
        }
    }

    public FileLruCache(@NotNull String str, @NotNull Limits limits2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(limits2, "limits");
        this.tag = str;
        this.limits = limits2;
        File file = new File(FacebookSdk.getCacheDir(), str);
        this.directory = file;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        if (file.mkdirs() || file.isDirectory()) {
            OyIbF7L6XB.HISPj7KHQ7(file);
        }
    }

    public static void HISPj7KHQ7(FileLruCache fileLruCache) {
        ReentrantLock reentrantLock;
        long j;
        FileLruCache fileLruCache2 = fileLruCache;
        C8255OooO0o0.OooOOO0(fileLruCache2, "this$0");
        ReentrantLock reentrantLock2 = fileLruCache2.lock;
        reentrantLock2.lock();
        try {
            fileLruCache2.isTrimPending = false;
            fileLruCache2.isTrimInProgress = true;
            Unit unit = Unit.INSTANCE;
            try {
                Logger.Companion companion = Logger.Companion;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String str = TAG;
                C8255OooO0o0.OooOO0o(str, "TAG");
                companion.log(loggingBehavior, str, "trim started");
                PriorityQueue priorityQueue = new PriorityQueue();
                File[] listFiles = fileLruCache2.directory.listFiles(OyIbF7L6XB.Wja3o2vx62());
                long j2 = 0;
                if (listFiles != null) {
                    int length = listFiles.length;
                    int i = 0;
                    j = 0;
                    while (i < length) {
                        File file = listFiles[i];
                        C8255OooO0o0.OooOO0o(file, "file");
                        OooO0OO oooO0OO = new OooO0OO(file);
                        priorityQueue.add(oooO0OO);
                        Logger.Companion companion2 = Logger.Companion;
                        LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                        String str2 = TAG;
                        C8255OooO0o0.OooOO0o(str2, "TAG");
                        companion2.log(loggingBehavior2, str2, "  trim considering time=" + Long.valueOf(oooO0OO.eyd3OXAZgV()) + " name=" + oooO0OO.Wja3o2vx62().getName());
                        j2 += file.length();
                        j++;
                        i++;
                        listFiles = listFiles;
                    }
                } else {
                    j = 0;
                }
                while (true) {
                    if (j2 > ((long) fileLruCache2.limits.getByteCount()) || j > ((long) fileLruCache2.limits.getFileCount())) {
                        File Wja3o2vx62 = ((OooO0OO) priorityQueue.remove()).Wja3o2vx62();
                        Logger.Companion companion3 = Logger.Companion;
                        LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
                        String str3 = TAG;
                        C8255OooO0o0.OooOO0o(str3, "TAG");
                        companion3.log(loggingBehavior3, str3, "  trim removing " + Wja3o2vx62.getName());
                        j2 -= Wja3o2vx62.length();
                        j += -1;
                        Wja3o2vx62.delete();
                    } else {
                        reentrantLock = fileLruCache2.lock;
                        reentrantLock.lock();
                        try {
                            fileLruCache2.isTrimInProgress = false;
                            fileLruCache2.condition.signalAll();
                            Unit unit2 = Unit.INSTANCE;
                            return;
                        } finally {
                            reentrantLock.unlock();
                        }
                    }
                }
            } catch (Throwable th) {
                reentrantLock = fileLruCache2.lock;
                reentrantLock.lock();
                fileLruCache2.isTrimInProgress = false;
                fileLruCache2.condition.signalAll();
                Unit unit3 = Unit.INSTANCE;
                throw th;
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            reentrantLock2.unlock();
        }
    }

    public static final void access$renameToTargetAndTrim(FileLruCache fileLruCache, String str, File file) {
        fileLruCache.getClass();
        if (!file.renameTo(new File(fileLruCache.directory, Utility.md5hash(str)))) {
            file.delete();
        }
        ReentrantLock reentrantLock = fileLruCache.lock;
        reentrantLock.lock();
        try {
            if (!fileLruCache.isTrimPending) {
                fileLruCache.isTrimPending = true;
                FacebookSdk.getExecutor().execute(new DxDJysLV5r(fileLruCache, 8));
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static /* synthetic */ InputStream get$default(FileLruCache fileLruCache, String str, String str2, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return fileLruCache.get(str, str2);
    }

    public static /* synthetic */ OutputStream openPutStream$default(FileLruCache fileLruCache, String str, String str2, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return fileLruCache.openPutStream(str, str2);
    }

    public final void clearCache() {
        File[] listFiles = this.directory.listFiles(OyIbF7L6XB.Wja3o2vx62());
        this.lastClearCacheTime.set(System.currentTimeMillis());
        if (listFiles != null) {
            FacebookSdk.getExecutor().execute(new DxDJysLV5r(listFiles, 7));
        }
    }

    @Nullable
    public final InputStream get(@NotNull String str) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        return get$default(this, str, (String) null, 2, (Object) null);
    }

    @NotNull
    public final String getLocation() {
        String path = this.directory.getPath();
        C8255OooO0o0.OooOO0o(path, "directory.path");
        return path;
    }

    @NotNull
    public final InputStream interceptAndPut(@NotNull String str, @NotNull InputStream inputStream) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(inputStream, "input");
        return new OooO0O0(inputStream, openPutStream$default(this, str, (String) null, 2, (Object) null));
    }

    @NotNull
    public final OutputStream openPutStream(@NotNull String str) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        return openPutStream$default(this, str, (String) null, 2, (Object) null);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0005 */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0005 A[LOOP:0: B:1:0x0005->B:19:0x0005, LOOP_START, SYNTHETIC, Splitter:B:1:0x0005] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long sizeInBytesForTest() {
        /*
            r7 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r7.lock
            r0.lock()
        L_0x0005:
            boolean r1 = r7.isTrimPending     // Catch:{ all -> 0x002c }
            if (r1 != 0) goto L_0x002e
            boolean r1 = r7.isTrimInProgress     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x000e
            goto L_0x002e
        L_0x000e:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x002c }
            r0.unlock()
            java.io.File r0 = r7.directory
            java.io.File[] r0 = r0.listFiles()
            r1 = 0
            if (r0 == 0) goto L_0x002b
            int r3 = r0.length
            r4 = 0
        L_0x001f:
            if (r4 >= r3) goto L_0x002b
            r5 = r0[r4]
            long r5 = r5.length()
            long r1 = r1 + r5
            int r4 = r4 + 1
            goto L_0x001f
        L_0x002b:
            return r1
        L_0x002c:
            r1 = move-exception
            goto L_0x0034
        L_0x002e:
            java.util.concurrent.locks.Condition r1 = r7.condition     // Catch:{ InterruptedException -> 0x0005 }
            r1.await()     // Catch:{ InterruptedException -> 0x0005 }
            goto L_0x0005
        L_0x0034:
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FileLruCache.sizeInBytesForTest():long");
    }

    @NotNull
    public String toString() {
        return "{FileLruCache: tag:" + this.tag + " file:" + this.directory.getName() + '}';
    }

    @Nullable
    public final InputStream get(@NotNull String str, @Nullable String str2) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        File file = new File(this.directory, Utility.md5hash(str));
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
            try {
                JSONObject HISPj7KHQ7 = C3564OooO0o0.HISPj7KHQ7(bufferedInputStream);
                if (HISPj7KHQ7 == null) {
                    return null;
                }
                if (!C8255OooO0o0.OooO0o(HISPj7KHQ7.optString("key"), str)) {
                    bufferedInputStream.close();
                    return null;
                }
                String optString = HISPj7KHQ7.optString("tag", (String) null);
                if (str2 != null || C8255OooO0o0.OooO0o(str2, optString)) {
                    long time = new Date().getTime();
                    Logger.Companion companion = Logger.Companion;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    String str3 = TAG;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    companion.log(loggingBehavior, str3, "Setting lastModified to " + Long.valueOf(time) + " for " + file.getName());
                    file.setLastModified(time);
                    return bufferedInputStream;
                }
                bufferedInputStream.close();
                return null;
            } finally {
                bufferedInputStream.close();
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @NotNull
    public final OutputStream openPutStream(@NotNull String str, @Nullable String str2) throws IOException {
        C8255OooO0o0.OooOOO0(str, "key");
        File file = this.directory;
        File file2 = new File(file, "buffer" + bufferIndex.incrementAndGet());
        file2.delete();
        if (file2.createNewFile()) {
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new OooO00o(new FileOutputStream(file2), new FileLruCache$openPutStream$renameToTargetCallback$1(System.currentTimeMillis(), this, file2, str)), 8192);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", str);
                    if (!Utility.isNullOrEmpty(str2)) {
                        jSONObject.put("tag", str2);
                    }
                    String jSONObject2 = jSONObject.toString();
                    C8255OooO0o0.OooOO0o(jSONObject2, "header.toString()");
                    byte[] bytes = jSONObject2.getBytes(eyd3OXAZgV.HISPj7KHQ7);
                    C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
                    bufferedOutputStream.write(0);
                    bufferedOutputStream.write((bytes.length >> 16) & 255);
                    bufferedOutputStream.write((bytes.length >> 8) & 255);
                    bufferedOutputStream.write(bytes.length & 255);
                    bufferedOutputStream.write(bytes);
                    return bufferedOutputStream;
                } catch (JSONException e) {
                    Logger.Companion companion = Logger.Companion;
                    LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                    String str3 = TAG;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    companion.log(loggingBehavior, 5, str3, "Error creating JSON header for cache file: " + e);
                    throw new IOException(e.getMessage());
                } catch (Throwable th) {
                    bufferedOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                Logger.Companion companion2 = Logger.Companion;
                LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                String str4 = TAG;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                companion2.log(loggingBehavior2, 5, str4, "Error creating buffer output stream: " + e2);
                throw new IOException(e2.getMessage());
            }
        } else {
            throw new IOException("Could not create file at " + file2.getAbsolutePath());
        }
    }
}
