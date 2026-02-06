package oOOO0O0O.o0Ooo;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public abstract class o000O0Oo extends AbstractMap {
    private transient Set<Map.Entry<Object, Object>> entrySet;
    private transient Set<Object> keySet;
    private transient Collection<Object> values;

    public Collection BsUTWEAMAI() {
        return new o000O0((Map) this);
    }

    public Set DxDJysLV5r() {
        return new C5234o0000Ooo((Map) this);
    }

    public abstract Set HISPj7KHQ7();

    public final Set entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<Object, Object>> HISPj7KHQ7 = HISPj7KHQ7();
        this.entrySet = HISPj7KHQ7;
        return HISPj7KHQ7;
    }

    public Set keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> DxDJysLV5r = DxDJysLV5r();
        this.keySet = DxDJysLV5r;
        return DxDJysLV5r;
    }

    public final Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> BsUTWEAMAI = BsUTWEAMAI();
        this.values = BsUTWEAMAI;
        return BsUTWEAMAI;
    }
}
