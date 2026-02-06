package kotlinx.coroutines.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

final class OnUndeliveredElementKt$bindCancellationFun$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C9869SJowARcXwM $context;
    final /* synthetic */ Object $element;
    final /* synthetic */ Function1<Object, Unit> $this_bindCancellationFun;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OnUndeliveredElementKt$bindCancellationFun$1(Function1<Object, Unit> function1, Object obj, C9869SJowARcXwM sJowARcXwM) {
        super(1);
        this.$this_bindCancellationFun = function1;
        this.$element = obj;
        this.$context = sJowARcXwM;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull Throwable th) {
        Wja3o2vx62.Wja3o2vx62(this.$this_bindCancellationFun, this.$element, this.$context);
    }
}
