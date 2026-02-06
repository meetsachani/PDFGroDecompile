package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.c3  reason: case insensitive filesystem */
public final class C5763c3 {
    public static final C5763c3 a;

    /* renamed from: b  reason: collision with root package name */
    public static LinkedList f4470b;
    public static LinkedList c;
    public static SignalsConfig d;
    public static AdConfig e;
    public static byte[] f;
    public static String g;

    static {
        Collection collection;
        AdConfig.ContextualDataConfig contextualData;
        C5763c3 c3Var = new C5763c3();
        a = c3Var;
        LinkedList linkedList = new LinkedList();
        f4470b = linkedList;
        Object clone = linkedList.clone();
        C8255OooO0o0.OooOO0O(clone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        c = (LinkedList) clone;
        C5748b3 b3Var = new C5748b3();
        C5733a3 a3Var = new C5733a3();
        LinkedHashMap linkedHashMap = K2.a;
        Config a2 = I2.a("signals", Kb.b(), b3Var);
        String str = null;
        d = a2 instanceof SignalsConfig ? (SignalsConfig) a2 : null;
        Config a3 = I2.a(b.JSON_KEY_ADS, Kb.b(), a3Var);
        e = a3 instanceof AdConfig ? (AdConfig) a3 : null;
        SignalsConfig signalsConfig = d;
        if (signalsConfig != null) {
            str = signalsConfig.getAK();
        }
        f = C5734a4.a(str);
        AdConfig adConfig = e;
        if (adConfig == null || (contextualData = adConfig.getContextualData()) == null || (collection = contextualData.getSkipFields()) == null) {
            collection = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C5778d3.j);
        arrayList.removeAll(collection);
        g = OooOO0.o0000O0O(arrayList, ",", (String) null, (String) null, (Function1) null, 62);
        c3Var.b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r2 = r2.getContextualData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a() {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            com.inmobi.commons.core.configs.AdConfig r2 = e
            r3 = 0
            if (r2 == 0) goto L_0x0014
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r2 = r2.getContextualData()
            if (r2 == 0) goto L_0x0014
            int r2 = r2.getExpiryTime()
            goto L_0x0015
        L_0x0014:
            r2 = r3
        L_0x0015:
            long r4 = (long) r2
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r6
            long r0 = r0 - r4
            com.inmobi.commons.core.configs.AdConfig r2 = e
            if (r2 == 0) goto L_0x0029
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r2 = r2.getContextualData()
            if (r2 == 0) goto L_0x0029
            int r2 = r2.getMaxAdRecords()
            goto L_0x002a
        L_0x0029:
            r2 = r3
        L_0x002a:
            a(r0, r2)
            java.util.LinkedList r2 = f4470b
            java.lang.Object r2 = r2.clone()
            java.lang.String r4 = "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r4)
            java.util.LinkedList r2 = (java.util.LinkedList) r2
            c = r2
            com.inmobi.commons.core.configs.AdConfig r2 = e
            if (r2 == 0) goto L_0x004a
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r2 = r2.getContextualData()
            if (r2 == 0) goto L_0x004a
            int r3 = r2.getMaxAdRecords()
        L_0x004a:
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.Db.d
            java.lang.Object r2 = r2.getValue()
            com.inmobi.media.Y2 r2 = (com.inmobi.media.Y2) r2
            r2.getClass()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > "
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = " ORDER BY timestamp DESC LIMIT "
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ") foo);"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r1 = 0
            r2.a(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5763c3.a():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        r3 = r3.getContextualData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c() {
        /*
            java.lang.String r0 = g
            int r0 = r0.length()
            if (r0 != 0) goto L_0x000b
            java.lang.String r0 = ""
            return r0
        L_0x000b:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            long r1 = java.lang.System.currentTimeMillis()
            com.inmobi.commons.core.configs.AdConfig r3 = e
            if (r3 == 0) goto L_0x0023
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r3 = r3.getContextualData()
            if (r3 == 0) goto L_0x0023
            int r3 = r3.getExpiryTime()
            goto L_0x0024
        L_0x0023:
            r3 = 0
        L_0x0024:
            long r3 = (long) r3
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            long r1 = r1 - r3
            java.util.LinkedList r3 = c
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L_0x0034:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r3.next()
            r6 = r5
            com.inmobi.media.Z3 r6 = (com.inmobi.media.Z3) r6
            long r6 = r6.f4451b
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 < 0) goto L_0x0034
            r4.add(r5)
            goto L_0x0034
        L_0x004b:
            java.util.Iterator r1 = r4.iterator()
        L_0x004f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0069
            java.lang.Object r2 = r1.next()
            com.inmobi.media.Z3 r2 = (com.inmobi.media.Z3) r2
            java.lang.String r2 = r2.a
            java.lang.CharSequence r2 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r2)
            java.lang.String r2 = r2.toString()
            r0.put(r2)
            goto L_0x004f
        L_0x0069:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5763c3.c():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        r0 = r0.getContextualData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d() {
        /*
            android.content.Context r0 = com.inmobi.media.Kb.d()
            r1 = 1
            if (r0 == 0) goto L_0x0018
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b
            java.lang.String r2 = "c_data_store"
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r2)
            java.lang.String r2 = "isEnabled"
            android.content.SharedPreferences r0 = r0.a
            boolean r0 = r0.getBoolean(r2, r1)
            goto L_0x0019
        L_0x0018:
            r0 = r1
        L_0x0019:
            r2 = 0
            if (r0 != 0) goto L_0x001d
            return r2
        L_0x001d:
            com.inmobi.commons.core.configs.AdConfig r0 = e
            if (r0 == 0) goto L_0x002c
            com.inmobi.commons.core.configs.AdConfig$ContextualDataConfig r0 = r0.getContextualData()
            if (r0 == 0) goto L_0x002c
            int r0 = r0.getMaxAdRecords()
            goto L_0x002d
        L_0x002c:
            r0 = r1
        L_0x002d:
            if (r0 <= 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r1 = r2
        L_0x0031:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5763c3.d():boolean");
    }

    public final void b() {
        Context d2 = Kb.d();
        if (d2 != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6 a2 = C5781d6.a(d2, "c_data_store");
            Context d3 = Kb.d();
            int i = 1;
            if (d3 != null) {
                i = C5781d6.a(d3, "c_data_store").a.getInt("akv", 1);
            }
            SignalsConfig signalsConfig = d;
            if (signalsConfig == null || signalsConfig.getAKV() != i) {
                SignalsConfig signalsConfig2 = d;
                C5796e6.a(a2, "akv", signalsConfig2 != null ? signalsConfig2.getAKV() : i, false, 4, (Object) null);
                e();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:1|2|3|4|6|7|8) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0015 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r2 = this;
            monitor-enter(r2)
            oOOO0O0O.oO0oO00o.SJowARcXwM r0 = com.inmobi.media.Db.d     // Catch:{ all -> 0x0013 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0013 }
            com.inmobi.media.Y2 r0 = (com.inmobi.media.Y2) r0     // Catch:{ all -> 0x0013 }
            r0.getClass()     // Catch:{ all -> 0x0013 }
            java.lang.String r0 = r0.a     // Catch:{ Exception -> 0x0015 }
            r1 = 0
            com.inmobi.media.C6042v3.a(r0, r1, r1)     // Catch:{ Exception -> 0x0015 }
            goto L_0x0015
        L_0x0013:
            r0 = move-exception
            goto L_0x002d
        L_0x0015:
            java.util.LinkedList r0 = new java.util.LinkedList     // Catch:{ all -> 0x0013 }
            r0.<init>()     // Catch:{ all -> 0x0013 }
            f4470b = r0     // Catch:{ all -> 0x0013 }
            java.lang.Object r0 = r0.clone()     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r1)     // Catch:{ all -> 0x0013 }
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch:{ all -> 0x0013 }
            c = r0     // Catch:{ all -> 0x0013 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0013 }
            monitor-exit(r2)
            return
        L_0x002d:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5763c3.e():void");
    }

    public static void a(long j, int i) {
        for (int size = f4470b.size(); size > i; size--) {
            f4470b.remove();
        }
        Iterator it2 = f4470b.iterator();
        C8255OooO0o0.OooOO0o(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            C8255OooO0o0.OooOO0o(next, "next(...)");
            if (((Z3) next).f4451b < j) {
                it2.remove();
            } else {
                return;
            }
        }
    }
}
