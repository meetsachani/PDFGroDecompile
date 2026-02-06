package com.bytedance.sdk.component.adexpress.Is.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.Is.Eq.EM;
import com.bytedance.sdk.component.adexpress.Is.Is.Eq;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import com.bytedance.sdk.component.bTR.vDE.vDE;
import com.facebook.internal.ServerProtocol;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class bTR {
    private static volatile bTR Is;
    private AtomicBoolean vDE = new AtomicBoolean(false);

    private bTR() {
    }

    private JSONObject Eq(String str) {
        Eq Eq = Is.Is().Eq();
        if (Eq == null) {
            return null;
        }
        vDE bTR = Eq.bTR();
        bTR.vDE(str);
        com.bytedance.sdk.component.bTR.vDE Is2 = bTR.Is();
        if (Is2 != null) {
            try {
                if (Is2.rJU() && Is2.EM() != null) {
                    return new JSONObject(Is2.EM());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Set<String> vDE(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return rJU.Is().vDE(str);
    }

    public static bTR Is() {
        if (Is == null) {
            synchronized (bTR.class) {
                try {
                    if (Is == null) {
                        Is = new bTR();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    private void vDE() {
        if (Is.Is().Eq() != null) {
            int Is2 = Is.Is().Eq().Is();
            if (Is2 <= 0) {
                Is2 = 100;
            }
            List<com.bytedance.sdk.component.adexpress.Is.Eq.vDE> vDE2 = rJU.Is().vDE();
            if (vDE2 != null && !vDE2.isEmpty() && Is2 < vDE2.size()) {
                TreeMap treeMap = new TreeMap();
                for (com.bytedance.sdk.component.adexpress.Is.Eq.vDE next : vDE2) {
                    treeMap.put(next.bTR(), next);
                }
                HashSet hashSet = new HashSet();
                int size = (int) (((float) vDE2.size()) - (((float) Is2) * 0.75f));
                int i = 0;
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && i < size) {
                        i++;
                        ((Long) entry.getKey()).getClass();
                        com.bytedance.sdk.component.adexpress.Is.Eq.vDE vde = (com.bytedance.sdk.component.adexpress.Is.Eq.vDE) entry.getValue();
                        if (vde != null) {
                            hashSet.add(vde.vDE());
                        }
                    }
                }
                Is((Set<String>) hashSet);
                this.vDE.set(false);
            } else if (vDE2 != null) {
                vDE2.size();
            }
        }
    }

    public com.bytedance.sdk.component.adexpress.Is.Eq.vDE Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return rJU.Is().Is(str);
    }

    public void Is(EM em, String str) {
        String str2;
        if (em != null) {
            final String str3 = em.Is;
            final String str4 = em.Eq;
            final String str5 = em.vDE;
            final String str6 = em.EM;
            final String str7 = em.eV;
            if (Is.Is().Eq() != null) {
                str2 = Is.Is().Eq().Da();
            } else {
                str2 = "";
            }
            final String str8 = TextUtils.isEmpty(str) ? str2 : str;
            if (!TextUtils.isEmpty(str3)) {
                com.bytedance.sdk.component.adexpress.EM.EM.Is(new Da("saveTemplate") {
                    public void run() {
                        bTR.this.Is(str3, str4, str5, str6, str7, str8);
                    }
                }, 10);
            }
        }
    }

    private void vDE(String str, String str2, String str3, String str4, String str5, String str6) {
        rJU.Is().Is(new com.bytedance.sdk.component.adexpress.Is.Eq.vDE().Is(str).vDE(str2).Eq(str3).EM(str4).eV(str5).rJU(str6).Is(Long.valueOf(System.currentTimeMillis())), false);
        vDE();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0056, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void Is(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            r7 = this;
            monitor-enter(r7)
            com.bytedance.sdk.component.adexpress.Is.Eq.vDE r0 = r7.Is((java.lang.String) r8)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0023
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x001f }
            if (r0 != 0) goto L_0x0021
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0014
            goto L_0x0021
        L_0x0014:
            r0 = r7
            r1 = r13
            r2 = r8
            r3 = r10
            r4 = r9
            r5 = r11
            r6 = r12
            r0.vDE(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001f }
            goto L_0x0041
        L_0x001f:
            r8 = move-exception
            goto L_0x0057
        L_0x0021:
            monitor-exit(r7)
            return
        L_0x0023:
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x002d
            r7.Is(r9, r13, r8)     // Catch:{ all -> 0x001f }
            goto L_0x0041
        L_0x002d:
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0037
            r7.Is(r9, r13, r8)     // Catch:{ all -> 0x001f }
            goto L_0x0041
        L_0x0037:
            r0 = r7
            r1 = r13
            r2 = r8
            r3 = r10
            r4 = r9
            r5 = r11
            r6 = r12
            r0.vDE(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001f }
        L_0x0041:
            boolean r8 = com.bytedance.sdk.component.adexpress.Is.vDE.Da.Is((java.lang.String) r12)     // Catch:{ all -> 0x001f }
            boolean r9 = com.bytedance.sdk.component.adexpress.Is.vDE.vDE.eV()     // Catch:{ all -> 0x001f }
            if (r9 == 0) goto L_0x004d
            if (r8 == 0) goto L_0x0055
        L_0x004d:
            com.bytedance.sdk.component.adexpress.Is.vDE.eV r8 = com.bytedance.sdk.component.adexpress.Is.vDE.eV.vDE()     // Catch:{ all -> 0x001f }
            r9 = 1
            r8.Is((boolean) r9)     // Catch:{ all -> 0x001f }
        L_0x0055:
            monitor-exit(r7)
            return
        L_0x0057:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.vDE.bTR.Is(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    private void Is(String str, String str2, String str3) {
        JSONObject Eq;
        if (!TextUtils.isEmpty(str) && (Eq = Eq(str)) != null) {
            String optString = Eq.optString("md5");
            String optString2 = Eq.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            String optString3 = Eq.optString("data");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                com.bytedance.sdk.component.adexpress.Is.Eq.vDE Is2 = new com.bytedance.sdk.component.adexpress.Is.Eq.vDE().Is(str2).vDE(str3).Eq(optString).EM(str).eV(optString3).rJU(optString2).Is(Long.valueOf(System.currentTimeMillis()));
                rJU.Is().Is(Is2, false);
                vDE();
                if (Da.Is(optString2)) {
                    Is2.rJU(optString2);
                    eV.vDE().Is(true);
                }
            }
        }
    }

    public void Is(Set<String> set) {
        try {
            rJU.Is().Is(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
