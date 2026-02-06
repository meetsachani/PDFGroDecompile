package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.sWS.Is.eV;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public class PLq {
    private static final AtomicInteger Is = new AtomicInteger(0);
    private static final AtomicBoolean vDE = new AtomicBoolean(false);

    /* access modifiers changed from: private */
    public static void EM() {
        if (Is.getAndIncrement() <= 0) {
            jT.Is().schedule(new Runnable() {
                public void run() {
                    PLq.vDE(eAq.Is(uQ.Is()));
                }
            }, 10000, TimeUnit.MILLISECONDS);
        }
    }

    /* access modifiers changed from: private */
    public static void Eq() {
        Is.set(0);
    }

    public static void vDE(final String str) {
        jT.Eq(new Da("ipv6") {
            public void run() {
                JSONObject jSONObject;
                final String sWS = sp.sWS();
                Eq.Is(0, sWS);
                com.bytedance.sdk.openadsdk.uQ.Eq.Is((EM) new EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        return C3038OoooO.cWbN6pumKk("ipv6");
                    }
                });
                if (TextUtils.isEmpty(sWS)) {
                    Eq.Is(-1, sWS, -1, "url is null");
                    eV.Is("ipv6", "", -2, "url is null");
                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                            return C3038OoooO.cWbN6pumKk("ipv6");
                        }
                    });
                    return;
                }
                com.bytedance.sdk.component.bTR.vDE.EM vDE = vDE.Is().vDE().vDE();
                try {
                    vDE.vDE(sWS);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("connect_type", SSI.Is(uQ.Is(), 0));
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject2.put("device_id", Long.parseLong(str));
                    }
                    jSONObject2.put("header", com.bytedance.sdk.openadsdk.EM.Is.Eq.Is().vDE());
                    if (vZ.eC().Is(PangleEncryptConstant.CryptDataScene.APP_LOG)) {
                        jSONObject = PangleEncryptManager.encryptType4(jSONObject2, new HO(PangleEncryptConstant.CryptDataScene.DUAL_EVENT));
                        if (jSONObject == null || jSONObject.optInt("cypher") != 4) {
                            iEF.vDE(false);
                        } else {
                            iEF.vDE(true);
                            vDE.vDE("x-pgli18n", "4");
                            vDE.vDE(dc.K, "application/json; charset=utf-8");
                        }
                    } else {
                        jSONObject = com.bytedance.sdk.component.utils.Is.Is(jSONObject2);
                        if (PLq.vDE(jSONObject)) {
                            vDE.vDE("Content-Encoding", "union_sdk_encode");
                        }
                    }
                    if (PLq.vDE(jSONObject)) {
                        jSONObject2 = jSONObject;
                    }
                    vDE.vDE(dc.K, "application/json; charset=utf-8");
                    vDE.vDE(Command.HTTP_HEADER_USER_AGENT, sp.EM());
                    vDE.Is(jSONObject2);
                    vDE.Is(6);
                    vDE.Is("send_i_p_v6");
                    vDE.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                        public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                            if (vde.rJU()) {
                                PLq.vDE(vde.EM(), sWS);
                                return;
                            }
                            Eq.Is(-1, sWS, vde.Is(), vde.vDE());
                            eV.Is("ipv6", sWS, vde.Is(), vde.vDE());
                            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                    return C3038OoooO.cWbN6pumKk("ipv6");
                                }
                            });
                            PLq.EM();
                        }

                        public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                            if (iOException != null) {
                                Eq.Is(-1, sWS, 1, iOException.getMessage());
                                eV.Is("ipv6", sWS, -1, iOException.getMessage());
                                com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                        return C3038OoooO.cWbN6pumKk("ipv6");
                                    }
                                });
                            }
                            PLq.EM();
                        }
                    });
                } catch (Exception e) {
                    Eq.Is(-1, sWS, -2, e.getMessage());
                    eV.Is("ipv6", sWS, -3, e.getMessage());
                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                            return C3038OoooO.cWbN6pumKk("ipv6");
                        }
                    });
                    ySz.Eq(C3038OoooO.OooO0Oo(e, new StringBuilder("build ipv6 request failed:")), new Object[0]);
                }
            }
        });
    }

    public static class Is implements SSI.Is {
        private static final AtomicBoolean Is = new AtomicBoolean(false);
        private static volatile long vDE = -1;

        private Is() {
        }

        public static void Is() {
            if (Is.compareAndSet(false, true)) {
                vDE = System.currentTimeMillis();
                SSI.Is((SSI.Is) new Is(), uQ.Is());
            }
        }

        public void vDE() {
            SSI.Is((SSI.Is) this);
        }

        public void Is(Context context, Intent intent, boolean z, int i) {
            if (System.currentTimeMillis() - vDE >= 2000 && i != 0) {
                PLq.Eq();
                PLq.vDE(eAq.Is(uQ.Is()));
                vDE();
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c4 A[Catch:{ JSONException -> 0x0126 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void vDE(java.lang.String r13, java.lang.String r14) {
        /*
            java.lang.String r0 = "decrypt failed "
            java.lang.String r1 = "no ip type "
            java.lang.String r2 = "cypher type error"
            java.lang.String r3 = "ipv6"
            r4 = 2
            r5 = -1
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0126 }
            r6.<init>(r13)     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r13 = "cypher"
            int r13 = r6.optInt(r13)     // Catch:{ JSONException -> 0x0126 }
            r7 = 4
            r8 = 1
            if (r13 == r7) goto L_0x0029
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r5, (java.lang.String) r14, (int) r8, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0126 }
            r13 = -4
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r3, r14, r13, r2)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$3 r13 = new com.bytedance.sdk.openadsdk.core.PLq$3     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r13)     // Catch:{ JSONException -> 0x0126 }
            return
        L_0x0029:
            java.lang.String r13 = "message"
            java.lang.String r13 = r6.optString(r13)     // Catch:{ JSONException -> 0x0126 }
            android.util.Pair r13 = com.bytedance.sdk.component.embedapplog.PangleEncryptManager.decryptType4(r13)     // Catch:{ JSONException -> 0x0126 }
            java.lang.Object r2 = r13.second     // Catch:{ JSONException -> 0x0126 }
            if (r2 == 0) goto L_0x00fe
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0126 }
            java.lang.Object r13 = r13.second     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ JSONException -> 0x0126 }
            r0.<init>(r13)     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r13 = "ip_type"
            java.lang.String r13 = r0.optString(r13)     // Catch:{ JSONException -> 0x0126 }
            int r2 = r13.hashCode()     // Catch:{ JSONException -> 0x0126 }
            r6 = 3239397(0x316de5, float:4.539362E-39)
            if (r2 == r6) goto L_0x006c
            r6 = 3239399(0x316de7, float:4.539365E-39)
            if (r2 == r6) goto L_0x0064
            r6 = 1959784951(0x74cff1f7, float:1.3180091E32)
            if (r2 == r6) goto L_0x005a
            goto L_0x0076
        L_0x005a:
            java.lang.String r2 = "invalid"
            boolean r13 = r13.equals(r2)     // Catch:{ JSONException -> 0x0126 }
            if (r13 == 0) goto L_0x0076
            r13 = r4
            goto L_0x0077
        L_0x0064:
            boolean r13 = r13.equals(r3)     // Catch:{ JSONException -> 0x0126 }
            if (r13 == 0) goto L_0x0076
            r13 = 0
            goto L_0x0077
        L_0x006c:
            java.lang.String r2 = "ipv4"
            boolean r13 = r13.equals(r2)     // Catch:{ JSONException -> 0x0126 }
            if (r13 == 0) goto L_0x0076
            r13 = r8
            goto L_0x0077
        L_0x0076:
            r13 = r5
        L_0x0077:
            r2 = -6
            java.lang.String r6 = "key_ipv4"
            java.lang.String r9 = "key_ipv6"
            java.lang.String r10 = "no ip"
            java.lang.String r11 = "ttopenadsdk"
            java.lang.String r12 = "ip"
            if (r13 == 0) goto L_0x00c4
            if (r13 == r8) goto L_0x0099
            if (r13 == r4) goto L_0x0098
            r13 = 3
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r5, (java.lang.String) r14, (int) r13, (java.lang.String) r1)     // Catch:{ JSONException -> 0x0126 }
            r13 = -7
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r3, r14, r13, r1)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$9 r13 = new com.bytedance.sdk.openadsdk.core.PLq$9     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r13)     // Catch:{ JSONException -> 0x0126 }
        L_0x0098:
            return
        L_0x0099:
            boolean r13 = r0.has(r12)     // Catch:{ JSONException -> 0x0126 }
            if (r13 == 0) goto L_0x00b5
            java.lang.String r13 = r0.optString(r12)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is((java.lang.String) r11, (java.lang.String) r6, (java.lang.String) r13)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is(r11, r9)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r8, (java.lang.String) r14)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$7 r13 = new com.bytedance.sdk.openadsdk.core.PLq$7     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.vDE(r13)     // Catch:{ JSONException -> 0x0126 }
            return
        L_0x00b5:
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r5, (java.lang.String) r14, (int) r7, (java.lang.String) r10)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r3, r14, r2, r10)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$8 r13 = new com.bytedance.sdk.openadsdk.core.PLq$8     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r13)     // Catch:{ JSONException -> 0x0126 }
            return
        L_0x00c4:
            boolean r13 = r0.has(r12)     // Catch:{ JSONException -> 0x0126 }
            if (r13 == 0) goto L_0x00ef
            java.lang.String r13 = r0.optString(r12)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is((java.lang.String) r11, (java.lang.String) r9, (java.lang.String) r13)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.multipro.EM.EM.Is(r11, r6)     // Catch:{ JSONException -> 0x0126 }
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ JSONException -> 0x0126 }
            r0.<init>()     // Catch:{ JSONException -> 0x0126 }
            r0.put(r9, r13)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.VH.vDE r13 = com.bytedance.sdk.openadsdk.core.VH.vDE.vDE()     // Catch:{ JSONException -> 0x0126 }
            r13.Is((java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r8, (java.lang.String) r14)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$5 r13 = new com.bytedance.sdk.openadsdk.core.PLq$5     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.vDE(r13)     // Catch:{ JSONException -> 0x0126 }
            return
        L_0x00ef:
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r5, (java.lang.String) r14, (int) r7, (java.lang.String) r10)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r3, r14, r2, r10)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$6 r13 = new com.bytedance.sdk.openadsdk.core.PLq$6     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r13)     // Catch:{ JSONException -> 0x0126 }
            return
        L_0x00fe:
            java.lang.Object r13 = r13.first     // Catch:{ JSONException -> 0x0126 }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x0126 }
            int r13 = r13.intValue()     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r1 = java.lang.String.valueOf(r13)     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r1 = r0.concat(r1)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r5, (java.lang.String) r14, (int) r4, (java.lang.String) r1)     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch:{ JSONException -> 0x0126 }
            java.lang.String r13 = r0.concat(r13)     // Catch:{ JSONException -> 0x0126 }
            r0 = -5
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r3, r14, r0, r13)     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.core.PLq$4 r13 = new com.bytedance.sdk.openadsdk.core.PLq$4     // Catch:{ JSONException -> 0x0126 }
            r13.<init>()     // Catch:{ JSONException -> 0x0126 }
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r13)     // Catch:{ JSONException -> 0x0126 }
            return
        L_0x0126:
            java.lang.String r13 = "decrypt failed, wrong data "
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((int) r5, (java.lang.String) r14, (int) r4, (java.lang.String) r13)
            r0 = -8
            com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r3, r14, r0, r13)
            com.bytedance.sdk.openadsdk.core.PLq$10 r13 = new com.bytedance.sdk.openadsdk.core.PLq$10
            r13.<init>()
            com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.vDE(java.lang.String, java.lang.String):void");
    }

    public static void Is(String str) {
        AtomicBoolean atomicBoolean = vDE;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        if (!ID.Da(uQ.Is())) {
            atomicBoolean.set(false);
            return;
        }
        Is.Is();
        vDE(str);
    }

    /* access modifiers changed from: private */
    public static boolean vDE(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }
}
