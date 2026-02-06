package com.ironsource;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import org.json.JSONObject;

public class lo implements pf {
    private String a = "lo";

    /* renamed from: b  reason: collision with root package name */
    private int f4899b = 23;
    /* access modifiers changed from: private */
    public final qf c;
    private ConnectivityManager.NetworkCallback d;

    public class a extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void onAvailable(Network network) {
            if (network != null) {
                lo.this.c.a(a9.a(network, this.a), a9.a(this.a, network));
                return;
            }
            qf a2 = lo.this.c;
            String b2 = a9.b(this.a);
            Context context = this.a;
            a2.a(b2, a9.a(context, a9.a(context)));
        }

        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                lo.this.c.b(a9.a(network, this.a), a9.a(this.a, network));
            }
        }

        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                lo.this.c.b(a9.a(network, this.a), a9.a(this.a, network));
            }
        }

        public void onLost(Network network) {
            if (a9.b(this.a).equals("none")) {
                lo.this.c.a();
            }
        }
    }

    public lo(qf qfVar) {
        this.c = qfVar;
    }

    public void b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f4899b) {
            a(context);
            if (a9.b(context).equals("none")) {
                this.c.a();
            }
            if (this.d == null) {
                this.d = new a(context);
            }
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(build, this.d);
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                Log.e(this.a, "NetworkCallback was not able to register");
            }
        }
    }

    public JSONObject c(Context context) {
        return a9.a(context, a9.a(context));
    }

    public void a() {
        this.d = null;
    }

    public void a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT >= this.f4899b && this.d != null && context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            try {
                connectivityManager.unregisterNetworkCallback(this.d);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                Log.e(this.a, "NetworkCallback for was not registered or already unregistered");
            }
        }
    }
}
