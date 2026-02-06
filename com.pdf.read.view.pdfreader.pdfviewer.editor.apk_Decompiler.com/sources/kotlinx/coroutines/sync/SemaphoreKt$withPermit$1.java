package kotlinx.coroutines.sync;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oo0OO.C8591BsUTWEAMAI;
import oOOO0O0O.oO0oo0OO.C8592DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.sync.SemaphoreKt", f = "Semaphore.kt", l = {81}, m = "withPermit")
final class SemaphoreKt$withPermit$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public SemaphoreKt$withPermit$1(C9872eyd3OXAZgV<? super SemaphoreKt$withPermit$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        SemaphoreKt$withPermit$1 semaphoreKt$withPermit$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        int i2 = C8591BsUTWEAMAI.HISPj7KHQ7;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            semaphoreKt$withPermit$1 = this;
        } else {
            semaphoreKt$withPermit$1 = new SemaphoreKt$withPermit$1(this);
        }
        Object obj2 = semaphoreKt$withPermit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = semaphoreKt$withPermit$1.label;
        if (i3 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            semaphoreKt$withPermit$1.L$0 = null;
            semaphoreKt$withPermit$1.L$1 = null;
            semaphoreKt$withPermit$1.label = 1;
            throw null;
        } else if (i3 == 1) {
            Function0 function0 = (Function0) semaphoreKt$withPermit$1.L$1;
            C8592DxDJysLV5r dxDJysLV5r = (C8592DxDJysLV5r) semaphoreKt$withPermit$1.L$0;
            Wja3o2vx62.Wja3o2vx62(obj2);
            try {
                return function0.invoke();
            } finally {
                ((eyd3OXAZgV) dxDJysLV5r).OooO00o();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
