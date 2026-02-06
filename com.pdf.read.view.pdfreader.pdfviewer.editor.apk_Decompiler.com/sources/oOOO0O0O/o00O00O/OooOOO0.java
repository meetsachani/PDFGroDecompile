package oOOO0O0O.o00O00O;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

public final class OooOOO0 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    private final OooOOO instance;

    public OooOOO0(OooOOO oooOOO) {
        this.instance = oooOOO;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int eyd3OXAZgV = telephonyDisplayInfo.getOverrideNetworkType();
        int i = 5;
        boolean z = eyd3OXAZgV == 3 || eyd3OXAZgV == 4 || eyd3OXAZgV == 5;
        OooOOO oooOOO = this.instance;
        if (z) {
            i = 10;
        }
        OooOOO.HISPj7KHQ7(oooOOO, i);
    }
}
