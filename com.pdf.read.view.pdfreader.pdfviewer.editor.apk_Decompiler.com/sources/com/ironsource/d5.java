package com.ironsource;

import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class d5 implements zp {
    @NotNull
    private final u2 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f4685b;
    private boolean c;

    public d5(@NotNull u2 u2Var, @NotNull e eVar) {
        C8255OooO0o0.OooOOO0(u2Var, "adTools");
        C8255OooO0o0.OooOOO0(eVar, "auctionHandler");
        this.a = u2Var;
        this.f4685b = eVar;
    }

    /* access modifiers changed from: private */
    public static final void a(d5 d5Var, ImpressionDataListener impressionDataListener, ImpressionData impressionData) {
        C8255OooO0o0.OooOOO0(d5Var, "this$0");
        C8255OooO0o0.OooOOO0(impressionDataListener, "$listener");
        IronLog ironLog = IronLog.CALLBACK;
        u2 u2Var = d5Var.a;
        ironLog.verbose(m1.a(u2Var, "onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + impressionData, (String) null, 2, (Object) null));
        impressionDataListener.onImpressionSuccess(impressionData);
    }

    private final void a(xk xkVar, m5 m5Var, String str) {
        if (m5Var != null) {
            ImpressionData a2 = m5Var.a(str);
            if (a2 != null) {
                Iterator it2 = new HashSet(xkVar.a()).iterator();
                while (it2.hasNext()) {
                    this.a.e(new C6610SJowARcXwM(this, 0, (ImpressionDataListener) it2.next(), a2));
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.error(m1.a(this.a, "reportImpressionDataToPublisher - no auctionResponseItem or listener", (String) null, 2, (Object) null));
        this.a.e().h().g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
    }

    public void a(@NotNull z zVar, @Nullable String str, @NotNull xk xkVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        C8255OooO0o0.OooOOO0(xkVar, "publisherDataHolder");
        this.f4685b.a(zVar.h(), zVar.q(), zVar.l(), str);
        a(xkVar, zVar.h(), str);
    }

    public void a(@NotNull List<? extends z> list, @NotNull z zVar) {
        C8255OooO0o0.OooOOO0(list, "waterfallInstances");
        C8255OooO0o0.OooOOO0(zVar, "winnerInstance");
        if (!this.c) {
            this.c = true;
            m5 h = zVar.h();
            this.f4685b.a(h, zVar.q(), zVar.l());
            ArrayList arrayList = new ArrayList();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (z zVar2 : list) {
                arrayList.add(zVar2.o());
                concurrentHashMap.put(zVar2.o(), zVar2.h());
            }
            this.f4685b.a((ArrayList<String>) arrayList, (ConcurrentHashMap<String, m5>) concurrentHashMap, zVar.q(), zVar.l(), h);
        }
    }
}
