package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.R7N8DF4OVS;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOo00  reason: case insensitive filesystem */
public class C5421OooOo00 extends WeakReference implements C5426OooOoOO {
    public final C5426OooOoOO o0000OO;
    public final int o0000OO0;
    public volatile C5417OooOOo0 o0000OOO = R7N8DF4OVS.o000Oo0;

    public C5421OooOo00(int i, Object obj, ReferenceQueue referenceQueue, C5426OooOoOO oooOoOO) {
        super(obj, referenceQueue);
        this.o0000OO0 = i;
        this.o0000OO = oooOoOO;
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

    public final C5426OooOoOO getNext() {
        return this.o0000OO;
    }

    public C5426OooOoOO getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public C5426OooOoOO getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    public C5426OooOoOO getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public C5426OooOoOO getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    public final C5417OooOOo0 getValueReference() {
        return this.o0000OOO;
    }

    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    public void setAccessTime(long j) {
        throw new UnsupportedOperationException();
    }

    public void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
        throw new UnsupportedOperationException();
    }

    public void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
        throw new UnsupportedOperationException();
    }

    public final void setValueReference(C5417OooOOo0 oooOOo0) {
        this.o0000OOO = oooOOo0;
    }

    public void setWriteTime(long j) {
        throw new UnsupportedOperationException();
    }
}
