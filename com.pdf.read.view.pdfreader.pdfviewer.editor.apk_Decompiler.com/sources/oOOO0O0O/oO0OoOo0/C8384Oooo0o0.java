package oOOO0O0O.oO0oOoO0;

import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.Oooo0o0  reason: case insensitive filesystem */
public final class C8384Oooo0o0 extends C8383Oooo0o {
    @NotNull
    private final Runnable block;

    public C8384Oooo0o0(Runnable runnable, long j) {
        super(j);
        this.block = runnable;
    }

    public final void run() {
        this.block.run();
    }

    public final String toString() {
        return super.toString() + this.block;
    }
}
