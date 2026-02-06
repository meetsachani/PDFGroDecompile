package oOOO0O0O.o000000;

import java.util.ConcurrentModificationException;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8270DxDJysLV5r;

public final class OooOOOO implements Map.Entry, C8270DxDJysLV5r {
    private final Object key;
    public final /* synthetic */ C1072OooOOOo o0000OO0;
    private Object value;

    public OooOOOO(C1072OooOOOo oooOOOo) {
        this.o0000OO0 = oooOOOo;
        Map.Entry BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        C8255OooO0o0.OooOO0(BsUTWEAMAI);
        this.key = BsUTWEAMAI.getKey();
        Map.Entry BsUTWEAMAI2 = oooOOOo.BsUTWEAMAI();
        C8255OooO0o0.OooOO0(BsUTWEAMAI2);
        this.value = BsUTWEAMAI2.getValue();
    }

    public final Object getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this.value;
    }

    public final Object setValue(Object obj) {
        C1072OooOOOo oooOOOo = this.o0000OO0;
        if (oooOOOo.R7N8DF4OVS().HISPj7KHQ7().SJowARcXwM() == oooOOOo.modification) {
            Object obj2 = this.value;
            oooOOOo.R7N8DF4OVS().put(this.key, obj);
            this.value = obj;
            return obj2;
        }
        throw new ConcurrentModificationException();
    }
}
