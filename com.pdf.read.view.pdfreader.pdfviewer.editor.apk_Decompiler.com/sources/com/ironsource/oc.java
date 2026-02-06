package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class oc {
    public static final int e = -1;
    private Runnable a = new a();

    /* renamed from: b  reason: collision with root package name */
    private int f5038b;
    /* access modifiers changed from: private */
    public o c;
    private zm d;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            if (oc.this.c != null) {
                oc.this.c.a();
            }
        }
    }

    public oc(int i, o oVar) {
        this.c = oVar;
        this.f5038b = i;
    }

    public boolean b() {
        return this.f5038b > 0;
    }

    public void a() {
        if (b() && this.d != null) {
            IronLog.INTERNAL.verbose("canceling expiration timer");
            this.d.e();
            this.d = null;
        }
    }

    public void a(long j) {
        if (b()) {
            long millis = TimeUnit.MINUTES.toMillis((long) this.f5038b) - Math.max(j, 0);
            if (millis > 0) {
                a();
                this.d = new zm(millis, this.a, true);
                Calendar instance = Calendar.getInstance();
                instance.add(14, (int) millis);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("loaded ads will expire on: " + instance.getTime() + " in " + String.format(Locale.getDefault(), "%.2f", new Object[]{Double.valueOf((((double) millis) / 1000.0d) / 60.0d)}) + " minutes");
                return;
            }
            IronLog.INTERNAL.verbose("no delay - onAdExpired called");
            this.c.a();
        }
    }
}
