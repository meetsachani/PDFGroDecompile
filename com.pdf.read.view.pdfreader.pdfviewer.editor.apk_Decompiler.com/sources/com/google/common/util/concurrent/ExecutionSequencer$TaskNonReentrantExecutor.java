package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Ooooo0.C5529OooOOo;
import oOOO0O0O.o0Ooooo0.C5530OooOOo0;

final class ExecutionSequencer$TaskNonReentrantExecutor extends AtomicReference<ExecutionSequencer$RunningState> implements Executor, Runnable {
    Executor delegate;
    C5529OooOOo sequencer;
    Thread submitting;
    Runnable task;

    public /* synthetic */ ExecutionSequencer$TaskNonReentrantExecutor(Executor executor, C5529OooOOo oooOOo, C5530OooOOo0 oooOOo0) {
        this(executor, oooOOo);
    }

    /* access modifiers changed from: private */
    public boolean trySetCancelled() {
        return compareAndSet(ExecutionSequencer$RunningState.NOT_RUN, ExecutionSequencer$RunningState.CANCELLED);
    }

    /* access modifiers changed from: private */
    public boolean trySetStarted() {
        return compareAndSet(ExecutionSequencer$RunningState.NOT_RUN, ExecutionSequencer$RunningState.STARTED);
    }

    public void execute(Runnable runnable) {
        if (get() == ExecutionSequencer$RunningState.CANCELLED) {
            this.delegate = null;
            return;
        }
        this.submitting = Thread.currentThread();
        try {
            throw null;
        } catch (Throwable th) {
            this.submitting = null;
            throw th;
        }
    }

    public void run() {
        if (Thread.currentThread() != this.submitting) {
            Runnable runnable = this.task;
            Objects.requireNonNull(runnable);
            this.task = null;
            runnable.run();
            return;
        }
        throw null;
    }

    private ExecutionSequencer$TaskNonReentrantExecutor(Executor executor, C5529OooOOo oooOOo) {
        super(ExecutionSequencer$RunningState.NOT_RUN);
        this.delegate = executor;
    }
}
