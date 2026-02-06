package oOOO0O0O.o0OOo00O;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OooOo.C4757HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo00O.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C4132OooO0o0 implements C4133OooO0oO {
    public final /* synthetic */ C4099OooOOOo o0000OO;
    public final /* synthetic */ long o0000OO0;

    public /* synthetic */ C4132OooO0o0(long j, C4095OooO0o0 oooO0o0) {
        this.o0000OO0 = j;
        this.o0000OO = oooO0o0;
    }

    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.o0000OO0));
        C4099OooOOOo oooOOOo = this.o0000OO;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oooOOOo.Wja3o2vx62(), String.valueOf(C4757HISPj7KHQ7.HISPj7KHQ7(oooOOOo.DxDJysLV5r()))}) < 1) {
            contentValues.put("backend_name", oooOOOo.Wja3o2vx62());
            contentValues.put("priority", Integer.valueOf(C4757HISPj7KHQ7.HISPj7KHQ7(oooOOOo.DxDJysLV5r())));
            sQLiteDatabase.insert("transport_contexts", (String) null, contentValues);
        }
        return null;
    }
}
