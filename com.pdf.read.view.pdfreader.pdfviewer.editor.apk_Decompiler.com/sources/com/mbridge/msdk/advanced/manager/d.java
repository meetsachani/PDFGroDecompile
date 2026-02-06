package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class d {
    private static String a = "ResManager";

    /* renamed from: b  reason: collision with root package name */
    private static int f5417b = 1;
    public static e c = e.a((f) g.a(c.m().d()));

    public class b implements Runnable {
        final /* synthetic */ MBNativeAdvancedWebview a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5419b;

        public b(MBNativeAdvancedWebview mBNativeAdvancedWebview, String str) {
            this.a = mBNativeAdvancedWebview;
            this.f5419b = str;
        }

        public void run() {
            this.a.loadUrl(this.f5419b);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0075, code lost:
        if ((r12.getTimestamp() + (r12.getPlct() * 1000)) < r0) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00de, code lost:
        if ((r12.getTimestamp() + (r12.getPlct() * 1000)) < r0) goto L_0x00e0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.mbridge.msdk.foundation.entity.CampaignEx a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, boolean r25, boolean r26) {
        /*
            r6 = r20
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.setting.g r0 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.DxDJysLV5r(r0)
            if (r0 != 0) goto L_0x0014
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.setting.g r0 = r0.a()
        L_0x0014:
            long r1 = r0.Z()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r7 = r1 * r3
            long r0 = r0.a0()
            long r9 = r0 * r3
            r5 = r22
            a((long) r9, (java.lang.String) r5)
            java.util.List r0 = a((java.lang.String) r22, (java.lang.String) r23)
            r11 = 0
            if (r0 == 0) goto L_0x0143
            int r1 = r0.size()
            if (r1 <= 0) goto L_0x0143
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            r12 = r0
            com.mbridge.msdk.foundation.entity.CampaignEx r12 = (com.mbridge.msdk.foundation.entity.CampaignEx) r12
            java.lang.String r0 = r12.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0051
            java.lang.String r0 = r12.getAdHtml()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0051
            return r11
        L_0x0051:
            long r0 = java.lang.System.currentTimeMillis()
            long r13 = r0 - r7
            r15 = 8
            java.lang.String r2 = "cache campain is picked:"
            r16 = 0
            if (r25 != 0) goto L_0x00c8
            long r18 = r12.getPlct()
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 <= 0) goto L_0x0077
            long r18 = r12.getPlct()
            long r18 = r18 * r3
            long r3 = r12.getTimestamp()
            long r3 = r3 + r18
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x0087
        L_0x0077:
            long r0 = r12.getPlct()
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 > 0) goto L_0x00b4
            long r0 = r12.getTimestamp()
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x00b4
        L_0x0087:
            r0 = r20
            r1 = r12
            r6 = r2
            r2 = r21
            r3 = r22
            r4 = r24
            r5 = r26
            boolean r0 = a((com.mbridge.msdk.advanced.view.MBNativeAdvancedView) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r1, (java.lang.String) r2, (java.lang.String) r3, (int) r4, (boolean) r5)
            if (r0 == 0) goto L_0x0143
            java.lang.String r0 = a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r2 = r12.getAppName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = a((com.mbridge.msdk.foundation.entity.CampaignEx) r12)
            goto L_0x0143
        L_0x00b4:
            java.lang.String r0 = a
            java.lang.String r1 = "========已经超了缓存时间"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r1)
            boolean r0 = r12.isSpareOffer(r7, r9)
            if (r0 != 0) goto L_0x0143
            if (r6 == 0) goto L_0x0143
            r6.setVisibility(r15)
            goto L_0x0143
        L_0x00c8:
            long r18 = r12.getPlct()
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 <= 0) goto L_0x00e0
            long r18 = r12.getPlct()
            long r18 = r18 * r3
            long r3 = r12.getTimestamp()
            long r3 = r3 + r18
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x00f0
        L_0x00e0:
            long r0 = r12.getPlct()
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 > 0) goto L_0x011c
            long r0 = r12.getTimestamp()
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 < 0) goto L_0x011c
        L_0x00f0:
            r0 = r20
            r1 = r12
            r6 = r2
            r2 = r21
            r3 = r22
            r4 = r24
            r5 = r26
            boolean r0 = a((com.mbridge.msdk.advanced.view.MBNativeAdvancedView) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r1, (java.lang.String) r2, (java.lang.String) r3, (int) r4, (boolean) r5)
            if (r0 == 0) goto L_0x0143
            java.lang.String r0 = a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            java.lang.String r2 = r12.getAppName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = a((com.mbridge.msdk.foundation.entity.CampaignEx) r12)
            goto L_0x0143
        L_0x011c:
            r0 = r20
            r1 = r12
            r2 = r21
            r3 = r22
            r4 = r24
            r5 = r26
            boolean r0 = a((com.mbridge.msdk.advanced.view.MBNativeAdvancedView) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r1, (java.lang.String) r2, (java.lang.String) r3, (int) r4, (boolean) r5)
            if (r0 == 0) goto L_0x0138
            boolean r0 = r12.isSpareOffer(r7, r9)
            if (r0 == 0) goto L_0x0138
            com.mbridge.msdk.foundation.entity.CampaignEx r11 = a((com.mbridge.msdk.foundation.entity.CampaignEx) r12)
            goto L_0x0143
        L_0x0138:
            boolean r0 = r12.isSpareOffer(r7, r9)
            if (r0 != 0) goto L_0x0143
            if (r6 == 0) goto L_0x0143
            r6.setVisibility(r15)
        L_0x0143:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.d.a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView, java.lang.String, java.lang.String, java.lang.String, int, boolean, boolean):com.mbridge.msdk.foundation.entity.CampaignEx");
    }

    public static void b(String str) {
        if (c == null) {
            c = e.a((f) g.a(c.m().d()));
        }
        c.a(str, 0, f5417b);
    }

    public class a extends com.mbridge.msdk.mbsignalcommon.listener.b {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5418b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ MBNativeAdvancedView d;
        final /* synthetic */ long e;

        public a(String str, String str2, CampaignEx campaignEx, MBNativeAdvancedView mBNativeAdvancedView, long j) {
            this.a = str;
            this.f5418b = str2;
            this.c = campaignEx;
            this.d = mBNativeAdvancedView;
            this.e = j;
        }

        public void a(WebView webView, int i) {
            super.a(webView, i);
            if (i == 1) {
                com.mbridge.msdk.advanced.common.c.a(this.a + this.f5418b + this.c.getRequestId(), true);
                this.d.setH5Ready(true);
                o0.a("WindVaneWebView", "======渲染成功：ready");
                com.mbridge.msdk.advanced.report.a.a(c.m().d(), this.c, this.f5418b, "", this.e, 1);
                return;
            }
            this.d.setH5Ready(false);
            o0.a("WindVaneWebView", "======渲染失败");
            com.mbridge.msdk.advanced.report.a.a(c.m().d(), this.c, this.f5418b, "readyState 2", this.e, 3);
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            this.d.setH5Ready(false);
            o0.a("WindVaneWebView", "======渲染失败");
            com.mbridge.msdk.advanced.report.a.a(c.m().d(), this.c, this.f5418b, OooOOO0.SJowARcXwM("error code:", i, str), this.e, 3);
        }

        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            this.d.setH5Ready(false);
            o0.a("WindVaneWebView", "======渲染失败");
            Context d2 = c.m().d();
            CampaignEx campaignEx = this.c;
            String str = this.f5418b;
            com.mbridge.msdk.advanced.report.a.a(d2, campaignEx, str, "error url:" + sslError.getUrl(), this.e, 3);
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            if (!this.c.isHasMBTplMark()) {
                com.mbridge.msdk.advanced.common.c.a(this.a + this.f5418b + this.c.getRequestId(), true);
                this.d.setH5Ready(true);
                o0.a("WindVaneWebView", "======渲染成功：finish");
                com.mbridge.msdk.advanced.report.a.a(c.m().d(), this.c, this.f5418b, "", this.e, 1);
            }
            com.mbridge.msdk.advanced.signal.a.a(webView);
        }
    }

    private static List<CampaignEx> a(String str, String str2) {
        if (c == null) {
            c = e.a((f) g.a(c.m().d()));
        }
        return c.b(str, 0, 0, f5417b);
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

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0095, code lost:
        if (r16 == false) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView r11, com.mbridge.msdk.foundation.entity.CampaignEx r12, java.lang.String r13, java.lang.String r14, int r15, boolean r16) {
        /*
            r6 = r11
            r7 = 0
            if (r12 == 0) goto L_0x00ef
            r11.clearResState()
            java.lang.String r0 = r12.getVideoUrlEncode()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r8 = 1
            if (r0 != 0) goto L_0x0028
            com.mbridge.msdk.videocommon.download.b r0 = com.mbridge.msdk.videocommon.download.b.getInstance()
            boolean r1 = r12.isBidCampaign()
            r2 = 298(0x12a, float:4.18E-43)
            r9 = r14
            boolean r0 = r0.b(r2, r14, r1)
            if (r0 == 0) goto L_0x0026
            r11.setVideoReady(r8)
        L_0x0026:
            r10 = r0
            goto L_0x002d
        L_0x0028:
            r9 = r14
            r11.setVideoReady(r8)
            r10 = r8
        L_0x002d:
            java.lang.String r0 = r12.getendcard_url()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0052
            boolean r0 = r11.isEndCardReady()
            if (r0 != 0) goto L_0x0052
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()
            java.lang.String r1 = r12.getendcard_url()
            java.lang.String r0 = r0.getH5ResAddress(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0052
            r11.setEndCardReady(r8)
        L_0x0052:
            java.lang.String r0 = r12.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0098
            boolean r0 = r11.isH5Ready()
            if (r0 != 0) goto L_0x0098
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()
            java.lang.String r1 = r12.getAdZip()
            java.lang.String r1 = r0.getH5ResAddress(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L_0x0097
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r13, r14)
            java.lang.String r2 = r12.getRequestId()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = com.mbridge.msdk.advanced.common.c.a(r0)
            if (r0 == 0) goto L_0x008d
            r11.setH5Ready(r8)
            goto L_0x0098
        L_0x008d:
            r0 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            a((com.mbridge.msdk.advanced.view.MBNativeAdvancedView) r0, (java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r2, (java.lang.String) r3, (java.lang.String) r4, (int) r5)
            if (r16 != 0) goto L_0x0098
        L_0x0097:
            r10 = r7
        L_0x0098:
            java.lang.String r0 = r12.getAdZip()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x00ee
            java.lang.String r0 = r12.getAdHtml()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x00ee
            boolean r0 = r11.isH5Ready()
            if (r0 != 0) goto L_0x00ee
            java.lang.String r0 = r12.getAdHtml()
            java.lang.String r1 = a((java.lang.String) r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L_0x00ef
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r13, r14)
            java.lang.String r2 = r12.getRequestId()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            boolean r0 = com.mbridge.msdk.advanced.common.c.a(r0)
            if (r0 == 0) goto L_0x00e3
            r11.setH5Ready(r8)
            boolean r0 = r12.isMraid()
            if (r0 == 0) goto L_0x00e1
            r11.setVideoReady(r8)
        L_0x00e1:
            r7 = r8
            goto L_0x00ef
        L_0x00e3:
            r0 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            a((com.mbridge.msdk.advanced.view.MBNativeAdvancedView) r0, (java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r2, (java.lang.String) r3, (java.lang.String) r4, (int) r5)
            if (r16 != 0) goto L_0x00ee
            goto L_0x00ef
        L_0x00ee:
            r7 = r10
        L_0x00ef:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.d.a(com.mbridge.msdk.advanced.view.MBNativeAdvancedView, com.mbridge.msdk.foundation.entity.CampaignEx, java.lang.String, java.lang.String, int, boolean):boolean");
    }

    private static void a(MBNativeAdvancedView mBNativeAdvancedView, String str, CampaignEx campaignEx, String str2, String str3, int i) {
        if (mBNativeAdvancedView != null && mBNativeAdvancedView.getAdvancedNativeWebview() != null) {
            com.mbridge.msdk.advanced.report.a.b(str3, campaignEx);
            com.mbridge.msdk.advanced.signal.b bVar = new com.mbridge.msdk.advanced.signal.b(mBNativeAdvancedView.getContext(), str2, str3);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            bVar.a((List<CampaignEx>) arrayList);
            bVar.a(i);
            mBNativeAdvancedView.setAdvancedNativeSignalCommunicationImpl(bVar);
            MBNativeAdvancedWebview advancedNativeWebview = mBNativeAdvancedView.getAdvancedNativeWebview();
            long currentTimeMillis = System.currentTimeMillis();
            advancedNativeWebview.setWebViewListener(new a(str2, str3, campaignEx, mBNativeAdvancedView, currentTimeMillis));
            if (!advancedNativeWebview.isDestoryed()) {
                String str4 = a;
                o0.a(str4, "======开始渲染：" + str);
                new Handler(Looper.getMainLooper()).post(new b(advancedNativeWebview, str));
                return;
            }
            mBNativeAdvancedView.setH5Ready(false);
            com.mbridge.msdk.advanced.report.a.a(c.m().d(), campaignEx, str3, "webview had destory", currentTimeMillis, 3);
        }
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.d.a(java.lang.String):java.lang.String");
    }

    public static boolean a(MBNativeAdvancedView mBNativeAdvancedView, CampaignEx campaignEx, String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (mBNativeAdvancedView == null) {
            o0.b(a, "mbAdvancedNativeView  is null");
            return false;
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            z = mBNativeAdvancedView.isVideoReady();
            String str3 = a;
            o0.b(str3, "======isReady isVideoReady:" + z);
        } else {
            z = true;
        }
        if (z && !TextUtils.isEmpty(campaignEx.getAdZip())) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, str2);
            OooOO0o.append(campaignEx.getRequestId());
            z = com.mbridge.msdk.advanced.common.c.a(OooOO0o.toString());
            String str4 = a;
            o0.b(str4, "======isReady getAdZip:" + z);
        }
        if (z && TextUtils.isEmpty(campaignEx.getAdZip()) && !TextUtils.isEmpty(campaignEx.getAdHtml())) {
            StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(str, str2);
            OooOO0o2.append(campaignEx.getRequestId());
            z = com.mbridge.msdk.advanced.common.c.a(OooOO0o2.toString());
            String str5 = a;
            o0.b(str5, "======isReady getAdHtml:" + z);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml())) {
            z2 = z;
        } else {
            o0.b(a, "======isReady getAdHtml  getAdZip all are empty");
        }
        if (!z2 || TextUtils.isEmpty(campaignEx.getendcard_url())) {
            return z2;
        }
        boolean isEndCardReady = mBNativeAdvancedView.isEndCardReady();
        String str6 = a;
        o0.b(str6, "======isReady isEndCardReady:" + isEndCardReady);
        return isEndCardReady;
    }

    public static void a(CampaignEx campaignEx, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(campaignEx);
        if (c == null) {
            c = e.a((f) g.a(c.m().d()));
        }
        c.a((List<CampaignEx>) arrayList, str);
    }

    public static void a(long j, String str) {
        if (c == null) {
            c = e.a((f) g.a(c.m().d()));
        }
        c.a(j, str);
    }
}
