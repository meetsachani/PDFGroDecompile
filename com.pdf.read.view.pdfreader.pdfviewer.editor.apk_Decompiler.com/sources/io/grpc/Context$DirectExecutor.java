package io.grpc;

import java.util.concurrent.Executor;

enum Context$DirectExecutor implements Executor {
    INSTANCE;

    public void execute(Runnable runnable) {
        runnable.run();
    }

    public String toString() {
        return "Context.DirectExecutor";
    }
}
