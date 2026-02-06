package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6997OoooOOo;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000Oo  reason: case insensitive filesystem */
public abstract class C9822o0000Oo extends C5270o000o0Oo {
    public final /* synthetic */ int o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9822o0000Oo(int i) {
        super(2);
        this.o0000OO = i;
    }

    public abstract Map HISPj7KHQ7();

    public abstract o000 Wja3o2vx62();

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
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object SJowARcXwM = C6997OoooOOo.SJowARcXwM(key, HISPj7KHQ7());
                    return C9591OooOO0o.OooO0oo(SJowARcXwM, entry.getValue()) && (SJowARcXwM != null || HISPj7KHQ7().containsKey(key));
                }
            case 1:
                return Wja3o2vx62().contains(obj);
            default:
                if (!(obj instanceof C9836o0000ooO)) {
                    return false;
                }
                C9836o0000ooO o0000ooo = (C9836o0000ooO) obj;
                return o0000ooo.getCount() > 0 && Wja3o2vx62().count(o0000ooo.getElement()) == o0000ooo.getCount();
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

    public Iterator iterator() {
        return new C9767OooO0Oo(Wja3o2vx62().entrySet().iterator(), 2);
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO) {
            case 0:
                if (contains(obj)) {
                    return HISPj7KHQ7().keySet().remove(((Map.Entry) obj).getKey());
                }
                return false;
            case 1:
                int count = Wja3o2vx62().count(obj);
                if (count <= 0) {
                    return false;
                }
                Wja3o2vx62().remove(obj, count);
                return true;
            default:
                if (!(obj instanceof C9836o0000ooO)) {
                    return false;
                }
                C9836o0000ooO o0000ooo = (C9836o0000ooO) obj;
                Object element = o0000ooo.getElement();
                int count2 = o0000ooo.getCount();
                if (count2 != 0) {
                    return Wja3o2vx62().setCount(element, count2, 0);
                }
                return false;
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OO) {
            case 0:
                try {
                    collection.getClass();
                    return C9850o000Ooo.OooOOO(this, collection);
                } catch (UnsupportedOperationException unused) {
                    return C9850o000Ooo.OooOOOO(this, collection.iterator());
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
                    HashSet hashSet = new HashSet(C6997OoooOOo.HISPj7KHQ7(collection.size()));
                    for (Object next : collection) {
                        if (contains(next)) {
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
