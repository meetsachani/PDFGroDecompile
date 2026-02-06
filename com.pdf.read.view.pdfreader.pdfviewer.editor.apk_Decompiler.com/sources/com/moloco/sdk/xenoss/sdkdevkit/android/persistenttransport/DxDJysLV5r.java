package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import io.ktor.client.HISPj7KHQ7;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r implements eyd3OXAZgV {
    public final HISPj7KHQ7 Wja3o2vx62;
    public final C8577R7N8DF4OVS eyd3OXAZgV = C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.HISPj7KHQ7());

    public DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "httpClient");
        this.Wja3o2vx62 = hISPj7KHQ7;
    }

    public static boolean Wja3o2vx62(Context context) {
        Object systemService = context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return false;
        }
        return networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3);
    }

    public final void HISPj7KHQ7(String str, byte[] bArr, oOOO0O0O.oO0O0O.DxDJysLV5r dxDJysLV5r, String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "contentType");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.eyd3OXAZgV, (C9869SJowARcXwM) null, (CoroutineStart) null, new g$b(this, str, bArr, dxDJysLV5r, (C9872eyd3OXAZgV<? super g$b>) null), 3);
    }

    public final void a(String str) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.eyd3OXAZgV, (C9869SJowARcXwM) null, (CoroutineStart) null, new g$a(this, str, (C9872eyd3OXAZgV<? super g$a>) null), 3);
    }
}
