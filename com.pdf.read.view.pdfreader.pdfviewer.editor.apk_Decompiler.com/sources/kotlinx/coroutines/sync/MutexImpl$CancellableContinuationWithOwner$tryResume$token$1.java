package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class MutexImpl$CancellableContinuationWithOwner$tryResume$token$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Wja3o2vx62 this$0;
    final /* synthetic */ HISPj7KHQ7 this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutexImpl$CancellableContinuationWithOwner$tryResume$token$1(Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = wja3o2vx62;
        this.this$1 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull Throwable th) {
        Wja3o2vx62.owner$volatile$FU.set(this.this$0, this.this$1.o0000OO);
        this.this$0.OyIbF7L6XB(this.this$1.o0000OO);
    }
}
