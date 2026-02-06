package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1", f = "SelectionManager.kt", l = {630}, m = "invokeSuspend")
final class SelectionManager$onClearSelectionRequested$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $block;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager$onClearSelectionRequested$1(BsUTWEAMAI bsUTWEAMAI, Function0<Unit> function0, C9872eyd3OXAZgV<? super SelectionManager$onClearSelectionRequested$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = bsUTWEAMAI;
        this.$block = function0;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SelectionManager$onClearSelectionRequested$1 selectionManager$onClearSelectionRequested$1 = new SelectionManager$onClearSelectionRequested$1(this.this$0, this.$block, eyd3oxazgv);
        selectionManager$onClearSelectionRequested$1.L$0 = obj;
        return selectionManager$onClearSelectionRequested$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BsUTWEAMAI bsUTWEAMAI = this.this$0;
            final Function0<Unit> function0 = this.$block;
            AnonymousClass1 r3 = new Function1<eyd3OXAZgV, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m135invokek4lQ0M(((eyd3OXAZgV) obj).OooO0OO());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M  reason: not valid java name */
                public final void m135invokek4lQ0M(long j) {
                    function0.invoke();
                }
            };
            this.label = 1;
            bsUTWEAMAI.getClass();
            Object OooO00o = cWbN6pumKk.OooO00o((OooOOOO) this.L$0, new SelectionManager$detectNonConsumingTap$2(r3, (C9872eyd3OXAZgV<? super SelectionManager$detectNonConsumingTap$2>) null), this);
            if (OooO00o != coroutineSingletons) {
                OooO00o = Unit.INSTANCE;
            }
            if (OooO00o == coroutineSingletons) {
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
        return ((SelectionManager$onClearSelectionRequested$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
