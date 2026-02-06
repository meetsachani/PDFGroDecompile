package oOOO0O0O.o00OooO0;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00Ooo0o.C2625OyIbF7L6XB;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OooO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2641eyd3OXAZgV implements C2628Wja3o2vx62 {
    private static final String[] CONFLICT_VALUES = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    /* access modifiers changed from: private */
    public static final C8218SJowARcXwM beginTransactionMethod$delegate;
    /* access modifiers changed from: private */
    public static final C8218SJowARcXwM getThreadSessionMethod$delegate;
    private final SQLiteDatabase delegate;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        getThreadSessionMethod$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new C2490Oooo0o0(1));
        beginTransactionMethod$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new C2490Oooo0o0(2));
    }

    public C2641eyd3OXAZgV(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, "delegate");
        this.delegate = sQLiteDatabase;
    }

    public final boolean DxDJysLV5r(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, "sqLiteDatabase");
        return C8255OooO0o0.OooO0o(this.delegate, sQLiteDatabase);
    }

    public final List OooO00o() {
        return this.delegate.getAttachedDbs();
    }

    public final void OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "sql");
        this.delegate.execSQL(str);
    }

    public final boolean OooO0oO() {
        return this.delegate.isDatabaseIntegrityOk();
    }

    public final void OooOo() {
        this.delegate.beginTransactionNonExclusive();
    }

    public final long OooOo00() {
        return this.delegate.getPageSize();
    }

    public final void OooOo0O() {
        this.delegate.setTransactionSuccessful();
    }

    public final boolean OooOooO() {
        return this.delegate.isDbLockedByCurrentThread();
    }

    public final void OooOooo() {
        this.delegate.endTransaction();
    }

    public final Cursor Oooo0O0(C2625OyIbF7L6XB oyIbF7L6XB) {
        Cursor rawQueryWithFactory = this.delegate.rawQueryWithFactory(new C2639Wja3o2vx62(new C2635HISPj7KHQ7(oyIbF7L6XB)), oyIbF7L6XB.OyIbF7L6XB(), EMPTY_STRING_ARRAY, (String) null);
        C8255OooO0o0.OooOO0o(rawQueryWithFactory, "rawQueryWithFactory(...)");
        return rawQueryWithFactory;
    }

    public final void OoooOOo(int i) {
        this.delegate.setVersion(i);
    }

    public final C2624OooO00o OoooOoo(String str) {
        C8255OooO0o0.OooOOO0(str, "sql");
        SQLiteStatement compileStatement = this.delegate.compileStatement(str);
        C8255OooO0o0.OooOO0o(compileStatement, "compileStatement(...)");
        return new C2636OyIbF7L6XB(compileStatement);
    }

    public final void OooooOo() {
        if (((Method) beginTransactionMethod$delegate.getValue()) == null || ((Method) getThreadSessionMethod$delegate.getValue()) == null) {
            cWbN6pumKk();
            return;
        }
        Method method = (Method) beginTransactionMethod$delegate.getValue();
        C8255OooO0o0.OooOO0(method);
        Method method2 = (Method) getThreadSessionMethod$delegate.getValue();
        C8255OooO0o0.OooOO0(method2);
        Object invoke = method2.invoke(this.delegate, (Object[]) null);
        if (invoke != null) {
            method.invoke(invoke, new Object[]{0, null, 0, null});
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final boolean Oooooo() {
        return this.delegate.isReadOnly();
    }

    public final void cWbN6pumKk() {
        this.delegate.beginTransaction();
    }

    public final void close() {
        this.delegate.close();
    }

    public final String getPath() {
        return this.delegate.getPath();
    }

    public final int getVersion() {
        return this.delegate.getVersion();
    }

    public final boolean isOpen() {
        return this.delegate.isOpen();
    }

    public final boolean o00000() {
        return this.delegate.isWriteAheadLoggingEnabled();
    }

    public final void o00000O(long j) {
        this.delegate.setPageSize(j);
    }

    public final int o0000Ooo(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() != 0) {
            int size = contentValues.size();
            int length = objArr.length + size;
            Object[] objArr2 = new Object[length];
            StringBuilder sb = new StringBuilder("UPDATE ");
            sb.append(CONFLICT_VALUES[3]);
            sb.append("WorkSpec SET ");
            int i = 0;
            for (String next : contentValues.keySet()) {
                sb.append(i > 0 ? "," : "");
                sb.append(next);
                objArr2[i] = contentValues.get(next);
                sb.append("=?");
                i++;
            }
            for (int i2 = size; i2 < length; i2++) {
                objArr2[i2] = objArr[i2 - size];
            }
            if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
                sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
            }
            C2624OooO00o OoooOoo = OoooOoo(sb.toString());
            eyd3OXAZgV.SJowARcXwM(OoooOoo, objArr2);
            return ((C2636OyIbF7L6XB) OoooOoo).OooO();
        }
        throw new IllegalArgumentException("Empty values".toString());
    }

    public final boolean o000OOo() {
        return this.delegate.inTransaction();
    }

    public final void o00O0O(Object[] objArr) {
        this.delegate.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final long o00Oo0() {
        return this.delegate.getMaximumSize();
    }

    public final boolean oo000o() {
        return this.delegate.yieldIfContendedSafely();
    }
}
