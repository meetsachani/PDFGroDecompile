package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.jd  reason: case insensitive filesystem */
public final class C5878jd implements C5893kd {
    public final AdConfig.VastVideoConfig a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4520b;
    public final int c;
    public final int d;
    public final ArrayList e;
    public String f;
    public String g;
    public final ArrayList h;
    public final ArrayList i;
    public C5743ad j;
    public String k;
    public int l;

    public C5878jd(List list, AdConfig.VastVideoConfig vastVideoConfig) {
        C8255OooO0o0.OooOOO0(list, "trackers");
        C8255OooO0o0.OooOOO0(vastVideoConfig, "vastVideoConfig");
        this.a = vastVideoConfig;
        this.f4520b = 1048576;
        this.c = 8192;
        this.d = 60;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        arrayList.addAll(list);
        this.e = new ArrayList();
        this.i = new ArrayList();
        this.l = 0;
    }

    public static boolean a(double d2, double d3, double d4) {
        return d4 > d2 && d4 <= d3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: com.inmobi.media.bd} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: com.inmobi.media.bd} */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0184, code lost:
        if (r3 != null) goto L_0x01da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01d8, code lost:
        if (r3 != null) goto L_0x01da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01da, code lost:
        r1.f = r3.a;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b() {
        /*
            r20 = this;
            r1 = r20
            java.lang.String r0 = r1.f
            if (r0 == 0) goto L_0x0007
            return r0
        L_0x0007:
            com.inmobi.media.k1 r2 = com.inmobi.media.Db.a()
            r2.getClass()
            r8 = 0
            r9 = 47
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "created_ts DESC "
            java.util.ArrayList r0 = com.inmobi.media.R1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0024:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0036
            java.lang.Object r3 = r0.next()
            com.inmobi.media.j r3 = (com.inmobi.media.C5864j) r3
            if (r3 == 0) goto L_0x0024
            r2.add(r3)
            goto L_0x0024
        L_0x0036:
            java.util.ArrayList r0 = new java.util.ArrayList
            r3 = 10
            int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r2, r3)
            r0.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L_0x0045:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0057
            java.lang.Object r3 = r2.next()
            com.inmobi.media.j r3 = (com.inmobi.media.C5864j) r3
            java.lang.String r3 = r3.f4515b
            r0.add(r3)
            goto L_0x0045
        L_0x0057:
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto L_0x005f
            goto L_0x007a
        L_0x005f:
            java.util.ArrayList r2 = r1.e
            java.util.Iterator r2 = r2.iterator()
        L_0x0065:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x007a
            java.lang.Object r4 = r2.next()
            com.inmobi.media.bd r4 = (com.inmobi.media.C5758bd) r4
            java.lang.String r5 = r4.a
            boolean r5 = r0.contains(r5)
            if (r5 == 0) goto L_0x0065
            goto L_0x007b
        L_0x007a:
            r4 = r3
        L_0x007b:
            if (r4 == 0) goto L_0x0082
            java.lang.String r0 = r4.a
            r1.f = r0
            return r0
        L_0x0082:
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r0 = r1.a
            long r5 = r0.getOptimalVastVideoSize()
            double r5 = (double) r5
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r5 = r5 * r7
            int r0 = r1.f4520b
            double r7 = (double) r0
            double r5 = r5 / r7
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r0 = r1.a
            long r7 = r0.getVastMaxAssetSize()
            double r7 = (double) r7
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r7 * r15
            int r0 = r1.f4520b
            double r9 = (double) r0
            double r7 = r7 / r9
            java.util.ArrayList r0 = r1.e
            java.util.Iterator r2 = r0.iterator()
        L_0x00a4:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L_0x0101
            java.lang.Object r0 = r2.next()
            r13 = r0
            com.inmobi.media.bd r13 = (com.inmobi.media.C5758bd) r13
            int r0 = r20.a()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x00b6 }
            goto L_0x00c5
        L_0x00b6:
            r0 = move-exception
            r9 = r0
            com.inmobi.media.w5 r0 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r0 = new com.inmobi.media.d2
            r0.<init>(r9)
            com.inmobi.media.g6 r9 = com.inmobi.media.C6058w5.d
            r9.a((com.inmobi.media.C5777d2) r0)
            r0 = 0
        L_0x00c5:
            int r9 = r13.f4467b
            double r9 = (double) r9
            double r9 = r9 * r15
            double r11 = (double) r0
            double r9 = r9 * r11
            int r0 = r1.c
            double r11 = (double) r0
            double r11 = r9 / r11
            r13.c = r11
            r9 = 0
            r17 = r11
            r11 = r5
            r19 = r13
            r13 = r17
            boolean r0 = a(r9, r11, r13)
            if (r0 == 0) goto L_0x00ec
            if (r4 == 0) goto L_0x00e9
            double r9 = r4.c
            int r0 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a4
        L_0x00e9:
            r4 = r19
            goto L_0x00a4
        L_0x00ec:
            r9 = r5
            r11 = r7
            r13 = r17
            boolean r0 = a(r9, r11, r13)
            if (r0 == 0) goto L_0x00a4
            if (r3 == 0) goto L_0x00fe
            double r9 = r3.c
            int r0 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a4
        L_0x00fe:
            r3 = r19
            goto L_0x00a4
        L_0x0101:
            if (r4 == 0) goto L_0x0108
            java.lang.String r0 = r4.a
            r1.f = r0
            goto L_0x010e
        L_0x0108:
            if (r3 == 0) goto L_0x010e
            java.lang.String r0 = r3.a
            r1.f = r0
        L_0x010e:
            java.lang.String r0 = r1.f
            if (r0 == 0) goto L_0x0118
            int r0 = r0.length()
            if (r0 != 0) goto L_0x01de
        L_0x0118:
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r0 = r1.a
            com.inmobi.commons.core.configs.AdConfig$BitRateConfig r0 = r0.getBitRate()
            boolean r2 = r0.isBitRateMandatory()
            if (r2 != 0) goto L_0x022d
            java.util.ArrayList r2 = r1.e
            int r2 = r2.size()
            if (r2 != 0) goto L_0x012e
            goto L_0x022d
        L_0x012e:
            java.util.concurrent.CountDownLatch r2 = new java.util.concurrent.CountDownLatch
            java.util.ArrayList r9 = r1.e
            int r9 = r9.size()
            r2.<init>(r9)
            r1.a(r0, r2)     // Catch:{ Exception -> 0x0189 }
            int r0 = r0.getHeaderTimeout()     // Catch:{ Exception -> 0x0189 }
            long r9 = (long) r0     // Catch:{ Exception -> 0x0189 }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x0189 }
            r2.await(r9, r0)     // Catch:{ Exception -> 0x0189 }
            java.util.ArrayList r0 = r1.e
            java.util.Iterator r0 = r0.iterator()
        L_0x014c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0181
            java.lang.Object r2 = r0.next()
            com.inmobi.media.bd r2 = (com.inmobi.media.C5758bd) r2
            double r13 = r2.c
            r9 = 0
            r11 = r5
            r15 = r13
            boolean r9 = a(r9, r11, r13)
            if (r9 == 0) goto L_0x016e
            if (r4 == 0) goto L_0x016c
            double r9 = r4.c
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x014c
        L_0x016c:
            r4 = r2
            goto L_0x014c
        L_0x016e:
            r9 = r5
            r11 = r7
            r13 = r15
            boolean r9 = a(r9, r11, r13)
            if (r9 == 0) goto L_0x014c
            if (r3 == 0) goto L_0x017f
            double r9 = r3.c
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x014c
        L_0x017f:
            r3 = r2
            goto L_0x014c
        L_0x0181:
            if (r4 == 0) goto L_0x0184
            goto L_0x01d3
        L_0x0184:
            if (r3 == 0) goto L_0x01de
            goto L_0x01da
        L_0x0187:
            r0 = move-exception
            goto L_0x01e1
        L_0x0189:
            r0 = move-exception
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a     // Catch:{ all -> 0x0187 }
            com.inmobi.media.d2 r2 = new com.inmobi.media.d2     // Catch:{ all -> 0x0187 }
            r2.<init>(r0)     // Catch:{ all -> 0x0187 }
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d     // Catch:{ all -> 0x0187 }
            r0.a((com.inmobi.media.C5777d2) r2)     // Catch:{ all -> 0x0187 }
            java.util.ArrayList r0 = r1.e
            java.util.Iterator r0 = r0.iterator()
        L_0x019c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x01d1
            java.lang.Object r2 = r0.next()
            com.inmobi.media.bd r2 = (com.inmobi.media.C5758bd) r2
            double r13 = r2.c
            r9 = 0
            r11 = r5
            r15 = r13
            boolean r9 = a(r9, r11, r13)
            if (r9 == 0) goto L_0x01be
            if (r4 == 0) goto L_0x01bc
            double r9 = r4.c
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x019c
        L_0x01bc:
            r4 = r2
            goto L_0x019c
        L_0x01be:
            r9 = r5
            r11 = r7
            r13 = r15
            boolean r9 = a(r9, r11, r13)
            if (r9 == 0) goto L_0x019c
            if (r3 == 0) goto L_0x01cf
            double r9 = r3.c
            int r9 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x019c
        L_0x01cf:
            r3 = r2
            goto L_0x019c
        L_0x01d1:
            if (r4 == 0) goto L_0x01d8
        L_0x01d3:
            java.lang.String r0 = r4.a
            r1.f = r0
            goto L_0x01de
        L_0x01d8:
            if (r3 == 0) goto L_0x01de
        L_0x01da:
            java.lang.String r0 = r3.a
            r1.f = r0
        L_0x01de:
            java.lang.String r0 = r1.f
            return r0
        L_0x01e1:
            java.util.ArrayList r2 = r1.e
            java.util.Iterator r2 = r2.iterator()
        L_0x01e7:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L_0x021f
            java.lang.Object r9 = r2.next()
            r15 = r9
            com.inmobi.media.bd r15 = (com.inmobi.media.C5758bd) r15
            double r13 = r15.c
            r9 = 0
            r11 = r5
            r16 = r13
            boolean r9 = a(r9, r11, r13)
            if (r9 == 0) goto L_0x020b
            if (r4 == 0) goto L_0x0209
            double r9 = r4.c
            int r9 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            if (r9 <= 0) goto L_0x01e7
        L_0x0209:
            r4 = r15
            goto L_0x01e7
        L_0x020b:
            r9 = r5
            r11 = r7
            r13 = r16
            boolean r9 = a(r9, r11, r13)
            if (r9 == 0) goto L_0x01e7
            if (r3 == 0) goto L_0x021d
            double r9 = r3.c
            int r9 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x01e7
        L_0x021d:
            r3 = r15
            goto L_0x01e7
        L_0x021f:
            if (r4 != 0) goto L_0x0228
            if (r3 == 0) goto L_0x022c
            java.lang.String r2 = r3.a
            r1.f = r2
            goto L_0x022c
        L_0x0228:
            java.lang.String r2 = r4.a
            r1.f = r2
        L_0x022c:
            throw r0
        L_0x022d:
            java.lang.String r0 = r1.f
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5878jd.b():java.lang.String");
    }

    public final int a() {
        List<String> split;
        String[] strArr;
        String str = this.g;
        if (!(str == null || (split = new Regex(":").split(str, 0)) == null || (strArr = (String[]) split.toArray(new String[0])) == null || strArr.length <= 2)) {
            try {
                return (Integer.parseInt(strArr[1]) * this.d) + ((int) Float.parseFloat(strArr[2]));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public final void a(AdConfig.BitRateConfig bitRateConfig, CountDownLatch countDownLatch) {
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            new C5788dd((C5758bd) it2.next(), bitRateConfig.getHeaderTimeout(), countDownLatch).a();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C5878jd(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2, AdConfig.VastVideoConfig vastVideoConfig) {
        this(arrayList, vastVideoConfig);
        C8255OooO0o0.OooOOO0(arrayList, "trackers");
        C8255OooO0o0.OooOOO0(arrayList2, "companionAds");
        C8255OooO0o0.OooOOO0(vastVideoConfig, "vastVideoConfig");
        if (!arrayList2.isEmpty()) {
            this.i = new ArrayList(arrayList2);
        }
        if (str != null) {
            this.e.add(new C5758bd(str, 1000));
        }
        this.f = str;
        this.g = str2;
        this.k = str3;
    }
}
