package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0790OooOo0;
import oOOO0O0O.OoooOo0.C0791OooOo00;
import oOOO0O0O.OoooOo0.C0792OooOo0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OOOo0.C2324HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8308HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oOooo0o.C3484DxDJysLV5r;
import oOOO0O0O.oOooo0o.C3485HISPj7KHQ7;
import oOOO0O0O.oOooo0o.C3486OooO;
import oOOO0O0O.oOooo0o.C3491OooO0o;
import oOOO0O0O.oOooo0o.C3493OooO0oO;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3509OooOoO;
import oOOO0O0O.oOooo0o.C3515R7N8DF4OVS;

public abstract class cWbN6pumKk {
    private static final Map<String, Class<?>> classes = new LinkedHashMap();
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    public Map<String, C3515R7N8DF4OVS> _arguments = new LinkedHashMap();
    private final C0789OooOOoo actions = new C0789OooOOoo(0);
    private final List<R7N8DF4OVS> deepLinks = new ArrayList();
    private int id;
    private String idName;
    private CharSequence label;
    private final String navigatorName;
    private C3486OooO parent;
    private String route;
    private C8218SJowARcXwM routeDeepLink;

    public cWbN6pumKk(OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "navigator");
        int i = C3509OooOoO.HISPj7KHQ7;
        this.navigatorName = C6676OooO0o.o00oO0o(oooO00o.getClass());
    }

    public static int[] cWbN6pumKk(cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.getClass();
        OooO0o oooO0o = new OooO0o();
        while (true) {
            C3486OooO oooO = cwbn6pumkk.parent;
            if (oooO == null || oooO.OooOOo0() != cwbn6pumkk.id) {
                oooO0o.addFirst(cwbn6pumkk);
            }
            if (!C8255OooO0o0.OooO0o(oooO, (Object) null) && oooO != null) {
                cwbn6pumkk = oooO;
            }
        }
        Iterable<cWbN6pumKk> o0000oo0 = OooOO0.o0000oo0(oooO0o);
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo0, 10));
        for (cWbN6pumKk cwbn6pumkk2 : o0000oo0) {
            arrayList.add(Integer.valueOf(cwbn6pumkk2.id));
        }
        return OooOO0.o0000oOo(arrayList);
    }

    public final void BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs) {
        ArrayList Oooo00o = C3607eyd3OXAZgV.Oooo00o(this._arguments, new NavDestination$addDeepLink$missingRequiredArguments$1(r7n8df4ovs));
        if (Oooo00o.isEmpty()) {
            this.deepLinks.add(r7n8df4ovs);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + r7n8df4ovs.OooO0oo() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + Oooo00o).toString());
    }

    public final void DxDJysLV5r(String str, C3515R7N8DF4OVS r7n8df4ovs) {
        this._arguments.put(str, r7n8df4ovs);
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.oOooo0o.OooO00o, java.lang.Object] */
    public void OooO(Context context, AttributeSet attributeSet) {
        C8255OooO0o0.OooOOO0(context, "context");
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, C2324HISPj7KHQ7.BsUTWEAMAI);
        C8255OooO0o0.OooOO0o(obtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        String string = obtainAttributes.getString(2);
        if (string == null) {
            this.id = 0;
            this.idName = null;
        } else if (!oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(string)) {
            String concat = "android-app://androidx.navigation/".concat(string);
            ? obj = new Object();
            obj.DxDJysLV5r(concat);
            ArrayList Oooo00o = C3607eyd3OXAZgV.Oooo00o(this._arguments, new NavDestination$route$missingRequiredArguments$1(obj.HISPj7KHQ7()));
            if (Oooo00o.isEmpty()) {
                this.routeDeepLink = HISPj7KHQ7.Wja3o2vx62(new NavDestination$route$3(concat));
                this.id = concat.hashCode();
                this.idName = null;
            } else {
                throw new IllegalArgumentException(("Cannot set route \"" + string + "\" for destination " + this + ". Following required arguments are missing: " + Oooo00o).toString());
            }
        } else {
            throw new IllegalArgumentException("Cannot have an empty route".toString());
        }
        this.route = string;
        if (obtainAttributes.hasValue(1)) {
            int resourceId = obtainAttributes.getResourceId(1, 0);
            this.id = resourceId;
            this.idName = null;
            this.idName = C3595DxDJysLV5r.OooOoo0(resourceId, context);
        }
        this.label = obtainAttributes.getText(0);
        Unit unit = Unit.INSTANCE;
        obtainAttributes.recycle();
    }

    public String OooO00o() {
        String str = this.idName;
        return str == null ? String.valueOf(this.id) : str;
    }

    public final int OooO0O0() {
        return this.id;
    }

    public final String OooO0OO() {
        return this.navigatorName;
    }

    public final C3486OooO OooO0Oo() {
        return this.parent;
    }

    public final boolean OooO0o(Bundle bundle, String str) {
        C8255OooO0o0.OooOOO0(str, "route");
        if (C8255OooO0o0.OooO0o(this.route, str)) {
            return true;
        }
        C3493OooO0oO OooO0oo = OooO0oo(str);
        if (!equals(OooO0oo != null ? OooO0oo.Wja3o2vx62() : null)) {
            return false;
        }
        return OooO0oo.DxDJysLV5r(bundle);
    }

    public final String OooO0o0() {
        return this.route;
    }

    public C3493OooO0oO OooO0oO(C3491OooO0o oooO0o) {
        if (this.deepLinks.isEmpty()) {
            return null;
        }
        C3493OooO0oO oooO0oO = null;
        for (R7N8DF4OVS next : this.deepLinks) {
            Uri eyd3OXAZgV = oooO0o.eyd3OXAZgV();
            if (next.OooOO0O(oooO0o)) {
                Bundle OooO0O0 = eyd3OXAZgV != null ? next.OooO0O0(eyd3OXAZgV, this._arguments) : null;
                int SJowARcXwM = next.SJowARcXwM(eyd3OXAZgV);
                String HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
                boolean z = HISPj7KHQ7 != null && HISPj7KHQ7.equals(next.OyIbF7L6XB());
                String Wja3o2vx62 = oooO0o.Wja3o2vx62();
                int OooO0o = Wja3o2vx62 != null ? next.OooO0o(Wja3o2vx62) : -1;
                if (OooO0O0 == null) {
                    if (z || OooO0o > -1) {
                        Map<String, C3515R7N8DF4OVS> map = this._arguments;
                        C8255OooO0o0.OooOOO0(map, "arguments");
                        Bundle bundle = new Bundle();
                        if (eyd3OXAZgV != null) {
                            Pattern OooO0oO = next.OooO0oO();
                            Matcher matcher = OooO0oO != null ? OooO0oO.matcher(eyd3OXAZgV.toString()) : null;
                            if (matcher != null && matcher.matches()) {
                                next.OooO0OO(matcher, bundle, map);
                                if (next.OooOO0()) {
                                    next.OooO0Oo(eyd3OXAZgV, bundle, map);
                                }
                            }
                        }
                        if (!C3607eyd3OXAZgV.Oooo00o(map, new NavDestination$hasRequiredArguments$missingRequiredArguments$1(bundle)).isEmpty()) {
                        }
                    }
                }
                C3493OooO0oO oooO0oO2 = new C3493OooO0oO(this, OooO0O0, next.OooO(), SJowARcXwM, z, OooO0o);
                if (oooO0oO == null || oooO0oO2.compareTo(oooO0oO) > 0) {
                    oooO0oO = oooO0oO2;
                }
            }
        }
        return oooO0oO;
    }

    public final C3493OooO0oO OooO0oo(String str) {
        R7N8DF4OVS r7n8df4ovs;
        C8255OooO0o0.OooOOO0(str, "route");
        C8218SJowARcXwM sJowARcXwM = this.routeDeepLink;
        if (sJowARcXwM == null || (r7n8df4ovs = (R7N8DF4OVS) sJowARcXwM.getValue()) == null) {
            return null;
        }
        Uri parse = Uri.parse("android-app://androidx.navigation/".concat(str));
        C8255OooO0o0.OooO(parse, "Uri.parse(this)");
        Bundle OooO0O0 = r7n8df4ovs.OooO0O0(parse, this._arguments);
        if (OooO0O0 == null) {
            return null;
        }
        return new C3493OooO0oO(this, OooO0O0, r7n8df4ovs.OooO(), r7n8df4ovs.SJowARcXwM(parse), false, -1);
    }

    public final void OooOO0(int i, C3484DxDJysLV5r dxDJysLV5r) {
        if (!(!(this instanceof C3485HISPj7KHQ7))) {
            throw new UnsupportedOperationException("Cannot add action " + i + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        } else if (i != 0) {
            this.actions.BsUTWEAMAI(i, dxDJysLV5r);
        } else {
            throw new IllegalArgumentException("Cannot have an action with actionId 0".toString());
        }
    }

    public final void OooOO0O(C3486OooO oooO) {
        this.parent = oooO;
    }

    public final Bundle R7N8DF4OVS(Bundle bundle) {
        if (bundle == null && this._arguments.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry next : this._arguments.entrySet()) {
            ((C3515R7N8DF4OVS) next.getValue()).BsUTWEAMAI(bundle2, (String) next.getKey());
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry next2 : this._arguments.entrySet()) {
                String str = (String) next2.getKey();
                C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) next2.getValue();
                if (!r7n8df4ovs.eyd3OXAZgV() && !r7n8df4ovs.R7N8DF4OVS(bundle2, str)) {
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Wrong argument type for '", str, "' in argument bundle. ");
                    OooOOO0.append(r7n8df4ovs.HISPj7KHQ7().Wja3o2vx62());
                    OooOOO0.append(" expected.");
                    throw new IllegalArgumentException(OooOOO0.toString().toString());
                }
            }
        }
        return bundle2;
    }

    public final Map SJowARcXwM() {
        return kotlin.collections.HISPj7KHQ7.OooO0Oo(this._arguments);
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof cWbN6pumKk)) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        boolean OooO0o = C8255OooO0o0.OooO0o(this.deepLinks, cwbn6pumkk.deepLinks);
        if (this.actions.cWbN6pumKk() == cwbn6pumkk.actions.cWbN6pumKk()) {
            C0789OooOOoo oooOOoo = this.actions;
            C8255OooO0o0.OooOOO0(oooOOoo, "<this>");
            Iterator it2 = ((C8308HISPj7KHQ7) C8313OooO0Oo.Wja3o2vx62(new C0790OooOo0(oooOOoo))).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                int intValue = ((Number) it2.next()).intValue();
                C0789OooOOoo oooOOoo2 = this.actions;
                oooOOoo2.getClass();
                Object eyd3OXAZgV = C0791OooOo00.eyd3OXAZgV(oooOOoo2, intValue);
                C0789OooOOoo oooOOoo3 = cwbn6pumkk.actions;
                oooOOoo3.getClass();
                if (!C8255OooO0o0.OooO0o(eyd3OXAZgV, C0791OooOo00.eyd3OXAZgV(oooOOoo3, intValue))) {
                    break;
                }
            }
        } else {
            z = false;
        }
        if (this._arguments.size() == cwbn6pumkk._arguments.size()) {
            Map<String, C3515R7N8DF4OVS> map = this._arguments;
            C8255OooO0o0.OooOOO0(map, "<this>");
            Iterator it3 = ((Iterable) OooOO0.o000000(map.entrySet()).Wja3o2vx62).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = true;
                    break;
                }
                Map.Entry entry = (Map.Entry) it3.next();
                if (cwbn6pumkk._arguments.containsKey(entry.getKey())) {
                    if (!C8255OooO0o0.OooO0o(cwbn6pumkk._arguments.get(entry.getKey()), entry.getValue())) {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z2 = false;
        return this.id == cwbn6pumkk.id && C8255OooO0o0.OooO0o(this.route, cwbn6pumkk.route) && OooO0o && z && z2;
    }

    public int hashCode() {
        Set<String> keySet;
        int i = this.id * 31;
        String str = this.route;
        int hashCode = i + (str != null ? str.hashCode() : 0);
        for (R7N8DF4OVS r7n8df4ovs : this.deepLinks) {
            int i2 = hashCode * 31;
            String OooO0oo = r7n8df4ovs.OooO0oo();
            int hashCode2 = (i2 + (OooO0oo != null ? OooO0oo.hashCode() : 0)) * 31;
            String OyIbF7L6XB = r7n8df4ovs.OyIbF7L6XB();
            int hashCode3 = (hashCode2 + (OyIbF7L6XB != null ? OyIbF7L6XB.hashCode() : 0)) * 31;
            String OooO0o0 = r7n8df4ovs.OooO0o0();
            hashCode = hashCode3 + (OooO0o0 != null ? OooO0o0.hashCode() : 0);
        }
        C0789OooOOoo oooOOoo = this.actions;
        C8255OooO0o0.OooOOO0(oooOOoo, "<this>");
        C0792OooOo0O oooOo0O = new C0792OooOo0O(oooOOoo);
        while (oooOo0O.hasNext()) {
            C3484DxDJysLV5r dxDJysLV5r = (C3484DxDJysLV5r) oooOo0O.next();
            int Wja3o2vx62 = (dxDJysLV5r.Wja3o2vx62() + (hashCode * 31)) * 31;
            C3499OooOOO0 eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
            int hashCode4 = Wja3o2vx62 + (eyd3OXAZgV != null ? eyd3OXAZgV.hashCode() : 0);
            Bundle HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
            if (!(HISPj7KHQ7 == null || (keySet = HISPj7KHQ7.keySet()) == null)) {
                for (String str2 : keySet) {
                    int i3 = hashCode4 * 31;
                    Bundle HISPj7KHQ72 = dxDJysLV5r.HISPj7KHQ7();
                    C8255OooO0o0.OooOO0(HISPj7KHQ72);
                    Object obj = HISPj7KHQ72.get(str2);
                    hashCode4 = i3 + (obj != null ? obj.hashCode() : 0);
                }
            }
            hashCode = hashCode4;
        }
        for (String str3 : this._arguments.keySet()) {
            int HISPj7KHQ73 = OooOOO0.HISPj7KHQ7(hashCode * 31, 31, str3);
            C3515R7N8DF4OVS r7n8df4ovs2 = this._arguments.get(str3);
            hashCode = HISPj7KHQ73 + (r7n8df4ovs2 != null ? r7n8df4ovs2.hashCode() : 0);
        }
        return hashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.idName;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(this.id));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = this.route;
        if (str2 != null && !oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(str2)) {
            sb.append(" route=");
            sb.append(this.route);
        }
        if (this.label != null) {
            sb.append(" label=");
            sb.append(this.label);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
