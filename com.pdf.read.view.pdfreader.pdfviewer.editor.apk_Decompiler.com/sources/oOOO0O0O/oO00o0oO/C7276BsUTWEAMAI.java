package oOOO0O0O.oO00O0oo;

import com.ping.abis.client.repackaged.com.ping.comed.base.Optional;
import com.ping.abis.client.repackaged.com.ping.comed.base.Wja3o2vx62;
import java.util.Iterator;
import oOOO0O0O.o0Ooo0oO.C5377OooOOOO;

/* renamed from: oOOO0O0O.oO00O0oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7276BsUTWEAMAI extends Wja3o2vx62 {
    private final Iterator<? extends Optional<Object>> iterator;

    public C7276BsUTWEAMAI(C5377OooOOOO oooOOOO) {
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
