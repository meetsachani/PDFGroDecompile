package androidx.activity.compose;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.R7N8DF4OVS;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.C0599OooOoO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class PredictiveBackHandlerKt$PredictiveBackHandler$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function2<C8507R7N8DF4OVS, C9872eyd3OXAZgV<Unit>, Object> $onBack;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PredictiveBackHandlerKt$PredictiveBackHandler$4(boolean z, Function2<C8507R7N8DF4OVS, ? super C9872eyd3OXAZgV<Unit>, ? extends Object> function2, int i, int i2) {
        super(2);
        this.$enabled = z;
        this.$onBack = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        boolean z = this.$enabled;
        Function2<C8507R7N8DF4OVS, C9872eyd3OXAZgV<Unit>, Object> function2 = this.$onBack;
        boolean z2 = true;
        int HISPj7KHQ7 = C3048Ooooo00.HISPj7KHQ7(this.$$changed | 1);
        int i3 = this.$$default;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-642000585);
        int i4 = i3 & 1;
        if (i4 != 0) {
            i2 = HISPj7KHQ7 | 6;
        } else if ((HISPj7KHQ7 & 6) == 0) {
            i2 = (dxDJysLV5r.OooO0oo(z) ? 4 : 2) | HISPj7KHQ7;
        } else {
            i2 = HISPj7KHQ7;
        }
        if ((i3 & 2) != 0) {
            i2 |= 48;
        } else if ((HISPj7KHQ7 & 48) == 0) {
            i2 |= dxDJysLV5r.OooO(function2) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !dxDJysLV5r.OoooO0()) {
            if (i4 != 0) {
                z = true;
            }
            C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(function2, dxDJysLV5r);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = C2371HISPj7KHQ7.DxDJysLV5r(C3017OooOo.SJowARcXwM(EmptyCoroutineContext.INSTANCE, dxDJysLV5r), dxDJysLV5r);
            }
            C8365OooOo0 eyd3OXAZgV = ((R7N8DF4OVS) OooooOo).eyd3OXAZgV();
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new oOOO0O0O.Oooo00O.DxDJysLV5r(z, eyd3OXAZgV, (Function2) OyIbF7L6XB.getValue());
                dxDJysLV5r.o000000(OooooOo2);
            }
            oOOO0O0O.Oooo00O.DxDJysLV5r dxDJysLV5r2 = (oOOO0O0O.Oooo00O.DxDJysLV5r) OooooOo2;
            boolean OooO0oO = dxDJysLV5r.OooO0oO((Function2) OyIbF7L6XB.getValue()) | dxDJysLV5r.OooO0oO(eyd3OXAZgV);
            Object OooooOo3 = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                dxDJysLV5r2.OooO0OO((Function2) OyIbF7L6XB.getValue());
                dxDJysLV5r2.OooO0o0(eyd3OXAZgV);
                dxDJysLV5r.o000000(Unit.INSTANCE);
            }
            Boolean valueOf = Boolean.valueOf(z);
            boolean OooO = dxDJysLV5r.OooO(dxDJysLV5r2);
            if ((i2 & 14) != 4) {
                z2 = false;
            }
            boolean z3 = z2 | OooO;
            Object OooooOo4 = dxDJysLV5r.OooooOo();
            if (z3 || OooooOo4 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo4 = new PredictiveBackHandlerKt$PredictiveBackHandler$2$1(dxDJysLV5r2, z, (C9872eyd3OXAZgV<? super PredictiveBackHandlerKt$PredictiveBackHandler$2$1>) null);
                dxDJysLV5r.o000000(OooooOo4);
            }
            C3017OooOo.BsUTWEAMAI(valueOf, (Function2) OooooOo4, dxDJysLV5r);
            C0599OooOoO HISPj7KHQ72 = DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r);
            if (HISPj7KHQ72 != null) {
                androidx.activity.DxDJysLV5r onBackPressedDispatcher = HISPj7KHQ72.getOnBackPressedDispatcher();
                LifecycleOwner lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                boolean OooO2 = dxDJysLV5r.OooO(onBackPressedDispatcher) | dxDJysLV5r.OooO(lifecycleOwner) | dxDJysLV5r.OooO(dxDJysLV5r2);
                Object OooooOo5 = dxDJysLV5r.OooooOo();
                if (OooO2 || OooooOo5 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo5 = new PredictiveBackHandlerKt$PredictiveBackHandler$3$1(onBackPressedDispatcher, lifecycleOwner, dxDJysLV5r2);
                    dxDJysLV5r.o000000(OooooOo5);
                }
                C3017OooOo.HISPj7KHQ7(lifecycleOwner, onBackPressedDispatcher, (Function1) OooooOo5, dxDJysLV5r);
            } else {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new PredictiveBackHandlerKt$PredictiveBackHandler$4(z, function2, HISPj7KHQ7, i3));
        }
    }
}
