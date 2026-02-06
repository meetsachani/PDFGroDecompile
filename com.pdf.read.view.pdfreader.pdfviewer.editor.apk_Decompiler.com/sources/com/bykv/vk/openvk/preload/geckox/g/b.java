package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class b {
    private static final Map<String, Lock> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static ReentrantLock f4045b = new ReentrantLock();
    private String c;
    private FileLock d;

    private b(String str, FileLock fileLock) {
        this.c = str;
        this.d = fileLock;
    }

    public static b a(String str) throws Exception {
        f4045b.lock();
        try {
            FileLock a2 = FileLock.a(str);
            Map<String, Lock> map = a;
            Lock lock = map.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            lock.lock();
            return new b(str, a2);
        } catch (Exception e) {
            f4045b.unlock();
            throw e;
        }
    }

    public final void a() {
        try {
            this.d.a();
            this.d.b();
            Lock lock = a.get(this.c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f4045b.unlock();
        }
    }
}
