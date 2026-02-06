package oOOO0O0O.o0O00OOO;

import java.util.ArrayDeque;
import java.util.Queue;
import oOOO0O0O.o0O0OO0O.OooO0o;

public abstract class eyd3OXAZgV {
    private static final int MAX_SIZE = 20;
    private final Queue<OooO0o> keyPool = new ArrayDeque(20);

    public eyd3OXAZgV() {
        int i = OooO0o.HISPj7KHQ7;
    }

    public abstract OooO0o HISPj7KHQ7();

    public final OooO0o Wja3o2vx62() {
        OooO0o poll = this.keyPool.poll();
        return poll == null ? HISPj7KHQ7() : poll;
    }

    public final void eyd3OXAZgV(OooO0o oooO0o) {
        if (this.keyPool.size() < 20) {
            this.keyPool.offer(oooO0o);
        }
    }
}
