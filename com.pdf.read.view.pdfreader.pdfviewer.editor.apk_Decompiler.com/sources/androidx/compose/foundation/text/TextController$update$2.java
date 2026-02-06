package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00O0O.OooO0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.TextController$update$2", f = "CoreText.kt", l = {191}, m = "invokeSuspend")
final class TextController$update$2 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OooO0OO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextController$update$2(OooO0OO oooO0OO, C9872eyd3OXAZgV<? super TextController$update$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO0OO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TextController$update$2 textController$update$2 = new TextController$update$2(this.this$0, eyd3oxazgv);
        textController$update$2.L$0 = obj;
        return textController$update$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOOO oooOOOO = (OooOOOO) this.L$0;
            OooO0OO oooO0OO = this.this$0.o0000OO0;
            if (oooO0OO != null) {
                this.label = 1;
                if (Wja3o2vx62.OooO0OO(oooOOOO, oooO0OO, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                C8255OooO0o0.Ooooo00("longPressDragObserver");
                throw null;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TextController$update$2) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
