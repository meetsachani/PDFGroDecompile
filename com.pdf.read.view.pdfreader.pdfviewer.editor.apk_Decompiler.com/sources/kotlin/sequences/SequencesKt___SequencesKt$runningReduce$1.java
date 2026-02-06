package kotlin.sequences;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", f = "_Sequences.kt", l = {2368, 2371}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduce$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, Object, Object> $operation;
    final /* synthetic */ C8310OooO00o $this_runningReduce;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$runningReduce$1(C8310OooO00o oooO00o, Function2<Object, Object, Object> function2, C9872eyd3OXAZgV<? super SequencesKt___SequencesKt$runningReduce$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_runningReduce = oooO00o;
        this.$operation = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SequencesKt___SequencesKt$runningReduce$1 sequencesKt___SequencesKt$runningReduce$1 = new SequencesKt___SequencesKt$runningReduce$1(this.$this_runningReduce, this.$operation, eyd3oxazgv);
        sequencesKt___SequencesKt$runningReduce$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduce$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: oOOO0O0O.oO0oOOoo.OooO0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0023
            if (r1 == r3) goto L_0x0015
            if (r1 != r2) goto L_0x000d
            goto L_0x0015
        L_0x000d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0015:
            java.lang.Object r1 = r6.L$2
            java.lang.Object r3 = r6.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r6.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r4 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x004b
        L_0x0023:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            r4 = r7
            oOOO0O0O.oO0oOOoo.OooO0OO r4 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r4
            oOOO0O0O.oO0oOOoo.OooO00o r7 = r6.$this_runningReduce
            java.util.Iterator r7 = r7.iterator()
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x006a
            java.lang.Object r1 = r7.next()
            r6.L$0 = r4
            r6.L$1 = r7
            r6.L$2 = r1
            r6.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = r4.HISPj7KHQ7(r1, r6)
            if (r3 != r0) goto L_0x004a
            return r0
        L_0x004a:
            r3 = r7
        L_0x004b:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L_0x006a
            kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Object> r7 = r6.$operation
            java.lang.Object r5 = r3.next()
            java.lang.Object r1 = r7.invoke(r1, r5)
            r6.L$0 = r4
            r6.L$1 = r3
            r6.L$2 = r1
            r6.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r4.HISPj7KHQ7(r1, r6)
            if (r7 != r0) goto L_0x004b
            return r0
        L_0x006a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SequencesKt___SequencesKt$runningReduce$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
