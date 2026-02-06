package com.mbridge.msdk.mbbanner.common.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.out.MBridgeIds;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class b {
    /* access modifiers changed from: private */
    public static final String n = "b";
    /* access modifiers changed from: private */
    public Context a;

    /* renamed from: b  reason: collision with root package name */
    private int f5681b = 0;
    private com.mbridge.msdk.mbbanner.common.data.b c;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.mbbanner.common.util.a d;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.mbbanner.common.listener.b e;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.mbbanner.common.listener.d f;
    /* access modifiers changed from: private */
    public volatile boolean g = false;
    private Timer h = new Timer();
    private volatile List<String> i = new ArrayList();
    private volatile boolean j = false;
    private volatile boolean k = false;
    private volatile boolean l = false;
    private String m = "";

    public class a extends TimerTask {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5682b;

        public a(String str, CampaignEx campaignEx) {
            this.a = str;
            this.f5682b = campaignEx;
        }

        public void run() {
            if (!b.this.g) {
                boolean unused = b.this.g = true;
                b.this.a(this.a, -1, "", false, this.f5682b);
            }
        }
    }

    public class c extends c.a {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5683b;
        final /* synthetic */ Context c;

        public c(String str, CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.a = str;
            this.f5683b = campaignEx;
            this.c = context;
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            if (!TextUtils.isEmpty(str)) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.a);
                cVar.a(str, eVar);
                com.mbridge.msdk.mbbanner.common.report.a.a(str, cVar, this.f5683b, this.c, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ CampaignUnit a;

        public d(CampaignUnit campaignUnit) {
            this.a = campaignUnit;
        }

        public void run() {
            o0.c(b.n, "在单独子线程保存数据库 开始");
            j.a((f) g.a(b.this.a)).a();
            CampaignUnit campaignUnit = this.a;
            if (!(campaignUnit == null || campaignUnit.getAds() == null || this.a.getAds().size() <= 0)) {
                BannerUtils.uisList(b.this.a, this.a.getAds());
            }
            o0.c(b.n, "在单独子线程保存数据库 完成");
        }
    }

    public static class e implements com.mbridge.msdk.foundation.same.image.c {
        private b a;

        /* renamed from: b  reason: collision with root package name */
        private String f5685b;
        private CampaignEx c;

        public e(b bVar, String str, CampaignEx campaignEx) {
            this.a = bVar;
            this.f5685b = str;
            this.c = campaignEx;
        }

        public void onFailedLoad(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                o0.c(b.n, "DownloadImageListener campaign image fail");
            }
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.f5685b, 1, str2, false, this.c);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.f5685b, this.c.getCurrentLocalRid());
                a2.a(this.c);
                a2.e(10);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                a2.e(10);
                eVar.a("resource_type", 10);
                eVar.a("result", 3);
                eVar.a("url", str2);
                com.mbridge.msdk.mbbanner.common.report.a.a("m_download_end", a2, eVar);
            } catch (Throwable th) {
                o0.b(b.n, th.getMessage());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (MBridgeConstans.DEBUG) {
                o0.c(b.n, "DownloadImageListener campaign image success");
            }
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.f5685b, 1, str, true, this.c);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(this.f5685b, this.c.getCurrentLocalRid());
                a2.a(this.c);
                a2.e(10);
                a2.e(10);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("resource_type", 10);
                eVar.a("result", 1);
                eVar.a("url", str);
                com.mbridge.msdk.mbbanner.common.report.a.a("m_download_end", a2, eVar);
            } catch (Throwable th) {
                o0.b(b.n, th.getMessage());
            }
        }
    }

    public b(Context context, com.mbridge.msdk.mbbanner.common.data.b bVar, com.mbridge.msdk.mbbanner.common.listener.b bVar2, com.mbridge.msdk.mbbanner.common.util.a aVar) {
        this.a = context.getApplicationContext();
        this.c = bVar;
        this.e = bVar2;
        this.d = aVar;
    }

    private void b(String str, List<CampaignEx> list) {
        if (list != null && !list.isEmpty()) {
            for (CampaignEx next : list) {
                if (!TextUtils.isEmpty(next.getImageUrl())) {
                    this.i.add(next.getImageUrl());
                    com.mbridge.msdk.foundation.same.image.b.a(this.a).a(next.getImageUrl(), new e(this, str, next));
                    com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(str, next.getCurrentLocalRid());
                    a2.a(next);
                    a2.e(10);
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("resource_type", 10);
                    com.mbridge.msdk.mbbanner.common.report.a.a("m_download_start", a2, eVar);
                }
            }
        }
    }

    private void a(String str, int i2) {
        if (this.l) {
            return;
        }
        if ((this.j || this.k) && this.i.size() == 0) {
            o0.c(n, "在子线程处理业务逻辑 完成");
            this.g = true;
            this.l = true;
            this.h.cancel();
            this.d.a(this.e, str, i2);
            this.f.a(str);
        }
    }

    private void a(String str, CampaignEx campaignEx) {
        String str2 = n;
        o0.c(str2, "在子线程处理业务逻辑 完成");
        o0.c(str2, "downloadResource--> Fail");
        this.g = true;
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880027);
        MBridgeIds mBridgeIds = new MBridgeIds();
        mBridgeIds.setUnitId(str);
        bVar.a(mBridgeIds);
        bVar.b(this.c.a());
        bVar.a(campaignEx);
        this.d.b(this.e, bVar);
        this.f.a(str);
    }

    /* renamed from: com.mbridge.msdk.mbbanner.common.manager.b$b  reason: collision with other inner class name */
    public class C0187b extends com.mbridge.msdk.mbbanner.common.response.a {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a c;

        public C0187b(com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.c = aVar;
        }

        public void a(CampaignUnit campaignUnit) {
            try {
                o0.c(b.n, "requestCampaign--> Succeed");
                campaignUnit.setLocalRequestId(this.c.b());
                b.this.d.a(b.this.e, campaignUnit, this.unitId);
                b.this.a(this.unitId, this.c.b(), campaignUnit);
            } catch (Exception e) {
                String a = b.n;
                o0.c(a, "requestCampaign--> Fail with exception = " + e.getMessage());
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880000);
                bVar.a(new MBridgeIds(this.placementId, this.unitId));
                bVar.b(this.c.b());
                bVar.a((campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().isEmpty()) ? null : campaignUnit.getAds().get(0));
                bVar.a((Throwable) e);
                b.this.d.a(b.this.e, bVar);
                b.this.f.a(this.unitId);
            }
        }

        public void a(int i, String str) {
            String a = b.n;
            o0.c(a, "requestCampaign--> Fail errorCode:" + i + " msg:" + str);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
            bVar.c(i + "#" + str);
            bVar.a(new MBridgeIds(this.placementId, this.unitId));
            bVar.b(this.c.b());
            b.this.d.a(b.this.e, bVar);
            b.this.f.a(this.unitId);
        }
    }

    private void b(String str, String str2, CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(str2)) {
            a(str, 3, str2, true, campaignEx);
        }
    }

    private String b() {
        return this.c.d();
    }

    private void b(String str) {
        this.c.b(str);
    }

    public void a(String str, int i2, String str2, boolean z, CampaignEx campaignEx) {
        if (!z) {
            if (i2 == -1) {
                String str3 = n;
                o0.b(str3, " unitId =" + str + " --> time out!");
            }
            this.h.cancel();
            a(str, campaignEx);
        } else if (i2 == 1) {
            o0.c(n, "downloadResource--> Success Image");
            synchronized (this) {
                try {
                    this.i.remove(str2);
                    if (this.i.size() == 0) {
                        a(str, i2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i2 == 2) {
            o0.c(n, "downloadResource--> Success banner_html");
            this.k = true;
            a(str, i2);
        } else if (i2 == 3) {
            o0.c(n, "downloadResource--> Success banner_url");
            this.j = true;
            a(str, i2);
        }
    }

    private void a(String str, int i2, CampaignEx campaignEx) {
        this.h.schedule(new a(str, campaignEx), (long) i2);
    }

    public void a(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.d dVar) {
        boolean z;
        String str3 = str;
        String str4 = str2;
        try {
            o0.c(n, "requestCampaign--> started");
            this.f = dVar;
            C0187b bVar = new C0187b(aVar);
            bVar.setUnitId(str4);
            bVar.setPlacementId(str3);
            bVar.setAdType(296);
            com.mbridge.msdk.mbbanner.common.request.a aVar2 = new com.mbridge.msdk.mbbanner.common.request.a(this.a);
            this.f5681b = a(str4);
            com.mbridge.msdk.foundation.same.net.wrapper.e a2 = com.mbridge.msdk.mbbanner.common.data.c.a(false, this.a, str2, b(), this.f5681b, aVar);
            String d2 = t0.d(str2);
            if (!TextUtils.isEmpty(d2)) {
                a2.a(com.mbridge.msdk.foundation.same.report.j.f5602b, d2);
            }
            String a3 = aVar.a();
            if (!TextUtils.isEmpty(a3)) {
                bVar.a(a3);
                z = true;
            } else {
                z = false;
            }
            this.d.a(z);
            aVar2.choiceV3OrV5BySetting(1, a2, bVar, a3, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        } catch (Exception e2) {
            o0.b(n, e2.getMessage());
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880002);
            bVar2.a(new MBridgeIds(str3, str4));
            this.d.a(this.e, bVar2);
            this.f.a(str4);
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, String str2, CampaignUnit campaignUnit) {
        com.mbridge.msdk.foundation.error.b bVar;
        CampaignEx campaignEx;
        if (campaignUnit == null) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880003);
            MBridgeIds mBridgeIds = new MBridgeIds();
            mBridgeIds.setUnitId(str);
            bVar2.a(mBridgeIds);
            bVar2.b(str2);
            this.d.a(this.e, bVar2);
            this.f.a(str);
            return;
        }
        List<CampaignEx> a2 = a(str, campaignUnit);
        a(campaignUnit);
        int i2 = 0;
        if (a2 == null || a2.size() == 0) {
            o0.c(n, "tryDownloadOnLoadSuccess 返回的campaign 没有符合下载规则的");
            if (this.m.contains("INSTALLED")) {
                bVar = new com.mbridge.msdk.foundation.error.b(880021, "APP ALREADY INSTALLED");
            } else {
                bVar = new com.mbridge.msdk.foundation.error.b(880003);
            }
            MBridgeIds mBridgeIds2 = new MBridgeIds();
            mBridgeIds2.setUnitId(str);
            bVar.a(mBridgeIds2);
            bVar.b(str2);
            if (!(campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0 || (campaignEx = campaignUnit.getAds().get(0)) == null)) {
                bVar.a(campaignEx);
            }
            this.d.a(this.e, bVar);
            this.f.a(str);
            return;
        }
        o0.c(n, "在子线程处理业务逻辑 开始");
        CampaignEx campaignEx2 = a2.get(0);
        a(str, 60000, campaignEx2);
        b(campaignUnit.getSessionId());
        a(str, a2);
        String trim = campaignEx2.getBannerUrl().trim();
        if (!TextUtils.isEmpty(trim)) {
            b(str, trim, campaignEx2);
            if (a2.size() > 0) {
                while (i2 < a2.size()) {
                    a2.get(i2).setBannerUrl(campaignEx2.getBannerUrl());
                    a2.get(i2).setHasMBTplMark(true);
                    i2++;
                }
            }
        } else {
            String trim2 = campaignEx2.getBannerHtml().trim();
            if (!TextUtils.isEmpty(trim2)) {
                String a3 = a(str, trim2, campaignEx2);
                if (a2.size() > 0) {
                    while (i2 < a2.size()) {
                        a2.get(i2).setBannerHtml(a3);
                        a2.get(i2).setHasMBTplMark(trim2.contains("<MBTPLMARK>"));
                        i2++;
                    }
                }
            } else {
                this.k = true;
                this.j = true;
            }
        }
        b(str, a2);
    }

    private List<CampaignEx> a(String str, CampaignUnit campaignUnit) {
        ArrayList arrayList = new ArrayList();
        if (campaignUnit != null) {
            try {
                if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    String str2 = n;
                    o0.c(str2, "getNeedShowList 总共返回的campaign有：" + ads.size());
                    w.a(ads);
                    for (int i2 = 0; i2 < ads.size(); i2++) {
                        CampaignEx campaignEx = ads.get(i2);
                        if (!(campaignEx == null || campaignEx.getOfferType() == 99)) {
                            if (TextUtils.isEmpty(campaignEx.getBannerUrl()) && TextUtils.isEmpty(campaignEx.getBannerHtml())) {
                                if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                                }
                            }
                            if (t0.c(campaignEx)) {
                                campaignEx.setRtinsType(t0.c(this.a, campaignEx.getPackageName()) ? 1 : 2);
                            }
                            if (com.mbridge.msdk.foundation.same.c.b(this.a, campaignEx)) {
                                arrayList.add(campaignEx);
                            } else {
                                t0.a(str, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                                this.m = "APP ALREADY INSTALLED";
                            }
                            a(campaignEx, this.a, (com.mbridge.msdk.foundation.same.report.metrics.c) null, str, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
                        }
                    }
                    String str3 = n;
                    o0.c(str3, "getNeedShowList 返回有以下带有视频素材的campaign：" + arrayList.size());
                }
            } catch (Exception e2) {
                o0.b(n, e2.getMessage());
            }
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, context, cVar, new c(str, campaignEx, context, aVar));
        } catch (Exception e2) {
            o0.b(n, e2.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0068 A[SYNTHETIC, Splitter:B:24:0x0068] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a7 A[SYNTHETIC, Splitter:B:37:0x00a7] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.lang.String r14, java.lang.String r15, com.mbridge.msdk.foundation.entity.CampaignEx r16) {
        /*
            r13 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x00b7
            r2 = 0
            com.mbridge.msdk.foundation.same.directory.c r0 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML     // Catch:{ Exception -> 0x0029 }
            java.lang.String r0 = com.mbridge.msdk.foundation.same.directory.e.b(r0)     // Catch:{ Exception -> 0x0029 }
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.z0.b(r15)     // Catch:{ Exception -> 0x0029 }
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r3)     // Catch:{ Exception -> 0x0029 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0029 }
            if (r4 == 0) goto L_0x002b
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0029 }
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch:{ Exception -> 0x0029 }
            goto L_0x002b
        L_0x0026:
            r0 = move-exception
            goto L_0x00a3
        L_0x0029:
            r0 = move-exception
            goto L_0x005d
        L_0x002b:
            java.lang.String r4 = ".html"
            java.lang.String r3 = r3.concat(r4)     // Catch:{ Exception -> 0x0029 }
            java.io.File r4 = new java.io.File     // Catch:{ Exception -> 0x0029 }
            r4.<init>(r0, r3)     // Catch:{ Exception -> 0x0029 }
            android.net.Uri r0 = android.net.Uri.parse(r15)     // Catch:{ Exception -> 0x0029 }
            r0.getPath()     // Catch:{ Exception -> 0x0029 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0029 }
            r3.<init>(r4)     // Catch:{ Exception -> 0x0029 }
            byte[] r0 = r15.getBytes()     // Catch:{ Exception -> 0x0058, all -> 0x0056 }
            r3.write(r0)     // Catch:{ Exception -> 0x0058, all -> 0x0056 }
            r3.flush()     // Catch:{ Exception -> 0x0058, all -> 0x0056 }
            java.lang.String r1 = r4.getAbsolutePath()     // Catch:{ Exception -> 0x0058, all -> 0x0056 }
            r3.close()     // Catch:{ Exception -> 0x0054 }
            goto L_0x0075
        L_0x0054:
            r0 = move-exception
            goto L_0x006c
        L_0x0056:
            r0 = move-exception
            goto L_0x005a
        L_0x0058:
            r0 = move-exception
            goto L_0x005c
        L_0x005a:
            r1 = r0
            goto L_0x00a5
        L_0x005c:
            r2 = r3
        L_0x005d:
            java.lang.String r3 = n     // Catch:{ all -> 0x0026 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0026 }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)     // Catch:{ all -> 0x0026 }
            if (r2 == 0) goto L_0x0075
            r2.close()     // Catch:{ Exception -> 0x0054 }
            goto L_0x0075
        L_0x006c:
            java.lang.String r2 = n
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
        L_0x0075:
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L_0x0098
            boolean r2 = r0.isFile()
            if (r2 == 0) goto L_0x0098
            boolean r0 = r0.canRead()
            if (r0 != 0) goto L_0x008d
            goto L_0x0098
        L_0x008d:
            r4 = 2
            r6 = 1
            r2 = r13
            r3 = r14
            r5 = r15
            r7 = r16
            r2.a((java.lang.String) r3, (int) r4, (java.lang.String) r5, (boolean) r6, (com.mbridge.msdk.foundation.entity.CampaignEx) r7)
            goto L_0x00b7
        L_0x0098:
            r9 = 2
            r11 = 0
            r7 = r13
            r8 = r14
            r10 = r15
            r12 = r16
            r7.a((java.lang.String) r8, (int) r9, (java.lang.String) r10, (boolean) r11, (com.mbridge.msdk.foundation.entity.CampaignEx) r12)
            goto L_0x00b7
        L_0x00a3:
            r1 = r0
            r3 = r2
        L_0x00a5:
            if (r3 == 0) goto L_0x00b6
            r3.close()     // Catch:{ Exception -> 0x00ab }
            goto L_0x00b6
        L_0x00ab:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = n
            java.lang.String r2 = r2.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r2)
        L_0x00b6:
            throw r1
        L_0x00b7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.manager.b.a(java.lang.String, java.lang.String, com.mbridge.msdk.foundation.entity.CampaignEx):java.lang.String");
    }

    private void a(CampaignUnit campaignUnit) {
        new Thread(new d(campaignUnit)).start();
    }

    private int a(String str) {
        try {
            int c2 = this.c.c();
            if (c2 > this.c.b()) {
                return 0;
            }
            return c2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private void a(String str, List<CampaignEx> list) {
        int i2 = this.f5681b;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    i2 += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (i2 > this.c.b()) {
            o0.c(n, "saveNextOffset 重置offset为0");
            i2 = 0;
        }
        String str2 = n;
        o0.c(str2, "saveNextOffset 算出 下次的offset是:" + i2);
        if (y0.b(str)) {
            this.c.a(i2);
        }
    }
}
