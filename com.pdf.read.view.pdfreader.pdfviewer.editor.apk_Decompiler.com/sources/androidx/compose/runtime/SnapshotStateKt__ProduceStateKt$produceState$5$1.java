package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3043OoooOOO;
import oOOO0O0O.o00oO0o.C3044OoooOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1", f = "ProduceState.kt", l = {219}, m = "invokeSuspend")
final class SnapshotStateKt__ProduceStateKt$produceState$5$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C3043OoooOOO, C9872eyd3OXAZgV<? super Unit>, Object> $producer;
    final /* synthetic */ C3036Oooo0oO $result;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__ProduceStateKt$produceState$5$1(Function2<? super C3043OoooOOO, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C3036Oooo0oO oooo0oO, C9872eyd3OXAZgV<? super SnapshotStateKt__ProduceStateKt$produceState$5$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$producer = function2;
        this.$result = oooo0oO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SnapshotStateKt__ProduceStateKt$produceState$5$1 snapshotStateKt__ProduceStateKt$produceState$5$1 = new SnapshotStateKt__ProduceStateKt$produceState$5$1(this.$producer, this.$result, eyd3oxazgv);
        snapshotStateKt__ProduceStateKt$produceState$5$1.L$0 = obj;
        return snapshotStateKt__ProduceStateKt$produceState$5$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Function2<C3043OoooOOO, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$producer;
            C3044OoooOOo ooooOOo = new C3044OoooOOo(this.$result, ((C8365OooOo0) this.L$0).getCoroutineContext());
            this.label = 1;
            if (function2.invoke(ooooOOo, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SnapshotStateKt__ProduceStateKt$produceState$5$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
