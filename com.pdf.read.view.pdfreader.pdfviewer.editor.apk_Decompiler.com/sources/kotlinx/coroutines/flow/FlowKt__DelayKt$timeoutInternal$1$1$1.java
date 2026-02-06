package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", f = "Delay.kt", l = {395}, m = "invokeSuspend")
public final class FlowKt__DelayKt$timeoutInternal$1$1$1 extends SuspendLambda implements Function2<C8528OyIbF7L6XB, C9872eyd3OXAZgV<? super Boolean>, Object> {
    final /* synthetic */ C8510cWbN6pumKk $downStream;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1$1$1(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super FlowKt__DelayKt$timeoutInternal$1$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$downStream = cwbn6pumkk;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowKt__DelayKt$timeoutInternal$1$1$1 flowKt__DelayKt$timeoutInternal$1$1$1 = new FlowKt__DelayKt$timeoutInternal$1$1$1(this.$downStream, eyd3oxazgv);
        flowKt__DelayKt$timeoutInternal$1$1$1.L$0 = obj;
        return flowKt__DelayKt$timeoutInternal$1$1$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m4404invokeWpGqRn0(((C8528OyIbF7L6XB) obj).DxDJysLV5r(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0  reason: not valid java name */
    public final Object m4404invokeWpGqRn0(@NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$1) create(new C8528OyIbF7L6XB(obj), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0042  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            java.lang.Object r0 = r4.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x0034
        L_0x000f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0017:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            java.lang.Object r5 = r4.L$0
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r5 = (oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB) r5
            java.lang.Object r5 = r5.DxDJysLV5r()
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = r4.$downStream
            boolean r3 = r5 instanceof oOOO0O0O.oO0oOooo.C8530SJowARcXwM
            if (r3 != 0) goto L_0x0035
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r1 = r1.emit(r5, r4)
            if (r1 != r0) goto L_0x0033
            return r0
        L_0x0033:
            r0 = r5
        L_0x0034:
            r5 = r0
        L_0x0035:
            boolean r0 = r5 instanceof oOOO0O0O.oO0oOooo.C8532cWbN6pumKk
            if (r0 == 0) goto L_0x0042
            oOOO0O0O.oO0oOooo.SJowARcXwM r5 = (oOOO0O0O.oO0oOooo.C8530SJowARcXwM) r5
            oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.Wja3o2vx62(r5)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L_0x0042:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
