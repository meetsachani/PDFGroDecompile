package oOOO0O0O.o000oo0o;

import java.util.concurrent.ThreadFactory;

/* renamed from: oOOO0O0O.o000oo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C1767HISPj7KHQ7 implements ThreadFactory {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1767HISPj7KHQ7(String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.o0000OO0) {
            case 0:
                Thread thread = new Thread(runnable, this.o0000OO);
                thread.setPriority(10);
                return thread;
            case 1:
                return new Thread(runnable, this.o0000OO);
            default:
                return new Thread(runnable, this.o0000OO);
        }
    }
}
