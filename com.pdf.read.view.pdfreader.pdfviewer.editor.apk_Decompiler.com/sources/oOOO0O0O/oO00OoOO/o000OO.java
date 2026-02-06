package oOOO0O0O.oO00ooOo;

public final class o000OO implements Runnable {
    public boolean o0000OO;
    public final Runnable o0000OO0;
    public boolean o0000OOO;

    public o000OO(Runnable runnable) {
        this.o0000OO0 = runnable;
    }

    public final void run() {
        if (!this.o0000OO) {
            this.o0000OOO = true;
            this.o0000OO0.run();
        }
    }
}
