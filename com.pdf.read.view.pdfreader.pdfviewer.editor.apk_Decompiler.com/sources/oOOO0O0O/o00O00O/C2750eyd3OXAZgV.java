package oOOO0O0O.o00o00o;

import android.os.Build;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: oOOO0O0O.o00o00o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C2750eyd3OXAZgV implements C2729OooO0OO {
    private static final Set<C2750eyd3OXAZgV> sValues = new HashSet();
    private final String mInternalFeatureValue;
    private final String mPublicFeatureValue;

    public C2750eyd3OXAZgV(String str, String str2) {
        this.mPublicFeatureValue = str;
        this.mInternalFeatureValue = str2;
        sValues.add(this);
    }

    public static Set DxDJysLV5r() {
        return Collections.unmodifiableSet(sValues);
    }

    public final String HISPj7KHQ7() {
        return this.mPublicFeatureValue;
    }

    public abstract boolean Wja3o2vx62();

    public boolean eyd3OXAZgV() {
        HashSet hashSet = C2725HISPj7KHQ7.HISPj7KHQ7;
        String str = this.mInternalFeatureValue;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ("eng".equals(str2) || "userdebug".equals(str2)) {
                if (hashSet.contains(str + ":dev")) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
