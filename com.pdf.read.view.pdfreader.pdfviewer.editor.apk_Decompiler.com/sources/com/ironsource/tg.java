package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.vg;

public class tg extends vg.a<ISDemandOnlyInterstitialListener> implements ISDemandOnlyInterstitialListener {

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f5250b;

        public a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.a = str;
            this.f5250b = iSDemandOnlyInterstitialListener;
        }

        public void run() {
            tg.this.a(this.a, "onInterstitialAdReady()");
            this.f5250b.onInterstitialAdReady(this.a);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f5251b;
        final /* synthetic */ ISDemandOnlyInterstitialListener c;

        public b(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.a = str;
            this.f5251b = ironSourceError;
            this.c = iSDemandOnlyInterstitialListener;
        }

        public void run() {
            tg tgVar = tg.this;
            String str = this.a;
            tgVar.a(str, "onInterstitialAdLoadFailed() error = " + this.f5251b.getErrorMessage());
            this.c.onInterstitialAdLoadFailed(this.a, this.f5251b);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f5252b;

        public c(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.a = str;
            this.f5252b = iSDemandOnlyInterstitialListener;
        }

        public void run() {
            tg.this.a(this.a, "onInterstitialAdOpened()");
            this.f5252b.onInterstitialAdOpened(this.a);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f5253b;
        final /* synthetic */ ISDemandOnlyInterstitialListener c;

        public d(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.a = str;
            this.f5253b = ironSourceError;
            this.c = iSDemandOnlyInterstitialListener;
        }

        public void run() {
            tg tgVar = tg.this;
            String str = this.a;
            tgVar.a(str, "onInterstitialAdShowFailed() error = " + this.f5253b.getErrorMessage());
            this.c.onInterstitialAdShowFailed(this.a, this.f5253b);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f5254b;

        public e(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.a = str;
            this.f5254b = iSDemandOnlyInterstitialListener;
        }

        public void run() {
            tg.this.a(this.a, "onInterstitialAdClicked()");
            this.f5254b.onInterstitialAdClicked(this.a);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyInterstitialListener f5255b;

        public f(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.a = str;
            this.f5255b = iSDemandOnlyInterstitialListener;
        }

        public void run() {
            tg.this.a(this.a, "onInterstitialAdClosed()");
            this.f5255b.onInterstitialAdClosed(this.a);
        }
    }

    public tg() {
    }

    public void onInterstitialAdClicked(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) a();
        a((Runnable) new e(str, iSDemandOnlyInterstitialListener), iSDemandOnlyInterstitialListener != null);
    }

    public void onInterstitialAdClosed(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) a();
        a((Runnable) new f(str, iSDemandOnlyInterstitialListener), iSDemandOnlyInterstitialListener != null);
    }

    public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) a();
        a((Runnable) new b(str, ironSourceError, iSDemandOnlyInterstitialListener), iSDemandOnlyInterstitialListener != null);
    }

    public void onInterstitialAdOpened(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) a();
        a((Runnable) new c(str, iSDemandOnlyInterstitialListener), iSDemandOnlyInterstitialListener != null);
    }

    public void onInterstitialAdReady(String str) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) a();
        a((Runnable) new a(str, iSDemandOnlyInterstitialListener), iSDemandOnlyInterstitialListener != null);
    }

    public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) a();
        a((Runnable) new d(str, ironSourceError, iSDemandOnlyInterstitialListener), iSDemandOnlyInterstitialListener != null);
    }

    public tg(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        b(iSDemandOnlyInterstitialListener);
    }
}
