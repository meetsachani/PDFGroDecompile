package oOOO0O0O.oO0oOoo0;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.HISPj7KHQ7;
import kotlinx.coroutines.flow.internal.SafeCollector;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoo0.OoooOOo  reason: case insensitive filesystem */
public final class C8493OoooOOo extends HISPj7KHQ7 {
    @NotNull
    private final Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> block;

    public C8493OoooOOo(Function2 function2) {
        this.block = function2;
    }

    public final Object DxDJysLV5r(SafeCollector safeCollector, C9872eyd3OXAZgV eyd3oxazgv) {
        Object invoke = this.block.invoke(safeCollector, eyd3oxazgv);
        return invoke == CoroutineSingletons.COROUTINE_SUSPENDED ? invoke : Unit.INSTANCE;
    }
}
