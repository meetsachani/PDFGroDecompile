package oOOO0O0O.o00OooO;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: oOOO0O0O.o00OooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2632Wja3o2vx62 {
    private static final C2631HISPj7KHQ7 Companion = new Object();
    private static final String TAG = "SupportSQLiteLock";
    private static final Map<String, Lock> threadLocksMap = new HashMap();
    private FileChannel lockChannel;
    private final File lockFile;
    private final boolean processLock;
    private final Lock threadLock;

    public C2632Wja3o2vx62(String str, File file, boolean z) {
        Lock lock;
        this.processLock = z;
        this.lockFile = file != null ? new File(file, str.concat(".lck")) : null;
        Companion.getClass();
        Map<String, Lock> map = threadLocksMap;
        synchronized (map) {
            try {
                Lock lock2 = map.get(str);
                if (lock2 == null) {
                    lock2 = new ReentrantLock();
                    map.put(str, lock2);
                }
                lock = lock2;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.threadLock = lock;
    }

    public final void HISPj7KHQ7(boolean z) {
        this.threadLock.lock();
        if (z) {
            try {
                File file = this.lockFile;
                if (file != null) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileChannel channel = new FileOutputStream(this.lockFile).getChannel();
                    channel.lock();
                    this.lockChannel = channel;
                    return;
                }
                throw new IOException("No lock directory was provided.");
            } catch (IOException e) {
                this.lockChannel = null;
                Log.w(TAG, "Unable to grab file lock.", e);
            }
        }
    }

    public final void eyd3OXAZgV() {
        try {
            FileChannel fileChannel = this.lockChannel;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.threadLock.unlock();
    }
}
