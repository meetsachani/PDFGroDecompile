package kotlin.collections;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, 40, 49, 55, 58}, m = "invokeSuspend")
final class SlidingWindowKt$windowedIterator$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Iterator<Object> $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SlidingWindowKt$windowedIterator$1(int i, int i2, Iterator<Object> it2, boolean z, boolean z2, C9872eyd3OXAZgV<? super SlidingWindowKt$windowedIterator$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$size = i;
        this.$step = i2;
        this.$iterator = it2;
        this.$reuseBuffer = z;
        this.$partialWindows = z2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, eyd3oxazgv);
        slidingWindowKt$windowedIterator$1.L$0 = obj;
        return slidingWindowKt$windowedIterator$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x011e A[SYNTHETIC] */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x0055
            if (r1 == r6) goto L_0x0042
            if (r1 == r5) goto L_0x003d
            if (r1 == r4) goto L_0x002c
            if (r1 == r3) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            goto L_0x003d
        L_0x0017:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x001f:
            java.lang.Object r1 = r11.L$1
            oOOO0O0O.oO0oO0.OooOoo r1 = (oOOO0O0O.oO0oO0.C8192OooOoo) r1
            java.lang.Object r4 = r11.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r4 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0146
        L_0x002c:
            java.lang.Object r1 = r11.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r5 = r11.L$1
            oOOO0O0O.oO0oO0.OooOoo r5 = (oOOO0O0O.oO0oO0.C8192OooOoo) r5
            java.lang.Object r8 = r11.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r8 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0118
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0162
        L_0x0042:
            int r1 = r11.I$0
            java.lang.Object r2 = r11.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r11.L$1
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.Object r4 = r11.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r4 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r9 = r1
            goto L_0x00a0
        L_0x0055:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOOoo.OooO0OO r12 = (oOOO0O0O.oO0oOOoo.C8312OooO0OO) r12
            int r1 = r11.$size
            r8 = 1024(0x400, float:1.435E-42)
            if (r1 <= r8) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r8 = r1
        L_0x0064:
            int r9 = r11.$step
            int r9 = r9 - r1
            r1 = 0
            if (r9 < 0) goto L_0x00d4
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r8)
            java.util.Iterator<java.lang.Object> r3 = r11.$iterator
            r4 = r12
            r10 = r3
            r3 = r2
            r2 = r10
        L_0x0075:
            boolean r12 = r2.hasNext()
            if (r12 == 0) goto L_0x00b2
            java.lang.Object r12 = r2.next()
            if (r1 <= 0) goto L_0x0084
            int r1 = r1 + -1
            goto L_0x0075
        L_0x0084:
            r3.add(r12)
            int r12 = r3.size()
            int r8 = r11.$size
            if (r12 != r8) goto L_0x0075
            r11.L$0 = r4
            r11.L$1 = r3
            r11.L$2 = r2
            r11.I$0 = r9
            r11.label = r6
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r4.HISPj7KHQ7(r3, r11)
            if (r12 != r0) goto L_0x00a0
            return r0
        L_0x00a0:
            boolean r12 = r11.$reuseBuffer
            if (r12 == 0) goto L_0x00a8
            r3.clear()
            goto L_0x00b0
        L_0x00a8:
            java.util.ArrayList r12 = new java.util.ArrayList
            int r1 = r11.$size
            r12.<init>(r1)
            r3 = r12
        L_0x00b0:
            r1 = r9
            goto L_0x0075
        L_0x00b2:
            boolean r12 = r3.isEmpty()
            r12 = r12 ^ r6
            if (r12 == 0) goto L_0x0162
            boolean r12 = r11.$partialWindows
            if (r12 != 0) goto L_0x00c5
            int r12 = r3.size()
            int r1 = r11.$size
            if (r12 != r1) goto L_0x0162
        L_0x00c5:
            r11.L$0 = r7
            r11.L$1 = r7
            r11.L$2 = r7
            r11.label = r5
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r4.HISPj7KHQ7(r3, r11)
            if (r12 != r0) goto L_0x0162
            return r0
        L_0x00d4:
            oOOO0O0O.oO0oO0.OooOoo r5 = new oOOO0O0O.oO0oO0.OooOoo
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r5.<init>(r8, r1)
            java.util.Iterator<java.lang.Object> r1 = r11.$iterator
            r8 = r12
        L_0x00de:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L_0x011e
            java.lang.Object r12 = r1.next()
            r5.R7N8DF4OVS(r12)
            boolean r12 = r5.SJowARcXwM()
            if (r12 == 0) goto L_0x00de
            int r12 = r5.size()
            int r9 = r11.$size
            if (r12 >= r9) goto L_0x00fe
            oOOO0O0O.oO0oO0.OooOoo r5 = r5.cWbN6pumKk(r9)
            goto L_0x00de
        L_0x00fe:
            boolean r12 = r11.$reuseBuffer
            if (r12 == 0) goto L_0x0104
            r12 = r5
            goto L_0x0109
        L_0x0104:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r5)
        L_0x0109:
            r11.L$0 = r8
            r11.L$1 = r5
            r11.L$2 = r1
            r11.label = r4
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r8.HISPj7KHQ7(r12, r11)
            if (r12 != r0) goto L_0x0118
            return r0
        L_0x0118:
            int r12 = r11.$step
            r5.OooO00o(r12)
            goto L_0x00de
        L_0x011e:
            boolean r12 = r11.$partialWindows
            if (r12 == 0) goto L_0x0162
            r1 = r5
            r4 = r8
        L_0x0124:
            int r12 = r1.size()
            int r5 = r11.$step
            if (r12 <= r5) goto L_0x014c
            boolean r12 = r11.$reuseBuffer
            if (r12 == 0) goto L_0x0132
            r12 = r1
            goto L_0x0137
        L_0x0132:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r1)
        L_0x0137:
            r11.L$0 = r4
            r11.L$1 = r1
            r11.L$2 = r7
            r11.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r4.HISPj7KHQ7(r12, r11)
            if (r12 != r0) goto L_0x0146
            return r0
        L_0x0146:
            int r12 = r11.$step
            r1.OooO00o(r12)
            goto L_0x0124
        L_0x014c:
            boolean r12 = r1.isEmpty()
            r12 = r12 ^ r6
            if (r12 == 0) goto L_0x0162
            r11.L$0 = r7
            r11.L$1 = r7
            r11.L$2 = r7
            r11.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r4.HISPj7KHQ7(r1, r11)
            if (r12 != r0) goto L_0x0162
            return r0
        L_0x0162:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.SlidingWindowKt$windowedIterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SlidingWindowKt$windowedIterator$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
