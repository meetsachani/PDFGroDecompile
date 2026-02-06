package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: com.moloco.sdk.internal.services.bidtoken.providers.OooO0Oo  reason: case insensitive filesystem */
public final class C6907OooO0Oo implements OooO0OO {
    public final List HISPj7KHQ7;

    public C6907OooO0Oo(List list) {
        C8255OooO0o0.OooOOO0(list, "signalProviders");
        this.HISPj7KHQ7 = list;
    }

    public final Object HISPj7KHQ7() {
        List list = this.HISPj7KHQ7;
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(list, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (Object next : list) {
            linkedHashMap.put(C8256OooO0oO.Wja3o2vx62(((OooO00o) next).getClass()), next);
        }
        Object obj = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(OooOOO.class));
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.SDKInitStateSignalProvider");
        boolean z = ((OooOOO) obj).HISPj7KHQ7;
        Object obj2 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(OooOOO0.class));
        C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.PrivacyStateSignalProvider");
        MolocoPrivacy.PrivacySettings privacySettings = ((OooOOO0) obj2).Wja3o2vx62;
        Object obj3 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(OooOO0.class));
        C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.MemorySignalProvider");
        OooO Wja3o2vx622 = ((OooOO0) obj3).Wja3o2vx62();
        Object obj4 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(BsUTWEAMAI.class));
        C8255OooO0o0.OooOO0O(obj4, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.AppDirInfoSignalProvider");
        DxDJysLV5r dxDJysLV5r = ((BsUTWEAMAI) obj4).Wja3o2vx62;
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ADISignalProvider", "[CBT] ADI providing " + dxDJysLV5r.HISPj7KHQ7, false, 4, (Object) null);
        Object obj5 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(C6911OooOO0o.class));
        C8255OooO0o0.OooOO0O(obj5, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.NetworkInfoSignalProvider");
        OooOO0O oooOO0O = ((C6911OooOO0o) obj5).Wja3o2vx62;
        Object obj6 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(OyIbF7L6XB.class));
        C8255OooO0o0.OooOO0O(obj6, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.BatteryInfoSignalProvider");
        SJowARcXwM sJowARcXwM = ((OyIbF7L6XB) obj6).Wja3o2vx62;
        Object obj7 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(eyd3OXAZgV.class));
        C8255OooO0o0.OooOO0O(obj7, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.AdvertisingSignalProvider");
        C8255OooO0o0 HISPj7KHQ72 = ((eyd3OXAZgV) obj7).HISPj7KHQ7();
        Object obj8 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(OooO0o.class));
        C8255OooO0o0.OooOO0O(obj8, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.DeviceSignalProvider");
        C6908OooO0o0 oooO0o0 = ((OooO0o) obj8).eyd3OXAZgV;
        Object obj9 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(cWbN6pumKk.class));
        C8255OooO0o0.OooOO0O(obj9, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.AudioSignalProvider");
        R7N8DF4OVS r7n8df4ovs = ((cWbN6pumKk) obj9).Wja3o2vx62;
        Object obj10 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(Wja3o2vx62.class));
        C8255OooO0o0.OooOO0O(obj10, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.AccessibilitySignalProvider");
        HISPj7KHQ7 hISPj7KHQ7 = ((Wja3o2vx62) obj10).Wja3o2vx62;
        Object obj11 = linkedHashMap.get(C8256OooO0oO.Wja3o2vx62(C6910OooO0oo.class));
        C8255OooO0o0.OooOO0O(obj11, "null cannot be cast to non-null type com.moloco.sdk.internal.services.bidtoken.providers.IlrdSignalProvider");
        return new OooO0O0(z, privacySettings, Wja3o2vx622, dxDJysLV5r, oooOO0O, sJowARcXwM, HISPj7KHQ72, oooO0o0, r7n8df4ovs, hISPj7KHQ7, ((C6910OooO0oo) obj11).Wja3o2vx62);
    }

    public final void a() {
        for (OooO00o a : this.HISPj7KHQ7) {
            a.a();
        }
    }

    public final boolean b() {
        List<OooO00o> list = this.HISPj7KHQ7;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (OooO00o oooO00o : list) {
                boolean b2 = oooO00o.b();
                if (b2) {
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.info$default(molocoLogger, "ClientBidTokenSignalProviderImpl", "[CBT] Signal provider " + oooO00o.c() + " needs refresh", (Throwable) null, false, 12, (Object) null);
                    continue;
                }
                if (b2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String c() {
        return "ClientBidTokenSignalProviderImpl";
    }
}
