package oOOO0O0O.o00ooO0o;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.facebook.internal.InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1;
import oOOO0O0O.o0Oo0Ooo.C4704HISPj7KHQ7;
import oOOO0O0O.o0Oo0Ooo.C4705Wja3o2vx62;
import oOOO0O0O.o0Oo0Ooo.C4706eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00ooO0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3373Wja3o2vx62 implements ServiceConnection {
    private final InstallReferrerStateListener mListener;
    public final /* synthetic */ C3374eyd3OXAZgV o0000OO0;

    public C3373Wja3o2vx62(C3374eyd3OXAZgV eyd3oxazgv, InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1 installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1) {
        this.o0000OO0 = eyd3oxazgv;
        this.mListener = installReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C4706eyd3OXAZgV eyd3oxazgv;
        C8253OooO0Oo.OooOoO("Install Referrer service connected.");
        int i = C4705Wja3o2vx62.o0000OO0;
        if (iBinder == null) {
            eyd3oxazgv = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            eyd3oxazgv = (queryLocalInterface == null || !(queryLocalInterface instanceof C4706eyd3OXAZgV)) ? new C4704HISPj7KHQ7(iBinder) : (C4706eyd3OXAZgV) queryLocalInterface;
        }
        C3374eyd3OXAZgV eyd3oxazgv2 = this.o0000OO0;
        eyd3oxazgv2.mService = eyd3oxazgv;
        eyd3oxazgv2.mClientState = 2;
        this.mListener.onInstallReferrerSetupFinished(0);
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C8253OooO0Oo.OooOoOO("Install Referrer service disconnected.");
        C3374eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        eyd3oxazgv.mService = null;
        eyd3oxazgv.mClientState = 0;
        this.mListener.onInstallReferrerServiceDisconnected();
    }
}
