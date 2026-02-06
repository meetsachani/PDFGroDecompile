package oOOO0O0O.o00Ooo;

import androidx.compose.material.C0333OoooO00;
import androidx.compose.material.DxDJysLV5r;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00Ooo.Oooooo  reason: case insensitive filesystem */
public final class C2599Oooooo implements C8510cWbN6pumKk {
    public final /* synthetic */ float o0000OO;
    public final /* synthetic */ C0333OoooO00 o0000OO0;

    public C2599Oooooo(C0333OoooO00 ooooO00, float f) {
        this.o0000OO0 = ooooO00;
        this.o0000OO = f;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Map map = (Map) obj;
        C0333OoooO00 ooooO00 = this.o0000OO0;
        Float OooO0Oo = DxDJysLV5r.OooO0Oo(ooooO00.OooO0Oo(), map);
        C8255OooO0o0.OooOO0(OooO0Oo);
        float floatValue = OooO0Oo.floatValue();
        Object obj2 = map.get(new Float(DxDJysLV5r.OooO0OO(((Number) ooooO00.OooO0oo().getValue()).floatValue(), floatValue, map.keySet(), ooooO00.OooOO0O(), this.o0000OO, ooooO00.OooOO0o())));
        if (obj2 == null || !((Boolean) ooooO00.OooO0OO().invoke(obj2)).booleanValue()) {
            Object R7N8DF4OVS = ooooO00.R7N8DF4OVS(floatValue, ooooO00.OooO0O0(), eyd3oxazgv);
            return R7N8DF4OVS == CoroutineSingletons.COROUTINE_SUSPENDED ? R7N8DF4OVS : Unit.INSTANCE;
        }
        Object SJowARcXwM = ooooO00.cWbN6pumKk(obj2, ooooO00.animationSpec, eyd3oxazgv);
        return SJowARcXwM == CoroutineSingletons.COROUTINE_SUSPENDED ? SJowARcXwM : Unit.INSTANCE;
    }
}
