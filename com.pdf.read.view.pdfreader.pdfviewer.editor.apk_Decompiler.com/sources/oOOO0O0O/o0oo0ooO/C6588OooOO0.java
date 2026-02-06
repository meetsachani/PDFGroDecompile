package oOOO0O0O.o0oo0OoO;

import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.ironsource.mv;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;

/* renamed from: oOOO0O0O.o0oo0OoO.OooOO0  reason: case insensitive filesystem */
public final /* synthetic */ class C6588OooOO0 implements Runnable {
    public final /* synthetic */ TestSuiteActivity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ LevelPlayBannerAdView o0000OOO;

    public /* synthetic */ C6588OooOO0(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView, int i) {
        this.o0000OO0 = i;
        this.o0000OO = testSuiteActivity;
        this.o0000OOO = levelPlayBannerAdView;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                mv.b(this.o0000OO, this.o0000OOO);
                return;
            default:
                mv.a(this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
