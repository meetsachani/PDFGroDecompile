package coil.intercept;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00oOOOO.C3106OooO0o0;
import oOOO0O0O.o00oOOOO.C3109SJowARcXwM;
import oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;
import oOOO0O0O.o0oOOo.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {127}, m = "invokeSuspend")
final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super C3113HISPj7KHQ7>, Object> {
    final /* synthetic */ Ref$ObjectRef<eyd3OXAZgV> $components;
    final /* synthetic */ R7N8DF4OVS $eventListener;
    final /* synthetic */ Ref$ObjectRef<C3109SJowARcXwM> $fetchResult;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ Ref$ObjectRef<OooO0OO> $options;
    final /* synthetic */ C3139OyIbF7L6XB $request;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$executeResult$1(HISPj7KHQ7 hISPj7KHQ7, Ref$ObjectRef<C3109SJowARcXwM> ref$ObjectRef, Ref$ObjectRef<eyd3OXAZgV> ref$ObjectRef2, C3139OyIbF7L6XB oyIbF7L6XB, Object obj, Ref$ObjectRef<OooO0OO> ref$ObjectRef3, R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super EngineInterceptor$execute$executeResult$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$fetchResult = ref$ObjectRef;
        this.$components = ref$ObjectRef2;
        this.$request = oyIbF7L6XB;
        this.$mappedData = obj;
        this.$options = ref$ObjectRef3;
        this.$eventListener = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new EngineInterceptor$execute$executeResult$1(this.this$0, this.$fetchResult, this.$components, this.$request, this.$mappedData, this.$options, this.$eventListener, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
            R7N8DF4OVS r7n8df4ovs = this.$eventListener;
            this.label = 1;
            obj = HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, (C3106OooO0o0) this.$fetchResult.element, (eyd3OXAZgV) this.$components.element, this.$request, this.$mappedData, (OooO0OO) this.$options.element, r7n8df4ovs, this);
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

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super C3113HISPj7KHQ7> eyd3oxazgv) {
        return ((EngineInterceptor$execute$executeResult$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
