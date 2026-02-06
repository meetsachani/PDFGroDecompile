package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.input.pointer.BsUTWEAMAI;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2570OooOoo0;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class SurfaceKt$Surface$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ float $absoluteElevation;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ long $color;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ float $elevation;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C1113Oooo0o $shape;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.SurfaceKt$Surface$1$2", f = "Surface.kt", l = {}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.SurfaceKt$Surface$1$2  reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass2(eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass2) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SurfaceKt$Surface$1(OooO0O0 oooO0O0, C1113Oooo0o oooo0o, long j, float f, int i, C0886BsUTWEAMAI bsUTWEAMAI, float f2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$shape = oooo0o;
        this.$color = j;
        this.$absoluteElevation = f;
        this.$$dirty = i;
        this.$border = bsUTWEAMAI;
        this.$elevation = f2;
        this.$content = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        OooO0O0 eyd3OXAZgV = BsUTWEAMAI.eyd3OXAZgV(eyd3OXAZgV.Wja3o2vx62(DxDJysLV5r.OooO0o0(this.$modifier, this.$shape, DxDJysLV5r.OooO0o(this.$color, (C2570OooOoo0) dxDJysLV5r2.OooOOOO(C0310OooOOo0.Wja3o2vx62()), this.$absoluteElevation, dxDJysLV5r2, (this.$$dirty >> 6) & 14), this.$border, this.$elevation), false, AnonymousClass1.INSTANCE), Unit.INSTANCE, new AnonymousClass2((C9872eyd3OXAZgV<? super AnonymousClass2>) null));
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        int i2 = this.$$dirty;
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r2, 733328855, true, dxDJysLV5r2, -1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(eyd3OXAZgV);
        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r2.o0OOO0o();
            if (dxDJysLV5r2.Oooo()) {
                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r2.o00000();
            }
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, OooOOOO, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
            dxDJysLV5r2.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-2137368960);
            dxDJysLV5r2.o0ooOO0(1539610176);
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i2 >> 18) & 14, function2, dxDJysLV5r2, false, false);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, true, false, false);
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }
}
