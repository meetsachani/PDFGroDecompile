package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6967OooOO0o;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

public class R7N8DF4OVS extends AbstractCollection {
    public final /* synthetic */ C6967OooOO0o o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ R7N8DF4OVS(C6967OooOO0o oooOO0o, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooOO0o;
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
