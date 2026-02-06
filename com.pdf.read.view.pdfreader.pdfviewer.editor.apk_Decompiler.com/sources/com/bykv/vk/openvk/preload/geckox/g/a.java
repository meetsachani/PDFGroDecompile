package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class a {
    private static final Map<String, Lock> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private FileLock f4044b;
    private String c;

    private a(String str, FileLock fileLock) {
        this.c = str;
        this.f4044b = fileLock;
    }

    public static a a(String str) throws Exception {
        Lock lock;
        Map<String, Lock> map = a;
        synchronized (map) {
            try {
                lock = map.get(str);
                if (lock == null) {
                    lock = new ReentrantLock();
                    map.put(str, lock);
                }
                if (!lock.tryLock()) {
                    return null;
                }
                FileLock c2 = FileLock.c(str);
                if (c2 == null) {
                    lock.unlock();
                    return null;
                }
                a aVar = new a(str, c2);
                return aVar;
            } catch (Exception e) {
                lock.lock();
                com.bykv.vk.openvk.preload.geckox.utils.a.a((Throwable) new RuntimeException(e));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        Map<String, Lock> map = a;
        synchronized (map) {
            try {
                this.f4044b.a();
                this.f4044b.b();
                map.get(this.c).unlock();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
