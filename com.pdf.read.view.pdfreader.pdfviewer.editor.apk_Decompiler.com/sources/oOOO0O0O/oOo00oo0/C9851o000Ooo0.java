package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.o0Oo0oo;
import java.util.ConcurrentModificationException;

/* renamed from: oOOO0O0O.oOo00Oo0.o000Ooo0  reason: case insensitive filesystem */
public final class C9851o000Ooo0 {
    private Object value;

    public final void HISPj7KHQ7(o0Oo0oo o0oo0oo, o0Oo0oo o0oo0oo2) {
        if (this.value == o0oo0oo) {
            this.value = o0oo0oo2;
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final Object Wja3o2vx62() {
        return this.value;
    }
}
