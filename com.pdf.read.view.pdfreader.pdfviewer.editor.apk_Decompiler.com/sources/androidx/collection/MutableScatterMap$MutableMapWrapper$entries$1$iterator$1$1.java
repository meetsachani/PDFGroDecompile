package androidx.collection;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0779OooO0oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", f = "ScatterMap.kt", l = {1328}, m = "invokeSuspend")
final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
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
    final /* synthetic */ C0771OooO this$0;
    final /* synthetic */ C0779OooO0oo this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1(C0771OooO oooO, C0779OooO0oo oooO0oo, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 = new MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1(this.this$0, (C0779OooO0oo) null, eyd3oxazgv);
        mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1.L$0 = obj;
        return mutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0077  */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 8
            if (r2 == 0) goto L_0x0035
            if (r2 != r1) goto L_0x002d
            int r2 = r0.I$3
            int r5 = r0.I$2
            long r6 = r0.J$0
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$3
            long[] r10 = (long[]) r10
            java.lang.Object r11 = r0.L$2
            oOOO0O0O.OoooOo0.OooO r11 = (oOOO0O0O.OoooOo0.C0771OooO) r11
            java.lang.Object r11 = r0.L$1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r11)
            java.lang.Object r11 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r11 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)
            goto L_0x0072
        L_0x002d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r19)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r2 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r2
            oOOO0O0O.OoooOo0.OooO r2 = r0.this$0
            long[] r2 = r2.HISPj7KHQ7
            int r5 = r2.length
            int r5 = r5 + -2
            if (r5 < 0) goto L_0x0080
            r6 = r3
        L_0x0046:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x007c
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            int r9 = 8 - r9
            r10 = r2
            r2 = r3
            r15 = r9
            r9 = r5
            r5 = r15
            r16 = r7
            r8 = r6
            r6 = r16
        L_0x0067:
            if (r2 >= r5) goto L_0x0077
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.32E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 < 0) goto L_0x0075
        L_0x0072:
            long r6 = r6 >> r4
            int r2 = r2 + r1
            goto L_0x0067
        L_0x0075:
            r1 = 0
            throw r1
        L_0x0077:
            if (r5 != r4) goto L_0x0080
            r6 = r8
            r5 = r9
            r2 = r10
        L_0x007c:
            if (r6 == r5) goto L_0x0080
            int r6 = r6 + r1
            goto L_0x0046
        L_0x0080:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
