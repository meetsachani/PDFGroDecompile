package com.mbridge.msdk.splash.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.splash.common.c;
import com.mbridge.msdk.splash.manager.g;
import com.mbridge.msdk.splash.view.MBSplashView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class e {
    /* access modifiers changed from: private */
    public static String A = "SplashLoadManager";
    /* access modifiers changed from: private */
    public String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5864b;
    private long c;
    private long d;
    private com.mbridge.msdk.splash.middle.b e;
    /* access modifiers changed from: private */
    public Context f = com.mbridge.msdk.foundation.controller.c.m().d();
    /* access modifiers changed from: private */
    public MBSplashView g;
    private l h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    /* access modifiers changed from: private */
    public String m;
    /* access modifiers changed from: private */
    public int n;
    private boolean o;
    private volatile boolean p;
    private com.mbridge.msdk.videocommon.listener.a q;
    private H5DownLoadManager.ZipDownloadListener r;
    private String s;
    private int t;
    /* access modifiers changed from: private */
    public String u = "";
    private int v;
    /* access modifiers changed from: private */
    public List<CampaignEx> w;
    private String x = "";
    /* access modifiers changed from: private */
    public Handler y = new c(Looper.getMainLooper());
    private Runnable z = new d();

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                int i2 = message.arg1;
                if (obj instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) obj;
                    e.this.a(H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getAdZip()), campaignEx, i2);
                }
            } else if (i == 2) {
                Object obj2 = message.obj;
                try {
                    if (obj2 instanceof Bundle) {
                        int i3 = ((Bundle) obj2).getInt("type");
                        String string = ((Bundle) obj2).getString("msg");
                        CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj2).getSerializable("campaignex");
                        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i3 == 1 ? 880004 : i3 == 2 ? 880006 : 880027);
                        bVar.c(string);
                        e eVar = e.this;
                        eVar.a(bVar, eVar.m, e.this.n, campaignEx2);
                    }
                } catch (Exception e) {
                    com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880024);
                    bVar2.a((Throwable) e);
                    e eVar2 = e.this;
                    eVar2.a(bVar2, eVar2.m, e.this.n, (CampaignEx) null);
                }
            } else if (i == 3) {
                Object obj3 = message.obj;
                if (obj3 instanceof CampaignEx) {
                    e eVar3 = e.this;
                    eVar3.h((CampaignEx) obj3, eVar3.n);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880010);
            e eVar = e.this;
            eVar.a(bVar, eVar.m, e.this.n, (CampaignEx) null);
        }
    }

    /* renamed from: com.mbridge.msdk.splash.manager.e$e  reason: collision with other inner class name */
    public class C0229e extends com.mbridge.msdk.splash.request.b {
        final /* synthetic */ String e;
        final /* synthetic */ int f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0229e(int i, String str, int i2) {
            super(i);
            this.e = str;
            this.f = i2;
        }

        public void a(CampaignUnit campaignUnit, int i) {
            try {
                e eVar = e.this;
                eVar.a(campaignUnit, i, eVar.a, this.e);
                String unused = e.this.u = campaignUnit.getRequestId();
                List unused2 = e.this.w = campaignUnit.getAds();
            } catch (Exception e2) {
                e2.printStackTrace();
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
                bVar.a((Throwable) e2);
                e.this.a(bVar, this.e, i, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
                e.this.f();
            }
        }

        public void b(int i, String str) {
            o0.b(e.A, str);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
            bVar.c(str);
            e.this.a(bVar, this.e, this.f, (CampaignEx) null);
            e.this.f();
        }
    }

    public class f extends c.a {
        final /* synthetic */ CampaignEx a;

        public f(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.a = campaignEx;
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.splash.report.a.a(str, cVar, this.a, e.this.f, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ CampaignEx a;

        public g(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void run() {
            com.mbridge.msdk.foundation.db.j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(e.this.f)).a();
            w.a(e.this.f, this.a);
        }
    }

    public class h implements com.mbridge.msdk.splash.view.nativeview.a {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5869b;

        public h(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5869b = i;
        }

        public void a() {
            if (this.a.isDynamicView() && e.this.g != null) {
                e.this.g.setImageReady(true);
                e.this.f(this.a, this.f5869b);
            }
            e.this.h(this.a, this.f5869b);
        }

        public void b() {
            if (this.a.isDynamicView() && e.this.g != null) {
                e.this.g.setImageReady(false);
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880027);
                e eVar = e.this;
                eVar.a(bVar, eVar.m, this.f5869b, this.a);
            }
        }
    }

    public class i implements x.c {
        final /* synthetic */ CampaignEx a;

        public i(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void a(String str, String str2, String str3, String str4, boolean z) {
            if (!z) {
                e.this.a(this.a, str, true, "");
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
            e.this.a(this.a, str, false, str2);
        }
    }

    public class j implements H5DownLoadManager.ZipDownloadListener {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5871b;

        public j(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5871b = i;
        }

        public void onFailed(String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880006);
            e eVar = e.this;
            eVar.a(bVar, eVar.m, this.f5871b, this.a);
            Message obtain = Message.obtain();
            obtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            obtain.obj = bundle;
            e.this.y.sendMessage(obtain);
            e.this.a(this.a, str2, false, str);
        }

        public void onSuccess(String str, String str2, boolean z) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = this.a;
            obtain.arg1 = this.f5871b;
            e.this.y.sendMessage(obtain);
            if (!z) {
                CampaignEx campaignEx = this.a;
                e.this.a(this.a, campaignEx != null ? campaignEx.getAdZip() : "", true, "");
            }
        }
    }

    public class k implements com.mbridge.msdk.splash.inter.a {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5872b;

        public k(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5872b = i;
        }

        public void a(View view) {
            if (e.this.g != null) {
                e.this.g.setDynamicView(true);
                e.this.g.setSplashNativeView(view);
                e.this.h(this.a, this.f5872b);
            }
        }

        public void onError(String str) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880034);
            bVar.c(str);
            e eVar = e.this;
            eVar.a(bVar, eVar.m, this.f5872b, this.a);
        }
    }

    public e(String str, String str2, long j2) {
        this.f5864b = str;
        this.a = str2;
        this.d = j2;
    }

    /* access modifiers changed from: private */
    public void h(CampaignEx campaignEx, int i2) {
        if (d.a(this.g, campaignEx) && !this.p) {
            b();
            if (this.o) {
                d.a(campaignEx, this.a);
            }
            this.p = true;
            com.mbridge.msdk.splash.middle.b bVar = this.e;
            if (bVar != null) {
                bVar.a(campaignEx, i2);
            }
        }
    }

    private void i(CampaignEx campaignEx, int i2) {
        MBSplashView mBSplashView = this.g;
        if (mBSplashView != null) {
            mBSplashView.setDynamicView(false);
        }
        if (campaignEx.isDynamicView()) {
            c(campaignEx, i2);
        } else {
            MBSplashView mBSplashView2 = this.g;
            if (mBSplashView2 != null) {
                mBSplashView2.setSplashWebView();
            }
        }
        if (d.a(this.g, campaignEx)) {
            h(campaignEx, i2);
        } else {
            a(campaignEx, i2);
        }
    }

    public class a implements g.c {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5865b;

        public a(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5865b = i;
        }

        public void a() {
            if (!this.a.isHasMBTplMark()) {
                e.this.g(this.a, this.f5865b);
            }
        }

        public void onError(String str) {
            e.this.a(str, this.f5865b, this.a);
        }

        public void a(int i) {
            if (i == 1) {
                e.this.g(this.a, this.f5865b);
            } else {
                e.this.a("readyState 2", this.f5865b, this.a);
            }
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        this.t = 0;
    }

    private void g() {
        try {
            int i2 = this.t + 1;
            this.t = i2;
            l lVar = this.h;
            if (lVar != null) {
                if (i2 <= lVar.y()) {
                    return;
                }
            }
            this.t = 0;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String d() {
        return this.u;
    }

    public void e() {
        if (this.e != null) {
            this.e = null;
        }
        if (this.q != null) {
            this.q = null;
        }
        if (this.r != null) {
            this.r = null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.io.File} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.io.File} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: java.io.FileOutputStream} */
    /* JADX WARNING: type inference failed for: r10v0, types: [java.io.File] */
    /* JADX WARNING: type inference failed for: r10v1 */
    /* JADX WARNING: type inference failed for: r10v7 */
    /* JADX WARNING: type inference failed for: r10v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00cd A[SYNTHETIC, Splitter:B:45:0x00cd] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e3 A[Catch:{ Exception -> 0x0110 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00fe A[Catch:{ Exception -> 0x0110 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x010c A[Catch:{ Exception -> 0x0110 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d(com.mbridge.msdk.foundation.entity.CampaignEx r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "m_download_end"
            java.lang.String r1 = "6"
            java.lang.String r2 = ""
            java.lang.String r3 = "file:////"
            java.lang.String r4 = "<script>"
            r5 = 880013(0xd6d8d, float:1.233161E-39)
            r6 = 0
            java.lang.String r7 = "m_download_start"
            java.lang.String r8 = r11.a     // Catch:{ Exception -> 0x00b8 }
            com.mbridge.msdk.foundation.same.report.g.a(r7, r12, r2, r8, r1)     // Catch:{ Exception -> 0x00b8 }
            java.lang.String r7 = r12.getAdHtml()     // Catch:{ Exception -> 0x00b8 }
            java.io.File r8 = new java.io.File     // Catch:{ Exception -> 0x00b8 }
            r8.<init>(r7)     // Catch:{ Exception -> 0x00b8 }
            boolean r7 = r8.exists()     // Catch:{ Exception -> 0x0048 }
            if (r7 != 0) goto L_0x00a8
            com.mbridge.msdk.foundation.same.directory.c r7 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML     // Catch:{ Exception -> 0x0048 }
            java.lang.String r7 = com.mbridge.msdk.foundation.same.directory.e.b(r7)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r9 = r12.getAdHtml()     // Catch:{ Exception -> 0x0048 }
            java.lang.String r9 = com.mbridge.msdk.foundation.tools.z0.b(r9)     // Catch:{ Exception -> 0x0048 }
            java.lang.String r9 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r9)     // Catch:{ Exception -> 0x0048 }
            boolean r10 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x0048 }
            if (r10 == 0) goto L_0x004b
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0048 }
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ Exception -> 0x0048 }
            goto L_0x004b
        L_0x0045:
            r0 = move-exception
            goto L_0x0109
        L_0x0048:
            r4 = move-exception
            goto L_0x00bc
        L_0x004b:
            java.lang.String r10 = ".html"
            java.lang.String r9 = r9.concat(r10)     // Catch:{ Exception -> 0x0048 }
            java.io.File r10 = new java.io.File     // Catch:{ Exception -> 0x0048 }
            r10.<init>(r7, r9)     // Catch:{ Exception -> 0x0048 }
            boolean r7 = r10.exists()     // Catch:{ Exception -> 0x00a6 }
            if (r7 != 0) goto L_0x00a9
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a6 }
            r7.<init>(r10)     // Catch:{ Exception -> 0x00a6 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r6.<init>(r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            com.mbridge.msdk.setting.util.a r4 = com.mbridge.msdk.setting.util.a.a()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r4 = r4.b()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r6.append(r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r4 = "</script>"
            r6.append(r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r4 = r12.getAdHtml()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r6.append(r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r4 = com.mbridge.msdk.MBridgeConstans.OMID_JS_SERVICE_CONTENT     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            java.lang.String r4 = com.iab.omid.library.mmadbridge.ScriptInjector.injectScriptContentIntoHtml(r4, r6)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            boolean r6 = r12.isActiveOm()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            if (r6 == 0) goto L_0x0097
            java.lang.String r4 = com.mbridge.msdk.omsdk.b.a((java.lang.String) r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            goto L_0x0097
        L_0x0092:
            r0 = move-exception
            goto L_0x010a
        L_0x0095:
            r4 = move-exception
            goto L_0x00a3
        L_0x0097:
            byte[] r4 = r4.getBytes()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r7.write(r4)     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r7.flush()     // Catch:{ Exception -> 0x0095, all -> 0x0092 }
            r6 = r7
            goto L_0x00a9
        L_0x00a3:
            r6 = r7
        L_0x00a4:
            r8 = r10
            goto L_0x00bc
        L_0x00a6:
            r4 = move-exception
            goto L_0x00a4
        L_0x00a8:
            r10 = r8
        L_0x00a9:
            java.lang.String r4 = r11.a     // Catch:{ Exception -> 0x00b4 }
            com.mbridge.msdk.foundation.same.report.g.a(r0, r12, r2, r4, r1)     // Catch:{ Exception -> 0x00b4 }
            if (r6 == 0) goto L_0x00d1
            r6.close()     // Catch:{ Exception -> 0x0110 }
            goto L_0x00d1
        L_0x00b4:
            r4 = move-exception
            r7 = r6
            r6 = r10
            goto L_0x00ba
        L_0x00b8:
            r4 = move-exception
            r7 = r6
        L_0x00ba:
            r8 = r6
            r6 = r7
        L_0x00bc:
            r4.printStackTrace()     // Catch:{ all -> 0x0045 }
            r12.setMraid(r2)     // Catch:{ all -> 0x0045 }
            java.lang.String r2 = r4.getMessage()     // Catch:{ all -> 0x0045 }
            java.lang.String r4 = r11.a     // Catch:{ all -> 0x0045 }
            com.mbridge.msdk.foundation.same.report.g.a(r0, r12, r2, r4, r1)     // Catch:{ all -> 0x0045 }
            if (r6 == 0) goto L_0x00d0
            r6.close()     // Catch:{ Exception -> 0x0110 }
        L_0x00d0:
            r10 = r8
        L_0x00d1:
            boolean r0 = r10.exists()     // Catch:{ Exception -> 0x0110 }
            if (r0 == 0) goto L_0x00fe
            boolean r0 = r10.isFile()     // Catch:{ Exception -> 0x0110 }
            if (r0 == 0) goto L_0x00fe
            boolean r0 = r10.canRead()     // Catch:{ Exception -> 0x0110 }
            if (r0 == 0) goto L_0x00fe
            java.lang.String r0 = r10.getAbsolutePath()     // Catch:{ Exception -> 0x0110 }
            r12.setAdHtml(r0)     // Catch:{ Exception -> 0x0110 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0110 }
            r0.<init>(r3)     // Catch:{ Exception -> 0x0110 }
            java.lang.String r1 = r10.getAbsolutePath()     // Catch:{ Exception -> 0x0110 }
            r0.append(r1)     // Catch:{ Exception -> 0x0110 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0110 }
            r11.a((java.lang.String) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r12, (int) r13)     // Catch:{ Exception -> 0x0110 }
            goto L_0x011a
        L_0x00fe:
            com.mbridge.msdk.foundation.error.b r0 = new com.mbridge.msdk.foundation.error.b     // Catch:{ Exception -> 0x0110 }
            r0.<init>(r5)     // Catch:{ Exception -> 0x0110 }
            java.lang.String r1 = r11.m     // Catch:{ Exception -> 0x0110 }
            r11.a((com.mbridge.msdk.foundation.error.b) r0, (java.lang.String) r1, (int) r13, (com.mbridge.msdk.foundation.entity.CampaignEx) r12)     // Catch:{ Exception -> 0x0110 }
            goto L_0x011a
        L_0x0109:
            r7 = r6
        L_0x010a:
            if (r7 == 0) goto L_0x010f
            r7.close()     // Catch:{ Exception -> 0x0110 }
        L_0x010f:
            throw r0     // Catch:{ Exception -> 0x0110 }
        L_0x0110:
            com.mbridge.msdk.foundation.error.b r0 = new com.mbridge.msdk.foundation.error.b
            r0.<init>(r5)
            java.lang.String r1 = r11.m
            r11.a((com.mbridge.msdk.foundation.error.b) r0, (java.lang.String) r1, (int) r13, (com.mbridge.msdk.foundation.entity.CampaignEx) r12)
        L_0x011a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.e.d(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    /* access modifiers changed from: private */
    public void f(CampaignEx campaignEx, int i2) {
        if (campaignEx.isDynamicView()) {
            c.a aVar = new c.a();
            aVar.b(this.a).a(this.f5864b).a(this.i).a(campaignEx).c(this.j).f(this.v);
            try {
                if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
                    Uri parse = Uri.parse(campaignEx.getAdZip());
                    String queryParameter = parse.getQueryParameter("hdbtn");
                    String queryParameter2 = parse.getQueryParameter("alecfc");
                    String queryParameter3 = parse.getQueryParameter("hdinfo");
                    String queryParameter4 = parse.getQueryParameter("shake_show");
                    String queryParameter5 = parse.getQueryParameter("shake_strength");
                    String queryParameter6 = parse.getQueryParameter("shake_time");
                    String queryParameter7 = parse.getQueryParameter("n_logo");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        aVar.b(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        aVar.e(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        aVar.a(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        aVar.g(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        aVar.h(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        aVar.i(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        aVar.d(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                o0.b(A, th.getMessage());
            }
            c.a().a(this.g, aVar.a(), (com.mbridge.msdk.splash.inter.a) new k(campaignEx, i2));
        }
    }

    public void b(int i2) {
        this.v = i2;
    }

    public String c() {
        return com.mbridge.msdk.foundation.same.c.b(this.w);
    }

    private void b() {
        this.y.removeCallbacks(this.z);
    }

    private void c(CampaignEx campaignEx, int i2) {
        d.a(this.g, campaignEx, (com.mbridge.msdk.splash.view.nativeview.a) new h(campaignEx, i2));
    }

    public class b implements com.mbridge.msdk.videocommon.listener.a {
        final /* synthetic */ CampaignEx a;

        public b(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void a(String str) {
            e.this.g.setVideoReady(true);
            Message obtain = Message.obtain();
            obtain.obj = this.a;
            obtain.what = 3;
            e.this.y.sendMessage(obtain);
        }

        public void a(String str, String str2) {
            e.this.g.setVideoReady(false);
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880004);
            bVar.c(str);
            e eVar = e.this;
            eVar.a(bVar, eVar.m, e.this.n, this.a);
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            obtain.obj = bundle;
            obtain.what = 2;
            e.this.y.sendMessage(obtain);
        }
    }

    private void b(CampaignEx campaignEx, int i2) {
        this.q = new b(campaignEx);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.f, this.a, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, 297, this.q);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(297, this.a, campaignEx.isBidCampaign())) {
            com.mbridge.msdk.videocommon.download.b.getInstance().load(this.a);
            return;
        }
        this.g.setVideoReady(true);
        h(campaignEx, i2);
    }

    /* access modifiers changed from: private */
    public void g(CampaignEx campaignEx, int i2) {
        if (!this.g.isH5Ready()) {
            this.g.setH5Ready(true);
            h(campaignEx, i2);
        }
    }

    private void e(CampaignEx campaignEx, int i2) {
        if (campaignEx.isDynamicView()) {
            x.a(5, "", campaignEx.getAdZip(), new i(campaignEx), campaignEx);
            return;
        }
        this.r = new j(campaignEx, i2);
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(297);
        cVar.e(2);
        cVar.a(campaignEx);
        cVar.f(campaignEx.getAabEntity() != null ? campaignEx.getAabEntity().h3c : 0);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, campaignEx.getAdZip(), this.r);
    }

    public void a(l lVar) {
        this.h = lVar;
    }

    public void a(MBSplashView mBSplashView) {
        this.g = mBSplashView;
    }

    public void a(boolean z2) {
        this.i = z2;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public void a(int i2, int i3) {
        this.l = i2;
        this.k = i3;
    }

    public void a(String str, int i2) {
        this.p = false;
        this.m = str;
        this.n = i2;
        CampaignEx a2 = d.a(this.g, this.f5864b, this.a, str, this.i, this.j, false, false);
        long timestamp = a2 != null ? a2.getTimestamp() : 0;
        if (this.h.t() != 1 || i2 == 1 || a2 == null) {
            this.o = true;
            if (i2 == 1) {
                List<Integer> c2 = this.h.c();
                if (c2 == null || c2.size() <= 0) {
                    this.c = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
                } else {
                    this.c = (long) (c2.get(0).intValue() * 1000);
                }
            } else {
                long j2 = this.d;
                if (j2 <= 0) {
                    this.c = (long) this.h.E();
                } else {
                    this.c = j2;
                }
            }
            if (this.h == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
                a(this.c);
                a(this.f, str, i2);
            } else if (System.currentTimeMillis() - timestamp > ((long) (this.h.v() * 1000))) {
                a(this.c);
                a(this.f, str, i2);
            } else {
                i(a2, i2);
            }
        } else {
            i(a2, i2);
        }
    }

    private void a(long j2) {
        this.y.postDelayed(this.z, j2);
    }

    private void a(Context context, String str, int i2) {
        if (context == null) {
            try {
                a(new com.mbridge.msdk.foundation.error.b(880025), str, i2, (CampaignEx) null);
            } catch (Exception e2) {
                o0.b(A, e2.getMessage());
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880020);
                bVar.a((Throwable) e2);
                a(bVar, str, i2, (CampaignEx) null);
                f();
            }
        } else if (y0.a(this.a)) {
            a(new com.mbridge.msdk.foundation.error.b(880032), str, i2, (CampaignEx) null);
        } else {
            MBridgeIds mBridgeIds = new MBridgeIds(this.f5864b, this.a);
            com.mbridge.msdk.splash.request.f fVar = new com.mbridge.msdk.splash.request.f();
            fVar.d(i2);
            fVar.c(this.t);
            fVar.a(this.s);
            fVar.b(this.l);
            fVar.a(this.k);
            com.mbridge.msdk.foundation.same.net.wrapper.e b2 = com.mbridge.msdk.splash.request.e.b(context, mBridgeIds, fVar);
            if (b2 == null) {
                a(new com.mbridge.msdk.foundation.error.b(880001), str, i2, (CampaignEx) null);
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                b2.a("token", str);
            }
            String d2 = t0.d(this.a);
            if (!TextUtils.isEmpty(d2)) {
                b2.a(com.mbridge.msdk.foundation.same.report.j.f5602b, d2);
            }
            com.mbridge.msdk.splash.request.c cVar = new com.mbridge.msdk.splash.request.c(context);
            C0229e eVar = new C0229e(i2, str, i2);
            eVar.a(str);
            eVar.setUnitId(this.a);
            eVar.setPlacementId(this.f5864b);
            eVar.setAdType(297);
            cVar.choiceV3OrV5BySetting(1, b2, eVar, str, com.mbridge.msdk.foundation.same.c.a(this.c, (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
        }
    }

    /* access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit, int i2, String str, String str2) {
        com.mbridge.msdk.foundation.error.b bVar;
        List<CampaignEx> a2 = a(campaignUnit);
        if (a2 == null || a2.size() <= 0) {
            if (this.x.contains("INSTALLED")) {
                bVar = new com.mbridge.msdk.foundation.error.b(880021, "APP ALREADY INSTALLED");
            } else {
                bVar = new com.mbridge.msdk.foundation.error.b(880003);
            }
            a(bVar, str2, i2, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
            return;
        }
        g();
        CampaignEx campaignEx = a2.get(0);
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) || (!TextUtils.isEmpty(campaignEx.getAdHtml()) && campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx.setHasMBTplMark(true);
            campaignEx.setIsMraid(false);
        } else {
            campaignEx.setHasMBTplMark(false);
            campaignEx.setIsMraid(true);
        }
        i(campaignEx, i2);
    }

    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = campaignUnit.getAds().get(0);
        campaignEx.setCampaignUnitId(this.a);
        a(campaignEx);
        this.s = campaignUnit.getSessionId();
        if (campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml()))) {
            if (t0.c(campaignEx)) {
                campaignEx.setRtinsType(t0.c(this.f, campaignEx.getPackageName()) ? 1 : 2);
            }
            if (com.mbridge.msdk.foundation.same.c.b(this.f, campaignEx)) {
                arrayList.add(campaignEx);
            } else {
                t0.a(this.a, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                this.x = "APP ALREADY INSTALLED";
            }
            a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.f, cVar, new f(campaignEx, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new g(campaignEx)).start();
    }

    public void a(com.mbridge.msdk.splash.middle.b bVar) {
        this.e = bVar;
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, String str, int i2, CampaignEx campaignEx) {
        if (this.o) {
            this.o = false;
            a(bVar, i2, str, campaignEx);
            return;
        }
        a(bVar, i2, campaignEx);
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i2, String str, CampaignEx campaignEx) {
        CampaignEx a2 = d.a(this.g, this.f5864b, this.a, str, this.i, this.j, true, false);
        if (a2 != null) {
            i(a2, i2);
        } else {
            a(bVar, i2, campaignEx);
        }
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i2, CampaignEx campaignEx) {
        if (!this.p) {
            b();
            this.p = true;
            if (bVar != null) {
                bVar.a(campaignEx);
            }
            com.mbridge.msdk.splash.middle.b bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.a(bVar, i2);
            }
        }
    }

    private void a(CampaignEx campaignEx, int i2) {
        this.g.clearResState();
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            e(campaignEx, i2);
        }
        if (!campaignEx.isDynamicView()) {
            if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
                d(campaignEx, i2);
            }
            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                b(campaignEx, i2);
            }
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                c(campaignEx, i2);
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx, int i2) {
        g.d dVar = new g.d();
        dVar.c(this.a);
        dVar.b(this.f5864b);
        dVar.a(campaignEx);
        dVar.a(str);
        dVar.a(this.i);
        dVar.a(this.j);
        g.a().a(this.g, dVar, new a(campaignEx, i2));
    }

    /* access modifiers changed from: private */
    public void a(String str, int i2, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880009);
        bVar.c(str);
        a(bVar, this.m, i2, campaignEx);
    }

    /* access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, boolean z2, String str2) {
        try {
            m mVar = new m();
            mVar.e(2);
            mVar.j("m_download_end");
            if (campaignEx != null) {
                mVar.b(campaignEx.isMraid() ? m.N : m.O);
                mVar.o(campaignEx.getRequestIdNotice());
            }
            mVar.b("url", str);
            mVar.b("scenes", "1");
            if (z2) {
                mVar.d(1);
            } else {
                mVar.d(3);
                mVar.m(str2);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(mVar, campaignEx);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b(A, e2.getMessage());
            }
        }
    }
}
