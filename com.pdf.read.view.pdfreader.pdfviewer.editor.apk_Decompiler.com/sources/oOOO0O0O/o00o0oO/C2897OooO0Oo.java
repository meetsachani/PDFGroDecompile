package oOOO0O0O.o00o0oO;

import androidx.room.BsUTWEAMAI;
import androidx.work.impl.model.WorkProgress;
import oOOO0O0O.o00OoOO0.C2486Oooo00O;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;

/* renamed from: oOOO0O0O.o00o0oO.OooO0Oo  reason: case insensitive filesystem */
public final class C2897OooO0Oo implements C2896OooO0OO {
    private final BsUTWEAMAI __db;
    private final C2494cWbN6pumKk __insertionAdapterOfWorkProgress;
    private final C2486Oooo00O __preparedStmtOfDelete;
    private final C2486Oooo00O __preparedStmtOfDeleteAll;

    public C2897OooO0Oo(BsUTWEAMAI bsUTWEAMAI) {
        this.__db = bsUTWEAMAI;
        this.__insertionAdapterOfWorkProgress = new C2907Wja3o2vx62(bsUTWEAMAI, 4);
        this.__preparedStmtOfDelete = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 4);
        this.__preparedStmtOfDeleteAll = new com.moloco.sdk.acm.db.BsUTWEAMAI(bsUTWEAMAI, 5);
    }

    public final void HISPj7KHQ7(String str) {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfDelete.HISPj7KHQ7();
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
            this.__preparedStmtOfDelete.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void Wja3o2vx62() {
        this.__db.BsUTWEAMAI();
        C2624OooO00o HISPj7KHQ7 = this.__preparedStmtOfDeleteAll.HISPj7KHQ7();
        this.__db.R7N8DF4OVS();
        try {
            HISPj7KHQ7.OooO();
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
            this.__preparedStmtOfDeleteAll.DxDJysLV5r(HISPj7KHQ7);
        }
    }

    public final void eyd3OXAZgV(WorkProgress workProgress) {
        this.__db.BsUTWEAMAI();
        this.__db.R7N8DF4OVS();
        try {
            this.__insertionAdapterOfWorkProgress.R7N8DF4OVS(workProgress);
            this.__db.OooOo0();
        } finally {
            this.__db.OooO00o();
        }
    }
}
