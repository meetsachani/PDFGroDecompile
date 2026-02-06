package com.google.common.collect;

import com.google.common.base.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5234o0000Ooo;

public class OooO0OO extends C5234o0000Ooo {
    public final /* synthetic */ int o0000OOo = 0;
    public final /* synthetic */ Object o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(o00000O0 o00000o0) {
        super((Map) o00000o0);
        this.o0000Oo0 = o00000o0;
    }

    public void clear() {
        switch (this.o0000OOo) {
            case 0:
                C6887OooO0oo.OooOo00(iterator());
                return;
            default:
                super.clear();
                return;
        }
    }

    public boolean contains(Object obj) {
        switch (this.o0000OOo) {
            case 1:
                o00000O0 o00000o0 = (o00000O0) this.o0000Oo0;
                return o00000o0.o0000OO.contains(obj, o00000o0.o0000OO0);
            default:
                return super.contains(obj);
        }
    }

    public boolean containsAll(Collection collection) {
        switch (this.o0000OOo) {
            case 0:
                return ((Map) this.o0000OOO).keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public boolean equals(Object obj) {
        switch (this.o0000OOo) {
            case 0:
                return this == obj || ((Map) this.o0000OOO).keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.o0000OOo) {
            case 0:
                return ((Map) this.o0000OOO).keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    public Iterator iterator() {
        switch (this.o0000OOo) {
            case 0:
                return new OyIbF7L6XB(this, ((Map) this.o0000OOO).entrySet().iterator());
            default:
                return super.iterator();
        }
    }

    public final boolean remove(Object obj) {
        int i;
        switch (this.o0000OOo) {
            case 0:
                Collection collection = (Collection) ((Map) this.o0000OOO).remove(obj);
                if (collection != null) {
                    i = collection.size();
                    collection.clear();
                    AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) this.o0000Oo0, i);
                } else {
                    i = 0;
                }
                return i > 0;
            default:
                o00000O0 o00000o0 = (o00000O0) this.o0000Oo0;
                return o00000o0.o0000OO.remove(obj, o00000o0.o0000OO0) != null;
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OOo) {
            case 1:
                return ((o00000O0) this.o0000Oo0).R7N8DF4OVS(R7N8DF4OVS.DxDJysLV5r(R7N8DF4OVS.SJowARcXwM(R7N8DF4OVS.R7N8DF4OVS(collection)), Maps$EntryFunction.KEY));
            default:
                return super.retainAll(collection);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(AbstractMapBasedMultimap abstractMapBasedMultimap, Map map) {
        super(map);
        this.o0000Oo0 = abstractMapBasedMultimap;
    }
}
