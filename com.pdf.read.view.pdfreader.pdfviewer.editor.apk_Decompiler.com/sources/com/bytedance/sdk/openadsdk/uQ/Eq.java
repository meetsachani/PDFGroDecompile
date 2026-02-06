package com.bytedance.sdk.openadsdk.uQ;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import com.ironsource.mediationsdk.metadata.a;
import java.util.List;
import org.json.JSONObject;

public class Eq {
    private static volatile Handler EM;
    private static volatile HandlerThread Eq = Da.Is("pag__bus_monitor", 0);
    private static volatile Is Is;
    /* access modifiers changed from: private */
    public static Boolean vDE;

    /* access modifiers changed from: private */
    public static Handler eV() {
        if (Eq == null || !Eq.isAlive()) {
            synchronized (Bm.class) {
                try {
                    if (Eq != null) {
                        if (!Eq.isAlive()) {
                        }
                    }
                    Eq = Da.Is("csj_init_handle", -1);
                    EM = new Handler(Eq.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (EM == null) {
            synchronized (Bm.class) {
                try {
                    if (EM == null) {
                        EM = new Handler(Eq.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return EM;
    }

    public static void vDE(EM em) {
        Is().Is((EM) new eV(em, 0, 1, 0));
    }

    public static void Eq(EM em) {
        Is().Is((EM) new eV(em, 0, 0, 1));
    }

    public static Is Is() {
        if (Is == null) {
            synchronized (Eq.class) {
                try {
                    if (Is == null) {
                        Is = Is.Is((vDE) new vDE() {
                            public Context getContext() {
                                return uQ.Is();
                            }

                            public Handler getHandler() {
                                return Eq.eV();
                            }

                            public int getOnceLogCount() {
                                int Is = Is.Is("bus_monitor_config", "once_count", 10);
                                if (Is > 100 || Is < 5) {
                                    return 10;
                                }
                                return Is;
                            }

                            public int getOnceLogInterval() {
                                int Is = Is.Is("bus_monitor_config", "once_interval", 10000);
                                if (Is < 10000) {
                                    return 10000;
                                }
                                return Is;
                            }

                            public HandlerThread getSafeHandlerThread(String str, int i) {
                                return Da.Is(str, i);
                            }

                            public int getUploadIntervalTime() {
                                int Is = Is.Is("bus_monitor_config", "interval", 43200000);
                                if (Is < 3600000) {
                                    return 86400000;
                                }
                                return Is;
                            }

                            public boolean isMonitorOpen() {
                                if (Eq.vDE != null) {
                                    return Eq.vDE.booleanValue();
                                }
                                boolean z = false;
                                if (Is.Is("bus_monitor_config", a.j, 0) == 1) {
                                    z = true;
                                }
                                Boolean unused = Eq.vDE = Boolean.valueOf(z);
                                return Eq.vDE.booleanValue();
                            }

                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.uQ.vDE.Is> list) {
                                if (list != null && !list.isEmpty()) {
                                    for (final com.bytedance.sdk.openadsdk.uQ.vDE.Is next : list) {
                                        com.bytedance.sdk.openadsdk.sWS.Eq.Is();
                                        com.bytedance.sdk.openadsdk.sWS.Eq.Is("bus_monitor", false, (vDE) new vDE() {
                                            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                                                JSONObject jSONObject = new JSONObject();
                                                try {
                                                    jSONObject.put("sdk_version", next.vDE());
                                                    jSONObject.put("scene", next.Eq());
                                                    jSONObject.put("start_count", next.EM());
                                                    jSONObject.put("success_count", next.eV());
                                                    jSONObject.put("fail_count", next.rJU());
                                                    jSONObject.put("rit", next.bTR());
                                                    jSONObject.put("tag", next.Da());
                                                    jSONObject.put("label", next.VH());
                                                    jSONObject.put("mediation", next.PLq());
                                                    jSONObject.put("is_init", next.eAq());
                                                    jSONObject.put("extra", next.vZ());
                                                    return EM.vDE().Is("bus_monitor").vDE(jSONObject.toString());
                                                } catch (Exception e) {
                                                    ySz.Is("BusMonitorUtils", "onMonitorUpload: ", e);
                                                    return null;
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public static void vDE() {
        Is().Is(true);
    }

    public static void Is(EM em) {
        Is().Is((EM) new eV(em, 1, 0, 0));
    }
}
