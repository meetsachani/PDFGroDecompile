package oOOO0O0O.oO0oOoO0;

import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.o00oO0o  reason: case insensitive filesystem */
public final class C8414o00oO0o extends C8398Ooooo0o {
    @NotNull
    private final C8347OooO0O0 continuation;

    public C8414o00oO0o(C8399OooooO0 oooooO0) {
        this.continuation = oooooO0;
    }

    public final void OooO0o0(Throwable th) {
        Object Oooo0oo = OooO0Oo().Oooo0oo();
        if (Oooo0oo instanceof C8358OooOOO0) {
            this.continuation.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(((C8358OooOOO0) Oooo0oo).HISPj7KHQ7)));
        } else {
            this.continuation.resumeWith(Result.m4391constructorimpl(C8405Ooooooo.cWbN6pumKk(Oooo0oo)));
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
