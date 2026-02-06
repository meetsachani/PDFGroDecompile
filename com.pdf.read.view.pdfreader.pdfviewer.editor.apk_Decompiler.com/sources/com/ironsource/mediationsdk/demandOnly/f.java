package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.ac;
import com.ironsource.mb;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.c;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.i;
import com.ironsource.mediationsdk.demandOnly.o;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ta;
import com.ironsource.ug;
import com.ironsource.uj;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public class f implements i.b {
    private final ta a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, g> f4942b = new ConcurrentHashMap<>();
    private final ug<ISDemandOnlyInterstitialListener> c;

    public f(List<NetworkSettings> list, uj ujVar, c cVar, ug<ISDemandOnlyInterstitialListener> ugVar, String str, String str2, ta taVar) {
        String sessionId = IronSourceUtils.getSessionId();
        boolean j = ujVar.j();
        com.ironsource.mediationsdk.f fVar = new com.ironsource.mediationsdk.f(ujVar.g(), sessionId);
        this.a = taVar;
        this.c = ugVar;
        for (NetworkSettings next : list) {
            if (next.isIronSource()) {
                AbstractAdapter a2 = cVar.a(next, next.getInterstitialSettings(), true);
                if (a2 != null) {
                    g gVar = new g(str, str2, next, this.c.a(next.getSubProviderId()), ujVar.e(), a2, new e(fVar));
                    gVar.a(j);
                    this.f4942b.put(next.getSubProviderId(), gVar);
                }
            } else {
                c cVar2 = cVar;
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("cannot load " + next.getProviderTypeForReflection());
            }
        }
    }

    public ConcurrentHashMap<String, g> a() {
        return this.f4942b;
    }

    public boolean b(String str) {
        g gVar = this.f4942b.get(str);
        if (gVar != null) {
            return gVar.a();
        }
        this.a.a(ac.IS_DO_INSTANCE_NOT_FOUND_IN_AVAILABILITY_CHECK, str);
        return false;
    }

    public void a(@NotNull h.d dVar) {
        String c2 = dVar.c();
        String b2 = dVar.b();
        try {
            g gVar = this.f4942b.get(c2);
            if (gVar == null) {
                this.a.a(ac.IS_DO_INSTANCE_NOT_FOUND_IN_LOAD, c2);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.c.a(c2).onInterstitialAdLoadFailed(c2, buildNonExistentInstanceError);
            } else if (TextUtils.isEmpty(b2)) {
                gVar.c();
            } else {
                gVar.a((o) new o.a(IronSourceAES.decode(mb.b().c(), b2)));
            }
        } catch (Exception e) {
            StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e, "loadInterstitial exception ");
            SJowARcXwM.append(e.getMessage());
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError(SJowARcXwM.toString());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.c.a(c2).onInterstitialAdLoadFailed(c2, buildLoadFailedError);
        }
    }

    public void a(String str) {
        try {
            g gVar = this.f4942b.get(str);
            if (gVar == null) {
                this.a.a(ac.IS_DO_INSTANCE_NOT_FOUND_IN_SHOW, str);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.c.a(str).onInterstitialAdShowFailed(str, buildNonExistentInstanceError);
                return;
            }
            gVar.b();
        } catch (Exception e) {
            StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e, "showInterstitial exception ");
            SJowARcXwM.append(e.getMessage());
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError("Interstitial", SJowARcXwM.toString());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.c.a(str).onInterstitialAdShowFailed(str, buildShowFailedError);
        }
    }
}
