package oOOO0O0O.oOo00Oo0;

import java.util.Set;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000oOo  reason: case insensitive filesystem */
public final class C9833o0000oOo extends C9824o0000OoO {
    /* access modifiers changed from: private */
    public final C9832o0000oOO multimap;

    public C9833o0000oOo(C9832o0000oOO o0000ooo) {
        o0000ooo.getClass();
        this.multimap = o0000ooo;
    }

    public final Set HISPj7KHQ7() {
        return new OooO(this, 3);
    }

    public final void cWbN6pumKk(Object obj) {
        this.multimap.keySet().remove(obj);
    }

    public final void clear() {
        this.multimap.clear();
    }

    public final boolean containsKey(Object obj) {
        return this.multimap.containsKey(obj);
    }

    public final Object get(Object obj) {
        if (this.multimap.containsKey(obj)) {
            return this.multimap.get(obj);
        }
        return null;
    }

    public final boolean isEmpty() {
        return this.multimap.isEmpty();
    }

    public final Set keySet() {
        return this.multimap.keySet();
    }

    public final Object remove(Object obj) {
        if (this.multimap.containsKey(obj)) {
            return this.multimap.removeAll(obj);
        }
        return null;
    }

    public final int size() {
        return this.multimap.keySet().size();
    }
}
