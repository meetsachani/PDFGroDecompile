package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import oOOO0O0O.o0O0O00.R7N8DF4OVS;
import oOOO0O0O.o0O0O00.cWbN6pumKk;

public final class o000000 {
    private Object mainThreadValue;
    private final AtomicReference<R7N8DF4OVS> map = new AtomicReference<>(cWbN6pumKk.HISPj7KHQ7());
    private final Object writeMutex = new Object();

    public final Object HISPj7KHQ7() {
        long id = Thread.currentThread().getId();
        return id == HISPj7KHQ7.HISPj7KHQ7() ? this.mainThreadValue : this.map.get().Wja3o2vx62(id);
    }

    public final void Wja3o2vx62(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == HISPj7KHQ7.HISPj7KHQ7()) {
            this.mainThreadValue = obj;
            return;
        }
        synchronized (this.writeMutex) {
            R7N8DF4OVS r7n8df4ovs = this.map.get();
            if (!r7n8df4ovs.DxDJysLV5r(id, obj)) {
                this.map.set(r7n8df4ovs.eyd3OXAZgV(id, obj));
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
