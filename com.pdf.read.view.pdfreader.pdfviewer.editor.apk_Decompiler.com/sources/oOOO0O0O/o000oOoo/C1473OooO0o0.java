package oOOO0O0O.o000OoOo;

import java.util.concurrent.ThreadFactory;

/* renamed from: oOOO0O0O.o000OoOo.OooO0o0  reason: case insensitive filesystem */
public final class C1473OooO0o0 implements ThreadFactory {
    private int mPriority = 10;
    private String mThreadName = "fonts-androidx";

    public final Thread newThread(Runnable runnable) {
        return new C1471OooO0Oo(runnable, this.mThreadName, this.mPriority);
    }
}
