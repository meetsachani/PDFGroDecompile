package coil;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3134OooO00o;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8369OooOoO;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.RealImageLoader$execute$2", f = "RealImageLoader.kt", l = {146}, m = "invokeSuspend")
final class RealImageLoader$execute$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C3134OooO00o>, Object> {
    final /* synthetic */ C3139OyIbF7L6XB $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RealImageLoader$execute$2(C3139OyIbF7L6XB oyIbF7L6XB, Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super RealImageLoader$execute$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$request = oyIbF7L6XB;
        this.this$0 = wja3o2vx62;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        RealImageLoader$execute$2 realImageLoader$execute$2 = new RealImageLoader$execute$2(this.$request, this.this$0, eyd3oxazgv);
        realImageLoader$execute$2.L$0 = obj;
        return realImageLoader$execute$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i2 = C8374OooOooO.HISPj7KHQ7;
            C8369OooOoO HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7((C8365OooOo0) this.L$0, C8562OooO0oo.HISPj7KHQ7.OooO0O0(), new RealImageLoader$execute$2$job$1(this.this$0, this.$request, (C9872eyd3OXAZgV<? super RealImageLoader$execute$2$job$1>) null), 2);
            this.$request.getClass();
            this.label = 1;
            obj = HISPj7KHQ7.OooOOo0(this);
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
        return ((RealImageLoader$execute$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
