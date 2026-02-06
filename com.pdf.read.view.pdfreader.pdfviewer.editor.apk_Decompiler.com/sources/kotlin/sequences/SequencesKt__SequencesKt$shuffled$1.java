package kotlin.sequences;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", l = {145}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$shuffled$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 $random;
    final /* synthetic */ C8310OooO00o $this_shuffled;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$shuffled$1(C8310OooO00o oooO00o, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super SequencesKt__SequencesKt$shuffled$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_shuffled = oooO00o;
        this.$random = hISPj7KHQ7;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt__SequencesKt$shuffled$1 sequencesKt__SequencesKt$shuffled$1 = new SequencesKt__SequencesKt$shuffled$1(this.$this_shuffled, this.$random, eyd3oxazgv);
        sequencesKt__SequencesKt$shuffled$1.L$0 = obj;
        return sequencesKt__SequencesKt$shuffled$1;
    }

    public final Object invokeSuspend(Object obj) {
        C8312OooO0OO oooO0OO;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8312OooO0OO oooO0OO2 = (C8312OooO0OO) this.L$0;
            C8310OooO00o<Object> oooO00o = this.$this_shuffled;
            C8255OooO0o0.OooOOO0(oooO00o, "<this>");
            ArrayList arrayList = new ArrayList();
            for (Object add : oooO00o) {
                arrayList.add(add);
            }
            list = arrayList;
            oooO0OO = oooO0OO2;
        } else if (i == 1) {
            list = (List) this.L$1;
            oooO0OO = (C8312OooO0OO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (!list.isEmpty()) {
            int nextInt = this.$random.nextInt(list.size());
            Object o000OOo = C8182OooOOOo.o000OOo(list);
            if (nextInt < list.size()) {
                o000OOo = list.set(nextInt, o000OOo);
            }
            this.L$0 = oooO0OO;
            this.L$1 = list;
            this.label = 1;
            if (oooO0OO.HISPj7KHQ7(o000OOo, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt__SequencesKt$shuffled$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
