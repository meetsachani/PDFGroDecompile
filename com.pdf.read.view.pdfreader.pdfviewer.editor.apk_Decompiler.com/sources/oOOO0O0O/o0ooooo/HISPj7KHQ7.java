package oOOO0O0O.o0ooOOo;

import java.util.List;
import oOOO0O0O.oO0oO0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends cWbN6pumKk implements Wja3o2vx62 {
    private int _size;
    private final int fromIndex;
    private final Wja3o2vx62 source;
    private final int toIndex;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, int i, int i2) {
        this.source = wja3o2vx62;
        this.fromIndex = i;
        this.toIndex = i2;
        C8255OooO0o0.OooOOOo(i, i2, wja3o2vx62.size());
        this._size = i2 - i;
    }

    public final Object get(int i) {
        C8255OooO0o0.OooO0oo(i, this._size);
        return this.source.get(this.fromIndex + i);
    }

    public final int getSize() {
        return this._size;
    }

    public final List subList(int i, int i2) {
        C8255OooO0o0.OooOOOo(i, i2, this._size);
        Wja3o2vx62 wja3o2vx62 = this.source;
        int i3 = this.fromIndex;
        return new HISPj7KHQ7(wja3o2vx62, i + i3, i3 + i2);
    }
}
