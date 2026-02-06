package io.ktor.utils.io.internal;

import io.ktor.utils.io.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.internal.SequentialCopyToKt", f = "SequentialCopyTo.kt", l = {7}, m = "joinToImpl")
final class SequentialCopyToKt$joinToImpl$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    public SequentialCopyToKt$joinToImpl$1(C9872eyd3OXAZgV<? super SequentialCopyToKt$joinToImpl$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SequentialCopyToKt$joinToImpl$1 sequentialCopyToKt$joinToImpl$1;
        Wja3o2vx62 wja3o2vx62;
        boolean z;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            sequentialCopyToKt$joinToImpl$1 = this;
        } else {
            sequentialCopyToKt$joinToImpl$1 = new SequentialCopyToKt$joinToImpl$1(this);
        }
        Object obj2 = sequentialCopyToKt$joinToImpl$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = sequentialCopyToKt$joinToImpl$1.label;
        if (i2 == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj2);
            sequentialCopyToKt$joinToImpl$1.L$0 = null;
            sequentialCopyToKt$joinToImpl$1.Z$0 = false;
            sequentialCopyToKt$joinToImpl$1.label = 1;
            if (Wja3o2vx62.HISPj7KHQ7((Wja3o2vx62) null, (Wja3o2vx62) null, Long.MAX_VALUE, sequentialCopyToKt$joinToImpl$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            wja3o2vx62 = null;
            z = false;
        } else if (i2 == 1) {
            z = sequentialCopyToKt$joinToImpl$1.Z$0;
            wja3o2vx62 = (Wja3o2vx62) sequentialCopyToKt$joinToImpl$1.L$0;
            kotlin.Wja3o2vx62.Wja3o2vx62(obj2);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (z) {
            SJowARcXwM.OooO(wja3o2vx62);
        }
        return Unit.INSTANCE;
    }
}
