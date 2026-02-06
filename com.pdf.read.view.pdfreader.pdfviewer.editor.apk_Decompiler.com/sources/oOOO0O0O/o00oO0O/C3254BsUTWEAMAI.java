package oOOO0O0O.o00oo0O;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o00oo0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3254BsUTWEAMAI {
    public static final C3254BsUTWEAMAI HISPj7KHQ7 = new C3254BsUTWEAMAI("COMPOSITION");
    private final List<String> keys;
    private C3258R7N8DF4OVS resolvedElement;

    public C3254BsUTWEAMAI(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    public final boolean BsUTWEAMAI(int i, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        if (i >= this.keys.size()) {
            return false;
        }
        return this.keys.get(i).equals(str) || this.keys.get(i).equals("**") || this.keys.get(i).equals(Marker.ANY_MARKER);
    }

    public final int DxDJysLV5r(int i, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        if (!this.keys.get(i).equals("**")) {
            return 1;
        }
        return (i != this.keys.size() - 1 && this.keys.get(i + 1).equals(str)) ? 2 : 0;
    }

    public final C3254BsUTWEAMAI HISPj7KHQ7(String str) {
        C3254BsUTWEAMAI bsUTWEAMAI = new C3254BsUTWEAMAI(this);
        bsUTWEAMAI.keys.add(str);
        return bsUTWEAMAI;
    }

    public final boolean R7N8DF4OVS(int i, String str) {
        return "__container".equals(str) || i < this.keys.size() - 1 || this.keys.get(i).equals("**");
    }

    public final boolean Wja3o2vx62(int i, String str) {
        if (i >= this.keys.size()) {
            return false;
        }
        boolean z = i == this.keys.size() - 1;
        String str2 = this.keys.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.keys.size() + -2 && ((String) C3038OoooO.OooO00o(1, this.keys)).equals("**"))) && (str2.equals(str) || str2.equals(Marker.ANY_MARKER));
        } else if (!z && this.keys.get(i + 1).equals(str)) {
            return i == this.keys.size() + -2 || (i == this.keys.size() + -3 && ((String) C3038OoooO.OooO00o(1, this.keys)).equals("**"));
        } else {
            if (z) {
                return true;
            }
            int i2 = i + 1;
            if (i2 < this.keys.size() - 1) {
                return false;
            }
            return this.keys.get(i2).equals(str);
        }
    }

    public final C3254BsUTWEAMAI cWbN6pumKk(C3258R7N8DF4OVS r7n8df4ovs) {
        C3254BsUTWEAMAI bsUTWEAMAI = new C3254BsUTWEAMAI(this);
        bsUTWEAMAI.resolvedElement = r7n8df4ovs;
        return bsUTWEAMAI;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3254BsUTWEAMAI.class != obj.getClass()) {
            return false;
        }
        C3254BsUTWEAMAI bsUTWEAMAI = (C3254BsUTWEAMAI) obj;
        if (!this.keys.equals(bsUTWEAMAI.keys)) {
            return false;
        }
        C3258R7N8DF4OVS r7n8df4ovs = this.resolvedElement;
        C3258R7N8DF4OVS r7n8df4ovs2 = bsUTWEAMAI.resolvedElement;
        return r7n8df4ovs != null ? r7n8df4ovs.equals(r7n8df4ovs2) : r7n8df4ovs2 == null;
    }

    public final C3258R7N8DF4OVS eyd3OXAZgV() {
        return this.resolvedElement;
    }

    public final int hashCode() {
        int hashCode = this.keys.hashCode() * 31;
        C3258R7N8DF4OVS r7n8df4ovs = this.resolvedElement;
        return hashCode + (r7n8df4ovs != null ? r7n8df4ovs.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.keys);
        sb.append(",resolved=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.resolvedElement != null, '}');
    }

    public C3254BsUTWEAMAI(C3254BsUTWEAMAI bsUTWEAMAI) {
        this.keys = new ArrayList(bsUTWEAMAI.keys);
        this.resolvedElement = bsUTWEAMAI.resolvedElement;
    }
}
