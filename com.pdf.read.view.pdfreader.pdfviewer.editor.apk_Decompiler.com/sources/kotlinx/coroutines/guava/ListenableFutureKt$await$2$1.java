package kotlinx.coroutines.guava;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.jetbrains.annotations.Nullable;

final class ListenableFutureKt$await$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C5537OooOoOO $this_await;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListenableFutureKt$await$2$1(C5537OooOoOO oooOoOO) {
        super(1);
        this.$this_await = oooOoOO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$this_await.cancel(false);
    }
}
