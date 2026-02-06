package io.ktor.util;

import java.util.zip.Deflater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class DeflaterKt$deflateTo$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Deflater $deflater;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DeflaterKt$deflateTo$2(Deflater deflater) {
        super(0);
        this.$deflater = deflater;
    }

    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(!this.$deflater.needsInput());
    }
}
