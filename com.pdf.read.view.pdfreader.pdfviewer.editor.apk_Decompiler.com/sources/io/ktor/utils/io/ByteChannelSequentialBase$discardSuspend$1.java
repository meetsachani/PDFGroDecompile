package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteChannelSequentialBase", f = "ByteChannelSequential.kt", l = {673}, m = "discardSuspend")
final class ByteChannelSequentialBase$discardSuspend$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelSequentialBase$discardSuspend$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super ByteChannelSequentialBase$discardSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        int i = Wja3o2vx62.Wja3o2vx62;
        return wja3o2vx62.Oooo000(0, 0, this);
    }
}
