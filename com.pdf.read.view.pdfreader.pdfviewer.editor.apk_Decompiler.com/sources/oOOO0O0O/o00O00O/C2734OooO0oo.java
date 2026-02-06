package oOOO0O0O.o00o00o;

import java.util.HashSet;
import java.util.Set;

/* renamed from: oOOO0O0O.o00o00o.OooO0oo  reason: case insensitive filesystem */
public abstract class C2734OooO0oo {
    private static final Set<C2734OooO0oo> sValues = new HashSet();
    private final String mInternalFeatureValue;
    private final String mPublicFeatureValue;

    public C2734OooO0oo(String str, String str2) {
        this.mPublicFeatureValue = str;
        this.mInternalFeatureValue = str2;
        sValues.add(this);
    }
}
