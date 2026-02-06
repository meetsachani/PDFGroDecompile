package kotlinx.coroutines.future;

import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOooO.C8514HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

final class FutureKt$await$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8514HISPj7KHQ7 $consumer;
    final /* synthetic */ CompletableFuture<Object> $future;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FutureKt$await$2$1(CompletableFuture<Object> completableFuture, C8514HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.$future = completableFuture;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$future.cancel(false);
        throw null;
    }
}
