package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MutexImpl$onSelectCancellationUnlockConstructor$1 extends Lambda implements Function3<C8586R7N8DF4OVS, Object, Object, Function1<? super Throwable, ? extends Unit>> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutexImpl$onSelectCancellationUnlockConstructor$1(Wja3o2vx62 wja3o2vx62) {
        super(3);
        this.this$0 = wja3o2vx62;
    }

    @NotNull
    public final Function1<Throwable, Unit> invoke(@NotNull C8586R7N8DF4OVS r7n8df4ovs, @Nullable final Object obj, @Nullable Object obj2) {
        final Wja3o2vx62 wja3o2vx62 = this.this$0;
        return new Function1<Throwable, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Throwable th) {
                wja3o2vx62.OyIbF7L6XB(obj);
            }
        };
    }
}
