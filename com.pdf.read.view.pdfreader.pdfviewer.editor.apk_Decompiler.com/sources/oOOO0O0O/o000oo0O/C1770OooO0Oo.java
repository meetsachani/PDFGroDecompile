package oOOO0O0O.o000oo0o;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000oo0o.OooO0Oo  reason: case insensitive filesystem */
public final class C1770OooO0Oo implements Runnable {
    private final List<OooO0OO> mInitCallbacks;
    private final int mLoadState;
    private final Throwable mThrowable;

    public C1770OooO0Oo(List list, int i, Throwable th) {
        eyd3OXAZgV.OooO0Oo(list, "initCallbacks cannot be null");
        this.mInitCallbacks = new ArrayList(list);
        this.mLoadState = i;
        this.mThrowable = th;
    }

    public final void run() {
        int size = this.mInitCallbacks.size();
        int i = 0;
        if (this.mLoadState != 1) {
            while (i < size) {
                this.mInitCallbacks.get(i).HISPj7KHQ7();
                i++;
            }
            return;
        }
        while (i < size) {
            this.mInitCallbacks.get(i).Wja3o2vx62();
            i++;
        }
    }
}
