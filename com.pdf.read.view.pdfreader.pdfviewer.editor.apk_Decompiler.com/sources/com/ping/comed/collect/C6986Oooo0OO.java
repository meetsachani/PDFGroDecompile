package com.ping.comed.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.o00000O;
import oOOO0O0O.oOo00Oo0.o00000OO;

/* renamed from: com.ping.comed.collect.Oooo0OO  reason: case insensitive filesystem */
public final class C6986Oooo0OO extends C6971OooOOoo {
    public final /* synthetic */ MapConstraints$ConstrainedMultimap o0000OO;
    public o00000O o0000OO0;
    public final /* synthetic */ Map o0000OOO;
    public o00000OO o0000OOo;

    public C6986Oooo0OO(MapConstraints$ConstrainedMultimap mapConstraints$ConstrainedMultimap, Map map) {
        this.o0000OO = mapConstraints$ConstrainedMultimap;
        this.o0000OOO = map;
    }

    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public final Object delegate() {
        return this.o0000OOO;
    }

    public final Set entrySet() {
        o00000O o00000o = this.o0000OO0;
        if (o00000o != null) {
            return o00000o;
        }
        o00000O o00000o2 = new o00000O(this.o0000OOO.entrySet(), this.o0000OO.constraint);
        this.o0000OO0 = o00000o2;
        return o00000o2;
    }

    public final Object get(Object obj) {
        try {
            Collection collection = this.o0000OO.get(obj);
            if (collection.isEmpty()) {
                return null;
            }
            return collection;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final Collection values() {
        o00000OO o00000oo = this.o0000OOo;
        if (o00000oo != null) {
            return o00000oo;
        }
        o00000OO o00000oo2 = new o00000OO(this.o0000OOO.values(), entrySet(), 0);
        this.o0000OOo = o00000oo2;
        return o00000oo2;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Map m4318delegate() {
        return this.o0000OOO;
    }
}
