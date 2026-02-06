package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OoooOo0  reason: case insensitive filesystem */
public final class C8394OoooOo0 extends C8398Ooooo0o {
    @NotNull
    private final Function1<Throwable, Unit> handler;

    public C8394OoooOo0(Function1 function1) {
        this.handler = function1;
    }

    public final void OooO0o0(Throwable th) {
        this.handler.invoke(th);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
