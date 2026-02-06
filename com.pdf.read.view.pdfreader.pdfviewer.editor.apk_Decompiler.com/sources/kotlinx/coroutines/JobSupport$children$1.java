package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {953, 955}, m = "invokeSuspend")
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OyIbF7L6XB this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super JobSupport$children$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oyIbF7L6XB;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, eyd3oxazgv);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0067  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 == r3) goto L_0x0024
            if (r1 != r2) goto L_0x001c
            java.lang.Object r1 = r6.L$2
            kotlinx.coroutines.internal.HISPj7KHQ7 r1 = (kotlinx.coroutines.internal.HISPj7KHQ7) r1
            java.lang.Object r3 = r6.L$1
            oOOO0O0O.oO0oOoO0.o00Oo0 r3 = (oOOO0O0O.oO0oOoO0.o00Oo0) r3
            java.lang.Object r4 = r6.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r4 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x007f
        L_0x001c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0024:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0084
        L_0x0028:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r7 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r7
            kotlinx.coroutines.OyIbF7L6XB r1 = r6.this$0
            java.lang.Object r1 = r1.Oooo0oo()
            boolean r4 = r1 instanceof oOOO0O0O.oO0oOoO0.C8352OooO0oO
            if (r4 == 0) goto L_0x0046
            oOOO0O0O.oO0oOoO0.OooO0oO r1 = (oOOO0O0O.oO0oOoO0.C8352OooO0oO) r1
            oOOO0O0O.oO0oOoO0.OooO0oo r1 = r1.o0000OO
            r6.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r7.HISPj7KHQ7(r1, r6)
            if (r7 != r0) goto L_0x0084
            return r0
        L_0x0046:
            boolean r3 = r1 instanceof oOOO0O0O.oO0oOoO0.C8391OoooOO0
            if (r3 == 0) goto L_0x0084
            oOOO0O0O.oO0oOoO0.OoooOO0 r1 = (oOOO0O0O.oO0oOoO0.C8391OoooOO0) r1
            oOOO0O0O.oO0oOoO0.o00Oo0 r1 = r1.Wja3o2vx62()
            if (r1 == 0) goto L_0x0084
            java.lang.Object r3 = r1.cWbN6pumKk()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r4)
            kotlinx.coroutines.internal.HISPj7KHQ7 r3 = (kotlinx.coroutines.internal.HISPj7KHQ7) r3
            r4 = r7
            r5 = r3
            r3 = r1
            r1 = r5
        L_0x0061:
            boolean r7 = r1.equals(r3)
            if (r7 != 0) goto L_0x0084
            boolean r7 = r1 instanceof oOOO0O0O.oO0oOoO0.C8352OooO0oO
            if (r7 == 0) goto L_0x007f
            r7 = r1
            oOOO0O0O.oO0oOoO0.OooO0oO r7 = (oOOO0O0O.oO0oOoO0.C8352OooO0oO) r7
            r6.L$0 = r4
            r6.L$1 = r3
            r6.L$2 = r1
            r6.label = r2
            oOOO0O0O.oO0oOoO0.OooO0oo r7 = r7.o0000OO
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r4.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x007f
            return r0
        L_0x007f:
            kotlinx.coroutines.internal.HISPj7KHQ7 r1 = r1.SJowARcXwM()
            goto L_0x0061
        L_0x0084:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8312OooO0OO oooO0OO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((JobSupport$children$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
