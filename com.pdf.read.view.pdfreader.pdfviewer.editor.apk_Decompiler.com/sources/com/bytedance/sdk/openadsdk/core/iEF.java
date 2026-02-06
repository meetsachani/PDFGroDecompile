package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class iEF {
    private static final AtomicInteger EM;
    private static final AtomicInteger Eq;
    private static final AtomicInteger Is;
    private static final AtomicInteger vDE;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        Is = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        vDE = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        Eq = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        EM = atomicInteger4;
        atomicInteger.addAndGet(EM.Is("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(EM.Is("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(EM.Is("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(EM.Is("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static void Is() {
        try {
            long Is2 = EM.Is("encrypt_statistics_file", "upload_time_key", 0);
            int i = (Is2 > 0 ? 1 : (Is2 == 0 ? 0 : -1));
            if (i > 0 && System.currentTimeMillis() - Is2 >= SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                vDE();
                synchronized (iEF.class) {
                    Is.set(0);
                    vDE.set(0);
                    Eq.set(0);
                    EM.set(0);
                    EM.Is("encrypt_statistics_file");
                    EM.Is("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                }
            } else if (i <= 0 || Is2 > System.currentTimeMillis()) {
                EM.Is("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable unused) {
        }
    }

    private static void vDE() {
        final int i = Is.get();
        final int i2 = vDE.get();
        final int i3 = Eq.get();
        final int i4 = EM.get();
        Eq.Is("crypt_v4_statistics", false, (vDE) new vDE() {
            @Nullable
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i);
                    jSONObject.put("encrypt_fail_count", i2);
                    jSONObject.put("decrypt_success_count", i3);
                    jSONObject.put("decrypt_fail_count", i4);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("crypt_v4_statistics").vDE(jSONObject.toString());
            }
        });
    }

    public static synchronized void vDE(boolean z) {
        synchronized (iEF.class) {
            if (z) {
                EM.Is("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(Is.incrementAndGet()));
            } else {
                EM.Is("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(vDE.incrementAndGet()));
            }
        }
    }

    public static void Is(final int i, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i2) {
        Eq.Is("crypt_v4_fail", false, (vDE) new vDE() {
            @Nullable
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i2);
                    if (i2 == 6) {
                        jSONObject.put("model", Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("crypt_v4_fail").vDE(jSONObject.toString());
            }
        });
    }

    public static synchronized void Is(boolean z) {
        synchronized (iEF.class) {
            if (z) {
                EM.Is("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(Eq.incrementAndGet()));
            } else {
                EM.Is("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(Eq.incrementAndGet()));
            }
        }
    }

    public static void Is(JSONObject jSONObject) {
        vDE(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }
}
