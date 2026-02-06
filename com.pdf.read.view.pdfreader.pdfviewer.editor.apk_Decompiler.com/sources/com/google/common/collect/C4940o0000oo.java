package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: com.google.common.collect.o0000oo  reason: case insensitive filesystem */
public final class C4940o0000oo implements Iterator {
    public o0000oO o0000OO;
    public final /* synthetic */ int o0000OO0;
    public C5250o000OO0o o0000OOO;
    public final /* synthetic */ TreeMultiset o0000OOo;

    public C4940o0000oo(TreeMultiset treeMultiset, int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                this.o0000OOo = treeMultiset;
                this.o0000OO = treeMultiset.lastNode();
                this.o0000OOO = null;
                return;
            default:
                this.o0000OOo = treeMultiset;
                this.o0000OO = treeMultiset.firstNode();
                return;
        }
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OO == null) {
                    return false;
                }
                if (!this.o0000OOo.range.tooHigh(this.o0000OO.OooOO0o())) {
                    return true;
                }
                this.o0000OO = null;
                return false;
            default:
                if (this.o0000OO == null) {
                    return false;
                }
                if (!this.o0000OOo.range.tooLow(this.o0000OO.OooOO0o())) {
                    return true;
                }
                this.o0000OO = null;
                return false;
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                if (hasNext()) {
                    o0000oO o0000oo = this.o0000OO;
                    Objects.requireNonNull(o0000oo);
                    TreeMultiset treeMultiset = this.o0000OOo;
                    C5250o000OO0o access$1500 = treeMultiset.wrapEntry(o0000oo);
                    this.o0000OOO = access$1500;
                    if (o0000oO.OooO00o(this.o0000OO) == treeMultiset.header) {
                        this.o0000OO = null;
                    } else {
                        this.o0000OO = o0000oO.OooO00o(this.o0000OO);
                    }
                    return access$1500;
                }
                throw new NoSuchElementException();
            default:
                if (hasNext()) {
                    Objects.requireNonNull(this.o0000OO);
                    o0000oO o0000oo2 = this.o0000OO;
                    TreeMultiset treeMultiset2 = this.o0000OOo;
                    C5250o000OO0o access$15002 = treeMultiset2.wrapEntry(o0000oo2);
                    this.o0000OOO = access$15002;
                    if (o0000oO.HISPj7KHQ7(this.o0000OO) == treeMultiset2.header) {
                        this.o0000OO = null;
                    } else {
                        this.o0000OO = o0000oO.HISPj7KHQ7(this.o0000OO);
                    }
                    return access$15002;
                }
                throw new NoSuchElementException();
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                C5505OooOOO0.OoooOoO(this.o0000OOO != null, "no calls to next() since the last call to remove()");
                this.o0000OOo.setCount(this.o0000OOO.getElement(), 0);
                this.o0000OOO = null;
                return;
            default:
                C5505OooOOO0.OoooOoO(this.o0000OOO != null, "no calls to next() since the last call to remove()");
                this.o0000OOo.setCount(this.o0000OOO.getElement(), 0);
                this.o0000OOO = null;
                return;
        }
    }
}
