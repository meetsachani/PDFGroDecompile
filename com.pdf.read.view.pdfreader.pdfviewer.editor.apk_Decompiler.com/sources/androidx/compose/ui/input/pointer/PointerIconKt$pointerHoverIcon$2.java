package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o000OO.C1413OooO0Oo;
import oOOO0O0O.o000OO.C1414OooO0o0;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class PointerIconKt$pointerHoverIcon$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C1413OooO0Oo $icon;
    final /* synthetic */ boolean $overrideDescendants;

    @C8241eyd3OXAZgV(c = "androidx.compose.ui.input.pointer.PointerIconKt$pointerHoverIcon$2$1", f = "PointerIcon.kt", l = {74}, m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.input.pointer.PointerIconKt$pointerHoverIcon$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(z, oooO0o0, oooO0Oo2, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                final boolean z = z;
                final C1414OooO0o0 oooO0o0 = oooO0o0;
                final C1413OooO0Oo oooO0Oo = oooO0Oo2;
                AnonymousClass1 r1 = new Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object>((C9872eyd3OXAZgV<? super AnonymousClass1>) null) {
                    private /* synthetic */ Object L$0;
                    int label;

                    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
                        AnonymousClass1 r0 = 

                        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                        public PointerIconKt$pointerHoverIcon$2(C1413OooO0Oo oooO0Oo, boolean z) {
                            super(3);
                            this.$icon = oooO0Oo;
                            this.$overrideDescendants = z;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                        }

                        public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
                            OooO0O0 oooO0O02;
                            C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
                            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                            dxDJysLV5r.o0ooOO0(811087536);
                            final C1414OooO0o0 oooO0o0 = (C1414OooO0o0) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0O0());
                            if (oooO0o0 == null) {
                                oooO0O02 = OyIbF7L6XB.o0000OO0;
                            } else {
                                C1413OooO0Oo oooO0Oo = this.$icon;
                                Boolean valueOf = Boolean.valueOf(this.$overrideDescendants);
                                final boolean z = this.$overrideDescendants;
                                final C1413OooO0Oo oooO0Oo2 = this.$icon;
                                oooO0O02 = BsUTWEAMAI.Wja3o2vx62(oooO0O0, oooO0Oo, valueOf, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null));
                            }
                            dxDJysLV5r.OooOo(false);
                            return oooO0O02;
                        }
                    }
