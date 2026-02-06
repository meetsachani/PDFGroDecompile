package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import kotlinx.coroutines.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.o0ooOO0  reason: case insensitive filesystem */
public final class C8416o0ooOO0 implements Runnable {
    @NotNull
    private final C8346OooO00o continuation;
    @NotNull
    private final eyd3OXAZgV dispatcher;

    public C8416o0ooOO0(eyd3OXAZgV eyd3oxazgv, C8347OooO0O0 oooO0O0) {
        this.dispatcher = eyd3oxazgv;
        this.continuation = oooO0O0;
    }

    public final void run() {
        this.continuation.OooOO0o(this.dispatcher, Unit.INSTANCE);
    }
}
