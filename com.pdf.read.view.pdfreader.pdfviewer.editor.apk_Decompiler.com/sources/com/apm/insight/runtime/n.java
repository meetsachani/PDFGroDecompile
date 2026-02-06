package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;

public final class n {
    private static File a;

    public static class a {
        public String a;

        /* renamed from: b  reason: collision with root package name */
        private String f3245b;
        private long c;

        public a(String str) {
            String[] split = str.split("\\s+");
            if (split.length == 3) {
                this.f3245b = split[0];
                this.a = split[1];
                try {
                    this.c = Long.parseLong(split[2]);
                } catch (Throwable th) {
                    c.a();
                    j.a(new RuntimeException("err ProcessTrack line:".concat(str), th), "NPTH_CATCH");
                }
            } else {
                c.a();
                j.a(new RuntimeException("err ProcessTrack line:".concat(str)), "NPTH_CATCH");
            }
        }
    }

    public static File a(long j) {
        String j2 = j.j(e.g());
        return new File(j2, "apminsight/ProcessTrack/" + ((j - (j % SignalManager.TWENTY_FOUR_HOURS_MILLIS)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS));
    }

    public static HashMap<String, a> a(long j, String str) {
        File file = new File(j.j(e.g()), "apminsight/ProcessTrack/" + ((j - (j % SignalManager.TWENTY_FOUR_HOURS_MILLIS)) / SignalManager.TWENTY_FOUR_HOURS_MILLIS));
        String[] list = file.list();
        HashMap<String, a> hashMap = new HashMap<>();
        if (list != null) {
            for (String str2 : list) {
                File file2 = new File(file, str2);
                long length = file2.length();
                try {
                    JSONArray a2 = f.a(file2, length > 1048576 ? length - 524288 : 0);
                    int length2 = a2.length() - 1;
                    while (true) {
                        if (length2 < 0) {
                            break;
                        }
                        String optString = a2.optString(length2);
                        if (!TextUtils.isEmpty(optString) && optString.startsWith(str)) {
                            hashMap.put(str2.replace('_', ':').replace(".txt", ""), new a(optString));
                            break;
                        }
                        length2--;
                    }
                } catch (IOException unused) {
                }
            }
        }
        return hashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0050 A[Catch:{ all -> 0x0077 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.lang.String r10, java.lang.String r11) {
        /*
            java.io.File r0 = a     // Catch:{ all -> 0x0077 }
            if (r0 != 0) goto L_0x004c
            com.apm.insight.e.g()     // Catch:{ all -> 0x0077 }
            java.lang.String r0 = com.apm.insight.l.a.b()     // Catch:{ all -> 0x0077 }
            if (r0 != 0) goto L_0x000f
            r0 = 0
            goto L_0x004e
        L_0x000f:
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0077 }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x0077 }
            android.content.Context r4 = com.apm.insight.e.g()     // Catch:{ all -> 0x0077 }
            java.lang.String r4 = com.apm.insight.l.j.j((android.content.Context) r4)     // Catch:{ all -> 0x0077 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0077 }
            java.lang.String r6 = "apminsight/ProcessTrack/"
            r5.<init>(r6)     // Catch:{ all -> 0x0077 }
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            long r8 = r1 % r6
            long r1 = r1 - r8
            long r1 = r1 / r6
            r5.append(r1)     // Catch:{ all -> 0x0077 }
            r1 = 47
            r5.append(r1)     // Catch:{ all -> 0x0077 }
            r1 = 58
            r2 = 95
            java.lang.String r0 = r0.replace(r1, r2)     // Catch:{ all -> 0x0077 }
            r5.append(r0)     // Catch:{ all -> 0x0077 }
            java.lang.String r0 = ".txt"
            r5.append(r0)     // Catch:{ all -> 0x0077 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x0077 }
            r3.<init>(r4, r0)     // Catch:{ all -> 0x0077 }
            a = r3     // Catch:{ all -> 0x0077 }
        L_0x004c:
            java.io.File r0 = a     // Catch:{ all -> 0x0077 }
        L_0x004e:
            if (r0 == 0) goto L_0x0077
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0077 }
            r1.<init>()     // Catch:{ all -> 0x0077 }
            r1.append(r10)     // Catch:{ all -> 0x0077 }
            r10 = 32
            r1.append(r10)     // Catch:{ all -> 0x0077 }
            r1.append(r11)     // Catch:{ all -> 0x0077 }
            r1.append(r10)     // Catch:{ all -> 0x0077 }
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0077 }
            r1.append(r10)     // Catch:{ all -> 0x0077 }
            r10 = 10
            r1.append(r10)     // Catch:{ all -> 0x0077 }
            java.lang.String r10 = r1.toString()     // Catch:{ all -> 0x0077 }
            r11 = 1
            com.apm.insight.l.f.a((java.io.File) r0, (java.lang.String) r10, (boolean) r11)     // Catch:{ all -> 0x0077 }
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.n.a(java.lang.String, java.lang.String):void");
    }
}
