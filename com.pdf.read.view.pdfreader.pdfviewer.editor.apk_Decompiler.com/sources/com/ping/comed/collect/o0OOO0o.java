package com.ping.comed.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

public final class o0OOO0o implements Iterator {
    public o0Oo0oo o0000OO;
    public final /* synthetic */ int o0000OO0;
    public C9836o0000ooO o0000OOO;
    public final /* synthetic */ TreeMultiset o0000OOo;

    public o0OOO0o(TreeMultiset treeMultiset, int i) {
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
                if (!this.o0000OOo.range.tooHigh(this.o0000OO.getElement())) {
                    return true;
                }
                this.o0000OO = null;
                return false;
            default:
                if (this.o0000OO == null) {
                    return false;
                }
                if (!this.o0000OOo.range.tooLow(this.o0000OO.getElement())) {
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
                    o0Oo0oo o0oo0oo = this.o0000OO;
                    TreeMultiset treeMultiset = this.o0000OOo;
                    C9836o0000ooO access$1400 = treeMultiset.wrapEntry(o0oo0oo);
                    this.o0000OOO = access$1400;
                    this.o0000OO = this.o0000OO.succ == treeMultiset.header ? null : this.o0000OO.succ;
                    return access$1400;
                }
                throw new NoSuchElementException();
            default:
                if (hasNext()) {
                    o0Oo0oo o0oo0oo2 = this.o0000OO;
                    TreeMultiset treeMultiset2 = this.o0000OOo;
                    C9836o0000ooO access$14002 = treeMultiset2.wrapEntry(o0oo0oo2);
                    this.o0000OOO = access$14002;
                    this.o0000OO = this.o0000OO.pred == treeMultiset2.header ? null : this.o0000OO.pred;
                    return access$14002;
                }
                throw new NoSuchElementException();
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                C9850o000Ooo.OooO00o(this.o0000OOO != null);
                this.o0000OOo.setCount(this.o0000OOO.getElement(), 0);
                this.o0000OOO = null;
                return;
            default:
                C9850o000Ooo.OooO00o(this.o0000OOO != null);
                this.o0000OOo.setCount(this.o0000OOO.getElement(), 0);
                this.o0000OOO = null;
                return;
        }
    }
}
