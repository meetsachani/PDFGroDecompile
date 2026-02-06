package oOOO0O0O.o00o0oO;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import androidx.work.impl.model.WorkName;
import java.util.ArrayList;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o00o0oO.OooO0O0  reason: case insensitive filesystem */
public final class C2895OooO0O0 implements C2894OooO00o {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfWorkName;

    public C2895OooO0O0(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfWorkName = new C2907Wja3o2vx62(bsUTWEAMAI, 3);
    }

    public final ArrayList HISPj7KHQ7(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT name FROM workname WHERE work_spec_id=?");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            ArrayList arrayList = new ArrayList(o00000o0.getCount());
            while (o00000o0.moveToNext()) {
                arrayList.add(o00000o0.isNull(0) ? null : o00000o0.getString(0));
            }
            return arrayList;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final void Wja3o2vx62(WorkName workName) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfWorkName.R7N8DF4OVS(workName);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }
}
