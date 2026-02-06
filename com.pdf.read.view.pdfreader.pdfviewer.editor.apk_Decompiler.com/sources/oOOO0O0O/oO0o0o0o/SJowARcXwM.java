package oOOO0O0O.oO0O0o0O;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8272R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM implements Set, C8272R7N8DF4OVS {
    @NotNull
    private final Function1<Object, Object> convert;
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<Object, Object> convertTo;
    /* access modifiers changed from: private */
    @NotNull
    public final Set<Object> delegate;
    private final int size;

    public SJowARcXwM(Set set, Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(set, "delegate");
        C8255OooO0o0.OooOOO0(function1, "convertTo");
        C8255OooO0o0.OooOOO0(function12, "convert");
        this.delegate = set;
        this.convertTo = function1;
        this.convert = function12;
        this.size = set.size();
    }

    public final ArrayList BsUTWEAMAI(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        Iterable<Object> iterable = collection;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (Object invoke : iterable) {
            arrayList.add(this.convert.invoke(invoke));
        }
        return arrayList;
    }

    public final ArrayList R7N8DF4OVS(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "<this>");
        Iterable<Object> iterable = collection;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (Object invoke : iterable) {
            arrayList.add(this.convertTo.invoke(invoke));
        }
        return arrayList;
    }

    public final boolean add(Object obj) {
        return this.delegate.add(this.convert.invoke(obj));
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.delegate.addAll(BsUTWEAMAI(collection));
    }

    public final void clear() {
        this.delegate.clear();
    }

    public final boolean contains(Object obj) {
        return this.delegate.contains(this.convert.invoke(obj));
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.delegate.containsAll(BsUTWEAMAI(collection));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Set)) {
            return false;
        }
        ArrayList R7N8DF4OVS = R7N8DF4OVS(this.delegate);
        return ((Set) obj).containsAll(R7N8DF4OVS) && R7N8DF4OVS.containsAll((Collection) obj);
    }

    public final int hashCode() {
        return this.delegate.hashCode();
    }

    public final boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    public final Iterator iterator() {
        return new cWbN6pumKk(this);
    }

    public final boolean remove(Object obj) {
        return this.delegate.remove(this.convert.invoke(obj));
    }

    public final boolean removeAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.delegate.removeAll(BsUTWEAMAI(collection));
    }

    public final boolean retainAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.delegate.retainAll(BsUTWEAMAI(collection));
    }

    public final int size() {
        return this.size;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final String toString() {
        return R7N8DF4OVS(this.delegate).toString();
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
