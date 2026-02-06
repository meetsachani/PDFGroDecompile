package oOOO0O0O.oO0oOoO0;

import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class o00oO0O extends C8398Ooooo0o {
    @NotNull
    private final C9872eyd3OXAZgV<Unit> continuation;

    public o00oO0O(C8347OooO0O0 oooO0O0) {
        this.continuation = oooO0O0;
    }

    public final void OooO0o0(Throwable th) {
        this.continuation.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
