package oOOO0O0O.o0OOo00;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOo00O.C4133OooO0oO;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;

public final /* synthetic */ class OyIbF7L6XB implements C4136HISPj7KHQ7, C4133OooO0oO, Continuation {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ long o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OyIbF7L6XB(ConfigFetchHandler configFetchHandler, long j, HashMap hashMap) {
        this.o0000OO = configFetchHandler;
        this.o0000OO0 = j;
        this.o0000OOO = hashMap;
    }

    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        LogEventDropped$Reason logEventDropped$Reason = (LogEventDropped$Reason) this.o0000OOO;
        String num = Integer.toString(logEventDropped$Reason.getNumber());
        String str = (String) this.o0000OO;
        boolean booleanValue = ((Boolean) OooO.Oooo0o(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, num}), new C3962HISPj7KHQ7(5))).booleanValue();
        long j = this.o0000OO0;
        if (!booleanValue) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(logEventDropped$Reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", (String) null, contentValues);
        } else {
            sQLiteDatabase.execSQL(C0810OooO0o.OooO0oO("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?", j), new String[]{str, Integer.toString(logEventDropped$Reason.getNumber())});
        }
        return null;
    }

    public Object execute() {
        OooO00o.cWbN6pumKk((OooO00o) this.o0000OO, (C4095OooO0o0) ((C4099OooOOOo) this.o0000OOO), this.o0000OO0);
        return null;
    }

    public Object then(Task task) {
        return ((ConfigFetchHandler) this.o0000OO).lambda$fetch$0(this.o0000OO0, (HashMap) ((Map) this.o0000OOO), task);
    }

    public /* synthetic */ OyIbF7L6XB(Object obj, long j, Object obj2) {
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OO0 = j;
    }
}
