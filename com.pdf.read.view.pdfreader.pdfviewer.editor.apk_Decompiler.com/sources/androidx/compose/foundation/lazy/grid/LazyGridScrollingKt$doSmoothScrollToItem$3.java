package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.lazy.grid.LazyGridScrollingKt$doSmoothScrollToItem$3", f = "LazyGridScrolling.kt", l = {128, 223}, m = "invokeSuspend")
final class LazyGridScrollingKt$doSmoothScrollToItem$3 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $scrollOffset;
    final /* synthetic */ int $slotsPerLine;
    final /* synthetic */ SJowARcXwM $this_doSmoothScrollToItem;
    float F$0;
    float F$1;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridScrollingKt$doSmoothScrollToItem$3(SJowARcXwM sJowARcXwM, int i, int i2, int i3, C9872eyd3OXAZgV<? super LazyGridScrollingKt$doSmoothScrollToItem$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_doSmoothScrollToItem = sJowARcXwM;
        this.$index = i;
        this.$slotsPerLine = i2;
        this.$scrollOffset = i3;
    }

    /* access modifiers changed from: private */
    public static final boolean invokeSuspend$isOvershot(boolean z, SJowARcXwM sJowARcXwM, int i, int i2) {
        if (z) {
            if (sJowARcXwM.OooO00o() <= i && (sJowARcXwM.OooO00o() != i || sJowARcXwM.OooO0O0() <= i2)) {
                return false;
            }
        } else if (sJowARcXwM.OooO00o() >= i && (sJowARcXwM.OooO00o() != i || sJowARcXwM.OooO0O0() >= i2)) {
            return false;
        }
        return true;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        LazyGridScrollingKt$doSmoothScrollToItem$3 lazyGridScrollingKt$doSmoothScrollToItem$3 = new LazyGridScrollingKt$doSmoothScrollToItem$3(this.$this_doSmoothScrollToItem, this.$index, this.$slotsPerLine, this.$scrollOffset, eyd3oxazgv);
        lazyGridScrollingKt$doSmoothScrollToItem$3.L$0 = obj;
        return lazyGridScrollingKt$doSmoothScrollToItem$3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: oOOO0O0O.OooooO0.OooO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cc A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ce A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00de A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e0 A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00fe A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x012e A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0131 A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0137 A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x013a A[Catch:{ ItemFoundInScroll -> 0x0198 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01fe A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            r30 = this;
            r8 = r30
            r9 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r8.label
            r11 = 0
            r12 = 2
            if (r0 == 0) goto L_0x0045
            if (r0 == r9) goto L_0x001c
            if (r0 != r12) goto L_0x0014
            kotlin.Wja3o2vx62.Wja3o2vx62(r31)
            goto L_0x01ff
        L_0x0014:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x001c:
            int r0 = r8.I$0
            float r1 = r8.F$1
            float r2 = r8.F$0
            java.lang.Object r3 = r8.L$3
            kotlin.jvm.internal.Ref$IntRef r3 = (kotlin.jvm.internal.Ref$IntRef) r3
            java.lang.Object r4 = r8.L$2
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
            java.lang.Object r5 = r8.L$1
            kotlin.jvm.internal.Ref$BooleanRef r5 = (kotlin.jvm.internal.Ref$BooleanRef) r5
            java.lang.Object r6 = r8.L$0
            oOOO0O0O.OooooO0.OooO r6 = (oOOO0O0O.OooooO0.C0908OooO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r31)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r7 = r1
            r28 = r6
            r6 = r2
            r2 = r28
            r29 = r5
            r5 = r3
            r3 = r29
            goto L_0x0189
        L_0x0042:
            r0 = move-exception
            goto L_0x01a5
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r31)
            java.lang.Object r0 = r8.L$0
            r6 = r0
            oOOO0O0O.OooooO0.OooO r6 = (oOOO0O0O.OooooO0.C0908OooO) r6
            androidx.compose.foundation.lazy.grid.SJowARcXwM r0 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.o000Ooo.Wja3o2vx62 r0 = r0.OyIbF7L6XB()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r1 = androidx.compose.foundation.lazy.grid.R7N8DF4OVS.TargetDistance     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r0 = r0.Oooo(r1)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            androidx.compose.foundation.lazy.grid.SJowARcXwM r1 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.o000Ooo.Wja3o2vx62 r1 = r1.OyIbF7L6XB()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r2 = androidx.compose.foundation.lazy.grid.R7N8DF4OVS.BoundDistance     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r1 = r1.Oooo(r2)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r2.<init>()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r2.element = r9     // Catch:{ ItemFoundInScroll -> 0x0042 }
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r3.<init>()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r4 = 30
            oOOO0O0O.Ooooo00.BsUTWEAMAI r4 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.HISPj7KHQ7(r11, r11, r4)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r3.element = r4     // Catch:{ ItemFoundInScroll -> 0x0042 }
            androidx.compose.foundation.lazy.grid.SJowARcXwM r4 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            int r5 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.Oooooo.R7N8DF4OVS r4 = androidx.compose.foundation.lazy.grid.R7N8DF4OVS.Wja3o2vx62(r4, r5)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            if (r4 != 0) goto L_0x019b
            int r4 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0042 }
            androidx.compose.foundation.lazy.grid.SJowARcXwM r5 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            int r5 = r5.OooO00o()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            if (r4 <= r5) goto L_0x0093
            r4 = r9
            goto L_0x0094
        L_0x0093:
            r4 = 0
        L_0x0094:
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r5.<init>()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r5.element = r9     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r7 = r1
            r28 = r6
            r6 = r0
            r0 = r4
            r4 = r3
            r3 = r2
            r2 = r28
        L_0x00a4:
            boolean r1 = r3.element     // Catch:{ ItemFoundInScroll -> 0x0198 }
            if (r1 == 0) goto L_0x0208
            androidx.compose.foundation.lazy.grid.SJowARcXwM r1 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0198 }
            oOOO0O0O.Oooooo.OooO0Oo r1 = r1.OooO0Oo()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r1 = r1.HISPj7KHQ7()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            if (r1 <= 0) goto L_0x0208
            androidx.compose.foundation.lazy.grid.SJowARcXwM r1 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0198 }
            oOOO0O0O.Oooooo.OooO0Oo r1 = r1.OooO0Oo()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            java.util.List r1 = r1.Wja3o2vx62()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r1 = androidx.compose.foundation.lazy.grid.R7N8DF4OVS.HISPj7KHQ7(r1)     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r14 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0198 }
            androidx.compose.foundation.lazy.grid.SJowARcXwM r15 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r15 = r15.OooO00o()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            if (r14 >= r15) goto L_0x00ce
            r14 = r9
            goto L_0x00cf
        L_0x00ce:
            r14 = 0
        L_0x00cf:
            int r15 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0198 }
            androidx.compose.foundation.lazy.grid.SJowARcXwM r13 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r13 = r13.OooO00o()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r15 = r15 - r13
            int r13 = r8.$slotsPerLine     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r16 = r13 + -1
            if (r14 == 0) goto L_0x00e0
            r14 = -1
            goto L_0x00e1
        L_0x00e0:
            r14 = r9
        L_0x00e1:
            int r16 = r16 * r14
            int r15 = r15 + r16
            int r15 = r15 / r13
            int r1 = r1 * r15
            float r1 = (float) r1     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r13 = r8.$scrollOffset     // Catch:{ ItemFoundInScroll -> 0x0198 }
            float r13 = (float) r13     // Catch:{ ItemFoundInScroll -> 0x0198 }
            float r1 = r1 + r13
            androidx.compose.foundation.lazy.grid.SJowARcXwM r13 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r13 = r13.OooO0O0()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            float r13 = (float) r13     // Catch:{ ItemFoundInScroll -> 0x0198 }
            float r1 = r1 - r13
            float r13 = java.lang.Math.abs(r1)     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r13 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r13 >= 0) goto L_0x00fe
        L_0x00fc:
            r15 = r1
            goto L_0x0104
        L_0x00fe:
            if (r0 == 0) goto L_0x0102
            r15 = r6
            goto L_0x0104
        L_0x0102:
            float r1 = -r6
            goto L_0x00fc
        L_0x0104:
            T r1 = r4.element     // Catch:{ ItemFoundInScroll -> 0x0198 }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r1     // Catch:{ ItemFoundInScroll -> 0x0198 }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOOOo(r1)     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r4.element = r1     // Catch:{ ItemFoundInScroll -> 0x0198 }
            kotlin.jvm.internal.Ref$FloatRef r16 = new kotlin.jvm.internal.Ref$FloatRef     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r16.<init>()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            T r1 = r4.element     // Catch:{ ItemFoundInScroll -> 0x0198 }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r1     // Catch:{ ItemFoundInScroll -> 0x0198 }
            java.lang.Float r13 = new java.lang.Float     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r13.<init>(r15)     // Catch:{ ItemFoundInScroll -> 0x0198 }
            T r14 = r4.element     // Catch:{ ItemFoundInScroll -> 0x0198 }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r14 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r14     // Catch:{ ItemFoundInScroll -> 0x0198 }
            java.lang.Object r14 = r14.BsUTWEAMAI()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            java.lang.Number r14 = (java.lang.Number) r14     // Catch:{ ItemFoundInScroll -> 0x0198 }
            float r14 = r14.floatValue()     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r14 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r14 != 0) goto L_0x0131
            r26 = 0
            goto L_0x0133
        L_0x0131:
            r26 = r9
        L_0x0133:
            androidx.compose.foundation.lazy.grid.LazyGridScrollingKt$doSmoothScrollToItem$3$2 r27 = new androidx.compose.foundation.lazy.grid.LazyGridScrollingKt$doSmoothScrollToItem$3$2     // Catch:{ ItemFoundInScroll -> 0x0198 }
            if (r0 == 0) goto L_0x013a
            r19 = r9
            goto L_0x013c
        L_0x013a:
            r19 = 0
        L_0x013c:
            int r14 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0198 }
            androidx.compose.foundation.lazy.grid.SJowARcXwM r12 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0198 }
            int r11 = r8.$scrollOffset     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r22 = r14
            r14 = r27
            r17 = r2
            r18 = r3
            r20 = r7
            r21 = r5
            r23 = r12
            r24 = r11
            r25 = r4
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.L$0 = r2     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.L$1 = r3     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.L$2 = r4     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.L$3 = r5     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.F$0 = r6     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.F$1 = r7     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.I$0 = r0     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r8.label = r9     // Catch:{ ItemFoundInScroll -> 0x0198 }
            r11 = 0
            r12 = 2
            r14 = r2
            r2 = r13
            r13 = r3
            r3 = r11
            r11 = r4
            r4 = r26
            r15 = r5
            r5 = r27
            r16 = r6
            r6 = r30
            r17 = r7
            r7 = r12
            java.lang.Object r1 = androidx.compose.animation.core.BsUTWEAMAI.BsUTWEAMAI(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ ItemFoundInScroll -> 0x0195 }
            if (r1 != r10) goto L_0x0181
            return r10
        L_0x0181:
            r4 = r11
            r3 = r13
            r2 = r14
            r5 = r15
            r6 = r16
            r7 = r17
        L_0x0189:
            int r1 = r5.element     // Catch:{ ItemFoundInScroll -> 0x0192 }
            int r1 = r1 + r9
            r5.element = r1     // Catch:{ ItemFoundInScroll -> 0x0192 }
            r11 = 0
            r12 = 2
            goto L_0x00a4
        L_0x0192:
            r0 = move-exception
            r6 = r2
            goto L_0x01a5
        L_0x0195:
            r0 = move-exception
        L_0x0196:
            r6 = r14
            goto L_0x01a5
        L_0x0198:
            r0 = move-exception
            r14 = r2
            goto L_0x0196
        L_0x019b:
            androidx.compose.foundation.lazy.grid.ItemFoundInScroll r0 = new androidx.compose.foundation.lazy.grid.ItemFoundInScroll     // Catch:{ ItemFoundInScroll -> 0x0042 }
            T r1 = r3.element     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r1     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r0.<init>(r4, r1)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            throw r0     // Catch:{ ItemFoundInScroll -> 0x0042 }
        L_0x01a5:
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = r0.getPreviousAnimation()
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOOOo(r1)
            oOOO0O0O.Oooooo.R7N8DF4OVS r0 = r0.getItem()
            oOOO0O0O.Oooooo.OooO0o r0 = (oOOO0O0O.Oooooo.OooO0o) r0
            long r2 = r0.OooO0OO()
            int r0 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.HISPj7KHQ7
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            int r2 = r8.$scrollOffset
            int r0 = r0 + r2
            float r0 = (float) r0
            kotlin.jvm.internal.Ref$FloatRef r2 = new kotlin.jvm.internal.Ref$FloatRef
            r2.<init>()
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            java.lang.Object r4 = r1.BsUTWEAMAI()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L_0x01df
            r13 = r9
            goto L_0x01e0
        L_0x01df:
            r13 = 0
        L_0x01e0:
            r4 = r13 ^ 1
            androidx.compose.foundation.lazy.grid.LazyGridScrollingKt$doSmoothScrollToItem$3$4 r5 = new androidx.compose.foundation.lazy.grid.LazyGridScrollingKt$doSmoothScrollToItem$3$4
            r5.<init>(r0, r2, r6)
            r0 = 0
            r8.L$0 = r0
            r8.L$1 = r0
            r8.L$2 = r0
            r8.L$3 = r0
            r2 = 2
            r8.label = r2
            r7 = 2
            r2 = r3
            r3 = r0
            r6 = r30
            java.lang.Object r0 = androidx.compose.animation.core.BsUTWEAMAI.BsUTWEAMAI(r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r10) goto L_0x01ff
            return r10
        L_0x01ff:
            androidx.compose.foundation.lazy.grid.SJowARcXwM r0 = r8.$this_doSmoothScrollToItem
            int r1 = r8.$index
            int r2 = r8.$scrollOffset
            r0.OooOOO(r1, r2)
        L_0x0208:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridScrollingKt$doSmoothScrollToItem$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LazyGridScrollingKt$doSmoothScrollToItem$3) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
