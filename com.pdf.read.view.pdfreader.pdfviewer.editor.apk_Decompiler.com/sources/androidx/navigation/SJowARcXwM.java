package androidx.navigation;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0791OooOo00;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOooo0o.C3486OooO;
import oOOO0O0O.oOooo0o.C3493OooO0oO;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3509OooOoO;
import oOOO0O0O.oOooo0o.C3510OooOoO0;
import oOOO0O0O.oOooo0o.C3511OooOoOO;
import oOOO0O0O.oOooo0o.C3516SJowARcXwM;

@C3510OooOoO0("navigation")
public class SJowARcXwM extends OooO00o {
    private final C3509OooOoO navigatorProvider;

    public SJowARcXwM(C3509OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(oooOoO, "navigatorProvider");
        this.navigatorProvider = oooOoO;
    }

    public final void BsUTWEAMAI(List list, C3499OooOOO0 oooOOO0) {
        cWbN6pumKk cwbn6pumkk;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) it2.next();
            cWbN6pumKk DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
            C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            C3486OooO oooO = (C3486OooO) DxDJysLV5r;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = eyd3oxazgv.eyd3OXAZgV();
            int OooOOo0 = oooO.OooOOo0();
            String OooOOo = oooO.OooOOo();
            if (OooOOo0 == 0 && OooOOo == null) {
                throw new IllegalStateException(("no start destination defined via app:startDestination for " + oooO.OooO00o()).toString());
            }
            if (OooOOo != null) {
                cwbn6pumkk = oooO.OooOOO0(OooOOo, false);
            } else {
                C0789OooOOoo OooOOOO = oooO.OooOOOO();
                OooOOOO.getClass();
                cwbn6pumkk = (cWbN6pumKk) C0791OooOo00.eyd3OXAZgV(OooOOOO, OooOOo0);
            }
            if (cwbn6pumkk != null) {
                if (OooOOo != null) {
                    if (!OooOOo.equals(cwbn6pumkk.OooO0o0())) {
                        C3493OooO0oO OooO0oo = cwbn6pumkk.OooO0oo(OooOOo);
                        Bundle eyd3OXAZgV = OooO0oo != null ? OooO0oo.eyd3OXAZgV() : null;
                        if (eyd3OXAZgV != null && !eyd3OXAZgV.isEmpty()) {
                            T bundle = new Bundle();
                            bundle.putAll(eyd3OXAZgV);
                            Bundle bundle2 = (Bundle) ref$ObjectRef.element;
                            if (bundle2 != null) {
                                bundle.putAll(bundle2);
                            }
                            ref$ObjectRef.element = bundle;
                        }
                    }
                    if (!cwbn6pumkk.SJowARcXwM().isEmpty()) {
                        ArrayList Oooo00o = C3607eyd3OXAZgV.Oooo00o(cwbn6pumkk.SJowARcXwM(), new NavGraphNavigator$navigate$missingRequiredArgs$1(ref$ObjectRef));
                        if (!Oooo00o.isEmpty()) {
                            throw new IllegalArgumentException(("Cannot navigate to startDestination " + cwbn6pumkk + ". Missing required arguments [" + Oooo00o + ']').toString());
                        }
                    } else {
                        continue;
                    }
                }
                OooO00o eyd3OXAZgV2 = this.navigatorProvider.eyd3OXAZgV(cwbn6pumkk.OooO0OO());
                C3511OooOoOO Wja3o2vx62 = Wja3o2vx62();
                Bundle R7N8DF4OVS = cwbn6pumkk.R7N8DF4OVS((Bundle) ref$ObjectRef.element);
                BsUTWEAMAI bsUTWEAMAI = ((DxDJysLV5r) Wja3o2vx62).HISPj7KHQ7;
                eyd3OXAZgV2.BsUTWEAMAI(C8368OooOo0o.Oooo0o0(C3516SJowARcXwM.HISPj7KHQ7(bsUTWEAMAI.OooOO0o(), cwbn6pumkk, R7N8DF4OVS, bsUTWEAMAI.OooOOOO(), bsUTWEAMAI.viewModel)), oooOOO0);
            } else {
                throw new IllegalArgumentException(OooOOO0.OooO00o("navigation destination ", oooO.OooOOOo(), " is not a direct child of this NavGraph"));
            }
        }
    }

    public final cWbN6pumKk HISPj7KHQ7() {
        return new C3486OooO(this);
    }
}
