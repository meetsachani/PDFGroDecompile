package oOOO0O0O.o0O0O0Oo;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;
import com.grow.common.utilities.debug.collector.InternetConnectivityTracker;
import com.grow.common.utilities.debug.model.InternetConnectivity;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.Iterator;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0Ooo.OooO;
import oOOO0O0O.o0OO0oo0.C3999Wja3o2vx62;
import oOOO0O0O.o0OOO0O0.DxDJysLV5r;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ OooOOO(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onAvailable(Network network) {
        switch (this.HISPj7KHQ7) {
            case 0:
                OooO0o.R7N8DF4OVS().post(new OooOOO0(0, this, true));
                return;
            case 1:
                super.onAvailable(network);
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.Wja3o2vx62;
                bsUTWEAMAI.getClass();
                try {
                    Iterator it2 = ((C4022HISPj7KHQ7) ((Wja3o2vx62) bsUTWEAMAI.o0000Oo0).BsUTWEAMAI).OooOOOo().iterator();
                    while (it2.hasNext()) {
                        OooO oooO = (OooO) it2.next();
                        oooO.cWbN6pumKk.a();
                        oooO.SJowARcXwM.a();
                        DxDJysLV5r dxDJysLV5r = oooO.OooO0o0;
                        dxDJysLV5r.HISPj7KHQ7.post(new oOOO0O0O.o0OOO0O0.Wja3o2vx62(dxDJysLV5r, 0));
                    }
                    return;
                } catch (Exception e) {
                    SJowARcXwM sJowARcXwM = (SJowARcXwM) bsUTWEAMAI.o0000OOo;
                    sJowARcXwM.getClass();
                    C3968OooO0oO.Wja3o2vx62(6, (C3999Wja3o2vx62) null, e + " - " + Log.getStackTraceString(e), (Wja3o2vx62) sJowARcXwM.o0000OO);
                    return;
                }
            default:
                C8255OooO0o0.OooOOO0(network, "network");
                InternetConnectivityTracker.INSTANCE.updateConnectivity((Context) this.Wja3o2vx62, network);
                return;
        }
    }

    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.HISPj7KHQ7) {
            case 2:
                C8255OooO0o0.OooOOO0(network, "network");
                C8255OooO0o0.OooOOO0(networkCapabilities, "networkCapabilities");
                InternetConnectivityTracker.INSTANCE.updateConnectivity((Context) this.Wja3o2vx62, network);
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    public void onLost(Network network) {
        switch (this.HISPj7KHQ7) {
            case 0:
                OooO0o.R7N8DF4OVS().post(new OooOOO0(0, this, false));
                return;
            case 2:
                C8255OooO0o0.OooOOO0(network, "network");
                InternetConnectivityTracker.currentConnectivity.set(new InternetConnectivity(false, "None", "Unknown", 0, 0, System.currentTimeMillis()));
                return;
            default:
                super.onLost(network);
                return;
        }
    }
}
