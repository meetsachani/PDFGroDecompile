package oOOO0O0O.o00oO0O0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8274eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oO0O0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2991DxDJysLV5r extends C2994eyd3OXAZgV implements List, C8274eyd3OXAZgV {
    private List<Object> list;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2991DxDJysLV5r(List list2) {
        super(list2);
        C8255OooO0o0.OooOOO0(list2, "list");
        this.list = list2;
    }

    public final void DxDJysLV5r(ArrayList arrayList) {
        this.list = arrayList;
    }

    public final void add(int i, Object obj) {
        this.list.add(i, obj);
    }

    public final boolean addAll(int i, Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.list.addAll(i, collection);
    }

    public final Object get(int i) {
        return this.list.get(i);
    }

    public final int indexOf(Object obj) {
        return this.list.indexOf(obj);
    }

    public final int lastIndexOf(Object obj) {
        return this.list.lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        return this.list.listIterator();
    }

    public final Object remove(int i) {
        return this.list.remove(i);
    }

    public final Object set(int i, Object obj) {
        return this.list.set(i, obj);
    }

    public final List subList(int i, int i2) {
        return this.list.subList(i, i2);
    }

    public final ListIterator listIterator(int i) {
        return this.list.listIterator(i);
    }
}
