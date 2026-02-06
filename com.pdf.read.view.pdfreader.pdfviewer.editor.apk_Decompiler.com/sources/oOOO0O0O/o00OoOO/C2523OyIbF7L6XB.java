package oOOO0O0O.o00OoOo;

import androidx.room.support.HISPj7KHQ7;
import oOOO0O0O.o00Ooo0o.C2621BsUTWEAMAI;
import oOOO0O0O.o00Ooo0o.C2626R7N8DF4OVS;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;

/* renamed from: oOOO0O0O.o00OoOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2523OyIbF7L6XB implements C2626R7N8DF4OVS {
    private final HISPj7KHQ7 autoCloser;
    private final C2626R7N8DF4OVS delegate;

    public C2523OyIbF7L6XB(C2626R7N8DF4OVS r7n8df4ovs, HISPj7KHQ7 hISPj7KHQ7) {
        this.delegate = r7n8df4ovs;
        this.autoCloser = hISPj7KHQ7;
    }

    public final C2629cWbN6pumKk OooOOOO(C2621BsUTWEAMAI bsUTWEAMAI) {
        return new C2525SJowARcXwM(this.delegate.OooOOOO(bsUTWEAMAI), this.autoCloser);
    }
}
