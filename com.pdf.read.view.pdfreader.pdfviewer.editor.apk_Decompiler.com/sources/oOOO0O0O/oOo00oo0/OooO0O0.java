package oOOO0O0O.oOo00Oo0;

import java.util.NoSuchElementException;

public abstract class OooO0O0 extends C9852o000OooO {
    private Object nextOrNull;

    public OooO0O0(Object obj) {
        this.nextOrNull = obj;
    }

    public abstract Object HISPj7KHQ7(Object obj);

    public final boolean hasNext() {
        return this.nextOrNull != null;
    }

    public final Object next() {
        if (hasNext()) {
            try {
                Object obj = this.nextOrNull;
                this.nextOrNull = HISPj7KHQ7(obj);
                return obj;
            } catch (Throwable th) {
                this.nextOrNull = HISPj7KHQ7(this.nextOrNull);
                throw th;
            }
        } else {
            throw new NoSuchElementException();
        }
    }
}
