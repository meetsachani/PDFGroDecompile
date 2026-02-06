package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C2995BsUTWEAMAI;

final class BroadcastFrameClock$withFrameNanos$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C2995BsUTWEAMAI $awaiter;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BroadcastFrameClock$withFrameNanos$2$1(Wja3o2vx62 wja3o2vx62, C2995BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.this$0 = wja3o2vx62;
        this.$awaiter = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Object DxDJysLV5r = this.this$0.lock;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        C2995BsUTWEAMAI bsUTWEAMAI = this.$awaiter;
        synchronized (DxDJysLV5r) {
            try {
                wja3o2vx62.awaiters.remove(bsUTWEAMAI);
                if (wja3o2vx62.awaiters.isEmpty()) {
                    wja3o2vx62.hasAwaitersUnlocked.set(0);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
