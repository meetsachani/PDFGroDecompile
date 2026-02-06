package oOOO0O0O.o0O0O0Oo;

import android.net.ConnectivityManager;
import android.util.Log;
import oOOO0O0O.o0O0OO0O.SJowARcXwM;
import oOOO0O0O.o0O0OO0O.cWbN6pumKk;

public final class OooOOOO implements C3757OooOO0o {
    public boolean HISPj7KHQ7;
    public final HISPj7KHQ7 Wja3o2vx62;
    private final SJowARcXwM connectivityManager;
    private final ConnectivityManager.NetworkCallback networkCallback = new OooOOO(this, 0);

    public OooOOOO(cWbN6pumKk cwbn6pumkk, OooOO0O oooOO0O) {
        this.connectivityManager = cwbn6pumkk;
        this.Wja3o2vx62 = oooOO0O;
    }

    public final boolean HISPj7KHQ7() {
        this.HISPj7KHQ7 = ((ConnectivityManager) this.connectivityManager.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) this.connectivityManager.get()).registerDefaultNetworkCallback(this.networkCallback);
            return true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
            return false;
        }
    }

    public final void Wja3o2vx62() {
        ((ConnectivityManager) this.connectivityManager.get()).unregisterNetworkCallback(this.networkCallback);
    }
}
