package oOOO0O0O.o0Ooo;

import com.ironsource.d9;

/* renamed from: oOOO0O0O.o0Ooo.o00ooo  reason: case insensitive filesystem */
public final class C5291o00ooo {
    private final Object key;
    private final Object value1;
    private final Object value2;

    public C5291o00ooo(Object obj, Object obj2, Object obj3) {
        this.key = obj;
        this.value1 = obj2;
        this.value2 = obj3;
    }

    public final IllegalArgumentException HISPj7KHQ7() {
        return new IllegalArgumentException("Multiple entries with same key: " + this.key + d9.i.f4696b + this.value1 + " and " + this.key + d9.i.f4696b + this.value2);
    }
}
