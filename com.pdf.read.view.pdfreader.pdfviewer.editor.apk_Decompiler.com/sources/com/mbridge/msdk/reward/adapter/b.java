package com.mbridge.msdk.reward.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.f9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import org.json.JSONObject;

public final class b {
    /* access modifiers changed from: private */
    public static ConcurrentHashMap<String, f> g;
    /* access modifiers changed from: private */
    public final m a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f5779b;
    private final String c;
    private final String d;
    private final String e;
    private volatile List<WindVaneWebView> f;

    public class a implements Runnable {
        final /* synthetic */ CopyOnWriteArrayList a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f5780b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ n h;

        public a(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i2, String str2, String str3, String str4, n nVar) {
            this.a = copyOnWriteArrayList;
            this.f5780b = context;
            this.c = str;
            this.d = i2;
            this.e = str2;
            this.f = str3;
            this.g = str4;
            this.h = nVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:102:0x02bc  */
        /* JADX WARNING: Removed duplicated region for block: B:139:0x0376  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x0179  */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x01df  */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x025c A[SYNTHETIC, Splitter:B:87:0x025c] */
        /* JADX WARNING: Removed duplicated region for block: B:95:0x0290 A[SYNTHETIC, Splitter:B:95:0x0290] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r29 = this;
                r1 = r29
                java.lang.String r2 = "_"
                java.lang.String r3 = "RewardCampaignsResourceManager"
                java.util.concurrent.CopyOnWriteArrayList r0 = r1.a
                if (r0 == 0) goto L_0x03d2
                int r0 = r0.size()
                if (r0 <= 0) goto L_0x03d2
                com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r0 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x0047 }
                java.util.concurrent.CopyOnWriteArrayList r4 = r1.a     // Catch:{ Exception -> 0x0047 }
                r0.setCampaignList((java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r4)     // Catch:{ Exception -> 0x0047 }
                com.mbridge.msdk.videocommon.download.b r5 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x0047 }
                android.content.Context r6 = r1.f5780b     // Catch:{ Exception -> 0x0047 }
                java.lang.String r7 = r1.c     // Catch:{ Exception -> 0x0047 }
                java.util.concurrent.CopyOnWriteArrayList r8 = r1.a     // Catch:{ Exception -> 0x0047 }
                int r9 = r1.d     // Catch:{ Exception -> 0x0047 }
                com.mbridge.msdk.reward.adapter.b$k r0 = new com.mbridge.msdk.reward.adapter.b$k     // Catch:{ Exception -> 0x0047 }
                com.mbridge.msdk.reward.adapter.b r4 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x0047 }
                com.mbridge.msdk.reward.adapter.b$m r11 = r4.a     // Catch:{ Exception -> 0x0047 }
                java.lang.String r12 = r1.e     // Catch:{ Exception -> 0x0047 }
                java.lang.String r13 = r1.c     // Catch:{ Exception -> 0x0047 }
                java.lang.String r14 = r1.f     // Catch:{ Exception -> 0x0047 }
                java.lang.String r15 = r1.g     // Catch:{ Exception -> 0x0047 }
                r10 = r0
                r10.<init>(r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x0047 }
                r10 = r0
                r5.createUnitCache((android.content.Context) r6, (java.lang.String) r7, (java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r8, (int) r9, (com.mbridge.msdk.videocommon.listener.a) r10)     // Catch:{ Exception -> 0x0047 }
                com.mbridge.msdk.videocommon.download.b r0 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x0047 }
                java.lang.String r4 = r1.c     // Catch:{ Exception -> 0x0047 }
                r0.load(r4)     // Catch:{ Exception -> 0x0047 }
                goto L_0x0053
            L_0x0047:
                r0 = move-exception
                boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r4 == 0) goto L_0x0053
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
            L_0x0053:
                java.util.concurrent.CopyOnWriteArrayList r0 = r1.a
                java.util.Iterator r4 = r0.iterator()
            L_0x0059:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L_0x03d2
                java.lang.Object r0 = r4.next()
                r15 = r0
                com.mbridge.msdk.foundation.entity.CampaignEx r15 = (com.mbridge.msdk.foundation.entity.CampaignEx) r15
                if (r15 != 0) goto L_0x0069
                goto L_0x0059
            L_0x0069:
                android.os.Message r0 = android.os.Message.obtain()     // Catch:{ Exception -> 0x00bc }
                r5 = 106(0x6a, float:1.49E-43)
                r0.what = r5     // Catch:{ Exception -> 0x00bc }
                android.os.Bundle r5 = new android.os.Bundle     // Catch:{ Exception -> 0x00bc }
                r5.<init>()     // Catch:{ Exception -> 0x00bc }
                java.lang.String r6 = "unit_id"
                java.lang.String r7 = r1.c     // Catch:{ Exception -> 0x00bc }
                r5.putString(r6, r7)     // Catch:{ Exception -> 0x00bc }
                java.lang.String r6 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ Exception -> 0x00bc }
                java.lang.String r7 = r1.e     // Catch:{ Exception -> 0x00bc }
                r5.putString(r6, r7)     // Catch:{ Exception -> 0x00bc }
                java.lang.String r6 = "request_id"
                java.lang.String r7 = r1.f     // Catch:{ Exception -> 0x00bc }
                r5.putString(r6, r7)     // Catch:{ Exception -> 0x00bc }
                java.lang.String r6 = "key"
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00bc }
                r7.<init>()     // Catch:{ Exception -> 0x00bc }
                java.lang.String r8 = r1.c     // Catch:{ Exception -> 0x00bc }
                r7.append(r8)     // Catch:{ Exception -> 0x00bc }
                r7.append(r2)     // Catch:{ Exception -> 0x00bc }
                java.lang.String r8 = r1.f     // Catch:{ Exception -> 0x00bc }
                r7.append(r8)     // Catch:{ Exception -> 0x00bc }
                r7.append(r2)     // Catch:{ Exception -> 0x00bc }
                int r8 = r15.getSecondRequestIndex()     // Catch:{ Exception -> 0x00bc }
                r7.append(r8)     // Catch:{ Exception -> 0x00bc }
                java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x00bc }
                r5.putString(r6, r7)     // Catch:{ Exception -> 0x00bc }
                r0.setData(r5)     // Catch:{ Exception -> 0x00bc }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x00bc }
                com.mbridge.msdk.reward.adapter.b$m r5 = r5.a     // Catch:{ Exception -> 0x00bc }
                r5.sendMessage(r0)     // Catch:{ Exception -> 0x00bc }
            L_0x00bc:
                com.mbridge.msdk.foundation.entity.CampaignEx$c r16 = r15.getRewardTemplateMode()
                java.lang.String r14 = ".zip"
                r13 = 2
                r12 = 1
                java.lang.String r11 = ""
                java.lang.String r10 = "dyview"
                if (r16 == 0) goto L_0x00e7
                java.lang.String r0 = r16.e()
                int r5 = r16.f()
                boolean r6 = r15.isDynamicView()
                if (r6 == 0) goto L_0x00f2
                boolean r6 = com.mbridge.msdk.foundation.tools.t0.a((java.lang.String) r10, (java.lang.String) r0)
                if (r6 == 0) goto L_0x00f2
                com.mbridge.msdk.reward.adapter.b r6 = com.mbridge.msdk.reward.adapter.b.this
                java.lang.String r5 = oOOO0O0O.o000ooo0.OooOOO0.DxDJysLV5r(r5, r11)
                r6.a(r12, r15, r5, r0)
            L_0x00e7:
                r19 = r2
                r23 = r4
                r2 = r10
                r17 = r11
                r27 = r14
                goto L_0x01cd
            L_0x00f2:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L_0x00e7
                java.lang.String r5 = "cmpt=1"
                boolean r5 = r0.contains(r5)
                if (r5 != 0) goto L_0x00e7
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this
                com.mbridge.msdk.foundation.same.report.metrics.c r9 = r5.a((com.mbridge.msdk.foundation.entity.CampaignEx) r15, (int) r13)
                boolean r5 = r0.contains(r14)
                if (r5 == 0) goto L_0x0181
                com.mbridge.msdk.foundation.download.download.H5DownLoadManager r8 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x0171 }
                com.mbridge.msdk.reward.adapter.b$l r7 = new com.mbridge.msdk.reward.adapter.b$l     // Catch:{ Exception -> 0x0171 }
                android.content.Context r6 = r1.f5780b     // Catch:{ Exception -> 0x0171 }
                java.lang.String r5 = r1.e     // Catch:{ Exception -> 0x0171 }
                java.lang.String r12 = r1.c     // Catch:{ Exception -> 0x0171 }
                java.lang.String r13 = r1.f     // Catch:{ Exception -> 0x0171 }
                r19 = r2
                com.mbridge.msdk.reward.adapter.b r2 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x0169 }
                com.mbridge.msdk.reward.adapter.b$m r2 = r2.a     // Catch:{ Exception -> 0x0169 }
                r20 = r11
                com.mbridge.msdk.reward.adapter.b$n r11 = r1.h     // Catch:{ Exception -> 0x0160 }
                r21 = r11
                java.util.concurrent.CopyOnWriteArrayList r11 = r1.a     // Catch:{ Exception -> 0x0160 }
                r22 = 859(0x35b, float:1.204E-42)
                r23 = r5
                r5 = r7
                r24 = r7
                r7 = r23
                r25 = r8
                r8 = r12
                r12 = r9
                r9 = r13
                r13 = r10
                r10 = r15
                r23 = r4
                r4 = r20
                r20 = r21
                r21 = r11
                r11 = r22
                r26 = r12
                r12 = r2
                r2 = r13
                r13 = r20
                r27 = r14
                r14 = r21
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x015e }
                r6 = r24
                r5 = r25
                r14 = r26
                r5.downloadH5Res(r14, r0, r6)     // Catch:{ Exception -> 0x015e }
            L_0x015a:
                r17 = r4
                goto L_0x01cd
            L_0x015e:
                r0 = move-exception
                goto L_0x0175
            L_0x0160:
                r0 = move-exception
                r23 = r4
                r2 = r10
                r27 = r14
                r4 = r20
                goto L_0x0175
            L_0x0169:
                r0 = move-exception
            L_0x016a:
                r23 = r4
                r2 = r10
                r4 = r11
                r27 = r14
                goto L_0x0175
            L_0x0171:
                r0 = move-exception
                r19 = r2
                goto L_0x016a
            L_0x0175:
                boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r5 == 0) goto L_0x015a
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
                goto L_0x015a
            L_0x0181:
                r19 = r2
                r23 = r4
                r2 = r10
                r4 = r11
                r27 = r14
                r14 = r9
                java.lang.String r5 = "开始下载 html 类型的 template"
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r5)
                com.mbridge.msdk.foundation.download.download.H5DownLoadManager r13 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x01bf }
                com.mbridge.msdk.reward.adapter.b$i r12 = new com.mbridge.msdk.reward.adapter.b$i     // Catch:{ Exception -> 0x01bf }
                java.lang.String r7 = r1.e     // Catch:{ Exception -> 0x01bf }
                java.lang.String r8 = r1.c     // Catch:{ Exception -> 0x01bf }
                java.lang.String r9 = r1.f     // Catch:{ Exception -> 0x01bf }
                com.mbridge.msdk.reward.adapter.b$n r11 = r1.h     // Catch:{ Exception -> 0x01bf }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x01bf }
                com.mbridge.msdk.reward.adapter.b$m r17 = r5.a     // Catch:{ Exception -> 0x01bf }
                java.util.concurrent.CopyOnWriteArrayList r10 = r1.a     // Catch:{ Exception -> 0x01bf }
                r6 = 859(0x35b, float:1.204E-42)
                r5 = r12
                r20 = r10
                r10 = r15
                r28 = r12
                r12 = r17
                r17 = r4
                r4 = r13
                r13 = r20
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x01bd }
                r5 = r28
                r4.downloadH5Res(r14, r0, r5)     // Catch:{ Exception -> 0x01bd }
                goto L_0x01cd
            L_0x01bd:
                r0 = move-exception
                goto L_0x01c2
            L_0x01bf:
                r0 = move-exception
                r17 = r4
            L_0x01c2:
                boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r4 == 0) goto L_0x01cd
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
            L_0x01cd:
                java.lang.String r11 = r15.getendcard_url()
                boolean r0 = r15.isDynamicView()
                boolean r4 = com.mbridge.msdk.foundation.tools.t0.l((java.lang.String) r11)
                boolean r5 = android.text.TextUtils.isEmpty(r11)
                if (r5 != 0) goto L_0x0230
                if (r0 != 0) goto L_0x01f4
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this
                android.content.Context r6 = r1.f5780b
                java.lang.String r7 = r1.e
                java.lang.String r8 = r1.c
                java.lang.String r9 = r1.f
                com.mbridge.msdk.reward.adapter.b$n r12 = r1.h
                java.util.concurrent.CopyOnWriteArrayList r13 = r1.a
                r10 = r15
                r5.a((android.content.Context) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (com.mbridge.msdk.foundation.entity.CampaignEx) r10, (java.lang.String) r11, (com.mbridge.msdk.reward.adapter.b.n) r12, (java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r13)
                goto L_0x0230
            L_0x01f4:
                if (r4 == 0) goto L_0x0209
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this
                android.content.Context r6 = r1.f5780b
                java.lang.String r7 = r1.e
                java.lang.String r8 = r1.c
                java.lang.String r9 = r1.f
                com.mbridge.msdk.reward.adapter.b$n r12 = r1.h
                java.util.concurrent.CopyOnWriteArrayList r13 = r1.a
                r10 = r15
                r5.a((android.content.Context) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (com.mbridge.msdk.foundation.entity.CampaignEx) r10, (java.lang.String) r11, (com.mbridge.msdk.reward.adapter.b.n) r12, (java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r13)
                goto L_0x0230
            L_0x0209:
                boolean r0 = com.mbridge.msdk.foundation.tools.t0.a((java.lang.String) r2, (java.lang.String) r11)
                if (r0 == 0) goto L_0x0230
                java.lang.String r0 = "ecid"
                java.lang.String r0 = com.mbridge.msdk.foundation.tools.z0.a(r11, r0)     // Catch:{ all -> 0x021a }
                int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ all -> 0x021a }
                goto L_0x0224
            L_0x021a:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
                r0 = 404(0x194, float:5.66E-43)
            L_0x0224:
                com.mbridge.msdk.reward.adapter.b r2 = com.mbridge.msdk.reward.adapter.b.this
                r4 = r17
                java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.DxDJysLV5r(r0, r4)
                r4 = 2
                r2.a(r4, r15, r0, r11)
            L_0x0230:
                java.lang.String r0 = r15.getEndScreenUrl()
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L_0x0252
                boolean r0 = r15.isDynamicView()
                if (r0 != 0) goto L_0x0252
                com.mbridge.msdk.reward.adapter.b r0 = com.mbridge.msdk.reward.adapter.b.this
                r2 = 6
                com.mbridge.msdk.foundation.same.report.metrics.c r0 = r0.a((com.mbridge.msdk.foundation.entity.CampaignEx) r15, (int) r2)
                com.mbridge.msdk.foundation.download.download.H5DownLoadManager r2 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()
                java.lang.String r4 = r15.getEndScreenUrl()
                r2.download(r0, r4)
            L_0x0252:
                java.lang.String r0 = r15.getIconUrl()
                boolean r2 = android.text.TextUtils.isEmpty(r0)
                if (r2 != 0) goto L_0x0286
                android.content.Context r2 = r1.f5780b     // Catch:{ Exception -> 0x027a }
                com.mbridge.msdk.foundation.same.image.b r2 = com.mbridge.msdk.foundation.same.image.b.a((android.content.Context) r2)     // Catch:{ Exception -> 0x027a }
                com.mbridge.msdk.reward.adapter.b$j r4 = new com.mbridge.msdk.reward.adapter.b$j     // Catch:{ Exception -> 0x027a }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x027a }
                com.mbridge.msdk.reward.adapter.b$m r6 = r5.a     // Catch:{ Exception -> 0x027a }
                java.lang.String r8 = r1.e     // Catch:{ Exception -> 0x027a }
                java.lang.String r9 = r1.c     // Catch:{ Exception -> 0x027a }
                java.lang.String r10 = r1.f     // Catch:{ Exception -> 0x027a }
                r7 = 0
                r5 = r4
                r11 = r15
                r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x027a }
                r2.a(r0, r4)     // Catch:{ Exception -> 0x027a }
                goto L_0x0286
            L_0x027a:
                r0 = move-exception
                boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r2 == 0) goto L_0x0286
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
            L_0x0286:
                java.lang.String r0 = r15.getImageUrl()
                boolean r2 = android.text.TextUtils.isEmpty(r0)
                if (r2 != 0) goto L_0x02ba
                android.content.Context r2 = r1.f5780b     // Catch:{ Exception -> 0x02ae }
                com.mbridge.msdk.foundation.same.image.b r2 = com.mbridge.msdk.foundation.same.image.b.a((android.content.Context) r2)     // Catch:{ Exception -> 0x02ae }
                com.mbridge.msdk.reward.adapter.b$j r4 = new com.mbridge.msdk.reward.adapter.b$j     // Catch:{ Exception -> 0x02ae }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x02ae }
                com.mbridge.msdk.reward.adapter.b$m r6 = r5.a     // Catch:{ Exception -> 0x02ae }
                java.lang.String r8 = r1.e     // Catch:{ Exception -> 0x02ae }
                java.lang.String r9 = r1.c     // Catch:{ Exception -> 0x02ae }
                java.lang.String r10 = r1.f     // Catch:{ Exception -> 0x02ae }
                r7 = 0
                r5 = r4
                r11 = r15
                r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x02ae }
                r2.a(r0, r4)     // Catch:{ Exception -> 0x02ae }
                goto L_0x02ba
            L_0x02ae:
                r0 = move-exception
                boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r2 == 0) goto L_0x02ba
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
            L_0x02ba:
                if (r16 == 0) goto L_0x03cc
                java.lang.String r0 = r16.c()
                boolean r2 = android.text.TextUtils.isEmpty(r0)
                if (r2 != 0) goto L_0x035e
                boolean r2 = r15.isDynamicView()
                if (r2 != 0) goto L_0x035e
                com.mbridge.msdk.foundation.entity.AabEntity r2 = r15.getAabEntity()
                if (r2 == 0) goto L_0x02d9
                com.mbridge.msdk.foundation.entity.AabEntity r2 = r15.getAabEntity()
                int r2 = r2.h3c
                goto L_0x02da
            L_0x02d9:
                r2 = 0
            L_0x02da:
                com.mbridge.msdk.foundation.same.report.metrics.c r4 = new com.mbridge.msdk.foundation.same.report.metrics.c
                r5 = 1
                r4.<init>(r5)
                r4.f((int) r2)
                r2 = r27
                boolean r2 = r0.contains(r2)
                if (r2 == 0) goto L_0x032d
                java.lang.String r2 = "开始下载 zip 类型的 pause"
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r2)
                com.mbridge.msdk.foundation.download.download.H5DownLoadManager r2 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x031e }
                com.mbridge.msdk.reward.adapter.b$l r14 = new com.mbridge.msdk.reward.adapter.b$l     // Catch:{ Exception -> 0x031e }
                android.content.Context r6 = r1.f5780b     // Catch:{ Exception -> 0x031e }
                java.lang.String r7 = r1.e     // Catch:{ Exception -> 0x031e }
                java.lang.String r8 = r1.c     // Catch:{ Exception -> 0x031e }
                java.lang.String r9 = r1.f     // Catch:{ Exception -> 0x031e }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x031e }
                com.mbridge.msdk.reward.adapter.b$m r12 = r5.a     // Catch:{ Exception -> 0x031e }
                com.mbridge.msdk.reward.adapter.b$n r13 = r1.h     // Catch:{ Exception -> 0x031e }
                java.util.concurrent.CopyOnWriteArrayList r11 = r1.a     // Catch:{ Exception -> 0x031e }
                r17 = 313(0x139, float:4.39E-43)
                r5 = r14
                r10 = r15
                r18 = r11
                r11 = r17
                r17 = r15
                r15 = r14
                r14 = r18
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x031c }
                r2.downloadH5Res(r4, r0, r15)     // Catch:{ Exception -> 0x031c }
                goto L_0x0360
            L_0x031c:
                r0 = move-exception
                goto L_0x0321
            L_0x031e:
                r0 = move-exception
                r17 = r15
            L_0x0321:
                boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r2 == 0) goto L_0x0360
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
                goto L_0x0360
            L_0x032d:
                r17 = r15
                com.mbridge.msdk.foundation.download.download.H5DownLoadManager r2 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x0351 }
                com.mbridge.msdk.reward.adapter.b$i r14 = new com.mbridge.msdk.reward.adapter.b$i     // Catch:{ Exception -> 0x0351 }
                java.lang.String r7 = r1.e     // Catch:{ Exception -> 0x0351 }
                java.lang.String r8 = r1.c     // Catch:{ Exception -> 0x0351 }
                java.lang.String r9 = r1.f     // Catch:{ Exception -> 0x0351 }
                com.mbridge.msdk.reward.adapter.b$n r11 = r1.h     // Catch:{ Exception -> 0x0351 }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x0351 }
                com.mbridge.msdk.reward.adapter.b$m r12 = r5.a     // Catch:{ Exception -> 0x0351 }
                java.util.concurrent.CopyOnWriteArrayList r13 = r1.a     // Catch:{ Exception -> 0x0351 }
                r6 = 313(0x139, float:4.39E-43)
                r5 = r14
                r10 = r17
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x0351 }
                r2.downloadH5Res(r4, r0, r14)     // Catch:{ Exception -> 0x0351 }
                goto L_0x0360
            L_0x0351:
                r0 = move-exception
                boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r2 == 0) goto L_0x0360
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
                goto L_0x0360
            L_0x035e:
                r17 = r15
            L_0x0360:
                java.util.List r0 = r16.a()
                if (r0 == 0) goto L_0x03cc
                int r2 = r0.size()
                if (r2 <= 0) goto L_0x03cc
                java.util.Iterator r2 = r0.iterator()
            L_0x0370:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L_0x03cc
                java.lang.Object r0 = r2.next()
                com.mbridge.msdk.foundation.entity.CampaignEx$c$a r0 = (com.mbridge.msdk.foundation.entity.CampaignEx.c.a) r0
                if (r0 == 0) goto L_0x0370
                java.util.List<java.lang.String> r4 = r0.a
                if (r4 == 0) goto L_0x0370
                int r4 = r4.size()
                if (r4 <= 0) goto L_0x0370
                java.util.List<java.lang.String> r0 = r0.a
                java.util.Iterator r4 = r0.iterator()
            L_0x038e:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L_0x0370
                java.lang.Object r0 = r4.next()
                java.lang.String r0 = (java.lang.String) r0
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L_0x038e
                android.content.Context r5 = r1.f5780b     // Catch:{ Exception -> 0x03bf }
                com.mbridge.msdk.foundation.same.image.b r12 = com.mbridge.msdk.foundation.same.image.b.a((android.content.Context) r5)     // Catch:{ Exception -> 0x03bf }
                com.mbridge.msdk.reward.adapter.b$j r13 = new com.mbridge.msdk.reward.adapter.b$j     // Catch:{ Exception -> 0x03bf }
                com.mbridge.msdk.reward.adapter.b r5 = com.mbridge.msdk.reward.adapter.b.this     // Catch:{ Exception -> 0x03bf }
                com.mbridge.msdk.reward.adapter.b$m r6 = r5.a     // Catch:{ Exception -> 0x03bf }
                java.lang.String r8 = r1.e     // Catch:{ Exception -> 0x03bf }
                java.lang.String r9 = r1.c     // Catch:{ Exception -> 0x03bf }
                java.lang.String r10 = r1.f     // Catch:{ Exception -> 0x03bf }
                r7 = 1
                r5 = r13
                r11 = r17
                r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x03bf }
                r12.a(r0, r13)     // Catch:{ Exception -> 0x03bf }
                goto L_0x038e
            L_0x03bf:
                r0 = move-exception
                boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r5 == 0) goto L_0x038e
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
                goto L_0x038e
            L_0x03cc:
                r2 = r19
                r4 = r23
                goto L_0x0059
            L_0x03d2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a.run():void");
        }
    }

    public class c implements H5DownLoadManager.ZipDownloadListener {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5782b;
        final /* synthetic */ String c;
        final /* synthetic */ CampaignEx d;
        final /* synthetic */ n e;
        final /* synthetic */ Context f;

        public c(String str, String str2, String str3, CampaignEx campaignEx, n nVar, Context context) {
            this.a = str;
            this.f5782b = str2;
            this.c = str3;
            this.d = campaignEx;
            this.e = nVar;
            this.f = context;
        }

        public void onFailed(String str, String str2) {
            String str3;
            String str4;
            String str5;
            String str6;
            Exception exc;
            String str7;
            String str8 = str2;
            try {
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str8, false);
                Message obtain = Message.obtain();
                obtain.what = 205;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f5782b);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.c);
                bundle.putString("url", str8);
                bundle.putString("key", this.a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                bundle.putString("message", str);
                obtain.setData(bundle);
                b.this.a.sendMessage(obtain);
                if (this.e != null) {
                    try {
                        MBridgeIds mBridgeIds = new MBridgeIds(this.f5782b, this.a, this.c);
                        try {
                            this.e.a(str8, this.c, b.b(880005, mBridgeIds, "", (Throwable) null, (CampaignEx) null));
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        try {
                            o0.b("RewardCampaignsResourceManager", e.getMessage());
                            b bVar = b.this;
                            Context context = this.f;
                            CampaignEx campaignEx = this.d;
                            String str9 = str2;
                            str4 = "_";
                            String str10 = str;
                            str3 = "RewardCampaignsResourceManager";
                            String str11 = this.a;
                            str5 = "";
                            str6 = MBridgeConstans.PROPERTIES_UNIT_ID;
                            bVar.a(context, 3, campaignEx, str9, str10, str11, "");
                        } catch (Exception e4) {
                            exc = e4;
                            str4 = "_";
                            str3 = "RewardCampaignsResourceManager";
                            str5 = "";
                            str6 = MBridgeConstans.PROPERTIES_UNIT_ID;
                        }
                    }
                }
                b bVar2 = b.this;
                Context context2 = this.f;
                CampaignEx campaignEx2 = this.d;
                String str92 = str2;
                str4 = "_";
                String str102 = str;
                str3 = "RewardCampaignsResourceManager";
                String str112 = this.a;
                str5 = "";
                str6 = MBridgeConstans.PROPERTIES_UNIT_ID;
                try {
                    bVar2.a(context2, 3, campaignEx2, str92, str102, str112, "");
                } catch (Exception e5) {
                    e = e5;
                }
            } catch (Exception e6) {
                e = e6;
                str4 = "_";
                str3 = "RewardCampaignsResourceManager";
                str5 = "";
                str6 = MBridgeConstans.PROPERTIES_UNIT_ID;
                exc = e;
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str8, false);
                Message obtain2 = Message.obtain();
                obtain2.what = 105;
                Bundle bundle2 = new Bundle();
                bundle2.putString(str6, this.a);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f5782b);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.c);
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                String str12 = str4;
                sb.append(str12);
                sb.append(this.c);
                sb.append(str12);
                sb.append(this.d.getSecondRequestIndex());
                bundle2.putString("key", sb.toString());
                bundle2.putString("url", str8);
                bundle2.putString("message", exc.getMessage());
                obtain2.setData(bundle2);
                b.this.a.sendMessage(obtain2);
                if (this.e != null) {
                    try {
                        this.e.a(str8, this.c, b.b(880005, new MBridgeIds(this.f5782b, this.a, this.c), str5, exc, (CampaignEx) null));
                    } catch (Exception e7) {
                        str7 = str3;
                        o0.b(str7, e7.getMessage());
                    }
                }
                str7 = str3;
                o0.b(str7, exc.getLocalizedMessage());
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            String str3;
            String str4;
            String str5;
            String str6 = str;
            try {
                o0.a("RewardCampaignsResourceManager", "zip btl template download success");
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str6, true);
                Message obtain = Message.obtain();
                obtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f5782b);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.c);
                bundle.putString("key", this.a + "_" + this.c + "_" + this.d.getSecondRequestIndex());
                bundle.putString("url", str6);
                obtain.setData(bundle);
                b.this.a.sendMessage(obtain);
                n nVar = this.e;
                if (nVar != null) {
                    nVar.a(this.f5782b, this.a, this.c, str6);
                }
                if (!z) {
                    str3 = "RewardCampaignsResourceManager";
                    str4 = "_";
                    try {
                        b.this.a(this.f, 1, this.d, str, "", this.a, str2);
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                str3 = "RewardCampaignsResourceManager";
                str4 = "_";
                Exception exc = e;
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str6, false);
                Message obtain2 = Message.obtain();
                obtain2.what = 205;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.a);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f5782b);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.c);
                bundle2.putString("key", this.a + str4 + this.c + str4 + this.d.getSecondRequestIndex());
                bundle2.putString("url", str6);
                obtain2.setData(bundle2);
                b.this.a.sendMessage(obtain2);
                if (this.e != null) {
                    try {
                        this.e.a(str6, this.c, b.b(880005, new MBridgeIds(this.f5782b, this.a, this.c), "", exc, (CampaignEx) null));
                    } catch (Exception e4) {
                        str5 = str3;
                        o0.b(str5, e4.getMessage());
                    }
                }
                str5 = str3;
                Exception exc2 = exc;
                b.this.a(this.f, 3, this.d, str, exc.getLocalizedMessage(), this.a, str2);
                if (MBridgeConstans.DEBUG) {
                    o0.b(str5, exc2.getLocalizedMessage());
                }
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f5783b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        public d(CampaignEx campaignEx, Context context, int i, String str, String str2, String str3, String str4) {
            this.a = campaignEx;
            this.f5783b = context;
            this.c = i;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
        }

        public void run() {
            if (this.a != null && this.f5783b != null) {
                try {
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                    mVar.j("m_download_end");
                    Context context = this.f5783b;
                    if (context != null) {
                        mVar.c(k0.s(context.getApplicationContext()));
                    }
                    mVar.d(this.c);
                    CampaignEx campaignEx = this.a;
                    if (campaignEx != null) {
                        mVar.b(campaignEx.getId());
                        mVar.n(this.a.getRequestId());
                        mVar.k(this.a.getCurrentLocalRid());
                        mVar.o(this.a.getRequestIdNotice());
                    }
                    mVar.b("url", this.d);
                    mVar.t(this.d);
                    mVar.m(this.e);
                    mVar.u(this.f);
                    if (!TextUtils.isEmpty(this.g)) {
                        mVar.q(this.g);
                    }
                    mVar.e(1);
                    mVar.b("scenes", "1");
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, this.a);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            }
        }
    }

    public class e implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WindVaneWebView f5784b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ CopyOnWriteArrayList d;
        final /* synthetic */ String e;
        final /* synthetic */ com.mbridge.msdk.videocommon.setting.c f;
        final /* synthetic */ String g;

        public e(boolean z, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, com.mbridge.msdk.videocommon.setting.c cVar, String str2) {
            this.a = z;
            this.f5784b = windVaneWebView;
            this.c = campaignEx;
            this.d = copyOnWriteArrayList;
            this.e = str;
            this.f = cVar;
            this.g = str2;
        }

        public void run() {
            b.this.a(this.a, this.f5784b, this.c.getRewardTemplateMode().e(), 0, this.c, (CopyOnWriteArrayList<CampaignEx>) this.d, H5DownLoadManager.getInstance().getH5ResAddress(this.c.getRewardTemplateMode().e()), this.e, this.f, this.g, b.this.f5779b);
        }
    }

    public static class f {
        boolean a;

        /* renamed from: b  reason: collision with root package name */
        boolean f5785b;
        int c;
        int d;
        String e;
        String f;
        int g;
        CopyOnWriteArrayList<CampaignEx> h;
        CopyOnWriteArrayList<CampaignEx> i;

        public f(boolean z, boolean z2, int i2, int i3, String str, String str2, int i4, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.a = z;
            this.f5785b = z2;
            this.c = i2;
            this.d = i3;
            this.e = str;
            this.f = str2;
            this.g = i4;
            this.h = copyOnWriteArrayList;
            this.i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    public interface h {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar);
    }

    public static final class i implements H5DownLoadManager.IH5SourceDownloadListener {
        private boolean a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f5787b;
        private final String c;
        /* access modifiers changed from: private */
        public final String d;
        private final String e;
        /* access modifiers changed from: private */
        public CampaignEx f;
        private n g;
        private Handler h;
        private CopyOnWriteArrayList<CampaignEx> i;
        private final long j;

        public class a implements Runnable {
            final /* synthetic */ int a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f5788b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            public a(int i, long j, String str, String str2, String str3) {
                this.a = i;
                this.f5788b = j;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            public void run() {
                if (i.this.f != null) {
                    try {
                        int i = this.a;
                        com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("m_download_end", i, this.f5788b + "", this.c, i.this.f.getId(), i.this.d, this.d, "2");
                        mVar.n(i.this.f.getRequestId());
                        mVar.k(i.this.f.getCurrentLocalRid());
                        mVar.o(i.this.f.getRequestIdNotice());
                        mVar.b(i.this.f.getId());
                        mVar.a(i.this.f.getAdSpaceT());
                        mVar.b("scenes", "1");
                        mVar.b("url", this.c);
                        if (i.this.f.getAdType() == 287) {
                            mVar.a(C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
                        } else if (i.this.f.getAdType() == 94) {
                            mVar.a("1");
                        }
                        if (!TextUtils.isEmpty(this.e)) {
                            mVar.q(this.e);
                        }
                        b.b(mVar, i.this.f);
                        com.mbridge.msdk.foundation.same.report.g.a(mVar, i.this.d, i.this.f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public i(int i2, String str, String str2, String str3, CampaignEx campaignEx, n nVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f5787b = i2;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = nVar;
            this.h = handler;
            this.i = copyOnWriteArrayList;
            this.j = System.currentTimeMillis();
        }

        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            int i2 = this.f5787b;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str);
                bundle.putString("message", str2);
                obtain.setData(bundle);
                this.h.sendMessage(obtain);
            } else if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle2.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("url", str);
                bundle2.putString("message", str2);
                obtain2.setData(bundle2);
                this.h.sendMessage(obtain2);
                if (this.a) {
                    a(3, System.currentTimeMillis() - this.j, str, "url download failed", "");
                }
            } else if (i2 == 859) {
                Message obtain3 = Message.obtain();
                obtain3.what = 205;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle3.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle3.putString("message", str2);
                obtain3.setData(bundle3);
                this.h.sendMessage(obtain3);
                if (this.g != null) {
                    try {
                        this.g.a(str, this.e, b.b(880006, new MBridgeIds(this.c, this.d, this.e), str2, (Throwable) null, (CampaignEx) null));
                    } catch (Exception e2) {
                        o0.b("RewardCampaignsResourceManager", e2.getMessage());
                    }
                }
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            int i2 = this.f5787b;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str);
                obtain.setData(bundle);
                this.h.sendMessage(obtain);
            } else if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle2.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("url", str);
                obtain2.setData(bundle2);
                this.h.sendMessage(obtain2);
                if (this.a) {
                    a(1, System.currentTimeMillis() - this.j, str, "", str2);
                }
            } else if (i2 == 859) {
                Message obtain3 = Message.obtain();
                obtain3.what = 105;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.d);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle3.putString("key", this.d + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                obtain3.setData(bundle3);
                this.h.sendMessage(obtain3);
                n nVar = this.g;
                if (nVar != null) {
                    nVar.a(this.c, this.d, this.e, str);
                }
            }
        }

        public void a(boolean z) {
            this.a = z;
        }

        private void a(int i2, long j2, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i2, j2, str, str2, str3));
        }
    }

    public static final class j implements com.mbridge.msdk.foundation.same.image.c {
        private Handler a;

        /* renamed from: b  reason: collision with root package name */
        private int f5789b;
        /* access modifiers changed from: private */
        public String c;
        private String d;
        private String e;
        /* access modifiers changed from: private */
        public CampaignEx f;

        public class a implements Runnable {
            final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            public void run() {
                if (j.this.f != null) {
                    try {
                        com.mbridge.msdk.foundation.db.n a2 = com.mbridge.msdk.foundation.db.n.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                        o0.a("RewardCampaignsResourceManager", "campaign is null");
                        com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                        mVar.j("2000044");
                        mVar.c(k0.s(com.mbridge.msdk.foundation.controller.c.m().d()));
                        mVar.b(j.this.f.getId());
                        mVar.i(j.this.f.getImageUrl());
                        mVar.n(j.this.f.getRequestId());
                        mVar.k(j.this.f.getCurrentLocalRid());
                        mVar.o(j.this.f.getRequestIdNotice());
                        mVar.u(j.this.c);
                        mVar.m(this.a);
                        mVar.b("scenes", "1");
                        a2.a(mVar);
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public j(Handler handler, int i, String str, String str2, String str3, CampaignEx campaignEx) {
            this.a = handler;
            this.f5789b = i;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = campaignEx;
        }

        public void onFailedLoad(String str, String str2) {
            Message obtain = Message.obtain();
            obtain.what = this.f5789b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
            bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            obtain.setData(bundle);
            this.a.sendMessage(obtain);
            a aVar = new a(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
            } else {
                aVar.run();
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            ResDownloadCheckManager.getInstance().setImageDownloadDone(str, true);
            Message obtain = Message.obtain();
            obtain.what = this.f5789b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
            bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
            obtain.setData(bundle);
            this.a.sendMessage(obtain);
        }
    }

    public static final class l implements H5DownLoadManager.ZipDownloadListener {
        private boolean a = false;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Context f5792b;
        /* access modifiers changed from: private */
        public String c;
        private String d;
        private String e;
        /* access modifiers changed from: private */
        public CampaignEx f;
        private int g;
        private Handler h;
        private n i;
        private CopyOnWriteArrayList<CampaignEx> j;
        private long k;

        public class a implements Runnable {
            final /* synthetic */ int a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5793b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;

            public a(int i, String str, String str2, String str3) {
                this.a = i;
                this.f5793b = str;
                this.c = str2;
                this.d = str3;
            }

            public void run() {
                if (l.this.f != null && l.this.f5792b != null) {
                    try {
                        com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                        mVar.j("m_download_end");
                        if (l.this.f5792b != null) {
                            mVar.c(k0.s(l.this.f5792b.getApplicationContext()));
                        }
                        mVar.d(this.a);
                        if (l.this.f != null) {
                            mVar.b(l.this.f.getId());
                            mVar.n(l.this.f.getRequestId());
                            mVar.k(l.this.f.getCurrentLocalRid());
                            mVar.o(l.this.f.getRequestIdNotice());
                        }
                        mVar.t(this.f5793b);
                        mVar.m(this.c);
                        mVar.u(l.this.c);
                        if (!TextUtils.isEmpty(this.d)) {
                            mVar.q(this.d);
                        }
                        mVar.e(2);
                        mVar.b("scenes", "1");
                        mVar.b("url", this.f5793b);
                        b.b(mVar, l.this.f);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, l.this.f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        /* renamed from: com.mbridge.msdk.reward.adapter.b$l$b  reason: collision with other inner class name */
        public class C0207b implements Runnable {
            final /* synthetic */ int a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ long f5794b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            public C0207b(int i, long j, String str, String str2, String str3) {
                this.a = i;
                this.f5794b = j;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            public void run() {
                if (l.this.f != null) {
                    try {
                        int i = this.a;
                        com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("m_download_end", i, this.f5794b + "", this.c, l.this.f.getId(), l.this.c, this.d, "1");
                        mVar.n(l.this.f.getRequestId());
                        mVar.k(l.this.f.getCurrentLocalRid());
                        mVar.o(l.this.f.getRequestIdNotice());
                        mVar.b(l.this.f.getId());
                        mVar.a(l.this.f.getAdSpaceT());
                        mVar.q(this.e);
                        mVar.b("scenes", "1");
                        if (l.this.f.getAdType() == 287) {
                            mVar.a(C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
                        } else if (l.this.f.getAdType() == 94) {
                            mVar.a("1");
                        }
                        mVar.b("url", this.c);
                        mVar.e(3);
                        b.b(mVar, l.this.f);
                        com.mbridge.msdk.foundation.same.report.g.a(mVar, l.this.c, l.this.f);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public l(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i2, Handler handler, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f5792b = context;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = campaignEx;
            this.g = i2;
            this.h = handler;
            this.i = nVar;
            this.j = copyOnWriteArrayList;
            this.k = System.currentTimeMillis();
        }

        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
            long currentTimeMillis = System.currentTimeMillis() - this.k;
            int i2 = this.g;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str2);
                bundle.putString("message", str);
                obtain.setData(bundle);
                this.h.sendMessage(obtain);
            } else if (i2 == 497) {
                Message obtain2 = Message.obtain();
                obtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle2.putString("url", str2);
                bundle2.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("message", str);
                obtain2.setData(bundle2);
                this.h.sendMessage(obtain2);
                if (this.a) {
                    a(3, currentTimeMillis, str2, "zip download failed", "");
                }
            } else if (i2 == 859) {
                Message obtain3 = Message.obtain();
                obtain3.what = 203;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle3.putString("url", str2);
                bundle3.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle3.putString("message", str);
                obtain3.setData(bundle3);
                this.h.sendMessage(obtain3);
                if (this.i != null) {
                    try {
                        this.i.a(str2, this.e, b.b(880006, new MBridgeIds(this.d, this.c, this.e), "", (Throwable) null, (CampaignEx) null));
                    } catch (Exception e2) {
                        o0.b("RewardCampaignsResourceManager", e2.getMessage());
                    }
                }
                a(3, str2, str, "");
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            String str3 = str;
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            long currentTimeMillis = System.currentTimeMillis() - this.k;
            int i2 = this.g;
            if (i2 == 313) {
                Message obtain = Message.obtain();
                obtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle.putString("url", str);
                obtain.setData(bundle);
                this.h.sendMessage(obtain);
            } else if (i2 == 497) {
                String str4 = str2;
                Message obtain2 = Message.obtain();
                obtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle2.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                bundle2.putString("url", str);
                obtain2.setData(bundle2);
                this.h.sendMessage(obtain2);
                if (this.a) {
                    a(1, currentTimeMillis, str, "", str2);
                }
            } else if (i2 == 859) {
                Message obtain3 = Message.obtain();
                obtain3.what = 103;
                Bundle bundle3 = new Bundle();
                bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.c);
                bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.e);
                bundle3.putString("key", this.c + "_" + this.e + "_" + this.f.getSecondRequestIndex());
                obtain3.setData(bundle3);
                this.h.sendMessage(obtain3);
                n nVar = this.i;
                if (nVar != null) {
                    nVar.a(this.d, this.c, this.e, str);
                }
                if (!z) {
                    a(1, str, "", str2);
                }
            }
        }

        public void a(boolean z) {
            this.a = z;
        }

        private void a(int i2, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i2, str, str2, str3));
        }

        private void a(int i2, long j2, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new C0207b(i2, j2, str, str2, str3));
        }
    }

    public static final class m extends Handler {
        private Context a;

        /* renamed from: b  reason: collision with root package name */
        private ConcurrentHashMap<String, h> f5795b = new ConcurrentHashMap<>();
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> c = new ConcurrentHashMap<>();

        public m(Looper looper) {
            super(looper);
        }

        public void a(String str, h hVar) {
            this.f5795b.put(str, hVar);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v6, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v7, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: com.mbridge.msdk.foundation.entity.CampaignEx} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v8, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v9, resolved type: boolean} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v10, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: com.mbridge.msdk.foundation.entity.CampaignEx} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v12, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v13, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v11, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v14, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v15, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v16, resolved type: int} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:236:0x046b  */
        /* JADX WARNING: Removed duplicated region for block: B:239:0x0475  */
        /* JADX WARNING: Removed duplicated region for block: B:258:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void handleMessage(android.os.Message r30) {
            /*
                r29 = this;
                r1 = r29
                r0 = r30
                android.os.Bundle r2 = r30.getData()
                java.lang.String r3 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID
                java.lang.String r3 = r2.getString(r3)
                java.lang.String r4 = "unit_id"
                java.lang.String r4 = r2.getString(r4)
                java.lang.String r5 = "request_id"
                java.lang.String r5 = r2.getString(r5)
                java.lang.String r6 = "key"
                java.lang.String r6 = r2.getString(r6)
                java.util.concurrent.ConcurrentHashMap r7 = com.mbridge.msdk.reward.adapter.b.g
                java.lang.Object r7 = r7.get(r6)
                com.mbridge.msdk.reward.adapter.b$f r7 = (com.mbridge.msdk.reward.adapter.b.f) r7
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.adapter.b$h> r8 = r1.f5795b
                java.lang.Object r8 = r8.get(r6)
                com.mbridge.msdk.reward.adapter.b$h r8 = (com.mbridge.msdk.reward.adapter.b.h) r8
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r9 = r1.c
                java.lang.Object r9 = r9.get(r6)
                r17 = r9
                java.util.concurrent.CopyOnWriteArrayList r17 = (java.util.concurrent.CopyOnWriteArrayList) r17
                int r9 = r0.what
                java.lang.String r15 = "RewardCampaignsResourceManager"
                r14 = 0
                java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
                switch(r9) {
                    case 100: goto L_0x004d;
                    case 101: goto L_0x004d;
                    case 102: goto L_0x004d;
                    case 103: goto L_0x004d;
                    case 104: goto L_0x004d;
                    case 105: goto L_0x004d;
                    case 106: goto L_0x004d;
                    default: goto L_0x0048;
                }
            L_0x0048:
                switch(r9) {
                    case 200: goto L_0x0050;
                    case 201: goto L_0x0050;
                    case 202: goto L_0x004d;
                    case 203: goto L_0x0050;
                    case 204: goto L_0x004d;
                    case 205: goto L_0x0050;
                    default: goto L_0x004b;
                }
            L_0x004b:
                goto L_0x048b
            L_0x004d:
                r2 = r6
                goto L_0x0445
            L_0x0050:
                if (r7 == 0) goto L_0x048b
                if (r8 == 0) goto L_0x048b
                java.lang.String r9 = "message"
                java.lang.String r9 = r2.getString(r9)
                if (r9 != 0) goto L_0x005e
                java.lang.String r9 = ""
            L_0x005e:
                int r10 = r0.what
                int r12 = com.mbridge.msdk.reward.adapter.b.c(r10)
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                java.lang.String r11 = "resource download failed "
                r10.<init>(r11)
                int r11 = r0.what
                java.lang.String r11 = com.mbridge.msdk.reward.adapter.b.d(r11)
                r10.append(r11)
                java.lang.String r11 = " "
                r10.append(r11)
                r10.append(r9)
                java.lang.String r9 = r10.toString()
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r10 = r7.h
                if (r10 == 0) goto L_0x0095
                int r10 = r10.size()
                if (r10 <= 0) goto L_0x0095
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r10 = r7.h
                java.lang.Object r10 = r10.get(r14)
                com.mbridge.msdk.foundation.entity.CampaignEx r10 = (com.mbridge.msdk.foundation.entity.CampaignEx) r10
                r18 = r10
                goto L_0x0097
            L_0x0095:
                r18 = 0
            L_0x0097:
                boolean r10 = r7.a     // Catch:{ Exception -> 0x010c }
                r19 = 3
                r14 = 200(0xc8, float:2.8E-43)
                r21 = 2
                r11 = 1
                if (r10 == 0) goto L_0x0365
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r10 = r7.i     // Catch:{ Exception -> 0x0362 }
                if (r10 == 0) goto L_0x0365
                int r10 = r7.c     // Catch:{ Exception -> 0x0362 }
                if (r10 != r11) goto L_0x0163
                if (r18 == 0) goto L_0x013a
                java.util.ArrayList r2 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                if (r2 == 0) goto L_0x013a
                java.util.ArrayList r2 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                int r2 = r2.size()     // Catch:{ Exception -> 0x010c }
                if (r2 <= 0) goto L_0x013a
                int r0 = r0.what     // Catch:{ Exception -> 0x010c }
                if (r0 == r14) goto L_0x012f
                r2 = 201(0xc9, float:2.82E-43)
                if (r0 == r2) goto L_0x0120
                r2 = 203(0xcb, float:2.84E-43)
                if (r0 == r2) goto L_0x0111
                r2 = 205(0xcd, float:2.87E-43)
                if (r0 == r2) goto L_0x00cd
                goto L_0x013a
            L_0x00cd:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r19)     // Catch:{ Exception -> 0x010c }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x00dc
                return
            L_0x00dc:
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.h     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x013a
                int r0 = r0.size()     // Catch:{ Exception -> 0x010c }
                if (r0 <= 0) goto L_0x013a
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.h     // Catch:{ Exception -> 0x010c }
                r10 = 0
                java.lang.Object r0 = r0.get(r10)     // Catch:{ Exception -> 0x010c }
                com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ Exception -> 0x010c }
                java.lang.String r2 = r0.getCMPTEntryUrl()     // Catch:{ Exception -> 0x010c }
                java.lang.String r0 = r0.getendcard_url()     // Catch:{ Exception -> 0x010c }
                boolean r0 = r2.equals(r0)     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x013a
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r21)     // Catch:{ Exception -> 0x010c }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x013a
                return
            L_0x010c:
                r0 = move-exception
                r6 = r12
            L_0x010e:
                r10 = 0
                goto L_0x0436
            L_0x0111:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r11)     // Catch:{ Exception -> 0x010c }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x013a
                return
            L_0x0120:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r21)     // Catch:{ Exception -> 0x010c }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x013a
                return
            L_0x012f:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x010c }
                boolean r0 = r0.contains(r13)     // Catch:{ Exception -> 0x010c }
                if (r0 == 0) goto L_0x013a
                return
            L_0x013a:
                com.mbridge.msdk.out.MBridgeIds r0 = new com.mbridge.msdk.out.MBridgeIds     // Catch:{ Exception -> 0x0160 }
                r0.<init>(r3, r4, r5)     // Catch:{ Exception -> 0x0160 }
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r7.h     // Catch:{ Exception -> 0x0160 }
                r10 = 0
                com.mbridge.msdk.foundation.error.b r0 = com.mbridge.msdk.reward.adapter.b.b(r12, r0, r9, r10, r10)     // Catch:{ Exception -> 0x015c }
                r8.a(r2, r0)     // Catch:{ Exception -> 0x015c }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.adapter.b$h> r0 = r1.f5795b     // Catch:{ Exception -> 0x015c }
                r0.remove(r6)     // Catch:{ Exception -> 0x015c }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x015c }
                r0.remove(r6)     // Catch:{ Exception -> 0x015c }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r0 = r1.c     // Catch:{ Exception -> 0x015c }
                r0.remove(r6)     // Catch:{ Exception -> 0x015c }
                goto L_0x048b
            L_0x015c:
                r0 = move-exception
            L_0x015d:
                r6 = r12
                goto L_0x0436
            L_0x0160:
                r0 = move-exception
                r10 = 0
                goto L_0x015d
            L_0x0163:
                r16 = 0
                java.lang.String r10 = "url"
                java.lang.String r2 = r2.getString(r10)     // Catch:{ Exception -> 0x035d }
                int r0 = r0.what     // Catch:{ Exception -> 0x035d }
                if (r0 == r14) goto L_0x029c
                r10 = 201(0xc9, float:2.82E-43)
                if (r0 == r10) goto L_0x0221
                r10 = 203(0xcb, float:2.84E-43)
                if (r0 == r10) goto L_0x01be
                r10 = 205(0xcd, float:2.87E-43)
                if (r0 == r10) goto L_0x017d
                goto L_0x02ef
            L_0x017d:
                if (r18 == 0) goto L_0x01a9
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x01a9
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x01a3 }
                if (r0 <= 0) goto L_0x01a9
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r19)     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x01a9
                java.lang.String r0 = "Is TPL but download BTL Template fail but hit ignoreCheckRule"
                com.mbridge.msdk.foundation.tools.o0.c(r15, r0)     // Catch:{ Exception -> 0x01a3 }
                return
            L_0x01a3:
                r0 = move-exception
                r6 = r12
                r10 = r16
                goto L_0x0436
            L_0x01a9:
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                r0.clear()     // Catch:{ Exception -> 0x01a3 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x01a3 }
                r0.remove(r6)     // Catch:{ Exception -> 0x01a3 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x01a3 }
                r0.put(r6, r7)     // Catch:{ Exception -> 0x01a3 }
                goto L_0x02ef
            L_0x01be:
                if (r18 == 0) goto L_0x01e4
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x01e4
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x01a3 }
                if (r0 <= 0) goto L_0x01e4
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r11)     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.contains(r10)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x01e4
                java.lang.String r0 = "Is TPL but download template fail but hit ignoreCheckRule"
                com.mbridge.msdk.foundation.tools.o0.c(r15, r0)     // Catch:{ Exception -> 0x01a3 }
                return
            L_0x01e4:
                r14 = 0
            L_0x01e5:
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x01a3 }
                if (r14 >= r0) goto L_0x0211
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                java.lang.Object r0 = r0.get(r14)     // Catch:{ Exception -> 0x01a3 }
                com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ Exception -> 0x01a3 }
                com.mbridge.msdk.foundation.entity.CampaignEx$c r10 = r0.getRewardTemplateMode()     // Catch:{ Exception -> 0x01a3 }
                if (r10 == 0) goto L_0x020e
                com.mbridge.msdk.foundation.entity.CampaignEx$c r0 = r0.getRewardTemplateMode()     // Catch:{ Exception -> 0x01a3 }
                java.lang.String r0 = r0.e()     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x020e
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                r0.remove(r14)     // Catch:{ Exception -> 0x01a3 }
            L_0x020e:
                int r14 = r14 + 1
                goto L_0x01e5
            L_0x0211:
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x01a3 }
                r0.remove(r6)     // Catch:{ Exception -> 0x01a3 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x01a3 }
                r0.put(r6, r7)     // Catch:{ Exception -> 0x01a3 }
                goto L_0x02ef
            L_0x0221:
                if (r18 == 0) goto L_0x0247
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x0247
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x01a3 }
                if (r0 <= 0) goto L_0x0247
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r21)     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.contains(r10)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x0247
                java.lang.String r0 = "Is TPL but download endcard fail but hit ignoreCheckRule"
                com.mbridge.msdk.foundation.tools.o0.c(r15, r0)     // Catch:{ Exception -> 0x01a3 }
                return
            L_0x0247:
                r14 = 0
            L_0x0248:
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x01a3 }
                if (r14 >= r0) goto L_0x028d
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                java.lang.Object r0 = r0.get(r14)     // Catch:{ Exception -> 0x01a3 }
                com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ Exception -> 0x01a3 }
                com.mbridge.msdk.foundation.entity.CampaignEx$c r10 = r0.getRewardTemplateMode()     // Catch:{ Exception -> 0x01a3 }
                if (r10 == 0) goto L_0x0271
                com.mbridge.msdk.foundation.entity.CampaignEx$c r10 = r0.getRewardTemplateMode()     // Catch:{ Exception -> 0x01a3 }
                java.lang.String r10 = r10.c()     // Catch:{ Exception -> 0x01a3 }
                boolean r10 = r10.equals(r2)     // Catch:{ Exception -> 0x01a3 }
                if (r10 == 0) goto L_0x0271
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r10 = r7.i     // Catch:{ Exception -> 0x01a3 }
                r10.remove(r14)     // Catch:{ Exception -> 0x01a3 }
            L_0x0271:
                java.lang.String r10 = r0.getendcard_url()     // Catch:{ Exception -> 0x01a3 }
                boolean r10 = android.text.TextUtils.isEmpty(r10)     // Catch:{ Exception -> 0x01a3 }
                if (r10 != 0) goto L_0x028a
                java.lang.String r0 = r0.getendcard_url()     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x028a
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                r0.remove(r14)     // Catch:{ Exception -> 0x01a3 }
            L_0x028a:
                int r14 = r14 + 1
                goto L_0x0248
            L_0x028d:
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x01a3 }
                r0.remove(r6)     // Catch:{ Exception -> 0x01a3 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x01a3 }
                r0.put(r6, r7)     // Catch:{ Exception -> 0x01a3 }
                goto L_0x02ef
            L_0x029c:
                if (r18 == 0) goto L_0x02be
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x02be
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x01a3 }
                if (r0 <= 0) goto L_0x02be
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.contains(r13)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x02be
                java.lang.String r0 = "Is TPL but  video download fail but hit ignoreCheckRule"
                com.mbridge.msdk.foundation.tools.o0.c(r15, r0)     // Catch:{ Exception -> 0x01a3 }
                return
            L_0x02be:
                r14 = 0
            L_0x02bf:
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x035d }
                int r0 = r0.size()     // Catch:{ Exception -> 0x035d }
                if (r14 >= r0) goto L_0x02e1
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                java.lang.Object r0 = r0.get(r14)     // Catch:{ Exception -> 0x01a3 }
                com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ Exception -> 0x01a3 }
                java.lang.String r0 = r0.getVideoUrlEncode()     // Catch:{ Exception -> 0x01a3 }
                boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x01a3 }
                if (r0 == 0) goto L_0x02de
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x01a3 }
                r0.remove(r14)     // Catch:{ Exception -> 0x01a3 }
            L_0x02de:
                int r14 = r14 + 1
                goto L_0x02bf
            L_0x02e1:
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x035d }
                r0.remove(r6)     // Catch:{ Exception -> 0x035d }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x035d }
                r0.put(r6, r7)     // Catch:{ Exception -> 0x035d }
            L_0x02ef:
                com.mbridge.msdk.videocommon.download.b r10 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x035d }
                java.lang.String r0 = r7.e     // Catch:{ Exception -> 0x035d }
                boolean r13 = r7.f5785b     // Catch:{ Exception -> 0x035d }
                int r14 = r7.d     // Catch:{ Exception -> 0x035d }
                boolean r15 = r7.a     // Catch:{ Exception -> 0x035d }
                int r2 = r7.c     // Catch:{ Exception -> 0x035d }
                r11 = 94
                r24 = r12
                r12 = r0
                r16 = r2
                boolean r0 = r10.a(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x0358 }
                if (r0 == 0) goto L_0x0327
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.h     // Catch:{ Exception -> 0x0322 }
                r8.a(r3, r4, r5, r0)     // Catch:{ Exception -> 0x0322 }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.adapter.b$h> r0 = r1.f5795b     // Catch:{ Exception -> 0x0322 }
                r0.remove(r6)     // Catch:{ Exception -> 0x0322 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x0322 }
                r0.remove(r6)     // Catch:{ Exception -> 0x0322 }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r0 = r1.c     // Catch:{ Exception -> 0x0322 }
                r0.remove(r6)     // Catch:{ Exception -> 0x0322 }
                goto L_0x048b
            L_0x0322:
                r0 = move-exception
                r6 = r24
                goto L_0x010e
            L_0x0327:
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.i     // Catch:{ Exception -> 0x0358 }
                int r0 = r0.size()     // Catch:{ Exception -> 0x0358 }
                if (r0 != 0) goto L_0x048b
                com.mbridge.msdk.out.MBridgeIds r0 = new com.mbridge.msdk.out.MBridgeIds     // Catch:{ Exception -> 0x0358 }
                r0.<init>(r3, r4, r5)     // Catch:{ Exception -> 0x0358 }
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r7.h     // Catch:{ Exception -> 0x0358 }
                r15 = r24
                r12 = 0
                com.mbridge.msdk.foundation.error.b r0 = com.mbridge.msdk.reward.adapter.b.b(r15, r0, r9, r12, r12)     // Catch:{ Exception -> 0x0353 }
                r8.a(r2, r0)     // Catch:{ Exception -> 0x0353 }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.adapter.b$h> r0 = r1.f5795b     // Catch:{ Exception -> 0x0353 }
                r0.remove(r6)     // Catch:{ Exception -> 0x0353 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x0353 }
                r0.remove(r6)     // Catch:{ Exception -> 0x0353 }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r0 = r1.c     // Catch:{ Exception -> 0x0353 }
                r0.remove(r6)     // Catch:{ Exception -> 0x0353 }
                goto L_0x048b
            L_0x0353:
                r0 = move-exception
            L_0x0354:
                r10 = r12
                r6 = r15
                goto L_0x0436
            L_0x0358:
                r0 = move-exception
                r15 = r24
            L_0x035b:
                r12 = 0
                goto L_0x0354
            L_0x035d:
                r0 = move-exception
                r15 = r12
                r12 = r16
                goto L_0x0354
            L_0x0362:
                r0 = move-exception
                r15 = r12
                goto L_0x035b
            L_0x0365:
                r15 = r12
                r2 = 205(0xcd, float:2.87E-43)
                r10 = 201(0xc9, float:2.82E-43)
                r12 = 0
                r16 = 203(0xcb, float:2.84E-43)
                com.mbridge.msdk.videocommon.download.b r20 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x0353 }
                java.lang.String r2 = r7.e     // Catch:{ Exception -> 0x0353 }
                boolean r14 = r7.f5785b     // Catch:{ Exception -> 0x0353 }
                int r11 = r7.d     // Catch:{ Exception -> 0x0353 }
                r23 = r11
                boolean r11 = r7.a     // Catch:{ Exception -> 0x0353 }
                r24 = r11
                int r11 = r7.c     // Catch:{ Exception -> 0x0353 }
                r25 = 94
                r26 = r10
                r10 = r20
                r27 = r6
                r22 = r23
                r23 = r24
                r6 = r26
                r20 = 1
                r24 = r11
                r11 = r25
                r12 = r2
                r2 = r13
                r13 = r14
                r6 = 200(0xc8, float:2.8E-43)
                r14 = r22
                r28 = r15
                r15 = r23
                r16 = r24
                boolean r10 = r10.a(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x03b0 }
                if (r10 == 0) goto L_0x03b5
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.h     // Catch:{ Exception -> 0x03b0 }
                r8.a(r3, r4, r5, r0)     // Catch:{ Exception -> 0x03b0 }
                r6 = r28
                r10 = 0
                goto L_0x0421
            L_0x03b0:
                r0 = move-exception
                r6 = r28
                goto L_0x010e
            L_0x03b5:
                if (r18 == 0) goto L_0x0410
                java.util.ArrayList r10 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x03b0 }
                if (r10 == 0) goto L_0x0410
                java.util.ArrayList r10 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x03b0 }
                int r10 = r10.size()     // Catch:{ Exception -> 0x03b0 }
                if (r10 <= 0) goto L_0x0410
                int r0 = r0.what     // Catch:{ Exception -> 0x03b0 }
                if (r0 == r6) goto L_0x0405
                r6 = 201(0xc9, float:2.82E-43)
                if (r0 == r6) goto L_0x03f6
                r2 = 203(0xcb, float:2.84E-43)
                if (r0 == r2) goto L_0x03e7
                r2 = 205(0xcd, float:2.87E-43)
                if (r0 == r2) goto L_0x03d8
                goto L_0x0410
            L_0x03d8:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x03b0 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r19)     // Catch:{ Exception -> 0x03b0 }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x03b0 }
                if (r0 == 0) goto L_0x0410
                return
            L_0x03e7:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x03b0 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r20)     // Catch:{ Exception -> 0x03b0 }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x03b0 }
                if (r0 == 0) goto L_0x0410
                return
            L_0x03f6:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x03b0 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r21)     // Catch:{ Exception -> 0x03b0 }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x03b0 }
                if (r0 == 0) goto L_0x0410
                return
            L_0x0405:
                java.util.ArrayList r0 = r18.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x03b0 }
                boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x03b0 }
                if (r0 == 0) goto L_0x0410
                return
            L_0x0410:
                com.mbridge.msdk.out.MBridgeIds r0 = new com.mbridge.msdk.out.MBridgeIds     // Catch:{ Exception -> 0x03b0 }
                r0.<init>(r3, r4, r5)     // Catch:{ Exception -> 0x03b0 }
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r2 = r7.h     // Catch:{ Exception -> 0x03b0 }
                r6 = r28
                r10 = 0
                com.mbridge.msdk.foundation.error.b r0 = com.mbridge.msdk.reward.adapter.b.b(r6, r0, r9, r10, r10)     // Catch:{ Exception -> 0x0435 }
                r8.a(r2, r0)     // Catch:{ Exception -> 0x0435 }
            L_0x0421:
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.adapter.b$h> r0 = r1.f5795b     // Catch:{ Exception -> 0x0435 }
                r2 = r27
                r0.remove(r2)     // Catch:{ Exception -> 0x0435 }
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g     // Catch:{ Exception -> 0x0435 }
                r0.remove(r2)     // Catch:{ Exception -> 0x0435 }
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r0 = r1.c     // Catch:{ Exception -> 0x0435 }
                r0.remove(r2)     // Catch:{ Exception -> 0x0435 }
                goto L_0x048b
            L_0x0435:
                r0 = move-exception
            L_0x0436:
                com.mbridge.msdk.out.MBridgeIds r2 = new com.mbridge.msdk.out.MBridgeIds
                r2.<init>(r3, r4, r5)
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r3 = r7.h
                com.mbridge.msdk.foundation.error.b r0 = com.mbridge.msdk.reward.adapter.b.b(r6, r2, r9, r0, r10)
                r8.a(r3, r0)
                goto L_0x048b
            L_0x0445:
                if (r7 == 0) goto L_0x048b
                if (r8 == 0) goto L_0x048b
                com.mbridge.msdk.videocommon.download.b r10 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x0465 }
                java.lang.String r12 = r7.e     // Catch:{ Exception -> 0x0465 }
                boolean r13 = r7.f5785b     // Catch:{ Exception -> 0x0465 }
                int r14 = r7.d     // Catch:{ Exception -> 0x0465 }
                boolean r0 = r7.a     // Catch:{ Exception -> 0x0465 }
                int r6 = r7.c     // Catch:{ Exception -> 0x0465 }
                r11 = 94
                r9 = 0
                r9 = r15
                r15 = r0
                r16 = r6
                boolean r14 = r10.a(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x0463 }
                goto L_0x0473
            L_0x0463:
                r0 = move-exception
                goto L_0x0467
            L_0x0465:
                r0 = move-exception
                r9 = r15
            L_0x0467:
                boolean r6 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r6 == 0) goto L_0x0472
                java.lang.String r0 = r0.getLocalizedMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r9, r0)
            L_0x0472:
                r14 = 0
            L_0x0473:
                if (r14 == 0) goto L_0x048b
                java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.h
                r8.a(r3, r4, r5, r0)
                java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.reward.adapter.b$h> r0 = r1.f5795b
                r0.remove(r2)
                java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.reward.adapter.b.g
                r0.remove(r2)
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>> r0 = r1.c
                r0.remove(r2)
            L_0x048b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.m.handleMessage(android.os.Message):void");
        }

        public void a(Context context) {
            this.a = context;
        }

        public void a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.c.put(str, copyOnWriteArrayList);
        }
    }

    public interface n {
        void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4);
    }

    public interface o {
        void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar);
    }

    public static final class r {
        /* access modifiers changed from: private */
        public static final b a = new b((a) null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    /* access modifiers changed from: private */
    public static int c(int i2) {
        if (i2 == 200) {
            return 880004;
        }
        if (i2 == 201) {
            return 880007;
        }
        if (i2 != 203) {
            return i2 != 205 ? 880024 : 880005;
        }
        return 880006;
    }

    /* access modifiers changed from: private */
    public static synchronized String d(int i2) {
        synchronized (b.class) {
            return i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? "unknown" : "tpl" : f9.D : "zip/html" : "video";
        }
    }

    private b() {
        this.c = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.d = "down_type";
        this.e = "h3c";
        this.f = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        g = new ConcurrentHashMap<>();
        handlerThread.start();
        this.a = new m(handlerThread.getLooper());
    }

    public void c() {
    }

    public static b b() {
        return r.a;
    }

    /* access modifiers changed from: private */
    public static void b(com.mbridge.msdk.foundation.entity.m mVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c c2 = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId());
            if (c2 != null) {
                mVar.s(c2.x());
            }
            com.mbridge.msdk.videocommon.setting.a c3 = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (c3 != null) {
                mVar.r(c3.f());
            }
        } catch (Exception e2) {
            o0.b("RewardCampaignsResourceManager", e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public static com.mbridge.msdk.foundation.error.b b(int i2, MBridgeIds mBridgeIds, String str, Throwable th, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i2);
        bVar.a(mBridgeIds);
        bVar.a(th);
        bVar.c(str);
        bVar.a(campaignEx);
        return bVar;
    }

    public static final class k implements com.mbridge.msdk.videocommon.listener.a {
        private Handler a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5791b;
        private final String c;
        private final String d;
        private final String e;

        public k(Handler handler, String str, String str2, String str3, String str4) {
            this.a = handler;
            this.c = str;
            this.f5791b = str2;
            this.d = str3;
            this.e = str4;
        }

        public void a(String str) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str, true);
            Message obtain = Message.obtain();
            obtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f5791b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.d);
            bundle.putString("key", this.e);
            bundle.putString("url", str);
            obtain.setData(bundle);
            this.a.sendMessage(obtain);
        }

        public void a(String str, String str2) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str2, false);
            Message obtain = Message.obtain();
            obtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f5791b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.d);
            bundle.putString("url", str2);
            bundle.putString("key", this.e);
            bundle.putString("message", str);
            obtain.setData(bundle);
            this.a.sendMessage(obtain);
        }
    }

    public synchronized void a(Context context, boolean z, int i2, boolean z2, int i3, String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, h hVar, n nVar) {
        synchronized (this) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList(copyOnWriteArrayList);
            String str4 = str2 + "_" + str3 + "_" + ((CampaignEx) copyOnWriteArrayList2.get(0)).getSecondRequestIndex();
            g.put(str4, new f(z, z2, i2, copyOnWriteArrayList2.size(), str2, str3, i3, copyOnWriteArrayList2));
            this.a.a(str4, hVar);
            this.a.a(context);
            this.a.a(str4, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList2);
            this.a.post(new a(copyOnWriteArrayList2, context, str2, i3, str, str3, str4, nVar));
        }
    }

    /* renamed from: com.mbridge.msdk.reward.adapter.b$b  reason: collision with other inner class name */
    public class C0206b implements x.c {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5781b;

        public C0206b(int i, CampaignEx campaignEx) {
            this.a = i;
            this.f5781b = campaignEx;
        }

        public void a(String str, String str2, String str3, String str4, boolean z) {
            if (!z) {
                try {
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
                    int i = this.a;
                    if (i == 0) {
                        mVar.e(1);
                        mVar.d(1);
                        mVar.j("m_download_end");
                    } else if (i == 1) {
                        mVar.e(2);
                        mVar.d(1);
                        mVar.j("m_download_end");
                    } else if (i == 2) {
                        mVar.e(3);
                        mVar.d(1);
                        mVar.j("m_download_end");
                        mVar.b(this.f5781b.isMraid() ? com.mbridge.msdk.foundation.entity.m.N : com.mbridge.msdk.foundation.entity.m.O);
                        mVar.f("1");
                    }
                    mVar.o(this.f5781b.getRequestIdNotice());
                    mVar.b("url", str);
                    mVar.b("scenes", "1");
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, this.f5781b);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e.getMessage());
                    }
                }
            }
        }

        public void a(String str, DownloadError downloadError) {
            String str2 = "";
            if (downloadError != null) {
                try {
                    if (downloadError.getException() != null) {
                        str2 = downloadError.getException().getMessage();
                    }
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        e.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
            int i = this.a;
            if (i == 0) {
                mVar.e(1);
                mVar.d(3);
                mVar.j("m_download_end");
            } else if (i == 1) {
                mVar.e(2);
                mVar.d(3);
                mVar.j("m_download_end");
            } else if (i == 2) {
                mVar.e(3);
                mVar.d(3);
                mVar.j("m_download_end");
                mVar.b(this.f5781b.isMraid() ? com.mbridge.msdk.foundation.entity.m.N : com.mbridge.msdk.foundation.entity.m.O);
                mVar.f("1");
            }
            b.b(mVar, this.f5781b);
            mVar.o(this.f5781b.getRequestIdNotice());
            mVar.m(str2);
            mVar.b("scenes", "1");
            mVar.b("url", str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, this.f5781b);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2, CampaignEx campaignEx, String str, String str2) {
        x.a(i2, str, str2, new C0206b(i2, campaignEx), campaignEx);
    }

    /* access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        String str5 = str4;
        if (!TextUtils.isEmpty(str4) && !campaignEx.isMraid()) {
            com.mbridge.msdk.foundation.same.report.metrics.c a2 = a(campaignEx, 3);
            if (!str5.contains(".zip") || !str5.contains(ResourceManager.KEY_MD5FILENAME)) {
                boolean isEmpty = TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str5));
                try {
                    i iVar = new i(497, str, str2, str3, campaignEx, nVar, this.a, copyOnWriteArrayList);
                    iVar.a(isEmpty);
                    H5DownLoadManager.getInstance().downloadH5Res(a2, str5, iVar);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                    }
                }
            } else {
                boolean isEmpty2 = TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str5));
                try {
                    l lVar = new l(context, str, str2, str3, campaignEx, 497, this.a, nVar, copyOnWriteArrayList);
                    lVar.a(isEmpty2);
                    H5DownLoadManager.getInstance().downloadH5Res(a2, str5, lVar);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                    }
                }
            }
        }
    }

    public static class q extends com.mbridge.msdk.mbsignalcommon.listener.b {
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f5799b;
        private final WindVaneWebView c;
        private final String d;
        private final String e;
        private final a.C0258a f;
        private final CampaignEx g;
        private boolean h;
        private String i;
        private boolean j;
        private boolean k;

        public q(String str, boolean z, WindVaneWebView windVaneWebView, String str2, String str3, a.C0258a aVar, CampaignEx campaignEx, boolean z2, String str4) {
            this.f5799b = z;
            this.c = windVaneWebView;
            this.d = str2;
            this.e = str3;
            this.f = aVar;
            this.g = campaignEx;
            this.a = str;
            this.h = z2;
            this.i = str4;
        }

        public void a(WebView webView, int i2) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i2));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.g, eVar);
            } catch (Throwable th) {
                o0.b("WindVaneWebView", th.getMessage());
            }
            if (!this.k) {
                if (this.c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", i2);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("WindVaneWebView", e2.getLocalizedMessage());
                        }
                    }
                }
                String str = this.e + "_" + this.g.getId() + "_" + this.g.getRequestId() + "_" + this.d;
                if (i2 == 1) {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, true);
                    a.C0258a aVar = this.f;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    if (this.f5799b) {
                        if (this.g.isBidCampaign()) {
                            com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                        } else {
                            com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                        }
                    } else if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str, this.f, false, this.h);
                    }
                } else {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, false);
                    a.C0258a aVar2 = this.f;
                    if (aVar2 != null) {
                        aVar2.a(false);
                    }
                }
                this.k = true;
            }
        }

        public void a(WebView webView, int i2, String str, String str2) {
            ResDownloadCheckManager instance = ResDownloadCheckManager.getInstance();
            instance.setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, false);
            a.C0258a aVar = this.f;
            if (aVar != null) {
                aVar.a(false);
            }
            if (this.c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("WindVaneWebView", e2.getLocalizedMessage());
                    }
                }
            }
        }

        public void a(WebView webView, String str) {
            if (!this.j) {
                if (!str.contains("wfr=1")) {
                    if (this.c != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", this.a);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("result", 1);
                            jSONObject2.put("error", "");
                            jSONObject.put("data", jSONObject2);
                            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("WindVaneWebView", e2.getLocalizedMessage());
                            }
                        }
                    }
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.e + "_" + this.i + "_" + this.d, true);
                    a.C0258a aVar = this.f;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    String str2 = this.e + "_" + this.g.getId() + "_" + this.g.getRequestId() + "_" + this.d;
                    if (this.f5799b) {
                        if (this.g.isBidCampaign()) {
                            com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.g.getRequestIdNotice(), this.f);
                        } else {
                            com.mbridge.msdk.videocommon.a.a(str2, this.f, false, this.h);
                        }
                    } else if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(94, this.g.getRequestIdNotice(), this.f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str2, this.f, false, this.h);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
                this.j = true;
            }
        }
    }

    public static class g extends com.mbridge.msdk.mbsignalcommon.listener.a {
        private final Handler a;

        /* renamed from: b  reason: collision with root package name */
        private final Runnable f5786b;
        private final boolean c;
        private final boolean d;
        private int e;
        private String f;
        private String g;
        private String h;
        private String i;
        private a.C0258a j;
        private CampaignEx k;
        private CopyOnWriteArrayList<CampaignEx> l;
        private com.mbridge.msdk.videocommon.setting.c m;
        private final o n;
        private boolean o;
        private boolean p;
        private boolean q;
        private int r = 0;
        private boolean s;
        private long t;

        public g(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i2, String str, String str2, String str3, String str4, a.C0258a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z4, long j2) {
            this.a = handler;
            this.f5786b = runnable;
            this.c = z2;
            this.d = z3;
            this.e = i2;
            this.f = str;
            this.h = str2;
            this.g = str3;
            this.i = str4;
            this.j = aVar;
            this.k = campaignEx;
            this.l = copyOnWriteArrayList;
            this.m = cVar;
            this.n = oVar;
            this.o = z4;
            this.s = z;
            this.t = j2;
        }

        public void a(WebView webView, int i2) {
            Runnable runnable;
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                eVar.a("result", Integer.valueOf(i2));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.k, eVar);
            } catch (Throwable th) {
                o0.b("RVWindVaneWebView", th.getMessage());
            }
            if (!this.q) {
                String str = this.g + "_" + this.f;
                if (i2 == 1) {
                    if (this.o) {
                        com.mbridge.msdk.videocommon.a.d(this.g + "_" + this.i);
                    } else {
                        com.mbridge.msdk.videocommon.a.c(this.g + "_" + this.i);
                    }
                    com.mbridge.msdk.videocommon.a.a(this.g + "_" + this.i + "_" + this.f, this.j, true, this.o);
                    Handler handler = this.a;
                    if (!(handler == null || (runnable = this.f5786b) == null)) {
                        handler.removeCallbacks(runnable);
                    }
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, true);
                    a.C0258a aVar = this.j;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    o oVar = this.n;
                    if (oVar != null) {
                        oVar.a(str, this.h, this.g, this.i, this.f, this.j);
                    }
                } else {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, false);
                    a.C0258a aVar2 = this.j;
                    if (aVar2 != null) {
                        aVar2.a(false);
                    }
                    if (this.n != null) {
                        this.n.a(str, this.i, this.f, this.j, b.b(880008, new MBridgeIds(this.h, this.g, this.i), C2371HISPj7KHQ7.cWbN6pumKk(i2, "readyState:"), (Throwable) null, this.k));
                    }
                }
                this.q = true;
            }
        }

        public void a(WebView webView, String str, String str2, int i2, int i3) {
            boolean z = true;
            if (i2 == 1) {
                try {
                    com.mbridge.msdk.reward.controller.a aVar = new com.mbridge.msdk.reward.controller.a();
                    aVar.e(false);
                    if (i3 != 2) {
                        z = false;
                    }
                    aVar.d(z);
                    aVar.c(str, str2);
                    aVar.a((InterVideoOutListener) new com.mbridge.msdk.video.bt.module.orglistener.a((com.mbridge.msdk.video.bt.module.orglistener.g) null));
                    aVar.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, i3, str2, true, 1));
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RVWindVaneWebView", e2.getMessage());
                    }
                }
            }
        }

        public void a(Object obj, String str) {
            if (obj != null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String optString = new JSONObject(str).optString("id");
                        com.mbridge.msdk.video.bt.component.d.c().b(obj, optString);
                        String f2 = com.mbridge.msdk.video.bt.component.d.c().f(optString);
                        CampaignEx c2 = com.mbridge.msdk.video.bt.component.d.c().c(optString);
                        com.mbridge.msdk.videocommon.setting.c d2 = com.mbridge.msdk.video.bt.component.d.c().d(optString);
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                        copyOnWriteArrayList.add(c2);
                        WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b;
                        if (windVaneWebView != null) {
                            b.b().a(this.s, windVaneWebView, c2, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, d2, f2, optString, this.r == 0 ? 3 : 6);
                            this.r++;
                        }
                    }
                } catch (Throwable th) {
                    o0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }

        public void a(WebView webView, String str) {
            Runnable runnable;
            super.a(webView, str);
            if (!this.p) {
                String str2 = this.g + "_" + this.f;
                if (!str.contains("wfr=1")) {
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, true);
                    Handler handler = this.a;
                    if (!(handler == null || (runnable = this.f5786b) == null)) {
                        handler.removeCallbacks(runnable);
                    }
                    a.C0258a aVar = this.j;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    o oVar = this.n;
                    if (oVar != null) {
                        oVar.a(str2, this.h, this.g, this.i, this.f, this.j);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
                this.p = true;
            }
        }

        public void a(WebView webView, int i2, String str, String str2) {
            super.a(webView, i2, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.g + "_" + this.i + "_" + this.f, false);
            if (this.n != null) {
                String str3 = this.g + "_" + this.f;
                a.C0258a aVar = this.j;
                if (aVar != null) {
                    aVar.a(false);
                }
                this.n.a(str3, this.i, this.f, this.j, b.b(880008, new MBridgeIds(this.h, this.g, this.i), "onReceivedError： " + i2 + "  " + str, (Throwable) null, this.k));
            }
        }

        public void a(WebView webView) {
            if (webView != null) {
                try {
                    com.mbridge.msdk.video.bt.component.d.c().c(this.g, this.i);
                } catch (Throwable th) {
                    o0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }
    }

    public static class p extends com.mbridge.msdk.mbsignalcommon.listener.b {
        private Handler a;

        /* renamed from: b  reason: collision with root package name */
        private Runnable f5796b;
        private final boolean c;
        private final boolean d;
        private String e;
        private final o f;
        private final WindVaneWebView g;
        private final String h;
        private final String i;
        private final String j;
        private final a.C0258a k;
        private final CampaignEx l;
        private CopyOnWriteArrayList<CampaignEx> m;
        private long n;
        private boolean o;
        private boolean p;
        private final Runnable q;
        private final Runnable r;

        public class a implements Runnable {
            final /* synthetic */ o a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a.C0258a f5797b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ String f;

            public a(o oVar, a.C0258a aVar, String str, String str2, String str3, String str4) {
                this.a = oVar;
                this.f5797b = aVar;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            public void run() {
                WindVaneWebView b2;
                a.C0258a aVar;
                if (!(this.a == null || (aVar = this.f5797b) == null)) {
                    aVar.a(true);
                    ResDownloadCheckManager instance = ResDownloadCheckManager.getInstance();
                    instance.setTemplatePreLoadDone(this.c + "_" + this.d + "_" + this.e, true);
                    o oVar = this.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.c);
                    sb.append("_");
                    sb.append(this.e);
                    oVar.a(sb.toString(), this.f, this.c, this.d, this.e, this.f5797b);
                }
                a.C0258a aVar2 = this.f5797b;
                if (aVar2 != null && (b2 = aVar2.b()) != null) {
                    try {
                        b2.release();
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("WindVaneWebView", e2.getMessage());
                        }
                    }
                }
            }
        }

        /* renamed from: com.mbridge.msdk.reward.adapter.b$p$b  reason: collision with other inner class name */
        public class C0208b implements Runnable {
            final /* synthetic */ o a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a.C0258a f5798b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;
            final /* synthetic */ String f;

            public C0208b(o oVar, a.C0258a aVar, String str, String str2, String str3, String str4) {
                this.a = oVar;
                this.f5798b = aVar;
                this.c = str;
                this.d = str2;
                this.e = str3;
                this.f = str4;
            }

            public void run() {
                WindVaneWebView b2;
                a.C0258a aVar;
                if (!(this.a == null || (aVar = this.f5798b) == null)) {
                    aVar.a(true);
                    ResDownloadCheckManager instance = ResDownloadCheckManager.getInstance();
                    instance.setTemplatePreLoadDone(this.c + "_" + this.d + "_" + this.e, true);
                    o oVar = this.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.c);
                    sb.append("_");
                    sb.append(this.e);
                    oVar.a(sb.toString(), this.f, this.c, this.d, this.e, this.f5798b);
                }
                a.C0258a aVar2 = this.f5798b;
                if (aVar2 != null && (b2 = aVar2.b()) != null) {
                    try {
                        b2.release();
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("WindVaneWebView", e2.getMessage());
                        }
                    }
                }
            }
        }

        public p(Handler handler, Runnable runnable, boolean z, boolean z2, String str, o oVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, a.C0258a aVar, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, long j2) {
            Handler handler2 = handler;
            this.a = handler2;
            this.f5796b = runnable;
            this.c = z;
            this.d = z2;
            this.e = str;
            this.f = oVar;
            this.g = windVaneWebView;
            this.h = str2;
            this.i = str4;
            this.j = str3;
            this.k = aVar;
            this.l = campaignEx;
            this.m = copyOnWriteArrayList;
            this.n = j2;
            o oVar2 = oVar;
            a.C0258a aVar2 = aVar;
            String str5 = str4;
            String str6 = str;
            String str7 = str2;
            a aVar3 = r0;
            a aVar4 = new a(oVar2, aVar2, str5, str6, str7, str3);
            this.r = aVar3;
            C0208b bVar = r0;
            C0208b bVar2 = new C0208b(oVar2, aVar2, str5, str6, str7, str3);
            this.q = bVar;
            if (handler2 != null) {
                handler2.postDelayed(aVar3, 5000);
            }
        }

        public void a(WebView webView, int i2) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.a(webView, i2);
            Handler handler2 = this.a;
            if (!(handler2 == null || (runnable2 = this.q) == null)) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.a;
            if (!(handler3 == null || (runnable = this.r) == null)) {
                handler3.removeCallbacks(runnable);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i2));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.l, eVar);
            } catch (Throwable th) {
                o0.b("WindVaneWebView", th.getMessage());
            }
            if (!this.p) {
                String str = this.i + "_" + this.h;
                if (i2 == 1) {
                    Runnable runnable3 = this.f5796b;
                    if (!(runnable3 == null || (handler = this.a) == null)) {
                        handler.removeCallbacks(runnable3);
                    }
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, true);
                    a.C0258a aVar = this.k;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    if (this.c) {
                        if (this.d) {
                            com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                        } else {
                            com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                        }
                    } else if (this.d) {
                        com.mbridge.msdk.videocommon.a.a(94, this.l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(94, this.l.getRequestIdNotice(), this.k);
                    }
                    o oVar = this.f;
                    if (oVar != null) {
                        oVar.a(str, this.j, this.i, this.e, this.h, this.k);
                    }
                } else if (this.f != null) {
                    this.f.a(str, this.e, this.h, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), C2371HISPj7KHQ7.cWbN6pumKk(i2, "readyState:"), (Throwable) null, this.l));
                }
                this.p = true;
            }
        }

        public void a(WebView webView, int i2, String str, String str2) {
            super.a(webView, i2, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, false);
            Handler handler = this.a;
            if (handler != null) {
                if (this.q != null) {
                    handler.removeCallbacks(this.r);
                }
                Runnable runnable = this.q;
                if (runnable != null) {
                    this.a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.i + "_" + this.h;
                a.C0258a aVar = this.k;
                if (aVar != null) {
                    aVar.a(false);
                }
                if (this.f != null) {
                    String str4 = str2;
                    this.f.a(str3, this.e, str4, this.k, b.b(880009, new MBridgeIds(this.j, this.i, this.e), i2 + "#" + str, (Throwable) null, this.l));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, false);
            Handler handler = this.a;
            if (handler != null) {
                if (this.q != null) {
                    handler.removeCallbacks(this.r);
                }
                Runnable runnable = this.q;
                if (runnable != null) {
                    this.a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.i + "_" + this.h;
                a.C0258a aVar = this.k;
                if (aVar != null) {
                    aVar.a(false);
                }
                if (this.f != null) {
                    MBridgeIds mBridgeIds = new MBridgeIds(this.j, this.i, this.e);
                    StringBuilder sb = new StringBuilder("onReceivedSslError:");
                    sb.append(sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError()));
                    this.f.a(str, this.e, this.h, this.k, b.b(880009, mBridgeIds, sb.toString(), (Throwable) null, this.l));
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("WindVaneWebView", e2.getLocalizedMessage());
                }
            }
        }

        public void a(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.a(webView, str);
            Handler handler2 = this.a;
            if (!(handler2 == null || (runnable2 = this.r) == null)) {
                handler2.removeCallbacks(runnable2);
            }
            if (!this.o) {
                if (!str.contains("wfr=1")) {
                    String str2 = this.i + "_" + this.h;
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.i + "_" + this.e + "_" + this.h, true);
                    Runnable runnable3 = this.f5796b;
                    if (!(runnable3 == null || (handler = this.a) == null)) {
                        handler.removeCallbacks(runnable3);
                    }
                    a.C0258a aVar = this.k;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    if (this.c) {
                        if (this.l.isBidCampaign()) {
                            com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                        } else {
                            com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.l.getRequestIdNotice(), this.k);
                        }
                    } else if (this.l.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(94, this.l.getRequestIdNotice(), this.k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(94, this.l.getRequestIdNotice(), this.k);
                    }
                    o oVar = this.f;
                    if (oVar != null) {
                        oVar.a(str2, this.j, this.i, this.e, this.h, this.k);
                    }
                } else {
                    Handler handler3 = this.a;
                    if (!(handler3 == null || (runnable = this.q) == null)) {
                        handler3.postDelayed(runnable, 5000);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
                this.o = true;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x009f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(android.content.Context r15, com.mbridge.msdk.foundation.entity.CampaignEx r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.mbridge.msdk.reward.adapter.b.n r20) {
        /*
            r14 = this;
            r9 = r14
            r0 = r16
            r4 = r17
            r3 = r18
            r5 = r19
            r7 = r20
            monitor-enter(r14)
            com.mbridge.msdk.reward.adapter.b$m r1 = r9.a     // Catch:{ all -> 0x0041 }
            r8 = r15
            r1.a(r15)     // Catch:{ all -> 0x0041 }
            r1 = 1
            if (r0 == 0) goto L_0x00a0
            java.lang.String r2 = r16.getCMPTEntryUrl()     // Catch:{ all -> 0x0041 }
            boolean r6 = r16.isDynamicView()     // Catch:{ all -> 0x0041 }
            if (r6 == 0) goto L_0x00a0
            java.lang.String r6 = "dyview"
            boolean r6 = com.mbridge.msdk.foundation.tools.t0.a((java.lang.String) r6, (java.lang.String) r2)     // Catch:{ all -> 0x0041 }
            if (r6 == 0) goto L_0x0044
            int r6 = r16.getMof_tplid()     // Catch:{ all -> 0x0041 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0041 }
            r8.<init>()     // Catch:{ all -> 0x0041 }
            r8.append(r6)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = ""
            r8.append(r6)     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x0041 }
            r8 = 0
            r14.a(r8, r0, r6, r2)     // Catch:{ all -> 0x0041 }
            goto L_0x0044
        L_0x0041:
            r0 = move-exception
            goto L_0x00f9
        L_0x0044:
            com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r6 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ all -> 0x0041 }
            r6.setZipDownloadDone(r2, r1)     // Catch:{ all -> 0x0041 }
            android.os.Message r1 = android.os.Message.obtain()     // Catch:{ all -> 0x0041 }
            r6 = 105(0x69, float:1.47E-43)
            r1.what = r6     // Catch:{ all -> 0x0041 }
            android.os.Bundle r6 = new android.os.Bundle     // Catch:{ all -> 0x0041 }
            r6.<init>()     // Catch:{ all -> 0x0041 }
            java.lang.String r8 = "unit_id"
            r6.putString(r8, r3)     // Catch:{ all -> 0x0041 }
            java.lang.String r8 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ all -> 0x0041 }
            r6.putString(r8, r4)     // Catch:{ all -> 0x0041 }
            java.lang.String r8 = "request_id"
            r6.putString(r8, r5)     // Catch:{ all -> 0x0041 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0041 }
            r8.<init>()     // Catch:{ all -> 0x0041 }
            r8.append(r3)     // Catch:{ all -> 0x0041 }
            java.lang.String r10 = "_"
            r8.append(r10)     // Catch:{ all -> 0x0041 }
            r8.append(r5)     // Catch:{ all -> 0x0041 }
            java.lang.String r10 = "_"
            r8.append(r10)     // Catch:{ all -> 0x0041 }
            int r0 = r16.getSecondRequestIndex()     // Catch:{ all -> 0x0041 }
            r8.append(r0)     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = r8.toString()     // Catch:{ all -> 0x0041 }
            java.lang.String r8 = "key"
            r6.putString(r8, r0)     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = "url"
            r6.putString(r0, r2)     // Catch:{ all -> 0x0041 }
            r1.setData(r6)     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.reward.adapter.b$m r0 = r9.a     // Catch:{ all -> 0x0041 }
            r0.sendMessage(r1)     // Catch:{ all -> 0x0041 }
            if (r7 == 0) goto L_0x009e
            r7.a(r4, r3, r5, r2)     // Catch:{ all -> 0x0041 }
        L_0x009e:
            monitor-exit(r14)
            return
        L_0x00a0:
            if (r0 == 0) goto L_0x00f7
            java.lang.String r2 = r16.getCMPTEntryUrl()     // Catch:{ all -> 0x0041 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0041 }
            if (r2 != 0) goto L_0x00f7
            com.mbridge.msdk.foundation.same.report.metrics.d r2 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r6 = r16.getCurrentLocalRid()     // Catch:{ Exception -> 0x00c1 }
            com.mbridge.msdk.foundation.same.report.metrics.c r2 = r2.a((java.lang.String) r6)     // Catch:{ Exception -> 0x00c1 }
            if (r2 != 0) goto L_0x00bf
            com.mbridge.msdk.foundation.same.report.metrics.c r2 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x00c1 }
            r2.<init>()     // Catch:{ Exception -> 0x00c1 }
        L_0x00bf:
            r10 = r2
            goto L_0x00c3
        L_0x00c1:
            r0 = move-exception
            goto L_0x00ee
        L_0x00c3:
            r10.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ Exception -> 0x00c1 }
            r10.e((int) r1)     // Catch:{ Exception -> 0x00c1 }
            int r1 = r14.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ Exception -> 0x00c1 }
            r10.f((int) r1)     // Catch:{ Exception -> 0x00c1 }
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager r11 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x00c1 }
            java.lang.String r12 = r16.getCMPTEntryUrl()     // Catch:{ Exception -> 0x00c1 }
            com.mbridge.msdk.reward.adapter.b$c r13 = new com.mbridge.msdk.reward.adapter.b$c     // Catch:{ Exception -> 0x00c1 }
            r1 = r13
            r2 = r14
            r3 = r18
            r4 = r17
            r5 = r19
            r6 = r16
            r7 = r20
            r8 = r15
            r1.<init>(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00c1 }
            r11.downloadH5Res(r10, r12, r13)     // Catch:{ Exception -> 0x00c1 }
            goto L_0x00f7
        L_0x00ee:
            java.lang.String r0 = r0.getLocalizedMessage()     // Catch:{ all -> 0x0041 }
            java.lang.String r1 = "RewardCampaignsResourceManager"
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)     // Catch:{ all -> 0x0041 }
        L_0x00f7:
            monitor-exit(r14)
            return
        L_0x00f9:
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(android.content.Context, com.mbridge.msdk.foundation.entity.CampaignEx, java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.reward.adapter.b$n):void");
    }

    /* access modifiers changed from: private */
    public void a(Context context, int i2, CampaignEx campaignEx, String str, String str2, String str3, String str4) {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(campaignEx, context, i2, str, str2, str3, str4));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v16, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0046, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007c, code lost:
        r24 = r11;
        r8 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0104, code lost:
        r8 = r12;
        r10 = r29;
        r9 = r35;
        r0 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x010b, code lost:
        if (r39 != null) goto L_0x010d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x010d, code lost:
        r0 = r24;
        r0.a(true);
        r2 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance();
        r3 = new java.lang.StringBuilder();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x011b, code lost:
        r9 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        r3.append(r9);
        r3.append("_");
        r3.append(r8);
        r3.append("_");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x012d, code lost:
        r10 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r3.append(r10);
        r2.setTemplatePreLoadDone(r3.toString(), true);
        r39.a(r9 + "_" + r10, r34, r35, r36, r29, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x015c, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x015e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x015f, code lost:
        r10 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0163, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[ExcHandler: all (unused java.lang.Throwable), SYNTHETIC, Splitter:B:17:0x0065] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01b4  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01bf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(boolean r24, android.os.Handler r25, boolean r26, boolean r27, com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r28, java.lang.String r29, int r30, com.mbridge.msdk.foundation.entity.CampaignEx r31, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, com.mbridge.msdk.videocommon.setting.c r38, com.mbridge.msdk.reward.adapter.b.o r39) {
        /*
            r23 = this;
            r15 = r29
            r14 = r31
            r0 = r32
            r13 = r35
            r12 = r36
            monitor-enter(r23)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x003c }
            r1.<init>()     // Catch:{ all -> 0x003c }
            r1.append(r13)     // Catch:{ all -> 0x003c }
            java.lang.String r2 = "_"
            r1.append(r2)     // Catch:{ all -> 0x003c }
            r1.append(r15)     // Catch:{ all -> 0x003c }
            java.lang.String r17 = r1.toString()     // Catch:{ all -> 0x003c }
            long r18 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003c }
            boolean r1 = com.mbridge.msdk.foundation.tools.t0.i((java.lang.String) r29)     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x0047
            if (r39 == 0) goto L_0x0045
            r7 = 0
            r1 = r39
            r2 = r17
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r29
            r1.a(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x003f }
            goto L_0x0045
        L_0x003c:
            r0 = move-exception
            goto L_0x01e3
        L_0x003f:
            r0 = move-exception
            r8 = r12
            r9 = r13
            r10 = r15
            goto L_0x01b0
        L_0x0045:
            monitor-exit(r23)
            return
        L_0x0047:
            com.mbridge.msdk.foundation.same.report.metrics.e r1 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x003f }
            r1.<init>()     // Catch:{ Exception -> 0x003f }
            java.lang.String r2 = "type"
            r3 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x003f }
            r1.a(r2, r4)     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.foundation.same.report.metrics.d r2 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = "2000154"
            r2.a((java.lang.String) r4, (com.mbridge.msdk.foundation.entity.CampaignEx) r14, (com.mbridge.msdk.foundation.same.report.metrics.e) r1)     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.videocommon.a$a r11 = new com.mbridge.msdk.videocommon.a$a     // Catch:{ Exception -> 0x003f }
            r11.<init>()     // Catch:{ Exception -> 0x003f }
            r1 = 1
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r10 = new com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView     // Catch:{ Exception -> 0x0081, all -> 0x007c }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0104, all -> 0x007c }
            android.content.Context r2 = r2.d()     // Catch:{ Exception -> 0x0104, all -> 0x007c }
            r10.<init>(r2)     // Catch:{ Exception -> 0x0104, all -> 0x007c }
            if (r14 == 0) goto L_0x0087
            java.lang.String r2 = r31.getCurrentLocalRid()     // Catch:{ Exception -> 0x0081, all -> 0x007c }
            r10.setLocalRequestId(r2)     // Catch:{ Exception -> 0x0081, all -> 0x007c }
            goto L_0x0087
        L_0x007c:
            r24 = r11
            r8 = r12
            goto L_0x010b
        L_0x0081:
            r0 = r11
            r8 = r12
            r9 = r13
            r10 = r15
            goto L_0x0164
        L_0x0087:
            r10.setTempTypeForMetrics(r3)     // Catch:{ Exception -> 0x0104, all -> 0x007c }
            r11.a((com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView) r10)     // Catch:{ Exception -> 0x0101 }
            r1 = 0
            if (r0 == 0) goto L_0x009f
            int r2 = r32.size()     // Catch:{ Exception -> 0x003f }
            if (r2 <= 0) goto L_0x009f
            com.mbridge.msdk.video.signal.impl.k r2 = new com.mbridge.msdk.video.signal.impl.k     // Catch:{ Exception -> 0x003f }
            r2.<init>(r1, r14, r0)     // Catch:{ Exception -> 0x003f }
        L_0x009b:
            r1 = r30
            r9 = r2
            goto L_0x00a5
        L_0x009f:
            com.mbridge.msdk.video.signal.impl.k r2 = new com.mbridge.msdk.video.signal.impl.k     // Catch:{ Exception -> 0x0101 }
            r2.<init>(r1, r14)     // Catch:{ Exception -> 0x0101 }
            goto L_0x009b
        L_0x00a5:
            r9.g(r1)     // Catch:{ Exception -> 0x0101 }
            r9.setUnitId(r13)     // Catch:{ Exception -> 0x0101 }
            r1 = r38
            r9.setRewardUnitSetting(r1)     // Catch:{ Exception -> 0x0101 }
            r1 = r24
            r9.d((boolean) r1)     // Catch:{ Exception -> 0x0101 }
            com.mbridge.msdk.reward.adapter.b$p r8 = new com.mbridge.msdk.reward.adapter.b$p     // Catch:{ Exception -> 0x0101 }
            r3 = 0
            r1 = r8
            r2 = r25
            r4 = r26
            r5 = r27
            r6 = r36
            r7 = r39
            r20 = r8
            r8 = r28
            r21 = r9
            r9 = r29
            r22 = r10
            r10 = r34
            r24 = r11
            r11 = r35
            r12 = r24
            r13 = r31
            r14 = r32
            r15 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x00fd }
            r1 = r20
            r0 = r22
            r0.setWebViewListener(r1)     // Catch:{ Exception -> 0x00fd }
            r2 = r21
            r0.setObject(r2)     // Catch:{ Exception -> 0x00fd }
            r1 = r33
            r0.loadUrl(r1)     // Catch:{ Exception -> 0x00fd }
            r8 = r36
            r0.setRid(r8)     // Catch:{ Exception -> 0x00f6 }
            goto L_0x01e1
        L_0x00f6:
            r0 = move-exception
        L_0x00f7:
            r10 = r29
            r9 = r35
            goto L_0x01b0
        L_0x00fd:
            r0 = move-exception
            r8 = r36
            goto L_0x00f7
        L_0x0101:
            r0 = move-exception
            r8 = r12
            goto L_0x00f7
        L_0x0104:
            r8 = r12
            r10 = r29
            r9 = r35
            r0 = r11
            goto L_0x0164
        L_0x010b:
            if (r39 == 0) goto L_0x0162
            r0 = r24
            r0.a((boolean) r1)     // Catch:{ Exception -> 0x00f6 }
            com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r2 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x00f6 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00f6 }
            r3.<init>()     // Catch:{ Exception -> 0x00f6 }
            r9 = r35
            r3.append(r9)     // Catch:{ Exception -> 0x015e }
            java.lang.String r4 = "_"
            r3.append(r4)     // Catch:{ Exception -> 0x015e }
            r3.append(r8)     // Catch:{ Exception -> 0x015e }
            java.lang.String r4 = "_"
            r3.append(r4)     // Catch:{ Exception -> 0x015e }
            r10 = r29
            r3.append(r10)     // Catch:{ Exception -> 0x015c }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x015c }
            r2.setTemplatePreLoadDone(r3, r1)     // Catch:{ Exception -> 0x015c }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x015c }
            r1.<init>()     // Catch:{ Exception -> 0x015c }
            r1.append(r9)     // Catch:{ Exception -> 0x015c }
            java.lang.String r2 = "_"
            r1.append(r2)     // Catch:{ Exception -> 0x015c }
            r1.append(r10)     // Catch:{ Exception -> 0x015c }
            java.lang.String r2 = r1.toString()     // Catch:{ Exception -> 0x015c }
            r1 = r39
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r29
            r7 = r0
            r1.a(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x015c }
            goto L_0x0162
        L_0x015c:
            r0 = move-exception
            goto L_0x01b0
        L_0x015e:
            r0 = move-exception
            r10 = r29
            goto L_0x01b0
        L_0x0162:
            monitor-exit(r23)
            return
        L_0x0164:
            if (r39 == 0) goto L_0x01ae
            r0.a((boolean) r1)     // Catch:{ Exception -> 0x015c }
            com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r2 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x015c }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x015c }
            r3.<init>()     // Catch:{ Exception -> 0x015c }
            r3.append(r9)     // Catch:{ Exception -> 0x015c }
            java.lang.String r4 = "_"
            r3.append(r4)     // Catch:{ Exception -> 0x015c }
            r3.append(r8)     // Catch:{ Exception -> 0x015c }
            java.lang.String r4 = "_"
            r3.append(r4)     // Catch:{ Exception -> 0x015c }
            r3.append(r10)     // Catch:{ Exception -> 0x015c }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x015c }
            r2.setTemplatePreLoadDone(r3, r1)     // Catch:{ Exception -> 0x015c }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x015c }
            r1.<init>()     // Catch:{ Exception -> 0x015c }
            r1.append(r9)     // Catch:{ Exception -> 0x015c }
            java.lang.String r2 = "_"
            r1.append(r2)     // Catch:{ Exception -> 0x015c }
            r1.append(r10)     // Catch:{ Exception -> 0x015c }
            java.lang.String r2 = r1.toString()     // Catch:{ Exception -> 0x015c }
            r1 = r39
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r29
            r7 = r0
            r1.a(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x015c }
        L_0x01ae:
            monitor-exit(r23)
            return
        L_0x01b0:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x003c }
            if (r1 == 0) goto L_0x01bd
            java.lang.String r1 = r0.getLocalizedMessage()     // Catch:{ all -> 0x003c }
            java.lang.String r2 = "RewardCampaignsResourceManager"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r1)     // Catch:{ all -> 0x003c }
        L_0x01bd:
            if (r39 == 0) goto L_0x01e1
            com.mbridge.msdk.out.MBridgeIds r1 = new com.mbridge.msdk.out.MBridgeIds     // Catch:{ all -> 0x003c }
            r2 = r34
            r1.<init>(r2, r9, r8)     // Catch:{ all -> 0x003c }
            java.lang.String r2 = ""
            r3 = 880009(0xd6d89, float:1.233155E-39)
            r4 = r31
            com.mbridge.msdk.foundation.error.b r0 = b(r3, r1, r2, r0, r4)     // Catch:{ all -> 0x003c }
            r1 = 0
            r30 = r39
            r31 = r17
            r32 = r36
            r33 = r29
            r34 = r1
            r35 = r0
            r30.a(r31, r32, r33, r34, r35)     // Catch:{ all -> 0x003c }
        L_0x01e1:
            monitor-exit(r23)
            return
        L_0x01e3:
            monitor-exit(r23)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.reward.adapter.b$o):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004a, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01db A[SYNTHETIC, Splitter:B:57:0x01db] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0201  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(boolean r27, android.os.Handler r28, boolean r29, boolean r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, com.mbridge.msdk.foundation.entity.CampaignEx r37, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r38, java.lang.String r39, java.lang.String r40, com.mbridge.msdk.videocommon.setting.c r41, com.mbridge.msdk.reward.adapter.b.o r42, boolean r43) {
        /*
            r26 = this;
            r1 = r26
            r15 = r31
            r14 = r34
            r13 = r37
            r0 = r38
            r12 = r43
            monitor-enter(r26)
            r1.f5779b = r12     // Catch:{ all -> 0x0046 }
            long r19 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0046 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0046 }
            r2.<init>()     // Catch:{ all -> 0x0046 }
            r2.append(r14)     // Catch:{ all -> 0x0046 }
            java.lang.String r3 = "_"
            r2.append(r3)     // Catch:{ all -> 0x0046 }
            r11 = r35
            r2.append(r11)     // Catch:{ all -> 0x0046 }
            java.lang.String r21 = r2.toString()     // Catch:{ all -> 0x0046 }
            r1.f5779b = r12     // Catch:{ all -> 0x0046 }
            boolean r2 = com.mbridge.msdk.foundation.tools.t0.i((java.lang.String) r35)     // Catch:{ all -> 0x0046 }
            if (r2 == 0) goto L_0x004b
            if (r42 == 0) goto L_0x0049
            r0 = 0
            r36 = r42
            r37 = r21
            r38 = r33
            r39 = r34
            r40 = r31
            r41 = r35
            r42 = r0
            r36.a(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x0046 }
            goto L_0x0049
        L_0x0046:
            r0 = move-exception
            goto L_0x020c
        L_0x0049:
            monitor-exit(r26)
            return
        L_0x004b:
            java.lang.String r2 = "RewardCampaignsResourceManager"
            java.lang.String r3 = "开始预加载大模板资源"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.foundation.same.report.metrics.e r2 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x0086 }
            r2.<init>()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r3 = "type"
            r4 = 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0086 }
            r2.a(r3, r5)     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.foundation.same.report.metrics.d r3 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r5 = "2000154"
            r3.a((java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r13, (com.mbridge.msdk.foundation.same.report.metrics.e) r2)     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.videocommon.a$a r10 = new com.mbridge.msdk.videocommon.a$a     // Catch:{ Exception -> 0x0086 }
            r10.<init>()     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r9 = new com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0086 }
            android.content.Context r2 = r2.d()     // Catch:{ Exception -> 0x0086 }
            r9.<init>(r2)     // Catch:{ Exception -> 0x0086 }
            if (r13 == 0) goto L_0x008b
            java.lang.String r2 = r37.getCurrentLocalRid()     // Catch:{ Exception -> 0x0086 }
            r9.setLocalRequestId(r2)     // Catch:{ Exception -> 0x0086 }
            goto L_0x008b
        L_0x0086:
            r0 = move-exception
            r6 = r14
            r2 = r15
            goto L_0x01d9
        L_0x008b:
            r9.setTempTypeForMetrics(r4)     // Catch:{ Exception -> 0x0086 }
            r10.a((com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView) r9)     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.video.bt.component.d r2 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r8 = r2.b()     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.video.bt.component.d r2 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r7 = r2.b()     // Catch:{ Exception -> 0x0086 }
            r10.a((java.lang.String) r7)     // Catch:{ Exception -> 0x0086 }
            if (r0 == 0) goto L_0x010c
            int r3 = r38.size()     // Catch:{ Exception -> 0x0086 }
            if (r3 <= 0) goto L_0x010c
            com.mbridge.msdk.videocommon.download.b r3 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x0086 }
            java.util.concurrent.CopyOnWriteArrayList r3 = r3.b((java.lang.String) r14)     // Catch:{ Exception -> 0x0086 }
            if (r3 == 0) goto L_0x0102
            int r5 = r3.size()     // Catch:{ Exception -> 0x0086 }
            if (r5 <= 0) goto L_0x0102
            r5 = 0
        L_0x00bd:
            int r6 = r38.size()     // Catch:{ Exception -> 0x0086 }
            if (r5 >= r6) goto L_0x0102
            java.lang.Object r6 = r0.get(r5)     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.foundation.entity.CampaignEx r6 = (com.mbridge.msdk.foundation.entity.CampaignEx) r6     // Catch:{ Exception -> 0x0086 }
            java.util.Iterator r16 = r3.iterator()     // Catch:{ Exception -> 0x0086 }
        L_0x00cd:
            boolean r17 = r16.hasNext()     // Catch:{ Exception -> 0x0086 }
            if (r17 == 0) goto L_0x00fe
            java.lang.Object r17 = r16.next()     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.foundation.entity.CampaignEx r17 = (com.mbridge.msdk.foundation.entity.CampaignEx) r17     // Catch:{ Exception -> 0x0086 }
            java.lang.String r2 = r17.getId()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = r6.getId()     // Catch:{ Exception -> 0x0086 }
            boolean r2 = r2.equals(r4)     // Catch:{ Exception -> 0x0086 }
            if (r2 == 0) goto L_0x00fc
            java.lang.String r2 = r17.getRequestId()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = r6.getRequestId()     // Catch:{ Exception -> 0x0086 }
            boolean r2 = r2.equals(r4)     // Catch:{ Exception -> 0x0086 }
            if (r2 == 0) goto L_0x00fc
            r2 = 1
            r6.setReady(r2)     // Catch:{ Exception -> 0x0086 }
            r0.set(r5, r6)     // Catch:{ Exception -> 0x0086 }
        L_0x00fc:
            r4 = 1
            goto L_0x00cd
        L_0x00fe:
            int r5 = r5 + 1
            r4 = 1
            goto L_0x00bd
        L_0x0102:
            com.mbridge.msdk.video.signal.impl.k r2 = new com.mbridge.msdk.video.signal.impl.k     // Catch:{ Exception -> 0x0086 }
            r3 = 0
            r2.<init>(r3, r13, r0)     // Catch:{ Exception -> 0x0086 }
        L_0x0108:
            r4 = r36
            r6 = r2
            goto L_0x0113
        L_0x010c:
            com.mbridge.msdk.video.signal.impl.k r2 = new com.mbridge.msdk.video.signal.impl.k     // Catch:{ Exception -> 0x0086 }
            r3 = 0
            r2.<init>(r3, r13)     // Catch:{ Exception -> 0x0086 }
            goto L_0x0108
        L_0x0113:
            r6.g(r4)     // Catch:{ Exception -> 0x0086 }
            r2 = r40
            r6.setUnitId(r2)     // Catch:{ Exception -> 0x0086 }
            r6.c((java.lang.String) r7)     // Catch:{ Exception -> 0x0086 }
            r6.d((java.lang.String) r8)     // Catch:{ Exception -> 0x0086 }
            r2 = 1
            r6.c((boolean) r2)     // Catch:{ Exception -> 0x0086 }
            r3 = r41
            r6.setRewardUnitSetting(r3)     // Catch:{ Exception -> 0x0086 }
            r2 = r27
            r6.d((boolean) r2)     // Catch:{ Exception -> 0x0086 }
            com.mbridge.msdk.reward.adapter.b$g r5 = new com.mbridge.msdk.reward.adapter.b$g     // Catch:{ Exception -> 0x0086 }
            r16 = 0
            r32 = r5
            r5 = r16
            r2 = r32
            r3 = r27
            r4 = r28
            r22 = r6
            r6 = r29
            r23 = r7
            r7 = r30
            r24 = r8
            r8 = r36
            r25 = r9
            r9 = r35
            r16 = r10
            r10 = r33
            r11 = r34
            r12 = r31
            r13 = r16
            r14 = r37
            r15 = r38
            r16 = r41
            r17 = r42
            r18 = r43
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x01d5 }
            r0 = r25
            r0.setWebViewListener(r2)     // Catch:{ Exception -> 0x01d5 }
            r2 = r22
            r0.setObject(r2)     // Catch:{ Exception -> 0x01d5 }
            r2 = r39
            r0.loadUrl(r2)     // Catch:{ Exception -> 0x01d5 }
            r2 = r31
            r0.setRid(r2)     // Catch:{ Exception -> 0x01d1 }
            com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout r3 = new com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout     // Catch:{ Exception -> 0x01d1 }
            com.mbridge.msdk.foundation.controller.c r4 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x01d1 }
            android.content.Context r4 = r4.d()     // Catch:{ Exception -> 0x01d1 }
            r3.<init>(r4)     // Catch:{ Exception -> 0x01d1 }
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams     // Catch:{ Exception -> 0x01d1 }
            r5 = -1
            r4.<init>(r5, r5)     // Catch:{ Exception -> 0x01d1 }
            r3.setLayoutParams(r4)     // Catch:{ Exception -> 0x01d1 }
            r4 = r24
            r3.setInstanceId(r4)     // Catch:{ Exception -> 0x01d1 }
            r6 = r34
            r3.setUnitId(r6)     // Catch:{ Exception -> 0x01cf }
            com.mbridge.msdk.video.bt.module.MBridgeBTLayout r7 = new com.mbridge.msdk.video.bt.module.MBridgeBTLayout     // Catch:{ Exception -> 0x01cf }
            com.mbridge.msdk.foundation.controller.c r8 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x01cf }
            android.content.Context r8 = r8.d()     // Catch:{ Exception -> 0x01cf }
            r7.<init>(r8)     // Catch:{ Exception -> 0x01cf }
            android.widget.FrameLayout$LayoutParams r8 = new android.widget.FrameLayout$LayoutParams     // Catch:{ Exception -> 0x01cf }
            r8.<init>(r5, r5)     // Catch:{ Exception -> 0x01cf }
            r7.setLayoutParams(r8)     // Catch:{ Exception -> 0x01cf }
            r8 = r23
            r7.setInstanceId(r8)     // Catch:{ Exception -> 0x01cf }
            r7.setUnitId(r6)     // Catch:{ Exception -> 0x01cf }
            r7.setWebView(r0)     // Catch:{ Exception -> 0x01cf }
            com.mbridge.msdk.video.bt.component.d r0 = com.mbridge.msdk.video.bt.component.d.c()     // Catch:{ Exception -> 0x01cf }
            java.util.LinkedHashMap r0 = r0.b((java.lang.String) r6, (java.lang.String) r2)     // Catch:{ Exception -> 0x01cf }
            r0.put(r8, r7)     // Catch:{ Exception -> 0x01cf }
            r0.put(r4, r3)     // Catch:{ Exception -> 0x01cf }
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams     // Catch:{ Exception -> 0x01cf }
            r0.<init>(r5, r5)     // Catch:{ Exception -> 0x01cf }
            r3.addView(r7, r0)     // Catch:{ Exception -> 0x01cf }
            goto L_0x020a
        L_0x01cf:
            r0 = move-exception
            goto L_0x01d9
        L_0x01d1:
            r0 = move-exception
        L_0x01d2:
            r6 = r34
            goto L_0x01d9
        L_0x01d5:
            r0 = move-exception
            r2 = r31
            goto L_0x01d2
        L_0x01d9:
            if (r42 == 0) goto L_0x01fd
            com.mbridge.msdk.out.MBridgeIds r3 = new com.mbridge.msdk.out.MBridgeIds     // Catch:{ all -> 0x0046 }
            r4 = r33
            r3.<init>(r4, r6, r2)     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = ""
            r5 = 880008(0xd6d88, float:1.233154E-39)
            r6 = r37
            com.mbridge.msdk.foundation.error.b r3 = b(r5, r3, r4, r0, r6)     // Catch:{ all -> 0x0046 }
            r4 = 0
            r36 = r42
            r37 = r21
            r38 = r31
            r39 = r35
            r40 = r4
            r41 = r3
            r36.a(r37, r38, r39, r40, r41)     // Catch:{ all -> 0x0046 }
        L_0x01fd:
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x0046 }
            if (r2 == 0) goto L_0x020a
            java.lang.String r0 = r0.getLocalizedMessage()     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = "RewardCampaignsResourceManager"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ all -> 0x0046 }
        L_0x020a:
            monitor-exit(r26)
            return
        L_0x020c:
            monitor-exit(r26)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.reward.adapter.b$o, boolean):void");
    }

    /* access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, String str, String str2, int i2) {
        String str3 = str2;
        if (windVaneWebView == null) {
            return;
        }
        if (campaignEx == null || cVar == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", str3);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", 2);
                jSONObject2.put("error", "data is null");
                jSONObject.put("data", jSONObject2);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
                }
            }
        } else if (TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str3);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 1);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardCampaignsResourceManager", e3.getLocalizedMessage());
                }
            }
        } else if (TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e()) || !campaignEx.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
            new Handler(Looper.getMainLooper()).postDelayed(new e(z, windVaneWebView, campaignEx, copyOnWriteArrayList, str, cVar, str2), (long) (i2 * 1000));
        } else {
            o0.a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
        }
    }

    /* access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, String str, int i2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, com.mbridge.msdk.videocommon.setting.c cVar, String str4, boolean z2) {
        com.mbridge.msdk.video.signal.impl.k kVar;
        String str5;
        CampaignEx campaignEx2 = campaignEx;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = copyOnWriteArrayList;
        String str6 = str3;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx2, eVar);
            a.C0258a aVar = new a.C0258a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.m().d());
            if (campaignEx2 != null) {
                windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            aVar.a(windVaneWebView2);
            String str7 = "";
            if (copyOnWriteArrayList2 == null || copyOnWriteArrayList.size() <= 0) {
                com.mbridge.msdk.video.signal.impl.k kVar2 = new com.mbridge.msdk.video.signal.impl.k((Activity) null, campaignEx2);
                if (campaignEx2 != null) {
                    str7 = campaignEx.getRequestId();
                }
                kVar = kVar2;
                str5 = str7;
            } else {
                CopyOnWriteArrayList<CampaignEx> b2 = com.mbridge.msdk.videocommon.download.b.getInstance().b(str6);
                if (b2 != null && b2.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        CampaignEx campaignEx3 = copyOnWriteArrayList2.get(i3);
                        for (CampaignEx next : b2) {
                            if (next.getId().equals(campaignEx3.getId()) && next.getRequestId().equals(campaignEx3.getRequestId())) {
                                campaignEx3.setReady(true);
                                copyOnWriteArrayList2.set(i3, campaignEx3);
                            }
                        }
                    }
                }
                com.mbridge.msdk.video.signal.impl.k kVar3 = new com.mbridge.msdk.video.signal.impl.k((Activity) null, campaignEx2, copyOnWriteArrayList2);
                str5 = copyOnWriteArrayList2.get(0).getRequestId();
                kVar = kVar3;
            }
            kVar.g(i2);
            kVar.setUnitId(str6);
            kVar.c(str4);
            kVar.setRewardUnitSetting(cVar);
            kVar.d(z);
            windVaneWebView2.setWebViewListener(new q(str4, false, windVaneWebView, str, str3, aVar, campaignEx, z2, str5));
            windVaneWebView2.setObject(kVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(str5);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardCampaignsResourceManager", e2.getLocalizedMessage());
            }
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAabEntity() != null) {
                    return campaignEx.getAabEntity().h3c;
                }
            } catch (Throwable th) {
                o0.b("RewardCampaignsResourceManager", th.getMessage());
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.report.metrics.c a2 = campaignEx != null ? com.mbridge.msdk.foundation.same.report.metrics.d.b().a(campaignEx.getCurrentLocalRid()) : null;
        if (a2 == null) {
            a2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        a2.a(campaignEx);
        a2.f(a(campaignEx));
        a2.e(i2);
        return a2;
    }
}
