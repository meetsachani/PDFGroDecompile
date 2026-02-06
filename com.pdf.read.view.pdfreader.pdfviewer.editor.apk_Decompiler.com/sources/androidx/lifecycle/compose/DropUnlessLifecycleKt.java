package androidx.lifecycle.compose;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class DropUnlessLifecycleKt {
    public static final Function0<Unit> dropUnlessResumed(LifecycleOwner lifecycleOwner, Function0<Unit> function0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1331131589);
        if ((i2 & 1) != 0) {
            lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        int i3 = i << 3;
        Function0<Unit> dropUnlessStateIsAtLeast = dropUnlessStateIsAtLeast(Lifecycle.State.RESUMED, lifecycleOwner2, function0, dxDJysLV5r, (i3 & 112) | 6 | (i3 & 896), 0);
        dxDJysLV5r.OooOo(false);
        return dropUnlessStateIsAtLeast;
    }

    public static final Function0<Unit> dropUnlessStarted(LifecycleOwner lifecycleOwner, Function0<Unit> function0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1207869935);
        if ((i2 & 1) != 0) {
            lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        int i3 = i << 3;
        Function0<Unit> dropUnlessStateIsAtLeast = dropUnlessStateIsAtLeast(Lifecycle.State.STARTED, lifecycleOwner2, function0, dxDJysLV5r, (i3 & 112) | 6 | (i3 & 896), 0);
        dxDJysLV5r.OooOo(false);
        return dropUnlessStateIsAtLeast;
    }

    private static final Function0<Unit> dropUnlessStateIsAtLeast(Lifecycle.State state, LifecycleOwner lifecycleOwner, Function0<Unit> function0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-2057956404);
        if ((i2 & 2) != 0) {
            lifecycleOwner = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        }
        if (state != Lifecycle.State.DESTROYED) {
            dxDJysLV5r.o0ooOO0(565432844);
            boolean z = true;
            boolean OooO = dxDJysLV5r.OooO(lifecycleOwner) | ((((i & 14) ^ 6) > 4 && dxDJysLV5r.OooO0oO(state)) || (i & 6) == 4);
            if ((((i & 896) ^ 384) <= 256 || !dxDJysLV5r.OooO0oO(function0)) && (i & 384) != 256) {
                z = false;
            }
            boolean z2 = OooO | z;
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (z2 || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new DropUnlessLifecycleKt$dropUnlessStateIsAtLeast$2$1(lifecycleOwner, state, function0);
                dxDJysLV5r.o000000(OooooOo);
            }
            Function0<Unit> function02 = (Function0) OooooOo;
            dxDJysLV5r.OooOo(false);
            dxDJysLV5r.OooOo(false);
            return function02;
        }
        throw new IllegalArgumentException("Target state is not allowed to be `Lifecycle.State.DESTROYED` because Compose disposes of the composition before `Lifecycle.Event.ON_DESTROY` observers are invoked.".toString());
    }
}
