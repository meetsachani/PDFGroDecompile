package io.ktor.util.cio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class FileChannelsKt$readChannel$1$3$2 extends Lambda implements Function1<ByteBuffer, Boolean> {
    final /* synthetic */ long $endInclusive;
    final /* synthetic */ FileChannel $fileChannel;
    final /* synthetic */ Ref$LongRef $position;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileChannelsKt$readChannel$1$3$2(long j, Ref$LongRef ref$LongRef, FileChannel fileChannel) {
        super(1);
        this.$endInclusive = j;
        this.$position = ref$LongRef;
        this.$fileChannel = fileChannel;
    }

    @NotNull
    public final Boolean invoke(@NotNull ByteBuffer byteBuffer) {
        int i;
        C8255OooO0o0.OooOOO0(byteBuffer, "buffer");
        long j = (this.$endInclusive - this.$position.element) + 1;
        if (j < ((long) byteBuffer.remaining())) {
            int limit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + ((int) j));
            i = this.$fileChannel.read(byteBuffer);
            byteBuffer.limit(limit);
        } else {
            i = this.$fileChannel.read(byteBuffer);
        }
        if (i > 0) {
            this.$position.element += (long) i;
        }
        return Boolean.valueOf(i != -1 && this.$position.element <= this.$endInclusive);
    }
}
