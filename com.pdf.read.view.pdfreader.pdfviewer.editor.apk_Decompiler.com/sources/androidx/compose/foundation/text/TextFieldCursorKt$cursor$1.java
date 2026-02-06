package androidx.compose.foundation.text;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.text.input.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo00.C0848OooOOOO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1115Oooo0oO;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o00O0O.C2061OooO0Oo;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class TextFieldCursorKt$cursor$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C1089OooO0Oo $cursorBrush;
    final /* synthetic */ C1377OooO0oO $offsetMapping;
    final /* synthetic */ OooO0o $state;
    final /* synthetic */ Wja3o2vx62 $value;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1", f = "TextFieldCursor.kt", l = {49}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(hISPj7KHQ7, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                HISPj7KHQ7 hISPj7KHQ7 = hISPj7KHQ7;
                Float f = new Float(0.0f);
                int i2 = C2061OooO0Oo.HISPj7KHQ7;
                C0848OooOOOO OooOOOO = oOOO0O0O.o00oo000.OooO0O0.OooOOOO(oOOO0O0O.o00oo000.OooO0O0.OooOOo0(TextFieldCursorKt$cursorAnimationSpec$1.INSTANCE));
                this.label = 1;
                if (HISPj7KHQ7.BsUTWEAMAI(hISPj7KHQ7, f, OooOOOO, (Float) null, (Function1) null, this, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldCursorKt$cursor$1(C1089OooO0Oo oooO0Oo, OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, C1377OooO0oO oooO0oO) {
        super(3);
        this.$cursorBrush = oooO0Oo;
        this.$state = oooO0o;
        this.$value = wja3o2vx62;
        this.$offsetMapping = oooO0oO;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0 oooO0O02;
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, 1634330012, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = SJowARcXwM.Wja3o2vx62(1.0f);
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        final HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) cWbN6pumKk;
        C1089OooO0Oo oooO0Oo = this.$cursorBrush;
        boolean z = !(oooO0Oo instanceof C1115Oooo0oO) || ((C1115Oooo0oO) oooO0Oo).Wja3o2vx62() != OooOO0O.Unspecified;
        if (!this.$state.DxDJysLV5r() || !OooOOO0.eyd3OXAZgV(this.$value.BsUTWEAMAI()) || !z) {
            oooO0O02 = OyIbF7L6XB.o0000OO0;
        } else {
            C3017OooOo.eyd3OXAZgV(this.$cursorBrush, this.$value.eyd3OXAZgV(), new OooOOO0(this.$value.BsUTWEAMAI()), new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), dxDJysLV5r);
            final C1377OooO0oO oooO0oO = this.$offsetMapping;
            final Wja3o2vx62 wja3o2vx62 = this.$value;
            final OooO0o oooO0o = this.$state;
            final C1089OooO0Oo oooO0Oo2 = this.$cursorBrush;
            oooO0O02 = androidx.compose.ui.draw.HISPj7KHQ7.eyd3OXAZgV(oooO0O0, new Function1<C1277BsUTWEAMAI, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((C1277BsUTWEAMAI) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
                    oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r;
                    oOOO0O0O.o0000o0O.OooOO0O cWbN6pumKk;
                    C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$drawWithContent");
                    C1200OooO0oO oooO0oO = (C1200OooO0oO) bsUTWEAMAI;
                    oooO0oO.DxDJysLV5r();
                    float Oooo = C6676OooO0o.Oooo(((Number) hISPj7KHQ7.OooO00o()).floatValue(), 0.0f, 1.0f);
                    if (Oooo != 0.0f) {
                        C1377OooO0oO oooO0oO2 = oooO0oO;
                        long BsUTWEAMAI = wja3o2vx62.BsUTWEAMAI();
                        int i = OooOOO0.HISPj7KHQ7;
                        int i2 = (int) (BsUTWEAMAI >> 32);
                        ((C1303OooOO0o) oooO0oO2).getClass();
                        OooO cWbN6pumKk2 = oooO0o.cWbN6pumKk();
                        if (cWbN6pumKk2 == null || (cWbN6pumKk = cWbN6pumKk2.cWbN6pumKk()) == null) {
                            dxDJysLV5r = new oOOO0O0O.o00000OO.DxDJysLV5r(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            dxDJysLV5r = cWbN6pumKk.DxDJysLV5r(i2);
                        }
                        float Oooo2 = oooO0oO.Oooo(C2061OooO0Oo.HISPj7KHQ7());
                        float f = Oooo2 / ((float) 2);
                        float Oooo0o = C6676OooO0o.Oooo0o(dxDJysLV5r.OyIbF7L6XB() + f, R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()) - f);
                        C1277BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
                        C1286SJowARcXwM.OooOo(bsUTWEAMAI2, oooO0Oo2, oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(Oooo0o, dxDJysLV5r.OooO0O0()), oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(Oooo0o, dxDJysLV5r.DxDJysLV5r()), Oooo2, Oooo, 432);
                    }
                }
            });
        }
        dxDJysLV5r.OooOo(false);
        return oooO0O02;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
