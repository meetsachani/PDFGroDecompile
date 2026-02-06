package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.R7N8DF4OVS;
import com.ironsource.d9;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOoO0  reason: case insensitive filesystem */
public final class C5425OooOoO0 implements Map.Entry {
    public Object o0000OO;
    public final Object o0000OO0;
    public final /* synthetic */ R7N8DF4OVS o0000OOO;

    public C5425OooOoO0(R7N8DF4OVS r7n8df4ovs, Object obj, Object obj2) {
        this.o0000OOO = r7n8df4ovs;
        this.o0000OO0 = obj;
        this.o0000OO = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.o0000OO0.equals(entry.getKey()) && this.o0000OO.equals(entry.getValue());
    }

    public final Object getKey() {
        return this.o0000OO0;
    }

    public final Object getValue() {
        return this.o0000OO;
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode() ^ this.o0000OO.hashCode();
    }

    public final Object setValue(Object obj) {
        Object put = this.o0000OOO.put(this.o0000OO0, obj);
        this.o0000OO = obj;
        return put;
    }

    public final String toString() {
        return this.o0000OO0 + d9.i.f4696b + this.o0000OO;
    }
}
