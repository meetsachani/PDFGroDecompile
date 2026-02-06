package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteChannelSequentialBase", f = "ByteChannelSequential.kt", l = {486}, m = "readAvailable$ktor_io")
final class ByteChannelSequentialBase$readAvailable$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelSequentialBase$readAvailable$2(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super ByteChannelSequentialBase$readAvailable$2> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Oooo0oO((C7739HISPj7KHQ7) null, this);
    }
}
