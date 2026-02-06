package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.ac;
import com.ironsource.mb;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.demandOnly.i;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ta;
import com.ironsource.u6;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class c implements i.a {
    private ConcurrentHashMap<String, d> a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private ta f4939b;

    public c(List<NetworkSettings> list, u6 u6Var, String str, String str2, ta taVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean k = u6Var.k();
        this.f4939b = taVar;
        e eVar = new e(new f(u6Var.d(), sessionId));
        for (NetworkSettings next : list) {
            if (next.isIronSource()) {
                AbstractAdapter a2 = com.ironsource.mediationsdk.c.b().a(next, next.getBannerSettings(), true);
                if (a2 != null) {
                    d dVar = new d(str, str2, next, u6Var.b(), a2, eVar);
                    dVar.a(k);
                    this.a.put(dVar.l(), dVar);
                }
            } else {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("cannot load " + next.getProviderTypeForReflection());
            }
        }
    }

    public void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        d dVar = this.a.get(str);
        if (dVar == null) {
            this.f4939b.a(ac.BN_DO_INSTANCE_NOT_FOUND_IN_LOAD, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            iSDemandOnlyBannerLayout.getListener().a(str, buildNonExistentInstanceError);
            return;
        }
        dVar.a(iSDemandOnlyBannerLayout);
    }

    public void a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        d dVar = this.a.get(str);
        if (dVar == null) {
            this.f4939b.a(ac.BN_DO_INSTANCE_NOT_FOUND_IN_LOAD, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            iSDemandOnlyBannerLayout.getListener().a(str, buildNonExistentInstanceError);
            return;
        }
        dVar.a(iSDemandOnlyBannerLayout, (o) new o.a(IronSourceAES.decode(mb.b().c(), str2)));
    }

    public synchronized void a(String str) {
        d dVar = this.a.get(str);
        if (dVar == null) {
            this.f4939b.a(ac.BN_DO_INSTANCE_NOT_FOUND_IN_DESTROY, str);
            IronLog.API.error(ErrorBuilder.buildNonExistentInstanceError("Banner").getErrorMessage());
            return;
        }
        dVar.r();
    }
}
