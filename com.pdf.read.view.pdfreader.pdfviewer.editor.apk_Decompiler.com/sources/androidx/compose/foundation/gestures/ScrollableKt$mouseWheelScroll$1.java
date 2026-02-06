package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0916OooO0oo;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.ScrollableKt$mouseWheelScroll$1", f = "Scrollable.kt", l = {271}, m = "invokeSuspend")
final class ScrollableKt$mouseWheelScroll$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0916OooO0oo $mouseWheelScrollConfig;
    final /* synthetic */ o00000O $scrollingLogicState;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.ScrollableKt$mouseWheelScroll$1$1", f = "Scrollable.kt", l = {273}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.ScrollableKt$mouseWheelScroll$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(oooO0oo, o00000o, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x004b A[EDGE_INSN: B:24:0x004b->B:15:0x004b ?: BREAK  , SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:9:0x002b A[RETURN] */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L_0x0019
                if (r1 != r2) goto L_0x0011
                java.lang.Object r1 = r12.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r13)
                goto L_0x002c
            L_0x0011:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L_0x0019:
                kotlin.Wja3o2vx62.Wja3o2vx62(r13)
                java.lang.Object r13 = r12.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r13 = (oOOO0O0O.o000OO.Wja3o2vx62) r13
                r1 = r13
            L_0x0021:
                r12.L$0 = r1
                r12.label = r2
                java.lang.Object r13 = androidx.compose.foundation.gestures.OooO0OO.HISPj7KHQ7(r1, r12)
                if (r13 != r0) goto L_0x002c
                return r0
            L_0x002c:
                oOOO0O0O.o000OO.OooO0O0 r13 = (oOOO0O0O.o000OO.OooO0O0) r13
                java.util.List r3 = r13.Wja3o2vx62()
                int r4 = r3.size()
                r5 = 0
                r6 = r5
            L_0x0038:
                if (r6 >= r4) goto L_0x004b
                java.lang.Object r7 = r3.get(r6)
                oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
                boolean r7 = r7.OooO0OO()
                r7 = r7 ^ r2
                if (r7 != 0) goto L_0x0048
                goto L_0x0021
            L_0x0048:
                int r6 = r6 + 1
                goto L_0x0038
            L_0x004b:
                oOOO0O0O.OooooO0.OooO0oo r3 = r3
                oOOO0O0O.o00oO0o.o00000O r4 = r4
                r6 = r1
                androidx.compose.ui.input.pointer.eyd3OXAZgV r6 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r6
                androidx.compose.ui.input.pointer.DxDJysLV5r r6 = r6.o0000OO0
                long unused = r6.boundsSize
                oOOO0O0O.OooooO0.HISPj7KHQ7 r3 = (oOOO0O0O.OooooO0.C0907HISPj7KHQ7) r3
                r3.getClass()
                java.lang.String r3 = "$this$calculateMouseWheelScroll"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
                java.util.List r3 = r13.Wja3o2vx62()
                long r6 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
                oOOO0O0O.o00000OO.eyd3OXAZgV r8 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                r8.<init>(r6)
                int r6 = r3.size()
                r7 = r5
            L_0x0073:
                if (r7 >= r6) goto L_0x0090
                java.lang.Object r9 = r3.get(r7)
                oOOO0O0O.o000OO.OooO0oO r9 = (oOOO0O0O.o000OO.C1415OooO0oO) r9
                long r10 = r8.OooO0OO()
                long r8 = r9.OyIbF7L6XB()
                long r8 = oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(r10, r8)
                oOOO0O0O.o00000OO.eyd3OXAZgV r10 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                r10.<init>(r8)
                int r7 = r7 + 1
                r8 = r10
                goto L_0x0073
            L_0x0090:
                long r6 = r8.OooO0OO()
                r3 = 64
                float r3 = (float) r3
                float r3 = r1.Oooo(r3)
                float r3 = -r3
                long r6 = oOOO0O0O.o00000OO.eyd3OXAZgV.OooO00o(r6, r3)
                java.lang.Object r3 = r4.getValue()
                androidx.compose.foundation.gestures.OooO0Oo r3 = (androidx.compose.foundation.gestures.C0292OooO0Oo) r3
                float r4 = r3.OooO0O0(r6)
                float r4 = r3.cWbN6pumKk(r4)
                oOOO0O0O.OooooO0.OooOO0O r3 = r3.DxDJysLV5r()
                float r3 = r3.Wja3o2vx62(r4)
                r4 = 0
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 != 0) goto L_0x00bd
                goto L_0x0021
            L_0x00bd:
                java.util.List r13 = r13.Wja3o2vx62()
                int r3 = r13.size()
            L_0x00c5:
                if (r5 >= r3) goto L_0x0021
                java.lang.Object r4 = r13.get(r5)
                oOOO0O0O.o000OO.OooO0oO r4 = (oOOO0O0O.o000OO.C1415OooO0oO) r4
                r4.HISPj7KHQ7()
                int r5 = r5 + 1
                goto L_0x00c5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableKt$mouseWheelScroll$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollableKt$mouseWheelScroll$1(C0916OooO0oo oooO0oo, o00000O o00000o, C9872eyd3OXAZgV<? super ScrollableKt$mouseWheelScroll$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$mouseWheelScrollConfig = oooO0oo;
        this.$scrollingLogicState = o00000o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ScrollableKt$mouseWheelScroll$1 scrollableKt$mouseWheelScroll$1 = new ScrollableKt$mouseWheelScroll$1(this.$mouseWheelScrollConfig, this.$scrollingLogicState, eyd3oxazgv);
        scrollableKt$mouseWheelScroll$1.L$0 = obj;
        return scrollableKt$mouseWheelScroll$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C0916OooO0oo oooO0oo = this.$mouseWheelScrollConfig;
            final o00000O o00000o = this.$scrollingLogicState;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) ((OooOOOO) this.L$0)).o00Oo0(r1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ScrollableKt$mouseWheelScroll$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
