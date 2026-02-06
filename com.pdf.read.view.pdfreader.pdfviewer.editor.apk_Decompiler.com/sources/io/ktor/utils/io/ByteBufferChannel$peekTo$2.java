package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class ByteBufferChannel$peekTo$2 extends Lambda implements Function1<ByteBuffer, Unit> {
    final /* synthetic */ Ref$IntRef $bytesCopied;
    final /* synthetic */ ByteBuffer $destination;
    final /* synthetic */ long $destinationOffset;
    final /* synthetic */ long $max;
    final /* synthetic */ long $offset;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$peekTo$2(long j, long j2, ByteBuffer byteBuffer, long j3, Ref$IntRef ref$IntRef) {
        super(1);
        this.$offset = j;
        this.$max = j2;
        this.$destination = byteBuffer;
        this.$destinationOffset = j3;
        this.$bytesCopied = ref$IntRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ByteBuffer) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "nioBuffer");
        if (((long) byteBuffer.remaining()) > this.$offset) {
            ByteBuffer duplicate = byteBuffer.duplicate();
            C8255OooO0o0.OooOO0(duplicate);
            duplicate.position(duplicate.position() + ((int) this.$offset));
            int limit = duplicate.limit();
            duplicate.limit((int) Math.min((long) duplicate.limit(), Math.min(this.$max, ((long) this.$destination.limit()) - this.$destinationOffset) + this.$offset));
            this.$bytesCopied.element = duplicate.remaining();
            Wja3o2vx62.OooOOo0(duplicate, this.$destination, (int) this.$destinationOffset);
            duplicate.limit(limit);
        }
    }
}
