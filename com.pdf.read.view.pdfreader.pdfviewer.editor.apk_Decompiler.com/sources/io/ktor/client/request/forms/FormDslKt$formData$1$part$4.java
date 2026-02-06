package io.ktor.client.request.forms;

import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class FormDslKt$formData$1$part$4 extends Lambda implements Function0<C7745cWbN6pumKk> {
    final /* synthetic */ Object $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FormDslKt$formData$1$part$4(Object obj) {
        super(0);
        this.$value = obj;
    }

    @NotNull
    public final C7745cWbN6pumKk invoke() {
        byte[] bArr = (byte[]) this.$value;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, bArr.length);
        C8255OooO0o0.OooOO0o(wrap, "wrap(array, offset, length)");
        return C8255OooO0o0.DxDJysLV5r(wrap, new FormDslKt$formData$1$part$4$invoke$$inlined$ByteReadPacket$default$1(bArr));
    }
}
