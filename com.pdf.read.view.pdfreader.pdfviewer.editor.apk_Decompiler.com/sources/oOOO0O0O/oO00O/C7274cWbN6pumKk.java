package oOOO0O0O.oO00O;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oO00O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7274cWbN6pumKk implements Iterator {
    private C7260OooO00o currentFieldInfo;
    private boolean isComputed;
    private boolean isRemoved;
    private C7260OooO00o nextFieldInfo;
    private Object nextFieldValue;
    private int nextKeyIndex = -1;
    public final /* synthetic */ C7270OyIbF7L6XB o0000OO0;

    public C7274cWbN6pumKk(C7270OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
    }

    public final boolean hasNext() {
        if (!this.isComputed) {
            this.isComputed = true;
            Object obj = null;
            while (true) {
                this.nextFieldValue = obj;
                if (obj != null) {
                    break;
                }
                int i = this.nextKeyIndex + 1;
                this.nextKeyIndex = i;
                C7270OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
                if (i >= oyIbF7L6XB.o0000OO0.HISPj7KHQ7.size()) {
                    break;
                }
                C7257DxDJysLV5r dxDJysLV5r = oyIbF7L6XB.o0000OO0;
                C7260OooO00o HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7((String) dxDJysLV5r.HISPj7KHQ7.get(this.nextKeyIndex));
                this.nextFieldInfo = HISPj7KHQ7;
                obj = HISPj7KHQ7.eyd3OXAZgV(oyIbF7L6XB.o0000OO);
            }
        }
        return this.nextFieldValue != null;
    }

    public final Object next() {
        if (hasNext()) {
            C7260OooO00o oooO00o = this.nextFieldInfo;
            this.currentFieldInfo = oooO00o;
            Object obj = this.nextFieldValue;
            this.isComputed = false;
            this.isRemoved = false;
            this.nextFieldInfo = null;
            this.nextFieldValue = null;
            return new C7271R7N8DF4OVS(this.o0000OO0, oooO00o, obj);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C7260OooO00o oooO00o = this.currentFieldInfo;
        if (oooO00o == null || this.isRemoved) {
            throw new IllegalStateException();
        }
        this.isRemoved = true;
        oooO00o.cWbN6pumKk(this.o0000OO0.o0000OO, (Object) null);
    }
}
