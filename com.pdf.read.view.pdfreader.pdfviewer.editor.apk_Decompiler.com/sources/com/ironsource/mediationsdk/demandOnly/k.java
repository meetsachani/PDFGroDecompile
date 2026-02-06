package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.ac;
import com.ironsource.bs;
import com.ironsource.mb;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.i;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.f;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ta;
import com.ironsource.ug;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public class k implements i.c {
    private final ta a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, l> f4946b = new ConcurrentHashMap<>();
    private final ug<ISDemandOnlyRewardedVideoListener> c;

    public k(List<NetworkSettings> list, bs bsVar, c cVar, ug<ISDemandOnlyRewardedVideoListener> ugVar, String str, String str2, ta taVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean d = bsVar.d();
        f fVar = new f(bsVar.k(), sessionId);
        this.a = taVar;
        this.c = ugVar;
        for (NetworkSettings next : list) {
            if (next.isIronSource()) {
                AbstractAdapter a2 = cVar.a(next, next.getRewardedVideoSettings(), true);
                if (a2 != null) {
                    l lVar = new l(str, str2, next, this.c.a(next.getSubProviderId()), bsVar.i(), a2, new e(fVar));
                    lVar.a(d);
                    this.f4946b.put(next.getSubProviderId(), lVar);
                }
            } else {
                c cVar2 = cVar;
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("cannot load " + next.getProviderTypeForReflection());
            }
        }
    }

    public ConcurrentHashMap<String, l> a() {
        return this.f4946b;
    }

    public void b(String str) {
        try {
            l lVar = this.f4946b.get(str);
            if (lVar == null) {
                this.a.a(ac.RV_DO_BUSINESS_INSTANCE_NOT_FOUND_IN_SHOW, str);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.c.a(str).onRewardedVideoAdShowFailed(str, buildNonExistentInstanceError);
                return;
            }
            lVar.e();
        } catch (Exception e) {
            StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e, "showRewardedVideo exception ");
            SJowARcXwM.append(e.getMessage());
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, SJowARcXwM.toString());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.c.a(str).onRewardedVideoAdShowFailed(str, buildShowFailedError);
        }
    }

    public void a(@NotNull h.d dVar) {
        String c2 = dVar.c();
        try {
            l lVar = this.f4946b.get(c2);
            if (lVar == null) {
                this.a.a(ac.RV_DO_BUSINESS_INSTANCE_NOT_FOUND_IN_LOAD, c2);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.c.a(c2).onRewardedVideoAdLoadFailed(c2, buildNonExistentInstanceError);
            } else if (dVar.d()) {
                lVar.b(new o.a(IronSourceAES.decode(mb.b().c(), dVar.b())));
            } else {
                lVar.d();
            }
        } catch (Exception e) {
            StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e, "loadRewardedVideo exception ");
            SJowARcXwM.append(e.getMessage());
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError(SJowARcXwM.toString());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.c.a(c2).onRewardedVideoAdLoadFailed(c2, buildLoadFailedError);
        }
    }

    public boolean a(String str) {
        l lVar = this.f4946b.get(str);
        if (lVar != null) {
            return lVar.a();
        }
        this.a.a(ac.RV_DO_INSTANCE_NOT_FOUND_IN_AVAILABILITY_CHECK, str);
        return false;
    }
}
