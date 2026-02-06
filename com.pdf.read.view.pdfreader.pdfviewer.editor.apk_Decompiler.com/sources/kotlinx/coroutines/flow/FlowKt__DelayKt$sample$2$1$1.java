package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oO0oOooo.C8530SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", l = {}, m = "invokeSuspend")
public final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements Function2<C8528OyIbF7L6XB, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    final /* synthetic */ C8525OooO0oO $ticker;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2$1$1(Ref$ObjectRef<Object> ref$ObjectRef, C8525OooO0oO oooO0oO, C9872eyd3OXAZgV<? super FlowKt__DelayKt$sample$2$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$lastValue = ref$ObjectRef;
        this.$ticker = oooO0oO;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, eyd3oxazgv);
        flowKt__DelayKt$sample$2$1$1.L$0 = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m4403invokeWpGqRn0(((C8528OyIbF7L6XB) obj).DxDJysLV5r(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0  reason: not valid java name */
    public final Object m4403invokeWpGqRn0(@NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(new C8528OyIbF7L6XB(obj), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            T DxDJysLV5r = ((C8528OyIbF7L6XB) this.L$0).DxDJysLV5r();
            Ref$ObjectRef<Object> ref$ObjectRef = this.$lastValue;
            boolean z = DxDJysLV5r instanceof C8530SJowARcXwM;
            if (!z) {
                ref$ObjectRef.element = DxDJysLV5r;
            }
            C8525OooO0oO oooO0oO = this.$ticker;
            if (z) {
                Throwable Wja3o2vx62 = C8528OyIbF7L6XB.Wja3o2vx62((C8530SJowARcXwM) DxDJysLV5r);
                if (Wja3o2vx62 == null) {
                    oooO0oO.Wja3o2vx62(new ChildCancelledException());
                    ref$ObjectRef.element = C8440Wja3o2vx62.DxDJysLV5r;
                } else {
                    throw Wja3o2vx62;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
