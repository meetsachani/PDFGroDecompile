package oOOO0O0O.o00OooO0;

import android.database.sqlite.SQLiteProgram;
import oOOO0O0O.o00Ooo0o.C2627SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OooO0.SJowARcXwM  reason: case insensitive filesystem */
public class C2638SJowARcXwM implements C2627SJowARcXwM {
    private final SQLiteProgram delegate;

    public C2638SJowARcXwM(SQLiteProgram sQLiteProgram) {
        C8255OooO0o0.OooOOO0(sQLiteProgram, "delegate");
        this.delegate = sQLiteProgram;
    }

    public final void OooOOO0(int i, double d) {
        this.delegate.bindDouble(i, d);
    }

    public final void OoooOo0(int i, String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.delegate.bindString(i, str);
    }

    public final void close() {
        this.delegate.close();
    }

    public final void o00o0O(int i, byte[] bArr) {
        this.delegate.bindBlob(i, bArr);
    }

    public final void o0OO00O(int i) {
        this.delegate.bindNull(i);
    }

    public final void ooOO(int i, long j) {
        this.delegate.bindLong(i, j);
    }
}
