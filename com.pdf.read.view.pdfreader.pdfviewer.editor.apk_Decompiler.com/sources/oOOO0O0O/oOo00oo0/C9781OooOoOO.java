package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOoOO  reason: case insensitive filesystem */
public class C9781OooOoOO extends C9792Oooo0o0 implements List {
    public final List o0000OO;
    public final C9780OooOoO0 o0000OO0;

    public C9781OooOoOO(List list, C9780OooOoO0 oooOoO0) {
        list.getClass();
        this.o0000OO = list;
        this.o0000OO0 = oooOoO0;
    }

    public final void add(int i, Object obj) {
        this.o0000OO0.BsUTWEAMAI(obj);
        this.o0000OO.add(i, obj);
    }

    public final boolean addAll(int i, Collection collection) {
        return this.o0000OO.addAll(i, C9850o000Ooo.HISPj7KHQ7(collection, this.o0000OO0));
    }

    public final Object delegate() {
        return this.o0000OO;
    }

    public final boolean equals(Object obj) {
        return obj == this || this.o0000OO.equals(obj);
    }

    public final Object get(int i) {
        return this.o0000OO.get(i);
    }

    public final int hashCode() {
        return this.o0000OO.hashCode();
    }

    public final int indexOf(Object obj) {
        return this.o0000OO.indexOf(obj);
    }

    public final int lastIndexOf(Object obj) {
        return this.o0000OO.lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        return new C9783OooOoo0(this.o0000OO.listIterator(), this.o0000OO0);
    }

    public final Object remove(int i) {
        return this.o0000OO.remove(i);
    }

    public final Object set(int i, Object obj) {
        this.o0000OO0.BsUTWEAMAI(obj);
        return this.o0000OO.set(i, obj);
    }

    public final List subList(int i, int i2) {
        List subList = this.o0000OO.subList(i, i2);
        boolean z = subList instanceof RandomAccess;
        C9780OooOoO0 oooOoO0 = this.o0000OO0;
        return z ? new C9781OooOoOO(subList, oooOoO0) : new C9781OooOoOO(subList, oooOoO0);
    }

    public final boolean add(Object obj) {
        this.o0000OO0.BsUTWEAMAI(obj);
        return this.o0000OO.add(obj);
    }

    public final boolean addAll(Collection collection) {
        return this.o0000OO.addAll(C9850o000Ooo.HISPj7KHQ7(collection, this.o0000OO0));
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4435delegate() {
        return this.o0000OO;
    }

    public final ListIterator listIterator(int i) {
        return new C9783OooOoo0(this.o0000OO.listIterator(i), this.o0000OO0);
    }
}
