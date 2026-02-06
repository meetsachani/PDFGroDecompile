package oOOO0O0O.o00oO0o;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class o00000 implements Iterable, C8271HISPj7KHQ7 {
    private final Iterable<Object> compositionGroups = this;
    private final C3063o000000o identityPath;
    private final Object key;
    private final int parent;
    private final C3026OooOoo0 sourceInformation;
    private final o00O0O table;

    public o00000(o00O0O o00o0o, int i, C3026OooOoo0 oooOoo0, C3054Oooooo0 oooooo0) {
        this.table = o00o0o;
        this.parent = i;
        this.identityPath = oooooo0;
        this.key = Integer.valueOf(oooOoo0.DxDJysLV5r());
    }

    public final Iterator iterator() {
        return new o000000O(this.table, this.parent, this.sourceInformation, this.identityPath);
    }
}
