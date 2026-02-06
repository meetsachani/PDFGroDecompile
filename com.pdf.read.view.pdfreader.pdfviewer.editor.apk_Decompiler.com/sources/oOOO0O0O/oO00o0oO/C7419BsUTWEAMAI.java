package oOOO0O0O.oO00o0Oo;

import java.util.Map;

/* renamed from: oOOO0O0O.oO00o0Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7419BsUTWEAMAI implements Map.Entry {
    private final int keyIdx;
    public final /* synthetic */ C7422R7N8DF4OVS o0000OO0;

    public C7419BsUTWEAMAI(C7422R7N8DF4OVS r7n8df4ovs, int i) {
        this.o0000OO0 = r7n8df4ovs;
        this.keyIdx = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7419BsUTWEAMAI)) {
            return false;
        }
        C7419BsUTWEAMAI bsUTWEAMAI = (C7419BsUTWEAMAI) obj;
        return getKey().equals(bsUTWEAMAI.getKey()) && getValue().equals(bsUTWEAMAI.getValue());
    }

    public final Object getKey() {
        return this.o0000OO0.mapArr[this.keyIdx];
    }

    public final Object getValue() {
        return this.o0000OO0.mapArr[this.keyIdx + 1];
    }

    public final int hashCode() {
        return getKey().hashCode();
    }

    public final Object setValue(Object obj) {
        if (obj != null) {
            Object value = getValue();
            this.o0000OO0.mapArr[this.keyIdx + 1] = obj;
            return value;
        }
        throw new NullPointerException("Key or value must not be null.");
    }
}
