package io.ktor.utils.io.core;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ByteReadPacketExtensionsKt$ByteReadPacket$1 extends Lambda implements Function1<ByteBuffer, Unit> {
    final /* synthetic */ byte[] $array;
    final /* synthetic */ Function1<byte[], Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteReadPacketExtensionsKt$ByteReadPacket$1(Function1<? super byte[], Unit> function1, byte[] bArr) {
        super(1);
        this.$block = function1;
        this.$array = bArr;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ByteBuffer) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "it");
        this.$block.invoke(this.$array);
    }
}
