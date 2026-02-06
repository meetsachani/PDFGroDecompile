package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class FileLock {
    private static final Map<String, Integer> a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final int f4053b;
    private final String c;

    static {
        System.loadLibrary("file_lock_pgl");
    }

    private FileLock(String str, int i) {
        this.c = str;
        this.f4053b = i;
    }

    public static FileLock a(String str) {
        try {
            int d = d(str);
            nLockFile(d);
            return new FileLock(str, d);
        } catch (Exception e) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("lock failed, file:", str, ", pid:");
            OooOOO0.append(Process.myPid());
            OooOOO0.append(" caused by:");
            OooOOO0.append(e.getMessage());
            throw new RuntimeException(OooOOO0.toString());
        }
    }

    public static FileLock b(String str) {
        try {
            int d = d(str);
            if (!nTryLock(d)) {
                return null;
            }
            return new FileLock(str, d);
        } catch (Exception e) {
            throw new RuntimeException(C3038OoooO.OooO0Oo(e, C2371HISPj7KHQ7.OooOOO0("try lock failed, file:", str, " caused by:")));
        }
    }

    public static FileLock c(String str) throws Exception {
        try {
            int d = d(str);
            if (nTryLock(d)) {
                return new FileLock(str, d);
            }
            new FileLock(str, d).b();
            return null;
        } catch (Exception e) {
            throw new RuntimeException(C3038OoooO.OooO0Oo(e, C2371HISPj7KHQ7.OooOOO0("try lock failed, file:", str, " caused by:")));
        }
    }

    private static int d(String str) throws Exception {
        Integer num;
        Map<String, Integer> map = a;
        synchronized (map) {
            try {
                num = map.get(str);
                if (num == null) {
                    new File(str).getParentFile().mkdirs();
                    num = Integer.valueOf(nGetFD(str));
                    map.put(str, num);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return num.intValue();
    }

    private static native int nGetFD(String str) throws Exception;

    private static native void nLockFile(int i) throws Exception;

    private static native void nLockFileSegment(int i, int i2) throws Exception;

    private static native void nRelease(int i) throws Exception;

    private static native boolean nTryLock(int i) throws Exception;

    private static native void nUnlockFile(int i) throws Exception;

    public static FileLock a(String str, int i) {
        try {
            int d = d(str);
            nLockFileSegment(d, i);
            return new FileLock(str, d);
        } catch (Exception e) {
            throw new RuntimeException(C3038OoooO.OooO0Oo(e, C2371HISPj7KHQ7.OooOOO0("lock segment failed, file:", str, " caused by:")));
        }
    }

    public final void b() {
        Integer remove;
        Map<String, Integer> map = a;
        synchronized (map) {
            remove = map.remove(this.c);
        }
        try {
            nRelease(remove.intValue());
        } catch (Exception e) {
            throw new RuntimeException("release lock failed, file:" + this.c + " caused by:" + e.getMessage());
        }
    }

    public final void a() {
        try {
            nUnlockFile(this.f4053b);
        } catch (Exception unused) {
            throw new RuntimeException("release lock failed，path:" + this.c);
        }
    }
}
