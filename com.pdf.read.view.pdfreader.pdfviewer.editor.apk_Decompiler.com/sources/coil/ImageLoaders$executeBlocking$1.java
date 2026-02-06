package coil;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oOo0O.C3134OooO00o;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.ImageLoaders$executeBlocking$1", f = "ImageLoaders.kt", l = {26}, m = "invokeSuspend")
final class ImageLoaders$executeBlocking$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C3134OooO00o>, Object> {
    final /* synthetic */ C3139OyIbF7L6XB $request;
    final /* synthetic */ cWbN6pumKk $this_executeBlocking;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImageLoaders$executeBlocking$1(cWbN6pumKk cwbn6pumkk, C3139OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super ImageLoaders$executeBlocking$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_executeBlocking = cwbn6pumkk;
        this.$request = oyIbF7L6XB;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ImageLoaders$executeBlocking$1(this.$this_executeBlocking, this.$request, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            cWbN6pumKk cwbn6pumkk = this.$this_executeBlocking;
            C3139OyIbF7L6XB oyIbF7L6XB = this.$request;
            this.label = 1;
            obj = ((Wja3o2vx62) cwbn6pumkk).eyd3OXAZgV(oyIbF7L6XB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super C3134OooO00o> eyd3oxazgv) {
        return ((ImageLoaders$executeBlocking$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
