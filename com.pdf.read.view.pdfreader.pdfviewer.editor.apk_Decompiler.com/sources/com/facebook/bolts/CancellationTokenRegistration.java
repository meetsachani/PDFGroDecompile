package com.facebook.bolts;

import java.io.Closeable;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CancellationTokenRegistration implements Closeable {
    @Nullable
    private Runnable action;
    private boolean closed;
    @Nullable
    private CancellationTokenSource tokenSource;

    public CancellationTokenRegistration(@NotNull CancellationTokenSource cancellationTokenSource, @Nullable Runnable runnable) {
        C8255OooO0o0.OooOOO0(cancellationTokenSource, "tokenSource");
        this.action = runnable;
        this.tokenSource = cancellationTokenSource;
    }

    public void close() {
        synchronized (this) {
            try {
                if (!this.closed) {
                    this.closed = true;
                    CancellationTokenSource cancellationTokenSource = this.tokenSource;
                    if (cancellationTokenSource != null) {
                        cancellationTokenSource.unregister$facebook_bolts_release(this);
                    }
                    this.tokenSource = null;
                    this.action = null;
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void runAction$facebook_bolts_release() {
        synchronized (this) {
            try {
                if (!this.closed) {
                    Runnable runnable = this.action;
                    if (runnable != null) {
                        runnable.run();
                    }
                    close();
                    Unit unit = Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("Object already closed".toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
