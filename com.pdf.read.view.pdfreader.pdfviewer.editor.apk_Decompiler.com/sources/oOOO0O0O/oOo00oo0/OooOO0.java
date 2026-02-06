package oOOO0O0O.oOo00Oo0;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ping.comed.collect.ImmutableMap;
import java.util.Set;

public abstract class OooOO0 extends C9824o0000OoO {
    private final ImmutableMap<Object, Integer> keyIndex;

    public OooOO0(ImmutableMap immutableMap) {
        this.keyIndex = immutableMap;
    }

    public final Set HISPj7KHQ7() {
        return new OooO(this, 0);
    }

    public abstract Object OyIbF7L6XB(int i, Object obj);

    public final Object R7N8DF4OVS(int i) {
        return this.keyIndex.keySet().asList().get(i);
    }

    public abstract Object SJowARcXwM(int i);

    public abstract String cWbN6pumKk();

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
        return SJowARcXwM(num.intValue());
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
            return OyIbF7L6XB(num.intValue(), obj2);
        }
        throw new IllegalArgumentException(cWbN6pumKk() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + obj + " not in " + this.keyIndex.keySet());
    }

    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final int size() {
        return this.keyIndex.size();
    }
}
