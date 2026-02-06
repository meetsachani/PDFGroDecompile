package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

final class Updater$reconcile$1 extends Lambda implements Function2<Object, Unit, Unit> {
    final /* synthetic */ Function1<Object, Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Updater$reconcile$1(Function1<Object, Unit> function1) {
        super(2);
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(obj, (Unit) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(Object obj, Unit unit) {
        this.$block.invoke(obj);
    }
}
