package oOOO0O0O.o0O00Oo;

import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: oOOO0O0O.o0O00Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3637DxDJysLV5r {
    private static final int MAX_POOL_SIZE = 10;
    private final Queue<C3653eyd3OXAZgV> pool = new ArrayDeque();

    public final C3653eyd3OXAZgV HISPj7KHQ7() {
        C3653eyd3OXAZgV poll;
        synchronized (this.pool) {
            poll = this.pool.poll();
        }
        return poll == null ? new C3653eyd3OXAZgV() : poll;
    }

    public final void Wja3o2vx62(C3653eyd3OXAZgV eyd3oxazgv) {
        synchronized (this.pool) {
            try {
                if (this.pool.size() < 10) {
                    this.pool.offer(eyd3oxazgv);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
