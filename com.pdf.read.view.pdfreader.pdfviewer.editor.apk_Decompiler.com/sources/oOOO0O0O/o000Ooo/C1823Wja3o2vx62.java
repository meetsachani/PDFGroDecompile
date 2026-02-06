package oOOO0O0O.o000ooo;

import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.Violation;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1823Wja3o2vx62 {
    public static final C1823Wja3o2vx62 HISPj7KHQ7 = new C1823Wja3o2vx62(EmptySet.INSTANCE, HISPj7KHQ7.BsUTWEAMAI());
    private final Set<FragmentStrictMode$Flag> flags;
    private final C1822HISPj7KHQ7 listener;
    private final Map<String, Set<Class<? extends Violation>>> mAllowedViolations;

    public C1823Wja3o2vx62(Set set, Map map) {
        C8255OooO0o0.OooOOO0(set, "flags");
        this.flags = set;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
        }
        this.mAllowedViolations = linkedHashMap;
    }

    public final Set HISPj7KHQ7() {
        return this.flags;
    }

    public final Map Wja3o2vx62() {
        return this.mAllowedViolations;
    }
}
