package oOOO0O0O.oO00OOOo;

import com.ping.comed.cache.R7N8DF4OVS;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.oO00OOOo.OooOOoo  reason: case insensitive filesystem */
public class C7303OooOOoo extends WeakReference implements OooO {
    public final OooO o0000OO;
    public final int o0000OO0;
    public volatile OooOOOO o0000OOO = R7N8DF4OVS.o000Oo0;

    public C7303OooOOoo(int i, Object obj, ReferenceQueue referenceQueue, OooO oooO) {
        super(obj, referenceQueue);
        this.o0000OO0 = i;
        this.o0000OO = oooO;
    }

    public long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    public final int getHash() {
        return this.o0000OO0;
    }

    public final Object getKey() {
        return get();
    }

    public final OooO getNext() {
        return this.o0000OO;
    }

    public OooO getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public OooO getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    public OooO getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public OooO getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    public final OooOOOO getValueReference() {
        return this.o0000OOO;
    }

    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    public void setAccessTime(long j) {
        throw new UnsupportedOperationException();
    }

    public void setNextInAccessQueue(OooO oooO) {
        throw new UnsupportedOperationException();
    }

    public void setNextInWriteQueue(OooO oooO) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInAccessQueue(OooO oooO) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInWriteQueue(OooO oooO) {
        throw new UnsupportedOperationException();
    }

    public final void setValueReference(OooOOOO oooOOOO) {
        this.o0000OOO = oooOOOO;
    }

    public void setWriteTime(long j) {
        throw new UnsupportedOperationException();
    }
}
