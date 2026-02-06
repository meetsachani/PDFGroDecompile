package io.ktor.utils.io;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteBufferChannel", f = "ByteBufferChannel.kt", l = {800}, m = "readPacketSuspend")
final class ByteBufferChannel$readPacketSuspend$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readPacketSuspend$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ByteBufferChannel$readPacketSuspend$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = HISPj7KHQ7.Wja3o2vx62;
        return hISPj7KHQ7.Oooooo0(0, (C7738DxDJysLV5r) null, (ByteBuffer) null, this);
    }
}
