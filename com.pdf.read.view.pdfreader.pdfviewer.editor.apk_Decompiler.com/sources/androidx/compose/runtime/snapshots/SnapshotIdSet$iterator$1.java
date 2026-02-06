package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", l = {295, 300, 307}, m = "invokeSuspend")
final class SnapshotIdSet$iterator$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotIdSet$iterator$1(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super SnapshotIdSet$iterator$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = wja3o2vx62;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SnapshotIdSet$iterator$1 snapshotIdSet$iterator$1 = new SnapshotIdSet$iterator$1(this.this$0, eyd3oxazgv);
        snapshotIdSet$iterator$1.L$0 = obj;
        return snapshotIdSet$iterator$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 64
            r4 = 0
            r5 = 1
            r7 = 3
            r8 = 2
            r10 = 0
            r12 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r12) goto L_0x0036
            if (r2 == r8) goto L_0x002b
            if (r2 != r7) goto L_0x0023
            int r2 = r0.I$0
            java.lang.Object r8 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r8 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            goto L_0x00ec
        L_0x0023:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x002b:
            int r2 = r0.I$0
            java.lang.Object r13 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r13 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            goto L_0x00af
        L_0x0036:
            int r2 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r14 = r0.L$1
            int[] r14 = (int[]) r14
            java.lang.Object r15 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r15 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            goto L_0x0074
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r2 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r2
            androidx.compose.runtime.snapshots.Wja3o2vx62 r13 = r0.this$0
            int[] r13 = r13.belowBound
            if (r13 == 0) goto L_0x0078
            int r14 = r13.length
            r15 = r2
            r2 = r14
            r14 = r13
            r13 = 0
        L_0x005a:
            if (r13 >= r2) goto L_0x0077
            r9 = r14[r13]
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r9)
            r0.L$0 = r15
            r0.L$1 = r14
            r0.I$0 = r13
            r0.I$1 = r2
            r0.label = r12
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r15.HISPj7KHQ7(r7, r0)
            if (r7 != r1) goto L_0x0074
            return r1
        L_0x0074:
            int r13 = r13 + r12
            r7 = 3
            goto L_0x005a
        L_0x0077:
            r2 = r15
        L_0x0078:
            androidx.compose.runtime.snapshots.Wja3o2vx62 r7 = r0.this$0
            long r13 = r7.lowerSet
            int r7 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r7 == 0) goto L_0x00b2
            r13 = r2
            r2 = 0
        L_0x0084:
            if (r2 >= r3) goto L_0x00b1
            androidx.compose.runtime.snapshots.Wja3o2vx62 r7 = r0.this$0
            long r14 = r7.lowerSet
            long r17 = r5 << r2
            long r14 = r14 & r17
            int r7 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r7 == 0) goto L_0x00af
            androidx.compose.runtime.snapshots.Wja3o2vx62 r7 = r0.this$0
            int r7 = r7.lowerBound
            int r7 = r7 + r2
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r7)
            r0.L$0 = r13
            r0.L$1 = r4
            r0.I$0 = r2
            r0.label = r8
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r13.HISPj7KHQ7(r9, r0)
            if (r7 != r1) goto L_0x00af
            return r1
        L_0x00af:
            int r2 = r2 + r12
            goto L_0x0084
        L_0x00b1:
            r2 = r13
        L_0x00b2:
            androidx.compose.runtime.snapshots.Wja3o2vx62 r7 = r0.this$0
            long r7 = r7.upperSet
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L_0x00f1
            r8 = r2
            r9 = 0
        L_0x00be:
            if (r9 >= r3) goto L_0x00f1
            androidx.compose.runtime.snapshots.Wja3o2vx62 r2 = r0.this$0
            long r13 = r2.upperSet
            long r15 = r5 << r9
            long r13 = r13 & r15
            int r2 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r2 == 0) goto L_0x00ee
            int r2 = r9 + 64
            androidx.compose.runtime.snapshots.Wja3o2vx62 r7 = r0.this$0
            int r7 = r7.lowerBound
            int r7 = r7 + r2
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r7)
            r0.L$0 = r8
            r0.L$1 = r4
            r0.I$0 = r9
            r7 = 3
            r0.label = r7
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = r8.HISPj7KHQ7(r2, r0)
            if (r2 != r1) goto L_0x00eb
            return r1
        L_0x00eb:
            r2 = r9
        L_0x00ec:
            r9 = r2
            goto L_0x00ef
        L_0x00ee:
            r7 = 3
        L_0x00ef:
            int r9 = r9 + r12
            goto L_0x00be
        L_0x00f1:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SnapshotIdSet$iterator$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
