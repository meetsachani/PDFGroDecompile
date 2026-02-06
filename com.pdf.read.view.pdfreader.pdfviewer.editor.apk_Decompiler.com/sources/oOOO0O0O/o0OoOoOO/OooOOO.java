package oOOO0O0O.o0OOOoOo;

import oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7;

public final class OooOOO implements Runnable {
    private final Runnable delegate;

    public OooOOO(Runnable runnable) {
        this.delegate = runnable;
    }

    public final void run() {
        try {
            this.delegate.run();
        } catch (Exception e) {
            C4126HISPj7KHQ7.eyd3OXAZgV("Executor", "Background execution failure.", e);
        }
    }
}
