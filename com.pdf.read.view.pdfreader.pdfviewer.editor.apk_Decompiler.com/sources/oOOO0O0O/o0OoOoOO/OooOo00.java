package oOOO0O0O.o0OOOoOo;

import android.content.Context;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import oOOO0O0O.o0OOOo.C4043OooO00o;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoO0.C4091HISPj7KHQ7;
import oOOO0O0O.o0OOo00.OooO00o;
import oOOO0O0O.o0OOo00.OooO0OO;
import oOOO0O0O.o0OOo000.HISPj7KHQ7;
import oOOO0O0O.o0OOo000.eyd3OXAZgV;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

public final class OooOo00 implements C4102OooOOoo {
    private static volatile C4103OooOo0 instance;
    private final C4214HISPj7KHQ7 eventClock;
    private final eyd3OXAZgV scheduler;
    private final OooO00o uploader;
    private final C4214HISPj7KHQ7 uptimeClock;

    public OooOo00(C4214HISPj7KHQ7 hISPj7KHQ7, C4214HISPj7KHQ7 hISPj7KHQ72, eyd3OXAZgV eyd3oxazgv, OooO00o oooO00o, OooO0OO oooO0OO) {
        this.eventClock = hISPj7KHQ7;
        this.uptimeClock = hISPj7KHQ72;
        this.scheduler = eyd3oxazgv;
        this.uploader = oooO00o;
        oooO0OO.eyd3OXAZgV();
    }

    public static OooOo00 HISPj7KHQ7() {
        C4103OooOo0 oooOo0 = instance;
        if (oooOo0 != null) {
            return oooOo0.eyd3OXAZgV();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0OOOoOo.OooO0o, java.lang.Object] */
    public static void eyd3OXAZgV(Context context) {
        if (instance == null) {
            synchronized (OooOo00.class) {
                try {
                    if (instance == null) {
                        ? obj = new Object();
                        obj.Wja3o2vx62(context);
                        instance = obj.HISPj7KHQ7();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.o0OOOoOo.OyIbF7L6XB, java.lang.Object] */
    public final void BsUTWEAMAI(OooO0OO oooO0OO, C4043OooO00o oooO00o) {
        eyd3OXAZgV eyd3oxazgv = this.scheduler;
        C4095OooO0o0 BsUTWEAMAI = oooO0OO.DxDJysLV5r().BsUTWEAMAI(oooO0OO.Wja3o2vx62().eyd3OXAZgV());
        ? obj = new Object();
        obj.DxDJysLV5r(new HashMap());
        obj.cWbN6pumKk(this.eventClock.getTime());
        obj.OooO0Oo(this.uptimeClock.getTime());
        obj.OooO0OO(oooO0OO.BsUTWEAMAI());
        obj.R7N8DF4OVS(new OooO(oooO0OO.HISPj7KHQ7(), oooO0OO.eyd3OXAZgV()));
        obj.BsUTWEAMAI(oooO0OO.Wja3o2vx62().HISPj7KHQ7());
        if (!(oooO0OO.Wja3o2vx62().DxDJysLV5r() == null || oooO0OO.Wja3o2vx62().DxDJysLV5r().HISPj7KHQ7() == null)) {
            obj.OooO00o(oooO0OO.Wja3o2vx62().DxDJysLV5r().HISPj7KHQ7());
        }
        oooO0OO.Wja3o2vx62().getClass();
        ((HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(BsUTWEAMAI, obj.Wja3o2vx62(), oooO00o);
    }

    public final C4101OooOOo0 DxDJysLV5r(C4097OooO0oo oooO0oo) {
        Set unmodifiableSet = oooO0oo instanceof C4097OooO0oo ? Collections.unmodifiableSet(((C4091HISPj7KHQ7) oooO0oo).BsUTWEAMAI()) : Collections.singleton(new C4049eyd3OXAZgV("proto"));
        C4094OooO0Oo HISPj7KHQ7 = C4099OooOOOo.HISPj7KHQ7();
        oooO0oo.getClass();
        HISPj7KHQ7.Wja3o2vx62("cct");
        HISPj7KHQ7.eyd3OXAZgV(((C4091HISPj7KHQ7) oooO0oo).DxDJysLV5r());
        return new C4101OooOOo0(unmodifiableSet, HISPj7KHQ7.HISPj7KHQ7(), this);
    }

    public final OooO00o Wja3o2vx62() {
        return this.uploader;
    }
}
