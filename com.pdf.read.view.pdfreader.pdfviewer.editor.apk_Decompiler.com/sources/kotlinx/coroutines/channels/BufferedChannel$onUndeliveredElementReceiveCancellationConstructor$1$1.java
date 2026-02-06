package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.internal.Wja3o2vx62;
import oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1 extends Lambda implements Function3<C8586R7N8DF4OVS, Object, Object, Function1<? super Throwable, ? extends Unit>> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(3);
        this.this$0 = hISPj7KHQ7;
    }

    @NotNull
    public final Function1<Throwable, Unit> invoke(@NotNull final C8586R7N8DF4OVS r7n8df4ovs, @Nullable Object obj, @Nullable final Object obj2) {
        final HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        return new Function1<Throwable, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull Throwable th) {
                if (obj2 != C8533eyd3OXAZgV.OooO0oo()) {
                    Wja3o2vx62.Wja3o2vx62(hISPj7KHQ7.o0000OO0, obj2, r7n8df4ovs.getContext());
                }
            }
        };
    }
}
