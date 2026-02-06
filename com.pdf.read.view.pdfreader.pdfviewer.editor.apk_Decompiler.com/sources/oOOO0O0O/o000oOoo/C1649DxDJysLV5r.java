package oOOO0O0O.o000oOoO;

import android.content.ComponentName;
import android.content.Context;

/* renamed from: oOOO0O0O.o000oOoO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1649DxDJysLV5r extends C1651OooO {
    public final /* synthetic */ Context o0000OO0;

    public C1649DxDJysLV5r(Context context) {
        this.o0000OO0 = context;
    }

    public final void onCustomTabsServiceConnected(ComponentName componentName, C1653OooO0O0 oooO0O0) {
        oooO0O0.DxDJysLV5r();
        this.o0000OO0.unbindService(this);
    }

    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
