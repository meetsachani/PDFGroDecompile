package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.AbstractSet;
import java.util.Collection;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: oOOO0O0O.o0Ooo.o000o0Oo  reason: case insensitive filesystem */
public abstract class C5270o000o0Oo extends AbstractSet {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5270o000o0Oo(int i) {
        this.o0000OO0 = i;
    }

    public boolean add(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                throw new UnsupportedOperationException();
            default:
                return super.add(obj);
        }
    }

    public boolean addAll(Collection collection) {
        switch (this.o0000OO0) {
            case 1:
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    public void clear() {
        switch (this.o0000OO0) {
            case 1:
                throw new UnsupportedOperationException();
            default:
                super.clear();
                return;
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                throw new UnsupportedOperationException();
            default:
                return super.remove(obj);
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                return C4924OoooOoO.OooOOOO(this, collection);
            case 1:
                throw new UnsupportedOperationException();
            default:
                return C9850o000Ooo.OooOOO(this, collection);
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 0:
                collection.getClass();
                return super.retainAll(collection);
            case 1:
                throw new UnsupportedOperationException();
            default:
                collection.getClass();
                return super.retainAll(collection);
        }
    }
}
