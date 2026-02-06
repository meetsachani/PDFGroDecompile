package oOOO0O0O.o00OooO0;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import kotlin.jvm.functions.Function4;
import oOOO0O0O.o00Ooo0o.C2625OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C2635HISPj7KHQ7 implements Function4 {
    public final /* synthetic */ C2625OyIbF7L6XB o0000OO0;

    public /* synthetic */ C2635HISPj7KHQ7(C2625OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        C8255OooO0o0.OooOO0(sQLiteQuery);
        this.o0000OO0.DxDJysLV5r(new C2638SJowARcXwM(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
