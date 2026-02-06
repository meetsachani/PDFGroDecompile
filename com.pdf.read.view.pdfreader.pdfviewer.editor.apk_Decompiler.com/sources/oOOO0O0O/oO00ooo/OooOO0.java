package oOOO0O0O.oO00OOO;

import com.ping.comed.base.Optional;
import com.ping.comed.base.Wja3o2vx62;
import java.util.Iterator;
import oOOO0O0O.o0Ooo0oO.C5377OooOOOO;

public final class OooOO0 extends Wja3o2vx62 {
    private final Iterator<? extends Optional<Object>> iterator;

    public OooOO0(C5377OooOOOO oooOOOO) {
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
