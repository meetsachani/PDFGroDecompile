package io.ktor.client.engine.android;

import java.io.OutputStream;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.engine.android.AndroidClientEngineKt", f = "AndroidClientEngine.kt", l = {116, 123}, m = "writeTo")
final class AndroidClientEngineKt$writeTo$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public AndroidClientEngineKt$writeTo$1(C9872eyd3OXAZgV<? super AndroidClientEngineKt$writeTo$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return Wja3o2vx62.Wja3o2vx62((C9935R7N8DF4OVS) null, (OutputStream) null, this);
    }
}
