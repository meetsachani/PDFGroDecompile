package oOOO0O0O.o0Ooo0oO;

import com.google.common.base.Optional;
import com.google.common.base.Wja3o2vx62;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOOO  reason: case insensitive filesystem */
public final class C5375OooOOO extends Wja3o2vx62 {
    private final Iterator<? extends Optional<Object>> iterator;

    public C5375OooOOO(C5377OooOOOO oooOOOO) {
        Iterator<? extends Optional<Object>> it2 = ((Iterable) oooOOOO.o0000OO).iterator();
        it2.getClass();
        this.iterator = it2;
    }

    public final Object HISPj7KHQ7() {
        while (this.iterator.hasNext()) {
            Optional optional = (Optional) this.iterator.next();
            if (optional.isPresent()) {
                return optional.get();
            }
        }
        Wja3o2vx62();
        return null;
    }
}
