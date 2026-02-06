package oOOO0O0O.o00OoOO0;

import androidx.room.RoomDatabase$JournalMode;
import com.facebook.appevents.UserDataStore;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOOO.C2506eyd3OXAZgV;
import oOOO0O0O.o00OoOOo.C2512Wja3o2vx62;
import oOOO0O0O.o00OoOOo.C2514eyd3OXAZgV;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OoOO0.OooOOo  reason: case insensitive filesystem */
public final class C2473OooOOo extends C2466HISPj7KHQ7 {
    private final List<C2476OooOo0> callbacks;
    private final C2465DxDJysLV5r configuration;
    private final C2506eyd3OXAZgV connectionPool;
    private final C2479OooOoO openDelegate = new C2479OooOoO();
    private C2628Wja3o2vx62 supportDatabase;

    public C2473OooOOo(C2465DxDJysLV5r dxDJysLV5r, C2475OooOOoo oooOOoo) {
        this.configuration = dxDJysLV5r;
        List<C2476OooOo0> list = dxDJysLV5r.BsUTWEAMAI;
        this.callbacks = list == null ? EmptyList.INSTANCE : list;
        this.connectionPool = new C2512Wja3o2vx62(new C2514eyd3OXAZgV((C2629cWbN6pumKk) oooOOoo.invoke(C2465DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r, OooOO0.o0000Oo0(new C2474OooOOo0(new eyd3OXAZgV(this, 1)), list == null ? EmptyList.INSTANCE : list)))));
        boolean z = dxDJysLV5r.cWbN6pumKk == RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING;
        C2629cWbN6pumKk eyd3OXAZgV = eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            eyd3OXAZgV.setWriteAheadLoggingEnabled(z);
        }
    }

    public static Unit HISPj7KHQ7(C2473OooOOo oooOOo, C2628Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        oooOOo.supportDatabase = wja3o2vx62;
        return Unit.INSTANCE;
    }

    public final Object BsUTWEAMAI(boolean z, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        return this.connectionPool.SJowARcXwM(z, function2, eyd3oxazgv);
    }

    public final boolean DxDJysLV5r() {
        C2628Wja3o2vx62 wja3o2vx62 = this.supportDatabase;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.isOpen();
        }
        return false;
    }

    public final void Wja3o2vx62() {
        this.connectionPool.close();
    }

    public final C2629cWbN6pumKk eyd3OXAZgV() {
        C2514eyd3OXAZgV Wja3o2vx62;
        C2506eyd3OXAZgV eyd3oxazgv = this.connectionPool;
        C2512Wja3o2vx62 wja3o2vx62 = eyd3oxazgv instanceof C2512Wja3o2vx62 ? (C2512Wja3o2vx62) eyd3oxazgv : null;
        if (wja3o2vx62 == null || (Wja3o2vx62 = wja3o2vx62.Wja3o2vx62()) == null) {
            return null;
        }
        return Wja3o2vx62.HISPj7KHQ7();
    }
}
