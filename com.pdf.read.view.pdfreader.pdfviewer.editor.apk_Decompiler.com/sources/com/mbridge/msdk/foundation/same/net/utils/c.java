package com.mbridge.msdk.foundation.same.net.utils;

import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class c {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private int f5583b;
    private ConcurrentHashMap<String, b> c;
    private ArrayList<Integer> d;

    public static class b {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public String f5584b;
        public long c;

        public b(long j, int i, String str) {
            this.c = j;
            this.a = i;
            this.f5584b = str;
        }
    }

    /* renamed from: com.mbridge.msdk.foundation.same.net.utils.c$c  reason: collision with other inner class name */
    public static class C0177c {
        /* access modifiers changed from: private */
        public static final c a = new c();
    }

    private List<Integer> a() {
        return Arrays.asList(new Integer[]{-1, -10, -1201, -1202, -1203, -1205, -1206, -1208, -1301, -1302, -1305, -1306, -1307, -1915, 10602, 10603, 10604, 10609, 10610, 10616});
    }

    public static c b() {
        return C0177c.a;
    }

    private c() {
        this.a = "IDErrorUtil";
        this.c = new ConcurrentHashMap<>();
        this.d = new ArrayList<>();
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        DxDJysLV5r = DxDJysLV5r == null ? h.b().a() : DxDJysLV5r;
        this.f5583b = DxDJysLV5r.t() * 1000;
        if (DxDJysLV5r.x() == null || DxDJysLV5r.x().size() <= 0) {
            o0.b("IDErrorUtil", "Setting ercd is EMPTY and use default code list.");
            this.d.addAll(a());
            return;
        }
        o0.b("IDErrorUtil", "Setting ercd not EMPTY will use setting.");
        this.d.addAll(DxDJysLV5r.x());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(java.lang.String r4, int r5, java.lang.String r6, long r7) {
        /*
            r3 = this;
            java.lang.String r0 = "addErrorInfo : "
            monitor-enter(r3)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r1 = r3.c     // Catch:{ all -> 0x0045 }
            boolean r1 = r1.containsKey(r4)     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x000d
            monitor-exit(r3)
            return
        L_0x000d:
            boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x0015
            monitor-exit(r3)
            return
        L_0x0015:
            java.util.ArrayList<java.lang.Integer> r1 = r3.d     // Catch:{ all -> 0x0045 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0045 }
            boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x0047
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0045 }
            r1.<init>(r0)     // Catch:{ all -> 0x0045 }
            r1.append(r4)     // Catch:{ all -> 0x0045 }
            java.lang.String r0 = " "
            r1.append(r0)     // Catch:{ all -> 0x0045 }
            r1.append(r6)     // Catch:{ all -> 0x0045 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0045 }
            java.lang.String r1 = "IDErrorUtil"
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)     // Catch:{ all -> 0x0045 }
            com.mbridge.msdk.foundation.same.net.utils.c$b r0 = new com.mbridge.msdk.foundation.same.net.utils.c$b     // Catch:{ all -> 0x0045 }
            r0.<init>(r7, r5, r6)     // Catch:{ all -> 0x0045 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r5 = r3.c     // Catch:{ all -> 0x0045 }
            r5.put(r4, r0)     // Catch:{ all -> 0x0045 }
            goto L_0x0047
        L_0x0045:
            r4 = move-exception
            goto L_0x0049
        L_0x0047:
            monitor-exit(r3)
            return
        L_0x0049:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.utils.c.a(java.lang.String, int, java.lang.String, long):void");
    }

    public e a(com.mbridge.msdk.foundation.same.net.wrapper.e eVar) {
        String str = eVar.a().get("app_id");
        String str2 = eVar.a().get("placement_id");
        String str3 = TextUtils.isEmpty(str2) ? "" : str2;
        String str4 = eVar.a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (TextUtils.isEmpty(str4)) {
            str4 = eVar.a().get("unit_ids");
            if (!TextUtils.isEmpty(str4)) {
                str4 = str4.replace(d9.i.d, "").replace(d9.i.e, "");
            }
        }
        String str5 = str4;
        String str6 = eVar.a().get("ad_type");
        if (TextUtils.isEmpty(str6)) {
            str6 = "0";
        }
        return a(str, str5, str3, eVar.a().get("token"), str6);
    }

    private e a(String str, String str2, String str3, String str4, String str5) {
        int parseInt;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_");
        sb.append(str3);
        sb.append("_");
        sb.append(str2);
        String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, "_", str5);
        b a2 = a(OooO0oO);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.mbridge.msdk.tracker.network.g("data_res_type", "1"));
        if (a2 != null && !TextUtils.isEmpty(a2.f5584b)) {
            try {
                if (a2.a != -1) {
                    return e.a(new JSONObject(a2.f5584b), new com.mbridge.msdk.foundation.same.net.toolbox.a(200, a2.f5584b.getBytes(), arrayList));
                }
                if (!TextUtils.isEmpty(str4)) {
                    return null;
                }
                if (!(str5 == null || TextUtils.isEmpty(str5) || (parseInt = Integer.parseInt(str5)) == 287 || parseInt == 94)) {
                    if (System.currentTimeMillis() < ((long) (h.b().c(str, str2).u() * 1000)) + a2.c) {
                        return e.a(new JSONObject(a2.f5584b), new com.mbridge.msdk.foundation.same.net.toolbox.a(200, a2.f5584b.getBytes(), arrayList));
                    }
                    this.c.remove(OooO0oO);
                    return null;
                }
            } catch (Exception e) {
                o0.b("IDErrorUtil", e.getMessage());
            }
        }
        o0.b("IDErrorUtil", "getErrorInfo RETURN NULL");
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0089, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a0, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized com.mbridge.msdk.foundation.same.net.utils.c.b a(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "getErrorInfo : "
            java.lang.String r1 = "getErrorInfo : "
            monitor-enter(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r2.<init>(r1)     // Catch:{ all -> 0x0086 }
            r2.append(r8)     // Catch:{ all -> 0x0086 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0086 }
            java.lang.String r2 = "IDErrorUtil"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r1)     // Catch:{ all -> 0x0086 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r1 = r7.c     // Catch:{ all -> 0x0086 }
            boolean r1 = r1.containsKey(r8)     // Catch:{ all -> 0x0086 }
            r2 = 0
            if (r1 == 0) goto L_0x009f
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r1 = r7.c     // Catch:{ all -> 0x0086 }
            java.lang.Object r1 = r1.get(r8)     // Catch:{ all -> 0x0086 }
            com.mbridge.msdk.foundation.same.net.utils.c$b r1 = (com.mbridge.msdk.foundation.same.net.utils.c.b) r1     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x009f
            int r3 = r1.a     // Catch:{ all -> 0x0086 }
            r4 = -1
            if (r3 != r4) goto L_0x0030
            monitor-exit(r7)
            return r1
        L_0x0030:
            long r3 = r1.c     // Catch:{ all -> 0x0086 }
            int r5 = r7.f5583b     // Catch:{ all -> 0x0086 }
            long r5 = (long) r5     // Catch:{ all -> 0x0086 }
            long r3 = r3 + r5
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0086 }
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x008a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r0 = r7.c     // Catch:{ all -> 0x0086 }
            r0.remove(r8)     // Catch:{ all -> 0x0086 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r8 = r7.c     // Catch:{ all -> 0x0086 }
            int r8 = r8.size()     // Catch:{ all -> 0x0086 }
            if (r8 <= 0) goto L_0x0088
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r8 = r7.c     // Catch:{ all -> 0x0086 }
            java.util.Set r8 = r8.entrySet()     // Catch:{ all -> 0x0086 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0086 }
        L_0x0055:
            boolean r0 = r8.hasNext()     // Catch:{ all -> 0x0086 }
            if (r0 == 0) goto L_0x0088
            java.lang.String r0 = "IDErrorUtil"
            java.lang.String r1 = "getErrorInfo : delete timeout entry"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1)     // Catch:{ all -> 0x0086 }
            java.lang.Object r0 = r8.next()     // Catch:{ all -> 0x0086 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0086 }
            java.lang.Object r1 = r0.getValue()     // Catch:{ all -> 0x0086 }
            com.mbridge.msdk.foundation.same.net.utils.c$b r1 = (com.mbridge.msdk.foundation.same.net.utils.c.b) r1     // Catch:{ all -> 0x0086 }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0086 }
            long r5 = r1.c     // Catch:{ all -> 0x0086 }
            long r3 = r3 - r5
            int r1 = r7.f5583b     // Catch:{ all -> 0x0086 }
            long r5 = (long) r1     // Catch:{ all -> 0x0086 }
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x0055
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.foundation.same.net.utils.c$b> r1 = r7.c     // Catch:{ all -> 0x0086 }
            java.lang.Object r0 = r0.getKey()     // Catch:{ all -> 0x0086 }
            r1.remove(r0)     // Catch:{ all -> 0x0086 }
            goto L_0x0055
        L_0x0086:
            r8 = move-exception
            goto L_0x00a1
        L_0x0088:
            monitor-exit(r7)
            return r2
        L_0x008a:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0086 }
            r8.<init>(r0)     // Catch:{ all -> 0x0086 }
            java.lang.String r0 = r1.f5584b     // Catch:{ all -> 0x0086 }
            r8.append(r0)     // Catch:{ all -> 0x0086 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0086 }
            java.lang.String r0 = "IDErrorUtil"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r8)     // Catch:{ all -> 0x0086 }
            monitor-exit(r7)
            return r1
        L_0x009f:
            monitor-exit(r7)
            return r2
        L_0x00a1:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.utils.c.a(java.lang.String):com.mbridge.msdk.foundation.same.net.utils.c$b");
    }
}
