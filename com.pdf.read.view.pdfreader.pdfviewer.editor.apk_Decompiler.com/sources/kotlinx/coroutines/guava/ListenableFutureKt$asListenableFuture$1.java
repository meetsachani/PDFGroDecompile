package kotlinx.coroutines.guava;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;
import oOOO0O0O.oO0oo000.C8550HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

final class ListenableFutureKt$asListenableFuture$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8550HISPj7KHQ7 $listenableFuture;
    final /* synthetic */ C8370OooOoO0 $this_asListenableFuture;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListenableFutureKt$asListenableFuture$1(C8550HISPj7KHQ7 hISPj7KHQ7, C8370OooOoO0 oooOoO0) {
        super(1);
        this.$this_asListenableFuture = oooOoO0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th == null) {
            this.$this_asListenableFuture.OyIbF7L6XB();
            throw null;
        }
        throw null;
    }
}
