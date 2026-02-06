package oOOO0O0O.o000oOoO;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import oOOO0O0O.cWbN6pumKk.DxDJysLV5r;
import oOOO0O0O.cWbN6pumKk.HISPj7KHQ7;
import oOOO0O0O.cWbN6pumKk.Wja3o2vx62;

/* renamed from: oOOO0O0O.o000oOoO.OooOO0o  reason: case insensitive filesystem */
public final class C1662OooOO0o {
    private static final String TAG = "CustomTabsSession";
    private final HISPj7KHQ7 mCallback;
    private final ComponentName mComponentName;
    private final PendingIntent mId;
    private final Object mLock = new Object();
    private final DxDJysLV5r mService;

    public C1662OooOO0o(DxDJysLV5r dxDJysLV5r, C1652OooO00o oooO00o, ComponentName componentName) {
        this.mService = dxDJysLV5r;
        this.mCallback = oooO00o;
        this.mComponentName = componentName;
        this.mId = null;
    }

    public final boolean BsUTWEAMAI(Bundle bundle) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7(bundle);
        try {
            return ((Wja3o2vx62) this.mService).SJowARcXwM(this.mCallback, HISPj7KHQ7);
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    public final PendingIntent DxDJysLV5r() {
        return this.mId;
    }

    public final Bundle HISPj7KHQ7(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        PendingIntent pendingIntent = this.mId;
        if (pendingIntent != null) {
            bundle2.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
        return bundle2;
    }

    public final void OooO00o(Uri uri, int i) {
        if (i >= 1 && i <= 2) {
            Bundle HISPj7KHQ7 = HISPj7KHQ7((Bundle) null);
            try {
                ((Wja3o2vx62) this.mService).OooO0o(this.mCallback, i, uri, HISPj7KHQ7);
            } catch (RemoteException unused) {
            }
        }
    }

    public final boolean OyIbF7L6XB(C1663OooOOO0 oooOOO0, Bundle bundle) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7(bundle);
        C1661OooOO0O oooOO0O = new C1661OooOO0O(oooOOO0);
        try {
            return ((Wja3o2vx62) this.mService).OooO0o0(this.mCallback, oooOO0O, HISPj7KHQ7);
        } catch (SecurityException e) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
        }
    }

    public final boolean R7N8DF4OVS(Uri uri, ArrayList arrayList) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7((Bundle) null);
        try {
            return ((Wja3o2vx62) this.mService).OyIbF7L6XB(this.mCallback, uri, HISPj7KHQ7, arrayList);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public final void SJowARcXwM(Uri uri) {
        Bundle bundle = new Bundle();
        try {
            Bundle bundle2 = new Bundle();
            PendingIntent pendingIntent = this.mId;
            if (!(pendingIntent == null || pendingIntent == null)) {
                bundle2.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            if (bundle2.isEmpty()) {
                bundle2 = null;
            }
            if (bundle2 != null) {
                bundle.putAll(bundle2);
                ((Wja3o2vx62) this.mService).OooO0Oo(this.mCallback, uri, bundle);
                return;
            }
            ((Wja3o2vx62) this.mService).OooO0OO(this.mCallback, uri);
        } catch (RemoteException unused) {
        }
    }

    public final IBinder Wja3o2vx62() {
        return this.mCallback.asBinder();
    }

    public final void cWbN6pumKk(String str) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7((Bundle) null);
        synchronized (this.mLock) {
            try {
                ((Wja3o2vx62) this.mService).OooO0O0(this.mCallback, str, HISPj7KHQ7);
            } catch (RemoteException unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ComponentName eyd3OXAZgV() {
        return this.mComponentName;
    }
}
