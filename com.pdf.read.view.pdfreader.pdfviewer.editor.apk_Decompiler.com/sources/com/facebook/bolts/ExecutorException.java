package com.facebook.bolts;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ExecutorException extends RuntimeException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExecutorException(@NotNull Exception exc) {
        super("An exception was thrown by an Executor", exc);
        C8255OooO0o0.OooOOO0(exc, "e");
    }
}
