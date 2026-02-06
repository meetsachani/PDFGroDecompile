package oOOO0O0O.o00o0oO;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o00o0oO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2890BsUTWEAMAI implements C2891DxDJysLV5r {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfPreference;

    public C2890BsUTWEAMAI(WorkDatabase workDatabase) {
        this.__db = workDatabase;
        this.__insertionAdapterOfPreference = new C2907Wja3o2vx62(workDatabase, 1);
    }

    public final Long HISPj7KHQ7(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT long_value FROM Preference where `key`=?");
        Wja3o2vx62.OoooOo0(1, str);
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            Long l = null;
            if (o00000o0.moveToFirst()) {
                if (!o00000o0.isNull(0)) {
                    l = Long.valueOf(o00000o0.getLong(0));
                }
            }
            return l;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final void Wja3o2vx62(Preference preference) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfPreference.R7N8DF4OVS(preference);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }
}
