package oOOO0O0O.o0oo0OoO;

import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.oi;
import com.ironsource.ul;
import com.ironsource.wv;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.dialog.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.activity.GuideActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.VungleInternal;
import com.vungle.ads.internal.load.BaseAdLoader;
import java.util.concurrent.CountDownLatch;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0oooOoO.Oooo0;
import oOOO0O0O.oO000O0O.C7201OooO0oO;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO000Ooo.Wja3o2vx62;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo0000O.C9679o000Oo0O;
import oOOO0O0O.oOo0000O.OooOOO0;
import oOOO0O0O.oOo0000O.o00O00;
import oOOO0O0O.oOo0000O.o00O00O;
import oOOO0O0O.oo000o.cWbN6pumKk;
import oOOO0O0O.oo00o.C3523OooO0oo;
import oOOO0O0O.oo00o.OyIbF7L6XB;
import oOOO0O0O.oo00o.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0oo0OoO.OooOo00  reason: case insensitive filesystem */
public final /* synthetic */ class C6600OooOo00 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6600OooOo00(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        LinearProgressIndicator linearProgressIndicator;
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                ul.a((ul) obj);
                return;
            case 1:
                wv.e((wv) obj);
                return;
            case 2:
                wv.a((oi) obj);
                return;
            case 3:
                wv.b.a((wv.b) obj);
                return;
            case 4:
                IronSourceThreadManager.a((CountDownLatch) obj);
                return;
            case 5:
                LevelPlayNativeAd.a((LevelPlayNativeAd) obj);
                return;
            case 6:
                throw null;
            case 7:
                AppScanningActivity appScanningActivity = (AppScanningActivity) obj;
                Wja3o2vx62 OooO0oo = appScanningActivity.mBinding;
                if (OooO0oo != null && (linearProgressIndicator = OooO0oo.OooO00o) != null) {
                    linearProgressIndicator.setProgress(appScanningActivity.currentProgress);
                    return;
                }
                return;
            case 8:
                C8255OooO0o0.OooooO0((ChooseFileActivity) obj, R.string.incorrect_password, 0);
                return;
            case 9:
                MergeChooseFileActivity.OooO0oO((MergeChooseFileActivity) obj);
                return;
            case 10:
                OnBoardingAllSetActivity.OooO0oO((OnBoardingAllSetActivity) obj);
                return;
            case 11:
                int i = SplashActivity.o0000OOO;
                SplashActivity splashActivity = (SplashActivity) obj;
                splashActivity.getClass();
                SplashAdController.INSTANCE.showSplashAppOpenAd(splashActivity, true, new Oooo0(splashActivity, 2));
                return;
            case 12:
                PaywallActivity.OooO0o((PaywallActivity) obj);
                return;
            case 13:
                HISPj7KHQ7.Wja3o2vx62((HISPj7KHQ7) obj);
                return;
            case 14:
                GuideActivity.OooO0o0((GuideActivity) obj);
                return;
            case 15:
                C7201OooO0oO.Wja3o2vx62((C7201OooO0oO) obj);
                return;
            case 16:
                OooOO0 oooOO0 = (OooOO0) obj;
                if (oooOO0.isShowing()) {
                    oooOO0.dismiss();
                    return;
                }
                return;
            case 17:
                MasterDocsFragment.BsUTWEAMAI((MasterDocsFragment) obj);
                return;
            case 18:
                C7506Wja3o2vx62.m4406init$lambda2((C7506Wja3o2vx62) obj);
                return;
            case 19:
                com.vungle.ads.internal.session.HISPj7KHQ7.m4378retrieveUnclosedAd$lambda3((com.vungle.ads.internal.session.HISPj7KHQ7) obj);
                return;
            case 20:
                oOOO0O0O.oO0OO0OO.Wja3o2vx62.OooOO0O((oOOO0O0O.oO0OO0OO.Wja3o2vx62) obj);
                return;
            case 21:
                VungleInitializer.m4350init$lambda3((VungleInitializer) obj);
                return;
            case 22:
                VungleInternal.m4357getAvailableBidTokensAsync$lambda6((oOOO0O0O.oO0OOOo0.OooOO0) null, (C8218SJowARcXwM) obj);
                return;
            case 23:
                OooOOO0.HISPj7KHQ7((OooOOO0) obj);
                return;
            case 24:
                ((C9679o000Oo0O) obj).BsUTWEAMAI();
                return;
            case 25:
                o00O00O o00o00o = ((o00O00) obj).HISPj7KHQ7;
                ((OooOOO0) o00o00o.retryScheduler).eyd3OXAZgV(new oOOO0O0O.o0OOO0O0.Wja3o2vx62(o00o00o, 27));
                return;
            case 26:
                BaseAdLoader.m4364loadAd$lambda0((BaseAdLoader) obj);
                return;
            case 27:
                cWbN6pumKk.m237setRippleState$lambda2((cWbN6pumKk) obj);
                return;
            case 28:
                OyIbF7L6XB.Wja3o2vx62((OyIbF7L6XB) obj);
                return;
            default:
                ((R7N8DF4OVS) obj).BsUTWEAMAI((C3523OooO0oo) null);
                return;
        }
    }

    public /* synthetic */ C6600OooOo00(C9591OooOO0o oooOO0o, OooOo00 oooOo00) {
        this.o0000OO0 = 6;
        this.o0000OO = oooOo00;
    }
}
