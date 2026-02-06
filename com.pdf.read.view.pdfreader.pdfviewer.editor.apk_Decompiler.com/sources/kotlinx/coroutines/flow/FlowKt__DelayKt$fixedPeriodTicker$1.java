package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", l = {307, 309, 310}, m = "invokeSuspend")
final class FlowKt__DelayKt$fixedPeriodTicker$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ long $delayMillis;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$fixedPeriodTicker$1(long j, C9872eyd3OXAZgV<? super FlowKt__DelayKt$fixedPeriodTicker$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$delayMillis = j;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowKt__DelayKt$fixedPeriodTicker$1 flowKt__DelayKt$fixedPeriodTicker$1 = new FlowKt__DelayKt$fixedPeriodTicker$1(this.$delayMillis, eyd3oxazgv);
        flowKt__DelayKt$fixedPeriodTicker$1.L$0 = obj;
        return flowKt__DelayKt$fixedPeriodTicker$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: oOOO0O0O.oO0oOooo.OooO0o0} */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005c A[RETURN] */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 == r4) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            goto L_0x0020
        L_0x0010:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0018:
            java.lang.Object r1 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0050
        L_0x0020:
            java.lang.Object r1 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x003d
        L_0x0028:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            long r5 = r7.$delayMillis
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r5, r7)
            if (r8 != r0) goto L_0x003d
            return r0
        L_0x003d:
            r8 = r1
            oOOO0O0O.oO0oOooo.OooO0Oo r8 = (oOOO0O0O.oO0oOooo.C8522OooO0Oo) r8
            r8.getClass()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r8.OooO0Oo(r4, r7)
            if (r8 != r0) goto L_0x0050
            return r0
        L_0x0050:
            long r4 = r7.$delayMillis
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r4, r7)
            if (r8 != r0) goto L_0x003d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowKt__DelayKt$fixedPeriodTicker$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
