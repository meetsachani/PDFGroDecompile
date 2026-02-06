package oOOO0O0O.o0Ooo;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public class C5169BsUTWEAMAI extends AbstractCollection {
    public final /* synthetic */ C5223cWbN6pumKk o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5169BsUTWEAMAI(C5223cWbN6pumKk cwbn6pumkk, int i) {
        this.o0000OO0 = i;
        this.o0000OO = cwbn6pumkk;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.clear();
                return;
            default:
                this.o0000OO.clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.o0000OO.containsEntry(entry.getKey(), entry.getValue());
            default:
                return this.o0000OO.containsValue(obj);
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.entryIterator();
            default:
                return this.o0000OO.valueIterator();
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.o0000OO.remove(entry.getKey(), entry.getValue());
            default:
                return super.remove(obj);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.size();
            default:
                return this.o0000OO.size();
        }
    }
}
