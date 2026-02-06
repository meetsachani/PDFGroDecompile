package androidx.compose.runtime.saveable;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000OOo.C1441HISPj7KHQ7;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class BsUTWEAMAI implements C1441HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final C1439BsUTWEAMAI Saver;
    private C1444eyd3OXAZgV parentSaveableStateRegistry;
    /* access modifiers changed from: private */
    public final Map<Object, DxDJysLV5r> registryHolders = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final Map<Object, Map<String, List<Object>>> savedStates;

    static {
        SaveableStateHolderImpl$Companion$Saver$1 saveableStateHolderImpl$Companion$Saver$1 = SaveableStateHolderImpl$Companion$Saver$1.INSTANCE;
        SaveableStateHolderImpl$Companion$Saver$2 saveableStateHolderImpl$Companion$Saver$2 = SaveableStateHolderImpl$Companion$Saver$2.INSTANCE;
        int i = cWbN6pumKk.HISPj7KHQ7;
        Saver = new Wja3o2vx62(15, (Object) saveableStateHolderImpl$Companion$Saver$1, (Object) saveableStateHolderImpl$Companion$Saver$2);
    }

    public BsUTWEAMAI(Map map) {
        this.savedStates = map;
    }

    public static final LinkedHashMap BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        LinkedHashMap OooO0o = HISPj7KHQ7.OooO0o(bsUTWEAMAI.savedStates);
        for (DxDJysLV5r Wja3o2vx62 : bsUTWEAMAI.registryHolders.values()) {
            Wja3o2vx62.Wja3o2vx62(OooO0o);
        }
        if (OooO0o.isEmpty()) {
            return null;
        }
        return OooO0o;
    }

    public final void HISPj7KHQ7(Object obj, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1198538093);
        if ((i & 6) == 0) {
            i2 = (dxDJysLV5r.OooO(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= dxDJysLV5r.OooO(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= dxDJysLV5r.OooO(this) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0ooOoO(obj);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                C1444eyd3OXAZgV eyd3oxazgv = this.parentSaveableStateRegistry;
                if (eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62(obj) : true) {
                    OooooOo = new DxDJysLV5r(this, obj);
                    dxDJysLV5r.o000000(OooooOo);
                } else {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
            }
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) OooooOo;
            androidx.compose.runtime.BsUTWEAMAI.HISPj7KHQ7(R7N8DF4OVS.HISPj7KHQ7().eyd3OXAZgV(dxDJysLV5r2.HISPj7KHQ7()), function2, dxDJysLV5r, (i2 & 112) | 8);
            Unit unit = Unit.INSTANCE;
            boolean OooO = dxDJysLV5r.OooO(this) | dxDJysLV5r.OooO(obj) | dxDJysLV5r.OooO(dxDJysLV5r2);
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new SaveableStateHolderImpl$SaveableStateProvider$1$1$1(this, obj, dxDJysLV5r2);
                dxDJysLV5r.o000000(OooooOo2);
            }
            C3017OooOo.Wja3o2vx62(unit, (Function1) OooooOo2, dxDJysLV5r);
            dxDJysLV5r.OooOoo();
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new SaveableStateHolderImpl$SaveableStateProvider$2(this, obj, function2, i));
        }
    }

    public final C1444eyd3OXAZgV R7N8DF4OVS() {
        return this.parentSaveableStateRegistry;
    }

    public final void cWbN6pumKk(C1444eyd3OXAZgV eyd3oxazgv) {
        this.parentSaveableStateRegistry = eyd3oxazgv;
    }
}
