package oOOO0O0O.o00O00O;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOo00 implements OooO0O0 {
    private static final int MAX_POOL_SIZE = 50;
    private static final List<C1916OooOOoo> messagePool = new ArrayList(50);
    private final Handler handler;

    public OooOo00(Handler handler2) {
        this.handler = handler2;
    }

    public static void HISPj7KHQ7(C1916OooOOoo oooOOoo) {
        List<C1916OooOOoo> list = messagePool;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(oooOOoo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.o00O00O.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: oOOO0O0O.o00O00O.OooOOoo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: oOOO0O0O.o00O00O.OooOOoo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00O00O.C1916OooOOoo cWbN6pumKk() {
        /*
            java.util.List<oOOO0O0O.o00O00O.OooOOoo> r0 = messagePool
            monitor-enter(r0)
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0011
            oOOO0O0O.o00O00O.OooOOoo r1 = new oOOO0O0O.o00O00O.OooOOoo     // Catch:{ all -> 0x000f }
            r1.<init>()     // Catch:{ all -> 0x000f }
            goto L_0x001d
        L_0x000f:
            r1 = move-exception
            goto L_0x001f
        L_0x0011:
            int r1 = r0.size()     // Catch:{ all -> 0x000f }
            int r1 = r1 + -1
            java.lang.Object r1 = r0.remove(r1)     // Catch:{ all -> 0x000f }
            oOOO0O0O.o00O00O.OooOOoo r1 = (oOOO0O0O.o00O00O.C1916OooOOoo) r1     // Catch:{ all -> 0x000f }
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r1
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00O.OooOo00.cWbN6pumKk():oOOO0O0O.o00O00O.OooOOoo");
    }

    public final C1916OooOOoo BsUTWEAMAI(int i, int i2) {
        C1916OooOOoo cWbN6pumKk = cWbN6pumKk();
        cWbN6pumKk.eyd3OXAZgV(this.handler.obtainMessage(1, i, i2), this);
        return cWbN6pumKk;
    }

    public final C1916OooOOoo DxDJysLV5r(int i) {
        C1916OooOOoo cWbN6pumKk = cWbN6pumKk();
        cWbN6pumKk.eyd3OXAZgV(this.handler.obtainMessage(i), this);
        return cWbN6pumKk;
    }

    public final void OooO00o(int i) {
        C8253OooO0Oo.OooO0oo(i != 0);
        this.handler.removeMessages(i);
    }

    public final boolean OooO0O0(int i) {
        return this.handler.sendEmptyMessage(i);
    }

    public final boolean OooO0OO(long j) {
        return this.handler.sendEmptyMessageAtTime(2, j);
    }

    public final boolean OooO0Oo(C1916OooOOoo oooOOoo) {
        return oooOOoo.HISPj7KHQ7(this.handler);
    }

    public final void OyIbF7L6XB() {
        this.handler.removeCallbacksAndMessages((Object) null);
    }

    public final C1916OooOOoo R7N8DF4OVS(int i, Object obj) {
        C1916OooOOoo cWbN6pumKk = cWbN6pumKk();
        cWbN6pumKk.eyd3OXAZgV(this.handler.obtainMessage(i, obj), this);
        return cWbN6pumKk;
    }

    public final boolean SJowARcXwM(Runnable runnable) {
        return this.handler.post(runnable);
    }

    public final Looper Wja3o2vx62() {
        return this.handler.getLooper();
    }

    public final boolean eyd3OXAZgV() {
        return this.handler.hasMessages(1);
    }
}
