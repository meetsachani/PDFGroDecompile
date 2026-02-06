package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OoooOOo  reason: case insensitive filesystem */
public final class C8393OoooOOo extends C8396OoooOoo {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _invoked$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8393OoooOOo.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    @NotNull
    private final Function1<Throwable, Unit> handler;

    public C8393OoooOOo(Function1 function1) {
        this.handler = function1;
    }

    public final void OooO0o0(Throwable th) {
        if (_invoked$volatile$FU.compareAndSet(this, 0, 1)) {
            this.handler.invoke(th);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
