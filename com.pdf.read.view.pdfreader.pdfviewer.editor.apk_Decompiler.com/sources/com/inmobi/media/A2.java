package com.inmobi.media;

import java.util.concurrent.FutureTask;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class A2 extends FutureTask implements Comparable {
    public volatile V9 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public A2(Runnable runnable, V9 v9) {
        super(runnable, (Object) null);
        C8255OooO0o0.OooOOO0(v9, "priority");
        this.a = v9;
    }

    public final int compareTo(Object obj) {
        A2 a2 = (A2) obj;
        C8255OooO0o0.OooOOO0(a2, "other");
        return C8255OooO0o0.OooOOo(this.a.a, a2.a.a);
    }
}
