package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oO0.OooO0OO;

public final class cWbN6pumKk extends OooO0OO {
    private final BsUTWEAMAI builder;

    public cWbN6pumKk(BsUTWEAMAI bsUTWEAMAI) {
        this.builder = bsUTWEAMAI;
    }

    public final boolean DxDJysLV5r(Map.Entry entry) {
        return this.builder.remove(entry.getKey(), entry.getValue());
    }

    public final boolean HISPj7KHQ7(Map.Entry entry) {
        Object obj = this.builder.get(entry.getKey());
        return obj != null ? obj.equals(entry.getValue()) : entry.getValue() == null && this.builder.containsKey(entry.getKey());
    }

    public final boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.builder.clear();
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
            return false;
        }
        return HISPj7KHQ7(entry);
    }

    public final int getSize() {
        return this.builder.BsUTWEAMAI();
    }

    public final Iterator iterator() {
        return new SJowARcXwM(this.builder);
    }

    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!((entry instanceof Object ? entry : null) instanceof Map.Entry)) {
            return false;
        }
        return DxDJysLV5r(entry);
    }
}
