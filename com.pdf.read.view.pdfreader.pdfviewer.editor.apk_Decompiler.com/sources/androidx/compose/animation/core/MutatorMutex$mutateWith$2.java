package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.MutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", l = {171, 158}, m = "invokeSuspend")
final class MutatorMutex$mutateWith$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function2<Object, C9872eyd3OXAZgV<Object>, Object> $block;
    final /* synthetic */ MutatePriority $priority;
    final /* synthetic */ Object $receiver;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutateWith$2(MutatePriority mutatePriority, R7N8DF4OVS r7n8df4ovs, Function2<Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, Object obj, C9872eyd3OXAZgV<? super MutatorMutex$mutateWith$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$priority = mutatePriority;
        this.this$0 = r7n8df4ovs;
        this.$block = function2;
        this.$receiver = obj;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        MutatorMutex$mutateWith$2 mutatorMutex$mutateWith$2 = new MutatorMutex$mutateWith$2(this.$priority, this.this$0, this.$block, this.$receiver, eyd3oxazgv);
        mutatorMutex$mutateWith$2.L$0 = obj;
        return mutatorMutex$mutateWith$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a7 A[Catch:{ all -> 0x00b1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a6 A[SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:32:0x00b9=Splitter:B:32:0x00b9, B:20:0x009c=Splitter:B:20:0x009c} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0040
            if (r1 == r3) goto L_0x0029
            if (r1 != r2) goto L_0x0021
            java.lang.Object r0 = r9.L$2
            androidx.compose.animation.core.R7N8DF4OVS r0 = (androidx.compose.animation.core.R7N8DF4OVS) r0
            java.lang.Object r1 = r9.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r1
            java.lang.Object r2 = r9.L$0
            oOOO0O0O.Ooooo00.OooOo0O r2 = (oOOO0O0O.Ooooo00.C0855OooOo0O) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x001e }
            goto L_0x009c
        L_0x001e:
            r10 = move-exception
            goto L_0x00b9
        L_0x0021:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0029:
            java.lang.Object r1 = r9.L$4
            androidx.compose.animation.core.R7N8DF4OVS r1 = (androidx.compose.animation.core.R7N8DF4OVS) r1
            java.lang.Object r3 = r9.L$3
            java.lang.Object r5 = r9.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r6 = r9.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r6 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r6
            java.lang.Object r7 = r9.L$0
            oOOO0O0O.Ooooo00.OooOo0O r7 = (oOOO0O0O.Ooooo00.C0855OooOo0O) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = r6
            goto L_0x0085
        L_0x0040:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r10 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r10
            oOOO0O0O.Ooooo00.OooOo0O r1 = new oOOO0O0O.Ooooo00.OooOo0O
            androidx.compose.animation.core.MutatePriority r5 = r9.$priority
            oOOO0O0O.oOo00OoO.SJowARcXwM r10 = r10.getCoroutineContext()
            oOOO0O0O.oO0oOoO0.OooOOo0 r6 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r10 = r10.get(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            oOOO0O0O.oO0oOoO0.OoooOoO r10 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r10
            r1.<init>(r5, r10)
            androidx.compose.animation.core.R7N8DF4OVS r10 = r9.this$0
            androidx.compose.animation.core.R7N8DF4OVS.eyd3OXAZgV(r10, r1)
            androidx.compose.animation.core.R7N8DF4OVS r10 = r9.this$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r10 = r10.mutex
            kotlin.jvm.functions.Function2<java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r5 = r9.$block
            java.lang.Object r6 = r9.$receiver
            androidx.compose.animation.core.R7N8DF4OVS r7 = r9.this$0
            r9.L$0 = r1
            r9.L$1 = r10
            r9.L$2 = r5
            r9.L$3 = r6
            r9.L$4 = r7
            r9.label = r3
            java.lang.Object r3 = r10.Wja3o2vx62(r4, r9)
            if (r3 != r0) goto L_0x0081
            return r0
        L_0x0081:
            r3 = r6
            r8 = r7
            r7 = r1
            r1 = r8
        L_0x0085:
            r9.L$0 = r7     // Catch:{ all -> 0x00b3 }
            r9.L$1 = r10     // Catch:{ all -> 0x00b3 }
            r9.L$2 = r1     // Catch:{ all -> 0x00b3 }
            r9.L$3 = r4     // Catch:{ all -> 0x00b3 }
            r9.L$4 = r4     // Catch:{ all -> 0x00b3 }
            r9.label = r2     // Catch:{ all -> 0x00b3 }
            java.lang.Object r2 = r5.invoke(r3, r9)     // Catch:{ all -> 0x00b3 }
            if (r2 != r0) goto L_0x0098
            return r0
        L_0x0098:
            r0 = r1
            r1 = r10
            r10 = r2
            r2 = r7
        L_0x009c:
            java.util.concurrent.atomic.AtomicReference r0 = r0.currentMutator     // Catch:{ all -> 0x00b1 }
        L_0x00a0:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch:{ all -> 0x00b1 }
            if (r3 == 0) goto L_0x00a7
            goto L_0x00ad
        L_0x00a7:
            java.lang.Object r3 = r0.get()     // Catch:{ all -> 0x00b1 }
            if (r3 == r2) goto L_0x00a0
        L_0x00ad:
            r1.OyIbF7L6XB(r4)
            return r10
        L_0x00b1:
            r10 = move-exception
            goto L_0x00cb
        L_0x00b3:
            r0 = move-exception
            r2 = r7
            r8 = r1
            r1 = r10
            r10 = r0
            r0 = r8
        L_0x00b9:
            java.util.concurrent.atomic.AtomicReference r0 = r0.currentMutator     // Catch:{ all -> 0x00b1 }
        L_0x00bd:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch:{ all -> 0x00b1 }
            if (r3 != 0) goto L_0x00ca
            java.lang.Object r3 = r0.get()     // Catch:{ all -> 0x00b1 }
            if (r3 != r2) goto L_0x00ca
            goto L_0x00bd
        L_0x00ca:
            throw r10     // Catch:{ all -> 0x00b1 }
        L_0x00cb:
            r1.OyIbF7L6XB(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.MutatorMutex$mutateWith$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((MutatorMutex$mutateWith$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
