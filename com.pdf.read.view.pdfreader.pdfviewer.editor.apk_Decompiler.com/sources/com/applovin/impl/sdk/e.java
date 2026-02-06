package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.c;
import com.applovin.impl.t;
import java.util.HashMap;
import java.util.Map;

public class e {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3499b;
    private final Object c = new Object();
    private final Map d = new HashMap();
    private final Map e = new HashMap();

    public e(k kVar) {
        this.a = kVar;
        this.f3499b = kVar.O();
        for (t tVar : t.a()) {
            this.d.put(tVar, new q());
            this.e.put(tVar, new q());
        }
    }

    private q c(t tVar) {
        synchronized (this.c) {
            try {
                q b2 = b(tVar);
                if (b2.b() > 0) {
                    return b2;
                }
                q d2 = d(tVar);
                return d2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private q d(t tVar) {
        q qVar;
        synchronized (this.c) {
            try {
                qVar = (q) this.d.get(tVar);
                if (qVar == null) {
                    qVar = new q();
                    this.d.put(tVar, qVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public void a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.c) {
            try {
                d(appLovinAdImpl.getAdZone()).a(appLovinAdImpl);
                if (o.a()) {
                    o oVar = this.f3499b;
                    oVar.a("AdPreloadManager", "Ad enqueued: " + appLovinAdImpl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.c) {
            c(appLovinAdImpl.getAdZone()).b(appLovinAdImpl);
        }
    }

    public AppLovinAdImpl e(t tVar) {
        c cVar;
        synchronized (this.c) {
            try {
                q d2 = d(tVar);
                if (d2.b() > 0) {
                    b(tVar).a(d2.a());
                    cVar = new c(tVar, this.a);
                } else {
                    cVar = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (cVar != null) {
            if (o.a()) {
                o oVar = this.f3499b;
                oVar.a("AdPreloadManager", "Retrieved ad of zone " + tVar + "...");
            }
        } else if (o.a()) {
            o oVar2 = this.f3499b;
            oVar2.a("AdPreloadManager", "Unable to retrieve ad of zone " + tVar + "...");
        }
        return cVar;
    }

    public AppLovinAdBase f(t tVar) {
        AppLovinAdImpl d2;
        synchronized (this.c) {
            d2 = c(tVar).d();
        }
        return d2;
    }

    private q b(t tVar) {
        q qVar;
        synchronized (this.c) {
            try {
                qVar = (q) this.e.get(tVar);
                if (qVar == null) {
                    qVar = new q();
                    this.e.put(tVar, qVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public AppLovinAdImpl a(t tVar) {
        AppLovinAdImpl a2;
        synchronized (this.c) {
            a2 = c(tVar).a();
        }
        return a2;
    }
}
