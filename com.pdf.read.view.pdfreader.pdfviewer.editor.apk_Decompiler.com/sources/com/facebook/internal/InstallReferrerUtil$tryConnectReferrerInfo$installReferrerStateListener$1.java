package com.facebook.internal;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.facebook.AccessToken;
import com.facebook.internal.InstallReferrerUtil;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.o00ooO0o.C3374eyd3OXAZgV;
import oOOO0O0O.oO0oOo00.OooOO0;

public final class InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1 implements InstallReferrerStateListener {
    public final /* synthetic */ InstallReferrerClient HISPj7KHQ7;
    public final /* synthetic */ InstallReferrerUtil.Callback Wja3o2vx62;

    public InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1(C3374eyd3OXAZgV eyd3oxazgv, InstallReferrerUtil.Callback callback) {
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = callback;
    }

    public void onInstallReferrerServiceDisconnected() {
    }

    public void onInstallReferrerSetupFinished(int i) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            InstallReferrerClient installReferrerClient = this.HISPj7KHQ7;
            if (i == 0) {
                try {
                    String HISPj7KHQ72 = installReferrerClient.Wja3o2vx62().HISPj7KHQ7();
                    if (HISPj7KHQ72 != null && (OooOO0.o0Oo0oo(HISPj7KHQ72, "fb", false) || OooOO0.o0Oo0oo(HISPj7KHQ72, AccessToken.DEFAULT_GRAPH_DOMAIN, false))) {
                        this.Wja3o2vx62.onReceiveReferrerUrl(HISPj7KHQ72);
                    }
                    InstallReferrerUtil.access$updateReferrer(InstallReferrerUtil.INSTANCE);
                } catch (RemoteException unused) {
                    return;
                }
            } else if (i == 2) {
                try {
                    InstallReferrerUtil.access$updateReferrer(InstallReferrerUtil.INSTANCE);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                    return;
                }
            }
            try {
                installReferrerClient.HISPj7KHQ7();
            } catch (Exception unused2) {
            }
        }
    }
}
