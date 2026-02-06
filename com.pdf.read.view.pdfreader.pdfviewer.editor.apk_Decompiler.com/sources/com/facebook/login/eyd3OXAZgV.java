package com.facebook.login;

import android.content.DialogInterface;
import android.net.Uri;
import com.applovin.impl.f3;
import com.applovin.impl.p0;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.widget.LoginButton;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class eyd3OXAZgV implements DialogInterface.OnClickListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.o0000OO0) {
            case 0:
                DeviceAuthDialog.R7N8DF4OVS((DeviceAuthDialog) this.o0000OO);
                return;
            case 1:
                ((f3) this.o0000OO).a(dialogInterface, i);
                return;
            case 2:
                p0.b((Uri) this.o0000OO, dialogInterface, i);
                return;
            case 3:
                LoginManager loginManager = (LoginManager) this.o0000OO;
                Class<LoginButton.LoginClickListener> cls = LoginButton.LoginClickListener.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(loginManager, "$loginManager");
                        loginManager.logOut();
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            default:
                NativeAdPresenter.m4375showGdpr$lambda8((NativeAdPresenter) this.o0000OO, dialogInterface, i);
                return;
        }
    }
}
