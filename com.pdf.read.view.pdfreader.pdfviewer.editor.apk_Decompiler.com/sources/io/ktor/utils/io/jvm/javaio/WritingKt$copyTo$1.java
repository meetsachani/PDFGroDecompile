package io.ktor.utils.io.jvm.javaio;

import java.io.OutputStream;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.jvm.javaio.WritingKt", f = "Writing.kt", l = {22}, m = "copyTo")
final class WritingKt$copyTo$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public WritingKt$copyTo$1(C9872eyd3OXAZgV<? super WritingKt$copyTo$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return R7N8DF4OVS.HISPj7KHQ7((R7N8DF4OVS) null, (OutputStream) null, 0, this);
    }
}
