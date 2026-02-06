package oOOO0O0O.BsUTWEAMAI;

import com.ironsource.d9;
import java.util.Iterator;
import java.util.WeakHashMap;

public class BsUTWEAMAI implements Iterable {
    private eyd3OXAZgV a;

    /* renamed from: b  reason: collision with root package name */
    private eyd3OXAZgV f3617b;
    private WeakHashMap<Object, Boolean> c = new WeakHashMap<>();
    private int d = 0;

    public final int HISPj7KHQ7() {
        return this.d;
    }

    public final DxDJysLV5r Wja3o2vx62() {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this);
        this.c.put(dxDJysLV5r, Boolean.FALSE);
        return dxDJysLV5r;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        if (this.d != bsUTWEAMAI.d) {
            return false;
        }
        iterator();
        bsUTWEAMAI.iterator();
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.Iterator, java.lang.Object] */
    public final Iterator iterator() {
        ? obj = new Object();
        this.c.put(obj, Boolean.FALSE);
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(d9.i.d);
        iterator();
        sb.append(d9.i.e);
        return sb.toString();
    }
}
