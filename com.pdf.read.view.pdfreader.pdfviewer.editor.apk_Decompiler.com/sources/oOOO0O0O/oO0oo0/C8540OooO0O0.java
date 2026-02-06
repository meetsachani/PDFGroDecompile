package oOOO0O0O.oO0oo0;

import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.oO0oo0.OooO0O0  reason: case insensitive filesystem */
public final class C8540OooO0O0 extends C8544OyIbF7L6XB {
    public final Runnable o0000OOO;

    public C8540OooO0O0(Runnable runnable, long j, C8539OooO00o oooO00o) {
        super(j, oooO00o);
        this.o0000OOO = runnable;
    }

    public final void run() {
        try {
            this.o0000OOO.run();
        } finally {
            this.o0000OO.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.o0000OOO;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(C8368OooOo0o.OooOooo(runnable));
        sb.append(", ");
        sb.append(this.o0000OO0);
        sb.append(", ");
        sb.append(this.o0000OO);
        sb.append(']');
        return sb.toString();
    }
}
