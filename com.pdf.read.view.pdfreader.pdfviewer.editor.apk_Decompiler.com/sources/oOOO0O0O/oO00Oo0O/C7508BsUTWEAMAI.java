package oOOO0O0O.oO00oO0o;

import com.vungle.ads.internal.presenter.MRAIDPresenter;

/* renamed from: oOOO0O0O.oO00oO0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C7508BsUTWEAMAI implements Runnable {
    public final /* synthetic */ MRAIDPresenter o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7508BsUTWEAMAI(MRAIDPresenter mRAIDPresenter, int i) {
        this.o0000OO0 = i;
        this.o0000OO = mRAIDPresenter;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                MRAIDPresenter.m4373processCommand$lambda5(this.o0000OO);
                return;
            case 1:
                MRAIDPresenter.m4370processCommand$lambda10(this.o0000OO);
                return;
            case 2:
                MRAIDPresenter.m4371processCommand$lambda11(this.o0000OO);
                return;
            default:
                MRAIDPresenter.m4369prepare$lambda14(this.o0000OO);
                return;
        }
    }
}
