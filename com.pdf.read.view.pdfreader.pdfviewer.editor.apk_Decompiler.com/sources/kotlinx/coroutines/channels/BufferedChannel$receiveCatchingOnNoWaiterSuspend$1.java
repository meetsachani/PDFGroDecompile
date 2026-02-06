package kotlinx.coroutines.channels;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8519OooO00o;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", l = {3064}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        int i = HISPj7KHQ7.o0000OO;
        Object Oooo000 = hISPj7KHQ7.Oooo000((C8519OooO00o) null, 0, 0, this);
        return Oooo000 == CoroutineSingletons.COROUTINE_SUSPENDED ? Oooo000 : new C8528OyIbF7L6XB(Oooo000);
    }
}
