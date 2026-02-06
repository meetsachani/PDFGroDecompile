package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class hp extends hx {
    @NotNull
    private final u2 e;
    @NotNull
    private final u1 f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public hp(@NotNull u2 u2Var, @NotNull u1 u1Var) {
        super(u2Var, u1Var);
        C8255OooO0o0.OooOOO0(u2Var, EventKeys.tools);
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        this.e = u2Var;
        this.f = u1Var;
    }

    private final j5 b() {
        return new j5("", new JSONObject(), (m5) null, 0, "");
    }

    private final Map<String, g0> c() {
        jv g = this.f.b().g();
        List<NetworkSettings> m = this.f.m();
        ArrayList arrayList = new ArrayList();
        for (T next : m) {
            NetworkSettings networkSettings = (NetworkSettings) next;
            if ((g == null || g.a(networkSettings, this.f.b().a())) && !networkSettings.isBidder(this.f.b().a())) {
                arrayList.add(next);
            }
        }
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(arrayList, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NetworkSettings networkSettings2 = (NetworkSettings) it2.next();
            Pair pair = new Pair(networkSettings2.getProviderInstanceName(), new g0(this.e, this.f, networkSettings2));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private final List<m5> d() {
        jv g = this.f.b().g();
        List<NetworkSettings> m = this.f.m();
        ArrayList arrayList = new ArrayList();
        for (T next : m) {
            NetworkSettings networkSettings = (NetworkSettings) next;
            if ((g == null || g.a(networkSettings, this.f.b().a())) && !networkSettings.isBidder(this.f.b().a())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new m5(((NetworkSettings) it2.next()).getProviderInstanceName()));
        }
        return arrayList2;
    }

    public void a(@NotNull c0 c0Var, @NotNull ix ixVar) {
        C8255OooO0o0.OooOOO0(c0Var, "adInstanceFactory");
        C8255OooO0o0.OooOOO0(ixVar, "waterfallFetcherListener");
        IronLog.INTERNAL.verbose(m1.a(this.e, "auction disabled", (String) null, 2, (Object) null));
        a(ixVar, b(), c0Var);
    }

    public final void a(@NotNull ix ixVar, int i, @NotNull String str, @NotNull String str2, @NotNull c0 c0Var) {
        C8255OooO0o0.OooOOO0(ixVar, "waterfallFetcherListener");
        C8255OooO0o0.OooOOO0(str, IronSourceConstants.AUCTION_FALLBACK);
        C8255OooO0o0.OooOOO0(str2, "auctionId");
        C8255OooO0o0.OooOOO0(c0Var, "adInstanceFactory");
        a(ixVar, new j5(str2, new JSONObject(), (m5) null, i, str), c0Var);
    }

    private final void a(ix ixVar, j5 j5Var, c0 c0Var) {
        IronLog.INTERNAL.verbose(m1.a(this.e, (String) null, (String) null, 3, (Object) null));
        ixVar.a(a((List<? extends m5>) d(), c(), j5Var, c0Var));
    }
}
