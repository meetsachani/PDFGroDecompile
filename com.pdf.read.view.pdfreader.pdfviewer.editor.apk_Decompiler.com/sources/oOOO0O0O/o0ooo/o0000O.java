package oOOO0O0O.o0Ooo;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public abstract class o0000O extends WeakReference implements o0000OO {
    public final int o0000OO0;

    public o0000O(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.o0000OO0 = i;
    }

    public final int getHash() {
        return this.o0000OO0;
    }

    public final Object getKey() {
        return get();
    }

    public o0000OO getNext() {
        return null;
    }
}
