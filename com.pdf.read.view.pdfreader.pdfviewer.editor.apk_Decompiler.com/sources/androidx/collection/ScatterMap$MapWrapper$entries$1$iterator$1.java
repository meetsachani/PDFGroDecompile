package androidx.collection;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0785OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1", f = "ScatterMap.kt", l = {701}, m = "invokeSuspend")
final class ScatterMap$MapWrapper$entries$1$iterator$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ C0785OooOOOO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScatterMap$MapWrapper$entries$1$iterator$1(C0785OooOOOO oooOOOO, C9872eyd3OXAZgV<? super ScatterMap$MapWrapper$entries$1$iterator$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooOOOO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ScatterMap$MapWrapper$entries$1$iterator$1 scatterMap$MapWrapper$entries$1$iterator$1 = new ScatterMap$MapWrapper$entries$1$iterator$1(this.this$0, eyd3oxazgv);
        scatterMap$MapWrapper$entries$1$iterator$1.L$0 = obj;
        return scatterMap$MapWrapper$entries$1$iterator$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0098 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a1  */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r5 = 8
            if (r2 == 0) goto L_0x0030
            if (r2 != r3) goto L_0x0028
            int r2 = r0.I$3
            int r6 = r0.I$2
            long r7 = r0.J$0
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$2
            long[] r11 = (long[]) r11
            java.lang.Object r12 = r0.L$1
            oOOO0O0O.OoooOo0.OooOOOO r12 = (oOOO0O0O.OoooOo0.C0785OooOOOO) r12
            java.lang.Object r13 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r13 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r22)
            goto L_0x0099
        L_0x0028:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r22)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r2 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r2
            oOOO0O0O.OoooOo0.OooOOOO r6 = r0.this$0
            long[] r7 = r6.HISPj7KHQ7
            int r8 = r7.length
            int r8 = r8 + -2
            if (r8 < 0) goto L_0x00b0
            r9 = 0
        L_0x0041:
            r10 = r7[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L_0x00a9
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = 0
            r18 = r12
            r12 = r6
            r6 = r18
            r19 = r10
            r11 = r7
            r10 = r8
            r7 = r19
        L_0x0065:
            if (r2 >= r6) goto L_0x00a1
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L_0x009c
            int r14 = r9 << 3
            int r14 = r14 + r2
            oOOO0O0O.OoooOo0.OooO0O0 r15 = new oOOO0O0O.OoooOo0.OooO0O0
            java.lang.Object[] r4 = r12.Wja3o2vx62
            r4 = r4[r14]
            java.lang.Object[] r5 = r12.eyd3OXAZgV
            r5 = r5[r14]
            r15.<init>(r4, r5)
            r0.L$0 = r13
            r0.L$1 = r12
            r0.L$2 = r11
            r0.I$0 = r10
            r0.I$1 = r9
            r0.J$0 = r7
            r0.I$2 = r6
            r0.I$3 = r2
            r0.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = r13.HISPj7KHQ7(r15, r0)
            if (r4 != r1) goto L_0x0099
            return r1
        L_0x0099:
            r4 = 8
            goto L_0x009d
        L_0x009c:
            r4 = r5
        L_0x009d:
            long r7 = r7 >> r4
            int r2 = r2 + r3
            r5 = r4
            goto L_0x0065
        L_0x00a1:
            r4 = r5
            if (r6 != r4) goto L_0x00b0
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r13
            goto L_0x00aa
        L_0x00a9:
            r4 = r5
        L_0x00aa:
            if (r9 == r8) goto L_0x00b0
            int r9 = r9 + 1
            r5 = r4
            goto L_0x0041
        L_0x00b0:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ScatterMap$MapWrapper$entries$1$iterator$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
