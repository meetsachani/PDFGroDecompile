package androidx.compose.material;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.OooO00o;
import oOOO0O0O.o0000Oo0.cWbN6pumKk;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00Ooo.C2595Ooooo0o;
import oOOO0O0O.o00Ooo.C2596OooooO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1", f = "SnackbarHost.kt", l = {164}, m = "invokeSuspend")
final class SnackbarHostKt$SnackbarHost$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ cWbN6pumKk $accessibilityManager;
    final /* synthetic */ C2594Ooooo00 $currentSnackbarData;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$SnackbarHost$1(C2594Ooooo00 ooooo00, cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super SnackbarHostKt$SnackbarHost$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$currentSnackbarData = ooooo00;
        this.$accessibilityManager = cwbn6pumkk;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SnackbarHostKt$SnackbarHost$1(this.$currentSnackbarData, this.$accessibilityManager, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        long j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C2594Ooooo00 ooooo00 = this.$currentSnackbarData;
            if (ooooo00 != null) {
                SnackbarDuration eyd3OXAZgV = ((C2596OooooO0) ooooo00).eyd3OXAZgV();
                boolean z = ((C2596OooooO0) this.$currentSnackbarData).Wja3o2vx62() != null;
                cWbN6pumKk cwbn6pumkk = this.$accessibilityManager;
                C8255OooO0o0.OooOOO0(eyd3OXAZgV, "<this>");
                int i2 = C2595Ooooo0o.HISPj7KHQ7[eyd3OXAZgV.ordinal()];
                if (i2 == 1) {
                    j = Long.MAX_VALUE;
                } else if (i2 == 2) {
                    j = 10000;
                } else if (i2 == 3) {
                    j = 4000;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (cwbn6pumkk != null) {
                    j = ((OooO00o) cwbn6pumkk).HISPj7KHQ7(j, z);
                }
                this.label = 1;
                if (HISPj7KHQ7.DxDJysLV5r(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ((C2596OooooO0) this.$currentSnackbarData).HISPj7KHQ7();
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SnackbarHostKt$SnackbarHost$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
