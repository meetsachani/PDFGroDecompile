package io.ktor.client.statement;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.statement.ReadersKt", f = "Readers.kt", l = {24}, m = "readBytes")
final class ReadersKt$readBytes$3 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public ReadersKt$readBytes$3(C9872eyd3OXAZgV<? super ReadersKt$readBytes$3> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return C9591OooOO0o.Oooo0((C7737BsUTWEAMAI) obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
