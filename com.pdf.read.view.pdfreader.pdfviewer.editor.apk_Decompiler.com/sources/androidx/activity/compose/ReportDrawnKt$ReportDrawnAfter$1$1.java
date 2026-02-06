package androidx.activity.compose;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Oooo000.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1", f = "ReportDrawn.kt", l = {159}, m = "invokeSuspend")
final class ReportDrawnKt$ReportDrawnAfter$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ OooOOOO $fullyDrawnReporter;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReportDrawnKt$ReportDrawnAfter$1$1(OooOOOO oooOOOO, Function1<? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function1, C9872eyd3OXAZgV<? super ReportDrawnKt$ReportDrawnAfter$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$fullyDrawnReporter = oooOOOO;
        this.$block = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ReportDrawnKt$ReportDrawnAfter$1$1(this.$fullyDrawnReporter, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        Throwable th;
        OooOOOO oooOOOO;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOOO oooOOOO2 = this.$fullyDrawnReporter;
            Function1<C9872eyd3OXAZgV<? super Unit>, Object> function1 = this.$block;
            oooOOOO2.eyd3OXAZgV();
            if (!oooOOOO2.BsUTWEAMAI()) {
                try {
                    this.L$0 = oooOOOO2;
                    this.label = 1;
                    if (function1.invoke(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    oooOOOO = oooOOOO2;
                } catch (Throwable th2) {
                    Throwable th3 = th2;
                    oooOOOO = oooOOOO2;
                    th = th3;
                    oooOOOO.R7N8DF4OVS();
                    throw th;
                }
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            oooOOOO = (OooOOOO) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        oooOOOO.R7N8DF4OVS();
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ReportDrawnKt$ReportDrawnAfter$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
