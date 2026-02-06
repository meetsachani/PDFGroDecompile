package oOOO0O0O.o0o00oo0;

import java.util.Map;

/* renamed from: oOOO0O0O.o0o00oo0.Ooooo00  reason: case insensitive filesystem */
public final class C6151Ooooo00 implements Map.Entry {
    private Map.Entry<Object, C6153OooooO0> entry;

    public C6153OooooO0 getField() {
        return this.entry.getValue();
    }

    public Object getKey() {
        return this.entry.getKey();
    }

    public Object getValue() {
        C6153OooooO0 value = this.entry.getValue();
        if (value == null) {
            return null;
        }
        return value.getValue();
    }

    public Object setValue(Object obj) {
        if (obj instanceof o0O0O00) {
            return this.entry.getValue().setValue((o0O0O00) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    private C6151Ooooo00(Map.Entry<Object, C6153OooooO0> entry2) {
        this.entry = entry2;
    }
}
