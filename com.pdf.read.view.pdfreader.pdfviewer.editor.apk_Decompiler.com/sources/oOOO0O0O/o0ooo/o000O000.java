package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public abstract class o000O000 extends C5270o000o0Oo {
    public final /* synthetic */ int o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o000O000(int i) {
        super(0);
        this.o0000OO = i;
    }

    public abstract Map HISPj7KHQ7();

    public abstract o000OOO Wja3o2vx62();

    public final void clear() {
        switch (this.o0000OO) {
            case 0:
                HISPj7KHQ7().clear();
                return;
            case 1:
                Wja3o2vx62().clear();
                return;
            default:
                Wja3o2vx62().clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OO) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object OooOOo = C4924OoooOoO.OooOOo(key, HISPj7KHQ7());
                if (C4651Wja3o2vx62.OooOo00(OooOOo, entry.getValue())) {
                    return OooOOo != null || HISPj7KHQ7().containsKey(key);
                }
                return false;
            case 1:
                return Wja3o2vx62().contains(obj);
            default:
                if (!(obj instanceof C5250o000OO0o)) {
                    return false;
                }
                C5250o000OO0o o000oo0o = (C5250o000OO0o) obj;
                return o000oo0o.getCount() > 0 && Wja3o2vx62().count(o000oo0o.getElement()) == o000oo0o.getCount();
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.o0000OO) {
            case 1:
                return Wja3o2vx62().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public boolean isEmpty() {
        switch (this.o0000OO) {
            case 0:
                return HISPj7KHQ7().isEmpty();
            case 1:
                return Wja3o2vx62().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO) {
            case 0:
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                return HISPj7KHQ7().keySet().remove(((Map.Entry) obj).getKey());
            case 1:
                return Wja3o2vx62().remove(obj, Integer.MAX_VALUE) > 0;
            default:
                if (!(obj instanceof C5250o000OO0o)) {
                    return false;
                }
                C5250o000OO0o o000oo0o = (C5250o000OO0o) obj;
                Object element = o000oo0o.getElement();
                int count = o000oo0o.getCount();
                if (count != 0) {
                    return Wja3o2vx62().setCount(element, count, 0);
                }
                return false;
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OO) {
            case 0:
                try {
                    collection.getClass();
                    return C4924OoooOoO.OooOOOO(this, collection);
                } catch (UnsupportedOperationException unused) {
                    return C4924OoooOoO.OooOOOo(this, collection.iterator());
                }
            default:
                return super.removeAll(collection);
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OO) {
            case 0:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet(C4924OoooOoO.OyIbF7L6XB(collection.size()));
                    for (Object next : collection) {
                        if (contains(next) && (next instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) next).getKey());
                        }
                    }
                    return HISPj7KHQ7().keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    public int size() {
        switch (this.o0000OO) {
            case 0:
                return HISPj7KHQ7().size();
            default:
                return Wja3o2vx62().entrySet().size();
        }
    }
}
