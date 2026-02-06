package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", l = {755}, m = "invokeSuspend")
final class DragGestureDetectorKt$awaitLongPressOrCancellation$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<C1415OooO0oO> $currentDown;
    final /* synthetic */ Ref$ObjectRef<C1415OooO0oO> $longPress;
    final /* synthetic */ OooOOOO $this_awaitLongPressOrCancellation;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2$1", f = "DragGestureDetector.kt", l = {758, 775}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(ref$ObjectRef, ref$ObjectRef2, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
        /* JADX WARNING: type inference failed for: r8v12, types: [oOOO0O0O.o000OO.Wja3o2vx62] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0060  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x007c  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00ba  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00c8  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00e9  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x0119  */
        /* JADX WARNING: Removed duplicated region for block: B:61:0x0070 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:63:0x00a6 A[EDGE_INSN: B:63:0x00a6->B:27:0x00a6 ?: BREAK  , SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x00d9 A[EDGE_INSN: B:66:0x00d9->B:37:0x00d9 ?: BREAK  , SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                r16 = this;
                r0 = r16
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 0
                r6 = 1
                if (r2 == 0) goto L_0x0035
                if (r2 == r6) goto L_0x0029
                if (r2 != r3) goto L_0x0021
                int r2 = r0.I$0
                java.lang.Object r7 = r0.L$1
                oOOO0O0O.o000OO.OooO0O0 r7 = (oOOO0O0O.o000OO.OooO0O0) r7
                java.lang.Object r8 = r0.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r8 = (oOOO0O0O.o000OO.Wja3o2vx62) r8
                kotlin.Wja3o2vx62.Wja3o2vx62(r17)
                r4 = r17
                r5 = r8
                goto L_0x00bb
            L_0x0021:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0029:
                int r2 = r0.I$0
                java.lang.Object r7 = r0.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r7 = (oOOO0O0O.o000OO.Wja3o2vx62) r7
                kotlin.Wja3o2vx62.Wja3o2vx62(r17)
                r8 = r17
                goto L_0x0053
            L_0x0035:
                kotlin.Wja3o2vx62.Wja3o2vx62(r17)
                java.lang.Object r2 = r0.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r2 = (oOOO0O0O.o000OO.Wja3o2vx62) r2
                r7 = r2
                r2 = 0
            L_0x003e:
                if (r2 != 0) goto L_0x0149
                androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                r0.L$0 = r7
                r0.L$1 = r4
                r0.I$0 = r2
                r0.label = r6
                androidx.compose.ui.input.pointer.eyd3OXAZgV r7 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r7
                java.lang.Object r8 = r7.Wja3o2vx62(r8, r0)
                if (r8 != r1) goto L_0x0053
                return r1
            L_0x0053:
                oOOO0O0O.o000OO.OooO0O0 r8 = (oOOO0O0O.o000OO.OooO0O0) r8
                java.util.List r9 = r8.Wja3o2vx62()
                int r10 = r9.size()
                r11 = 0
            L_0x005e:
                if (r11 >= r10) goto L_0x0070
                java.lang.Object r12 = r9.get(r11)
                oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
                boolean r12 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r12)
                if (r12 != 0) goto L_0x006d
                goto L_0x0071
            L_0x006d:
                int r11 = r11 + 1
                goto L_0x005e
            L_0x0070:
                r2 = r6
            L_0x0071:
                java.util.List r9 = r8.Wja3o2vx62()
                int r10 = r9.size()
                r11 = 0
            L_0x007a:
                if (r11 >= r10) goto L_0x00a6
                java.lang.Object r12 = r9.get(r11)
                oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
                boolean r13 = r12.OooO0OO()
                if (r13 != 0) goto L_0x00a5
                r13 = r7
                androidx.compose.ui.input.pointer.eyd3OXAZgV r13 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r13
                androidx.compose.ui.input.pointer.DxDJysLV5r r13 = r13.o0000OO0
                long r13 = r13.boundsSize
                r15 = r7
                androidx.compose.ui.input.pointer.eyd3OXAZgV r15 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r15
                androidx.compose.ui.input.pointer.DxDJysLV5r r15 = r15.o0000OO0
                long r4 = r15.o00ooo()
                boolean r4 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00O(r12, r13, r4)
                if (r4 == 0) goto L_0x00a1
                goto L_0x00a5
            L_0x00a1:
                int r11 = r11 + 1
                r4 = 0
                goto L_0x007a
            L_0x00a5:
                r2 = r6
            L_0x00a6:
                androidx.compose.ui.input.pointer.PointerEventPass r4 = androidx.compose.ui.input.pointer.PointerEventPass.Final
                r0.L$0 = r7
                r0.L$1 = r8
                r0.I$0 = r2
                r0.label = r3
                r5 = r7
                androidx.compose.ui.input.pointer.eyd3OXAZgV r5 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r5
                java.lang.Object r4 = r5.Wja3o2vx62(r4, r0)
                if (r4 != r1) goto L_0x00ba
                return r1
            L_0x00ba:
                r7 = r8
            L_0x00bb:
                oOOO0O0O.o000OO.OooO0O0 r4 = (oOOO0O0O.o000OO.OooO0O0) r4
                java.util.List r4 = r4.Wja3o2vx62()
                int r8 = r4.size()
                r9 = 0
            L_0x00c6:
                if (r9 >= r8) goto L_0x00d9
                java.lang.Object r10 = r4.get(r9)
                oOOO0O0O.o000OO.OooO0oO r10 = (oOOO0O0O.o000OO.C1415OooO0oO) r10
                boolean r10 = r10.OooO0OO()
                if (r10 == 0) goto L_0x00d6
                r2 = r6
                goto L_0x00d9
            L_0x00d6:
                int r9 = r9 + 1
                goto L_0x00c6
            L_0x00d9:
                kotlin.jvm.internal.Ref$ObjectRef<oOOO0O0O.o000OO.OooO0oO> r4 = r3
                T r4 = r4.element
                oOOO0O0O.o000OO.OooO0oO r4 = (oOOO0O0O.o000OO.C1415OooO0oO) r4
                long r8 = r4.DxDJysLV5r()
                boolean r4 = androidx.compose.foundation.gestures.BsUTWEAMAI.OooO00o(r7, r8)
                if (r4 != 0) goto L_0x0119
                kotlin.jvm.internal.Ref$ObjectRef<oOOO0O0O.o000OO.OooO0oO> r4 = r4
                java.util.List r7 = r7.Wja3o2vx62()
                kotlin.jvm.internal.Ref$ObjectRef<oOOO0O0O.o000OO.OooO0oO> r8 = r3
                int r9 = r7.size()
                r10 = 0
            L_0x00f6:
                if (r10 >= r9) goto L_0x0115
                java.lang.Object r11 = r7.get(r10)
                r12 = r11
                oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
                long r12 = r12.DxDJysLV5r()
                T r14 = r8.element
                oOOO0O0O.o000OO.OooO0oO r14 = (oOOO0O0O.o000OO.C1415OooO0oO) r14
                long r14 = r14.DxDJysLV5r()
                boolean r12 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r12, r14)
                if (r12 == 0) goto L_0x0112
                goto L_0x0116
            L_0x0112:
                int r10 = r10 + 1
                goto L_0x00f6
            L_0x0115:
                r11 = 0
            L_0x0116:
                r4.element = r11
                goto L_0x0142
            L_0x0119:
                java.util.List r4 = r7.Wja3o2vx62()
                int r7 = r4.size()
                r8 = 0
            L_0x0122:
                if (r8 >= r7) goto L_0x0135
                java.lang.Object r9 = r4.get(r8)
                r10 = r9
                oOOO0O0O.o000OO.OooO0oO r10 = (oOOO0O0O.o000OO.C1415OooO0oO) r10
                boolean r10 = r10.R7N8DF4OVS()
                if (r10 == 0) goto L_0x0132
                goto L_0x0136
            L_0x0132:
                int r8 = r8 + 1
                goto L_0x0122
            L_0x0135:
                r9 = 0
            L_0x0136:
                oOOO0O0O.o000OO.OooO0oO r9 = (oOOO0O0O.o000OO.C1415OooO0oO) r9
                if (r9 == 0) goto L_0x0146
                kotlin.jvm.internal.Ref$ObjectRef<oOOO0O0O.o000OO.OooO0oO> r4 = r3
                r4.element = r9
                kotlin.jvm.internal.Ref$ObjectRef<oOOO0O0O.o000OO.OooO0oO> r4 = r4
                r4.element = r9
            L_0x0142:
                r7 = r5
            L_0x0143:
                r4 = 0
                goto L_0x003e
            L_0x0146:
                r7 = r5
                r2 = r6
                goto L_0x0143
            L_0x0149:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$awaitLongPressOrCancellation$2(OooOOOO oooOOOO, Ref$ObjectRef<C1415OooO0oO> ref$ObjectRef, Ref$ObjectRef<C1415OooO0oO> ref$ObjectRef2, C9872eyd3OXAZgV<? super DragGestureDetectorKt$awaitLongPressOrCancellation$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_awaitLongPressOrCancellation = oooOOOO;
        this.$currentDown = ref$ObjectRef;
        this.$longPress = ref$ObjectRef2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DragGestureDetectorKt$awaitLongPressOrCancellation$2(this.$this_awaitLongPressOrCancellation, this.$currentDown, this.$longPress, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooOOOO oooOOOO = this.$this_awaitLongPressOrCancellation;
            final Ref$ObjectRef<C1415OooO0oO> ref$ObjectRef = this.$currentDown;
            final Ref$ObjectRef<C1415OooO0oO> ref$ObjectRef2 = this.$longPress;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) oooOOOO).o00Oo0(r1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DragGestureDetectorKt$awaitLongPressOrCancellation$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
