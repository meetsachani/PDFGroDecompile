package io.grpc.stub;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

final class ClientCalls$ThreadlessExecutor extends ConcurrentLinkedQueue<Runnable> implements Executor {
    private static final Object SHUTDOWN = new Object();
    private static final Logger log = Logger.getLogger(ClientCalls$ThreadlessExecutor.class.getName());
    private volatile Object waiter;

    private static void runQuietly(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            log.log(Level.WARNING, "Runnable threw exception", th);
        }
    }

    private static void throwIfInterrupted() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
    }

    public void execute(Runnable runnable) {
        add(runnable);
        Object obj = this.waiter;
        if (obj != SHUTDOWN) {
            LockSupport.unpark((Thread) obj);
        } else if (remove(runnable) && Wja3o2vx62.HISPj7KHQ7) {
            throw new RejectedExecutionException();
        }
    }

    public void shutdown() {
        this.waiter = SHUTDOWN;
        while (true) {
            Runnable runnable = (Runnable) poll();
            if (runnable != null) {
                runQuietly(runnable);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public void waitAndDrain() throws InterruptedException {
        Runnable runnable;
        throwIfInterrupted();
        Runnable runnable2 = (Runnable) poll();
        if (runnable2 == null) {
            this.waiter = Thread.currentThread();
            while (true) {
                try {
                    runnable = (Runnable) poll();
                    if (runnable != null) {
                        break;
                    }
                    LockSupport.park(this);
                    throwIfInterrupted();
                } catch (Throwable th) {
                    this.waiter = null;
                    throw th;
                }
            }
            this.waiter = null;
            runnable2 = runnable;
        }
        do {
            runQuietly(runnable2);
            runnable2 = (Runnable) poll();
        } while (runnable2 != null);
    }
}
