package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.Da.rJU;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SSI {
    /* access modifiers changed from: private */
    public static final AtomicBoolean Da = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public static volatile int EM = -1;
    private static AtomicBoolean Eq = new AtomicBoolean(false);
    private static final Object Is = new Object();
    private static Dv bTR = null;
    private static volatile long eV = 0;
    private static volatile int rJU = 60000;
    /* access modifiers changed from: private */
    public static final Map<Is, Object> vDE = new ConcurrentHashMap();

    public interface Is {
        void Is(Context context, Intent intent, boolean z, int i);
    }

    public static class vDE extends BroadcastReceiver {
        private vDE() {
        }

        public void onReceive(Context context, Intent intent) {
            boolean z = false;
            try {
                boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
                if (SSI.vDE != null && SSI.vDE.size() > 0) {
                    z = true;
                }
                SSI.vDE(context, intent, z, booleanExtra);
            } catch (Throwable unused) {
            }
        }
    }

    private static int Eq(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return 0;
            }
            if (!activeNetworkInfo.isAvailable()) {
                return 0;
            }
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        Dv dv = bTR;
                        if (dv == null || !dv.Is(context, telephonyManager)) {
                            return 5;
                        }
                        return 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        if (TextUtils.isEmpty(subtypeName) || (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA") && !subtypeName.equalsIgnoreCase("CDMA2000"))) {
                            return 1;
                        }
                        return 3;
                }
            } else if (type != 1) {
                return 1;
            } else {
                return 4;
            }
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* access modifiers changed from: private */
    public static void vDE(Context context, Intent intent, boolean z, boolean z2) {
        if (!z && z2) {
            EM = 0;
        } else if (Da.compareAndSet(false, true)) {
            final boolean z3 = z2;
            final Context context2 = context;
            final boolean z4 = z;
            final Intent intent2 = intent;
            rJU.vDE((Da) new Da("getNetworkType") {
                public void run() {
                    int unused = SSI.EM = z3 ? 0 : SSI.vDE(context2);
                    SSI.Da.set(false);
                    if (z4) {
                        SSI.vDE(context2, intent2, SSI.EM, z3);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public static void vDE(Context context, Intent intent, int i, boolean z) {
        Map<Is, Object> map = vDE;
        if (map != null && map.size() > 0) {
            for (Is next : map.keySet()) {
                if (next != null) {
                    try {
                        next.Is(context, intent, !z, i);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static int Is(Context context, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (eV + j <= elapsedRealtime) {
            return vDE(context);
        }
        if (EM == -1) {
            return vDE(context);
        }
        if (elapsedRealtime - eV >= ((long) rJU)) {
            vDE(context, (Intent) null, false, false);
        }
        return EM;
    }

    /* access modifiers changed from: private */
    public static int vDE(Context context) {
        EM = Eq(context);
        eV = SystemClock.elapsedRealtime();
        return EM;
    }

    public static void Is(Is is, Context context) {
        if (is != null) {
            if (!Eq.get()) {
                try {
                    context.registerReceiver(new vDE(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    Eq.set(true);
                } catch (Throwable unused) {
                }
            }
            vDE.put(is, Is);
        }
    }

    public static void Is(Is is) {
        if (is != null) {
            vDE.remove(is);
        }
    }
}
