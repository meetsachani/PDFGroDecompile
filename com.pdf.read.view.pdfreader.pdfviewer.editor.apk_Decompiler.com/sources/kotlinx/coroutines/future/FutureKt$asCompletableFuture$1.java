package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;
import org.jetbrains.annotations.Nullable;

final class FutureKt$asCompletableFuture$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ CompletableFuture<Object> $future;
    final /* synthetic */ C8370OooOoO0 $this_asCompletableFuture;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FutureKt$asCompletableFuture$1(CompletableFuture<Object> completableFuture, C8370OooOoO0 oooOoO0) {
        super(1);
        this.$future = completableFuture;
        this.$this_asCompletableFuture = oooOoO0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        try {
            this.$future.complete(this.$this_asCompletableFuture.OyIbF7L6XB());
        } catch (Throwable th2) {
            this.$future.completeExceptionally(th2);
        }
    }
}
