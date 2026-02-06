package oOOO0O0O.oOO0O0o;

public final class R7N8DF4OVS implements Runnable {
    private final OyIbF7L6XB baseRandom;
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public R7N8DF4OVS(cWbN6pumKk cwbn6pumkk, OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = cwbn6pumkk;
        this.baseRandom = oyIbF7L6XB;
    }

    public final void run() {
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        cwbn6pumkk.entropy.set(this.baseRandom.HISPj7KHQ7(cwbn6pumkk.pause));
        cwbn6pumkk.seedAvailable.set(true);
    }
}
