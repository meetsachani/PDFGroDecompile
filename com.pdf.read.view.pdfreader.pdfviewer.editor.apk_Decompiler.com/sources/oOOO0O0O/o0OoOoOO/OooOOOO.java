package oOOO0O0O.o0OOOoOo;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final class OooOOOO implements Executor {
    private final Executor delegate;

    public OooOOOO(ExecutorService executorService) {
        this.delegate = executorService;
    }

    public final void execute(Runnable runnable) {
        this.delegate.execute(new OooOOO(runnable));
    }
}
