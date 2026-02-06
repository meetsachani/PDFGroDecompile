package oOOO0O0O.o00OooO0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import kotlin.jvm.functions.Function4;

/* renamed from: oOOO0O0O.o00OooO0.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C2639Wja3o2vx62 implements SQLiteDatabase.CursorFactory {
    public final /* synthetic */ Function4 HISPj7KHQ7;

    public /* synthetic */ C2639Wja3o2vx62(C2635HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) this.HISPj7KHQ7.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }
}
