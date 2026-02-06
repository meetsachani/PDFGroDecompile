package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.Da.Eq.Eq;
import com.bytedance.sdk.component.Da.Eq.Is;
import com.bytedance.sdk.component.Da.Eq.eV;
import com.bytedance.sdk.component.Da.Eq.rJU;
import com.bytedance.sdk.component.Da.Eq.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class jT {
    private static volatile rJU Da;
    private static volatile rJU EM;
    private static volatile rJU Eq;
    private static volatile ThreadPoolExecutor Is = null;
    private static volatile rJU PLq;
    private static volatile rJU VH;
    private static volatile rJU bTR;
    private static volatile rJU eV;
    private static volatile rJU nO;
    private static volatile rJU rJU;
    private static volatile boolean vDE = false;

    static {
        Eq.Is((Is) new Is() {
            public void Is(rJU rju, vDE vde) {
                vde.vDE();
                new RuntimeException();
            }
        });
        Eq.Is((eV) new eV() {
            public void Is(final rJU rju) {
                if (!by.Is && rju != null) {
                    try {
                        LinkedHashMap<String, com.bytedance.sdk.component.Da.Eq.Is.Is> Is = rju.Is();
                        if (Is != null && Is.size() > 0) {
                            for (Map.Entry<String, com.bytedance.sdk.component.Da.Eq.Is.Is> value : Is.entrySet()) {
                                final com.bytedance.sdk.component.Da.Eq.Is.Is is = (com.bytedance.sdk.component.Da.Eq.Is.Is) value.getValue();
                                if (is != null) {
                                    com.bytedance.sdk.openadsdk.sWS.Eq.Is();
                                    com.bytedance.sdk.openadsdk.sWS.Eq.Is("pag_thread_pool_state", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                                        public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("name", is.Is());
                                                jSONObject.put("times", is.vDE());
                                                jSONObject.put("runMaxTime", is.rJU());
                                                jSONObject.put("waitMaxTime", is.eV());
                                                long vDE2 = (long) (is.vDE() == 0 ? 1 : is.vDE());
                                                jSONObject.put("avgRunTime", is.EM() / vDE2);
                                                jSONObject.put("avgWaitTime", is.Eq() / vDE2);
                                                jSONObject.put("poolType", rju.vDE());
                                            } catch (Exception e) {
                                                ySz.Is("ThreadUtils", "run: ", e);
                                            }
                                            return EM.vDE().Is("pag_thread_pool_state").vDE(jSONObject.toString());
                                        }
                                    });
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            }
        });
    }

    private static ThreadPoolExecutor Bm() {
        rJU rju;
        rJU rju2 = Eq;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(Eq)) {
                    Eq = Is("ad", Eq);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = Eq;
        }
        return rju;
    }

    public static ExecutorService Da() {
        return eAq() ? ID() : com.bytedance.sdk.component.Da.rJU.Eq();
    }

    private static rJU Dv() {
        rJU rju;
        rJU rju2 = PLq;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(PLq)) {
                    PLq = Is("imgdisk", PLq);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = PLq;
        }
        return rju;
    }

    public static ExecutorService EM() {
        if (eAq()) {
            return sWS();
        }
        return com.bytedance.sdk.component.Da.rJU.EM();
    }

    public static ExecutorService Eq() {
        if (eAq()) {
            return Dv();
        }
        return com.bytedance.sdk.component.Da.rJU.Eq();
    }

    private static rJU ID() {
        rJU rju;
        rJU rju2 = bTR;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(bTR)) {
                    bTR = Is("io", bTR);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = bTR;
        }
        return rju;
    }

    public static ScheduledExecutorService Is() {
        return com.bytedance.sdk.component.Da.rJU.rJU();
    }

    public static rJU PLq() {
        rJU rju;
        rJU rju2 = nO;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(nO)) {
                    nO = Is("net", nO);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = nO;
        }
        return rju;
    }

    public static rJU VH() {
        rJU rju;
        rJU rju2 = rJU;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(rJU)) {
                    rJU = Is("cache", rJU);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = rJU;
        }
        return rju;
    }

    private static rJU YWK() {
        rJU rju;
        rJU rju2 = eV;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(eV)) {
                    eV = Is("aidl", eV);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = eV;
        }
        return rju;
    }

    public static boolean bTR() {
        String str = eAq() ? "pag_log" : "csj_log";
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    public static boolean eAq() {
        if (vZ.rmy()) {
            return vZ.eC().ZFE();
        }
        return true;
    }

    public static ExecutorService eV() {
        if (eAq()) {
            return VH();
        }
        return com.bytedance.sdk.component.Da.rJU.vDE();
    }

    public static rJU nO() {
        rJU rju;
        rJU rju2 = VH;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(VH)) {
                    VH = Is("express", VH);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = VH;
        }
        return rju;
    }

    public static boolean rJU() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    private static rJU sWS() {
        rJU rju;
        rJU rju2 = EM;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(EM)) {
                    EM = Is("log", EM);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = EM;
        }
        return rju;
    }

    private static rJU uQ() {
        rJU rju;
        rJU rju2 = Da;
        if (!Is(rju2)) {
            return rju2;
        }
        synchronized (jT.class) {
            try {
                if (Is(Da)) {
                    Da = Is("image", Da);
                }
            } catch (Throwable th) {
                throw th;
            }
            rju = Da;
        }
        return rju;
    }

    public static ExecutorService vDE() {
        if (eAq()) {
            return uQ();
        }
        return com.bytedance.sdk.component.Da.rJU.nO();
    }

    private static ThreadPoolExecutor vZ() {
        int i;
        if (Is == null) {
            synchronized (jT.class) {
                try {
                    if (Is == null) {
                        if (vZ.rmy()) {
                            i = vZ.eC().mKm();
                            vDE = true;
                        } else {
                            i = 4;
                        }
                        Is = new ThreadPoolExecutor(i, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public static void Is(Runnable runnable) {
        if (runnable == null || by.Is) {
            return;
        }
        if (rJU()) {
            runnable.run();
        } else {
            Bm.Eq().post(runnable);
        }
    }

    public static void EM(final Da da) {
        if (da == null || by.Is) {
            return;
        }
        if (eAq()) {
            Bm().execute(new vDE(da.getName()) {
                public void run() {
                    da.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Da.rJU.eV(da);
        }
    }

    public static void Eq(final Da da) {
        if (da == null || by.Is) {
            return;
        }
        if (eAq()) {
            sWS().execute(new vDE(da.getName()) {
                public void run() {
                    da.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Da.rJU.Eq(da);
        }
    }

    public static void eV(final Da da) {
        if (!by.Is) {
            if (eAq()) {
                Bm().execute(new vDE(da.getName(), da) {
                    public void run() {
                        da.run();
                    }
                });
                return;
            }
            ThreadPoolExecutor vZ = vZ();
            vZ.execute(da);
            if (!vDE && vZ.rmy()) {
                vDE = true;
                vZ.setCorePoolSize(vZ.eC().mKm());
            }
        }
    }

    public static void vDE(Runnable runnable) {
        if (runnable != null) {
            Bm.Eq().removeCallbacks(runnable);
        }
    }

    public static void vDE(final Da da) {
        if (!by.Is) {
            if (eAq()) {
                ID().execute(new vDE(da.getName()) {
                    public void run() {
                        da.run();
                    }
                });
            } else {
                com.bytedance.sdk.component.Da.rJU.vDE(da);
            }
        }
    }

    public static void Is(final Da da) {
        if (!by.Is) {
            if (eAq()) {
                VH().execute(new vDE(da.getName()) {
                    public void run() {
                        da.run();
                    }
                });
            } else {
                com.bytedance.sdk.component.Da.rJU.Is(da);
            }
        }
    }

    public static void Eq(final Da da, int i) {
        if (da == null || by.Is) {
            return;
        }
        if (eAq()) {
            YWK().execute(new vDE(da.getName()) {
                public void run() {
                    da.run();
                }
            });
        } else {
            com.bytedance.sdk.component.Da.rJU.Eq(da, i);
        }
    }

    public static void vDE(final Da da, int i) {
        if (da == null || by.Is) {
            return;
        }
        if (eAq()) {
            AnonymousClass8 r0 = new vDE(da.getName()) {
                public void run() {
                    da.run();
                }
            };
            r0.Is(i);
            sWS().execute(r0);
            return;
        }
        com.bytedance.sdk.component.Da.rJU.vDE(da, i);
    }

    public static void Is(final Da da, int i) {
        if (da == null || by.Is) {
            return;
        }
        if (eAq()) {
            AnonymousClass6 r0 = new vDE(da.getName()) {
                public void run() {
                    da.run();
                }
            };
            r0.Is(i);
            ID().execute(r0);
            return;
        }
        com.bytedance.sdk.component.Da.rJU.Is(da, 5, i);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.bytedance.sdk.component.Da.Eq.rJU.Is vDE(java.lang.String r15) {
        /*
            r0 = 8
            r1 = 6
            r2 = 0
            r3 = 1
            r4 = -1
            r5 = 2
            r6 = 4
            r7 = 3
            boolean r8 = android.text.TextUtils.isEmpty(r15)
            if (r8 == 0) goto L_0x0011
            java.lang.String r15 = "unknown"
        L_0x0011:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r8 = new com.bytedance.sdk.component.Da.Eq.rJU$Is
            r8.<init>()
            r15.getClass()
            r9 = 10000(0x2710, double:4.9407E-320)
            r11 = 20000(0x4e20, double:9.8813E-320)
            r13 = 10
            int r14 = r15.hashCode()
            switch(r14) {
                case -1308979344: goto L_0x008f;
                case 3107: goto L_0x0084;
                case 3366: goto L_0x0079;
                case 107332: goto L_0x006e;
                case 108957: goto L_0x0063;
                case 2993840: goto L_0x0058;
                case 94416770: goto L_0x004d;
                case 100313435: goto L_0x0042;
                case 1236319578: goto L_0x0036;
                case 1917389792: goto L_0x0029;
                default: goto L_0x0026;
            }
        L_0x0026:
            r14 = r4
            goto L_0x0099
        L_0x0029:
            java.lang.String r14 = "imgdisk"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x0032
            goto L_0x0026
        L_0x0032:
            r14 = 9
            goto L_0x0099
        L_0x0036:
            java.lang.String r14 = "monitor"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x003f
            goto L_0x0026
        L_0x003f:
            r14 = r0
            goto L_0x0099
        L_0x0042:
            java.lang.String r14 = "image"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x004b
            goto L_0x0026
        L_0x004b:
            r14 = 7
            goto L_0x0099
        L_0x004d:
            java.lang.String r14 = "cache"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x0056
            goto L_0x0026
        L_0x0056:
            r14 = r1
            goto L_0x0099
        L_0x0058:
            java.lang.String r14 = "aidl"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x0061
            goto L_0x0026
        L_0x0061:
            r14 = 5
            goto L_0x0099
        L_0x0063:
            java.lang.String r14 = "net"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x006c
            goto L_0x0026
        L_0x006c:
            r14 = r6
            goto L_0x0099
        L_0x006e:
            java.lang.String r14 = "log"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x0077
            goto L_0x0026
        L_0x0077:
            r14 = r7
            goto L_0x0099
        L_0x0079:
            java.lang.String r14 = "io"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x0082
            goto L_0x0026
        L_0x0082:
            r14 = r5
            goto L_0x0099
        L_0x0084:
            java.lang.String r14 = "ad"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x008d
            goto L_0x0026
        L_0x008d:
            r14 = r3
            goto L_0x0099
        L_0x008f:
            java.lang.String r14 = "express"
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L_0x0098
            goto L_0x0026
        L_0x0098:
            r14 = r2
        L_0x0099:
            switch(r14) {
                case 0: goto L_0x021b;
                case 1: goto L_0x01f6;
                case 2: goto L_0x01d1;
                case 3: goto L_0x01ac;
                case 4: goto L_0x0186;
                case 5: goto L_0x0160;
                case 6: goto L_0x0136;
                case 7: goto L_0x0110;
                case 8: goto L_0x00ea;
                case 9: goto L_0x00c4;
                default: goto L_0x009c;
            }
        L_0x009c:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r0)
            r0 = 16
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r0)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r11)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x00c4:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r7)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r9)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x00ea:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r9)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x0110:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r7)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r7)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r11)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x0136:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            r0 = 5000(0x1388, double:2.4703E-320)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r0)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            r0 = 20
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r0)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x0160:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r6)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r9)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x0186:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r9)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x01ac:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r6)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r1)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r11)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x01d1:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r6)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r11)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x01f6:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r6)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r6)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r11)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
            goto L_0x023f
        L_0x021b:
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r8.Is((java.lang.String) r15)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((int) r5)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((int) r6)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Eq((int) r2)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((long) r9)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.Is((boolean) r3)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.eV((int) r4)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.EM((int) r13)
            com.bytedance.sdk.component.Da.Eq.rJU$Is r15 = r15.vDE((boolean) r2)
        L_0x023f:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.jT.vDE(java.lang.String):com.bytedance.sdk.component.Da.Eq.rJU$Is");
    }

    public static void Is(vDE vde) {
        PLq().execute(vde);
    }

    private static boolean Is(rJU rju) {
        if (rju != null) {
            return !rju.Eq() && vZ.rmy();
        }
        return true;
    }

    private static rJU Is(String str, rJU rju) {
        rJU.Is Is2 = Is(str);
        if (rju == null) {
            return Is2.Is();
        }
        rju.Is(Is2);
        return rju;
    }

    private static rJU.Is Is(String str) {
        rJU.Is vDE2 = vDE(str);
        try {
            if (vZ.rmy()) {
                vDE2.vDE(true);
                JSONObject NGr = vZ.eC().NGr();
                JSONObject optJSONObject = NGr != null ? NGr.optJSONObject(str) : null;
                if (optJSONObject != null) {
                    vDE2.vDE(true);
                    if (optJSONObject.has("coreSize")) {
                        vDE2.Is(optJSONObject.optInt("coreSize"));
                    }
                    if (optJSONObject.has(SDKConstants.PARAM_CONTEXT_MAX_SIZE)) {
                        vDE2.vDE(optJSONObject.optInt(SDKConstants.PARAM_CONTEXT_MAX_SIZE));
                    }
                    if (optJSONObject.has("createSize")) {
                        vDE2.Eq(optJSONObject.optInt("createSize"));
                    }
                    if (optJSONObject.has("keepAlive")) {
                        vDE2.Is((long) optJSONObject.optInt("keepAlive"));
                    }
                    if (optJSONObject.has("allowCoreTimeOut")) {
                        vDE2.Is(optJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (optJSONObject.has("reportLogThreshold")) {
                        vDE2.eV(optJSONObject.optInt("reportLogThreshold"));
                    }
                    if (optJSONObject.has("logTaskCount")) {
                        vDE2.EM(optJSONObject.optInt("logTaskCount"));
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return vDE2;
    }
}
