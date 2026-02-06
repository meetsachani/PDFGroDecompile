package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;

final class Latch$await$2$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8346OooO00o $co;
    final /* synthetic */ OyIbF7L6XB this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Latch$await$2$2(OyIbF7L6XB oyIbF7L6XB, C8346OooO00o oooO00o) {
        super(1);
        this.this$0 = oyIbF7L6XB;
        this.$co = oooO00o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Object Wja3o2vx62 = this.this$0.lock;
        OyIbF7L6XB oyIbF7L6XB = this.this$0;
        C8346OooO00o oooO00o = this.$co;
        synchronized (Wja3o2vx62) {
            oyIbF7L6XB.awaiters.remove(oooO00o);
            Unit unit = Unit.INSTANCE;
        }
    }
}
