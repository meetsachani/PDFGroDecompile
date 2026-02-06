package com.ironsource;

import com.ironsource.d9;
import com.ironsource.ji;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.FeaturesManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class zt implements ji, ji.a {
    @NotNull
    private Map<String, w> a = new LinkedHashMap();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ro f5393b = new ro();
    @NotNull
    private final ReadWriteLock c = new ReentrantReadWriteLock();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.ironsource.yt[] r0 = com.ironsource.yt.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.yt r1 = com.ironsource.yt.CurrentlyLoadedAdsAndFullHistory     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.yt r1 = com.ironsource.yt.CurrentlyLoadedAds     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.yt r1 = com.ironsource.yt.Off     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zt.a.<clinit>():void");
        }
    }

    private final void b() {
        xt sessionHistoryConfig = FeaturesManager.getInstance().getSessionHistoryConfig();
        ro roVar = this.f5393b;
        C8255OooO0o0.OooOO0o(sessionHistoryConfig, "configuration");
        roVar.a(a(sessionHistoryConfig));
        this.f5393b.a(a());
    }

    public int a(@NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        this.c.readLock().lock();
        try {
            w wVar = this.a.get(ad_unit.toString());
            return wVar != null ? wVar.a() : 0;
        } finally {
            this.c.readLock().unlock();
        }
    }

    @NotNull
    public List<String> a() {
        this.c.readLock().lock();
        try {
            Map<String, w> map = this.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : map.entrySet()) {
                if (((w) next.getValue()).b()) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            List<String> o0000oo0 = OooOO0.o0000oo0(linkedHashMap.keySet());
            this.c.readLock().unlock();
            return o0000oo0;
        } catch (Throwable th) {
            this.c.readLock().unlock();
            throw th;
        }
    }

    @NotNull
    public JSONObject a(@NotNull ju juVar) {
        C8255OooO0o0.OooOOO0(juVar, d9.a.t);
        this.c.readLock().lock();
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry next : this.a.entrySet()) {
                String str = (String) next.getKey();
                JSONObject b2 = ((w) next.getValue()).a(juVar);
                if (b2.length() > 0) {
                    jSONObject.put(str, b2);
                }
            }
            return jSONObject;
        } finally {
            this.c.readLock().unlock();
        }
    }

    public void a(@NotNull au auVar) {
        C8255OooO0o0.OooOOO0(auVar, "historyRecord");
        this.c.writeLock().lock();
        try {
            n0 a2 = auVar.a();
            String valueOf = String.valueOf(a2 != null ? a2.b() : null);
            Map<String, w> map = this.a;
            w wVar = map.get(valueOf);
            if (wVar == null) {
                wVar = new w();
                map.put(valueOf, wVar);
            }
            wVar.a(auVar.a(new gu()));
            this.c.writeLock().unlock();
            b();
        } catch (Throwable th) {
            this.c.writeLock().unlock();
            throw th;
        }
    }

    @NotNull
    public Map<String, JSONObject> a(@NotNull xt xtVar) {
        Map<String, JSONObject> map;
        C8255OooO0o0.OooOOO0(xtVar, "configuration");
        this.c.readLock().lock();
        try {
            int i = a.a[xtVar.a().ordinal()];
            if (i == 1) {
                map = HISPj7KHQ7.OyIbF7L6XB(new Pair(ne.x1, a(ju.FullHistory)), new Pair(ne.y1, a(ju.CurrentlyLoadedAds)));
            } else if (i == 2) {
                map = HISPj7KHQ7.OyIbF7L6XB(new Pair(ne.y1, a(ju.CurrentlyLoadedAds)));
            } else if (i == 3) {
                map = HISPj7KHQ7.BsUTWEAMAI();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return map;
        } finally {
            this.c.readLock().unlock();
        }
    }
}
