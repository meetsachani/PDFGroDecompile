package oOOO0O0O.o0Ooo;

import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.o0Ooo.OooO0o0  reason: case insensitive filesystem */
public abstract class C5173OooO0o0 extends oOO00O {
    private Object nextOrNull;

    public C5173OooO0o0(Object obj) {
        this.nextOrNull = obj;
    }

    public abstract Object HISPj7KHQ7(Object obj);

    public final boolean hasNext() {
        return this.nextOrNull != null;
    }

    public final Object next() {
        Object obj = this.nextOrNull;
        if (obj != null) {
            this.nextOrNull = HISPj7KHQ7(obj);
            return obj;
        }
        throw new NoSuchElementException();
    }
}
