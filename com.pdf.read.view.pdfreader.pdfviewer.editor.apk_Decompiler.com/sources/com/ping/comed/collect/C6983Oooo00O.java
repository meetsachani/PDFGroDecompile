package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9768OooO0o0;
import oOOO0O0O.oOo00Oo0.C9859o0OoO0o;
import oOOO0O0O.oOo00Oo0.o000OOo0;
import oOOO0O0O.oOo00Oo0.o000OOoO;

/* renamed from: com.ping.comed.collect.Oooo00O  reason: case insensitive filesystem */
public abstract class C6983Oooo00O extends C9768OooO0o0 {
    private static final C6983Oooo00O EMPTY = new C9859o0OoO0o(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());

    public static o000OOo0 HISPj7KHQ7(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj2.getClass();
        obj3.getClass();
        return new Tables$ImmutableCell(obj, obj2, obj3);
    }

    public abstract ImmutableMap Wja3o2vx62();

    public final Iterator cellIterator() {
        throw new AssertionError("should never be called");
    }

    public final Set cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final Map column(Object obj) {
        obj.getClass();
        return (ImmutableMap) C9591OooOO0o.OooOO0O((ImmutableMap) Wja3o2vx62().get(obj), ImmutableMap.of());
    }

    public final Set columnKeySet() {
        return Wja3o2vx62().keySet();
    }

    public final boolean contains(Object obj, Object obj2) {
        return get(obj, obj2) != null;
    }

    public final boolean containsValue(Object obj) {
        return ((ImmutableCollection) super.values()).contains(obj);
    }

    public abstract ImmutableMap eyd3OXAZgV();

    public final Object put(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException();
    }

    public final void putAll(o000OOoO o000oooo) {
        throw new UnsupportedOperationException();
    }

    public final Map row(Object obj) {
        obj.getClass();
        return (ImmutableMap) C9591OooOO0o.OooOO0O((ImmutableMap) eyd3OXAZgV().get(obj), ImmutableMap.of());
    }

    public final Set rowKeySet() {
        return eyd3OXAZgV().keySet();
    }

    public final Collection values() {
        return (ImmutableCollection) super.values();
    }

    public final Iterator valuesIterator() {
        throw new AssertionError("should never be called");
    }
}
