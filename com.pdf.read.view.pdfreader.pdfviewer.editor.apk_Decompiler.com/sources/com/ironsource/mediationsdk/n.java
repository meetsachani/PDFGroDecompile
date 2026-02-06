package com.ironsource.mediationsdk;

import com.ironsource.ah;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.fr;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.t5;
import java.util.HashMap;
import java.util.Map;

public class n {
    private static final n f = new n();
    private final Map<String, Long> a = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, Boolean> f4969b = new HashMap();
    private int c;
    private int d;
    private int e;

    public class a implements Runnable {
        final /* synthetic */ IronSource.AD_UNIT a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f4970b;
        final /* synthetic */ String c;

        public a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError, String str) {
            this.a = ad_unit;
            this.f4970b = ironSourceError;
            this.c = str;
        }

        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            n.this.a(this.a, this.f4970b);
            n.this.f4969b.put(this.c, Boolean.FALSE);
        }
    }

    private n() {
    }

    private int a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return this.d;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return this.c;
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return this.e;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.warning("ad unit not supported - " + ad_unit);
        return 0;
    }

    public synchronized void b(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        if (!b(ad_unit)) {
            String ad_unit2 = ad_unit.toString();
            if (!this.a.containsKey(ad_unit2)) {
                a(ad_unit, ironSourceError);
                return;
            }
            long a2 = ((long) a(ad_unit)) * 1000;
            long currentTimeMillis = System.currentTimeMillis() - this.a.get(ad_unit2).longValue();
            if (currentTimeMillis > a2) {
                a(ad_unit, ironSourceError);
                return;
            }
            this.f4969b.put(ad_unit2, Boolean.TRUE);
            long j = a2 - currentTimeMillis;
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("delaying callback by " + j);
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(ad_unit, ironSourceError, ad_unit2), j);
        }
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            nVar = f;
        }
        return nVar;
    }

    public synchronized boolean b(IronSource.AD_UNIT ad_unit) {
        if (!this.f4969b.containsKey(ad_unit.toString())) {
            return false;
        }
        return this.f4969b.get(ad_unit.toString()).booleanValue();
    }

    public void a(IronSource.AD_UNIT ad_unit, int i) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            this.d = i;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            this.c = i;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            this.e = i;
        } else {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning("ad unit not supported - " + ad_unit);
        }
    }

    /* access modifiers changed from: private */
    public void a(IronSource.AD_UNIT ad_unit, IronSourceError ironSourceError) {
        this.a.put(ad_unit.toString(), Long.valueOf(System.currentTimeMillis()));
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            fr.a().a(ironSourceError);
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            ah.a().a(ironSourceError);
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            t5.a().a(ironSourceError);
        } else {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning("ad unit not supported - " + ad_unit);
        }
    }
}
