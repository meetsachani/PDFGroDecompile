package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.C0293OooO0o0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pressIndicator$1$1", f = "ClickableText.kt", l = {76}, m = "invokeSuspend")
final class ClickableTextKt$ClickableText$pressIndicator$1$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C3036Oooo0oO $layoutResult;
    final /* synthetic */ Function1<Integer, Unit> $onClick;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableTextKt$ClickableText$pressIndicator$1$1(C3036Oooo0oO oooo0oO, Function1<? super Integer, Unit> function1, C9872eyd3OXAZgV<? super ClickableTextKt$ClickableText$pressIndicator$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$layoutResult = oooo0oO;
        this.$onClick = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ClickableTextKt$ClickableText$pressIndicator$1$1 clickableTextKt$ClickableText$pressIndicator$1$1 = new ClickableTextKt$ClickableText$pressIndicator$1$1(this.$layoutResult, this.$onClick, eyd3oxazgv);
        clickableTextKt$ClickableText$pressIndicator$1$1.L$0 = obj;
        return clickableTextKt$ClickableText$pressIndicator$1$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C3036Oooo0oO oooo0oO = this.$layoutResult;
            final Function1<Integer, Unit> function1 = this.$onClick;
            AnonymousClass1 r1 = new Function1<eyd3OXAZgV, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m110invokek4lQ0M(((eyd3OXAZgV) obj).OooO0OO());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M  reason: not valid java name */
                public final void m110invokek4lQ0M(long j) {
                    OooOO0O oooOO0O = (OooOO0O) oooo0oO.getValue();
                    if (oooOO0O != null) {
                        function1.invoke(Integer.valueOf(oooOO0O.OooOO0o(j)));
                    }
                }
            };
            this.label = 1;
            if (C0293OooO0o0.cWbN6pumKk((OooOOOO) this.L$0, (Function3) null, r1, this, 7) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ClickableTextKt$ClickableText$pressIndicator$1$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
