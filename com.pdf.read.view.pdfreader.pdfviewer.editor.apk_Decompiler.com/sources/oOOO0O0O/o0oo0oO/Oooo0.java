package oOOO0O0O.o0Oo0Oo;

import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

public final class Oooo0 implements OooOO0 {
    private static final int MAX_POOL_SIZE = 50;
    private static final List<C4647Oooo00o> messagePool = new ArrayList(50);
    private final Handler handler;

    public Oooo0(Handler handler2) {
        this.handler = handler2;
    }

    public static void HISPj7KHQ7(C4647Oooo00o oooo00o) {
        List<C4647Oooo00o> list = messagePool;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(oooo00o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.o0Oo0Oo.Oooo00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: oOOO0O0O.o0Oo0Oo.Oooo00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: oOOO0O0O.o0Oo0Oo.Oooo00o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0Oo0Oo.C4647Oooo00o R7N8DF4OVS() {
        /*
            java.util.List<oOOO0O0O.o0Oo0Oo.Oooo00o> r0 = messagePool
            monitor-enter(r0)
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0011
            oOOO0O0O.o0Oo0Oo.Oooo00o r1 = new oOOO0O0O.o0Oo0Oo.Oooo00o     // Catch:{ all -> 0x000f }
            r1.<init>()     // Catch:{ all -> 0x000f }
            goto L_0x001d
        L_0x000f:
            r1 = move-exception
            goto L_0x001f
        L_0x0011:
            int r1 = r0.size()     // Catch:{ all -> 0x000f }
            int r1 = r1 + -1
            java.lang.Object r1 = r0.remove(r1)     // Catch:{ all -> 0x000f }
            oOOO0O0O.o0Oo0Oo.Oooo00o r1 = (oOOO0O0O.o0Oo0Oo.C4647Oooo00o) r1     // Catch:{ all -> 0x000f }
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return r1
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo.Oooo0.R7N8DF4OVS():oOOO0O0O.o0Oo0Oo.Oooo00o");
    }

    public final C4647Oooo00o BsUTWEAMAI(int i, Object obj) {
        C4647Oooo00o R7N8DF4OVS = R7N8DF4OVS();
        R7N8DF4OVS.eyd3OXAZgV(this.handler.obtainMessage(i, obj), this);
        return R7N8DF4OVS;
    }

    public final C4647Oooo00o DxDJysLV5r(int i, int i2, int i3) {
        C4647Oooo00o R7N8DF4OVS = R7N8DF4OVS();
        R7N8DF4OVS.eyd3OXAZgV(this.handler.obtainMessage(i, i2, i3), this);
        return R7N8DF4OVS;
    }

    public final boolean OooO00o(int i) {
        return this.handler.sendEmptyMessage(i);
    }

    public final boolean OooO0O0(long j) {
        return this.handler.sendEmptyMessageAtTime(2, j);
    }

    public final boolean OooO0OO(C4647Oooo00o oooo00o) {
        return oooo00o.HISPj7KHQ7(this.handler);
    }

    public final void OyIbF7L6XB() {
        this.handler.removeMessages(2);
    }

    public final void SJowARcXwM() {
        this.handler.removeCallbacksAndMessages((Object) null);
    }

    public final boolean Wja3o2vx62() {
        return this.handler.hasMessages(0);
    }

    public final boolean cWbN6pumKk(Runnable runnable) {
        return this.handler.post(runnable);
    }

    public final C4647Oooo00o eyd3OXAZgV(int i) {
        C4647Oooo00o R7N8DF4OVS = R7N8DF4OVS();
        R7N8DF4OVS.eyd3OXAZgV(this.handler.obtainMessage(i), this);
        return R7N8DF4OVS;
    }
}
