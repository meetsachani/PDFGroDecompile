package androidx.room.support;

import android.content.ContentValues;
import android.database.Cursor;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import java.util.List;
import oOOO0O0O.o.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2515BsUTWEAMAI;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00OoOo.C2524R7N8DF4OVS;
import oOOO0O0O.o00OoOo.C2526Wja3o2vx62;
import oOOO0O0O.o00OoOo.C2527cWbN6pumKk;
import oOOO0O0O.o00OoOo.C2528eyd3OXAZgV;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00Ooo0o.C2625OyIbF7L6XB;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements C2628Wja3o2vx62 {
    private final HISPj7KHQ7 autoCloser;

    public Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autoCloser");
        this.autoCloser = hISPj7KHQ7;
    }

    public final List OooO00o() {
        return (List) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1.INSTANCE);
    }

    public final void OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "sql");
        this.autoCloser.BsUTWEAMAI(new C2515BsUTWEAMAI(str, 0));
    }

    public final boolean OooO0oO() {
        return ((Boolean) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDatabaseIntegrityOk$1.INSTANCE)).booleanValue();
    }

    public final void OooOo() {
        try {
            this.autoCloser.cWbN6pumKk().OooOo();
        } catch (Throwable th) {
            this.autoCloser.DxDJysLV5r();
            throw th;
        }
    }

    public final long OooOo00() {
        return ((Number) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1.INSTANCE)).longValue();
    }

    public final void OooOo0O() {
        C2628Wja3o2vx62 R7N8DF4OVS = this.autoCloser.R7N8DF4OVS();
        C8255OooO0o0.OooOO0(R7N8DF4OVS);
        R7N8DF4OVS.OooOo0O();
    }

    public final boolean OooOooO() {
        if (this.autoCloser.R7N8DF4OVS() == null) {
            return false;
        }
        return ((Boolean) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDbLockedByCurrentThread$1.INSTANCE)).booleanValue();
    }

    public final void OooOooo() {
        try {
            C2628Wja3o2vx62 R7N8DF4OVS = this.autoCloser.R7N8DF4OVS();
            C8255OooO0o0.OooOO0(R7N8DF4OVS);
            R7N8DF4OVS.OooOooo();
        } finally {
            this.autoCloser.DxDJysLV5r();
        }
    }

    public final Cursor Oooo0O0(C2625OyIbF7L6XB oyIbF7L6XB) {
        try {
            return new C2527cWbN6pumKk(this.autoCloser.cWbN6pumKk().Oooo0O0(oyIbF7L6XB), this.autoCloser);
        } catch (Throwable th) {
            this.autoCloser.DxDJysLV5r();
            throw th;
        }
    }

    public final void OoooOOo(int i) {
        this.autoCloser.BsUTWEAMAI(new C2526Wja3o2vx62(i));
    }

    public final C2624OooO00o OoooOoo(String str) {
        C8255OooO0o0.OooOOO0(str, "sql");
        return new C2524R7N8DF4OVS(str, this.autoCloser);
    }

    public final boolean Oooooo() {
        return ((Boolean) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isReadOnly$1.INSTANCE)).booleanValue();
    }

    public final void Wja3o2vx62() {
        this.autoCloser.BsUTWEAMAI(new HISPj7KHQ7(3));
    }

    public final void cWbN6pumKk() {
        try {
            this.autoCloser.cWbN6pumKk().cWbN6pumKk();
        } catch (Throwable th) {
            this.autoCloser.DxDJysLV5r();
            throw th;
        }
    }

    public final void close() {
        this.autoCloser.eyd3OXAZgV();
    }

    public final String getPath() {
        return (String) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1.INSTANCE);
    }

    public final int getVersion() {
        return ((Number) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1.INSTANCE)).intValue();
    }

    public final boolean isOpen() {
        C2628Wja3o2vx62 R7N8DF4OVS = this.autoCloser.R7N8DF4OVS();
        if (R7N8DF4OVS != null) {
            return R7N8DF4OVS.isOpen();
        }
        return false;
    }

    public final boolean o00000() {
        return ((Boolean) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1.INSTANCE)).booleanValue();
    }

    public final void o00000O(long j) {
        this.autoCloser.BsUTWEAMAI(new C2528eyd3OXAZgV(j, 0));
    }

    public final int o0000Ooo(ContentValues contentValues, Object[] objArr) {
        return ((Number) this.autoCloser.BsUTWEAMAI(new C2516DxDJysLV5r(0, contentValues, objArr))).intValue();
    }

    public final boolean o000OOo() {
        if (this.autoCloser.R7N8DF4OVS() == null) {
            return false;
        }
        return ((Boolean) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1.INSTANCE)).booleanValue();
    }

    public final void o00O0O(Object[] objArr) {
        this.autoCloser.BsUTWEAMAI(new eyd3OXAZgV(objArr, 2));
    }

    public final long o00Oo0() {
        return ((Number) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$maximumSize$1.INSTANCE)).longValue();
    }

    public final boolean oo000o() {
        return ((Boolean) this.autoCloser.BsUTWEAMAI(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$1.INSTANCE)).booleanValue();
    }
}
