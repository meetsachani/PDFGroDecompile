package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.videocommon.listener.a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class b {
    private static volatile b f;
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, l> f6242b = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, a>>> c;
    private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> d;
    private ConcurrentHashMap<String, CopyOnWriteArrayList<a>> e;

    private b() {
    }

    public static b getInstance() {
        if (f == null) {
            synchronized (b.class) {
                try {
                    if (f == null) {
                        f = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public a a(String str, String str2) {
        l c2 = c(str);
        if (c2 != null) {
            return c2.a(str2);
        }
        return null;
    }

    public CopyOnWriteArrayList<CampaignEx> b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap = this.d;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.d.get(str);
    }

    public l c(String str) {
        ConcurrentHashMap<String, l> concurrentHashMap = this.f6242b;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f6242b.get(str);
    }

    public l createUnitCache(Context context, String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, int i, a aVar) {
        l lVar;
        if (TextUtils.isEmpty(str) || copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return null;
        }
        if (this.f6242b.containsKey(str)) {
            lVar = this.f6242b.get(str);
            if (lVar == null) {
                lVar = new l(context, (List<CampaignEx>) copyOnWriteArrayList, str, i);
                this.f6242b.put(str, lVar);
            }
            if (i == 94 || i == 287) {
                lVar.a(copyOnWriteArrayList.get(0).getRequestId() + "_" + copyOnWriteArrayList.get(0).getSecondRequestIndex(), aVar);
            } else {
                lVar.a(aVar);
            }
            lVar.b((List<CampaignEx>) copyOnWriteArrayList);
        } else {
            lVar = new l(context, (List<CampaignEx>) copyOnWriteArrayList, str, i);
            if (i == 94 || i == 287) {
                lVar.a(copyOnWriteArrayList.get(0).getRequestId() + "_" + copyOnWriteArrayList.get(0).getSecondRequestIndex(), aVar);
            } else {
                lVar.a(aVar);
            }
            this.f6242b.put(str, lVar);
        }
        return lVar;
    }

    public void load(String str) {
        l c2 = c(str);
        if (c2 != null) {
            c2.d();
        }
    }

    public CopyOnWriteArrayList<a> a(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<a>> concurrentHashMap = this.e;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.e.get(str);
    }

    public boolean b(int i, String str, boolean z) {
        try {
            l c2 = c(str);
            if (c2 == null || c2.b(i, z) == null) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            e2.printStackTrace();
            return false;
        }
    }

    public void c(String str, String str2) {
        l c2 = c(str);
        if (c2 != null) {
            try {
                c2.b(str2);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("DownLoadManager", e2.getMessage());
                }
            }
        }
    }

    public a a(int i, String str, boolean z) {
        l c2 = c(str);
        if (c2 != null) {
            return c2.a(i, z);
        }
        return null;
    }

    public boolean a(int i, String str, boolean z, int i2, boolean z2, int i3, List<CampaignEx> list) {
        return a(i, str, z, i2, z2, i3, list, false, (e) null);
    }

    public void b(boolean z) {
        this.a = z;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f6242b;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, l> value : concurrentHashMap.entrySet()) {
                l lVar = (l) value.getValue();
                if (lVar != null) {
                    lVar.e();
                }
            }
        }
    }

    public boolean a(int i, String str, List<CampaignEx> list) {
        l c2 = c(str);
        if (c2 == null) {
            c2 = createUnitCache(c.m().d(), str, (CopyOnWriteArrayList<CampaignEx>) (CopyOnWriteArrayList) list, i, (a) null);
        }
        if (c2 != null) {
            return c2.a(list, str);
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0131, code lost:
        if (r5.size() >= r18) goto L_0x00ce;
     */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0219  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(int r15, java.lang.String r16, boolean r17, int r18, boolean r19, int r20, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r21, boolean r22, com.mbridge.msdk.foundation.same.report.metrics.e r23) {
        /*
            r14 = this;
            r1 = r14
            r0 = r16
            r9 = r21
            r10 = 0
            if (r9 == 0) goto L_0x021c
            int r2 = r21.size()     // Catch:{ Exception -> 0x0067 }
            if (r2 != 0) goto L_0x0010
            goto L_0x021c
        L_0x0010:
            com.mbridge.msdk.videocommon.download.l r2 = r14.c(r0)     // Catch:{ Exception -> 0x0067 }
            if (r2 == 0) goto L_0x021c
            r3 = r16
            r4 = r15
            r5 = r17
            r6 = r21
            r7 = r22
            r8 = r23
            java.util.List r2 = r2.a(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0067 }
            if (r2 == 0) goto L_0x0193
            int r3 = r2.size()     // Catch:{ Exception -> 0x0067 }
            if (r3 != 0) goto L_0x002f
            goto L_0x0193
        L_0x002f:
            r3 = 1
            if (r19 == 0) goto L_0x0134
            int r4 = r21.size()     // Catch:{ Exception -> 0x0067 }
            if (r4 <= 0) goto L_0x006a
            java.lang.Object r4 = r9.get(r10)     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = (com.mbridge.msdk.foundation.entity.CampaignEx) r4     // Catch:{ Exception -> 0x0067 }
            if (r4 == 0) goto L_0x006a
            java.util.ArrayList r5 = r4.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x0067 }
            if (r5 == 0) goto L_0x006a
            java.util.ArrayList r5 = r4.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x0067 }
            int r5 = r5.size()     // Catch:{ Exception -> 0x0067 }
            if (r5 <= 0) goto L_0x006a
            java.util.ArrayList r4 = r4.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x0067 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x0067 }
            boolean r4 = r4.contains(r5)     // Catch:{ Exception -> 0x0067 }
            if (r4 == 0) goto L_0x006a
            java.lang.String r4 = "DownLoadManager"
            java.lang.String r5 = "Is not check video download status with TPL"
            com.mbridge.msdk.foundation.tools.o0.c(r4, r5)     // Catch:{ Exception -> 0x0067 }
            r4 = r3
            goto L_0x006b
        L_0x0067:
            r0 = move-exception
            goto L_0x0215
        L_0x006a:
            r4 = r10
        L_0x006b:
            if (r20 != 0) goto L_0x00d4
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x00c4 }
            r5.<init>()     // Catch:{ Exception -> 0x00c4 }
            java.util.Iterator r6 = r2.iterator()     // Catch:{ Exception -> 0x00c4 }
        L_0x0076:
            boolean r7 = r6.hasNext()     // Catch:{ Exception -> 0x00c4 }
            if (r7 == 0) goto L_0x00c8
            java.lang.Object r7 = r6.next()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.videocommon.download.a r7 = (com.mbridge.msdk.videocommon.download.a) r7     // Catch:{ Exception -> 0x00c4 }
            java.util.Iterator r8 = r21.iterator()     // Catch:{ Exception -> 0x00c4 }
        L_0x0086:
            boolean r10 = r8.hasNext()     // Catch:{ Exception -> 0x00c4 }
            if (r10 == 0) goto L_0x0076
            java.lang.Object r10 = r8.next()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r10 = (com.mbridge.msdk.foundation.entity.CampaignEx) r10     // Catch:{ Exception -> 0x00c4 }
            if (r7 == 0) goto L_0x0086
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = r7.c()     // Catch:{ Exception -> 0x00c4 }
            if (r11 == 0) goto L_0x0086
            if (r10 == 0) goto L_0x0086
            java.lang.String r11 = r10.getId()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = r7.c()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r12 = r12.getId()     // Catch:{ Exception -> 0x00c4 }
            boolean r11 = r11.equals(r12)     // Catch:{ Exception -> 0x00c4 }
            if (r11 == 0) goto L_0x0086
            java.lang.String r10 = r10.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = r7.c()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r11 = r11.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            boolean r10 = r10.equals(r11)     // Catch:{ Exception -> 0x00c4 }
            if (r10 == 0) goto L_0x0086
            r5.add(r7)     // Catch:{ Exception -> 0x00c4 }
            goto L_0x0086
        L_0x00c4:
            r0 = move-exception
            r10 = r4
            goto L_0x0215
        L_0x00c8:
            int r5 = r5.size()     // Catch:{ Exception -> 0x00c4 }
            if (r5 <= 0) goto L_0x00d1
        L_0x00ce:
            r10 = r3
            goto L_0x0193
        L_0x00d1:
            r10 = r4
            goto L_0x0193
        L_0x00d4:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x00c4 }
            r5.<init>()     // Catch:{ Exception -> 0x00c4 }
            java.util.Iterator r6 = r2.iterator()     // Catch:{ Exception -> 0x00c4 }
        L_0x00dd:
            boolean r7 = r6.hasNext()     // Catch:{ Exception -> 0x00c4 }
            if (r7 == 0) goto L_0x012b
            java.lang.Object r7 = r6.next()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.videocommon.download.a r7 = (com.mbridge.msdk.videocommon.download.a) r7     // Catch:{ Exception -> 0x00c4 }
            java.util.Iterator r8 = r21.iterator()     // Catch:{ Exception -> 0x00c4 }
        L_0x00ed:
            boolean r11 = r8.hasNext()     // Catch:{ Exception -> 0x00c4 }
            if (r11 == 0) goto L_0x00dd
            java.lang.Object r11 = r8.next()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = (com.mbridge.msdk.foundation.entity.CampaignEx) r11     // Catch:{ Exception -> 0x00c4 }
            if (r7 == 0) goto L_0x00ed
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = r7.c()     // Catch:{ Exception -> 0x00c4 }
            if (r12 == 0) goto L_0x00ed
            if (r11 == 0) goto L_0x00ed
            java.lang.String r12 = r11.getId()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r13 = r7.c()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r13 = r13.getId()     // Catch:{ Exception -> 0x00c4 }
            boolean r12 = r12.equals(r13)     // Catch:{ Exception -> 0x00c4 }
            if (r12 == 0) goto L_0x00ed
            java.lang.String r11 = r11.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = r7.c()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r12 = r12.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            boolean r11 = r11.equals(r12)     // Catch:{ Exception -> 0x00c4 }
            if (r11 == 0) goto L_0x00ed
            r5.add(r7)     // Catch:{ Exception -> 0x00c4 }
            goto L_0x00ed
        L_0x012b:
            int r4 = r5.size()     // Catch:{ Exception -> 0x00c4 }
            r5 = r18
            if (r4 < r5) goto L_0x0193
            goto L_0x00ce
        L_0x0134:
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x0067 }
            r4.<init>()     // Catch:{ Exception -> 0x0067 }
            java.util.Iterator r5 = r2.iterator()     // Catch:{ Exception -> 0x0067 }
        L_0x013d:
            boolean r6 = r5.hasNext()     // Catch:{ Exception -> 0x0067 }
            if (r6 == 0) goto L_0x018b
            java.lang.Object r6 = r5.next()     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.videocommon.download.a r6 = (com.mbridge.msdk.videocommon.download.a) r6     // Catch:{ Exception -> 0x0067 }
            java.util.Iterator r7 = r21.iterator()     // Catch:{ Exception -> 0x0067 }
        L_0x014d:
            boolean r8 = r7.hasNext()     // Catch:{ Exception -> 0x0067 }
            if (r8 == 0) goto L_0x013d
            java.lang.Object r8 = r7.next()     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.foundation.entity.CampaignEx r8 = (com.mbridge.msdk.foundation.entity.CampaignEx) r8     // Catch:{ Exception -> 0x0067 }
            if (r6 == 0) goto L_0x014d
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = r6.c()     // Catch:{ Exception -> 0x0067 }
            if (r11 == 0) goto L_0x014d
            if (r8 == 0) goto L_0x014d
            java.lang.String r11 = r8.getId()     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = r6.c()     // Catch:{ Exception -> 0x0067 }
            java.lang.String r12 = r12.getId()     // Catch:{ Exception -> 0x0067 }
            boolean r11 = r11.equals(r12)     // Catch:{ Exception -> 0x0067 }
            if (r11 == 0) goto L_0x014d
            java.lang.String r8 = r8.getRequestId()     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = r6.c()     // Catch:{ Exception -> 0x0067 }
            java.lang.String r11 = r11.getRequestId()     // Catch:{ Exception -> 0x0067 }
            boolean r8 = r8.equals(r11)     // Catch:{ Exception -> 0x0067 }
            if (r8 == 0) goto L_0x014d
            r4.add(r6)     // Catch:{ Exception -> 0x0067 }
            goto L_0x014d
        L_0x018b:
            int r4 = r4.size()     // Catch:{ Exception -> 0x0067 }
            if (r4 <= 0) goto L_0x0193
            goto L_0x00ce
        L_0x0193:
            if (r10 == 0) goto L_0x021c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>>> r3 = r1.c     // Catch:{ Exception -> 0x0067 }
            if (r3 != 0) goto L_0x01a0
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap     // Catch:{ Exception -> 0x0067 }
            r3.<init>()     // Catch:{ Exception -> 0x0067 }
            r1.c = r3     // Catch:{ Exception -> 0x0067 }
        L_0x01a0:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.videocommon.download.a>> r3 = r1.e     // Catch:{ Exception -> 0x0067 }
            if (r3 != 0) goto L_0x01ab
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap     // Catch:{ Exception -> 0x0067 }
            r3.<init>()     // Catch:{ Exception -> 0x0067 }
            r1.e = r3     // Catch:{ Exception -> 0x0067 }
        L_0x01ab:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r3 = r1.d     // Catch:{ Exception -> 0x0067 }
            if (r3 != 0) goto L_0x01b6
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap     // Catch:{ Exception -> 0x0067 }
            r3.<init>()     // Catch:{ Exception -> 0x0067 }
            r1.d = r3     // Catch:{ Exception -> 0x0067 }
        L_0x01b6:
            if (r2 == 0) goto L_0x021c
            int r3 = r2.size()     // Catch:{ Exception -> 0x0067 }
            if (r3 <= 0) goto L_0x021c
            java.util.concurrent.CopyOnWriteArrayList r3 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ Exception -> 0x0067 }
            r3.<init>()     // Catch:{ Exception -> 0x0067 }
            java.util.concurrent.CopyOnWriteArrayList r4 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ Exception -> 0x0067 }
            r4.<init>()     // Catch:{ Exception -> 0x0067 }
            java.util.concurrent.CopyOnWriteArrayList r5 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ Exception -> 0x0067 }
            r5.<init>()     // Catch:{ Exception -> 0x0067 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0067 }
        L_0x01d1:
            boolean r6 = r2.hasNext()     // Catch:{ Exception -> 0x0067 }
            if (r6 == 0) goto L_0x0211
            java.lang.Object r6 = r2.next()     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.videocommon.download.a r6 = (com.mbridge.msdk.videocommon.download.a) r6     // Catch:{ Exception -> 0x0067 }
            java.util.concurrent.ConcurrentHashMap r7 = new java.util.concurrent.ConcurrentHashMap     // Catch:{ Exception -> 0x0067 }
            r7.<init>()     // Catch:{ Exception -> 0x0067 }
            com.mbridge.msdk.foundation.entity.CampaignEx r8 = r6.c()     // Catch:{ Exception -> 0x0067 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0067 }
            r9.<init>()     // Catch:{ Exception -> 0x0067 }
            java.lang.String r11 = r8.getId()     // Catch:{ Exception -> 0x0067 }
            r9.append(r11)     // Catch:{ Exception -> 0x0067 }
            java.lang.String r11 = r8.getVideoUrlEncode()     // Catch:{ Exception -> 0x0067 }
            r9.append(r11)     // Catch:{ Exception -> 0x0067 }
            java.lang.String r11 = r8.getBidToken()     // Catch:{ Exception -> 0x0067 }
            r9.append(r11)     // Catch:{ Exception -> 0x0067 }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x0067 }
            r7.put(r9, r6)     // Catch:{ Exception -> 0x0067 }
            r3.add(r7)     // Catch:{ Exception -> 0x0067 }
            r4.add(r8)     // Catch:{ Exception -> 0x0067 }
            r5.add(r6)     // Catch:{ Exception -> 0x0067 }
            goto L_0x01d1
        L_0x0211:
            r14.a(r0, r3, r4, r5)     // Catch:{ Exception -> 0x0067 }
            goto L_0x021c
        L_0x0215:
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r2 == 0) goto L_0x021c
            r0.printStackTrace()
        L_0x021c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.b.a(int, java.lang.String, boolean, int, boolean, int, java.util.List, boolean, com.mbridge.msdk.foundation.same.report.metrics.e):boolean");
    }

    public l createUnitCache(Context context, String str, CampaignEx campaignEx, int i, a aVar) {
        l lVar;
        if (TextUtils.isEmpty(str) || campaignEx == null) {
            return null;
        }
        if (this.f6242b.containsKey(str)) {
            lVar = this.f6242b.get(str);
            if (lVar == null) {
                lVar = new l(context, campaignEx, str, i);
                this.f6242b.put(str, lVar);
            }
            if (i == 94 || i == 287) {
                lVar.a(campaignEx.getRequestId() + "_" + campaignEx.getSecondRequestIndex(), aVar);
            } else {
                lVar.a(aVar);
            }
            lVar.f(campaignEx);
        } else {
            lVar = new l(context, campaignEx, str, i);
            if (i == 94 || i == 287) {
                lVar.a(campaignEx.getRequestId() + "_" + campaignEx.getSecondRequestIndex(), aVar);
            } else {
                lVar.a(aVar);
            }
            this.f6242b.put(str, lVar);
        }
        return lVar;
    }

    public int b(String str, String str2) {
        CopyOnWriteArrayList<Map<String, a>> c2;
        a aVar;
        CampaignEx c3;
        ConcurrentHashMap<String, l> concurrentHashMap = this.f6242b;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, l> value : concurrentHashMap.entrySet()) {
                l lVar = (l) value.getValue();
                if (!(lVar == null || (c2 = lVar.c()) == null)) {
                    int size = c2.size();
                    for (int i = 0; i < size; i++) {
                        Map map = c2.get(i);
                        if (map != null) {
                            Iterator it2 = map.entrySet().iterator();
                            if (!(!it2.hasNext() || (aVar = (a) ((Map.Entry) it2.next()).getValue()) == null || (c3 = aVar.c()) == null)) {
                                String videoUrlEncode = c3.getVideoUrlEncode();
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                                    return aVar.j();
                                }
                            }
                        }
                    }
                    continue;
                }
            }
        }
        return 0;
    }

    private void a(String str, CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2, CopyOnWriteArrayList<a> copyOnWriteArrayList3) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap;
        CopyOnWriteArrayList copyOnWriteArrayList4;
        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
            CampaignEx campaignEx = copyOnWriteArrayList2.get(0);
            if (campaignEx.getSecondRequestIndex() == 1 && (concurrentHashMap = this.d) != null && (copyOnWriteArrayList4 = concurrentHashMap.get(str)) != null && copyOnWriteArrayList4.size() > 0 && ((CampaignEx) copyOnWriteArrayList4.get(0)).getLocalRequestId().equals(campaignEx.getLocalRequestId())) {
                return;
            }
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, a>>> concurrentHashMap2 = this.c;
        if (concurrentHashMap2 == null) {
            this.c = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap2.remove(str);
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<a>> concurrentHashMap3 = this.e;
        if (concurrentHashMap3 == null) {
            this.e = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap3.remove(str);
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap4 = this.d;
        if (concurrentHashMap4 == null) {
            this.d = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap4.remove(str);
        }
        this.c.put(str, copyOnWriteArrayList);
        this.d.put(str, copyOnWriteArrayList2);
        this.e.put(str, copyOnWriteArrayList3);
    }

    public void a(boolean z) {
        if (!z) {
            this.a = false;
        } else if (this.a) {
            return;
        }
        ConcurrentHashMap<String, l> concurrentHashMap = this.f6242b;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, l> value : concurrentHashMap.entrySet()) {
                ((l) value.getValue()).d();
            }
        }
    }

    public void a() {
        ConcurrentHashMap<String, l> concurrentHashMap = this.f6242b;
        if (concurrentHashMap != null) {
            for (Map.Entry next : concurrentHashMap.entrySet()) {
                a((l) next.getValue(), (String) next.getKey());
            }
        }
    }

    private void a(l lVar, String str) {
        try {
            com.mbridge.msdk.videocommon.setting.c c2 = com.mbridge.msdk.videocommon.setting.b.b().c(c.m().b(), str);
            if (c2 != null) {
                if (c2.l() == 2) {
                    lVar.e();
                } else {
                    lVar.d();
                }
            }
        } catch (Exception e2) {
            o0.b("DownLoadManager", e2.getMessage());
            try {
                if (!TextUtils.isEmpty(str)) {
                    l e3 = h.b().e(c.m().b(), str);
                    if (e3 == null) {
                        e3 = l.j(str);
                    }
                    if (e3.q() == 2) {
                        lVar.e();
                    } else {
                        lVar.d();
                    }
                }
            } catch (Exception e4) {
                o0.b("DownLoadManager", e4.getMessage());
            }
        }
    }
}
