package oOOO0O0O.oO0oOO0O;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oO0oOO0O.OooO  reason: case insensitive filesystem */
public final class C8249OooO {
    private final ArrayList<Object> list;

    public C8249OooO(int i) {
        this.list = new ArrayList<>(i);
    }

    public final Object[] DxDJysLV5r(Object[] objArr) {
        return this.list.toArray(objArr);
    }

    public final void HISPj7KHQ7(Object obj) {
        this.list.add(obj);
    }

    public final void Wja3o2vx62(Object obj) {
        if (obj != null) {
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                if (objArr.length > 0) {
                    ArrayList<Object> arrayList = this.list;
                    arrayList.ensureCapacity(arrayList.size() + objArr.length);
                    Collections.addAll(this.list, objArr);
                }
            } else if (obj instanceof Collection) {
                this.list.addAll((Collection) obj);
            } else if (obj instanceof Iterable) {
                for (Object add : (Iterable) obj) {
                    this.list.add(add);
                }
            } else if (obj instanceof Iterator) {
                Iterator it2 = (Iterator) obj;
                while (it2.hasNext()) {
                    this.list.add(it2.next());
                }
            } else {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
        }
    }

    public final int eyd3OXAZgV() {
        return this.list.size();
    }
}
