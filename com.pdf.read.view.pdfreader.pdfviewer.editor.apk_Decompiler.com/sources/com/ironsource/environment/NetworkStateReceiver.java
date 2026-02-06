package com.ironsource.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.fp;

public class NetworkStateReceiver extends BroadcastReceiver {
    private ConnectivityManager a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public fp f4738b;
    /* access modifiers changed from: private */
    public boolean c = false;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            if (NetworkStateReceiver.this.f4738b != null) {
                NetworkStateReceiver.this.f4738b.a(NetworkStateReceiver.this.c);
            }
        }
    }

    public NetworkStateReceiver(Context context, fp fpVar) {
        this.f4738b = fpVar;
        if (context != null) {
            this.a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        a();
    }

    private void b() {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a());
    }

    public void onReceive(Context context, Intent intent) {
        if (intent != null && intent.getExtras() != null && a()) {
            b();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a() {
        /*
            r5 = this;
            boolean r0 = r5.c
            android.net.ConnectivityManager r1 = r5.a
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0023
            android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch:{ Exception -> 0x0016 }
            if (r1 == 0) goto L_0x0018
            boolean r1 = r1.isConnectedOrConnecting()     // Catch:{ Exception -> 0x0016 }
            if (r1 == 0) goto L_0x0018
            r1 = r2
            goto L_0x0019
        L_0x0016:
            r1 = move-exception
            goto L_0x001c
        L_0x0018:
            r1 = r3
        L_0x0019:
            r5.c = r1     // Catch:{ Exception -> 0x0016 }
            goto L_0x0025
        L_0x001c:
            com.ironsource.q9 r4 = com.ironsource.q9.d()
            r4.a((java.lang.Throwable) r1)
        L_0x0023:
            r5.c = r3
        L_0x0025:
            boolean r1 = r5.c
            if (r0 == r1) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r2 = r3
        L_0x002b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.environment.NetworkStateReceiver.a():boolean");
    }
}
