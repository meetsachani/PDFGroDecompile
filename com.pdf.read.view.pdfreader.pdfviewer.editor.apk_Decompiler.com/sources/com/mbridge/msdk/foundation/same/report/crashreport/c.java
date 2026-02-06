package com.mbridge.msdk.foundation.same.report.crashreport;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

public class c extends Thread {
    private static volatile c e;
    /* access modifiers changed from: private */
    public final Handler a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private volatile b f5593b;
    private a c;
    /* access modifiers changed from: private */
    public int d = 5000;

    public class b implements Runnable {
        private long a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f5594b;
        private long c;

        private b() {
            this.a = SystemClock.uptimeMillis();
        }

        public void b() {
            this.f5594b = false;
            this.c = SystemClock.uptimeMillis();
            c.this.a.postAtFrontOfQueue(this);
        }

        public void run() {
            synchronized (c.this) {
                this.f5594b = true;
                this.a = SystemClock.uptimeMillis();
            }
        }

        public boolean a() {
            return !this.f5594b || this.a - this.c >= ((long) c.this.d);
        }
    }

    private c() {
        super("AnrMonitor-Thread");
    }

    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (isInterrupted() || (this.f5593b != null && !this.f5593b.f5594b)) {
                try {
                    Thread.sleep((long) this.d);
                } catch (Exception unused) {
                }
            } else {
                synchronized (this) {
                    try {
                        if (this.f5593b == null) {
                            this.f5593b = new b();
                        }
                        this.f5593b.b();
                        long j = (long) this.d;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        while (j > 0) {
                            wait(j);
                            j = ((long) this.d) - (SystemClock.uptimeMillis() - uptimeMillis);
                        }
                        if (!this.f5593b.a()) {
                            a aVar = this.c;
                            if (aVar != null) {
                                aVar.a();
                            }
                        } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.c != null) {
                            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                            this.c.a(d.b(stackTrace), stackTrace);
                        }
                    } catch (InterruptedException e2) {
                        Log.w("AnrMonitor", e2.toString());
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                try {
                    if (e == null) {
                        e = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public c a(int i, a aVar) {
        this.d = i;
        this.c = aVar;
        return this;
    }
}
