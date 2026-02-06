package oOOO0O0O.oOOOO0O;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO00o.eyd3OXAZgV;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.koin.core.instance.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9244HISPj7KHQ7 {
    private final boolean _createdAtStart;
    @NotNull
    private HashSet<HISPj7KHQ7> eagerInstances = new HashSet<>();
    @NotNull
    private final String id = OooOOO0.cWbN6pumKk("toString(...)");
    @NotNull
    private final List<C9244HISPj7KHQ7> includedModules = new ArrayList();
    @NotNull
    private final HashMap<String, eyd3OXAZgV> mappings = new HashMap<>();
    @NotNull
    private final HashSet<C9249HISPj7KHQ7> scopes = new HashSet<>();

    public C9244HISPj7KHQ7(boolean z) {
        this._createdAtStart = z;
    }

    public final boolean BsUTWEAMAI() {
        return this._createdAtStart;
    }

    public final HashSet DxDJysLV5r() {
        return this.scopes;
    }

    public final HashSet HISPj7KHQ7() {
        return this.eagerInstances;
    }

    public final void R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv) {
        org.koin.core.definition.HISPj7KHQ7 eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV();
        SJowARcXwM(C9591OooOO0o.OooOo(eyd3OXAZgV.Wja3o2vx62(), eyd3OXAZgV.eyd3OXAZgV(), eyd3OXAZgV.DxDJysLV5r()), eyd3oxazgv);
    }

    public final void SJowARcXwM(String str, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(str, "mapping");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "factory");
        this.mappings.put(str, eyd3oxazgv);
    }

    public final List Wja3o2vx62() {
        return this.includedModules;
    }

    public final void cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7) {
        this.eagerInstances.add(hISPj7KHQ7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C9244HISPj7KHQ7.class == obj.getClass() && C8255OooO0o0.OooO0o(this.id, ((C9244HISPj7KHQ7) obj).id);
    }

    public final HashMap eyd3OXAZgV() {
        return this.mappings;
    }

    public final int hashCode() {
        return this.id.hashCode();
    }
}
