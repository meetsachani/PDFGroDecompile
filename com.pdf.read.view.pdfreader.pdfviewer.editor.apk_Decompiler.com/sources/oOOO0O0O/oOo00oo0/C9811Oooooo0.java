package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooooo0  reason: case insensitive filesystem */
public abstract class C9811Oooooo0 extends C9852o000OooO {
    public final C9852o000OooO o0000OO;
    public Object o0000OO0 = null;
    public Iterator o0000OOO = o0OOO0o.HISPj7KHQ7;

    public C9811Oooooo0(ImmutableMultimap immutableMultimap) {
        this.o0000OO = immutableMultimap.asMap().entrySet().iterator();
    }

    public abstract Object HISPj7KHQ7(Object obj, Object obj2);

    public final boolean hasNext() {
        return this.o0000OO.hasNext() || this.o0000OOO.hasNext();
    }

    public final Object next() {
        if (!this.o0000OOO.hasNext()) {
            Map.Entry entry = (Map.Entry) this.o0000OO.next();
            this.o0000OO0 = entry.getKey();
            this.o0000OOO = ((Collection) entry.getValue()).iterator();
        }
        return HISPj7KHQ7(this.o0000OO0, this.o0000OOO.next());
    }
}
