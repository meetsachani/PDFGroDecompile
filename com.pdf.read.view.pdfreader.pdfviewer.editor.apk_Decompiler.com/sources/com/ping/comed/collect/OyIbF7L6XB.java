package com.ping.comed.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9824o0000OoO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public class OyIbF7L6XB extends C9824o0000OoO {
    public final /* synthetic */ AbstractMapBasedMultimap o0000OO;
    public final transient Map o0000OO0;

    public OyIbF7L6XB(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        this.o0000OO = abstractMapBasedMultimap;
        this.o0000OO0 = map;
    }

    public final Set HISPj7KHQ7() {
        return new SJowARcXwM(this);
    }

    public final void clear() {
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.o0000OO;
        if (this.o0000OO0 == abstractMapBasedMultimap.map) {
            abstractMapBasedMultimap.clear();
        } else {
            o0OOO0o.Wja3o2vx62(new Wja3o2vx62(this));
        }
    }

    public final boolean containsKey(Object obj) {
        return C6997OoooOOo.cWbN6pumKk(obj, this.o0000OO0);
    }

    public final boolean equals(Object obj) {
        return this == obj || this.o0000OO0.equals(obj);
    }

    public final Object get(Object obj) {
        Collection collection = (Collection) C6997OoooOOo.SJowARcXwM(obj, this.o0000OO0);
        if (collection == null) {
            return null;
        }
        return this.o0000OO.wrapCollection(obj, collection);
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode();
    }

    public Set keySet() {
        return this.o0000OO.keySet();
    }

    public final Object remove(Object obj) {
        Collection collection = (Collection) this.o0000OO0.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.o0000OO;
        Collection createCollection = abstractMapBasedMultimap.createCollection();
        createCollection.addAll(collection);
        AbstractMapBasedMultimap.access$220(abstractMapBasedMultimap, collection.size());
        collection.clear();
        return createCollection;
    }

    public final int size() {
        return this.o0000OO0.size();
    }

    public final String toString() {
        return this.o0000OO0.toString();
    }
}
