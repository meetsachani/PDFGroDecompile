package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM.Is;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.Tf;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class Eq {
    private static final ConcurrentHashMap<String, vDE> Is = new ConcurrentHashMap<>();

    public static void Is(boolean z) {
        String str;
        File vDE = vDE();
        if (!vDE.exists()) {
            if (vDE.Eq()) {
                str = Is.vDE("tt_sdk_settings", "ad_slot_conf", (String) null);
            } else {
                str = Tf.Is("tt_sdk_settings", uQ.Is()).Is("ad_slot_conf", (String) null);
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    HashMap<String, vDE> vDE2 = vDE(new JSONArray(str));
                    if (!vDE2.isEmpty()) {
                        ConcurrentHashMap<String, vDE> concurrentHashMap = Is;
                        concurrentHashMap.clear();
                        concurrentHashMap.putAll(vDE2);
                    }
                } catch (Exception unused) {
                }
            }
        } else {
            try {
                HashMap<String, vDE> vDE3 = vDE(new JSONArray(new String(bTR.EM(vDE))));
                if (!vDE3.isEmpty()) {
                    for (Map.Entry next : vDE3.entrySet()) {
                        Is.put((String) next.getKey(), (vDE) next.getValue());
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @NonNull
    private static HashMap<String, vDE> vDE(JSONArray jSONArray) {
        HashMap<String, vDE> hashMap = new HashMap<>();
        int i = 0;
        while (i < jSONArray.length()) {
            try {
                vDE Is2 = Is(jSONArray.getJSONObject(i));
                if (Is2 != null) {
                    hashMap.put(Is2.Is, Is2);
                }
                i++;
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    @NonNull
    private static File vDE() {
        return new File(uQ.Is().getFilesDir(), "tt_ads_conf_sr");
    }

    private static vDE vDE(String str) {
        return new vDE(str, 1);
    }

    private static vDE Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new vDE(jSONObject);
    }

    @NonNull
    public static vDE Is(String str) {
        vDE vde = Is.get(str);
        return vde == null ? vDE(str) : vde;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is(org.json.JSONArray r5) {
        /*
            if (r5 != 0) goto L_0x0003
            return
        L_0x0003:
            java.io.File r0 = vDE()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r0.getParent()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r0.getName()
            r3.append(r4)
            java.lang.String r4 = ".tmp"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.<init>(r2, r3)
            r2 = 0
            boolean r3 = r1.exists()     // Catch:{ Exception -> 0x0033 }
            if (r3 == 0) goto L_0x0035
            r1.delete()     // Catch:{ Exception -> 0x0033 }
            goto L_0x0035
        L_0x0030:
            r5 = move-exception
            goto L_0x00a9
        L_0x0033:
            r0 = move-exception
            goto L_0x0065
        L_0x0035:
            java.io.FileWriter r3 = new java.io.FileWriter     // Catch:{ Exception -> 0x0033 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r2 = r5.toString()     // Catch:{ Exception -> 0x0063, all -> 0x0060 }
            r3.write(r2)     // Catch:{ Exception -> 0x0063, all -> 0x0060 }
            r1.renameTo(r0)     // Catch:{ Exception -> 0x0063, all -> 0x0060 }
            java.lang.String r0 = "tt_sdk_settings"
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ Exception -> 0x0063, all -> 0x0060 }
            com.bytedance.sdk.openadsdk.utils.Tf r0 = com.bytedance.sdk.openadsdk.utils.Tf.Is((java.lang.String) r0, (android.content.Context) r2)     // Catch:{ Exception -> 0x0063, all -> 0x0060 }
            java.lang.String r2 = "ad_slot_conf"
            r0.Is(r2)     // Catch:{ Exception -> 0x0063, all -> 0x0060 }
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x005c
            r1.delete()
        L_0x005c:
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r3)
            goto L_0x0078
        L_0x0060:
            r5 = move-exception
            r2 = r3
            goto L_0x00a9
        L_0x0063:
            r0 = move-exception
            r2 = r3
        L_0x0065:
            java.lang.String r3 = "SdkSettings.AdSlot"
            java.lang.String r4 = "saveAdSlotToLocal: "
            android.util.Log.e(r3, r4, r0)     // Catch:{ all -> 0x0030 }
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x0075
            r1.delete()
        L_0x0075:
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r2)
        L_0x0078:
            java.util.HashMap r5 = vDE((org.json.JSONArray) r5)
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L_0x00a8
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x008a:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x00a8
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            com.bytedance.sdk.openadsdk.core.settings.vDE r0 = (com.bytedance.sdk.openadsdk.core.settings.vDE) r0
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.vDE> r2 = Is
            r2.put(r1, r0)
            goto L_0x008a
        L_0x00a8:
            return
        L_0x00a9:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x00b2
            r1.delete()
        L_0x00b2:
            com.bytedance.sdk.openadsdk.utils.vZ.Is(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.Eq.Is(org.json.JSONArray):void");
    }

    public static void Is() {
        File vDE = vDE();
        if (vDE.exists()) {
            vDE.delete();
        }
    }
}
