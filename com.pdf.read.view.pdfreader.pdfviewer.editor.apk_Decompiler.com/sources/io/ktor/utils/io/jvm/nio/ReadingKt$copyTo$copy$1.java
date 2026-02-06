package io.ktor.utils.io.jvm.nio;

import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class ReadingKt$copyTo$copy$1 extends Lambda implements Function1<ByteBuffer, Unit> {
    final /* synthetic */ Ref$LongRef $copied;
    final /* synthetic */ Ref$BooleanRef $eof;
    final /* synthetic */ long $limit;
    final /* synthetic */ ReadableByteChannel $this_copyTo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReadingKt$copyTo$copy$1(long j, Ref$LongRef ref$LongRef, ReadableByteChannel readableByteChannel, Ref$BooleanRef ref$BooleanRef) {
        super(1);
        this.$limit = j;
        this.$copied = ref$LongRef;
        this.$this_copyTo = readableByteChannel;
        this.$eof = ref$BooleanRef;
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
            int read = this.$this_copyTo.read(byteBuffer);
            if (read == -1) {
                this.$eof.element = true;
            } else {
                this.$copied.element += (long) read;
            }
            byteBuffer.limit(limit);
            return;
        }
        int read2 = this.$this_copyTo.read(byteBuffer);
        if (read2 == -1) {
            this.$eof.element = true;
            return;
        }
        this.$copied.element += (long) read2;
    }
}
