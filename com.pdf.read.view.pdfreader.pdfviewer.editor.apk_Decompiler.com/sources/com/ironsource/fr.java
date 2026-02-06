package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;

public class fr extends v7 {
    private static final fr d = new fr();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public LevelPlayRewardedVideoBaseListener f4764b = null;
    /* access modifiers changed from: private */
    public LevelPlayRewardedVideoBaseListener c = null;

    public class a implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4765b;

        public a(boolean z, AdInfo adInfo) {
            this.a = z;
            this.f4765b = adInfo;
        }

        public void run() {
            IronLog ironLog;
            String str;
            if (fr.this.f4764b != null) {
                if (this.a) {
                    ((LevelPlayRewardedVideoListener) fr.this.f4764b).onAdAvailable(fr.this.a(this.f4765b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + fr.this.a(this.f4765b);
                } else {
                    ((LevelPlayRewardedVideoListener) fr.this.f4764b).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Placement a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4766b;

        public b(Placement placement, AdInfo adInfo) {
            this.a = placement;
            this.f4766b = adInfo;
        }

        public void run() {
            if (fr.this.c != null) {
                fr.this.c.onAdRewarded(this.a, fr.this.a(this.f4766b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdRewarded() placement = " + this.a + ", adInfo = " + fr.this.a(this.f4766b));
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Placement a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4767b;

        public c(Placement placement, AdInfo adInfo) {
            this.a = placement;
            this.f4767b = adInfo;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                fr.this.f4764b.onAdRewarded(this.a, fr.this.a(this.f4767b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdRewarded() placement = " + this.a + ", adInfo = " + fr.this.a(this.f4767b));
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ IronSourceError a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4768b;

        public d(IronSourceError ironSourceError, AdInfo adInfo) {
            this.a = ironSourceError;
            this.f4768b = adInfo;
        }

        public void run() {
            if (fr.this.c != null) {
                fr.this.c.onAdShowFailed(this.a, fr.this.a(this.f4768b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowFailed() adInfo = " + fr.this.a(this.f4768b) + ", error = " + this.a.getErrorMessage());
            }
        }
    }

    public class e implements Runnable {
        final /* synthetic */ IronSourceError a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4769b;

        public e(IronSourceError ironSourceError, AdInfo adInfo) {
            this.a = ironSourceError;
            this.f4769b = adInfo;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                fr.this.f4764b.onAdShowFailed(this.a, fr.this.a(this.f4769b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdShowFailed() adInfo = " + fr.this.a(this.f4769b) + ", error = " + this.a.getErrorMessage());
            }
        }
    }

    public class f implements Runnable {
        final /* synthetic */ Placement a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4770b;

        public f(Placement placement, AdInfo adInfo) {
            this.a = placement;
            this.f4770b = adInfo;
        }

        public void run() {
            if (fr.this.c != null) {
                fr.this.c.onAdClicked(this.a, fr.this.a(this.f4770b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() placement = " + this.a + ", adInfo = " + fr.this.a(this.f4770b));
            }
        }
    }

    public class g implements Runnable {
        final /* synthetic */ Placement a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4771b;

        public g(Placement placement, AdInfo adInfo) {
            this.a = placement;
            this.f4771b = adInfo;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                fr.this.f4764b.onAdClicked(this.a, fr.this.a(this.f4771b));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClicked() placement = " + this.a + ", adInfo = " + fr.this.a(this.f4771b));
            }
        }
    }

    public class h implements Runnable {
        final /* synthetic */ AdInfo a;

        public h(AdInfo adInfo) {
            this.a = adInfo;
        }

        public void run() {
            if (fr.this.c != null) {
                ((LevelPlayRewardedVideoManualListener) fr.this.c).onAdReady(fr.this.a(this.a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdReady() adInfo = " + fr.this.a(this.a));
            }
        }
    }

    public class i implements Runnable {
        final /* synthetic */ AdInfo a;

        public i(AdInfo adInfo) {
            this.a = adInfo;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                ((LevelPlayRewardedVideoManualListener) fr.this.f4764b).onAdReady(fr.this.a(this.a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdReady() adInfo = " + fr.this.a(this.a));
            }
        }
    }

    public class j implements Runnable {
        final /* synthetic */ IronSourceError a;

        public j(IronSourceError ironSourceError) {
            this.a = ironSourceError;
        }

        public void run() {
            if (fr.this.c != null) {
                ((LevelPlayRewardedVideoManualListener) fr.this.c).onAdLoadFailed(this.a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.a.getErrorMessage());
            }
        }
    }

    public class k implements Runnable {
        final /* synthetic */ IronSourceError a;

        public k(IronSourceError ironSourceError) {
            this.a = ironSourceError;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                ((LevelPlayRewardedVideoManualListener) fr.this.f4764b).onAdLoadFailed(this.a);
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdLoadFailed() error = " + this.a.getErrorMessage());
            }
        }
    }

    public class l implements Runnable {
        final /* synthetic */ AdInfo a;

        public l(AdInfo adInfo) {
            this.a = adInfo;
        }

        public void run() {
            if (fr.this.c != null) {
                fr.this.c.onAdOpened(fr.this.a(this.a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdOpened() adInfo = " + fr.this.a(this.a));
            }
        }
    }

    public class m implements Runnable {
        final /* synthetic */ AdInfo a;

        public m(AdInfo adInfo) {
            this.a = adInfo;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                fr.this.f4764b.onAdOpened(fr.this.a(this.a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdOpened() adInfo = " + fr.this.a(this.a));
            }
        }
    }

    public class n implements Runnable {
        final /* synthetic */ AdInfo a;

        public n(AdInfo adInfo) {
            this.a = adInfo;
        }

        public void run() {
            if (fr.this.c != null) {
                fr.this.c.onAdClosed(fr.this.a(this.a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClosed() adInfo = " + fr.this.a(this.a));
            }
        }
    }

    public class o implements Runnable {
        final /* synthetic */ AdInfo a;

        public o(AdInfo adInfo) {
            this.a = adInfo;
        }

        public void run() {
            if (fr.this.f4764b != null) {
                fr.this.f4764b.onAdClosed(fr.this.a(this.a));
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onAdClosed() adInfo = " + fr.this.a(this.a));
            }
        }
    }

    public class p implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdInfo f4780b;

        public p(boolean z, AdInfo adInfo) {
            this.a = z;
            this.f4780b = adInfo;
        }

        public void run() {
            IronLog ironLog;
            String str;
            if (fr.this.c != null) {
                if (this.a) {
                    ((LevelPlayRewardedVideoListener) fr.this.c).onAdAvailable(fr.this.a(this.f4780b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + fr.this.a(this.f4780b);
                } else {
                    ((LevelPlayRewardedVideoListener) fr.this.c).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    private fr() {
    }

    public static fr a() {
        return d;
    }

    public void c() {
    }

    public void d(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f4764b;
        if (levelPlayRewardedVideoBaseListener != null && (levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }

    public void b() {
    }

    public void c(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f4764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(ironSourceError));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f4764b;
        if (levelPlayRewardedVideoBaseListener != null && (levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(ironSourceError));
        }
    }

    public void b(AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f4764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(ironSourceError, adInfo));
        } else if (this.f4764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(ironSourceError, adInfo));
        }
    }

    public void b(Placement placement, AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(placement, adInfo));
        } else if (this.f4764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(placement, adInfo));
        }
    }

    public void a(Placement placement, AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(placement, adInfo));
        } else if (this.f4764b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(placement, adInfo));
        }
    }

    public void b(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.c = levelPlayRewardedVideoBaseListener;
    }

    public void a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f4764b = levelPlayRewardedVideoBaseListener;
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    public void a(boolean z, AdInfo adInfo) {
        if (this.c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(z, adInfo));
            return;
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f4764b;
        if (levelPlayRewardedVideoBaseListener != null && (levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(z, adInfo));
        }
    }
}
