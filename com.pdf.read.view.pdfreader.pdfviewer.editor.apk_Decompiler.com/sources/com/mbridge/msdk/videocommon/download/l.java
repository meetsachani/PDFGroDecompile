package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.videocommon.setting.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class l {
    private List<CampaignEx> a = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f6247b = true;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.videocommon.listener.a c;
    private String d = "";
    /* access modifiers changed from: private */
    public ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> e;
    private c f = new a();
    private CopyOnWriteArrayList<Map<String, a>> g = new CopyOnWriteArrayList<>();
    private Context h;
    private long i = 3600;
    private String j;
    private c k;
    private int l = 1;
    private int m = 1;
    com.mbridge.msdk.setting.l n = null;
    com.mbridge.msdk.setting.l o = null;
    private k p;
    private boolean q;

    public class a implements c {
        public a() {
        }

        public void onProgress(long j, int i) {
            if (i == 5 || i == 4) {
                boolean unused = l.this.f6247b = true;
                l.this.d();
            }
            if (i == 2) {
                boolean unused2 = l.this.f6247b = true;
            }
        }
    }

    public l(Context context, List<CampaignEx> list, String str, int i2) {
        try {
            boolean b2 = j.a().b(i2);
            this.q = b2;
            if (b2) {
                this.j = str;
                this.m = i2;
                this.p = new k(list, str, i2);
                return;
            }
        } catch (Exception unused) {
            this.p = null;
            this.q = false;
        }
        this.h = com.mbridge.msdk.foundation.controller.c.m().d();
        List<CampaignEx> list2 = this.a;
        if (!(list2 == null || list == null)) {
            list2.addAll(list);
        }
        this.j = str;
        this.m = i2;
        a(this.a);
    }

    private boolean a(CampaignEx.c cVar) {
        return true;
    }

    public CopyOnWriteArrayList<Map<String, a>> c() {
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            return this.g;
        }
        return kVar.e();
    }

    /* JADX WARNING: Removed duplicated region for block: B:128:0x01f5 A[Catch:{ Exception -> 0x0180, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x01f3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00df A[Catch:{ Exception -> 0x0180, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x012e A[Catch:{ Exception -> 0x0180, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0133 A[Catch:{ Exception -> 0x0180, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0167 A[Catch:{ Exception -> 0x0180, all -> 0x0022 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r16 = this;
            r1 = r16
            boolean r0 = r1.q
            if (r0 == 0) goto L_0x000e
            com.mbridge.msdk.videocommon.download.k r0 = r1.p
            if (r0 == 0) goto L_0x000e
            r0.j()
            return
        L_0x000e:
            r16.b()
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r2 = r1.g
            if (r2 == 0) goto L_0x022b
            monitor-enter(r2)
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r0 = r1.g     // Catch:{ all -> 0x0022 }
            boolean r0 = r1.a((java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>>) r0)     // Catch:{ all -> 0x0022 }
            r3 = 1
            if (r0 != 0) goto L_0x0025
            r1.f6247b = r3     // Catch:{ all -> 0x0022 }
            goto L_0x0025
        L_0x0022:
            r0 = move-exception
            goto L_0x0229
        L_0x0025:
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r0 = r1.g     // Catch:{ all -> 0x0022 }
            java.util.Iterator r4 = r0.iterator()     // Catch:{ all -> 0x0022 }
        L_0x002b:
            boolean r0 = r4.hasNext()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0227
            java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x0022 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x003a
            goto L_0x002b
        L_0x003a:
            java.util.Set r0 = r0.entrySet()     // Catch:{ all -> 0x0022 }
            java.util.Iterator r5 = r0.iterator()     // Catch:{ all -> 0x0022 }
        L_0x0042:
            boolean r0 = r5.hasNext()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x002b
            java.lang.Object r0 = r5.next()     // Catch:{ all -> 0x0022 }
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch:{ all -> 0x0022 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0022 }
            r6 = r0
            com.mbridge.msdk.videocommon.download.a r6 = (com.mbridge.msdk.videocommon.download.a) r6     // Catch:{ all -> 0x0022 }
            if (r6 != 0) goto L_0x0058
            goto L_0x0042
        L_0x0058:
            boolean r0 = r6.o()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x005f
            goto L_0x0042
        L_0x005f:
            int r0 = r1.m     // Catch:{ all -> 0x0022 }
            r7 = 95
            if (r0 != r7) goto L_0x0067
            r1.f6247b = r3     // Catch:{ all -> 0x0022 }
        L_0x0067:
            int r0 = r6.j()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.entity.CampaignEx r8 = r6.c()     // Catch:{ all -> 0x0022 }
            if (r8 == 0) goto L_0x0083
            if (r0 != 0) goto L_0x0083
            com.mbridge.msdk.videocommon.download.b r0 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ all -> 0x0022 }
            java.lang.String r9 = r8.getId()     // Catch:{ all -> 0x0022 }
            java.lang.String r10 = r8.getVideoUrlEncode()     // Catch:{ all -> 0x0022 }
            int r0 = r0.b(r9, r10)     // Catch:{ all -> 0x0022 }
        L_0x0083:
            r9 = r0
            com.mbridge.msdk.videocommon.download.l$b r0 = new com.mbridge.msdk.videocommon.download.l$b     // Catch:{ all -> 0x0022 }
            r0.<init>(r8)     // Catch:{ all -> 0x0022 }
            r6.a((com.mbridge.msdk.videocommon.listener.a) r0)     // Catch:{ all -> 0x0022 }
            int r0 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ all -> 0x0022 }
            int r10 = r1.m     // Catch:{ all -> 0x0022 }
            if (r10 != r3) goto L_0x00a4
            com.mbridge.msdk.setting.l r0 = r1.n     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x00a0
            java.lang.String r0 = r1.j     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.setting.l r0 = com.mbridge.msdk.setting.l.i(r0)     // Catch:{ all -> 0x0022 }
            r1.n = r0     // Catch:{ all -> 0x0022 }
        L_0x00a0:
            int r0 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ all -> 0x0022 }
        L_0x00a4:
            r10 = r0
            r6.d((int) r10)     // Catch:{ all -> 0x0022 }
            int r0 = r1.m     // Catch:{ all -> 0x0022 }
            r11 = 94
            r12 = 298(0x12a, float:4.18E-43)
            r13 = 287(0x11f, float:4.02E-43)
            if (r0 == r11) goto L_0x0100
            if (r0 == r13) goto L_0x0100
            if (r0 != r7) goto L_0x00b7
            goto L_0x0100
        L_0x00b7:
            if (r0 != r12) goto L_0x00da
            com.mbridge.msdk.setting.l r0 = r1.o     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x00d1
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.controller.c r15 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0022 }
            java.lang.String r15 = r15.b()     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = r1.j     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.setting.l r0 = r0.d(r15, r14)     // Catch:{ all -> 0x0022 }
            r1.o = r0     // Catch:{ all -> 0x0022 }
        L_0x00d1:
            com.mbridge.msdk.setting.l r0 = r1.o     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x00da
            int r0 = r0.i()     // Catch:{ all -> 0x0022 }
            goto L_0x00db
        L_0x00da:
            r0 = 0
        L_0x00db:
            int r14 = r1.m     // Catch:{ all -> 0x0022 }
            if (r14 != r3) goto L_0x0129
            com.mbridge.msdk.setting.l r14 = r1.n     // Catch:{ all -> 0x0022 }
            if (r14 != 0) goto L_0x00f7
            com.mbridge.msdk.setting.h r14 = com.mbridge.msdk.setting.h.b()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.controller.c r15 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0022 }
            java.lang.String r15 = r15.b()     // Catch:{ all -> 0x0022 }
            java.lang.String r7 = r1.j     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.setting.l r7 = r14.d(r15, r7)     // Catch:{ all -> 0x0022 }
            r1.n = r7     // Catch:{ all -> 0x0022 }
        L_0x00f7:
            com.mbridge.msdk.setting.l r7 = r1.n     // Catch:{ all -> 0x0022 }
            if (r7 == 0) goto L_0x0129
            int r0 = r7.i()     // Catch:{ all -> 0x0022 }
            goto L_0x0129
        L_0x0100:
            com.mbridge.msdk.videocommon.setting.c r0 = r1.k     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x011f
            com.mbridge.msdk.videocommon.setting.b r0 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.controller.c r7 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0022 }
            java.lang.String r7 = r7.b()     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = r1.j     // Catch:{ all -> 0x0022 }
            int r15 = r1.m     // Catch:{ all -> 0x0022 }
            if (r15 != r13) goto L_0x0118
            r15 = r3
            goto L_0x0119
        L_0x0118:
            r15 = 0
        L_0x0119:
            com.mbridge.msdk.videocommon.setting.c r0 = r0.a((java.lang.String) r7, (java.lang.String) r14, (boolean) r15)     // Catch:{ all -> 0x0022 }
            r1.k = r0     // Catch:{ all -> 0x0022 }
        L_0x011f:
            com.mbridge.msdk.videocommon.setting.c r0 = r1.k     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0128
            int r0 = r0.g()     // Catch:{ all -> 0x0022 }
            goto L_0x0129
        L_0x0128:
            r0 = 0
        L_0x0129:
            r6.b((int) r0)     // Catch:{ all -> 0x0022 }
            if (r8 == 0) goto L_0x0133
            int r7 = r8.getVideoCtnType()     // Catch:{ all -> 0x0022 }
            goto L_0x0134
        L_0x0133:
            r7 = r3
        L_0x0134:
            r6.e((int) r7)     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = "UnitCacheCtroller"
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x0022 }
            r15.<init>()     // Catch:{ all -> 0x0022 }
            java.lang.String r13 = "ready_rate : "
            r15.append(r13)     // Catch:{ all -> 0x0022 }
            r15.append(r10)     // Catch:{ all -> 0x0022 }
            java.lang.String r13 = " cd_rate : "
            r15.append(r13)     // Catch:{ all -> 0x0022 }
            r15.append(r0)     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = " videoCtnType : "
            r15.append(r0)     // Catch:{ all -> 0x0022 }
            r15.append(r7)     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = r15.toString()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.tools.o0.b(r14, r0)     // Catch:{ all -> 0x0022 }
            int r0 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ all -> 0x0022 }
            boolean r0 = a((com.mbridge.msdk.videocommon.download.a) r6, (int) r0)     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x01d6
            java.lang.String r0 = ""
            if (r8 == 0) goto L_0x016f
            java.lang.String r0 = r8.getVideoUrlEncode()     // Catch:{ all -> 0x0022 }
        L_0x016f:
            r7 = r0
            com.mbridge.msdk.videocommon.listener.a r0 = r1.c     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x018f
            int r13 = r1.m     // Catch:{ all -> 0x0022 }
            r14 = 297(0x129, float:4.16E-43)
            if (r13 == r14) goto L_0x017c
            if (r13 != r12) goto L_0x018f
        L_0x017c:
            r0.a(r7)     // Catch:{ Exception -> 0x0180 }
            goto L_0x018f
        L_0x0180:
            r0 = move-exception
            r13 = r0
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x018f
            java.lang.String r0 = "UnitCacheCtroller"
            java.lang.String r13 = r13.getMessage()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r13)     // Catch:{ all -> 0x0022 }
        L_0x018f:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.listener.a> r0 = r1.e     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x01d6
            int r0 = r0.size()     // Catch:{ all -> 0x0022 }
            if (r0 <= 0) goto L_0x01d6
            java.lang.String r0 = ""
            if (r8 == 0) goto L_0x01a1
            java.lang.String r0 = r8.getRequestId()     // Catch:{ all -> 0x0022 }
        L_0x01a1:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.listener.a> r13 = r1.e     // Catch:{ all -> 0x0022 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0022 }
            r14.<init>()     // Catch:{ all -> 0x0022 }
            r14.append(r0)     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = "_"
            r14.append(r0)     // Catch:{ all -> 0x0022 }
            int r0 = r8.getSecondRequestIndex()     // Catch:{ all -> 0x0022 }
            r14.append(r0)     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = r14.toString()     // Catch:{ all -> 0x0022 }
            java.lang.Object r0 = r13.get(r0)     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.videocommon.listener.a r0 = (com.mbridge.msdk.videocommon.listener.a) r0     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x01d6
            r0.a(r7)     // Catch:{ Exception -> 0x01c7 }
            goto L_0x01d6
        L_0x01c7:
            r0 = move-exception
            r7 = r0
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x01d6
            java.lang.String r0 = "UnitCacheCtroller"
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x0022 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r7)     // Catch:{ all -> 0x0022 }
        L_0x01d6:
            if (r9 == r3) goto L_0x0042
            r0 = 5
            if (r9 != r0) goto L_0x01e1
            boolean r0 = a((com.mbridge.msdk.videocommon.download.a) r6, (int) r10)     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x0042
        L_0x01e1:
            r0 = 4
            if (r9 == r0) goto L_0x0042
            android.content.Context r0 = r1.h     // Catch:{ all -> 0x0022 }
            int r0 = com.mbridge.msdk.foundation.tools.k0.s(r0)     // Catch:{ all -> 0x0022 }
            r7 = 9
            r8 = 2
            if (r0 == r7) goto L_0x01f5
            int r0 = r1.l     // Catch:{ all -> 0x0022 }
            if (r0 != r8) goto L_0x01f5
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return
        L_0x01f5:
            if (r9 == r8) goto L_0x01fd
            boolean r0 = r1.f6247b     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x01fd
            goto L_0x0042
        L_0x01fd:
            com.mbridge.msdk.videocommon.download.c r0 = r1.f     // Catch:{ all -> 0x0022 }
            r6.a((com.mbridge.msdk.videocommon.download.c) r0)     // Catch:{ all -> 0x0022 }
            boolean r0 = a((com.mbridge.msdk.videocommon.download.a) r6, (int) r10)     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0215
            int r0 = r1.m     // Catch:{ all -> 0x0022 }
            if (r0 == r11) goto L_0x0210
            r7 = 287(0x11f, float:4.02E-43)
            if (r0 != r7) goto L_0x0042
        L_0x0210:
            r6.w()     // Catch:{ all -> 0x0022 }
            goto L_0x0042
        L_0x0215:
            int r0 = r1.m     // Catch:{ all -> 0x0022 }
            if (r0 == r3) goto L_0x021f
            r7 = 95
            if (r0 == r7) goto L_0x021f
            if (r0 != r12) goto L_0x0222
        L_0x021f:
            r7 = 0
            r1.f6247b = r7     // Catch:{ all -> 0x0022 }
        L_0x0222:
            r6.w()     // Catch:{ all -> 0x0022 }
            goto L_0x0042
        L_0x0227:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            goto L_0x022b
        L_0x0229:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            throw r0
        L_0x022b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.d():void");
    }

    public void e() {
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.g;
            if (copyOnWriteArrayList != null) {
                try {
                    synchronized (copyOnWriteArrayList) {
                        Iterator<Map<String, a>> it2 = this.g.iterator();
                        while (it2.hasNext()) {
                            Map next = it2.next();
                            if (next != null) {
                                for (Map.Entry value : next.entrySet()) {
                                    a aVar = (a) value.getValue();
                                    if (aVar != null) {
                                        if (aVar.j() == 1) {
                                            aVar.c("playing and stop download");
                                            aVar.b();
                                            this.g.remove(next);
                                            return;
                                        }
                                    }
                                }
                                continue;
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("UnitCacheCtroller", th.getMessage());
                    }
                }
            }
        } else {
            kVar.k();
        }
    }

    public void f(CampaignEx campaignEx) {
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            List<CampaignEx> list = this.a;
            if (!(list == null || campaignEx == null)) {
                list.add(campaignEx);
            }
            a(this.a);
            return;
        }
        kVar.h(campaignEx);
    }

    public void b(List<CampaignEx> list) {
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            List<CampaignEx> list2 = this.a;
            if (!(list2 == null || list == null)) {
                list2.addAll(list);
            }
            a(this.a);
            return;
        }
        kVar.a(list);
    }

    private int c(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.o == null) {
                    this.o = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return this.o.C();
            } else if (campaignEx.getAdType() == 42) {
                return a((CampaignEx) null);
            } else {
                if (this.k == null) {
                    this.k = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j, false);
                }
                return this.k.w();
            }
        } catch (Throwable th) {
            o0.b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            this.c = aVar;
        } else {
            kVar.a(aVar);
        }
    }

    public class b implements com.mbridge.msdk.videocommon.listener.a {
        final /* synthetic */ CampaignEx a;

        public b(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void a(String str) {
            if (l.this.c != null) {
                l.this.c.a(str);
            }
            if (l.this.e != null && l.this.e.size() > 0 && this.a != null) {
                ConcurrentHashMap b2 = l.this.e;
                com.mbridge.msdk.videocommon.listener.a aVar = (com.mbridge.msdk.videocommon.listener.a) b2.get(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
                if (aVar != null) {
                    aVar.a(str);
                    ConcurrentHashMap b3 = l.this.e;
                    b3.remove(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
                }
            }
        }

        public void a(String str, String str2) {
            if (l.this.c != null) {
                l.this.c.a(str, str2);
            }
            CampaignEx campaignEx = this.a;
            if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && this.a.getRsIgnoreCheckRule().size() > 0 && this.a.getRsIgnoreCheckRule().contains(0)) {
                o0.c("UnitCacheCtroller", "Is not check video download status");
            } else if (l.this.e != null && l.this.e.size() > 0 && this.a != null) {
                ConcurrentHashMap b2 = l.this.e;
                com.mbridge.msdk.videocommon.listener.a aVar = (com.mbridge.msdk.videocommon.listener.a) b2.get(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
                if (aVar != null) {
                    aVar.a(str, str2);
                    ConcurrentHashMap b3 = l.this.e;
                    b3.remove(this.a.getRequestId() + "_" + this.a.getSecondRequestIndex());
                }
            }
        }
    }

    public void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            if (this.e == null) {
                this.e = new ConcurrentHashMap<>();
            }
            if (aVar != null && !TextUtils.isEmpty(str)) {
                this.e.put(str, aVar);
                return;
            }
            return;
        }
        kVar.a(str, aVar);
    }

    public void b() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            kVar.a();
        } else if (!q0.a().a("u_n_c_e_d", true) && (copyOnWriteArrayList = this.g) != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i2 = 0;
                    while (i2 < this.g.size()) {
                        Map map = this.g.get(i2);
                        for (Map.Entry value : map.entrySet()) {
                            a aVar = (a) value.getValue();
                            if (aVar != null) {
                                if (currentTimeMillis - aVar.i() > this.i * 1000 && aVar.j() == 1) {
                                    aVar.c("download timeout");
                                    aVar.c(this.l);
                                    aVar.b();
                                    this.g.remove(map);
                                    i2--;
                                }
                                if (!(aVar.j() == 1 || aVar.j() == 5 || aVar.j() == 0)) {
                                    aVar.b();
                                    this.g.remove(map);
                                    i2--;
                                }
                            }
                        }
                        i2++;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void a(List<CampaignEx> list) {
        String str;
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        if (list != null && list.size() != 0) {
            if (list.get(0) != null) {
                this.d = list.get(0).getCurrentLocalRid();
            }
            a();
            b();
            int i2 = this.m;
            if (i2 != 1) {
                if (i2 != 287) {
                    if (i2 == 298) {
                        com.mbridge.msdk.setting.l a2 = h.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                        this.o = a2;
                        if (a2 == null) {
                            this.o = h.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                        }
                        com.mbridge.msdk.setting.l lVar = this.o;
                        if (lVar != null) {
                            this.i = lVar.p();
                            this.l = this.o.q();
                        }
                    } else if (i2 != 94) {
                        if (i2 == 95) {
                            try {
                                if (!TextUtils.isEmpty(this.j)) {
                                    com.mbridge.msdk.setting.l e2 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                                    if (e2 == null) {
                                        e2 = com.mbridge.msdk.setting.l.j(this.j);
                                    }
                                    if (e2 != null) {
                                        this.i = e2.p();
                                        this.l = e2.q();
                                    }
                                }
                            } catch (Exception unused) {
                                o0.b("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                                return;
                            }
                        }
                    }
                }
                try {
                    com.mbridge.msdk.videocommon.setting.a c2 = com.mbridge.msdk.videocommon.setting.b.b().c();
                    if (c2 == null) {
                        com.mbridge.msdk.videocommon.setting.b.b().a();
                    }
                    if (c2 != null) {
                        this.i = c2.c();
                    }
                    if (!TextUtils.isEmpty(this.j)) {
                        this.k = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                    }
                    c cVar = this.k;
                    if (cVar != null) {
                        this.l = cVar.l();
                    }
                } catch (Exception unused2) {
                    o0.b("UnitCacheCtroller", "make sure your had put reward jar into your project");
                    return;
                }
            } else {
                try {
                    if (!TextUtils.isEmpty(this.j)) {
                        com.mbridge.msdk.setting.l e3 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                        this.n = e3;
                        if (e3 == null) {
                            this.n = com.mbridge.msdk.setting.l.i(this.j);
                        }
                        com.mbridge.msdk.setting.l lVar2 = this.n;
                        if (lVar2 != null) {
                            this.i = lVar2.p();
                            this.l = this.n.q();
                        }
                    }
                } catch (Exception unused3) {
                    o0.b("UnitCacheCtroller", "make sure your had put native video jar into your project");
                    return;
                }
            }
            for (int i3 = 0; i3 < list.size(); i3++) {
                CampaignEx campaignEx = list.get(i3);
                if (campaignEx != null) {
                    int i4 = this.m;
                    if (i4 == 94 || i4 == 287) {
                        str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                    } else {
                        str = campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken();
                    }
                    if ((d(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.g) != null) {
                        synchronized (copyOnWriteArrayList) {
                            int i5 = 0;
                            while (true) {
                                try {
                                    if (i5 >= this.g.size()) {
                                        a aVar = new a(this.h, campaignEx, this.j, this.l);
                                        aVar.c(this.l);
                                        aVar.a(this.m);
                                        HashMap hashMap = new HashMap();
                                        hashMap.put(str, aVar);
                                        this.g.add(hashMap);
                                        break;
                                    }
                                    Map map = this.g.get(i5);
                                    if (map == null || !map.containsKey(str)) {
                                        i5++;
                                    } else {
                                        a aVar2 = (a) map.get(str);
                                        if (aVar2 != null) {
                                            aVar2.e(campaignEx);
                                            aVar2.c(this.l);
                                            aVar2.b(false);
                                            map.remove(str);
                                            map.put(str, aVar2);
                                            this.g.set(i5, map);
                                        }
                                        e(campaignEx);
                                    }
                                } catch (Throwable th) {
                                    if (MBridgeConstans.DEBUG) {
                                        o0.b("UnitCacheCtroller", th.getMessage());
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
            }
            List<CampaignEx> list2 = this.a;
            if (list2 != null && list2.size() > 0) {
                this.a.clear();
            }
        }
    }

    private void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                e eVar = new e();
                eVar.a("cache", 1);
                eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(b(campaignEx)));
                if (b(campaignEx) == 100) {
                    eVar.a("resumed_breakpoint", "2");
                } else {
                    eVar.a("resumed_breakpoint", "1");
                }
                eVar.a("resource_type", 4);
                eVar.a("scenes", "1");
                eVar.a("url", campaignEx.getVideoUrlEncode());
                d.b().a("m_download_start", campaignEx, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public l(Context context, CampaignEx campaignEx, String str, int i2) {
        try {
            boolean b2 = j.a().b(i2);
            this.q = b2;
            if (b2) {
                this.j = str;
                this.m = i2;
                this.p = new k(campaignEx, str, i2);
                return;
            }
        } catch (Exception unused) {
            this.p = null;
            this.q = false;
        }
        this.h = com.mbridge.msdk.foundation.controller.c.m().d();
        List<CampaignEx> list = this.a;
        if (!(list == null || campaignEx == null)) {
            list.add(campaignEx);
        }
        this.j = str;
        this.m = i2;
        a(this.a);
    }

    private int b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return c(campaignEx);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:122:0x01b2, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01ef, code lost:
        if (r2 != 94) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x012d, code lost:
        if (a(r1.m, r9, r8) == false) goto L_0x012f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0205 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0216 A[SYNTHETIC, Splitter:B:145:0x0216] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080 A[Catch:{ Exception -> 0x0038 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.videocommon.download.a b(int r25, boolean r26) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            r2 = r26
            java.lang.String r3 = "UnitCache isReady campaignList = "
            boolean r4 = r1.q
            if (r4 == 0) goto L_0x0015
            com.mbridge.msdk.videocommon.download.k r4 = r1.p
            if (r4 == 0) goto L_0x0015
            com.mbridge.msdk.videocommon.download.a r0 = r4.i()
            return r0
        L_0x0015:
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r4 = r1.g
            r5 = 0
            if (r4 == 0) goto L_0x02ad
            monitor-enter(r4)
            int r6 = r1.m     // Catch:{ Exception -> 0x0038 }
            r7 = 287(0x11f, float:4.02E-43)
            r8 = 94
            r9 = 1
            if (r6 == r8) goto L_0x003b
            if (r6 != r7) goto L_0x0027
            goto L_0x003b
        L_0x0027:
            com.mbridge.msdk.videocommon.cache.a r3 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r6 = r1.j     // Catch:{ Exception -> 0x0038 }
            java.util.concurrent.CopyOnWriteArrayList r3 = r3.c((java.lang.String) r6, (int) r9)     // Catch:{ Exception -> 0x0038 }
            if (r3 != 0) goto L_0x0073
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r5
        L_0x0035:
            r0 = move-exception
            goto L_0x02ab
        L_0x0038:
            r0 = move-exception
            goto L_0x02a5
        L_0x003b:
            com.mbridge.msdk.videocommon.cache.a r6 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r10 = r1.j     // Catch:{ Exception -> 0x0038 }
            java.util.List r6 = r6.b(r10, r9, r2)     // Catch:{ Exception -> 0x0038 }
            if (r6 == 0) goto L_0x004d
            int r10 = r6.size()     // Catch:{ Exception -> 0x0038 }
            if (r10 != 0) goto L_0x005b
        L_0x004d:
            if (r0 == r8) goto L_0x0051
            if (r0 != r7) goto L_0x005b
        L_0x0051:
            com.mbridge.msdk.videocommon.cache.a r6 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r10 = r1.j     // Catch:{ Exception -> 0x0038 }
            java.util.List r6 = r6.c(r10, r9, r2)     // Catch:{ Exception -> 0x0038 }
        L_0x005b:
            if (r6 == 0) goto L_0x029b
            java.lang.String r10 = "UnitCacheCtroller"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0038 }
            r11.<init>(r3)     // Catch:{ Exception -> 0x0038 }
            int r3 = r6.size()     // Catch:{ Exception -> 0x0038 }
            r11.append(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = r11.toString()     // Catch:{ Exception -> 0x0038 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r10, (java.lang.String) r3)     // Catch:{ Exception -> 0x0038 }
            r3 = r6
        L_0x0073:
            long r10 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0038 }
            r12 = 0
        L_0x0078:
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r13 = r1.g     // Catch:{ Exception -> 0x0038 }
            int r13 = r13.size()     // Catch:{ Exception -> 0x0038 }
            if (r12 >= r13) goto L_0x02a8
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r13 = r1.g     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r13 = r13.get(r12)     // Catch:{ Exception -> 0x0038 }
            java.util.Map r13 = (java.util.Map) r13     // Catch:{ Exception -> 0x0038 }
            java.util.Set r14 = r13.entrySet()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r14 = r14.iterator()     // Catch:{ Exception -> 0x0038 }
        L_0x0090:
            boolean r15 = r14.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r15 == 0) goto L_0x028d
            java.lang.Object r15 = r14.next()     // Catch:{ Exception -> 0x0038 }
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r15 = r15.getValue()     // Catch:{ Exception -> 0x0038 }
            com.mbridge.msdk.videocommon.download.a r15 = (com.mbridge.msdk.videocommon.download.a) r15     // Catch:{ Exception -> 0x0038 }
            if (r15 == 0) goto L_0x00aa
            com.mbridge.msdk.foundation.entity.CampaignEx r16 = r15.c()     // Catch:{ Exception -> 0x0038 }
            if (r16 != 0) goto L_0x00b0
        L_0x00aa:
            r0 = r3
            r6 = r8
            r2 = r9
        L_0x00ad:
            r8 = r7
            goto L_0x0282
        L_0x00b0:
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r15.c()     // Catch:{ Exception -> 0x0038 }
            java.util.Iterator r17 = r3.iterator()     // Catch:{ Exception -> 0x0038 }
            r18 = 0
        L_0x00ba:
            boolean r19 = r17.hasNext()     // Catch:{ Exception -> 0x0038 }
            if (r19 == 0) goto L_0x00da
            java.lang.Object r19 = r17.next()     // Catch:{ Exception -> 0x0038 }
            com.mbridge.msdk.foundation.entity.CampaignEx r19 = (com.mbridge.msdk.foundation.entity.CampaignEx) r19     // Catch:{ Exception -> 0x0038 }
            java.lang.String r5 = r9.getId()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r6 = r19.getId()     // Catch:{ Exception -> 0x0038 }
            boolean r5 = r5.equals(r6)     // Catch:{ Exception -> 0x0038 }
            if (r5 == 0) goto L_0x00d8
            r5 = 0
            r18 = 1
            goto L_0x00ba
        L_0x00d8:
            r5 = 0
            goto L_0x00ba
        L_0x00da:
            if (r18 != 0) goto L_0x00e0
        L_0x00dc:
            r0 = r3
            r6 = r8
            r2 = 1
            goto L_0x00ad
        L_0x00e0:
            if (r2 == 0) goto L_0x00e8
            boolean r5 = r9.isBidCampaign()     // Catch:{ Exception -> 0x0038 }
            if (r5 == 0) goto L_0x00dc
        L_0x00e8:
            if (r2 != 0) goto L_0x00f1
            boolean r5 = r9.isBidCampaign()     // Catch:{ Exception -> 0x0038 }
            if (r5 == 0) goto L_0x00f1
            goto L_0x00dc
        L_0x00f1:
            java.lang.String r5 = r9.getendcard_url()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r6 = r9.getVideoUrlEncode()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r17 = ""
            com.mbridge.msdk.foundation.entity.CampaignEx$c r18 = r9.getRewardTemplateMode()     // Catch:{ Exception -> 0x0038 }
            if (r18 == 0) goto L_0x0109
            com.mbridge.msdk.foundation.entity.CampaignEx$c r17 = r9.getRewardTemplateMode()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r17 = r17.e()     // Catch:{ Exception -> 0x0038 }
        L_0x0109:
            r18 = r17
            com.mbridge.msdk.foundation.entity.CampaignEx$c r7 = r9.getRewardTemplateMode()     // Catch:{ Exception -> 0x0038 }
            int r2 = r1.m     // Catch:{ Exception -> 0x0038 }
            if (r2 == r8) goto L_0x0117
            r2 = 287(0x11f, float:4.02E-43)
            if (r0 != r2) goto L_0x0163
        L_0x0117:
            boolean r2 = android.text.TextUtils.isEmpty(r18)     // Catch:{ Exception -> 0x0038 }
            if (r2 != 0) goto L_0x0133
            java.lang.String r2 = "cmpt=1"
            r8 = r18
            boolean r2 = r8.contains(r2)     // Catch:{ Exception -> 0x0038 }
            if (r2 != 0) goto L_0x0133
            int r2 = r1.m     // Catch:{ Exception -> 0x0038 }
            boolean r2 = r1.a((int) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r9, (java.lang.String) r8)     // Catch:{ Exception -> 0x0038 }
            if (r2 != 0) goto L_0x0133
        L_0x012f:
            r0 = r3
            r2 = 1
            goto L_0x023f
        L_0x0133:
            boolean r2 = r1.b((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0163
            boolean r2 = r15.o()     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0143
            r15.t()     // Catch:{ Exception -> 0x0038 }
            goto L_0x012f
        L_0x0143:
            boolean r2 = com.mbridge.msdk.foundation.tools.y0.a(r6)     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0151
            boolean r2 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r7)     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0163
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x0151:
            int r2 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            boolean r2 = a((com.mbridge.msdk.videocommon.download.a) r15, (int) r2)     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0163
            boolean r2 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r7)     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0163
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x0163:
            java.lang.String r2 = r15.f()     // Catch:{ Exception -> 0x0038 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0038 }
            int r6 = r15.j()     // Catch:{ Exception -> 0x0038 }
            int r8 = r1.m     // Catch:{ Exception -> 0x0038 }
            r0 = 298(0x12a, float:4.18E-43)
            if (r8 != r0) goto L_0x0181
            int r0 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            boolean r0 = a((com.mbridge.msdk.videocommon.download.a) r15, (int) r0)     // Catch:{ Exception -> 0x0038 }
            if (r0 == 0) goto L_0x0181
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x0181:
            r0 = 5
            r8 = 95
            if (r6 != r0) goto L_0x01b4
            boolean r0 = r15.o()     // Catch:{ Exception -> 0x0038 }
            if (r0 == 0) goto L_0x0197
            r15.t()     // Catch:{ Exception -> 0x0038 }
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r0 = r1.g     // Catch:{ Exception -> 0x0038 }
            r0.remove(r13)     // Catch:{ Exception -> 0x0038 }
            r0 = r3
            goto L_0x0234
        L_0x0197:
            if (r2 != 0) goto L_0x01a3
            r0 = 0
            r15.a((int) r0, (int) r0)     // Catch:{ Exception -> 0x0038 }
            int r2 = r1.m     // Catch:{ Exception -> 0x0038 }
            if (r2 != r8) goto L_0x012f
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x01a3:
            boolean r0 = r1.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            if (r0 == 0) goto L_0x01b1
            boolean r0 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r7)     // Catch:{ Exception -> 0x0038 }
            if (r0 == 0) goto L_0x01b1
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x01b1:
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            r2 = 0
            return r2
        L_0x01b4:
            r0 = 0
            com.mbridge.msdk.foundation.tools.q0 r2 = com.mbridge.msdk.foundation.tools.q0.a()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r0 = "u_n_c_e_d"
            r8 = 1
            boolean r0 = r2.a((java.lang.String) r0, (boolean) r8)     // Catch:{ Exception -> 0x0038 }
            if (r0 != 0) goto L_0x01fe
            long r20 = r15.i()     // Catch:{ Exception -> 0x0038 }
            int r0 = r15.j()     // Catch:{ Exception -> 0x0038 }
            if (r0 != r8) goto L_0x01fe
            long r20 = r10 - r20
            r0 = r3
            long r2 = r1.i     // Catch:{ Exception -> 0x0038 }
            r22 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r22
            int r2 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x01ff
            java.lang.String r2 = "download timeout"
            r15.c((java.lang.String) r2)     // Catch:{ Exception -> 0x0038 }
            r15.b()     // Catch:{ Exception -> 0x0038 }
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r2 = r1.g     // Catch:{ Exception -> 0x0038 }
            r2.remove(r13)     // Catch:{ Exception -> 0x0038 }
            int r12 = r12 + -1
            int r2 = r1.m     // Catch:{ Exception -> 0x0038 }
            r3 = 1
            if (r2 == r3) goto L_0x01f1
            r3 = 94
            if (r2 != r3) goto L_0x01ff
        L_0x01f1:
            r2 = r26
            r3 = r0
            r5 = 0
            r7 = 287(0x11f, float:4.02E-43)
            r8 = 94
            r9 = 1
            r0 = r25
            goto L_0x0090
        L_0x01fe:
            r0 = r3
        L_0x01ff:
            int r2 = r1.m     // Catch:{ Exception -> 0x0038 }
            r3 = 95
            if (r2 != r3) goto L_0x0216
            boolean r2 = r15.o()     // Catch:{ Exception -> 0x0038 }
            if (r2 == 0) goto L_0x0214
            r15.t()     // Catch:{ Exception -> 0x0038 }
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r2 = r1.g     // Catch:{ Exception -> 0x0038 }
            r2.remove(r13)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0234
        L_0x0214:
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x0216:
            com.mbridge.msdk.foundation.tools.q0 r2 = com.mbridge.msdk.foundation.tools.q0.a()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "u_n_c_e_d"
            r8 = 1
            boolean r2 = r2.a((java.lang.String) r3, (boolean) r8)     // Catch:{ Exception -> 0x0038 }
            if (r2 != 0) goto L_0x022a
            r2 = 4
            if (r6 == r2) goto L_0x022c
            r2 = 2
            if (r6 != r2) goto L_0x022a
            goto L_0x022c
        L_0x022a:
            r2 = 1
            goto L_0x0237
        L_0x022c:
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r2 = r1.g     // Catch:{ Exception -> 0x0038 }
            r2.remove(r13)     // Catch:{ Exception -> 0x0038 }
            r15.b()     // Catch:{ Exception -> 0x0038 }
        L_0x0234:
            int r12 = r12 + -1
            goto L_0x01f1
        L_0x0237:
            if (r6 != r2) goto L_0x0260
            boolean r3 = r15.o()     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0244
        L_0x023f:
            r6 = 94
            r8 = 287(0x11f, float:4.02E-43)
            goto L_0x0282
        L_0x0244:
            boolean r3 = com.mbridge.msdk.MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY     // Catch:{ Exception -> 0x0038 }
            if (r3 != 0) goto L_0x0260
            int r3 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            boolean r3 = a((com.mbridge.msdk.videocommon.download.a) r15, (int) r3)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0260
            boolean r3 = r1.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0260
            boolean r3 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r7)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0260
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x0260:
            int r3 = r1.m     // Catch:{ Exception -> 0x0038 }
            r6 = 94
            r8 = 287(0x11f, float:4.02E-43)
            if (r3 == r6) goto L_0x026a
            if (r3 != r8) goto L_0x0282
        L_0x026a:
            int r3 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            boolean r3 = a((com.mbridge.msdk.videocommon.download.a) r15, (int) r3)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0282
            boolean r3 = r1.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0282
            boolean r3 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r7)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0282
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            return r15
        L_0x0282:
            r3 = r0
            r9 = r2
            r7 = r8
            r5 = 0
            r0 = r25
            r2 = r26
            r8 = r6
            goto L_0x0090
        L_0x028d:
            r0 = r3
            r6 = r8
            r2 = r9
            r8 = r7
            int r12 = r12 + 1
            r5 = 0
            r0 = r25
            r2 = r26
            r8 = r6
            goto L_0x0078
        L_0x029b:
            java.lang.String r0 = "UnitCacheCtroller"
            java.lang.String r2 = "UnitCache isReady campaignList = 0"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r2)     // Catch:{ Exception -> 0x0038 }
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            r2 = 0
            return r2
        L_0x02a5:
            r0.printStackTrace()     // Catch:{ all -> 0x0035 }
        L_0x02a8:
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            r2 = 0
            goto L_0x02ae
        L_0x02ab:
            monitor-exit(r4)     // Catch:{ all -> 0x0035 }
            throw r0
        L_0x02ad:
            r2 = r5
        L_0x02ae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.b(int, boolean):com.mbridge.msdk.videocommon.download.a");
    }

    private boolean d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            if (campaignEx.getPlayable_ads_without_video() == 2) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private void a() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i2 = 0;
                    while (i2 < this.g.size()) {
                        Map map = this.g.get(i2);
                        for (Map.Entry value : map.entrySet()) {
                            a aVar = (a) value.getValue();
                            if (aVar != null) {
                                if (aVar.c() != null) {
                                    if (aVar.o()) {
                                        aVar.t();
                                        this.g.remove(map);
                                        i2--;
                                    }
                                }
                            }
                        }
                        i2++;
                    }
                }
            } catch (Throwable unused) {
                o0.b("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v7, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v8, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v9, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v10, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v11, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v14, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v15, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v16, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v17, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v18, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v19, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v20, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v21, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v22, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v23, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v24, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v18, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v25, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v26, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v19, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v27, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v28, resolved type: java.util.Iterator<com.mbridge.msdk.foundation.entity.CampaignEx>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v21, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v23, resolved type: java.lang.Object} */
    /* JADX WARNING: type inference failed for: r3v66, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r3v71, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r3v74, types: [java.lang.String] */
    /* JADX WARNING: type inference failed for: r3v81 */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x02dc: MOVE  (r2v2 com.mbridge.msdk.foundation.same.report.metrics.e) = (r31v0 com.mbridge.msdk.foundation.same.report.metrics.e)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0247 A[SYNTHETIC, Splitter:B:149:0x0247] */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0288 A[Catch:{ Exception -> 0x0271 }] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x02a9 A[Catch:{ Exception -> 0x0271 }] */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x02b3 A[Catch:{ Exception -> 0x0271 }] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:113:0x01cb=Splitter:B:113:0x01cb, B:193:0x02ce=Splitter:B:193:0x02ce} */
    public java.util.List<com.mbridge.msdk.videocommon.download.a> a(java.lang.String r26, int r27, boolean r28, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r29, boolean r30, com.mbridge.msdk.foundation.same.report.metrics.e r31) {
        /*
            r25 = this;
            r1 = r25
            r0 = r27
            r2 = r30
            r3 = r31
            boolean r4 = r1.q
            if (r4 == 0) goto L_0x0017
            com.mbridge.msdk.videocommon.download.k r4 = r1.p
            if (r4 == 0) goto L_0x0017
            r5 = r29
            java.util.List r0 = r4.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r5, (boolean) r2)
            return r0
        L_0x0017:
            r5 = r29
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r6 = ""
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r7 = r1.g
            if (r7 == 0) goto L_0x02d5
            monitor-enter(r7)
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00c4 }
            r11 = 0
        L_0x002a:
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r12 = r1.g     // Catch:{ Exception -> 0x00c4 }
            int r12 = r12.size()     // Catch:{ Exception -> 0x00c4 }
            if (r11 >= r12) goto L_0x02cc
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r12 = r1.g     // Catch:{ Exception -> 0x00c4 }
            java.lang.Object r12 = r12.get(r11)     // Catch:{ Exception -> 0x00c4 }
            java.util.Map r12 = (java.util.Map) r12     // Catch:{ Exception -> 0x00c4 }
            java.util.Set r13 = r12.entrySet()     // Catch:{ Exception -> 0x00c4 }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ Exception -> 0x00c4 }
        L_0x0042:
            boolean r14 = r13.hasNext()     // Catch:{ Exception -> 0x02b7 }
            if (r14 == 0) goto L_0x02bf
            java.lang.Object r14 = r13.next()     // Catch:{ Exception -> 0x02b7 }
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14     // Catch:{ Exception -> 0x02b7 }
            java.lang.Object r14 = r14.getValue()     // Catch:{ Exception -> 0x02b7 }
            com.mbridge.msdk.videocommon.download.a r14 = (com.mbridge.msdk.videocommon.download.a) r14     // Catch:{ Exception -> 0x02b7 }
            if (r14 == 0) goto L_0x005c
            com.mbridge.msdk.foundation.entity.CampaignEx r15 = r14.c()     // Catch:{ Exception -> 0x02b7 }
            if (r15 != 0) goto L_0x0065
        L_0x005c:
            r3 = r4
            r16 = r6
            r21 = r8
            r18 = r13
            goto L_0x02bc
        L_0x0065:
            com.mbridge.msdk.foundation.entity.CampaignEx r15 = r14.c()     // Catch:{ Exception -> 0x02b7 }
            java.util.Iterator r16 = r29.iterator()     // Catch:{ Exception -> 0x02b7 }
            r17 = 0
        L_0x006f:
            boolean r18 = r16.hasNext()     // Catch:{ Exception -> 0x02b7 }
            if (r18 == 0) goto L_0x00d0
            java.lang.Object r18 = r16.next()     // Catch:{ Exception -> 0x00c4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r18 = (com.mbridge.msdk.foundation.entity.CampaignEx) r18     // Catch:{ Exception -> 0x00c4 }
            if (r15 == 0) goto L_0x00cd
            if (r18 == 0) goto L_0x00cd
            java.lang.String r19 = r15.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            boolean r19 = android.text.TextUtils.isEmpty(r19)     // Catch:{ Exception -> 0x00c4 }
            if (r19 != 0) goto L_0x00cd
            java.lang.String r19 = r18.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            boolean r19 = android.text.TextUtils.isEmpty(r19)     // Catch:{ Exception -> 0x00c4 }
            if (r19 != 0) goto L_0x00cd
            java.lang.String r10 = r15.getId()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r5 = r18.getId()     // Catch:{ Exception -> 0x00c4 }
            boolean r5 = r10.equals(r5)     // Catch:{ Exception -> 0x00c4 }
            if (r5 == 0) goto L_0x00cd
            java.lang.String r5 = r15.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r10 = r18.getRequestId()     // Catch:{ Exception -> 0x00c4 }
            boolean r5 = r5.equals(r10)     // Catch:{ Exception -> 0x00c4 }
            if (r5 == 0) goto L_0x00cd
            java.lang.String r5 = r18.getNLRid()     // Catch:{ Exception -> 0x00c4 }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x00c4 }
            if (r5 != 0) goto L_0x00c8
            java.lang.String r5 = r18.getNLRid()     // Catch:{ Exception -> 0x00c4 }
            r15.setNLRid(r5)     // Catch:{ Exception -> 0x00c4 }
            goto L_0x00c8
        L_0x00c1:
            r0 = move-exception
            goto L_0x02d3
        L_0x00c4:
            r0 = move-exception
            r3 = r4
            goto L_0x02ce
        L_0x00c8:
            r5 = r29
            r17 = 1
            goto L_0x006f
        L_0x00cd:
            r5 = r29
            goto L_0x006f
        L_0x00d0:
            if (r17 != 0) goto L_0x00dc
            java.lang.String r5 = "campaign is not available"
            r3 = r4
            r6 = r5
            r21 = r8
            r18 = r13
            goto L_0x02ae
        L_0x00dc:
            if (r28 == 0) goto L_0x00e4
            boolean r5 = r15.isBidCampaign()     // Catch:{ Exception -> 0x00c4 }
            if (r5 == 0) goto L_0x00ec
        L_0x00e4:
            if (r28 != 0) goto L_0x00f0
            boolean r5 = r15.isBidCampaign()     // Catch:{ Exception -> 0x00c4 }
            if (r5 == 0) goto L_0x00f0
        L_0x00ec:
            r5 = r29
            goto L_0x0042
        L_0x00f0:
            java.lang.String r5 = r15.getendcard_url()     // Catch:{ Exception -> 0x02b7 }
            java.lang.String r10 = r15.getVideoUrlEncode()     // Catch:{ Exception -> 0x02b7 }
            java.lang.String r16 = ""
            com.mbridge.msdk.foundation.entity.CampaignEx$c r17 = r15.getRewardTemplateMode()     // Catch:{ Exception -> 0x02b7 }
            if (r17 == 0) goto L_0x0108
            com.mbridge.msdk.foundation.entity.CampaignEx$c r16 = r15.getRewardTemplateMode()     // Catch:{ Exception -> 0x00c4 }
            java.lang.String r16 = r16.e()     // Catch:{ Exception -> 0x00c4 }
        L_0x0108:
            r17 = r16
            r16 = r6
            com.mbridge.msdk.foundation.entity.CampaignEx$c r6 = r15.getRewardTemplateMode()     // Catch:{ Exception -> 0x0138 }
            r18 = r13
            r13 = 287(0x11f, float:4.02E-43)
            r3 = 94
            if (r0 == r3) goto L_0x011a
            if (r0 != r13) goto L_0x0184
        L_0x011a:
            boolean r20 = android.text.TextUtils.isEmpty(r17)     // Catch:{ Exception -> 0x0138 }
            if (r20 != 0) goto L_0x013e
            java.lang.String r13 = "cmpt=1"
            r3 = r17
            boolean r13 = r3.contains(r13)     // Catch:{ Exception -> 0x0138 }
            if (r13 != 0) goto L_0x013e
            boolean r3 = r1.a((int) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r15, (java.lang.String) r3)     // Catch:{ Exception -> 0x0138 }
            if (r3 != 0) goto L_0x013e
            java.lang.String r3 = "template is null or download is not ready"
        L_0x0132:
            r6 = r3
            r3 = r4
        L_0x0134:
            r21 = r8
            goto L_0x02ae
        L_0x0138:
            r0 = move-exception
            r3 = r4
        L_0x013a:
            r6 = r16
            goto L_0x02ce
        L_0x013e:
            boolean r3 = r1.b((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0138 }
            if (r3 == 0) goto L_0x0180
            boolean r3 = r14.o()     // Catch:{ Exception -> 0x0138 }
            if (r3 == 0) goto L_0x0150
            r14.t()     // Catch:{ Exception -> 0x0138 }
            java.lang.String r3 = "task is displayed"
            goto L_0x0132
        L_0x0150:
            boolean r3 = com.mbridge.msdk.foundation.tools.y0.a(r10)     // Catch:{ Exception -> 0x0138 }
            if (r3 == 0) goto L_0x0163
            boolean r3 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r6)     // Catch:{ Exception -> 0x0138 }
            if (r3 == 0) goto L_0x0160
            r4.add(r14)     // Catch:{ Exception -> 0x0138 }
            goto L_0x0176
        L_0x0160:
            java.lang.String r3 = "image list is downloading or fail"
            goto L_0x0182
        L_0x0163:
            int r3 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0138 }
            boolean r3 = a((com.mbridge.msdk.videocommon.download.a) r14, (int) r3, (boolean) r2)     // Catch:{ Exception -> 0x0138 }
            if (r3 == 0) goto L_0x017d
            boolean r3 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r6)     // Catch:{ Exception -> 0x0138 }
            if (r3 == 0) goto L_0x017d
            r4.add(r14)     // Catch:{ Exception -> 0x0138 }
        L_0x0176:
            r3 = r4
            r21 = r8
        L_0x0179:
            r6 = r16
            goto L_0x02ae
        L_0x017d:
            java.lang.String r3 = "video and image list is downloading or fail"
            goto L_0x0182
        L_0x0180:
            java.lang.String r3 = "endcard is downloading or fail"
        L_0x0182:
            r16 = r3
        L_0x0184:
            java.lang.String r3 = r14.f()     // Catch:{ Exception -> 0x0138 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0138 }
            int r10 = r14.j()     // Catch:{ Exception -> 0x0138 }
            r13 = 5
            if (r10 != r13) goto L_0x01ce
            boolean r10 = r14.o()     // Catch:{ Exception -> 0x0138 }
            if (r10 == 0) goto L_0x01a6
            r14.t()     // Catch:{ Exception -> 0x0138 }
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r3 = r1.g     // Catch:{ Exception -> 0x0138 }
            r3.remove(r12)     // Catch:{ Exception -> 0x0138 }
            int r11 = r11 + -1
            java.lang.String r3 = "task is displayed"
            goto L_0x0132
        L_0x01a6:
            if (r3 != 0) goto L_0x01ba
            r3 = 0
            r14.a((int) r3, (int) r3)     // Catch:{ Exception -> 0x0138 }
            r5 = 95
            if (r0 != r5) goto L_0x01b4
            r4.add(r14)     // Catch:{ Exception -> 0x0138 }
            goto L_0x0176
        L_0x01b4:
            java.lang.String r5 = "resource path is not effective"
            r3 = r4
            r6 = r5
            goto L_0x0134
        L_0x01ba:
            r3 = 0
            boolean r5 = r1.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0138 }
            if (r5 == 0) goto L_0x01cb
            boolean r5 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r6)     // Catch:{ Exception -> 0x0138 }
            if (r5 == 0) goto L_0x01cb
            r4.add(r14)     // Catch:{ Exception -> 0x0138 }
            goto L_0x0176
        L_0x01cb:
            monitor-exit(r7)     // Catch:{ all -> 0x00c1 }
            r0 = 0
            return r0
        L_0x01ce:
            r3 = 0
            com.mbridge.msdk.foundation.tools.q0 r13 = com.mbridge.msdk.foundation.tools.q0.a()     // Catch:{ Exception -> 0x0138 }
            java.lang.String r3 = "u_n_c_e_d"
            r17 = r4
            r4 = 1
            boolean r3 = r13.a((java.lang.String) r3, (boolean) r4)     // Catch:{ Exception -> 0x0277 }
            if (r3 != 0) goto L_0x0242
            long r21 = r14.i()     // Catch:{ Exception -> 0x021f }
            int r3 = r14.j()     // Catch:{ Exception -> 0x021f }
            if (r3 != r4) goto L_0x0226
            long r3 = r8 - r21
            r21 = r8
            long r8 = r1.i     // Catch:{ Exception -> 0x021f }
            r23 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 * r23
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x0228
            java.lang.String r3 = "download timeout"
            r14.c((java.lang.String) r3)     // Catch:{ Exception -> 0x021f }
            r14.b()     // Catch:{ Exception -> 0x021f }
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r3 = r1.g     // Catch:{ Exception -> 0x021f }
            r3.remove(r12)     // Catch:{ Exception -> 0x021f }
            int r11 = r11 + -1
            java.lang.String r3 = "video download time over dlct"
            r4 = 1
            if (r0 == r4) goto L_0x0212
            r4 = 94
            if (r0 != r4) goto L_0x020f
            goto L_0x0212
        L_0x020f:
            r16 = r3
            goto L_0x0228
        L_0x0212:
            r5 = r29
            r6 = r3
            r4 = r17
        L_0x0217:
            r13 = r18
            r8 = r21
            r3 = r31
            goto L_0x0042
        L_0x021f:
            r0 = move-exception
            r6 = r16
            r3 = r17
            goto L_0x02ce
        L_0x0226:
            r21 = r8
        L_0x0228:
            r3 = 4
            if (r10 == r3) goto L_0x0231
            r3 = 2
            if (r10 != r3) goto L_0x022f
            goto L_0x0231
        L_0x022f:
            r3 = 1
            goto L_0x0245
        L_0x0231:
            java.util.concurrent.CopyOnWriteArrayList<java.util.Map<java.lang.String, com.mbridge.msdk.videocommon.download.a>> r3 = r1.g     // Catch:{ Exception -> 0x021f }
            r3.remove(r12)     // Catch:{ Exception -> 0x021f }
            r14.b()     // Catch:{ Exception -> 0x021f }
            int r11 = r11 + -1
            java.lang.String r3 = "video download stop or pause"
        L_0x023d:
            r6 = r3
            r3 = r17
            goto L_0x02ae
        L_0x0242:
            r21 = r8
            r3 = r4
        L_0x0245:
            if (r10 != r3) goto L_0x0283
            boolean r3 = r14.o()     // Catch:{ Exception -> 0x0277 }
            if (r3 == 0) goto L_0x0250
            java.lang.String r3 = "video was displayed"
            goto L_0x023d
        L_0x0250:
            boolean r3 = com.mbridge.msdk.MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY     // Catch:{ Exception -> 0x0277 }
            if (r3 != 0) goto L_0x0283
            int r3 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0277 }
            boolean r3 = a((com.mbridge.msdk.videocommon.download.a) r14, (int) r3, (boolean) r2)     // Catch:{ Exception -> 0x0277 }
            if (r3 == 0) goto L_0x0274
            boolean r3 = r1.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0277 }
            if (r3 == 0) goto L_0x0274
            boolean r3 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r6)     // Catch:{ Exception -> 0x0277 }
            if (r3 == 0) goto L_0x0274
            r3 = r17
            r3.add(r14)     // Catch:{ Exception -> 0x0271 }
            goto L_0x0179
        L_0x0271:
            r0 = move-exception
            goto L_0x013a
        L_0x0274:
            r3 = r17
            goto L_0x027c
        L_0x0277:
            r0 = move-exception
            r3 = r17
            goto L_0x013a
        L_0x027c:
            java.lang.String r4 = "video or endcard or image list is downloading or fail"
            r16 = r4
        L_0x0280:
            r4 = 94
            goto L_0x0286
        L_0x0283:
            r3 = r17
            goto L_0x0280
        L_0x0286:
            if (r0 == r4) goto L_0x0293
            r4 = 287(0x11f, float:4.02E-43)
            if (r0 != r4) goto L_0x028d
            goto L_0x0293
        L_0x028d:
            r5 = r29
            r4 = r3
            r6 = r16
            goto L_0x0217
        L_0x0293:
            int r4 = r1.b((com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0271 }
            boolean r4 = a((com.mbridge.msdk.videocommon.download.a) r14, (int) r4, (boolean) r2)     // Catch:{ Exception -> 0x0271 }
            if (r4 == 0) goto L_0x02b3
            boolean r4 = r1.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0271 }
            if (r4 == 0) goto L_0x02b3
            boolean r4 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx.c) r6)     // Catch:{ Exception -> 0x0271 }
            if (r4 == 0) goto L_0x02b3
            r3.add(r14)     // Catch:{ Exception -> 0x0271 }
            goto L_0x0179
        L_0x02ae:
            r5 = r29
            r4 = r3
            goto L_0x0217
        L_0x02b3:
            java.lang.String r4 = "video or endcard or image list is downloading or fail"
        L_0x02b5:
            r6 = r4
            goto L_0x02ae
        L_0x02b7:
            r0 = move-exception
            r3 = r4
            r16 = r6
            goto L_0x02ce
        L_0x02bc:
            java.lang.String r4 = "task or task's campaign is NULL"
            goto L_0x02b5
        L_0x02bf:
            r3 = r4
            r16 = r6
            r21 = r8
            int r11 = r11 + 1
            r5 = r29
            r3 = r31
            goto L_0x002a
        L_0x02cc:
            r3 = r4
            goto L_0x02d1
        L_0x02ce:
            r0.printStackTrace()     // Catch:{ all -> 0x00c1 }
        L_0x02d1:
            monitor-exit(r7)     // Catch:{ all -> 0x00c1 }
            goto L_0x02d6
        L_0x02d3:
            monitor-exit(r7)     // Catch:{ all -> 0x00c1 }
            throw r0
        L_0x02d5:
            r3 = r4
        L_0x02d6:
            int r0 = r3.size()     // Catch:{ all -> 0x02e6 }
            if (r0 != 0) goto L_0x02f0
            r2 = r31
            if (r2 == 0) goto L_0x02f0
            java.lang.String r0 = "is_ready_fail_reason"
            r2.a(r0, r6)     // Catch:{ all -> 0x02e6 }
            goto L_0x02f0
        L_0x02e6:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = "UnitCacheCtroller"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
        L_0x02f0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.l.a(java.lang.String, int, boolean, java.util.List, boolean, com.mbridge.msdk.foundation.same.report.metrics.e):java.util.List");
    }

    private boolean b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !d(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
            o0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } else if (!y0.b(H5DownLoadManager.getInstance().getH5ResAddress(str)) && !y0.b(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str))) {
            return false;
        } else {
            return true;
        }
    }

    public void b(String str) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        k kVar;
        if (!this.q || (kVar = this.p) == null) {
            try {
                synchronized (this.g) {
                    if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.g) != null && copyOnWriteArrayList.size() > 0) {
                        Iterator<Map<String, a>> it2 = this.g.iterator();
                        while (it2.hasNext()) {
                            Map next = it2.next();
                            if (next != null) {
                                for (Map.Entry entry : next.entrySet()) {
                                    if (entry != null && TextUtils.equals((CharSequence) entry.getKey(), str)) {
                                        this.g.remove(next);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("UnitCacheCtroller", e2.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            kVar.c(str);
        }
    }

    public boolean a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = list.get(i2);
            if (campaignEx == null || !a(new a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, str, this.l), b(campaignEx), false) || !a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(a aVar, int i2) {
        long h2 = aVar.h();
        long e2 = aVar.e();
        if (TextUtils.isEmpty(aVar.d())) {
            o0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i2 == 0) {
            if (aVar.c() == null || TextUtils.isEmpty(aVar.c().getVideoUrlEncode())) {
                return false;
            }
            return true;
        } else if (e2 > 0 && h2 * 100 >= e2 * ((long) i2)) {
            if (i2 != 100 || aVar.j() == 5) {
                return true;
            }
            aVar.b();
            return false;
        }
        return false;
    }

    public static boolean a(a aVar, int i2, boolean z) {
        long h2 = aVar.h();
        long e2 = aVar.e();
        if (TextUtils.isEmpty(aVar.d())) {
            o0.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx c2 = aVar.c();
        if (c2 != null) {
            if (c2.getRsIgnoreCheckRule() != null && c2.getRsIgnoreCheckRule().size() > 0 && c2.getRsIgnoreCheckRule().contains(0)) {
                o0.c("UnitCacheCtroller", "Is not check video download status");
                return true;
            } else if (c2.getIsTimeoutCheckVideoStatus() == 1 && c2.getVideoCheckType() == 1) {
                return true;
            } else {
                if (z && c2.getVideoCheckType() == 1) {
                    if (i2 == 0) {
                        return true;
                    }
                    if (!(e2 == 0 && h2 == 0) && h2 >= ((long) (i2 / 100)) * e2) {
                        c2.setIsTimeoutCheckVideoStatus(1);
                        return true;
                    }
                }
            }
        }
        return a(aVar, i2);
    }

    private boolean a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                o0.c("UnitCacheCtroller", "Is not check endCard download status : " + str);
                return true;
            } else if ((!campaignEx.isDynamicView() || t0.l(str)) && !y0.a(str) && !b(str, campaignEx)) {
                return false;
            } else {
                return true;
            }
        } catch (Throwable th) {
            o0.b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    private boolean a(int i2, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) {
            if (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0) {
                o0.a("UnitCacheCtroller", "check template 下载情况：" + H5DownLoadManager.getInstance().getH5ResAddress(str));
                if (H5DownLoadManager.getInstance().getH5ResAddress(str) == null) {
                    return false;
                }
            }
            return true;
        }
        o0.c("UnitCacheCtroller", "Is not check template download status");
        return true;
    }

    public a a(int i2, boolean z) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.d();
        }
        try {
            return b(i2, z);
        } catch (Throwable th) {
            o0.b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public a a(String str) {
        k kVar;
        if (this.q && (kVar = this.p) != null) {
            return kVar.a(str);
        }
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.g;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                Iterator<Map<String, a>> it2 = this.g.iterator();
                while (it2.hasNext()) {
                    Map next = it2.next();
                    if (next != null && next.containsKey(str)) {
                        a aVar = (a) next.get(str);
                        return aVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }

    private boolean a(CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList) {
        try {
            Iterator<Map<String, a>> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                Map next = it2.next();
                if (next != null) {
                    for (Map.Entry value : next.entrySet()) {
                        if (((a) value.getValue()).j() == 1) {
                            return true;
                        }
                    }
                    continue;
                }
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private int a(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.setting.l lVar = this.n;
            if (lVar != null) {
                return lVar.C();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("UnitCacheCtroller", e2.getMessage());
            }
        }
        return 100;
    }
}
