package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.NotNull;

public class y7 implements Callable<c8> {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5356b;
    private final AdData c;
    private final a8 d;
    private final z7 e;
    private final NetworkSettings f;

    public class a implements BiddingDataCallback {
        final /* synthetic */ ib a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BlockingQueue f5357b;

        public a(ib ibVar, BlockingQueue blockingQueue) {
            this.a = ibVar;
            this.f5357b = blockingQueue;
        }

        public void onFailure(@NotNull String str) {
            this.f5357b.add(new c8(y7.this.d(), y7.this.c(), (Map<String, Object>) null, ib.a(this.a), str));
        }

        public void onSuccess(@NotNull Map<String, Object> map) {
            this.f5357b.add(new c8(y7.this.d(), y7.this.c(), map, ib.a(this.a), (String) null));
        }
    }

    public y7(int i, String str, AdData adData, a8 a8Var, z7 z7Var, NetworkSettings networkSettings) {
        this.a = i;
        this.f5356b = str;
        this.c = adData;
        this.d = a8Var;
        this.e = z7Var;
        this.f = networkSettings;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0058, code lost:
        if (r2 == null) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006c, code lost:
        if (r2 == null) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x006e, code lost:
        r2.a(r0);
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.ironsource.c8 call() throws java.lang.Exception {
        /*
            r4 = this;
            com.ironsource.ib r0 = new com.ironsource.ib
            r0.<init>()
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.c()
            r2.append(r3)
            java.lang.String r3 = " fetching bidding data"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.verbose(r2)
            java.util.concurrent.ArrayBlockingQueue r1 = new java.util.concurrent.ArrayBlockingQueue
            r2 = 1
            r1.<init>(r2)
            com.ironsource.y7$a r2 = new com.ironsource.y7$a
            r2.<init>(r0, r1)
            com.ironsource.a8 r0 = r4.b()     // Catch:{ Exception -> 0x0036, NoClassDefFoundError -> 0x0034 }
            com.ironsource.mediationsdk.adunit.adapter.utility.AdData r3 = r4.c     // Catch:{ Exception -> 0x0036, NoClassDefFoundError -> 0x0034 }
            r0.collectBiddingData(r3, r2)     // Catch:{ Exception -> 0x0036, NoClassDefFoundError -> 0x0034 }
            goto L_0x0071
        L_0x0034:
            r0 = move-exception
            goto L_0x0038
        L_0x0036:
            r0 = move-exception
            goto L_0x005b
        L_0x0038:
            com.ironsource.q9 r2 = com.ironsource.q9.d()
            r2.a((java.lang.Throwable) r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while calling collectBiddingData - "
            r2.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            r2.error(r0)
            com.ironsource.z7 r2 = r4.e
            if (r2 == 0) goto L_0x0071
            goto L_0x006e
        L_0x005b:
            java.lang.String r2 = "Exception while calling collectBiddingData - "
            java.lang.StringBuilder r2 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.SJowARcXwM(r0, r2)
            java.lang.String r0 = oOOO0O0O.o00oO0o.C3038OoooO.OooO0Oo(r0, r2)
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            r2.error(r0)
            com.ironsource.z7 r2 = r4.e
            if (r2 == 0) goto L_0x0071
        L_0x006e:
            r2.a((java.lang.String) r0)
        L_0x0071:
            com.ironsource.z7 r0 = r4.e
            if (r0 == 0) goto L_0x007a
            com.ironsource.mediationsdk.model.NetworkSettings r2 = r4.f
            r0.a((com.ironsource.mediationsdk.model.NetworkSettings) r2)
        L_0x007a:
            java.lang.Object r0 = r1.take()
            com.ironsource.c8 r0 = (com.ironsource.c8) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.y7.call():com.ironsource.c8");
    }

    public a8 b() {
        return this.d;
    }

    public String c() {
        return this.f5356b;
    }

    public int d() {
        return this.a;
    }
}
