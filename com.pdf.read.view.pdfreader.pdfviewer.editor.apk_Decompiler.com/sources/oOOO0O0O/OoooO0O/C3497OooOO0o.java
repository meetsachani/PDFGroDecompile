package oOOO0O0O.oOooo0o;

import androidx.navigation.serialization.eyd3OXAZgV;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.oOooo0o.OooOO0o  reason: case insensitive filesystem */
public final class C3497OooOO0o {
    private int enterAnim = -1;
    private int exitAnim = -1;
    private int popEnterAnim = -1;
    private int popExitAnim = -1;
    private int popUpToId = -1;
    private boolean popUpToInclusive;
    private String popUpToRoute;
    private KClass<?> popUpToRouteClass;
    private Object popUpToRouteObject;
    private boolean popUpToSaveState;
    private boolean restoreState;
    private boolean singleTop;

    public final void BsUTWEAMAI(int i) {
        this.popEnterAnim = i;
    }

    public final void DxDJysLV5r(boolean z) {
        this.singleTop = z;
    }

    public final C3499OooOOO0 HISPj7KHQ7() {
        String str = this.popUpToRoute;
        if (str != null) {
            return new C3499OooOOO0(this.singleTop, this.restoreState, str, this.popUpToInclusive, this.popUpToSaveState, this.enterAnim, this.exitAnim, this.popEnterAnim, this.popExitAnim);
        }
        KClass<?> kClass = this.popUpToRouteClass;
        if (kClass != null) {
            return new C3499OooOOO0(this.singleTop, this.restoreState, (KClass) kClass, this.popUpToInclusive, this.popUpToSaveState, this.enterAnim, this.exitAnim, this.popEnterAnim, this.popExitAnim);
        }
        Object obj = this.popUpToRouteObject;
        if (obj != null) {
            boolean z = this.singleTop;
            boolean z2 = this.restoreState;
            C8255OooO0o0.OooOO0(obj);
            return new C3499OooOOO0(z, z2, obj, this.popUpToInclusive, this.popUpToSaveState, this.enterAnim, this.exitAnim, this.popEnterAnim, this.popExitAnim);
        }
        return new C3499OooOOO0(this.singleTop, this.restoreState, this.popUpToId, this.popUpToInclusive, this.popUpToSaveState, this.enterAnim, this.exitAnim, this.popEnterAnim, this.popExitAnim);
    }

    public final void OooO00o(KClass kClass, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(kClass, "klass");
        this.popUpToRouteClass = kClass;
        this.popUpToId = -1;
        this.popUpToInclusive = z;
        this.popUpToSaveState = z2;
    }

    public final void OooO0O0(boolean z) {
        this.restoreState = z;
    }

    public final void OyIbF7L6XB(String str, boolean z, boolean z2) {
        this.popUpToRoute = str;
        this.popUpToId = -1;
        this.popUpToInclusive = z;
        this.popUpToSaveState = z2;
    }

    public final void R7N8DF4OVS(int i) {
        this.popExitAnim = i;
    }

    public final void SJowARcXwM(Object obj, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(obj, "route");
        this.popUpToRouteObject = obj;
        cWbN6pumKk(eyd3OXAZgV.HISPj7KHQ7(C8368OooOo0o.OoooOoO(C8256OooO0oO.Wja3o2vx62(obj.getClass()))), z, z2);
    }

    public final void Wja3o2vx62(int i) {
        this.enterAnim = i;
    }

    public final void cWbN6pumKk(int i, boolean z, boolean z2) {
        this.popUpToId = i;
        this.popUpToRoute = null;
        this.popUpToInclusive = z;
        this.popUpToSaveState = z2;
    }

    public final void eyd3OXAZgV(int i) {
        this.exitAnim = i;
    }
}
