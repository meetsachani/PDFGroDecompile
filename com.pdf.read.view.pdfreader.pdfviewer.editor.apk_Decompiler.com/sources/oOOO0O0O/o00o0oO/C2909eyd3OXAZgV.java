package oOOO0O0O.o00o0oO;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import androidx.work.impl.model.Dependency;
import java.util.ArrayList;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o00o0oO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2909eyd3OXAZgV implements C2892HISPj7KHQ7 {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfDependency;

    public C2909eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfDependency = new C2907Wja3o2vx62(bsUTWEAMAI, 0);
    }

    public final void DxDJysLV5r(Dependency dependency) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfDependency.R7N8DF4OVS(dependency);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }

    public final ArrayList HISPj7KHQ7(String str) {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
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

    public final boolean Wja3o2vx62(String str) {
        boolean z = true;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            boolean z2 = false;
            if (o00000o0.moveToFirst()) {
                if (o00000o0.getInt(0) == 0) {
                    z = false;
                }
                z2 = z;
            }
            return z2;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }

    public final boolean eyd3OXAZgV(String str) {
        boolean z = true;
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            Wja3o2vx62.o0OO00O(1);
        } else {
            Wja3o2vx62.OoooOo0(1, str);
        }
        this.__db.BsUTWEAMAI();
        Cursor o00000o0 = C5505OooOOO0.o00000o0(this.__db, Wja3o2vx62);
        try {
            boolean z2 = false;
            if (o00000o0.moveToFirst()) {
                if (o00000o0.getInt(0) == 0) {
                    z = false;
                }
                z2 = z;
            }
            return z2;
        } finally {
            o00000o0.close();
            Wja3o2vx62.release();
        }
    }
}
