package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.applovin.impl.f6;
import com.applovin.impl.g1;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdType;
import com.facebook.gamingservices.Wja3o2vx62;
import com.facebook.login.cWbN6pumKk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00ooo0.C3430Wja3o2vx62;
import org.json.JSONArray;
import org.json.JSONObject;

public class d implements AppLovinBroadcastManager.Receiver {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final c f3498b;
    private final List c = Collections.synchronizedList(new ArrayList());

    public interface a {
        void a(b bVar);
    }

    public d(k kVar) {
        this.a = kVar;
        this.f3498b = new c(kVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(c.a aVar) {
        if (aVar == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdPersistenceManager", "Ad failed to persist");
                return;
            }
            return;
        }
        this.c.add(aVar);
        if (((Boolean) this.a.a(l4.U0)).booleanValue()) {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.a.p0().b(n4.C);
        this.f3498b.a();
    }

    private void e() {
        String str = (String) this.a.p0().a(n4.C);
        if (str != null) {
            JSONArray jsonArray = JsonUtils.toJsonArray(str, new JSONArray());
            for (int length = jsonArray.length() - 1; length >= 0; length--) {
                c.a a2 = c.a.a(JsonUtils.getJSONObject(jsonArray, length, new JSONObject()), this.a);
                if (a2 != null) {
                    if (a(a2)) {
                        long c2 = a2.c() - SystemClock.elapsedRealtime();
                        this.a.g().d(y1.K, CollectionUtils.map("details", "ttl = " + c2 + "ms"));
                    } else {
                        this.c.add(0, a2);
                    }
                }
            }
        }
    }

    private void f() {
        this.a.q0().a((w4) new f6(this.a, "loadPersistedAdFilesQueueAndCleanupAsync", new C3430Wja3o2vx62(this, 0)), r5.b.OTHER);
    }

    private void h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            try {
                for (c.a a2 : this.c) {
                    arrayList.add(a2.a());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.a.p0().b(n4.C, new JSONArray(arrayList).toString());
    }

    public void a(t tVar, a aVar) {
        if (aVar == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().b("AdPersistenceManager", "Persisted ad could not be retrieved: listener is null");
            }
            g1.a("Persisted ad could not be retrieved: listener is null", new Object[0]);
        } else if (tVar == null) {
            a(aVar, (c.a) null, (t) null, "Persisted ad could not be retrieved: adZone is null");
        } else {
            this.a.g().a(y1.H, tVar, (AppLovinError) null);
            c.a a2 = a(tVar.g());
            this.f3498b.a(a2, (c.C0018c) new cWbN6pumKk((Object) this, (Object) aVar, (Object) a2, (Object) tVar));
        }
    }

    public void b() {
        f();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    public void g() {
        this.a.q0().a((w4) new f6(this.a, "resetManagerState", new C3430Wja3o2vx62(this, 1)), r5.b.OTHER);
    }

    public void onReceive(Intent intent, Map map) {
        h();
    }

    private void d(c.a aVar) {
        if (aVar != null && this.c.remove(aVar)) {
            this.f3498b.b(aVar);
        }
    }

    public void b(b bVar) {
        if (bVar != null) {
            this.a.g().a(y1.E, bVar);
            this.f3498b.b(bVar, new Wja3o2vx62(this, 28));
        }
    }

    private boolean b(c.a aVar) {
        long b2 = aVar.b();
        return (b2 == 0 || b2 == k.n()) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        e();
        a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, c.a aVar2, t tVar, b bVar, String str) {
        if (bVar == null || StringUtils.isValidString(str)) {
            a(aVar, aVar2, tVar, str);
        } else {
            a(aVar, bVar, aVar2);
        }
    }

    public void a(b bVar) {
        if (bVar != null) {
            d(c.a.a(bVar));
        }
    }

    private c.a a(AppLovinAdType appLovinAdType) {
        c.a aVar;
        synchronized (this.c) {
            try {
                Iterator it2 = this.c.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        aVar = null;
                        break;
                    }
                    aVar = (c.a) it2.next();
                    if (aVar.f().equals(appLovinAdType) && !a(aVar) && b(aVar)) {
                        break;
                    }
                }
                this.c.remove(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private void a(a aVar, c.a aVar2, t tVar, String str) {
        if (aVar != null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdPersistenceManager", str);
            }
            aVar.a((b) null);
            this.f3498b.b(aVar2);
            this.a.g().a(y1.J, tVar, new AppLovinError(-1, str));
        }
    }

    private void a(a aVar, b bVar, c.a aVar2) {
        if (aVar != null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdPersistenceManager", "Loading persisted ad");
            }
            aVar.a(bVar);
            this.f3498b.b(aVar2);
            this.a.g().a(y1.I, bVar);
        }
    }

    private boolean a(c.a aVar) {
        return ((Long) this.a.a(l4.W0)).longValue() + SystemClock.elapsedRealtime() >= aVar.c();
    }

    private void a() {
        synchronized (this.c) {
            this.f3498b.a((List) new ArrayList(this.c));
        }
    }
}
