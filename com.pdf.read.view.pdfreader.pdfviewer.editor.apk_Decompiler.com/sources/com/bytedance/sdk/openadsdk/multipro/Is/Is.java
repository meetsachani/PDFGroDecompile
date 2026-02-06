package com.bytedance.sdk.openadsdk.multipro.Is;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.rJU;
import com.bytedance.sdk.openadsdk.core.eV;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is {
    public static rJU Is;
    private static final ConcurrentHashMap<String, Object> vDE = new ConcurrentHashMap<>();

    public static rJU Is(Context context) {
        if (context == null) {
            try {
                uQ.Is();
            } catch (Throwable unused) {
                sp.Da("binder error");
            }
        }
        if (Is == null) {
            if (vDE.Eq()) {
                Is = rJU.Is.Is(com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Is(5));
            } else {
                Is = com.bytedance.sdk.openadsdk.multipro.aidl.Is.rJU.vDE();
            }
        }
        return Is;
    }

    private static String Is() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), EM.vDE, "/t_db/ttopensdk.db/");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:13|14|(1:16)|17|18|19) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0044 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Is(android.content.Context r3, java.lang.String r4, android.content.ContentValues r5) {
        /*
            if (r5 == 0) goto L_0x0048
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L_0x0009
            goto L_0x0048
        L_0x0009:
            java.lang.Object r0 = Is((java.lang.String) r4)
            monitor-enter(r0)
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x0044 }
            if (r1 != 0) goto L_0x0024
            com.bytedance.sdk.openadsdk.core.eV r3 = com.bytedance.sdk.openadsdk.core.eV.Is(r3)     // Catch:{ all -> 0x0044 }
            com.bytedance.sdk.openadsdk.core.rJU$Eq r3 = r3.Is()     // Catch:{ all -> 0x0044 }
            r1 = 0
            r3.Is((java.lang.String) r4, (java.lang.String) r1, (android.content.ContentValues) r5)     // Catch:{ all -> 0x0044 }
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            return
        L_0x0022:
            r3 = move-exception
            goto L_0x0046
        L_0x0024:
            com.bytedance.sdk.component.rJU.Is.rJU r3 = Is((android.content.Context) r3)     // Catch:{ all -> 0x0044 }
            if (r3 == 0) goto L_0x0044
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0044 }
            r1.<init>()     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = Is()     // Catch:{ all -> 0x0044 }
            r1.append(r2)     // Catch:{ all -> 0x0044 }
            r1.append(r4)     // Catch:{ all -> 0x0044 }
            java.lang.String r4 = r1.toString()     // Catch:{ all -> 0x0044 }
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ all -> 0x0044 }
            r3.Is(r4, r5)     // Catch:{ all -> 0x0044 }
        L_0x0044:
            monitor-exit(r0)     // Catch:{ all -> 0x0022 }
            return
        L_0x0046:
            monitor-exit(r0)
            throw r3
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(android.content.Context, java.lang.String, android.content.ContentValues):void");
    }

    public static int Is(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (Is(str)) {
            try {
                if (!vDE.Eq()) {
                    int Is2 = eV.Is(context).Is().Is(str, str2, strArr);
                    return Is2;
                }
                rJU Is3 = Is(context);
                if (Is3 != null) {
                    int Is4 = Is3.Is(Uri.parse(Is() + str), str2, strArr);
                    return Is4;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static int Is(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (Is(str)) {
                try {
                    if (!vDE.Eq()) {
                        int Is2 = eV.Is(context).Is().Is(str, contentValues, str2, strArr);
                        return Is2;
                    }
                    rJU Is3 = Is(context);
                    if (Is3 != null) {
                        int Is4 = Is3.Is(Uri.parse(Is() + str), contentValues, str2, strArr);
                        return Is4;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return 0;
        return 0;
    }

    public static Map<String, List<String>> Is(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (Is(str)) {
            try {
                if (!vDE.Eq()) {
                    Map<String, List<String>> Is2 = Is(eV.Is(context).Is().Is(str, strArr, str2, strArr2, str3, str4, str5));
                    return Is2;
                }
                rJU Is3 = Is(context);
                if (Is3 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Is());
                    String str6 = str;
                    sb.append(str);
                    Map<String, List<String>> Is4 = Is3.Is(Uri.parse(sb.toString()), strArr, str2, strArr2, str5);
                    return Is4;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Map<String, List<String>> Is(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, new LinkedList());
                        }
                        ((List) hashMap.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            cursor.close();
        }
        return hashMap;
    }

    private static Object Is(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = vDE;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (Is.class) {
            try {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
