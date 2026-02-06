package oOOO0O0O.o0oO0O0o;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;
import oOOO0O0O.o0O00O0.BsUTWEAMAI;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0oO0O0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4811Wja3o2vx62 {
    private final Queue<BsUTWEAMAI> pool = new ArrayDeque(0);

    public C4811Wja3o2vx62() {
        int i = OooO0o.HISPj7KHQ7;
    }

    public final synchronized BsUTWEAMAI HISPj7KHQ7(ByteBuffer byteBuffer) {
        BsUTWEAMAI poll;
        try {
            poll = this.pool.poll();
            if (poll == null) {
                poll = new BsUTWEAMAI();
            }
            poll.cWbN6pumKk(byteBuffer);
        } catch (Throwable th) {
            throw th;
        }
        return poll;
    }

    public final synchronized void Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.HISPj7KHQ7();
        this.pool.offer(bsUTWEAMAI);
    }
}
