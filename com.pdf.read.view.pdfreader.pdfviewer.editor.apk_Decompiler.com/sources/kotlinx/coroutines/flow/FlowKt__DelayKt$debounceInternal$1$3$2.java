package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oO0oOooo.C8530SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {236}, m = "invokeSuspend")
public final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements Function2<C8528OyIbF7L6XB, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8510cWbN6pumKk $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1$3$2(Ref$ObjectRef<Object> ref$ObjectRef, C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super FlowKt__DelayKt$debounceInternal$1$3$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$lastValue = ref$ObjectRef;
        this.$downstream = cwbn6pumkk;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$lastValue, this.$downstream, eyd3oxazgv);
        flowKt__DelayKt$debounceInternal$1$3$2.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m4402invokeWpGqRn0(((C8528OyIbF7L6XB) obj).DxDJysLV5r(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0  reason: not valid java name */
    public final Object m4402invokeWpGqRn0(@NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(new C8528OyIbF7L6XB(obj), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref$ObjectRef<Object> ref$ObjectRef;
        Ref$ObjectRef<Object> ref$ObjectRef2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            T DxDJysLV5r = ((C8528OyIbF7L6XB) this.L$0).DxDJysLV5r();
            ref$ObjectRef = this.$lastValue;
            boolean z = DxDJysLV5r instanceof C8530SJowARcXwM;
            if (!z) {
                ref$ObjectRef.element = DxDJysLV5r;
            }
            C8510cWbN6pumKk cwbn6pumkk = this.$downstream;
            if (z) {
                Throwable Wja3o2vx62 = C8528OyIbF7L6XB.Wja3o2vx62((C8530SJowARcXwM) DxDJysLV5r);
                if (Wja3o2vx62 == null) {
                    T t = ref$ObjectRef.element;
                    if (t != null) {
                        if (t == C8440Wja3o2vx62.Wja3o2vx62) {
                            t = null;
                        }
                        this.L$0 = DxDJysLV5r;
                        this.L$1 = ref$ObjectRef;
                        this.label = 1;
                        if (cwbn6pumkk.emit(t, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef2 = ref$ObjectRef;
                    }
                    ref$ObjectRef.element = C8440Wja3o2vx62.DxDJysLV5r;
                } else {
                    throw Wja3o2vx62;
                }
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            ref$ObjectRef2 = (Ref$ObjectRef) this.L$1;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef = ref$ObjectRef2;
        ref$ObjectRef.element = C8440Wja3o2vx62.DxDJysLV5r;
        return Unit.INSTANCE;
    }
}
