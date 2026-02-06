package oOOO0O0O.o0O00Ooo;

import java.util.ArrayDeque;
import java.util.Queue;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O00Ooo.OooOoOO  reason: case insensitive filesystem */
public final class C3678OooOoOO {
    private static final Queue<C3678OooOoOO> KEY_QUEUE = new ArrayDeque(0);
    private int height;
    private Object model;
    private int width;

    static {
        int i = OooO0o.HISPj7KHQ7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.o0O00Ooo.OooOoOO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: oOOO0O0O.o0O00Ooo.OooOoOO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: oOOO0O0O.o0O00Ooo.OooOoOO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0O00Ooo.C3678OooOoOO HISPj7KHQ7(java.lang.Object r2) {
        /*
            java.util.Queue<oOOO0O0O.o0O00Ooo.OooOoOO> r0 = KEY_QUEUE
            monitor-enter(r0)
            java.lang.Object r1 = r0.poll()     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0O00Ooo.OooOoOO r1 = (oOOO0O0O.o0O00Ooo.C3678OooOoOO) r1     // Catch:{ all -> 0x0019 }
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            if (r1 != 0) goto L_0x0011
            oOOO0O0O.o0O00Ooo.OooOoOO r1 = new oOOO0O0O.o0O00Ooo.OooOoOO
            r1.<init>()
        L_0x0011:
            r1.model = r2
            r2 = 0
            r1.width = r2
            r1.height = r2
            return r1
        L_0x0019:
            r2 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00Ooo.C3678OooOoOO.HISPj7KHQ7(java.lang.Object):oOOO0O0O.o0O00Ooo.OooOoOO");
    }

    public final void Wja3o2vx62() {
        Queue<C3678OooOoOO> queue = KEY_QUEUE;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3678OooOoOO)) {
            return false;
        }
        C3678OooOoOO oooOoOO = (C3678OooOoOO) obj;
        return this.width == oooOoOO.width && this.height == oooOoOO.height && this.model.equals(oooOoOO.model);
    }

    public final int hashCode() {
        return this.model.hashCode() + (((this.height * 31) + this.width) * 31);
    }
}
