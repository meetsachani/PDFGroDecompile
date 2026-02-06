package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.vg;

public class wg extends vg.a<ISDemandOnlyRewardedVideoListener> implements ISDemandOnlyRewardedVideoListener {

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f5312b;

        public a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5312b = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg.this.a(this.a, "onRewardedVideoAdLoadSuccess()");
            this.f5312b.onRewardedVideoAdLoadSuccess(this.a);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f5313b;
        final /* synthetic */ ISDemandOnlyRewardedVideoListener c;

        public b(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5313b = ironSourceError;
            this.c = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg wgVar = wg.this;
            String str = this.a;
            wgVar.a(str, "onRewardedVideoAdLoadFailed() error = " + this.f5313b.getErrorMessage());
            this.c.onRewardedVideoAdLoadFailed(this.a, this.f5313b);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f5314b;

        public c(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5314b = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg.this.a(this.a, "onRewardedVideoAdOpened()");
            this.f5314b.onRewardedVideoAdOpened(this.a);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f5315b;
        final /* synthetic */ ISDemandOnlyRewardedVideoListener c;

        public d(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5315b = ironSourceError;
            this.c = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg wgVar = wg.this;
            String str = this.a;
            wgVar.a(str, "onRewardedVideoAdShowFailed() error = " + this.f5315b.getErrorMessage());
            this.c.onRewardedVideoAdShowFailed(this.a, this.f5315b);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f5316b;

        public e(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5316b = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg.this.a(this.a, "onRewardedVideoAdClicked()");
            this.f5316b.onRewardedVideoAdClicked(this.a);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f5317b;

        public f(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5317b = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg.this.a(this.a, "onRewardedVideoAdRewarded()");
            this.f5317b.onRewardedVideoAdRewarded(this.a);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f5318b;

        public g(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.a = str;
            this.f5318b = iSDemandOnlyRewardedVideoListener;
        }

        public void run() {
            wg.this.a(this.a, "onRewardedVideoAdClosed()");
            this.f5318b.onRewardedVideoAdClosed(this.a);
        }
    }

    public wg() {
    }

    public void onRewardedVideoAdClicked(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new e(str, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public void onRewardedVideoAdClosed(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new g(str, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new b(str, ironSourceError, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public void onRewardedVideoAdLoadSuccess(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new a(str, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public void onRewardedVideoAdOpened(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new c(str, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public void onRewardedVideoAdRewarded(String str) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new f(str, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) a();
        a((Runnable) new d(str, ironSourceError, iSDemandOnlyRewardedVideoListener), iSDemandOnlyRewardedVideoListener != null);
    }

    public wg(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        b(iSDemandOnlyRewardedVideoListener);
    }
}
