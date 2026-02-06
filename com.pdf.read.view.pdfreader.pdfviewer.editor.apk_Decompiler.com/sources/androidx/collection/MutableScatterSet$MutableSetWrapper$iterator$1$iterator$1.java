package androidx.collection;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", l = {1060}, m = "invokeSuspend")
final class MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ C0781OooOO0O this$0;
    final /* synthetic */ HISPj7KHQ7 this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(C0781OooOO0O oooOO0O, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooOO0O;
        this.this$1 = hISPj7KHQ7;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 = new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, eyd3oxazgv);
        mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.L$0 = obj;
        return mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00a0  */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r5 = 8
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            int r2 = r0.I$3
            int r6 = r0.I$2
            long r7 = r0.J$0
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$3
            long[] r11 = (long[]) r11
            java.lang.Object r12 = r0.L$2
            oOOO0O0O.OoooOo0.OooOO0O r12 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r12
            java.lang.Object r13 = r0.L$1
            androidx.collection.HISPj7KHQ7 r13 = (androidx.collection.HISPj7KHQ7) r13
            java.lang.Object r14 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r14 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            goto L_0x009d
        L_0x002c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r2 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r2
            oOOO0O0O.OoooOo0.OooOO0O r6 = r0.this$0
            androidx.collection.HISPj7KHQ7 r7 = r0.this$1
            long[] r8 = r6.HISPj7KHQ7
            int r9 = r8.length
            int r9 = r9 + -2
            if (r9 < 0) goto L_0x00b0
            r10 = 0
        L_0x0047:
            r11 = r8[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L_0x00ab
            int r13 = r10 - r9
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = 0
            r19 = r11
            r12 = r6
            r11 = r8
            r6 = r13
            r13 = r7
            r7 = r19
            r21 = r10
            r10 = r9
            r9 = r21
        L_0x006d:
            if (r2 >= r6) goto L_0x00a0
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L_0x009d
            int r15 = r9 << 3
            int r15 = r15 + r2
            r13.HISPj7KHQ7(r15)
            java.lang.Object[] r4 = r12.Wja3o2vx62
            r4 = r4[r15]
            r0.L$0 = r14
            r0.L$1 = r13
            r0.L$2 = r12
            r0.L$3 = r11
            r0.I$0 = r10
            r0.I$1 = r9
            r0.J$0 = r7
            r0.I$2 = r6
            r0.I$3 = r2
            r0.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = r14.HISPj7KHQ7(r4, r0)
            if (r4 != r1) goto L_0x009d
            return r1
        L_0x009d:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L_0x006d
        L_0x00a0:
            if (r6 != r5) goto L_0x00b0
            r8 = r11
            r6 = r12
            r7 = r13
            r2 = r14
            r19 = r10
            r10 = r9
            r9 = r19
        L_0x00ab:
            if (r10 == r9) goto L_0x00b0
            int r10 = r10 + 1
            goto L_0x0047
        L_0x00b0:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
