package androidx.datastore.preferences.core;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.o000o0oo.C1644HISPj7KHQ7;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends C1643DxDJysLV5r {
    private final C1644HISPj7KHQ7 frozen;
    private final Map<C1646Wja3o2vx62, Object> preferencesMap;

    public HISPj7KHQ7(Map map, boolean z) {
        C8255OooO0o0.OooOOO0(map, "preferencesMap");
        this.preferencesMap = map;
        this.frozen = new C1644HISPj7KHQ7(z);
    }

    public final void BsUTWEAMAI() {
        this.frozen.Wja3o2vx62();
    }

    public final void DxDJysLV5r() {
        eyd3OXAZgV();
        this.preferencesMap.clear();
    }

    public final Map HISPj7KHQ7() {
        Pair pair;
        Iterable<Map.Entry> entrySet = this.preferencesMap.entrySet();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(entrySet, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                pair = new Pair(key, copyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C8255OooO0o0.OooOO0o(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    public final void R7N8DF4OVS(C1646Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "key");
        eyd3OXAZgV();
        this.preferencesMap.remove(wja3o2vx62);
    }

    public final Object Wja3o2vx62(C1646Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "key");
        Object obj = this.preferencesMap.get(wja3o2vx62);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void cWbN6pumKk(C1646Wja3o2vx62 wja3o2vx62, Object obj) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "key");
        eyd3OXAZgV();
        if (obj == null) {
            R7N8DF4OVS(wja3o2vx62);
        } else if (obj instanceof Set) {
            Map<C1646Wja3o2vx62, Object> map = this.preferencesMap;
            Set unmodifiableSet = Collections.unmodifiableSet(OooOO0.o000OoO((Set) obj));
            C8255OooO0o0.OooOO0o(unmodifiableSet, "unmodifiableSet(set.toSet())");
            map.put(wja3o2vx62, unmodifiableSet);
        } else if (obj instanceof byte[]) {
            Map<C1646Wja3o2vx62, Object> map2 = this.preferencesMap;
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
            map2.put(wja3o2vx62, copyOf);
        } else {
            this.preferencesMap.put(wja3o2vx62, obj);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0067 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.preferences.core.HISPj7KHQ7
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            androidx.datastore.preferences.core.HISPj7KHQ7 r6 = (androidx.datastore.preferences.core.HISPj7KHQ7) r6
            java.util.Map<oOOO0O0O.o000o0oo.Wja3o2vx62, java.lang.Object> r0 = r6.preferencesMap
            java.util.Map<oOOO0O0O.o000o0oo.Wja3o2vx62, java.lang.Object> r2 = r5.preferencesMap
            r3 = 1
            if (r0 != r2) goto L_0x0010
            return r3
        L_0x0010:
            int r0 = r0.size()
            java.util.Map<oOOO0O0O.o000o0oo.Wja3o2vx62, java.lang.Object> r2 = r5.preferencesMap
            int r2 = r2.size()
            if (r0 == r2) goto L_0x001d
            return r1
        L_0x001d:
            java.util.Map<oOOO0O0O.o000o0oo.Wja3o2vx62, java.lang.Object> r6 = r6.preferencesMap
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L_0x0027
        L_0x0025:
            r1 = r3
            goto L_0x0067
        L_0x0027:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x002f:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0025
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map<oOOO0O0O.o000o0oo.Wja3o2vx62, java.lang.Object> r2 = r5.preferencesMap
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L_0x0064
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L_0x005f
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L_0x0064
            byte[] r0 = (byte[]) r0
            byte[] r2 = (byte[]) r2
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 == 0) goto L_0x0064
            r0 = r3
            goto L_0x0065
        L_0x005f:
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            goto L_0x0065
        L_0x0064:
            r0 = r1
        L_0x0065:
            if (r0 != 0) goto L_0x002f
        L_0x0067:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.core.HISPj7KHQ7.equals(java.lang.Object):boolean");
    }

    public final void eyd3OXAZgV() {
        if (!(!this.frozen.HISPj7KHQ7())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public final int hashCode() {
        int i = 0;
        for (Map.Entry value : this.preferencesMap.entrySet()) {
            Object value2 = value.getValue();
            i += value2 instanceof byte[] ? Arrays.hashCode((byte[]) value2) : value2.hashCode();
        }
        return i;
    }

    public final String toString() {
        return OooOO0.o0000O0O(this.preferencesMap.entrySet(), ",\n", "{\n", "\n}", MutablePreferences$toString$1.INSTANCE, 24);
    }

    public /* synthetic */ HISPj7KHQ7(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
