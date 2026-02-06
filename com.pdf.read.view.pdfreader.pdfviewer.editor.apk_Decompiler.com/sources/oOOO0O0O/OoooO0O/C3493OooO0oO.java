package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import androidx.navigation.cWbN6pumKk;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooO0oO  reason: case insensitive filesystem */
public final class C3493OooO0oO implements Comparable {
    private final cWbN6pumKk destination;
    private final boolean hasMatchingAction;
    private final boolean isExactDeepLink;
    private final Bundle matchingArgs;
    private final int matchingPathSegments;
    private final int mimeTypeMatchLevel;

    public C3493OooO0oO(cWbN6pumKk cwbn6pumkk, Bundle bundle, boolean z, int i, boolean z2, int i2) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "destination");
        this.destination = cwbn6pumkk;
        this.matchingArgs = bundle;
        this.isExactDeepLink = z;
        this.matchingPathSegments = i;
        this.hasMatchingAction = z2;
        this.mimeTypeMatchLevel = i2;
    }

    public final boolean DxDJysLV5r(Bundle bundle) {
        Bundle bundle2;
        Object obj;
        if (bundle == null || (bundle2 = this.matchingArgs) == null) {
            return false;
        }
        Set<String> keySet = bundle2.keySet();
        C8255OooO0o0.OooOO0o(keySet, "matchingArgs.keySet()");
        for (String str : keySet) {
            if (!bundle.containsKey(str)) {
                return false;
            }
            C3515R7N8DF4OVS r7n8df4ovs = (C3515R7N8DF4OVS) this.destination._arguments.get(str);
            Object obj2 = null;
            C3507OooOo0O HISPj7KHQ7 = r7n8df4ovs != null ? r7n8df4ovs.HISPj7KHQ7() : null;
            if (HISPj7KHQ7 != null) {
                Bundle bundle3 = this.matchingArgs;
                C8255OooO0o0.OooOO0o(str, "key");
                obj = HISPj7KHQ7.HISPj7KHQ7(bundle3, str);
            } else {
                obj = null;
            }
            if (HISPj7KHQ7 != null) {
                C8255OooO0o0.OooOO0o(str, "key");
                obj2 = HISPj7KHQ7.HISPj7KHQ7(bundle, str);
            }
            if (HISPj7KHQ7 != null && !HISPj7KHQ7.SJowARcXwM(obj, obj2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(C3493OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "other");
        boolean z = this.isExactDeepLink;
        if (z && !oooO0oO.isExactDeepLink) {
            return 1;
        }
        if (!z && oooO0oO.isExactDeepLink) {
            return -1;
        }
        int i = this.matchingPathSegments - oooO0oO.matchingPathSegments;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle = this.matchingArgs;
        if (bundle != null && oooO0oO.matchingArgs == null) {
            return 1;
        }
        if (bundle == null && oooO0oO.matchingArgs != null) {
            return -1;
        }
        if (bundle != null) {
            int size = bundle.size();
            Bundle bundle2 = oooO0oO.matchingArgs;
            C8255OooO0o0.OooOO0(bundle2);
            int size2 = size - bundle2.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z2 = this.hasMatchingAction;
        if (z2 && !oooO0oO.hasMatchingAction) {
            return 1;
        }
        if (z2 || !oooO0oO.hasMatchingAction) {
            return this.mimeTypeMatchLevel - oooO0oO.mimeTypeMatchLevel;
        }
        return -1;
    }

    public final cWbN6pumKk Wja3o2vx62() {
        return this.destination;
    }

    public final Bundle eyd3OXAZgV() {
        return this.matchingArgs;
    }
}
