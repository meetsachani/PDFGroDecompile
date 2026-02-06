package io.ktor.utils.io;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteBufferChannel", f = "ByteBufferChannel.kt", l = {1080, 1082, 1084}, m = "writeAvailableSuspend")
final class ByteBufferChannel$writeAvailableSuspend$3 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$writeAvailableSuspend$3(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ByteBufferChannel$writeAvailableSuspend$3> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = HISPj7KHQ7.Wja3o2vx62;
        return hISPj7KHQ7.o0000Ooo((C7750eyd3OXAZgV) null, this);
    }
}
