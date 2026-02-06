package com.bytedance.sdk.openadsdk.EM.Is;

import com.bytedance.sdk.openadsdk.sWS.Eq;

public class Is {
    public static final vDE EM = new vDE(0);
    public static final vDE Eq = new vDE(2);
    public static final vDE Is = new vDE(0);
    public static final vDE eV = new vDE(1);
    public static final vDE rJU = new vDE(2);
    public static final vDE vDE = new vDE(1);

    public static void Is(vDE vde, boolean z, int i, long j) {
        try {
            vde.bTR.getAndSet(true);
            if (z) {
                vde.Is.incrementAndGet();
                vde.Eq.addAndGet(j);
                return;
            }
            vde.vDE.incrementAndGet();
            Integer num = vde.rJU.get(Integer.valueOf(i));
            if (num != null) {
                vde.rJU.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
            } else {
                vde.rJU.put(Integer.valueOf(i), 1);
            }
        } catch (Throwable unused) {
        }
    }

    public static void vDE() {
        try {
            Eq.vDE("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_net_ad");
            Eq.vDE("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_net_state");
            Eq.vDE("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_net_trail");
            Eq.vDE("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_db_ad");
            Eq.vDE("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_db_state");
            Eq.vDE("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.EM.Is.vDE("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }

    public static void Is(vDE vde, boolean z) {
        try {
            vde.bTR.getAndSet(true);
            if (z) {
                vde.Is.incrementAndGet();
            } else {
                vde.vDE.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void Is(vDE vde) {
        try {
            vde.bTR.getAndSet(true);
            vde.eV.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void Is() {
        try {
            vDE vde = Is;
            if (vde.bTR.get()) {
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", vde.Is().toString());
            }
            vDE vde2 = vDE;
            if (vde2.bTR.get()) {
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_net_state", "tt_sdk_event_net_state", vde2.Is().toString());
            }
            vDE vde3 = Eq;
            if (vde3.bTR.get()) {
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", vde3.Is().toString());
            }
            vDE vde4 = EM;
            if (vde4.bTR.get()) {
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", vde4.vDE().toString());
            }
            vDE vde5 = eV;
            if (vde5.bTR.get()) {
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_db_state", "tt_sdk_event_db_state", vde5.vDE().toString());
            }
            vDE vde6 = rJU;
            if (vde6.bTR.get()) {
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", vde6.vDE().toString());
            }
        } catch (Throwable unused) {
        }
    }
}
