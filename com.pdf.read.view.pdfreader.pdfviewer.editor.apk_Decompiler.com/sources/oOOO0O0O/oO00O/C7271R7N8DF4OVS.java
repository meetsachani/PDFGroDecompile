package oOOO0O0O.oO00O;

import java.util.Map;

/* renamed from: oOOO0O0O.oO00O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7271R7N8DF4OVS implements Map.Entry {
    private final C7260OooO00o fieldInfo;
    private Object fieldValue;
    public final /* synthetic */ C7270OyIbF7L6XB o0000OO0;

    public C7271R7N8DF4OVS(C7270OyIbF7L6XB oyIbF7L6XB, C7260OooO00o oooO00o, Object obj) {
        this.o0000OO0 = oyIbF7L6XB;
        this.fieldInfo = oooO00o;
        obj.getClass();
        this.fieldValue = obj;
    }

    /* renamed from: HISPj7KHQ7 */
    public final String getKey() {
        String Wja3o2vx62 = this.fieldInfo.Wja3o2vx62();
        return this.o0000OO0.o0000OO0.Wja3o2vx62() ? Wja3o2vx62.toLowerCase() : Wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return getKey().equals(entry.getKey()) && this.fieldValue.equals(entry.getValue());
    }

    public final Object getValue() {
        return this.fieldValue;
    }

    public final int hashCode() {
        return getKey().hashCode() ^ this.fieldValue.hashCode();
    }

    public final Object setValue(Object obj) {
        Object obj2 = this.fieldValue;
        obj.getClass();
        this.fieldValue = obj;
        this.fieldInfo.cWbN6pumKk(this.o0000OO0.o0000OO, obj);
        return obj2;
    }
}
