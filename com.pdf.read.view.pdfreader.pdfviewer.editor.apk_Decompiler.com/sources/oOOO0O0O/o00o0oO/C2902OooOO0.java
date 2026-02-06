package oOOO0O0O.o00o0oO;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import androidx.work.impl.model.WorkTag;
import java.util.ArrayList;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2486Oooo00O;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o00o0oO.OooOO0  reason: case insensitive filesystem */
public final class C2902OooOO0 implements C2893OooO {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfWorkTag;
    private final C2486Oooo00O __preparedStmtOfDeleteByWorkSpecId;

    public C2902OooOO0(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfWorkTag = new C2907Wja3o2vx62(bsUTWEAMAI, 6);
        this.__preparedStmtOfDeleteByWorkSpecId = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 17);
    }

    public final ArrayList HISPj7KHQ7(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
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

    public final void Wja3o2vx62(WorkTag workTag) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfWorkTag.R7N8DF4OVS(workTag);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }
}
