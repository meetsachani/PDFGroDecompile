package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", f = "_Sequences.kt", l = {2873}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$zipWithNext$2 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8310OooO00o $this_zipWithNext;
    final /* synthetic */ Function2<Object, Object, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$zipWithNext$2(C8310OooO00o oooO00o, Function2<Object, Object, Object> function2, C9872eyd3OXAZgV<? super SequencesKt___SequencesKt$zipWithNext$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_zipWithNext = oooO00o;
        this.$transform = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2 = new SequencesKt___SequencesKt$zipWithNext$2(this.$this_zipWithNext, this.$transform, eyd3oxazgv);
        sequencesKt___SequencesKt$zipWithNext$2.L$0 = obj;
        return sequencesKt___SequencesKt$zipWithNext$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 != r2) goto L_0x0018
            java.lang.Object r1 = r6.L$2
            java.lang.Object r3 = r6.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r6.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r4 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
        L_0x0016:
            r7 = r1
            goto L_0x003d
        L_0x0018:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r7 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r7
            oOOO0O0O.oO0oOOoo.OooO00o r1 = r6.$this_zipWithNext
            java.util.Iterator r1 = r1.iterator()
            boolean r3 = r1.hasNext()
            if (r3 != 0) goto L_0x0036
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0036:
            java.lang.Object r3 = r1.next()
            r4 = r7
            r7 = r3
            r3 = r1
        L_0x003d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L_0x005c
            java.lang.Object r1 = r3.next()
            kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Object> r5 = r6.$transform
            java.lang.Object r7 = r5.invoke(r7, r1)
            r6.L$0 = r4
            r6.L$1 = r3
            r6.L$2 = r1
            r6.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r4.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x0016
            return r0
        L_0x005c:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt___SequencesKt$zipWithNext$2) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
