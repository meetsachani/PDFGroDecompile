package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00oO0o.C3044OoooOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.ProduceStateScopeImpl", f = "ProduceState.kt", l = {224}, m = "awaitDispose")
final class ProduceStateScopeImpl$awaitDispose$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C3044OoooOOo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProduceStateScopeImpl$awaitDispose$1(C3044OoooOOo ooooOOo, C9872eyd3OXAZgV<? super ProduceStateScopeImpl$awaitDispose$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = ooooOOo;
    }

    public final Object invokeSuspend(Object obj) {
        ProduceStateScopeImpl$awaitDispose$1 produceStateScopeImpl$awaitDispose$1;
        Throwable th;
        Function0 function0;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C3044OoooOOo ooooOOo = this.this$0;
        ooooOOo.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            produceStateScopeImpl$awaitDispose$1 = this;
        } else {
            produceStateScopeImpl$awaitDispose$1 = new ProduceStateScopeImpl$awaitDispose$1(ooooOOo, this);
        }
        Object obj2 = produceStateScopeImpl$awaitDispose$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = produceStateScopeImpl$awaitDispose$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            try {
                produceStateScopeImpl$awaitDispose$1.L$0 = null;
                produceStateScopeImpl$awaitDispose$1.label = 1;
                C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(produceStateScopeImpl$awaitDispose$1));
                oooO0O0.OooOO0();
                if (oooO0O0.OooO() == coroutineSingletons) {
                    return coroutineSingletons;
                }
                function0 = null;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                function0 = null;
                th = th3;
                function0.invoke();
                throw th;
            }
        } else if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            function0 = (Function0) produceStateScopeImpl$awaitDispose$1.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj2);
            } catch (Throwable th4) {
                th = th4;
            }
        }
        throw new KotlinNothingValueException();
    }
}
