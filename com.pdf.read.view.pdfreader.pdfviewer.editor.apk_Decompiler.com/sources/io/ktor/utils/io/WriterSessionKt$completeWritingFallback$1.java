package io.ktor.utils.io;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.WriterSessionKt", f = "WriterSession.kt", l = {83}, m = "completeWritingFallback")
final class WriterSessionKt$completeWritingFallback$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public WriterSessionKt$completeWritingFallback$1(C9872eyd3OXAZgV<? super WriterSessionKt$completeWritingFallback$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DxDJysLV5r.eyd3OXAZgV((cWbN6pumKk) null, (C7739HISPj7KHQ7) null, this);
    }
}
