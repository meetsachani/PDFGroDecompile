package oOOO0O0O.o0O0o0;

import com.d.a.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public final class HISPj7KHQ7 implements Iterator {
    public final /* synthetic */ Iterator o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(Iterator it2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = it2;
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.hasNext();
            case 1:
                return this.o0000OO.hasNext();
            default:
                return this.o0000OO.hasNext();
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                return (g) this.o0000OO.next();
            case 1:
                return this.o0000OO.next();
            default:
                return (Collection) ((Map.Entry) this.o0000OO.next()).getValue();
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException("remove() is not allowed due to the internal contraints");
            default:
                this.o0000OO.remove();
                return;
        }
    }
}
