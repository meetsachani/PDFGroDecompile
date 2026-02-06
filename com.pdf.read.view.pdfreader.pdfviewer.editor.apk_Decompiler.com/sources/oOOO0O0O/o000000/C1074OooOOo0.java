package oOOO0O0O.o000000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* renamed from: oOOO0O0O.o000000.OooOOo0  reason: case insensitive filesystem */
public abstract class C1074OooOOo0 {
    private Map.Entry<Object, Object> current;
    private final Iterator<Map.Entry<Object, Object>> iterator;
    private final OooO map;
    /* access modifiers changed from: private */
    public int modification;
    private Map.Entry<Object, Object> next;

    public C1074OooOOo0(OooO oooO, Iterator it2) {
        this.map = oooO;
        this.iterator = it2;
        this.modification = oooO.HISPj7KHQ7().SJowARcXwM();
        DxDJysLV5r();
    }

    public final Map.Entry BsUTWEAMAI() {
        return this.current;
    }

    public final void DxDJysLV5r() {
        this.current = this.next;
        this.next = this.iterator.hasNext() ? this.iterator.next() : null;
    }

    public final OooO R7N8DF4OVS() {
        return this.map;
    }

    public final Map.Entry cWbN6pumKk() {
        return this.next;
    }

    public final boolean hasNext() {
        return this.next != null;
    }

    public final void remove() {
        if (this.map.HISPj7KHQ7().SJowARcXwM() == this.modification) {
            Map.Entry<Object, Object> entry = this.current;
            if (entry != null) {
                this.map.remove(entry.getKey());
                this.current = null;
                Unit unit = Unit.INSTANCE;
                this.modification = this.map.HISPj7KHQ7().SJowARcXwM();
                return;
            }
            throw new IllegalStateException();
        }
        throw new ConcurrentModificationException();
    }
}
