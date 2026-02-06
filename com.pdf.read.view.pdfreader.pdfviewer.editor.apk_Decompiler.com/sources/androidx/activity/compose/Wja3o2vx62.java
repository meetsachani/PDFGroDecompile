package androidx.activity.compose;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Oooo000.C0592OooOOOo;
import oOOO0O0O.Oooo000.C0599OooOoO;
import oOOO0O0O.Oooo000.OooOOOO;
import oOOO0O0O.Oooo00O.C0604Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    public static final void HISPj7KHQ7(boolean z, Function0 function0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (dxDJysLV5r.OooO0oo(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= dxDJysLV5r.OooO(function0) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !dxDJysLV5r.OoooO0()) {
            boolean z2 = true;
            if (i4 != 0) {
                z = true;
            }
            C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(function0, dxDJysLV5r);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new C0604Wja3o2vx62(OyIbF7L6XB, z);
                dxDJysLV5r.o000000(OooooOo);
            }
            C0604Wja3o2vx62 wja3o2vx62 = (C0604Wja3o2vx62) OooooOo;
            if ((i3 & 14) != 4) {
                z2 = false;
            }
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (z2 || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new BackHandlerKt$BackHandler$1$1(wja3o2vx62, z);
                dxDJysLV5r.o000000(OooooOo2);
            }
            dxDJysLV5r.OooooO0((Function0) OooooOo2);
            C0599OooOoO HISPj7KHQ7 = DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r);
            if (HISPj7KHQ7 != null) {
                androidx.activity.DxDJysLV5r onBackPressedDispatcher = HISPj7KHQ7.getOnBackPressedDispatcher();
                LifecycleOwner lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                boolean OooO = dxDJysLV5r.OooO(onBackPressedDispatcher) | dxDJysLV5r.OooO(lifecycleOwner);
                Object OooooOo3 = dxDJysLV5r.OooooOo();
                if (OooO || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo3 = new BackHandlerKt$BackHandler$2$1(onBackPressedDispatcher, lifecycleOwner, wja3o2vx62);
                    dxDJysLV5r.o000000(OooooOo3);
                }
                C3017OooOo.HISPj7KHQ7(lifecycleOwner, onBackPressedDispatcher, (Function1) OooooOo3, dxDJysLV5r);
            } else {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new BackHandlerKt$BackHandler$3(z, function0, i, i2));
        }
    }

    public static final void Wja3o2vx62(Function1 function1, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OooOOOO fullyDrawnReporter;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(945311272);
        if ((i & 6) == 0) {
            i2 = (dxDJysLV5r.OooO(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !dxDJysLV5r.OoooO0()) {
            C0592OooOOOo HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7(dxDJysLV5r);
            if (HISPj7KHQ7 == null || (fullyDrawnReporter = HISPj7KHQ7.getFullyDrawnReporter()) == null) {
                C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
                if (OooOoo0 != null) {
                    OooOoo0.OooOoO0(new ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1(function1, i));
                    return;
                }
                return;
            }
            boolean OooO = dxDJysLV5r.OooO(fullyDrawnReporter) | dxDJysLV5r.OooO(function1);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new ReportDrawnKt$ReportDrawnAfter$1$1(fullyDrawnReporter, function1, (C9872eyd3OXAZgV<? super ReportDrawnKt$ReportDrawnAfter$1$1>) null);
                dxDJysLV5r.o000000(OooooOo);
            }
            C3017OooOo.DxDJysLV5r(function1, fullyDrawnReporter, (Function2) OooooOo, dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo02 = dxDJysLV5r.OooOoo0();
        if (OooOoo02 != null) {
            OooOoo02.OooOoO0(new ReportDrawnKt$ReportDrawnAfter$2(function1, i));
        }
    }

    public static final void eyd3OXAZgV(Function0 function0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OooOOOO fullyDrawnReporter;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-2047119994);
        if ((i & 6) == 0) {
            i2 = (dxDJysLV5r.OooO(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !dxDJysLV5r.OoooO0()) {
            C0592OooOOOo HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7(dxDJysLV5r);
            if (HISPj7KHQ7 == null || (fullyDrawnReporter = HISPj7KHQ7.getFullyDrawnReporter()) == null) {
                C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
                if (OooOoo0 != null) {
                    OooOoo0.OooOoO0(new ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1(function0, i));
                    return;
                }
                return;
            }
            boolean OooO = ((i2 & 14) == 4) | dxDJysLV5r.OooO(fullyDrawnReporter);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new ReportDrawnKt$ReportDrawnWhen$1$1(fullyDrawnReporter, function0);
                dxDJysLV5r.o000000(OooooOo);
            }
            C3017OooOo.HISPj7KHQ7(fullyDrawnReporter, function0, (Function1) OooooOo, dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo02 = dxDJysLV5r.OooOoo0();
        if (OooOoo02 != null) {
            OooOoo02.OooOoO0(new ReportDrawnKt$ReportDrawnWhen$2(function0, i));
        }
    }
}
