package oOOO0O0O.oO0oOoO0;

import kotlinx.coroutines.R7N8DF4OVS;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oo00O.C8573OooOo0;
import oOOO0O0O.oO0oo00O.C8574OooOo00;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoO0.Oooo0o  reason: case insensitive filesystem */
public abstract class C8383Oooo0o implements Runnable, Comparable, C8378Oooo000, C8573OooOo0 {
    @Nullable
    private volatile Object _heap;
    private int index = -1;
    public long o0000OO0;

    public C8383Oooo0o(long j) {
        this.o0000OO0 = j;
    }

    public final void BsUTWEAMAI(C8385Oooo0oO oooo0oO) {
        if (this._heap != C8376Oooo.DISPOSED_TASK) {
            this._heap = oooo0oO;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final int DxDJysLV5r(long j, C8385Oooo0oO oooo0oO, R7N8DF4OVS r7n8df4ovs) {
        synchronized (this) {
            if (this._heap == C8376Oooo.DISPOSED_TASK) {
                return 2;
            }
            synchronized (oooo0oO) {
                try {
                    C8383Oooo0o oooo0o = (C8383Oooo0o) oooo0oO.Wja3o2vx62();
                    int i = R7N8DF4OVS.o0000OO;
                    if (r7n8df4ovs.o000OO()) {
                        return 1;
                    }
                    if (oooo0o == null) {
                        oooo0oO.HISPj7KHQ7 = j;
                    } else {
                        long j2 = oooo0o.o0000OO0;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - oooo0oO.HISPj7KHQ7 > 0) {
                            oooo0oO.HISPj7KHQ7 = j;
                        }
                    }
                    long j3 = this.o0000OO0;
                    long j4 = oooo0oO.HISPj7KHQ7;
                    if (j3 - j4 < 0) {
                        this.o0000OO0 = j4;
                    }
                    oooo0oO.HISPj7KHQ7(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void R7N8DF4OVS(int i) {
        this.index = i;
    }

    public final C8574OooOo00 Wja3o2vx62() {
        Object obj = this._heap;
        if (obj instanceof C8574OooOo00) {
            return (C8574OooOo00) obj;
        }
        return null;
    }

    public final int compareTo(Object obj) {
        int i = ((this.o0000OO0 - ((C8383Oooo0o) obj).o0000OO0) > 0 ? 1 : ((this.o0000OO0 - ((C8383Oooo0o) obj).o0000OO0) == 0 ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        return i < 0 ? -1 : 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0012, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0036, code lost:
        throw r0;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void dispose() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2._heap     // Catch:{ all -> 0x0012 }
            oOOO0O0O.oO0oo00O.OooOOOo r1 = oOOO0O0O.oO0oOoO0.C8376Oooo.DISPOSED_TASK     // Catch:{ all -> 0x0012 }
            if (r0 != r1) goto L_0x000b
            monitor-exit(r2)
            return
        L_0x000b:
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOoO0.C8385Oooo0oO     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0014
            oOOO0O0O.oO0oOoO0.Oooo0oO r0 = (oOOO0O0O.oO0oOoO0.C8385Oooo0oO) r0     // Catch:{ all -> 0x0012 }
            goto L_0x0015
        L_0x0012:
            r0 = move-exception
            goto L_0x0035
        L_0x0014:
            r0 = 0
        L_0x0015:
            if (r0 == 0) goto L_0x002b
            monitor-enter(r0)     // Catch:{ all -> 0x0012 }
            oOOO0O0O.oO0oo00O.OooOo00 r1 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x001f
            goto L_0x0026
        L_0x001f:
            int r1 = r2.eyd3OXAZgV()     // Catch:{ all -> 0x0028 }
            r0.DxDJysLV5r(r1)     // Catch:{ all -> 0x0028 }
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            goto L_0x002b
        L_0x0028:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r1     // Catch:{ all -> 0x0012 }
        L_0x002b:
            oOOO0O0O.oO0oo00O.OooOOOo r0 = oOOO0O0O.oO0oOoO0.C8376Oooo.DISPOSED_TASK     // Catch:{ all -> 0x0012 }
            r2._heap = r0     // Catch:{ all -> 0x0012 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0012 }
            monitor-exit(r2)
            return
        L_0x0035:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOoO0.C8383Oooo0o.dispose():void");
    }

    public final int eyd3OXAZgV() {
        return this.index;
    }

    public String toString() {
        return C0810OooO0o.OooO(new StringBuilder("Delayed[nanos="), this.o0000OO0, ']');
    }
}
