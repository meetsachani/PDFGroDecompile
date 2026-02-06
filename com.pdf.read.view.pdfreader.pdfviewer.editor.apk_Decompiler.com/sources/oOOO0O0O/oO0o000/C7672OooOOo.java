package oOOO0O0O.oO0O000;

import io.grpc.ChannelLogger$ChannelLogLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7608Oooooo0;
import oOOO0O0O.oO00ooOo.C7614Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO00ooOo.o0000O;
import oOOO0O0O.oO00ooOo.o0000O0O;
import oOOO0O0O.oO00ooOo.o0000OO0;
import oOOO0O0O.oO00ooOo.o000OO;
import oOOO0O0O.oOo0000O.C9674o000O0oo;
import oOOO0O0O.oOo0000O.oo0oOO0;

/* renamed from: oOOO0O0O.oO0O000.OooOOo  reason: case insensitive filesystem */
public final class C7672OooOOo extends C7629ooOO {
    /* access modifiers changed from: private */
    public static final C7614Wja3o2vx62 ADDRESS_TRACKER_ATTR_KEY = new C7614Wja3o2vx62("addressTrackerKey");
    public final OooO0o BsUTWEAMAI = new OooO0o();
    private final C7604OooooO0 childHelper;
    private o0000O detectionTimerHandle;
    /* access modifiers changed from: private */
    public Long detectionTimerStartNanos;
    private final C7555OooO0OO logger;
    private final BsUTWEAMAI switchLb;
    private final o0000OO0 syncContext;
    /* access modifiers changed from: private */
    public oo0oOO0 timeProvider;
    private final ScheduledExecutorService timeService;

    public C7672OooOOo(C7604OooooO0 oooooO0) {
        C9674o000O0oo o000o0oo = oo0oOO0.o00000oo;
        C7555OooO0OO Wja3o2vx62 = oooooO0.Wja3o2vx62();
        this.logger = Wja3o2vx62;
        C7668OooO0oO oooO0oO = new C7668OooO0oO(this, oooooO0);
        this.childHelper = oooO0oO;
        this.switchLb = new BsUTWEAMAI(oooO0oO);
        o0000OO0 DxDJysLV5r = oooooO0.DxDJysLV5r();
        C5505OooOOO0.OoooO0O(DxDJysLV5r, "syncContext");
        this.syncContext = DxDJysLV5r;
        ScheduledExecutorService eyd3OXAZgV = oooooO0.eyd3OXAZgV();
        C5505OooOOO0.OoooO0O(eyd3OXAZgV, "timeService");
        this.timeService = eyd3OXAZgV;
        this.timeProvider = o000o0oo;
        Wja3o2vx62.HISPj7KHQ7(ChannelLogger$ChannelLogLevel.DEBUG, "OutlierDetection lb created.");
    }

    public static boolean OooO00o(List list) {
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((C7578OooOoOO) it2.next()).HISPj7KHQ7().size();
            if (i > 1) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList OooO0OO(OooO0o oooO0o, int i) {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it2 = oooO0o.values().iterator();
        while (it2.hasNext()) {
            C7667OooO0o0 oooO0o0 = (C7667OooO0o0) it2.next();
            if (oooO0o0.R7N8DF4OVS() >= ((long) i)) {
                arrayList.add(oooO0o0);
            }
        }
        return arrayList;
    }

    public final C7622o0000oO HISPj7KHQ7(C7607Oooooo oooooo) {
        this.logger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.DEBUG, "Received resolution result: {0}", oooooo);
        OooO oooO = (OooO) oooooo.eyd3OXAZgV();
        ArrayList arrayList = new ArrayList();
        for (C7578OooOoOO HISPj7KHQ7 : oooooo.HISPj7KHQ7()) {
            arrayList.addAll(HISPj7KHQ7.HISPj7KHQ7());
        }
        OooO0o oooO0o = this.BsUTWEAMAI;
        oooO0o.keySet().retainAll(arrayList);
        oooO0o.OooO00o(oooO);
        oooO0o.R7N8DF4OVS(oooO, arrayList);
        this.switchLb.OooO0oo(oooO.cWbN6pumKk.HISPj7KHQ7);
        if (oooO.BsUTWEAMAI == null && oooO.R7N8DF4OVS == null) {
            o0000O o0000o = this.detectionTimerHandle;
            if (o0000o != null) {
                o0000o.HISPj7KHQ7();
                this.detectionTimerStartNanos = null;
                oooO0o.HISPj7KHQ7();
            }
        } else {
            Long l = this.detectionTimerStartNanos;
            Long l2 = oooO.HISPj7KHQ7;
            Long valueOf = l == null ? l2 : Long.valueOf(Math.max(0, l2.longValue() - (((C9674o000O0oo) this.timeProvider).OooO0o() - this.detectionTimerStartNanos.longValue())));
            o0000O o0000o2 = this.detectionTimerHandle;
            if (o0000o2 != null) {
                o0000o2.HISPj7KHQ7();
                oooO0o.cWbN6pumKk();
            }
            o0000OO0 o0000oo0 = this.syncContext;
            OooO00o oooO00o = new OooO00o(this, oooO, this.logger, false, 7);
            long longValue = valueOf.longValue();
            long longValue2 = l2.longValue();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            ScheduledExecutorService scheduledExecutorService = this.timeService;
            o0000oo0.getClass();
            o000OO o000oo = new o000OO(oooO00o);
            this.detectionTimerHandle = new o0000O(o000oo, scheduledExecutorService.scheduleWithFixedDelay(new o0000O0O(o0000oo0, o000oo, oooO00o, longValue2), longValue, longValue2, timeUnit));
        }
        BsUTWEAMAI bsUTWEAMAI = this.switchLb;
        C7608Oooooo0 DxDJysLV5r = oooooo.DxDJysLV5r();
        DxDJysLV5r.DxDJysLV5r(oooO.cWbN6pumKk.Wja3o2vx62);
        bsUTWEAMAI.DxDJysLV5r(DxDJysLV5r.HISPj7KHQ7());
        return C7622o0000oO.HISPj7KHQ7;
    }

    public final void R7N8DF4OVS() {
        this.switchLb.R7N8DF4OVS();
    }

    public final void eyd3OXAZgV(C7622o0000oO o0000oo) {
        this.switchLb.eyd3OXAZgV(o0000oo);
    }
}
