package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", l = {350}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<Object, Iterator<Object>> $iterator;
    final /* synthetic */ C8310OooO00o $source;
    final /* synthetic */ Function2<Integer, Object, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt__SequencesKt$flatMapIndexed$1(C8310OooO00o oooO00o, Function2<? super Integer, Object, Object> function2, Function1<Object, ? extends Iterator<Object>> function1, C9872eyd3OXAZgV<? super SequencesKt__SequencesKt$flatMapIndexed$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$source = oooO00o;
        this.$transform = function2;
        this.$iterator = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, eyd3oxazgv);
        sequencesKt__SequencesKt$flatMapIndexed$1.L$0 = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    public final Object invokeSuspend(Object obj) {
        int i;
        C8312OooO0OO oooO0OO;
        Iterator it2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            oooO0OO = (C8312OooO0OO) this.L$0;
            i = 0;
            it2 = this.$source.iterator();
        } else if (i2 == 1) {
            int i3 = this.I$0;
            it2 = (Iterator) this.L$1;
            oooO0OO = (C8312OooO0OO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            i = i3;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            Object next = it2.next();
            Function2<Integer, Object, Object> function2 = this.$transform;
            int i4 = i + 1;
            if (i >= 0) {
                Object invoke = function2.invoke(new Integer(i), next);
                this.L$0 = oooO0OO;
                this.L$1 = it2;
                this.I$0 = i4;
                this.label = 1;
                if (oooO0OO.BsUTWEAMAI(this.$iterator.invoke(invoke), this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i = i4;
            } else {
                OooOO0O.o00oO0O();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
