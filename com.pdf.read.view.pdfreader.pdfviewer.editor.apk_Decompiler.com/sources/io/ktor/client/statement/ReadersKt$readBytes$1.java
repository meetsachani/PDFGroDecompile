package io.ktor.client.statement;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.statement.ReadersKt", f = "Readers.kt", l = {16}, m = "readBytes")
final class ReadersKt$readBytes$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public ReadersKt$readBytes$1(C9872eyd3OXAZgV<? super ReadersKt$readBytes$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ReadersKt$readBytes$1 readersKt$readBytes$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            readersKt$readBytes$1 = this;
        } else {
            readersKt$readBytes$1 = new ReadersKt$readBytes$1(this);
        }
        Object obj2 = readersKt$readBytes$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = readersKt$readBytes$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            throw null;
        } else if (i2 == 1) {
            byte[] bArr = (byte[]) readersKt$readBytes$1.L$0;
            Wja3o2vx62.Wja3o2vx62(obj2);
            return bArr;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
