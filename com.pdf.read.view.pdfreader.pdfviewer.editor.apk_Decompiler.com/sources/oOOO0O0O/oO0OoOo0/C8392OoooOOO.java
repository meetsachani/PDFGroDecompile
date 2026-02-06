package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OoooOOO  reason: case insensitive filesystem */
public final class C8392OoooOOO extends C8406OyIbF7L6XB {
    @NotNull
    private final Function1<Throwable, Unit> handler;

    public C8392OoooOOO(Function1 function1) {
        this.handler = function1;
    }

    public final void BsUTWEAMAI(Throwable th) {
        this.handler.invoke(th);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BsUTWEAMAI((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final String toString() {
        return "InvokeOnCancel[" + this.handler.getClass().getSimpleName() + '@' + C8368OooOo0o.OooOooo(this) + ']';
    }
}
