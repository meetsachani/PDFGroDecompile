package oOOO0O0O.o000oOoo;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: oOOO0O0O.o000oOoo.o00Oo0  reason: case insensitive filesystem */
public abstract class C1742o00Oo0 extends AbstractMap {
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    public List<C1748o0OoOo0> entryList = Collections.emptyList();
    private boolean isImmutable;
    private volatile C1733Ooooooo lazyDescendingEntrySet;
    private volatile C1741o00O0O lazyEntrySet;
    /* access modifiers changed from: private */
    public Map<Comparable<Object>, Object> overflowEntries = Collections.emptyMap();
    private Map<Comparable<Object>, Object> overflowEntriesDescending = Collections.emptyMap();

    public final int BsUTWEAMAI(Comparable comparable) {
        int i;
        int size = this.entryList.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(this.entryList.get(i2).HISPj7KHQ7());
            if (compareTo > 0) {
                i = size + 1;
                return -i;
            } else if (compareTo == 0) {
                return i2;
            }
        }
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo(this.entryList.get(i4).HISPj7KHQ7());
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else if (compareTo2 <= 0) {
                return i4;
            } else {
                i3 = i4 + 1;
            }
        }
        i = i3 + 1;
        return -i;
    }

    public final SortedMap OooO00o() {
        R7N8DF4OVS();
        if (this.overflowEntries.isEmpty() && !(this.overflowEntries instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.overflowEntries = treeMap;
            this.overflowEntriesDescending = treeMap.descendingMap();
        }
        return (SortedMap) this.overflowEntries;
    }

    public final boolean OooO0O0() {
        return this.isImmutable;
    }

    public void OooO0OO() {
        if (!this.isImmutable) {
            this.overflowEntries = this.overflowEntries.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.overflowEntries);
            this.overflowEntriesDescending = this.overflowEntriesDescending.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.overflowEntriesDescending);
            this.isImmutable = true;
        }
    }

    public final Object OooO0Oo(Comparable comparable, Object obj) {
        R7N8DF4OVS();
        int BsUTWEAMAI = BsUTWEAMAI(comparable);
        if (BsUTWEAMAI >= 0) {
            return this.entryList.get(BsUTWEAMAI).setValue(obj);
        }
        R7N8DF4OVS();
        if (this.entryList.isEmpty() && !(this.entryList instanceof ArrayList)) {
            this.entryList = new ArrayList(16);
        }
        int i = -(BsUTWEAMAI + 1);
        if (i >= 16) {
            return OooO00o().put(comparable, obj);
        }
        if (this.entryList.size() == 16) {
            C1748o0OoOo0 remove = this.entryList.remove(15);
            OooO00o().put(remove.HISPj7KHQ7(), remove.getValue());
        }
        this.entryList.add(i, new C1748o0OoOo0(this, comparable, obj));
        return null;
    }

    public final Object OooO0o0(int i) {
        R7N8DF4OVS();
        Object value = this.entryList.remove(i).getValue();
        if (!this.overflowEntries.isEmpty()) {
            Iterator it2 = OooO00o().entrySet().iterator();
            List<C1748o0OoOo0> list = this.entryList;
            Map.Entry entry = (Map.Entry) it2.next();
            list.add(new C1748o0OoOo0(this, (Comparable) entry.getKey(), entry.getValue()));
            it2.remove();
        }
        return value;
    }

    public final Set OyIbF7L6XB() {
        return this.overflowEntries.isEmpty() ? Collections.emptySet() : this.overflowEntries.entrySet();
    }

    public final void R7N8DF4OVS() {
        if (this.isImmutable) {
            throw new UnsupportedOperationException();
        }
    }

    public final int SJowARcXwM() {
        return this.entryList.size();
    }

    public final Map.Entry cWbN6pumKk(int i) {
        return this.entryList.get(i);
    }

    public final void clear() {
        R7N8DF4OVS();
        if (!this.entryList.isEmpty()) {
            this.entryList.clear();
        }
        if (!this.overflowEntries.isEmpty()) {
            this.overflowEntries.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return BsUTWEAMAI(comparable) >= 0 || this.overflowEntries.containsKey(comparable);
    }

    public final Set entrySet() {
        if (this.lazyEntrySet == null) {
            this.lazyEntrySet = new C1741o00O0O(this);
        }
        return this.lazyEntrySet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1742o00Oo0)) {
            return super.equals(obj);
        }
        C1742o00Oo0 o00oo0 = (C1742o00Oo0) obj;
        int size = size();
        if (size != o00oo0.size()) {
            return false;
        }
        int size2 = this.entryList.size();
        if (size2 != o00oo0.entryList.size()) {
            return entrySet().equals(o00oo0.entrySet());
        }
        for (int i = 0; i < size2; i++) {
            if (!cWbN6pumKk(i).equals(o00oo0.cWbN6pumKk(i))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.overflowEntries.equals(o00oo0.overflowEntries);
        }
        return true;
    }

    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int BsUTWEAMAI = BsUTWEAMAI(comparable);
        return BsUTWEAMAI >= 0 ? this.entryList.get(BsUTWEAMAI).getValue() : this.overflowEntries.get(comparable);
    }

    public final int hashCode() {
        int size = this.entryList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.entryList.get(i2).hashCode();
        }
        return this.overflowEntries.size() > 0 ? i + this.overflowEntries.hashCode() : i;
    }

    public final Object remove(Object obj) {
        R7N8DF4OVS();
        Comparable comparable = (Comparable) obj;
        int BsUTWEAMAI = BsUTWEAMAI(comparable);
        if (BsUTWEAMAI >= 0) {
            return OooO0o0(BsUTWEAMAI);
        }
        if (this.overflowEntries.isEmpty()) {
            return null;
        }
        return this.overflowEntries.remove(comparable);
    }

    public final int size() {
        return this.overflowEntries.size() + this.entryList.size();
    }
}
