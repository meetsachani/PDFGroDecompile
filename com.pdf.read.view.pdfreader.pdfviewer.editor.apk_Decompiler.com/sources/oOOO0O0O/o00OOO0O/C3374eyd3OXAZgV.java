package oOOO0O0O.o00ooO0o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.ReferrerDetails;
import com.facebook.internal.InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1;
import java.util.List;
import oOOO0O0O.o0Oo0Ooo.C4704HISPj7KHQ7;
import oOOO0O0O.o0Oo0Ooo.C4706eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00ooO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3374eyd3OXAZgV extends InstallReferrerClient {
    private static final int PLAY_STORE_MIN_APP_VER = 80837300;
    private static final String SERVICE_ACTION_NAME = "com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE";
    private static final String SERVICE_NAME = "com.google.android.finsky.externalreferrer.GetInstallReferrerService";
    private static final String SERVICE_PACKAGE_NAME = "com.android.vending";
    private static final String TAG = "InstallReferrerClient";
    private final Context mApplicationContext;
    /* access modifiers changed from: private */
    public int mClientState = 0;
    /* access modifiers changed from: private */
    public C4706eyd3OXAZgV mService;
    private ServiceConnection mServiceConnection;

    public C3374eyd3OXAZgV(Context context) {
        this.mApplicationContext = context.getApplicationContext();
    }

    public final void BsUTWEAMAI(InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1 installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1) {
        ServiceInfo serviceInfo;
        int i = this.mClientState;
        if ((i != 2 || this.mService == null || this.mServiceConnection == null) ? false : true) {
            C8253OooO0Oo.OooOoO("Service connection is valid. No need to re-initialize.");
            installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1.onInstallReferrerSetupFinished(0);
        } else if (i == 1) {
            C8253OooO0Oo.OooOoOO("Client is already in the process of connecting to the service.");
            installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1.onInstallReferrerSetupFinished(3);
        } else if (i == 3) {
            C8253OooO0Oo.OooOoOO("Client was already closed and can't be reused. Please create another instance.");
            installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1.onInstallReferrerSetupFinished(3);
        } else {
            C8253OooO0Oo.OooOoO("Starting install referrer service setup.");
            this.mServiceConnection = new C3373Wja3o2vx62(this, installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1);
            Intent intent = new Intent(SERVICE_ACTION_NAME);
            intent.setComponent(new ComponentName("com.android.vending", SERVICE_NAME));
            List<ResolveInfo> queryIntentServices = this.mApplicationContext.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
                this.mClientState = 0;
                C8253OooO0Oo.OooOoO("Install Referrer service unavailable on device.");
                installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1.onInstallReferrerSetupFinished(2);
                return;
            }
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if ("com.android.vending".equals(str) && str2 != null) {
                try {
                    if (this.mApplicationContext.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= PLAY_STORE_MIN_APP_VER) {
                        if (this.mApplicationContext.bindService(new Intent(intent), this.mServiceConnection, 1)) {
                            C8253OooO0Oo.OooOoO("Service was bonded successfully.");
                            return;
                        }
                        C8253OooO0Oo.OooOoOO("Connection to service is blocked.");
                        this.mClientState = 0;
                        installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1.onInstallReferrerSetupFinished(1);
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            C8253OooO0Oo.OooOoOO("Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.mClientState = 0;
            installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1.onInstallReferrerSetupFinished(2);
        }
    }

    public final void HISPj7KHQ7() {
        this.mClientState = 3;
        if (this.mServiceConnection != null) {
            C8253OooO0Oo.OooOoO("Unbinding from service.");
            this.mApplicationContext.unbindService(this.mServiceConnection);
            this.mServiceConnection = null;
        }
        this.mService = null;
    }

    public final ReferrerDetails Wja3o2vx62() {
        if (this.mClientState != 2 || this.mService == null || this.mServiceConnection == null) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.mApplicationContext.getPackageName());
        try {
            return new ReferrerDetails(((C4704HISPj7KHQ7) this.mService).SJowARcXwM(bundle));
        } catch (RemoteException e) {
            C8253OooO0Oo.OooOoOO("RemoteException getting install referrer information");
            this.mClientState = 0;
            throw e;
        }
    }
}
