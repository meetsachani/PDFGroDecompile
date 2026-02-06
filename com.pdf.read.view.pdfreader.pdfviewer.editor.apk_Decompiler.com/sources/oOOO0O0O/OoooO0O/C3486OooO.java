package oOOO0O0O.oOooo0o;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.OooO00o;
import androidx.navigation.cWbN6pumKk;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0791OooOo00;
import oOOO0O0O.OoooOo0.C0792OooOo0O;
import oOOO0O0O.o00OOOo0.C2324HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8308HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.oOooo0o.OooO  reason: case insensitive filesystem */
public final class C3486OooO extends cWbN6pumKk implements Iterable, C8271HISPj7KHQ7 {
    public static final /* synthetic */ int o0000OO = 0;
    private final C0789OooOOoo nodes = new C0789OooOOoo(0);
    private int startDestId;
    private String startDestIdName;
    private String startDestinationRoute;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C3486OooO(OooO00o oooO00o) {
        super(oooO00o);
        C8255OooO0o0.OooOOO0(oooO00o, "navGraphNavigator");
    }

    public final void OooO(Context context, AttributeSet attributeSet) {
        String str;
        C8255OooO0o0.OooOOO0(context, "context");
        super.OooO(context, attributeSet);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, C2324HISPj7KHQ7.DxDJysLV5r);
        C8255OooO0o0.OooOO0o(obtainAttributes, "context.resources.obtain…leable.NavGraphNavigator)");
        int resourceId = obtainAttributes.getResourceId(0, 0);
        if (resourceId != OooO0O0()) {
            if (this.startDestinationRoute != null) {
                this.startDestId = 0;
                this.startDestinationRoute = null;
            }
            this.startDestId = resourceId;
            this.startDestIdName = null;
            if (resourceId <= 16777215) {
                str = String.valueOf(resourceId);
            } else {
                try {
                    str = context.getResources().getResourceName(resourceId);
                } catch (Resources.NotFoundException unused) {
                    str = String.valueOf(resourceId);
                }
                C8255OooO0o0.OooOO0o(str, "try {\n                  …tring()\n                }");
            }
            this.startDestIdName = str;
            Unit unit = Unit.INSTANCE;
            obtainAttributes.recycle();
            return;
        }
        throw new IllegalArgumentException(("Start destination " + resourceId + " cannot use the same id as the graph " + this).toString());
    }

    public final String OooO00o() {
        return OooO0O0() != 0 ? super.OooO00o() : "the root navigation";
    }

    public final C3493OooO0oO OooO0oO(C3491OooO0o oooO0o) {
        return OooOo00(oooO0o, false, this);
    }

    public final void OooOO0o(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "node");
        int OooO0O0 = cwbn6pumkk.OooO0O0();
        String OooO0o0 = cwbn6pumkk.OooO0o0();
        if (OooO0O0 == 0 && OooO0o0 == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
        } else if (OooO0o0() != null && !(!C8255OooO0o0.OooO0o(OooO0o0, OooO0o0()))) {
            throw new IllegalArgumentException(("Destination " + cwbn6pumkk + " cannot have the same route as graph " + this).toString());
        } else if (OooO0O0 != OooO0O0()) {
            C0789OooOOoo oooOOoo = this.nodes;
            oooOOoo.getClass();
            cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) C0791OooOo00.eyd3OXAZgV(oooOOoo, OooO0O0);
            if (cwbn6pumkk2 != cwbn6pumkk) {
                if (cwbn6pumkk.OooO0Oo() == null) {
                    if (cwbn6pumkk2 != null) {
                        cwbn6pumkk2.OooOO0O((C3486OooO) null);
                    }
                    cwbn6pumkk.OooOO0O(this);
                    this.nodes.BsUTWEAMAI(cwbn6pumkk.OooO0O0(), cwbn6pumkk);
                    return;
                }
                throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
            }
        } else {
            throw new IllegalArgumentException(("Destination " + cwbn6pumkk + " cannot have the same id as graph " + this).toString());
        }
    }

    public final cWbN6pumKk OooOOO(int i, cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2, boolean z) {
        cWbN6pumKk cwbn6pumkk3;
        C0789OooOOoo oooOOoo = this.nodes;
        oooOOoo.getClass();
        cWbN6pumKk cwbn6pumkk4 = (cWbN6pumKk) C0791OooOo00.eyd3OXAZgV(oooOOoo, i);
        if (cwbn6pumkk2 != null) {
            if (C8255OooO0o0.OooO0o(cwbn6pumkk4, cwbn6pumkk2) && C8255OooO0o0.OooO0o(cwbn6pumkk4.OooO0Oo(), cwbn6pumkk2.OooO0Oo())) {
                return cwbn6pumkk4;
            }
            cwbn6pumkk4 = null;
        } else if (cwbn6pumkk4 != null) {
            return cwbn6pumkk4;
        }
        if (z) {
            C0789OooOOoo oooOOoo2 = this.nodes;
            C8255OooO0o0.OooOOO0(oooOOoo2, "<this>");
            Iterator it2 = ((C8308HISPj7KHQ7) C8313OooO0Oo.Wja3o2vx62(new C0792OooOo0O(oooOOoo2))).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    cwbn6pumkk4 = null;
                    break;
                }
                cWbN6pumKk cwbn6pumkk5 = (cWbN6pumKk) it2.next();
                if (!(cwbn6pumkk5 instanceof C3486OooO) || C8255OooO0o0.OooO0o(cwbn6pumkk5, cwbn6pumkk)) {
                    cwbn6pumkk3 = null;
                    continue;
                } else {
                    cwbn6pumkk3 = ((C3486OooO) cwbn6pumkk5).OooOOO(i, this, cwbn6pumkk2, true);
                    continue;
                }
                if (cwbn6pumkk3 != null) {
                    cwbn6pumkk4 = cwbn6pumkk3;
                    break;
                }
            }
        }
        if (cwbn6pumkk4 != null) {
            return cwbn6pumkk4;
        }
        if (OooO0Oo() == null || C8255OooO0o0.OooO0o(OooO0Oo(), cwbn6pumkk)) {
            return null;
        }
        C3486OooO OooO0Oo = OooO0Oo();
        C8255OooO0o0.OooOO0(OooO0Oo);
        return OooO0Oo.OooOOO(i, this, cwbn6pumkk2, z);
    }

    public final cWbN6pumKk OooOOO0(String str, boolean z) {
        Object obj;
        C8255OooO0o0.OooOOO0(str, "route");
        C0789OooOOoo oooOOoo = this.nodes;
        C8255OooO0o0.OooOOO0(oooOOoo, "<this>");
        Iterator it2 = ((C8308HISPj7KHQ7) C8313OooO0Oo.Wja3o2vx62(new C0792OooOo0O(oooOOoo))).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
            if (!C8337OooOOo0.o00Oo0(cwbn6pumkk.OooO0o0(), str, false)) {
                if (cwbn6pumkk.OooO0oo(str) != null) {
                    break;
                }
            } else {
                break;
            }
        }
        cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) obj;
        if (cwbn6pumkk2 != null) {
            return cwbn6pumkk2;
        }
        if (!z || OooO0Oo() == null) {
            return null;
        }
        C3486OooO OooO0Oo = OooO0Oo();
        C8255OooO0o0.OooOO0(OooO0Oo);
        if (OooOO0.o0000Ooo(str)) {
            return null;
        }
        return OooO0Oo.OooOOO0(str, true);
    }

    public final C0789OooOOoo OooOOOO() {
        return this.nodes;
    }

    public final String OooOOOo() {
        if (this.startDestIdName == null) {
            String str = this.startDestinationRoute;
            if (str == null) {
                str = String.valueOf(this.startDestId);
            }
            this.startDestIdName = str;
        }
        String str2 = this.startDestIdName;
        C8255OooO0o0.OooOO0(str2);
        return str2;
    }

    public final String OooOOo() {
        return this.startDestinationRoute;
    }

    public final int OooOOo0() {
        return this.startDestId;
    }

    public final C3493OooO0oO OooOo00(C3491OooO0o oooO0o, boolean z, cWbN6pumKk cwbn6pumkk) {
        C3493OooO0oO oooO0oO;
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "lastVisited");
        C3493OooO0oO OooO0oO = super.OooO0oO(oooO0o);
        ArrayList arrayList = new ArrayList();
        C3494OooO0oo oooO0oo = new C3494OooO0oo(this);
        while (true) {
            oooO0oO = null;
            if (!oooO0oo.hasNext()) {
                break;
            }
            cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) oooO0oo.next();
            if (!C8255OooO0o0.OooO0o(cwbn6pumkk2, cwbn6pumkk)) {
                oooO0oO = cwbn6pumkk2.OooO0oO(oooO0o);
            }
            if (oooO0oO != null) {
                arrayList.add(oooO0oO);
            }
        }
        C3493OooO0oO oooO0oO2 = (C3493OooO0oO) oOOO0O0O.oO0oO0.OooOO0.o0000OO0(arrayList);
        C3486OooO OooO0Oo = OooO0Oo();
        if (OooO0Oo != null && z && !OooO0Oo.equals(cwbn6pumkk)) {
            oooO0oO = OooO0Oo.OooOo00(oooO0o, true, this);
        }
        return (C3493OooO0oO) oOOO0O0O.oO0oO0.OooOO0.o0000OO0(C8179OooO0oO.o00o0O(new C3493OooO0oO[]{OooO0oO, oooO0oO2, oooO0oO}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3486OooO)) {
            return false;
        }
        if (super.equals(obj)) {
            C3486OooO oooO = (C3486OooO) obj;
            if (this.nodes.cWbN6pumKk() == oooO.nodes.cWbN6pumKk() && this.startDestId == oooO.startDestId) {
                C0789OooOOoo oooOOoo = this.nodes;
                C8255OooO0o0.OooOOO0(oooOOoo, "<this>");
                Iterator it2 = ((C8308HISPj7KHQ7) C8313OooO0Oo.Wja3o2vx62(new C0792OooOo0O(oooOOoo))).iterator();
                while (it2.hasNext()) {
                    cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) it2.next();
                    C0789OooOOoo oooOOoo2 = oooO.nodes;
                    int OooO0O0 = cwbn6pumkk.OooO0O0();
                    oooOOoo2.getClass();
                    if (!cwbn6pumkk.equals(C0791OooOo00.eyd3OXAZgV(oooOOoo2, OooO0O0))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.startDestId;
        C0789OooOOoo oooOOoo = this.nodes;
        int cWbN6pumKk = oooOOoo.cWbN6pumKk();
        for (int i2 = 0; i2 < cWbN6pumKk; i2++) {
            i = (((i * 31) + oooOOoo.DxDJysLV5r(i2)) * 31) + ((cWbN6pumKk) oooOOoo.SJowARcXwM(i2)).hashCode();
        }
        return i;
    }

    public final Iterator iterator() {
        return new C3494OooO0oo(this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.startDestinationRoute;
        cWbN6pumKk OooOOO0 = (str == null || OooOO0.o0000Ooo(str)) ? null : OooOOO0(str, true);
        if (OooOOO0 == null) {
            OooOOO0 = OooOOO(this.startDestId, this, (cWbN6pumKk) null, false);
        }
        sb.append(" startDestination=");
        if (OooOOO0 == null) {
            String str2 = this.startDestinationRoute;
            if (str2 != null) {
                sb.append(str2);
            } else {
                String str3 = this.startDestIdName;
                if (str3 != null) {
                    sb.append(str3);
                } else {
                    sb.append("0x" + Integer.toHexString(this.startDestId));
                }
            }
        } else {
            sb.append("{");
            sb.append(OooOOO0.toString());
            sb.append("}");
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
