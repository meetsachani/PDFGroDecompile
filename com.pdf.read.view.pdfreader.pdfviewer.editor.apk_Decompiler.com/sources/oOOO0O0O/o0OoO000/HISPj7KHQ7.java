package oOOO0O0O.o0OOo000;

import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4043OooO00o;
import oOOO0O0O.o0OOOoO0.C4092Wja3o2vx62;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.OooO00o;
import oOOO0O0O.o0OOOoOo.OooOo00;
import oOOO0O0O.o0OOOoo0.BsUTWEAMAI;
import oOOO0O0O.o0OOOoo0.OooO0OO;
import oOOO0O0O.o0OOOooo.C4126HISPj7KHQ7;
import oOOO0O0O.o0OOo00.C4129OooO0o0;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00O.eyd3OXAZgV;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;

public final class HISPj7KHQ7 implements eyd3OXAZgV {
    private static final Logger LOGGER = Logger.getLogger(OooOo00.class.getName());
    private final BsUTWEAMAI backendRegistry;
    private final oOOO0O0O.o0OOo00O.BsUTWEAMAI eventStore;
    private final Executor executor;
    private final C4137Wja3o2vx62 guard;
    private final C4129OooO0o0 workScheduler;

    public HISPj7KHQ7(Executor executor2, BsUTWEAMAI bsUTWEAMAI, C4129OooO0o0 oooO0o0, oOOO0O0O.o0OOo00O.BsUTWEAMAI bsUTWEAMAI2, C4137Wja3o2vx62 wja3o2vx62) {
        this.executor = executor2;
        this.backendRegistry = bsUTWEAMAI;
        this.workScheduler = oooO0o0;
        this.eventStore = bsUTWEAMAI2;
        this.guard = wja3o2vx62;
    }

    /* JADX INFO: finally extract failed */
    public static void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, C4095OooO0o0 oooO0o0, OooO00o oooO00o) {
        OooO oooO = (OooO) hISPj7KHQ7.eventStore;
        oooO.getClass();
        C4126HISPj7KHQ7.Wja3o2vx62("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oooO0o0.DxDJysLV5r(), oooO00o.OooO0O0(), oooO0o0.Wja3o2vx62());
        SQLiteDatabase OooO0oo = oooO.OooO0oo();
        OooO0oo.beginTransaction();
        try {
            Long DxDJysLV5r = OooO.DxDJysLV5r(oooO, oooO00o, oooO0o0, OooO0oo);
            OooO0oo.setTransactionSuccessful();
            OooO0oo.endTransaction();
            long longValue = DxDJysLV5r.longValue();
            if (longValue >= 1) {
                new eyd3OXAZgV(longValue, oooO0o0, oooO00o);
            }
            hISPj7KHQ7.workScheduler.Wja3o2vx62(oooO0o0, 1);
        } catch (Throwable th) {
            OooO0oo.endTransaction();
            throw th;
        }
    }

    public static /* synthetic */ void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, C4095OooO0o0 oooO0o0, C4043OooO00o oooO00o, OooO00o oooO00o2) {
        hISPj7KHQ7.getClass();
        try {
            OooO0OO HISPj7KHQ7 = ((oOOO0O0O.o0OOOoo0.OooO00o) hISPj7KHQ7.backendRegistry).HISPj7KHQ7(oooO0o0.Wja3o2vx62());
            if (HISPj7KHQ7 == null) {
                String str = "Transport backend '" + oooO0o0.Wja3o2vx62() + "' is not registered";
                LOGGER.warning(str);
                oooO00o.Wja3o2vx62(new IllegalArgumentException(str));
                return;
            }
            ((OooO) hISPj7KHQ7.guard).Oooo000(new OyIbF7L6XB(hISPj7KHQ7, 9, oooO0o0, ((C4092Wja3o2vx62) HISPj7KHQ7).Wja3o2vx62(oooO00o2)));
            oooO00o.Wja3o2vx62((Exception) null);
        } catch (Exception e) {
            LOGGER.warning("Error scheduling event " + e.getMessage());
            oooO00o.Wja3o2vx62(e);
        }
    }

    public final void eyd3OXAZgV(C4095OooO0o0 oooO0o0, OooO00o oooO00o, C4043OooO00o oooO00o2) {
        this.executor.execute(new C3377HISPj7KHQ7((Object) this, (Object) oooO0o0, (Object) oooO00o2, (Object) oooO00o, 20));
    }
}
