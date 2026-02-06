package oOOO0O0O.oOo0000O;

import io.grpc.InternalChannelz$ChannelTrace$Event$Severity;
import io.grpc.internal.OooO00o;
import io.grpc.internal.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7551HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7590Oooo0oO;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7599OoooOo0;
import oOOO0O0O.oO00ooOo.C7601OoooOoo;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.o0000O;
import oOOO0O0O.oO00ooOo.o0OoOo0;

/* renamed from: oOOO0O0O.oOo0000O.o0000o  reason: case insensitive filesystem */
public final class C9660o0000o extends C7609OoooooO {
    public List BsUTWEAMAI;
    public final eyd3OXAZgV DxDJysLV5r;
    public final C7601OoooOoo HISPj7KHQ7;
    public final /* synthetic */ OooO00o OooO00o;
    public o0000O OyIbF7L6XB;
    public o00000O R7N8DF4OVS;
    public boolean SJowARcXwM;
    public final C7595OoooO0O Wja3o2vx62;
    public boolean cWbN6pumKk;
    public final OooOo00 eyd3OXAZgV;

    public C9660o0000o(OooO00o oooO00o, C7601OoooOoo ooooOoo) {
        this.OooO00o = oooO00o;
        this.BsUTWEAMAI = ooooOoo.HISPj7KHQ7();
        if (oooO00o.authorityOverride != null) {
            List OooO00o2 = OooO00o(ooooOoo.HISPj7KHQ7());
            C7599OoooOo0 DxDJysLV5r2 = ooooOoo.DxDJysLV5r();
            DxDJysLV5r2.DxDJysLV5r(OooO00o2);
            ooooOoo = DxDJysLV5r2.eyd3OXAZgV();
        }
        this.HISPj7KHQ7 = ooooOoo;
        C7595OoooO0O Wja3o2vx622 = C7595OoooO0O.Wja3o2vx62("Subchannel", oooO00o.SJowARcXwM());
        this.Wja3o2vx62 = Wja3o2vx622;
        int Oooo00o = oooO00o.maxTraceEvents;
        long OooO0o = ((C9674o000O0oo) oooO00o.timeProvider).OooO0o();
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(Wja3o2vx622, Oooo00o, OooO0o, "Subchannel for " + ooooOoo.HISPj7KHQ7());
        this.DxDJysLV5r = eyd3oxazgv;
        this.eyd3OXAZgV = new OooOo00(eyd3oxazgv, oooO00o.timeProvider);
    }

    public static List OooO00o(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C7578OooOoOO oooOoOO = (C7578OooOoOO) it2.next();
            List HISPj7KHQ72 = oooOoOO.HISPj7KHQ7();
            C7616eyd3OXAZgV Wja3o2vx622 = oooOoOO.Wja3o2vx62();
            Wja3o2vx622.getClass();
            C7551HISPj7KHQ7 hISPj7KHQ7 = new C7551HISPj7KHQ7(Wja3o2vx622);
            hISPj7KHQ7.Wja3o2vx62(C7578OooOoOO.HISPj7KHQ7);
            arrayList.add(new C7578OooOoOO(HISPj7KHQ72, hISPj7KHQ7.HISPj7KHQ7()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final Object BsUTWEAMAI() {
        C5505OooOOO0.OoooOoO(this.cWbN6pumKk, "Subchannel is not started");
        return this.R7N8DF4OVS;
    }

    public final C7555OooO0OO DxDJysLV5r() {
        return this.eyd3OXAZgV;
    }

    public final void OyIbF7L6XB(List list) {
        OooO00o oooO00o = this.OooO00o;
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        this.BsUTWEAMAI = list;
        if (oooO00o.authorityOverride != null) {
            list = OooO00o(list);
        }
        this.R7N8DF4OVS.OooOooo(list);
    }

    public final void R7N8DF4OVS() {
        this.OooO00o.HISPj7KHQ7.DxDJysLV5r();
        C5505OooOOO0.OoooOoO(this.cWbN6pumKk, "not started");
        this.R7N8DF4OVS.OooOoo();
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [java.lang.Object, oOOO0O0O.oO00ooOo.Oooo0O0] */
    public final void SJowARcXwM(o0OoOo0 o0oooo0) {
        OooO00o oooO00o = this.OooO00o;
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        C5505OooOOO0.OoooOoO(!this.cWbN6pumKk, "already started");
        C5505OooOOO0.OoooOoO(!this.SJowARcXwM, "already shutdown");
        C5505OooOOO0.OoooOoO(!oooO00o.terminating, "Channel is being terminated");
        this.cWbN6pumKk = true;
        List HISPj7KHQ72 = this.HISPj7KHQ7.HISPj7KHQ7();
        String SJowARcXwM2 = oooO00o.SJowARcXwM();
        String Oooo0o0 = oooO00o.userAgent;
        OooOO0O Oooo0o = oooO00o.backoffPolicyProvider;
        C9623Oooo00o OooOO0 = oooO00o.transportFactory;
        ScheduledExecutorService Oooo = oooO00o.transportFactory.Oooo();
        C5382OooOo Oooo0oO = oooO00o.stopwatchSupplier;
        C9663o0000o0o o0000o0o = new C9663o0000o0o(this, o0oooo0);
        C7590Oooo0oO Oooo0O0 = oooO00o.channelz;
        C9608OooOOo Wja3o2vx622 = oooO00o.callTracerFactory.Wja3o2vx62();
        List Oooo0oo = oooO00o.transportFilters;
        eyd3OXAZgV eyd3oxazgv = this.DxDJysLV5r;
        o00000O o00000o = new o00000O(HISPj7KHQ72, SJowARcXwM2, Oooo0o0, Oooo0o, OooOO0, Oooo, Oooo0oO, oooO00o.HISPj7KHQ7, o0000o0o, Oooo0O0, Wja3o2vx622, eyd3oxazgv, this.Wja3o2vx62, this.eyd3OXAZgV, Oooo0oo);
        eyd3OXAZgV OooOo0o = oooO00o.channelTracer;
        ? obj = new Object();
        obj.Wja3o2vx62("Child Subchannel started");
        obj.eyd3OXAZgV(InternalChannelz$ChannelTrace$Event$Severity.CT_INFO);
        obj.BsUTWEAMAI(((C9674o000O0oo) oooO00o.timeProvider).OooO0o());
        obj.DxDJysLV5r(o00000o);
        OooOo0o.BsUTWEAMAI(obj.HISPj7KHQ7());
        this.R7N8DF4OVS = o00000o;
        oooO00o.channelz.DxDJysLV5r(o00000o);
        oooO00o.subchannels.add(o00000o);
    }

    public final List Wja3o2vx62() {
        this.OooO00o.HISPj7KHQ7.DxDJysLV5r();
        C5505OooOOO0.OoooOoO(this.cWbN6pumKk, "not started");
        return this.BsUTWEAMAI;
    }

    public final void cWbN6pumKk() {
        o0000O o0000o;
        OooO00o oooO00o = this.OooO00o;
        oooO00o.HISPj7KHQ7.DxDJysLV5r();
        if (this.R7N8DF4OVS == null) {
            this.SJowARcXwM = true;
            return;
        }
        if (!this.SJowARcXwM) {
            this.SJowARcXwM = true;
        } else if (oooO00o.terminating && (o0000o = this.OyIbF7L6XB) != null) {
            o0000o.HISPj7KHQ7();
            this.OyIbF7L6XB = null;
        } else {
            return;
        }
        if (!oooO00o.terminating) {
            this.OyIbF7L6XB = oooO00o.HISPj7KHQ7.eyd3OXAZgV(new o0000O00(new Wja3o2vx62(this, 22)), 5, TimeUnit.SECONDS, oooO00o.transportFactory.Oooo());
        } else {
            this.R7N8DF4OVS.DxDJysLV5r(OooO00o.R7N8DF4OVS);
        }
    }

    public final C7616eyd3OXAZgV eyd3OXAZgV() {
        return this.HISPj7KHQ7.Wja3o2vx62();
    }

    public final String toString() {
        return this.Wja3o2vx62.toString();
    }
}
