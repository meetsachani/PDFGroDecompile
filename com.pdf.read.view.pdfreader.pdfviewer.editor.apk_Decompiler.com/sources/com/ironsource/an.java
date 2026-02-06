package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import java.util.Date;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;

public class an implements SegmentListener {
    private SegmentListener a;

    /* renamed from: b  reason: collision with root package name */
    private final b f4635b;
    protected long c = new Date().getTime();

    public class b extends Thread {
        private Handler a;

        private b() {
        }

        public Handler a() {
            return this.a;
        }

        public void run() {
            Looper.prepare();
            this.a = new Handler();
            Looper.loop();
        }
    }

    public an() {
        b bVar = new b();
        this.f4635b = bVar;
        bVar.start();
    }

    public void a(SegmentListener segmentListener) {
        this.a = segmentListener;
    }

    public void onSegmentReceived(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, OooOOO0.OooO00o("onSegmentReceived(", str, ")"), 1);
        if (a((Object) this.a)) {
            a((Runnable) new C6530OooOO0o(20, (Object) this, (Object) str));
        }
    }

    public void a(Runnable runnable) {
        Handler a2;
        b bVar = this.f4635b;
        if (bVar != null && (a2 = bVar.a()) != null) {
            a2.post(runnable);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.onSegmentReceived(str);
        }
    }

    public boolean a(Object obj) {
        return (obj == null || this.f4635b == null) ? false : true;
    }
}
