package oOOO0O0O.o0Ooo;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class OooOOO0 extends C5256o000OoO {
    private final ImmutableMap<Object, Integer> keyIndex;

    public OooOOO0(ImmutableMap immutableMap) {
        this.keyIndex = immutableMap;
    }

    public final Object BsUTWEAMAI(int i) {
        return this.keyIndex.keySet().asList().get(i);
    }

    public final OooOO0O DxDJysLV5r(int i) {
        C5505OooOOO0.OoooO0(i, this.keyIndex.size());
        return new OooOO0O(this, i);
    }

    public final Iterator HISPj7KHQ7() {
        return new C5176OooOO0o(this, this.keyIndex.size(), 0);
    }

    public abstract String R7N8DF4OVS();

    public abstract Object SJowARcXwM(int i, Object obj);

    public abstract Object cWbN6pumKk(int i);

    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final boolean containsKey(Object obj) {
        return this.keyIndex.containsKey(obj);
    }

    public final Object get(Object obj) {
        Integer num = this.keyIndex.get(obj);
        if (num == null) {
            return null;
        }
        return cWbN6pumKk(num.intValue());
    }

    public final boolean isEmpty() {
        return this.keyIndex.isEmpty();
    }

    public final Set keySet() {
        return this.keyIndex.keySet();
    }

    public Object put(Object obj, Object obj2) {
        Integer num = this.keyIndex.get(obj);
        if (num != null) {
            return SJowARcXwM(num.intValue(), obj2);
        }
        throw new IllegalArgumentException(R7N8DF4OVS() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + obj + " not in " + this.keyIndex.keySet());
    }

    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final int size() {
        return this.keyIndex.size();
    }
}
