package oOOO0O0O.o00OooO0;

import android.database.sqlite.SQLiteStatement;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;

/* renamed from: oOOO0O0O.o00OooO0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2636OyIbF7L6XB extends C2638SJowARcXwM implements C2624OooO00o {
    private final SQLiteStatement delegate;

    public C2636OyIbF7L6XB(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.delegate = sQLiteStatement;
    }

    public final int OooO() {
        return this.delegate.executeUpdateDelete();
    }

    public final long OoooOO0() {
        return this.delegate.executeInsert();
    }

    public final void execute() {
        this.delegate.execute();
    }
}
