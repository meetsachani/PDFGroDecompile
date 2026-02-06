package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.vg;

public class s5 extends vg.a<ISDemandOnlyBannerListener> {

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceError f5113b;
        final /* synthetic */ ISDemandOnlyBannerListener c;

        public a(String str, IronSourceError ironSourceError, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.a = str;
            this.f5113b = ironSourceError;
            this.c = iSDemandOnlyBannerListener;
        }

        public void run() {
            s5 s5Var = s5.this;
            String str = this.a;
            s5Var.a(str, "onBannerAdLoadFailed() error = " + this.f5113b.getErrorMessage());
            this.c.onBannerAdLoadFailed(this.a, this.f5113b);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f5114b;

        public b(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.a = str;
            this.f5114b = iSDemandOnlyBannerListener;
        }

        public void run() {
            s5.this.a(this.a, "onBannerAdLoaded()");
            this.f5114b.onBannerAdLoaded(this.a);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f5115b;

        public c(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.a = str;
            this.f5115b = iSDemandOnlyBannerListener;
        }

        public void run() {
            s5.this.a(this.a, "onBannerAdShown()");
            this.f5115b.onBannerAdShown(this.a);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f5116b;

        public d(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.a = str;
            this.f5116b = iSDemandOnlyBannerListener;
        }

        public void run() {
            s5.this.a(this.a, "onBannerAdClicked()");
            this.f5116b.onBannerAdClicked(this.a);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ISDemandOnlyBannerListener f5117b;

        public e(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.a = str;
            this.f5117b = iSDemandOnlyBannerListener;
        }

        public void run() {
            s5.this.a(this.a, "onBannerAdLeftApplication()");
            this.f5117b.onBannerAdLeftApplication(this.a);
        }
    }

    public void a(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener) a();
        a((Runnable) new d(str, iSDemandOnlyBannerListener), iSDemandOnlyBannerListener != null);
    }

    public void b(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener) a();
        a((Runnable) new e(str, iSDemandOnlyBannerListener), iSDemandOnlyBannerListener != null);
    }

    public void c(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener) a();
        a((Runnable) new b(str, iSDemandOnlyBannerListener), iSDemandOnlyBannerListener != null);
    }

    public void d(String str) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener) a();
        a((Runnable) new c(str, iSDemandOnlyBannerListener), iSDemandOnlyBannerListener != null);
    }

    public void a(String str, IronSourceError ironSourceError) {
        ISDemandOnlyBannerListener iSDemandOnlyBannerListener = (ISDemandOnlyBannerListener) a();
        a((Runnable) new a(str, ironSourceError, iSDemandOnlyBannerListener), iSDemandOnlyBannerListener != null);
    }
}
