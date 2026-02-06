package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import oOOO0O0O.oO0oO0.OooO0OO;

public final class OyIbF7L6XB extends OooO0OO {
    private final BsUTWEAMAI builder;

    public OyIbF7L6XB(BsUTWEAMAI bsUTWEAMAI) {
        this.builder = bsUTWEAMAI;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.builder.clear();
    }

    public final boolean contains(Object obj) {
        return this.builder.containsKey(obj);
    }

    public final int getSize() {
        return this.builder.BsUTWEAMAI();
    }

    public final Iterator iterator() {
        BsUTWEAMAI bsUTWEAMAI = this.builder;
        OooO[] oooOArr = new OooO[8];
        for (int i = 0; i < 8; i++) {
            oooOArr[i] = new OooOO0(1);
        }
        return new R7N8DF4OVS(bsUTWEAMAI, oooOArr);
    }

    public final boolean remove(Object obj) {
        if (!this.builder.containsKey(obj)) {
            return false;
        }
        this.builder.remove(obj);
        return true;
    }
}
