package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", l = {47}, m = "joinAll")
final class AwaitKt$joinAll$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public AwaitKt$joinAll$1(C9872eyd3OXAZgV<? super AwaitKt$joinAll$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        AwaitKt$joinAll$1 awaitKt$joinAll$1;
        C8395OoooOoO ooooOoO;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            awaitKt$joinAll$1 = this;
        } else {
            awaitKt$joinAll$1 = new AwaitKt$joinAll$1(this);
        }
        Object obj2 = awaitKt$joinAll$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = awaitKt$joinAll$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            throw null;
        } else if (i2 == 1) {
            int i3 = awaitKt$joinAll$1.I$1;
            int i4 = awaitKt$joinAll$1.I$0;
            C8395OoooOoO[] ooooOoOArr = (C8395OoooOoO[]) awaitKt$joinAll$1.L$0;
            Wja3o2vx62.Wja3o2vx62(obj2);
            do {
                i4++;
                if (i4 >= i3) {
                    return Unit.INSTANCE;
                }
                ooooOoO = ooooOoOArr[i4];
                awaitKt$joinAll$1.L$0 = ooooOoOArr;
                awaitKt$joinAll$1.I$0 = i4;
                awaitKt$joinAll$1.I$1 = i3;
                awaitKt$joinAll$1.label = 1;
            } while (ooooOoO.OoooOoO(awaitKt$joinAll$1) != coroutineSingletons);
            return coroutineSingletons;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
