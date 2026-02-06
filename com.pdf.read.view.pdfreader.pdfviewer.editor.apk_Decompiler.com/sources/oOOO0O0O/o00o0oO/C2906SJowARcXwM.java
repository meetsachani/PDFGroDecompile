package oOOO0O0O.o00o0oO;

import android.database.Cursor;
import androidx.room.BsUTWEAMAI;
import androidx.work.impl.model.SystemIdInfo;
import java.util.ArrayList;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2486Oooo00O;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0oO.SJowARcXwM  reason: case insensitive filesystem */
public final class C2906SJowARcXwM implements C2908cWbN6pumKk {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfSystemIdInfo;
    private final C2486Oooo00O __preparedStmtOfRemoveSystemIdInfo;
    private final C2486Oooo00O __preparedStmtOfRemoveSystemIdInfo_1;

    public C2906SJowARcXwM(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfSystemIdInfo = new C2907Wja3o2vx62(bsUTWEAMAI, 2);
        this.__preparedStmtOfRemoveSystemIdInfo = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 2);
        this.__preparedStmtOfRemoveSystemIdInfo_1 = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 3);
    }

    public final void BsUTWEAMAI(int i, String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfRemoveSystemIdInfo.HISPj7KHQ7();
        if (str == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.OoooOo0(1, str);
        }
        HISPj7KHQ7.ooOO(2, (long) i);
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfRemoveSystemIdInfo.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void DxDJysLV5r(SystemIdInfo systemIdInfo) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfSystemIdInfo.R7N8DF4OVS(systemIdInfo);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: androidx.work.impl.model.SystemIdInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r4v0 */
    /* JADX WARNING: type inference failed for: r4v3 */
    /* JADX WARNING: type inference failed for: r4v5 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.work.impl.model.SystemIdInfo HISPj7KHQ7(int r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?"
            r1 = 2
            oOOO0O0O.o00OoOO0.OooOooO r0 = oOOO0O0O.o00OoOO0.C2484OooOooO.Wja3o2vx62(r1, r0)
            r2 = 1
            if (r7 != 0) goto L_0x000e
            r0.o0OO00O(r2)
            goto L_0x0011
        L_0x000e:
            r0.OoooOo0(r2, r7)
        L_0x0011:
            long r6 = (long) r6
            r0.ooOO(r1, r6)
            androidx.room.BsUTWEAMAI r6 = r5.__db
            r6.BsUTWEAMAI()
            androidx.room.BsUTWEAMAI r6 = r5.__db
            android.database.Cursor r6 = oOOO0O0O.o0OoooOo.C5505OooOOO0.o00000o0(r6, r0)
            java.lang.String r7 = "work_spec_id"
            int r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r6, r7)     // Catch:{ all -> 0x0053 }
            java.lang.String r1 = "generation"
            int r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r6, r1)     // Catch:{ all -> 0x0053 }
            java.lang.String r2 = "system_id"
            int r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoOO(r6, r2)     // Catch:{ all -> 0x0053 }
            boolean r3 = r6.moveToFirst()     // Catch:{ all -> 0x0053 }
            r4 = 0
            if (r3 == 0) goto L_0x0055
            boolean r3 = r6.isNull(r7)     // Catch:{ all -> 0x0053 }
            if (r3 == 0) goto L_0x0040
            goto L_0x0044
        L_0x0040:
            java.lang.String r4 = r6.getString(r7)     // Catch:{ all -> 0x0053 }
        L_0x0044:
            int r7 = r6.getInt(r1)     // Catch:{ all -> 0x0053 }
            int r1 = r6.getInt(r2)     // Catch:{ all -> 0x0053 }
            androidx.work.impl.model.SystemIdInfo r2 = new androidx.work.impl.model.SystemIdInfo     // Catch:{ all -> 0x0053 }
            r2.<init>(r4, r7, r1)     // Catch:{ all -> 0x0053 }
            r4 = r2
            goto L_0x0055
        L_0x0053:
            r7 = move-exception
            goto L_0x005c
        L_0x0055:
            r6.close()
            r0.release()
            return r4
        L_0x005c:
            r6.close()
            r0.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oO.C2906SJowARcXwM.HISPj7KHQ7(int, java.lang.String):androidx.work.impl.model.SystemIdInfo");
    }

    public final void R7N8DF4OVS(String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfRemoveSystemIdInfo_1.HISPj7KHQ7();
        if (str == null) {
            HISPj7KHQ7.o0OO00O(1);
        } else {
            HISPj7KHQ7.OoooOo0(1, str);
        }
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfRemoveSystemIdInfo_1.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final SystemIdInfo Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "id");
        return HISPj7KHQ7(oyIbF7L6XB.HISPj7KHQ7(), oyIbF7L6XB.Wja3o2vx62());
    }

    public final ArrayList eyd3OXAZgV() {
        C2484OooOooO Wja3o2vx62 = C2484OooOooO.Wja3o2vx62(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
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
}
