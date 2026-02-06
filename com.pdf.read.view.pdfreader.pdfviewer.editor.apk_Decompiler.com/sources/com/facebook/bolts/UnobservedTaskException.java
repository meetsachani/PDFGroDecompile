package com.facebook.bolts;

import org.jetbrains.annotations.Nullable;

public final class UnobservedTaskException extends RuntimeException {
    public UnobservedTaskException(@Nullable Throwable th) {
        super(th);
    }
}
