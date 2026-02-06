package oOOO0O0O.o00OoOO0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.core.app.NotificationCompat;
import oOOO0O0O.o0oOOOoo.C5606OooO;
import oOOO0O0O.o0oOOOoo.C5614OooO0oo;
import oOOO0O0O.o0oOOOoo.C5615OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO implements ServiceConnection {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(componentName, "name");
                C8255OooO0o0.OooOOO0(iBinder, NotificationCompat.CATEGORY_SERVICE);
                int i = OooO0O0.o0000OO0;
                IInterface queryLocalInterface = iBinder.queryLocalInterface(OooO0OO.OooO0o);
                OooOO0 oooOO0 = (OooOO0) obj;
                oooOO0.invalidationService = (queryLocalInterface == null || !(queryLocalInterface instanceof OooO0OO)) ? new OooO00o(iBinder) : (OooO0OO) queryLocalInterface;
                OooOO0.R7N8DF4OVS(oooOO0);
                return;
            default:
                C5615OooOO0 oooOO02 = (C5615OooOO0) obj;
                oooOO02.zzc.DxDJysLV5r("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                oooOO02.eyd3OXAZgV().post(new C5606OooO(this, iBinder));
                return;
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(componentName, "name");
                ((OooOO0) this.o0000OO).invalidationService = null;
                return;
            default:
                C5615OooOO0 oooOO0 = (C5615OooOO0) this.o0000OO;
                oooOO0.zzc.DxDJysLV5r("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                oooOO0.eyd3OXAZgV().post(new C5614OooO0oo(this, 1));
                return;
        }
    }
}
