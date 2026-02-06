package io.ktor.utils.io.internal;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.internal.AwaitingSlot", f = "AwaitingSlot.kt", l = {24}, m = "sleep")
final class AwaitingSlot$sleep$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AwaitingSlot$sleep$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super AwaitingSlot$sleep$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.eyd3OXAZgV((Function0) null, this);
    }
}
