package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {171, 119}, m = "invokeSuspend")
final class MutatorMutex$mutate$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function1<C9872eyd3OXAZgV<Object>, Object> $block;
    final /* synthetic */ MutatePriority $priority;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutatorMutex$mutate$2(MutatePriority mutatePriority, R7N8DF4OVS r7n8df4ovs, Function1<? super C9872eyd3OXAZgV<Object>, ? extends Object> function1, C9872eyd3OXAZgV<? super MutatorMutex$mutate$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$priority = mutatePriority;
        this.this$0 = r7n8df4ovs;
        this.$block = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.$priority, this.this$0, this.$block, eyd3oxazgv);
        mutatorMutex$mutate$2.L$0 = obj;
        return mutatorMutex$mutate$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x009f A[Catch:{ all -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009e A[SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:32:0x00b1=Splitter:B:32:0x00b1, B:20:0x0094=Splitter:B:20:0x0094} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x003e
            if (r1 == r3) goto L_0x0029
            if (r1 != r2) goto L_0x0021
            java.lang.Object r0 = r8.L$2
            androidx.compose.animation.core.R7N8DF4OVS r0 = (androidx.compose.animation.core.R7N8DF4OVS) r0
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r1
            java.lang.Object r2 = r8.L$0
            oOOO0O0O.Ooooo00.OooOo0O r2 = (oOOO0O0O.Ooooo00.C0855OooOo0O) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x001e }
            goto L_0x0094
        L_0x001e:
            r9 = move-exception
            goto L_0x00b1
        L_0x0021:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0029:
            java.lang.Object r1 = r8.L$3
            androidx.compose.animation.core.R7N8DF4OVS r1 = (androidx.compose.animation.core.R7N8DF4OVS) r1
            java.lang.Object r3 = r8.L$2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r5 = r8.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r5 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r5
            java.lang.Object r6 = r8.L$0
            oOOO0O0O.Ooooo00.OooOo0O r6 = (oOOO0O0O.Ooooo00.C0855OooOo0O) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r9 = r5
            goto L_0x007f
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r9 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r9
            oOOO0O0O.Ooooo00.OooOo0O r1 = new oOOO0O0O.Ooooo00.OooOo0O
            androidx.compose.animation.core.MutatePriority r5 = r8.$priority
            oOOO0O0O.oOo00OoO.SJowARcXwM r9 = r9.getCoroutineContext()
            oOOO0O0O.oO0oOoO0.OooOOo0 r6 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r9 = r9.get(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)
            oOOO0O0O.oO0oOoO0.OoooOoO r9 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r9
            r1.<init>(r5, r9)
            androidx.compose.animation.core.R7N8DF4OVS r9 = r8.this$0
            androidx.compose.animation.core.R7N8DF4OVS.eyd3OXAZgV(r9, r1)
            androidx.compose.animation.core.R7N8DF4OVS r9 = r8.this$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r9 = r9.mutex
            kotlin.jvm.functions.Function1<oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r5 = r8.$block
            androidx.compose.animation.core.R7N8DF4OVS r6 = r8.this$0
            r8.L$0 = r1
            r8.L$1 = r9
            r8.L$2 = r5
            r8.L$3 = r6
            r8.label = r3
            java.lang.Object r3 = r9.Wja3o2vx62(r4, r8)
            if (r3 != r0) goto L_0x007b
            return r0
        L_0x007b:
            r3 = r5
            r7 = r6
            r6 = r1
            r1 = r7
        L_0x007f:
            r8.L$0 = r6     // Catch:{ all -> 0x00ab }
            r8.L$1 = r9     // Catch:{ all -> 0x00ab }
            r8.L$2 = r1     // Catch:{ all -> 0x00ab }
            r8.L$3 = r4     // Catch:{ all -> 0x00ab }
            r8.label = r2     // Catch:{ all -> 0x00ab }
            java.lang.Object r2 = r3.invoke(r8)     // Catch:{ all -> 0x00ab }
            if (r2 != r0) goto L_0x0090
            return r0
        L_0x0090:
            r0 = r1
            r1 = r9
            r9 = r2
            r2 = r6
        L_0x0094:
            java.util.concurrent.atomic.AtomicReference r0 = r0.currentMutator     // Catch:{ all -> 0x00a9 }
        L_0x0098:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch:{ all -> 0x00a9 }
            if (r3 == 0) goto L_0x009f
            goto L_0x00a5
        L_0x009f:
            java.lang.Object r3 = r0.get()     // Catch:{ all -> 0x00a9 }
            if (r3 == r2) goto L_0x0098
        L_0x00a5:
            r1.OyIbF7L6XB(r4)
            return r9
        L_0x00a9:
            r9 = move-exception
            goto L_0x00c3
        L_0x00ab:
            r0 = move-exception
            r2 = r6
            r7 = r1
            r1 = r9
            r9 = r0
            r0 = r7
        L_0x00b1:
            java.util.concurrent.atomic.AtomicReference r0 = r0.currentMutator     // Catch:{ all -> 0x00a9 }
        L_0x00b5:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch:{ all -> 0x00a9 }
            if (r3 != 0) goto L_0x00c2
            java.lang.Object r3 = r0.get()     // Catch:{ all -> 0x00a9 }
            if (r3 != r2) goto L_0x00c2
            goto L_0x00b5
        L_0x00c2:
            throw r9     // Catch:{ all -> 0x00a9 }
        L_0x00c3:
            r1.OyIbF7L6XB(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.MutatorMutex$mutate$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((MutatorMutex$mutate$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
