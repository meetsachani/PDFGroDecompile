package oOOO0O0O.o0000o0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class cWbN6pumKk implements C1295OooO0Oo, Iterable, C8271HISPj7KHQ7 {
    private boolean isClearingSemantics;
    private boolean isMergingSemanticsOfDescendants;
    private final Map<androidx.compose.ui.semantics.cWbN6pumKk, Object> props = new LinkedHashMap();

    public final cWbN6pumKk BsUTWEAMAI() {
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk();
        cwbn6pumkk.isMergingSemanticsOfDescendants = this.isMergingSemanticsOfDescendants;
        cwbn6pumkk.isClearingSemantics = this.isClearingSemantics;
        cwbn6pumkk.props.putAll(this.props);
        return cwbn6pumkk;
    }

    public final boolean DxDJysLV5r(androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return this.props.containsKey(cwbn6pumkk);
    }

    public final void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "peer");
        if (cwbn6pumkk.isMergingSemanticsOfDescendants) {
            this.isMergingSemanticsOfDescendants = true;
        }
        if (cwbn6pumkk.isClearingSemantics) {
            this.isClearingSemantics = true;
        }
        for (Map.Entry next : cwbn6pumkk.props.entrySet()) {
            androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk2 = (androidx.compose.ui.semantics.cWbN6pumKk) next.getKey();
            Object value = next.getValue();
            if (!this.props.containsKey(cwbn6pumkk2)) {
                this.props.put(cwbn6pumkk2, value);
            } else if (!(value instanceof C1294HISPj7KHQ7)) {
                continue;
            } else {
                Object obj = this.props.get(cwbn6pumkk2);
                if (obj != null) {
                    C1294HISPj7KHQ7 hISPj7KHQ7 = (C1294HISPj7KHQ7) obj;
                    Map<androidx.compose.ui.semantics.cWbN6pumKk, Object> map = this.props;
                    String Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
                    if (Wja3o2vx62 == null) {
                        Wja3o2vx62 = ((C1294HISPj7KHQ7) value).Wja3o2vx62();
                    }
                    C8217R7N8DF4OVS HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
                    if (HISPj7KHQ7 == null) {
                        HISPj7KHQ7 = ((C1294HISPj7KHQ7) value).HISPj7KHQ7();
                    }
                    map.put(cwbn6pumkk2, new C1294HISPj7KHQ7(Wja3o2vx62, HISPj7KHQ7));
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                }
            }
        }
    }

    public final boolean OooO00o() {
        return this.isClearingSemantics;
    }

    public final boolean OooO0O0() {
        return this.isMergingSemanticsOfDescendants;
    }

    public final void OooO0OO(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "child");
        for (Map.Entry next : cwbn6pumkk.props.entrySet()) {
            androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk2 = (androidx.compose.ui.semantics.cWbN6pumKk) next.getKey();
            Object Wja3o2vx62 = cwbn6pumkk2.Wja3o2vx62(this.props.get(cwbn6pumkk2), next.getValue());
            if (Wja3o2vx62 != null) {
                this.props.put(cwbn6pumkk2, Wja3o2vx62);
            }
        }
    }

    public final void OooO0Oo(androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk, Object obj) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        this.props.put(cwbn6pumkk, obj);
    }

    public final void OooO0o(boolean z) {
        this.isMergingSemanticsOfDescendants = z;
    }

    public final void OooO0o0(boolean z) {
        this.isClearingSemantics = z;
    }

    public final Object R7N8DF4OVS(androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        Object obj = this.props.get(cwbn6pumkk);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + cwbn6pumkk + " - consider getOrElse or getOrNull");
    }

    public final Object SJowARcXwM(androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk, Function0 function0) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        C8255OooO0o0.OooOOO0(function0, "defaultValue");
        Object obj = this.props.get(cwbn6pumkk);
        return obj == null ? function0.invoke() : obj;
    }

    public final Object cWbN6pumKk(androidx.compose.ui.semantics.cWbN6pumKk cwbn6pumkk, Function0 function0) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        C8255OooO0o0.OooOOO0(function0, "defaultValue");
        Object obj = this.props.get(cwbn6pumkk);
        return obj == null ? function0.invoke() : obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cWbN6pumKk)) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        return C8255OooO0o0.OooO0o(this.props, cwbn6pumkk.props) && this.isMergingSemanticsOfDescendants == cwbn6pumkk.isMergingSemanticsOfDescendants && this.isClearingSemantics == cwbn6pumkk.isClearingSemantics;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isClearingSemantics) + C0810OooO0o.R7N8DF4OVS(this.props.hashCode() * 31, 31, this.isMergingSemanticsOfDescendants);
    }

    public final Iterator iterator() {
        return this.props.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.isMergingSemanticsOfDescendants) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.isClearingSemantics) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry next : this.props.entrySet()) {
            Object value = next.getValue();
            sb.append(str);
            sb.append(((androidx.compose.ui.semantics.cWbN6pumKk) next.getKey()).HISPj7KHQ7());
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return C5505OooOOO0.o0000O(this) + "{ " + sb + " }";
    }
}
