package oOOO0O0O.o00OoOO0;

import androidx.room.BsUTWEAMAI;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.Oooo00O  reason: case insensitive filesystem */
public abstract class C2486Oooo00O {
    private final BsUTWEAMAI database;
    private final AtomicBoolean lock = new AtomicBoolean(false);
    private final C8218SJowARcXwM stmt$delegate = HISPj7KHQ7.Wja3o2vx62(new Oooo000(this, 0));

    public C2486Oooo00O(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "database");
        this.database = bsUTWEAMAI;
    }

    public final void DxDJysLV5r(C2624OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "statement");
        if (oooO00o == ((C2624OooO00o) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }

    public final C2624OooO00o HISPj7KHQ7() {
        this.database.DxDJysLV5r();
        return this.lock.compareAndSet(false, true) ? (C2624OooO00o) this.stmt$delegate.getValue() : Wja3o2vx62();
    }

    public final C2624OooO00o Wja3o2vx62() {
        return this.database.cWbN6pumKk(eyd3OXAZgV());
    }

    public abstract String eyd3OXAZgV();
}
