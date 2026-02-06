package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8308HISPj7KHQ7 implements C8310OooO00o {
    @NotNull
    private final AtomicReference<C8310OooO00o> sequenceRef;

    public C8308HISPj7KHQ7(C8310OooO00o oooO00o) {
        this.sequenceRef = new AtomicReference<>(oooO00o);
    }

    public final Iterator iterator() {
        C8310OooO00o andSet = this.sequenceRef.getAndSet((Object) null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
