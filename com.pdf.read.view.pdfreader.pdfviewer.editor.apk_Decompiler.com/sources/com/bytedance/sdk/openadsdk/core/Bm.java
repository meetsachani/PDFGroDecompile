package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.uQ.Eq;
import com.bytedance.sdk.openadsdk.uQ.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.ironsource.d9;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class Bm {
    private static volatile Handler Da = null;
    public static float EM = 1.0f;
    public static long Eq = 0;
    public static volatile boolean Is = false;
    private static volatile HandlerThread bTR;
    public static long eV = System.currentTimeMillis();
    private static volatile int rJU = 0;
    public static AtomicBoolean vDE = new AtomicBoolean(false);

    static {
        AnonymousClass1 r0 = new HandlerThread("csj_init_handle", 10) {
            boolean Is = false;

            public synchronized void start() {
                if (!this.Is) {
                    this.Is = true;
                    super.start();
                }
            }
        };
        bTR = r0;
        r0.start();
        Da.Is(bTR);
    }

    public static void Da() {
        vDE().post(new Runnable() {
            public void run() {
                try {
                    Eq.Is((EM) new EM() {
                        public Is generatorModel() {
                            return C3038OoooO.cWbN6pumKk(d9.a.f);
                        }
                    });
                } catch (Throwable th) {
                    ySz.Eq("InitHelper", th.getMessage());
                }
            }
        });
    }

    public static int EM() {
        return rJU;
    }

    public static Handler Eq() {
        return new Handler(Looper.getMainLooper());
    }

    public static void Is(long j) {
        eV = j;
    }

    public static void bTR() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - Eq > 10000) {
            synchronized (Bm.class) {
                try {
                    if (elapsedRealtime - Eq > 10000) {
                        Eq = elapsedRealtime;
                        VH.Is().post(new Runnable() {
                            public void run() {
                                String Eq = vZ.Eq(uQ.Is());
                                if (!TextUtils.equals(Eq, vZ.EM)) {
                                    vZ.eC().Is(6, true);
                                    vZ.EM = Eq;
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean eV() {
        return EM() == 1;
    }

    public static void rJU() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - Eq > 10000) {
            Eq = elapsedRealtime;
            jT.Is((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("onSharedPreferenceChanged") {
                public void run() {
                    String Eq = vZ.Eq(uQ.Is());
                    if (!TextUtils.equals(Eq, vZ.EM)) {
                        vZ.eC().Is(6, true);
                        vZ.EM = Eq;
                    }
                }
            });
        }
    }

    public static Handler vDE() {
        if (bTR == null || !bTR.isAlive()) {
            synchronized (Bm.class) {
                try {
                    if (bTR != null) {
                        if (!bTR.isAlive()) {
                        }
                    }
                    bTR = Da.Is("csj_init_handle", -1);
                    Da = new Handler(bTR.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (Da == null) {
            synchronized (Bm.class) {
                try {
                    if (Da == null) {
                        Da = new Handler(bTR.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Da;
    }

    public static long Is() {
        return eV;
    }

    public static void Is(int i) {
        rJU = i;
    }

    public static void Is(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if ("mediation".equals(jSONObject.optString("name", ""))) {
                        VH.vDE().vDE(jSONObject.optString("value", ""));
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            ySz.Eq("InitHelper", th.getMessage());
        }
    }
}
