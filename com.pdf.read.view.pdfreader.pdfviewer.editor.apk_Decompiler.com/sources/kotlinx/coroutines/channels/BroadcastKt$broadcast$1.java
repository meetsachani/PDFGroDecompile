package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import org.jetbrains.annotations.Nullable;

final class BroadcastKt$broadcast$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8525OooO0oO $this_broadcast;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BroadcastKt$broadcast$1(C8525OooO0oO oooO0oO) {
        super(1);
        this.$this_broadcast = oooO0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        Wja3o2vx62.DxDJysLV5r(this.$this_broadcast, th);
    }
}
