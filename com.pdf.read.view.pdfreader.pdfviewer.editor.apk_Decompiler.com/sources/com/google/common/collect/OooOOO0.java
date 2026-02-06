package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

public class OooOOO0 extends C4891OooO0oo implements SortedSet {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOOO0(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, SortedSet sortedSet, C4891OooO0oo oooO0oo) {
        super(abstractMapBasedMultimap, obj, sortedSet, oooO0oo);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public SortedSet BsUTWEAMAI() {
        return (SortedSet) this.o0000OO;
    }

    public final Comparator comparator() {
        return BsUTWEAMAI().comparator();
    }

    public final Object first() {
        Wja3o2vx62();
        return BsUTWEAMAI().first();
    }

    public final SortedSet headSet(Object obj) {
        Wja3o2vx62();
        SortedSet headSet = BsUTWEAMAI().headSet(obj);
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo == null) {
            oooO0oo = this;
        }
        return new OooOOO0(this.o0000Oo, this.o0000OO0, headSet, oooO0oo);
    }

    public final Object last() {
        Wja3o2vx62();
        return BsUTWEAMAI().last();
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        Wja3o2vx62();
        SortedSet subSet = BsUTWEAMAI().subSet(obj, obj2);
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo == null) {
            oooO0oo = this;
        }
        return new OooOOO0(this.o0000Oo, this.o0000OO0, subSet, oooO0oo);
    }

    public final SortedSet tailSet(Object obj) {
        Wja3o2vx62();
        SortedSet tailSet = BsUTWEAMAI().tailSet(obj);
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo == null) {
            oooO0oo = this;
        }
        return new OooOOO0(this.o0000Oo, this.o0000OO0, tailSet, oooO0oo);
    }
}
