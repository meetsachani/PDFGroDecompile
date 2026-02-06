package oOOO0O0O.o000oOoO;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import oOOO0O0O.cWbN6pumKk.DxDJysLV5r;
import oOOO0O0O.cWbN6pumKk.Wja3o2vx62;
import oOOO0O0O.cWbN6pumKk.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000oOoO.OooO  reason: case insensitive filesystem */
public abstract class C1651OooO implements ServiceConnection {
    private Context mApplicationContext;

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, C1653OooO0O0 oooO0O0);

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        DxDJysLV5r dxDJysLV5r;
        if (this.mApplicationContext != null) {
            int i = eyd3OXAZgV.o0000OO0;
            if (iBinder == null) {
                dxDJysLV5r = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface(DxDJysLV5r.DxDJysLV5r);
                dxDJysLV5r = (queryLocalInterface == null || !(queryLocalInterface instanceof DxDJysLV5r)) ? new Wja3o2vx62(iBinder) : (DxDJysLV5r) queryLocalInterface;
            }
            onCustomTabsServiceConnected(componentName, new C1653OooO0O0(dxDJysLV5r, componentName, this.mApplicationContext));
            return;
        }
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
