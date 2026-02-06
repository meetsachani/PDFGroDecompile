package oOOO0O0O.oOooo0o;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooOOO  reason: case insensitive filesystem */
public final class C3498OooOOO {
    private final C3497OooOO0o builder = new C3497OooOO0o();
    private boolean inclusive;
    private boolean launchSingleTop;
    private int popUpToId = -1;
    private String popUpToRoute;
    private KClass<?> popUpToRouteClass;
    private Object popUpToRouteObject;
    private boolean restoreState;
    private boolean saveState;

    public final void BsUTWEAMAI() {
        this.restoreState = true;
    }

    public final void DxDJysLV5r() {
        this.launchSingleTop = true;
    }

    public final void HISPj7KHQ7(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "animBuilder");
        C3517Wja3o2vx62 wja3o2vx62 = new C3517Wja3o2vx62();
        function1.invoke(wja3o2vx62);
        C3497OooOO0o oooOO0o = this.builder;
        oooOO0o.Wja3o2vx62(wja3o2vx62.HISPj7KHQ7());
        oooOO0o.eyd3OXAZgV(wja3o2vx62.Wja3o2vx62());
        oooOO0o.BsUTWEAMAI(wja3o2vx62.eyd3OXAZgV());
        oooOO0o.R7N8DF4OVS(wja3o2vx62.DxDJysLV5r());
    }

    public final C3499OooOOO0 Wja3o2vx62() {
        C3497OooOO0o oooOO0o = this.builder;
        oooOO0o.DxDJysLV5r(this.launchSingleTop);
        oooOO0o.OooO0O0(this.restoreState);
        String str = this.popUpToRoute;
        if (str != null) {
            oooOO0o.OyIbF7L6XB(str, this.inclusive, this.saveState);
        } else {
            KClass<?> kClass = this.popUpToRouteClass;
            if (kClass != null) {
                oooOO0o.OooO00o(kClass, this.inclusive, this.saveState);
            } else {
                Object obj = this.popUpToRouteObject;
                if (obj != null) {
                    oooOO0o.SJowARcXwM(obj, this.inclusive, this.saveState);
                } else {
                    oooOO0o.cWbN6pumKk(this.popUpToId, this.inclusive, this.saveState);
                }
            }
        }
        return oooOO0o.HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [java.lang.Object, oOOO0O0O.oOooo0o.OooOoo0] */
    public final void eyd3OXAZgV(Function1 function1, int i) {
        C8255OooO0o0.OooOOO0(function1, "popUpToBuilder");
        this.popUpToId = i;
        this.inclusive = false;
        ? obj = new Object();
        function1.invoke(obj);
        this.inclusive = obj.HISPj7KHQ7();
        this.saveState = obj.Wja3o2vx62();
    }
}
