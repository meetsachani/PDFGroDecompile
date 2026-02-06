package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class ByteBufferChannel$readUTF8LineToUtf8Suspend$3 extends Lambda implements Function1<ByteBuffer, Unit> {
    final /* synthetic */ Ref$BooleanRef $newLine;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readUTF8LineToUtf8Suspend$3(Ref$BooleanRef ref$BooleanRef) {
        super(1);
        this.$newLine = ref$BooleanRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ByteBuffer) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "it");
        if (byteBuffer.get(byteBuffer.position()) == 10) {
            byteBuffer.position(byteBuffer.position() + 1);
            this.$newLine.element = true;
        }
    }
}
