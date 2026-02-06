package oOOO0O0O.o00OoOOo;

import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OoOOo.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C2511SJowARcXwM implements AutoCloseable {
    private final C2628Wja3o2vx62 db;
    private boolean isClosed;
    private final String sql;

    public C2511SJowARcXwM(C2628Wja3o2vx62 wja3o2vx62, String str) {
        this.db = wja3o2vx62;
        this.sql = str;
    }

    public abstract String DxDJysLV5r(int i);

    public abstract boolean OooO0O0();

    public final void OooO0oo() {
        if (this.isClosed) {
            Wja3o2vx62.OoooOo0(21, "statement is closed");
            throw null;
        }
    }

    public final void OyIbF7L6XB() {
        this.isClosed = true;
    }

    public final C2628Wja3o2vx62 Wja3o2vx62() {
        return this.db;
    }

    public final String eyd3OXAZgV() {
        return this.sql;
    }

    public abstract int getColumnCount();

    public abstract String getColumnName(int i);

    public abstract long getLong(int i);

    public final boolean isClosed() {
        return this.isClosed;
    }

    public abstract boolean isNull(int i);

    public abstract void reset();
}
