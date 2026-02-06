package oOOO0O0O.o0Oo0Oo;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooOoO0  reason: case insensitive filesystem */
public final class C4640OooOoO0 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    private final C4639OooOoO instance;

    public C4640OooOoO0(C4639OooOoO oooOoO) {
        this.instance = oooOoO;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int eyd3OXAZgV = telephonyDisplayInfo.getOverrideNetworkType();
        int i = 5;
        boolean z = eyd3OXAZgV == 3 || eyd3OXAZgV == 4 || eyd3OXAZgV == 5;
        C4639OooOoO oooOoO = this.instance;
        if (z) {
            i = 10;
        }
        C4639OooOoO.HISPj7KHQ7(oooOoO, i);
    }
}
