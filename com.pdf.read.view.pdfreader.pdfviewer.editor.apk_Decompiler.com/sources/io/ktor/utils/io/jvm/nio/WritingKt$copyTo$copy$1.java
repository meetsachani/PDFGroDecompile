package io.ktor.utils.io.jvm.nio;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class WritingKt$copyTo$copy$1 extends Lambda implements Function1<ByteBuffer, Unit> {
    final /* synthetic */ WritableByteChannel $channel;
    final /* synthetic */ Ref$LongRef $copied;
    final /* synthetic */ long $limit;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WritingKt$copyTo$copy$1(long j, Ref$LongRef ref$LongRef, WritableByteChannel writableByteChannel) {
        super(1);
        this.$limit = j;
        this.$copied = ref$LongRef;
        this.$channel = writableByteChannel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ByteBuffer) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "bb");
        long j = this.$limit - this.$copied.element;
        if (j < ((long) byteBuffer.remaining())) {
            int limit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + ((int) j));
            while (byteBuffer.hasRemaining()) {
                this.$channel.write(byteBuffer);
            }
            byteBuffer.limit(limit);
            this.$copied.element += j;
            return;
        }
        long j2 = 0;
        while (byteBuffer.hasRemaining()) {
            j2 += (long) this.$channel.write(byteBuffer);
        }
        this.$copied.element += j2;
    }
}
