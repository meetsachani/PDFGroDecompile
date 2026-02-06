package oOOO0O0O.oOOOO0o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.KClass;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO00o.DxDJysLV5r;
import oOOO0O0O.oOOOO00o.Wja3o2vx62;
import oOOO0O0O.oOOOO00o.eyd3OXAZgV;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0OO.HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.logger.Level;

/* renamed from: oOOO0O0O.oOOOO0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9246HISPj7KHQ7 {
    @NotNull
    private final Map<String, eyd3OXAZgV> _instances = new ConcurrentHashMap();
    @NotNull
    private final HISPj7KHQ7 _koin;
    @NotNull
    private final HashMap<Integer, org.koin.core.instance.HISPj7KHQ7> eagerInstances = new HashMap<>();

    public C9246HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "_koin");
        this._koin = hISPj7KHQ7;
    }

    public final int BsUTWEAMAI() {
        return this._instances.size();
    }

    public final Object DxDJysLV5r(C9249HISPj7KHQ7 hISPj7KHQ7, KClass kClass, C9249HISPj7KHQ7 hISPj7KHQ72, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "scopeQualifier");
        eyd3OXAZgV eyd3oxazgv = this._instances.get(C9591OooOO0o.OooOo(kClass, hISPj7KHQ7, hISPj7KHQ72));
        Object Wja3o2vx62 = eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62(wja3o2vx62) : null;
        if (Wja3o2vx62 == null) {
            return null;
        }
        return Wja3o2vx62;
    }

    public final void HISPj7KHQ7() {
        Collection<org.koin.core.instance.HISPj7KHQ7> values = this.eagerInstances.values();
        C8255OooO0o0.OooOO0o(values, "<get-values>(...)");
        org.koin.core.instance.HISPj7KHQ7[] hISPj7KHQ7Arr = (org.koin.core.instance.HISPj7KHQ7[]) values.toArray(new org.koin.core.instance.HISPj7KHQ7[0]);
        ArrayList<org.koin.core.instance.HISPj7KHQ7> ooOO = OooOO0O.ooOO(Arrays.copyOf(hISPj7KHQ7Arr, hISPj7KHQ7Arr.length));
        this.eagerInstances.clear();
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this._koin.BsUTWEAMAI(), this._koin.SJowARcXwM().DxDJysLV5r(), (C9245HISPj7KHQ7) null);
        for (org.koin.core.instance.HISPj7KHQ7 Wja3o2vx62 : ooOO) {
            Wja3o2vx62.Wja3o2vx62(wja3o2vx62);
        }
    }

    public final void Wja3o2vx62(org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
        ArrayList<DxDJysLV5r> arrayList = new ArrayList<>();
        for (Object next : this._instances.values()) {
            if (next instanceof DxDJysLV5r) {
                arrayList.add(next);
            }
        }
        for (DxDJysLV5r DxDJysLV5r : arrayList) {
            DxDJysLV5r.DxDJysLV5r(hISPj7KHQ7);
        }
    }

    public final void eyd3OXAZgV(LinkedHashSet linkedHashSet, boolean z) {
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            C9244HISPj7KHQ7 hISPj7KHQ7 = (C9244HISPj7KHQ7) it2.next();
            for (Map.Entry entry : hISPj7KHQ7.eyd3OXAZgV().entrySet()) {
                String str = (String) entry.getKey();
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) entry.getValue();
                C8255OooO0o0.OooOOO0(str, "mapping");
                C8255OooO0o0.OooOOO0(eyd3oxazgv, "factory");
                if (this._instances.containsKey(str)) {
                    if (z) {
                        oOOO0O0O.oOOOO0O0.Wja3o2vx62 BsUTWEAMAI = this._koin.BsUTWEAMAI();
                        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("(+) override index '", str, "' -> '");
                        OooOOO0.append(eyd3oxazgv.eyd3OXAZgV());
                        OooOOO0.append('\'');
                        String sb = OooOOO0.toString();
                        BsUTWEAMAI.getClass();
                        C8255OooO0o0.OooOOO0(sb, "msg");
                        BsUTWEAMAI.DxDJysLV5r(Level.WARNING, sb);
                    } else {
                        throw new DefinitionOverrideException("Already existing definition for " + eyd3oxazgv.eyd3OXAZgV() + " at " + str);
                    }
                }
                oOOO0O0O.oOOOO0O0.Wja3o2vx62 BsUTWEAMAI2 = this._koin.BsUTWEAMAI();
                StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0("(+) index '", str, "' -> '");
                OooOOO02.append(eyd3oxazgv.eyd3OXAZgV());
                OooOOO02.append('\'');
                BsUTWEAMAI2.HISPj7KHQ7(OooOOO02.toString());
                this._instances.put(str, eyd3oxazgv);
            }
            for (org.koin.core.instance.HISPj7KHQ7 hISPj7KHQ72 : hISPj7KHQ7.HISPj7KHQ7()) {
                this.eagerInstances.put(Integer.valueOf(hISPj7KHQ72.hashCode()), hISPj7KHQ72);
            }
        }
    }
}
