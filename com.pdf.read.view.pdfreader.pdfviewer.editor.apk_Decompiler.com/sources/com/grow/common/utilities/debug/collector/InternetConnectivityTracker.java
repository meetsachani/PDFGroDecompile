package com.grow.common.utilities.debug.collector;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import androidx.annotation.Keep;
import com.grow.common.utilities.debug.model.DeviceInfo;
import com.grow.common.utilities.debug.model.InternetConnectivity;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0O0O0Oo.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class InternetConnectivityTracker {
    @NotNull
    public static final InternetConnectivityTracker INSTANCE = new InternetConnectivityTracker();
    @Nullable
    private static ConnectivityManager connectivityManager;
    /* access modifiers changed from: private */
    @NotNull
    public static final AtomicReference<InternetConnectivity> currentConnectivity = new AtomicReference<>();
    @Nullable
    private static ConnectivityManager.NetworkCallback networkCallback;

    private InternetConnectivityTracker() {
    }

    private final String getConnectionSpeed(NetworkCapabilities networkCapabilities) {
        int linkDownstreamBandwidthKbps = networkCapabilities != null ? networkCapabilities.getLinkDownstreamBandwidthKbps() : 0;
        return linkDownstreamBandwidthKbps >= 10000 ? "Fast" : linkDownstreamBandwidthKbps >= 1000 ? "Medium" : linkDownstreamBandwidthKbps > 0 ? "Slow" : "Unknown";
    }

    private final String getConnectionType(NetworkCapabilities networkCapabilities) {
        return (networkCapabilities == null || !networkCapabilities.hasTransport(1)) ? (networkCapabilities == null || !networkCapabilities.hasTransport(0)) ? (networkCapabilities == null || !networkCapabilities.hasTransport(3)) ? "Unknown" : "Ethernet" : DeviceInfo.NETWORK_TYPE_MOBILE : DeviceInfo.NETWORK_TYPE_WIFI;
    }

    private final int getSignalStrength(Context context) {
        Object systemService = context.getSystemService("phone");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        SignalStrength signalStrength = ((TelephonyManager) systemService).getSignalStrength();
        Integer valueOf = signalStrength != null ? Integer.valueOf(signalStrength.getLevel()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            return 0;
        }
        if (valueOf != null && valueOf.intValue() == 1) {
            return 25;
        }
        if (valueOf == null || valueOf.intValue() != 2) {
            if (valueOf != null && valueOf.intValue() == 3) {
                return 75;
            }
            if (valueOf != null && valueOf.intValue() == 4) {
                return 100;
            }
        }
        return 50;
    }

    /* access modifiers changed from: private */
    public final Object measureLatency(C9872eyd3OXAZgV<? super Long> eyd3oxazgv) {
        return HISPj7KHQ7.OooO0Oo(C8374OooOooO.Wja3o2vx62(), new InternetConnectivityTracker$measureLatency$2((C9872eyd3OXAZgV<? super InternetConnectivityTracker$measureLatency$2>) null), eyd3oxazgv);
    }

    /* access modifiers changed from: private */
    public final void updateConnectivity(Context context, Network network) {
        ConnectivityManager connectivityManager2 = connectivityManager;
        NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(network) : null;
        currentConnectivity.set(new InternetConnectivity(networkCapabilities != null && networkCapabilities.hasCapability(12), getConnectionType(networkCapabilities), getConnectionSpeed(networkCapabilities), 0, getSignalStrength(context), System.currentTimeMillis()));
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new InternetConnectivityTracker$updateConnectivity$1((C9872eyd3OXAZgV<? super InternetConnectivityTracker$updateConnectivity$1>) null), 3);
    }

    private final void updateCurrentConnectivity(Context context) {
        ConnectivityManager connectivityManager2 = connectivityManager;
        Network activeNetwork = connectivityManager2 != null ? connectivityManager2.getActiveNetwork() : null;
        if (activeNetwork != null) {
            updateConnectivity(context, activeNetwork);
        } else {
            currentConnectivity.set(new InternetConnectivity(false, "None", "Unknown", 0, 0, System.currentTimeMillis()));
        }
    }

    @Nullable
    public final InternetConnectivity getConnectivityForAdEvent() {
        return currentConnectivity.get();
    }

    public final void initialize(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Object systemService = context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        connectivityManager = (ConnectivityManager) systemService;
        networkCallback = new OooOOO(context, 2);
        NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
        ConnectivityManager connectivityManager2 = connectivityManager;
        if (connectivityManager2 != null) {
            ConnectivityManager.NetworkCallback networkCallback2 = networkCallback;
            C8255OooO0o0.OooOO0(networkCallback2);
            connectivityManager2.registerNetworkCallback(build, networkCallback2);
        }
        updateCurrentConnectivity(context);
    }
}
