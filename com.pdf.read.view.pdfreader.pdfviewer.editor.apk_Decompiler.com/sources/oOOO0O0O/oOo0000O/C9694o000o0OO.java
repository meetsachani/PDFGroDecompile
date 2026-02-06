package oOOO0O0O.oOo0000O;

import java.util.concurrent.TimeUnit;

/* renamed from: oOOO0O0O.oOo0000O.o000o0OO  reason: case insensitive filesystem */
public final class C9694o000o0OO implements Runnable {
    public final /* synthetic */ C9695o000o0Oo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C9694o000o0OO(C9695o000o0Oo o000o0oo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o000o0oo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C9695o000o0Oo o000o0oo = this.o0000OO;
                if (!o000o0oo.enabled) {
                    o000o0oo.wakeUp = null;
                    return;
                }
                long OyIbF7L6XB = o000o0oo.OyIbF7L6XB();
                if (o000o0oo.runAtNanos - OyIbF7L6XB > 0) {
                    o000o0oo.wakeUp = o000o0oo.scheduler.schedule(new C9694o000o0OO(o000o0oo, 1), o000o0oo.runAtNanos - OyIbF7L6XB, TimeUnit.NANOSECONDS);
                    return;
                }
                o000o0oo.enabled = false;
                o000o0oo.wakeUp = null;
                o000o0oo.runnable.run();
                return;
            default:
                C9695o000o0Oo o000o0oo2 = this.o0000OO;
                o000o0oo2.serializingExecutor.execute(new C9694o000o0OO(o000o0oo2, 0));
                return;
        }
    }
}
