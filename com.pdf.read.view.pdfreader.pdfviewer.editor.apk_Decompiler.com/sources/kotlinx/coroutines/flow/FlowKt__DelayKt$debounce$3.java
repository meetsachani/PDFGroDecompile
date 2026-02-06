package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class FlowKt__DelayKt$debounce$3 extends Lambda implements Function1<Object, Long> {
    final /* synthetic */ Function1<Object, C8326HISPj7KHQ7> $timeout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounce$3(Function1<Object, C8326HISPj7KHQ7> function1) {
        super(1);
        this.$timeout = function1;
    }

    @NotNull
    public final Long invoke(Object obj) {
        return Long.valueOf(HISPj7KHQ7.OooO0OO(this.$timeout.invoke(obj).OooO0OO()));
    }
}
