package com.ping.comed.collect;

import java.util.Comparator;
import java.util.SortedSet;

public final class OooO extends C6964OooO0o0 implements SortedSet {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, SortedSet sortedSet, C6964OooO0o0 oooO0o0) {
        super(abstractMapBasedMultimap, obj, sortedSet, oooO0o0);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public final Comparator comparator() {
        return ((SortedSet) this.o0000OOO).comparator();
    }

    public final Object first() {
        Wja3o2vx62();
        return ((SortedSet) this.o0000OOO).first();
    }

    public final SortedSet headSet(Object obj) {
        Wja3o2vx62();
        SortedSet headSet = ((SortedSet) this.o0000OOO).headSet(obj);
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 == null) {
            oooO0o0 = this;
        }
        return new OooO(this.o0000Oo, this.o0000OOo, headSet, oooO0o0);
    }

    public final Object last() {
        Wja3o2vx62();
        return ((SortedSet) this.o0000OOO).last();
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        Wja3o2vx62();
        SortedSet subSet = ((SortedSet) this.o0000OOO).subSet(obj, obj2);
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 == null) {
            oooO0o0 = this;
        }
        return new OooO(this.o0000Oo, this.o0000OOo, subSet, oooO0o0);
    }

    public final SortedSet tailSet(Object obj) {
        Wja3o2vx62();
        SortedSet tailSet = ((SortedSet) this.o0000OOO).tailSet(obj);
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 == null) {
            oooO0o0 = this;
        }
        return new OooO(this.o0000Oo, this.o0000OOo, tailSet, oooO0o0);
    }
}
