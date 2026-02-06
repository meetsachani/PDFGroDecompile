package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import java.util.Collection;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3484DxDJysLV5r {
    private Bundle defaultArguments = null;
    private final int destinationId;
    private C3499OooOOO0 navOptions = null;

    public C3484DxDJysLV5r(int i) {
        this.destinationId = i;
    }

    public final void BsUTWEAMAI(C3499OooOOO0 oooOOO0) {
        this.navOptions = oooOOO0;
    }

    public final void DxDJysLV5r(Bundle bundle) {
        this.defaultArguments = bundle;
    }

    public final Bundle HISPj7KHQ7() {
        return this.defaultArguments;
    }

    public final int Wja3o2vx62() {
        return this.destinationId;
    }

    public final boolean equals(Object obj) {
        Set<String> keySet;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3484DxDJysLV5r)) {
            return false;
        }
        C3484DxDJysLV5r dxDJysLV5r = (C3484DxDJysLV5r) obj;
        if (this.destinationId == dxDJysLV5r.destinationId && C8255OooO0o0.OooO0o(this.navOptions, dxDJysLV5r.navOptions)) {
            if (C8255OooO0o0.OooO0o(this.defaultArguments, dxDJysLV5r.defaultArguments)) {
                return true;
            }
            Bundle bundle = this.defaultArguments;
            if (!(bundle == null || (keySet = bundle.keySet()) == null)) {
                Iterable<String> iterable = keySet;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    return true;
                }
                for (String str : iterable) {
                    Bundle bundle2 = this.defaultArguments;
                    Object obj2 = null;
                    Object obj3 = bundle2 != null ? bundle2.get(str) : null;
                    Bundle bundle3 = dxDJysLV5r.defaultArguments;
                    if (bundle3 != null) {
                        obj2 = bundle3.get(str);
                    }
                    if (!C8255OooO0o0.OooO0o(obj3, obj2)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final C3499OooOOO0 eyd3OXAZgV() {
        return this.navOptions;
    }

    public final int hashCode() {
        Set<String> keySet;
        int hashCode = Integer.hashCode(this.destinationId) * 31;
        C3499OooOOO0 oooOOO0 = this.navOptions;
        int hashCode2 = hashCode + (oooOOO0 != null ? oooOOO0.hashCode() : 0);
        Bundle bundle = this.defaultArguments;
        if (!(bundle == null || (keySet = bundle.keySet()) == null)) {
            for (String str : keySet) {
                int i = hashCode2 * 31;
                Bundle bundle2 = this.defaultArguments;
                Object obj = bundle2 != null ? bundle2.get(str) : null;
                hashCode2 = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return hashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C3484DxDJysLV5r.class.getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.destinationId));
        sb.append(")");
        if (this.navOptions != null) {
            sb.append(" navOptions=");
            sb.append(this.navOptions);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
