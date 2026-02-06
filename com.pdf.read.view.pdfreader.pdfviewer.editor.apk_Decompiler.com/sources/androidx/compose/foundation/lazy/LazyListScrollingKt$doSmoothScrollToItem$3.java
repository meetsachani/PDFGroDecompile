package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3", f = "LazyListScrolling.kt", l = {114, 205}, m = "invokeSuspend")
final class LazyListScrollingKt$doSmoothScrollToItem$3 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $scrollOffset;
    final /* synthetic */ R7N8DF4OVS $this_doSmoothScrollToItem;
    float F$0;
    float F$1;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListScrollingKt$doSmoothScrollToItem$3(R7N8DF4OVS r7n8df4ovs, int i, int i2, C9872eyd3OXAZgV<? super LazyListScrollingKt$doSmoothScrollToItem$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_doSmoothScrollToItem = r7n8df4ovs;
        this.$index = i;
        this.$scrollOffset = i2;
    }

    /* access modifiers changed from: private */
    public static final boolean invokeSuspend$isOvershot(boolean z, R7N8DF4OVS r7n8df4ovs, int i, int i2) {
        if (z) {
            if (r7n8df4ovs.OooO00o() <= i && (r7n8df4ovs.OooO00o() != i || r7n8df4ovs.OooO0O0() <= i2)) {
                return false;
            }
        } else if (r7n8df4ovs.OooO00o() >= i && (r7n8df4ovs.OooO00o() != i || r7n8df4ovs.OooO0O0() >= i2)) {
            return false;
        }
        return true;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        LazyListScrollingKt$doSmoothScrollToItem$3 lazyListScrollingKt$doSmoothScrollToItem$3 = new LazyListScrollingKt$doSmoothScrollToItem$3(this.$this_doSmoothScrollToItem, this.$index, this.$scrollOffset, eyd3oxazgv);
        lazyListScrollingKt$doSmoothScrollToItem$3.L$0 = obj;
        return lazyListScrollingKt$doSmoothScrollToItem$3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: oOOO0O0O.OooooO0.OooO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c7 A[SYNTHETIC, Splitter:B:30:0x00c7] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0105 A[Catch:{ ItemFoundInScroll -> 0x019d }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0135 A[Catch:{ ItemFoundInScroll -> 0x019d }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0137 A[Catch:{ ItemFoundInScroll -> 0x019d }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x013c A[Catch:{ ItemFoundInScroll -> 0x019d }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x013f A[Catch:{ ItemFoundInScroll -> 0x019d }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01d9  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01fb A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            r30 = this;
            r8 = r30
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r8.label
            r10 = 1
            r11 = 0
            r12 = 2
            if (r0 == 0) goto L_0x0045
            if (r0 == r10) goto L_0x001c
            if (r0 != r12) goto L_0x0014
            kotlin.Wja3o2vx62.Wja3o2vx62(r31)
            goto L_0x01fc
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
            goto L_0x018f
        L_0x0042:
            r0 = move-exception
            goto L_0x01aa
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r31)
            java.lang.Object r0 = r8.L$0
            r6 = r0
            oOOO0O0O.OooooO0.OooO r6 = (oOOO0O0O.OooooO0.C0908OooO) r6
            androidx.compose.foundation.lazy.R7N8DF4OVS r0 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.o000Ooo.Wja3o2vx62 r0 = r0.OyIbF7L6XB()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r1 = oOOO0O0O.Oooooo0.C1033OooOOOO.TargetDistance     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r0 = r0.Oooo(r1)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            androidx.compose.foundation.lazy.R7N8DF4OVS r1 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.o000Ooo.Wja3o2vx62 r1 = r1.OyIbF7L6XB()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r2 = oOOO0O0O.Oooooo0.C1033OooOOOO.BoundDistance     // Catch:{ ItemFoundInScroll -> 0x0042 }
            float r1 = r1.Oooo(r2)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r2.<init>()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r2.element = r10     // Catch:{ ItemFoundInScroll -> 0x0042 }
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r3.<init>()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r4 = 30
            oOOO0O0O.Ooooo00.BsUTWEAMAI r4 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.HISPj7KHQ7(r11, r11, r4)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r3.element = r4     // Catch:{ ItemFoundInScroll -> 0x0042 }
            androidx.compose.foundation.lazy.R7N8DF4OVS r4 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            int r5 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.Oooooo0.OooO0O0 r4 = oOOO0O0O.Oooooo0.C1033OooOOOO.HISPj7KHQ7(r4, r5)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            if (r4 != 0) goto L_0x01a0
            int r4 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x0042 }
            androidx.compose.foundation.lazy.R7N8DF4OVS r5 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x0042 }
            int r5 = r5.OooO00o()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            if (r4 <= r5) goto L_0x0093
            r4 = r10
            goto L_0x0094
        L_0x0093:
            r4 = 0
        L_0x0094:
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r5.<init>()     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r5.element = r10     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r7 = r1
            r28 = r6
            r6 = r0
            r0 = r4
            r4 = r3
            r3 = r2
            r2 = r28
        L_0x00a4:
            boolean r1 = r3.element     // Catch:{ ItemFoundInScroll -> 0x019d }
            if (r1 == 0) goto L_0x0205
            androidx.compose.foundation.lazy.R7N8DF4OVS r1 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x019d }
            oOOO0O0O.Oooooo0.OooO0o r1 = r1.OooO0Oo()     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r1 = r1.HISPj7KHQ7()     // Catch:{ ItemFoundInScroll -> 0x019d }
            if (r1 <= 0) goto L_0x0205
            androidx.compose.foundation.lazy.R7N8DF4OVS r1 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x019d }
            oOOO0O0O.Oooooo0.OooO0o r1 = r1.OooO0Oo()     // Catch:{ ItemFoundInScroll -> 0x019d }
            java.util.List r1 = r1.Wja3o2vx62()     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r14 = r1.size()     // Catch:{ ItemFoundInScroll -> 0x019d }
            r15 = 0
            r16 = 0
        L_0x00c5:
            if (r15 >= r14) goto L_0x00dd
            java.lang.Object r17 = r1.get(r15)     // Catch:{ ItemFoundInScroll -> 0x00db }
            oOOO0O0O.Oooooo0.OooO0O0 r17 = (oOOO0O0O.Oooooo0.C1021OooO0O0) r17     // Catch:{ ItemFoundInScroll -> 0x00db }
            oOOO0O0O.Oooooo0.OooOO0O r17 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r17     // Catch:{ ItemFoundInScroll -> 0x00db }
            int r17 = r17.OyIbF7L6XB()     // Catch:{ ItemFoundInScroll -> 0x00db }
            int r16 = r16 + r17
            int r15 = r15 + 1
            goto L_0x00c5
        L_0x00d8:
            r6 = r2
            goto L_0x01aa
        L_0x00db:
            r0 = move-exception
            goto L_0x00d8
        L_0x00dd:
            int r1 = r1.size()     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r16 = r16 / r1
            int r1 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x019d }
            androidx.compose.foundation.lazy.R7N8DF4OVS r14 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r14 = r14.OooO00o()     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r1 = r1 - r14
            int r1 = r1 * r16
            float r1 = (float) r1     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r14 = r8.$scrollOffset     // Catch:{ ItemFoundInScroll -> 0x019d }
            float r14 = (float) r14     // Catch:{ ItemFoundInScroll -> 0x019d }
            float r1 = r1 + r14
            androidx.compose.foundation.lazy.R7N8DF4OVS r14 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r14 = r14.OooO0O0()     // Catch:{ ItemFoundInScroll -> 0x019d }
            float r14 = (float) r14     // Catch:{ ItemFoundInScroll -> 0x019d }
            float r1 = r1 - r14
            float r14 = java.lang.Math.abs(r1)     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 >= 0) goto L_0x0105
        L_0x0103:
            r15 = r1
            goto L_0x010b
        L_0x0105:
            if (r0 == 0) goto L_0x0109
            r15 = r6
            goto L_0x010b
        L_0x0109:
            float r1 = -r6
            goto L_0x0103
        L_0x010b:
            T r1 = r4.element     // Catch:{ ItemFoundInScroll -> 0x019d }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r1     // Catch:{ ItemFoundInScroll -> 0x019d }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOOOo(r1)     // Catch:{ ItemFoundInScroll -> 0x019d }
            r4.element = r1     // Catch:{ ItemFoundInScroll -> 0x019d }
            kotlin.jvm.internal.Ref$FloatRef r16 = new kotlin.jvm.internal.Ref$FloatRef     // Catch:{ ItemFoundInScroll -> 0x019d }
            r16.<init>()     // Catch:{ ItemFoundInScroll -> 0x019d }
            T r1 = r4.element     // Catch:{ ItemFoundInScroll -> 0x019d }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r1     // Catch:{ ItemFoundInScroll -> 0x019d }
            java.lang.Float r14 = new java.lang.Float     // Catch:{ ItemFoundInScroll -> 0x019d }
            r14.<init>(r15)     // Catch:{ ItemFoundInScroll -> 0x019d }
            T r13 = r4.element     // Catch:{ ItemFoundInScroll -> 0x019d }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r13 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r13     // Catch:{ ItemFoundInScroll -> 0x019d }
            java.lang.Object r13 = r13.BsUTWEAMAI()     // Catch:{ ItemFoundInScroll -> 0x019d }
            java.lang.Number r13 = (java.lang.Number) r13     // Catch:{ ItemFoundInScroll -> 0x019d }
            float r13 = r13.floatValue()     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 != 0) goto L_0x0137
            r13 = 0
            goto L_0x0138
        L_0x0137:
            r13 = r10
        L_0x0138:
            androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3$2 r26 = new androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3$2     // Catch:{ ItemFoundInScroll -> 0x019d }
            if (r0 == 0) goto L_0x013f
            r19 = r10
            goto L_0x0141
        L_0x013f:
            r19 = 0
        L_0x0141:
            int r12 = r8.$index     // Catch:{ ItemFoundInScroll -> 0x019d }
            androidx.compose.foundation.lazy.R7N8DF4OVS r11 = r8.$this_doSmoothScrollToItem     // Catch:{ ItemFoundInScroll -> 0x019d }
            int r10 = r8.$scrollOffset     // Catch:{ ItemFoundInScroll -> 0x019d }
            r27 = r14
            r14 = r26
            r17 = r2
            r18 = r3
            r20 = r7
            r21 = r5
            r22 = r12
            r23 = r11
            r24 = r10
            r25 = r4
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.L$0 = r2     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.L$1 = r3     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.L$2 = r4     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.L$3 = r5     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.F$0 = r6     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.F$1 = r7     // Catch:{ ItemFoundInScroll -> 0x019d }
            r8.I$0 = r0     // Catch:{ ItemFoundInScroll -> 0x019d }
            r10 = 1
            r8.label = r10     // Catch:{ ItemFoundInScroll -> 0x019d }
            r10 = 0
            r11 = 2
            r12 = r2
            r2 = r27
            r14 = r3
            r3 = r10
            r10 = r4
            r4 = r13
            r13 = r5
            r5 = r26
            r15 = r6
            r6 = r30
            r16 = r7
            r7 = r11
            java.lang.Object r1 = androidx.compose.animation.core.BsUTWEAMAI.BsUTWEAMAI(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ ItemFoundInScroll -> 0x019a }
            if (r1 != r9) goto L_0x0188
            return r9
        L_0x0188:
            r4 = r10
            r2 = r12
            r5 = r13
            r3 = r14
            r6 = r15
            r7 = r16
        L_0x018f:
            int r1 = r5.element     // Catch:{ ItemFoundInScroll -> 0x00db }
            r10 = 1
            int r1 = r1 + r10
            r5.element = r1     // Catch:{ ItemFoundInScroll -> 0x00db }
            r10 = 1
            r11 = 0
            r12 = 2
            goto L_0x00a4
        L_0x019a:
            r0 = move-exception
        L_0x019b:
            r6 = r12
            goto L_0x01aa
        L_0x019d:
            r0 = move-exception
            r12 = r2
            goto L_0x019b
        L_0x01a0:
            androidx.compose.foundation.lazy.ItemFoundInScroll r0 = new androidx.compose.foundation.lazy.ItemFoundInScroll     // Catch:{ ItemFoundInScroll -> 0x0042 }
            T r1 = r3.element     // Catch:{ ItemFoundInScroll -> 0x0042 }
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = (oOOO0O0O.Ooooo00.C0831BsUTWEAMAI) r1     // Catch:{ ItemFoundInScroll -> 0x0042 }
            r0.<init>(r4, r1)     // Catch:{ ItemFoundInScroll -> 0x0042 }
            throw r0     // Catch:{ ItemFoundInScroll -> 0x0042 }
        L_0x01aa:
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = r0.getPreviousAnimation()
            oOOO0O0O.Ooooo00.BsUTWEAMAI r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOOOo(r1)
            oOOO0O0O.Oooooo0.OooO0O0 r0 = r0.getItem()
            oOOO0O0O.Oooooo0.OooOO0O r0 = (oOOO0O0O.Oooooo0.C1029OooOO0O) r0
            int r0 = r0.R7N8DF4OVS()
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
            if (r4 != 0) goto L_0x01dc
            r4 = 1
            r13 = 1
            goto L_0x01de
        L_0x01dc:
            r4 = 1
            r13 = 0
        L_0x01de:
            r4 = r4 ^ r13
            androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3$4 r5 = new androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3$4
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
            if (r0 != r9) goto L_0x01fc
            return r9
        L_0x01fc:
            androidx.compose.foundation.lazy.R7N8DF4OVS r0 = r8.$this_doSmoothScrollToItem
            int r1 = r8.$index
            int r2 = r8.$scrollOffset
            r0.OooOOO0(r1, r2)
        L_0x0205:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListScrollingKt$doSmoothScrollToItem$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LazyListScrollingKt$doSmoothScrollToItem$3) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
