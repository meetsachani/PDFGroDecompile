package oOOO0O0O.oOOO0OO;

import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.oOOO0OO.OooO0O0  reason: case insensitive filesystem */
public final class C9207OooO0O0 {
    private static final List<C9207OooO0O0> pendingPostPool = new ArrayList();
    public Object HISPj7KHQ7;
    public OooOO0 Wja3o2vx62;
    public C9207OooO0O0 eyd3OXAZgV;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOOO0OO.OooO0O0, java.lang.Object] */
    public static C9207OooO0O0 HISPj7KHQ7(OooOO0 oooOO0, Object obj) {
        List<C9207OooO0O0> list = pendingPostPool;
        synchronized (list) {
            try {
                int size = list.size();
                if (size > 0) {
                    C9207OooO0O0 remove = list.remove(size - 1);
                    remove.HISPj7KHQ7 = obj;
                    remove.Wja3o2vx62 = oooOO0;
                    remove.eyd3OXAZgV = null;
                    return remove;
                }
                ? obj2 = new Object();
                obj2.HISPj7KHQ7 = obj;
                obj2.Wja3o2vx62 = oooOO0;
                return obj2;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public static void Wja3o2vx62(C9207OooO0O0 oooO0O0) {
        oooO0O0.HISPj7KHQ7 = null;
        oooO0O0.Wja3o2vx62 = null;
        oooO0O0.eyd3OXAZgV = null;
        List<C9207OooO0O0> list = pendingPostPool;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(oooO0O0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
