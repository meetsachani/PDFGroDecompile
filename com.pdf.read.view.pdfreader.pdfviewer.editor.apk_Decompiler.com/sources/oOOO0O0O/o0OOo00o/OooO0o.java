package oOOO0O0O.o0OOo00O;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import oOOO0O0O.o0OOOooO.C4118OooO0O0;
import oOOO0O0O.o0OOOooO.C4119OooO0OO;

public final /* synthetic */ class OooO0o implements C4133OooO0oO {
    public final /* synthetic */ long o0000OO0;

    public /* synthetic */ OooO0o(long j) {
        this.o0000OO0 = j;
    }

    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
        long j = this.o0000OO0;
        try {
            Cursor cursor = rawQuery;
            cursor.moveToNext();
            long j2 = cursor.getLong(0);
            int i = C4119OooO0OO.HISPj7KHQ7;
            C4118OooO0O0 oooO0O0 = new C4118OooO0O0();
            oooO0O0.eyd3OXAZgV(j2);
            oooO0O0.Wja3o2vx62(j);
            return oooO0O0.HISPj7KHQ7();
        } finally {
            rawQuery.close();
        }
    }
}
