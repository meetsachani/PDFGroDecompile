package com.ironsource.mediationsdk.logger;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronSourceLogger;

public class b extends IronSourceLogger {
    private static final String e = "publisher";
    /* access modifiers changed from: private */
    public LogListener c;
    private boolean d;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceLogger.IronSourceTag f4962b;
        final /* synthetic */ int c;

        public a(String str, IronSourceLogger.IronSourceTag ironSourceTag, int i) {
            this.a = str;
            this.f4962b = ironSourceTag;
            this.c = i;
        }

        public void run() {
            if (b.this.c != null && this.a != null) {
                b.this.c.onLog(this.f4962b, this.a, this.c);
            }
        }
    }

    private b() {
        super("publisher");
    }

    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        a aVar = new a(str, ironSourceTag, i);
        if (this.d) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(aVar);
        } else {
            IronSourceThreadManager.INSTANCE.postPublisherCallback(aVar);
        }
    }

    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th != null) {
            log(ironSourceTag, th.getMessage(), 3);
        }
    }

    public b(LogListener logListener, int i) {
        super("publisher", i);
        this.c = logListener;
        this.d = false;
    }

    public void a(LogListener logListener) {
        this.c = logListener;
    }

    public void a(boolean z) {
        this.d = z;
    }
}
