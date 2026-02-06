package com.ping.comed.collect;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import oOOO0O0O.oOo00Oo0.o0000;
import oOOO0O0O.oOo00Oo0.o0000O0O;

/* renamed from: com.ping.comed.collect.OoooO  reason: case insensitive filesystem */
public class C6991OoooO extends WeakReference implements o0000 {
    public final o0000 o0000OO;
    public final int o0000OO0;
    public volatile o0000O0O o0000OOO = MapMakerInternalMap.unset();

    public C6991OoooO(ReferenceQueue referenceQueue, Object obj, int i, o0000 o0000) {
        super(obj, referenceQueue);
        this.o0000OO0 = i;
        this.o0000OO = o0000;
    }

    public long getExpirationTime() {
        throw new UnsupportedOperationException();
    }

    public final int getHash() {
        return this.o0000OO0;
    }

    public final Object getKey() {
        return get();
    }

    public final o0000 getNext() {
        return this.o0000OO;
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
        return this.o0000OOO;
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
        o0000O0O o0000o0o2 = this.o0000OOO;
        this.o0000OOO = o0000o0o;
        o0000o0o2.eyd3OXAZgV(o0000o0o);
    }
}
