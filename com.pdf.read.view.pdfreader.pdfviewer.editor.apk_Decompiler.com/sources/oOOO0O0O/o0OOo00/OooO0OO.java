package oOOO0O0O.o0OOo00;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOo00O.BsUTWEAMAI;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;

public final class OooO0OO {
    private final Executor executor;
    private final C4137Wja3o2vx62 guard;
    private final C4129OooO0o0 scheduler;
    private final BsUTWEAMAI store;

    public OooO0OO(Executor executor2, BsUTWEAMAI bsUTWEAMAI, C4129OooO0o0 oooO0o0, C4137Wja3o2vx62 wja3o2vx62) {
        this.executor = executor2;
        this.store = bsUTWEAMAI;
        this.scheduler = oooO0o0;
        this.guard = wja3o2vx62;
    }

    /* JADX INFO: finally extract failed */
    public static void HISPj7KHQ7(OooO0OO oooO0OO) {
        SQLiteDatabase OooO0oo = ((OooO) oooO0OO.store).OooO0oo();
        OooO0oo.beginTransaction();
        try {
            List<C4099OooOOOo> list = (List) OooO.Oooo0o(OooO0oo.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new C3962HISPj7KHQ7(6));
            OooO0oo.setTransactionSuccessful();
            OooO0oo.endTransaction();
            for (C4099OooOOOo Wja3o2vx62 : list) {
                oooO0OO.scheduler.Wja3o2vx62(Wja3o2vx62, 1);
            }
        } catch (Throwable th) {
            OooO0oo.endTransaction();
            throw th;
        }
    }

    public final void eyd3OXAZgV() {
        this.executor.execute(new C3381OooO0Oo(this, 27));
    }
}
