package oOOO0O0O.o0000Oo0;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000OOo.C1440DxDJysLV5r;
import oOOO0O0O.o000OOo.C1443Wja3o2vx62;
import oOOO0O0O.o000OOo.C1444eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.Oooo00o  reason: case insensitive filesystem */
public final class C1241Oooo00o implements C1444eyd3OXAZgV {
    private final /* synthetic */ C1444eyd3OXAZgV $$delegate_0;
    private final Function0<Unit> onDispose;

    public C1241Oooo00o(C1440DxDJysLV5r dxDJysLV5r, Function0 function0) {
        this.onDispose = function0;
        this.$$delegate_0 = dxDJysLV5r;
    }

    public final void BsUTWEAMAI() {
        this.onDispose.invoke();
    }

    public final Object DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        return this.$$delegate_0.DxDJysLV5r(str);
    }

    public final C1443Wja3o2vx62 HISPj7KHQ7(String str, Function0 function0) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(function0, "valueProvider");
        return this.$$delegate_0.HISPj7KHQ7(str, function0);
    }

    public final boolean Wja3o2vx62(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "value");
        return this.$$delegate_0.Wja3o2vx62(obj);
    }

    public final Map eyd3OXAZgV() {
        return this.$$delegate_0.eyd3OXAZgV();
    }
}
