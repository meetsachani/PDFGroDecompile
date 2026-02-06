package androidx.compose.ui.input.pointer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class SuspendingPointerInputFilter$awaitPointerEventScope$2$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ eyd3OXAZgV $handlerCoroutine;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SuspendingPointerInputFilter$awaitPointerEventScope$2$2(eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$handlerCoroutine = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.$handlerCoroutine.eyd3OXAZgV(th);
    }
}
