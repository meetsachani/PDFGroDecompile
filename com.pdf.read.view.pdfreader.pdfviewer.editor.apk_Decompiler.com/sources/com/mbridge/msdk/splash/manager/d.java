package com.mbridge.msdk.splash.manager;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.splash.manager.g;
import com.mbridge.msdk.splash.view.MBSplashView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class d {
    private static int a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static e f5862b = e.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));

    public class a implements com.mbridge.msdk.videocommon.listener.a {
        final /* synthetic */ MBSplashView a;

        public a(MBSplashView mBSplashView) {
            this.a = mBSplashView;
        }

        public void a(String str) {
            this.a.setVideoReady(true);
        }

        public void a(String str, String str2) {
            this.a.setVideoReady(false);
        }
    }

    public class b implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ com.mbridge.msdk.splash.view.nativeview.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MBSplashView f5863b;

        public b(com.mbridge.msdk.splash.view.nativeview.a aVar, MBSplashView mBSplashView) {
            this.a = aVar;
            this.f5863b = mBSplashView;
        }

        public void onFailedLoad(String str, String str2) {
            com.mbridge.msdk.splash.view.nativeview.a aVar = this.a;
            if (aVar != null) {
                aVar.b();
            }
            MBSplashView mBSplashView = this.f5863b;
            if (mBSplashView != null) {
                mBSplashView.setImageReady(false);
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            com.mbridge.msdk.splash.view.nativeview.a aVar = this.a;
            if (aVar != null) {
                aVar.a();
            }
            MBSplashView mBSplashView = this.f5863b;
            if (mBSplashView != null) {
                mBSplashView.setImageReady(true);
            }
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {
        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008f, code lost:
        if ((r15.getTimestamp() + (r15.getPlct() * 1000)) < r7) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00cf, code lost:
        if ((r15.getTimestamp() + (r15.getPlct() * 1000)) < r7) goto L_0x00d1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.mbridge.msdk.foundation.entity.CampaignEx a(com.mbridge.msdk.splash.view.MBSplashView r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, int r23, boolean r24, boolean r25) {
        /*
            com.mbridge.msdk.foundation.db.e r0 = f5862b
            if (r0 != 0) goto L_0x0016
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            com.mbridge.msdk.foundation.db.g r0 = com.mbridge.msdk.foundation.db.g.a((android.content.Context) r0)
            com.mbridge.msdk.foundation.db.e r0 = com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) r0)
            f5862b = r0
        L_0x0016:
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.setting.g r0 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.DxDJysLV5r(r0)
            if (r0 != 0) goto L_0x0028
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.setting.g r0 = r0.a()
        L_0x0028:
            long r1 = r0.Z()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            long r5 = r0.a0()
            long r5 = r5 * r3
            r0 = r20
            a((long) r5, (java.lang.String) r0)
            com.mbridge.msdk.foundation.db.e r7 = f5862b
            int r11 = a
            boolean r8 = android.text.TextUtils.isEmpty(r21)
            r12 = r8 ^ 1
            r9 = 0
            r10 = 0
            r8 = r20
            java.util.List r7 = r7.a((java.lang.String) r8, (int) r9, (int) r10, (int) r11, (boolean) r12)
            r14 = 0
            if (r7 == 0) goto L_0x0116
            int r8 = r7.size()
            if (r8 <= 0) goto L_0x0116
            r8 = 0
            java.lang.Object r7 = r7.get(r8)
            r15 = r7
            com.mbridge.msdk.foundation.entity.CampaignEx r15 = (com.mbridge.msdk.foundation.entity.CampaignEx) r15
            java.lang.String r7 = r15.getAdZip()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x0071
            java.lang.String r7 = r15.getAdHtml()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x0071
            return r14
        L_0x0071:
            long r7 = java.lang.System.currentTimeMillis()
            long r9 = r7 - r1
            r11 = 0
            if (r24 != 0) goto L_0x00b9
            long r1 = r15.getPlct()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 <= 0) goto L_0x0091
            long r1 = r15.getPlct()
            long r1 = r1 * r3
            long r3 = r15.getTimestamp()
            long r3 = r3 + r1
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x00a1
        L_0x0091:
            long r1 = r15.getPlct()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 > 0) goto L_0x0116
            long r1 = r15.getTimestamp()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 < 0) goto L_0x0116
        L_0x00a1:
            r7 = r18
            r8 = r15
            r9 = r19
            r10 = r20
            r11 = r22
            r12 = r23
            r13 = r25
            boolean r0 = a((com.mbridge.msdk.splash.view.MBSplashView) r7, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r9, (java.lang.String) r10, (boolean) r11, (int) r12, (boolean) r13)
            if (r0 == 0) goto L_0x0116
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = a((com.mbridge.msdk.foundation.entity.CampaignEx) r15)
            goto L_0x0116
        L_0x00b9:
            long r16 = r15.getPlct()
            int r13 = (r16 > r11 ? 1 : (r16 == r11 ? 0 : -1))
            if (r13 <= 0) goto L_0x00d1
            long r16 = r15.getPlct()
            long r16 = r16 * r3
            long r3 = r15.getTimestamp()
            long r3 = r3 + r16
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x00e1
        L_0x00d1:
            long r3 = r15.getPlct()
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r3 > 0) goto L_0x00f9
            long r3 = r15.getTimestamp()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 < 0) goto L_0x00f9
        L_0x00e1:
            r7 = r18
            r8 = r15
            r9 = r19
            r10 = r20
            r11 = r22
            r12 = r23
            r13 = r25
            boolean r0 = a((com.mbridge.msdk.splash.view.MBSplashView) r7, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r9, (java.lang.String) r10, (boolean) r11, (int) r12, (boolean) r13)
            if (r0 == 0) goto L_0x0116
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = a((com.mbridge.msdk.foundation.entity.CampaignEx) r15)
            goto L_0x0116
        L_0x00f9:
            r7 = r18
            r8 = r15
            r9 = r19
            r10 = r20
            r11 = r22
            r12 = r23
            r13 = r25
            boolean r0 = a((com.mbridge.msdk.splash.view.MBSplashView) r7, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r9, (java.lang.String) r10, (boolean) r11, (int) r12, (boolean) r13)
            if (r0 == 0) goto L_0x0116
            boolean r0 = r15.isSpareOffer(r1, r5)
            if (r0 == 0) goto L_0x0116
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = a((com.mbridge.msdk.foundation.entity.CampaignEx) r15)
        L_0x0116:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.d.a(com.mbridge.msdk.splash.view.MBSplashView, java.lang.String, java.lang.String, java.lang.String, boolean, int, boolean, boolean):com.mbridge.msdk.foundation.entity.CampaignEx");
    }

    public static void b(String str) {
        if (f5862b == null) {
            f5862b = e.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        f5862b.a(str, 0, a);
    }

    private static CampaignEx a(CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) || (!TextUtils.isEmpty(campaignEx.getAdHtml()) && campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx.setHasMBTplMark(true);
            campaignEx.setIsMraid(false);
        } else {
            campaignEx.setHasMBTplMark(false);
            campaignEx.setIsMraid(true);
        }
        return campaignEx;
    }

    public static boolean a(MBSplashView mBSplashView, CampaignEx campaignEx, String str, String str2, boolean z, int i, boolean z2) {
        boolean z3;
        MBSplashView mBSplashView2 = mBSplashView;
        String str3 = str2;
        if (campaignEx == null) {
            return false;
        }
        mBSplashView.clearResState();
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            boolean z4 = mBSplashView.isVideoReady() || com.mbridge.msdk.videocommon.download.b.getInstance().b(297, str3, campaignEx.isBidCampaign());
            if (!z4) {
                a(mBSplashView, campaignEx, str3);
            } else {
                mBSplashView.setVideoReady(true);
            }
            z3 = z4;
        } else {
            z3 = true;
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) && !mBSplashView.isH5Ready()) {
            String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getAdZip());
            if (TextUtils.isEmpty(h5ResAddress)) {
                z3 = false;
            } else if (!z2) {
                a(mBSplashView, h5ResAddress, campaignEx, str, str2, z, i);
            }
        }
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && !TextUtils.isEmpty(campaignEx.getAdHtml()) && !mBSplashView.isH5Ready()) {
            String a2 = a(campaignEx.getAdHtml());
            if (TextUtils.isEmpty(a2)) {
                z3 = false;
            } else if (!z2) {
                a(mBSplashView, a2, campaignEx, str, str2, z, i);
            }
        }
        if (campaignEx.isDynamicView()) {
            if (TextUtils.isEmpty(campaignEx.getImageUrl()) || mBSplashView.isImageReady()) {
                return false;
            }
            if (!com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).c(campaignEx.getImageUrl())) {
                a(mBSplashView, campaignEx, (com.mbridge.msdk.splash.view.nativeview.a) null);
            } else {
                mBSplashView.setImageReady(true);
                return true;
            }
        }
        return z3;
    }

    private static void a(MBSplashView mBSplashView, CampaignEx campaignEx, String str) {
        a aVar = new a(mBSplashView);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(com.mbridge.msdk.foundation.controller.c.m().d(), str, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, 297, (com.mbridge.msdk.videocommon.listener.a) aVar);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(297, str, campaignEx.isBidCampaign())) {
            com.mbridge.msdk.videocommon.download.b.getInstance().load(str);
        } else {
            mBSplashView.setVideoReady(true);
        }
    }

    public static void a(MBSplashView mBSplashView, CampaignEx campaignEx, com.mbridge.msdk.splash.view.nativeview.a aVar) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getImageUrl(), new b(aVar, mBSplashView));
        if (!TextUtils.isEmpty(campaignEx.getIconUrl())) {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getIconUrl(), new c());
        }
    }

    private static void a(MBSplashView mBSplashView, String str, CampaignEx campaignEx, String str2, String str3, boolean z, int i) {
        g.d dVar = new g.d();
        dVar.c(str3);
        dVar.b(str2);
        dVar.a(campaignEx);
        dVar.a(str);
        dVar.a(z);
        dVar.a(i);
        g.a().a(mBSplashView, dVar, (g.c) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        r2.getMessage();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String a(java.lang.String r2) {
        /*
            java.lang.String r0 = "file:///"
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x001e }
            r1.<init>(r2)     // Catch:{ all -> 0x001e }
            boolean r2 = r1.exists()     // Catch:{ all -> 0x001e }
            if (r2 == 0) goto L_0x0024
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x001e }
            r2.<init>(r0)     // Catch:{ all -> 0x001e }
            java.lang.String r0 = r1.getAbsolutePath()     // Catch:{ all -> 0x001e }
            r2.append(r0)     // Catch:{ all -> 0x001e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x001e }
            goto L_0x0026
        L_0x001e:
            r2 = move-exception
            throw r2     // Catch:{ Exception -> 0x0020 }
        L_0x0020:
            r2 = move-exception
            r2.getMessage()
        L_0x0024:
            java.lang.String r2 = ""
        L_0x0026:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.d.a(java.lang.String):java.lang.String");
    }

    public static boolean a(MBSplashView mBSplashView, CampaignEx campaignEx) {
        if (mBSplashView == null) {
            return false;
        }
        boolean isVideoReady = !TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) ? mBSplashView.isVideoReady() : true;
        if (isVideoReady && !TextUtils.isEmpty(campaignEx.getAdZip())) {
            isVideoReady = mBSplashView.isH5Ready();
        }
        if (isVideoReady && TextUtils.isEmpty(campaignEx.getAdZip()) && !TextUtils.isEmpty(campaignEx.getAdHtml())) {
            isVideoReady = mBSplashView.isH5Ready();
        }
        if (TextUtils.isEmpty(campaignEx.getAdZip()) && TextUtils.isEmpty(campaignEx.getAdHtml())) {
            isVideoReady = false;
        }
        if (!campaignEx.isDynamicView()) {
            return isVideoReady;
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            return mBSplashView.isImageReady();
        }
        return false;
    }

    public static void a(CampaignEx campaignEx, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        if (f5862b == null) {
            f5862b = e.a((f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        f5862b.a((List<CampaignEx>) arrayList, str);
    }

    public static void a(long j, String str) {
        if (f5862b == null) {
            f5862b = e.a((f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        f5862b.a(j, str);
    }
}
