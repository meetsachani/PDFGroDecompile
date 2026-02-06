package oOOO0O0O.o00OoOo;

import androidx.room.support.HISPj7KHQ7;
import androidx.room.support.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.C2464BsUTWEAMAI;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C2525SJowARcXwM implements C2629cWbN6pumKk, C2464BsUTWEAMAI {
    private final HISPj7KHQ7 autoCloser;
    private final Wja3o2vx62 autoClosingDb;
    private final C2629cWbN6pumKk delegate;

    public C2525SJowARcXwM(C2629cWbN6pumKk cwbn6pumkk, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "delegate");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autoCloser");
        this.delegate = cwbn6pumkk;
        this.autoCloser = hISPj7KHQ7;
        this.autoClosingDb = new Wja3o2vx62(hISPj7KHQ7);
        hISPj7KHQ7.OyIbF7L6XB(cwbn6pumkk);
    }

    public final HISPj7KHQ7 Wja3o2vx62() {
        return this.autoCloser;
    }

    public final void close() {
        this.autoClosingDb.close();
    }

    public final String getDatabaseName() {
        return this.delegate.getDatabaseName();
    }

    public final C2629cWbN6pumKk getDelegate() {
        return this.delegate;
    }

    public final C2628Wja3o2vx62 getWritableDatabase() {
        this.autoClosingDb.Wja3o2vx62();
        return this.autoClosingDb;
    }

    public final void setWriteAheadLoggingEnabled(boolean z) {
        this.delegate.setWriteAheadLoggingEnabled(z);
    }
}
