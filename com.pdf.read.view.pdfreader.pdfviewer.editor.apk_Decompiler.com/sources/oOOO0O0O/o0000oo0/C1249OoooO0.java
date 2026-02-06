package oOOO0O0O.o0000Oo0;

import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000000o.OooO0OO;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o0000Oo0.OoooO0  reason: case insensitive filesystem */
public final class C1249OoooO0 implements C9868R7N8DF4OVS {
    public static final /* synthetic */ int o0000OO0 = 0;
    private final C3036Oooo0oO scaleFactor$delegate = BsUTWEAMAI.cWbN6pumKk(Float.valueOf(1.0f), C3031Oooo00o.o0000Oo);

    public final float HISPj7KHQ7() {
        return ((Number) this.scaleFactor$delegate.getValue()).floatValue();
    }

    public final void eyd3OXAZgV(float f) {
        this.scaleFactor$delegate.setValue(Float.valueOf(f));
    }

    public final Object fold(Object obj, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "operation");
        return function2.invoke(obj, this);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public C9871cWbN6pumKk getKey() {
        return OooO0OO.o0000OO0;
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        return DxDJysLV5r.OooOo00(this, sJowARcXwM);
    }
}
