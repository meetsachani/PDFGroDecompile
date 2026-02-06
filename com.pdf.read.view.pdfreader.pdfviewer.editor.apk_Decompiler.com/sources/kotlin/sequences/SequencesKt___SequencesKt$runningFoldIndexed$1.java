package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", l = {2339, 2344}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ Function3<Integer, Object, Object, Object> $operation;
    final /* synthetic */ C8310OooO00o $this_runningFoldIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningFoldIndexed$1(Object obj, C8310OooO00o oooO00o, Function3<? super Integer, Object, Object, Object> function3, C9872eyd3OXAZgV<? super SequencesKt___SequencesKt$runningFoldIndexed$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$initial = obj;
        this.$this_runningFoldIndexed = oooO00o;
        this.$operation = function3;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$initial, this.$this_runningFoldIndexed, this.$operation, eyd3oxazgv);
        sequencesKt___SequencesKt$runningFoldIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: oOOO0O0O.oO0oOOoo.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x002e
            if (r1 == r2) goto L_0x0026
            if (r1 != r3) goto L_0x001e
            int r1 = r9.I$0
            java.lang.Object r2 = r9.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r9.L$1
            java.lang.Object r5 = r9.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r5 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = r4
            r4 = r1
            goto L_0x004d
        L_0x001e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0026:
            java.lang.Object r1 = r9.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r1 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0043
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.L$0
            r1 = r10
            oOOO0O0O.oO0oOOoo.OooO0OO r1 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r1
            java.lang.Object r10 = r9.$initial
            r9.L$0 = r1
            r9.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r1.HISPj7KHQ7(r10, r9)
            if (r10 != r0) goto L_0x0043
            return r0
        L_0x0043:
            java.lang.Object r10 = r9.$initial
            oOOO0O0O.oO0oOOoo.OooO00o r2 = r9.$this_runningFoldIndexed
            java.util.Iterator r2 = r2.iterator()
            r4 = 0
            r5 = r1
        L_0x004d:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L_0x007f
            java.lang.Object r1 = r2.next()
            kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Object, java.lang.Object, java.lang.Object> r6 = r9.$operation
            int r7 = r4 + 1
            if (r4 < 0) goto L_0x007a
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r4)
            java.lang.Object r4 = r6.invoke(r8, r10, r1)
            r9.L$0 = r5
            r9.L$1 = r4
            r9.L$2 = r2
            r9.I$0 = r7
            r9.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = r5.HISPj7KHQ7(r4, r9)
            if (r10 != r0) goto L_0x0077
            return r0
        L_0x0077:
            r10 = r4
            r4 = r7
            goto L_0x004d
        L_0x007a:
            oOOO0O0O.oO0oO0.OooOO0O.o00oO0O()
            r10 = 0
            throw r10
        L_0x007f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
