package oOOO0O0O.o00Ooo00;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2618HISPj7KHQ7 implements BsUTWEAMAI {
    private final Set<String> classes = new LinkedHashSet();

    public C2618HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "registry");
        r7n8df4ovs.cWbN6pumKk("androidx.savedstate.Restarter", this);
    }

    public final void HISPj7KHQ7(String str) {
        this.classes.add(str);
    }

    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList(this.classes));
        return bundle;
    }
}
