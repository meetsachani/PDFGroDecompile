package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.o0000;
import oOOO0O0O.oOo00Oo0.o0000O0O;

/* renamed from: com.ping.comed.collect.OoooO0  reason: case insensitive filesystem */
public class C6992OoooO0 implements o0000 {
    public final Object o0000OO;
    public final int o0000OO0;
    public final o0000 o0000OOO;
    public volatile o0000O0O o0000OOo = MapMakerInternalMap.unset();

    public C6992OoooO0(Object obj, int i, o0000 o0000) {
        this.o0000OO = obj;
        this.o0000OO0 = i;
        this.o0000OOO = o0000;
    }

    public long getExpirationTime() {
        throw new UnsupportedOperationException();
    }

    public final int getHash() {
        return this.o0000OO0;
    }

    public final Object getKey() {
        return this.o0000OO;
    }

    public final o0000 getNext() {
        return this.o0000OOO;
    }

    public o0000 getNextEvictable() {
        throw new UnsupportedOperationException();
    }

    public o0000 getNextExpirable() {
        throw new UnsupportedOperationException();
    }

    public o0000 getPreviousEvictable() {
        throw new UnsupportedOperationException();
    }

    public o0000 getPreviousExpirable() {
        throw new UnsupportedOperationException();
    }

    public final o0000O0O getValueReference() {
        return this.o0000OOo;
    }

    public void setExpirationTime(long j) {
        throw new UnsupportedOperationException();
    }

    public void setNextEvictable(o0000 o0000) {
        throw new UnsupportedOperationException();
    }

    public void setNextExpirable(o0000 o0000) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousEvictable(o0000 o0000) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousExpirable(o0000 o0000) {
        throw new UnsupportedOperationException();
    }

    public final void setValueReference(o0000O0O o0000o0o) {
        o0000O0O o0000o0o2 = this.o0000OOo;
        this.o0000OOo = o0000o0o;
        o0000o0o2.eyd3OXAZgV(o0000o0o);
    }
}
