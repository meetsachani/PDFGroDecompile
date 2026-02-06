package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3515R7N8DF4OVS {
    private final Object defaultValue;
    private final boolean isDefaultValuePresent;
    private final boolean isDefaultValueUnknown;
    private final boolean isNullable;
    private final C3507OooOo0O type;

    public C3515R7N8DF4OVS(C3507OooOo0O oooOo0O, boolean z, Object obj, boolean z2, boolean z3) {
        if (!oooOo0O.eyd3OXAZgV() && z) {
            throw new IllegalArgumentException((oooOo0O.Wja3o2vx62() + " does not allow nullable values").toString());
        } else if (z || !z2 || obj != null) {
            this.type = oooOo0O;
            this.isNullable = z;
            this.defaultValue = obj;
            this.isDefaultValuePresent = z2 || z3;
            this.isDefaultValueUnknown = z3;
        } else {
            throw new IllegalArgumentException(("Argument with type " + oooOo0O.Wja3o2vx62() + " has null value but is not nullable.").toString());
        }
    }

    public final void BsUTWEAMAI(Bundle bundle, String str) {
        Object obj;
        C8255OooO0o0.OooOOO0(str, "name");
        if (this.isDefaultValuePresent && (obj = this.defaultValue) != null) {
            this.type.R7N8DF4OVS(bundle, str, obj);
        }
    }

    public final boolean DxDJysLV5r() {
        return this.isNullable;
    }

    public final C3507OooOo0O HISPj7KHQ7() {
        return this.type;
    }

    public final boolean R7N8DF4OVS(Bundle bundle, String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        if (!this.isNullable && bundle.containsKey(str) && bundle.get(str) == null) {
            return false;
        }
        try {
            this.type.HISPj7KHQ7(bundle, str);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final boolean Wja3o2vx62() {
        return this.isDefaultValuePresent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (C3515R7N8DF4OVS.class.equals(obj.getClass())) {
                C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) obj;
                if (this.isNullable != r7n8df4ovs.isNullable || this.isDefaultValuePresent != r7n8df4ovs.isDefaultValuePresent || !C8255OooO0o0.OooO0o(this.type, r7n8df4ovs.type)) {
                    return false;
                }
                Object obj2 = this.defaultValue;
                return obj2 != null ? C8255OooO0o0.OooO0o(obj2, r7n8df4ovs.defaultValue) : r7n8df4ovs.defaultValue == null;
            }
        }
        return false;
    }

    public final boolean eyd3OXAZgV() {
        return this.isDefaultValueUnknown;
    }

    public final int hashCode() {
        int hashCode = ((((this.type.hashCode() * 31) + (this.isNullable ? 1 : 0)) * 31) + (this.isDefaultValuePresent ? 1 : 0)) * 31;
        Object obj = this.defaultValue;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C3515R7N8DF4OVS.class.getSimpleName());
        sb.append(" Type: " + this.type);
        sb.append(" Nullable: " + this.isNullable);
        if (this.isDefaultValuePresent) {
            sb.append(" DefaultValue: " + this.defaultValue);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
