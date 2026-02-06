package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", l = {69, 71}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$ifEmpty$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<C8310OooO00o> $defaultValue;
    final /* synthetic */ C8310OooO00o $this_ifEmpty;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$ifEmpty$1(C8310OooO00o oooO00o, Function0<? extends C8310OooO00o> function0, C9872eyd3OXAZgV<? super SequencesKt__SequencesKt$ifEmpty$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_ifEmpty = oooO00o;
        this.$defaultValue = function0;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.$this_ifEmpty, this.$defaultValue, eyd3oxazgv);
        sequencesKt__SequencesKt$ifEmpty$1.L$0 = obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8312OooO0OO oooO0OO = (C8312OooO0OO) this.L$0;
            Iterator it2 = this.$this_ifEmpty.iterator();
            if (it2.hasNext()) {
                this.label = 1;
                if (oooO0OO.BsUTWEAMAI(it2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                this.label = 2;
                oooO0OO.getClass();
                Object BsUTWEAMAI = oooO0OO.BsUTWEAMAI(this.$defaultValue.invoke().iterator(), this);
                if (BsUTWEAMAI != coroutineSingletons) {
                    BsUTWEAMAI = Unit.INSTANCE;
                }
                if (BsUTWEAMAI == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1 || i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
