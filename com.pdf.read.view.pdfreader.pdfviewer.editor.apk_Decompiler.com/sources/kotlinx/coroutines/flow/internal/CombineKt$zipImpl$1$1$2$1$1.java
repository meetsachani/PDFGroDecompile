package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", l = {126, 129, 129}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1$2$1$1 extends SuspendLambda implements Function2<Unit, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8355OooOO0O $collectJob;
    final /* synthetic */ C8525OooO0oO $second;
    final /* synthetic */ C8510cWbN6pumKk $this_unsafeFlow;
    final /* synthetic */ Function3<Object, Object, C9872eyd3OXAZgV<Object>, Object> $transform;
    final /* synthetic */ Object $value;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1$2$1$1(C8525OooO0oO oooO0oO, C8510cWbN6pumKk cwbn6pumkk, Function3<Object, Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function3, Object obj, C8355OooOO0O oooOO0O, C9872eyd3OXAZgV<? super CombineKt$zipImpl$1$1$2$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$second = oooO0oO;
        this.$this_unsafeFlow = cwbn6pumkk;
        this.$transform = function3;
        this.$value = obj;
        this.$collectJob = oooOO0O;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new CombineKt$zipImpl$1$1$2$1$1(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, this.$collectJob, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070 A[RETURN] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x002e
            if (r1 == r5) goto L_0x0024
            if (r1 == r4) goto L_0x001c
            if (r1 != r3) goto L_0x0014
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0071
        L_0x0014:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x001c:
            java.lang.Object r1 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0066
        L_0x0024:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r9 = (oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB) r9
            java.lang.Object r9 = r9.DxDJysLV5r()
            goto L_0x003c
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.oO0oOooo.OooO0oO r9 = r8.$second
            r8.label = r5
            java.lang.Object r9 = r9.OooO0oO(r8)
            if (r9 != r0) goto L_0x003c
            return r0
        L_0x003c:
            oOOO0O0O.oO0oOoO0.OooOO0O r1 = r8.$collectJob
            boolean r5 = r9 instanceof oOOO0O0O.oO0oOooo.C8530SJowARcXwM
            if (r5 == 0) goto L_0x0050
            oOOO0O0O.oO0oOooo.SJowARcXwM r9 = (oOOO0O0O.oO0oOooo.C8530SJowARcXwM) r9
            java.lang.Throwable r9 = oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.Wja3o2vx62(r9)
            if (r9 != 0) goto L_0x004f
            kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r9.<init>(r1)
        L_0x004f:
            throw r9
        L_0x0050:
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = r8.$this_unsafeFlow
            kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r5 = r8.$transform
            java.lang.Object r6 = r8.$value
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62
            if (r9 != r7) goto L_0x005b
            r9 = r2
        L_0x005b:
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = r5.invoke(r6, r9, r8)
            if (r9 != r0) goto L_0x0066
            return r0
        L_0x0066:
            r8.L$0 = r2
            r8.label = r3
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L_0x0071
            return r0
        L_0x0071:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull Unit unit, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CombineKt$zipImpl$1$1$2$1$1) create(unit, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
