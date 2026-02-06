package oOOO0O0O.oO0oO0O0;

import com.ironsource.dc;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8270DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0O0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8223BsUTWEAMAI implements Map.Entry, C8270DxDJysLV5r {
    private final int expectedModCount;
    private final int index;
    @NotNull
    private final MapBuilder<Object, Object> map;

    public C8223BsUTWEAMAI(MapBuilder mapBuilder, int i) {
        C8255OooO0o0.OooOOO0(mapBuilder, "map");
        this.map = mapBuilder;
        this.index = i;
        this.expectedModCount = mapBuilder.modCount;
    }

    public final void HISPj7KHQ7() {
        if (this.map.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return C8255OooO0o0.OooO0o(entry.getKey(), getKey()) && C8255OooO0o0.OooO0o(entry.getValue(), getValue());
        }
    }

    public final Object getKey() {
        HISPj7KHQ7();
        return this.map.keysArray[this.index];
    }

    public final Object getValue() {
        HISPj7KHQ7();
        Object[] access$getValuesArray$p = this.map.valuesArray;
        C8255OooO0o0.OooOO0(access$getValuesArray$p);
        return access$getValuesArray$p[this.index];
    }

    public final int hashCode() {
        Object key = getKey();
        int i = 0;
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        if (value != null) {
            i = value.hashCode();
        }
        return hashCode ^ i;
    }

    public final Object setValue(Object obj) {
        HISPj7KHQ7();
        this.map.checkIsMutable$kotlin_stdlib();
        Object[] access$allocateValuesArray = this.map.allocateValuesArray();
        int i = this.index;
        Object obj2 = access$allocateValuesArray[i];
        access$allocateValuesArray[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append(dc.T);
        sb.append(getValue());
        return sb.toString();
    }
}
