package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", l = {2397, 2401}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function3<Integer, Object, Object, Object> $operation;
    final /* synthetic */ C8310OooO00o $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningReduceIndexed$1(C8310OooO00o oooO00o, Function3<? super Integer, Object, Object, Object> function3, C9872eyd3OXAZgV<? super SequencesKt___SequencesKt$runningReduceIndexed$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_runningReduceIndexed = oooO00o;
        this.$operation = function3;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, eyd3oxazgv);
        sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.oO0oOOoo.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x0035
            if (r1 == r2) goto L_0x0027
            if (r1 != r3) goto L_0x001f
            int r1 = r9.I$0
            java.lang.Object r2 = r9.L$2
            java.lang.Object r4 = r9.L$1
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r9.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r5 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r8 = r2
            r2 = r1
            r1 = r8
            goto L_0x005c
        L_0x001f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0027:
            java.lang.Object r1 = r9.L$2
            java.lang.Object r4 = r9.L$1
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r9.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r5 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x005c
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.L$0
            r5 = r10
            oOOO0O0O.oO0oOOoo.OooO0OO r5 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r5
            oOOO0O0O.oO0oOOoo.OooO00o r10 = r9.$this_runningReduceIndexed
            java.util.Iterator r4 = r10.iterator()
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L_0x008e
            java.lang.Object r1 = r4.next()
            r9.L$0 = r5
            r9.L$1 = r4
            r9.L$2 = r1
            r9.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r5.HISPj7KHQ7(r1, r9)
            if (r10 != r0) goto L_0x005c
            return r0
        L_0x005c:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L_0x008e
            kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Object, java.lang.Object, java.lang.Object> r10 = r9.$operation
            int r6 = r2 + 1
            if (r2 < 0) goto L_0x0089
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r2)
            java.lang.Object r2 = r4.next()
            java.lang.Object r2 = r10.invoke(r7, r1, r2)
            r9.L$0 = r5
            r9.L$1 = r4
            r9.L$2 = r2
            r9.I$0 = r6
            r9.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r5.HISPj7KHQ7(r2, r9)
            if (r10 != r0) goto L_0x0086
            return r0
        L_0x0086:
            r1 = r2
            r2 = r6
            goto L_0x005c
        L_0x0089:
            oOOO0O0O.oO0oO0.OooOO0O.o00oO0O()
            r10 = 0
            throw r10
        L_0x008e:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
