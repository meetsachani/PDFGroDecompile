package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.o000O0Oo;

public class OooO00o extends o000O0Oo {
    public final /* synthetic */ AbstractMapBasedMultimap o0000OO;
    public final transient Map o0000OO0;

    public OooO00o(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        this.o0000OO = abstractMapBasedMultimap;
        this.o0000OO0 = map;
    }

    public final Set HISPj7KHQ7() {
        return new SJowARcXwM(this);
    }

    public final Map.Entry R7N8DF4OVS(Map.Entry entry) {
        Object key = entry.getKey();
        return new ImmutableEntry(key, this.o0000OO.wrapCollection(key, (Collection) entry.getValue()));
    }

    public final void clear() {
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.o0000OO;
        if (this.o0000OO0 == abstractMapBasedMultimap.map) {
            abstractMapBasedMultimap.clear();
        } else {
            C6887OooO0oo.OooOo00(new OyIbF7L6XB(this));
        }
    }

    public final boolean containsKey(Object obj) {
        return C4924OoooOoO.OooOOo0(obj, this.o0000OO0);
    }

    public final boolean equals(Object obj) {
        return this == obj || this.o0000OO0.equals(obj);
    }

    public final Object get(Object obj) {
        Collection collection = (Collection) C4924OoooOoO.OooOOo(obj, this.o0000OO0);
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
