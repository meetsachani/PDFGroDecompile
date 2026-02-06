package com.mbridge.msdk.advanced.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedView;
import com.mbridge.msdk.advanced.view.MBNativeAdvancedWebview;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class b {
    /* access modifiers changed from: private */
    public static String z = "NativeAdvancedLoadManager";
    /* access modifiers changed from: private */
    public String a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5403b;
    private long c;
    private com.mbridge.msdk.advanced.middle.b d;
    /* access modifiers changed from: private */
    public Context e = com.mbridge.msdk.foundation.controller.c.m().d();
    /* access modifiers changed from: private */
    public MBNativeAdvancedView f;
    private com.mbridge.msdk.setting.l g;
    /* access modifiers changed from: private */
    public List<CampaignEx> h;
    private CampaignEx i;
    private int j;
    private int k;
    private int l;
    private int m;
    /* access modifiers changed from: private */
    public String n;
    /* access modifiers changed from: private */
    public int o;
    private boolean p;
    private volatile boolean q;
    private com.mbridge.msdk.videocommon.listener.a r;
    private H5DownLoadManager.ZipDownloadListener s;
    private H5DownLoadManager.ZipDownloadListener t;
    private String u;
    private int v;
    /* access modifiers changed from: private */
    public String w = "";
    /* access modifiers changed from: private */
    public Handler x = new e(Looper.getMainLooper());
    private Runnable y = new f();

    public class a implements H5DownLoadManager.ZipDownloadListener {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5404b;

        public a(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5404b = i;
        }

        public void onFailed(String str, String str2) {
            String a2 = b.z;
            o0.a(a2, "zip 下载失败： " + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
            Message obtain = Message.obtain();
            obtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 3);
            obtain.obj = bundle;
            b.this.x.sendMessage(obtain);
            b.this.a(this.a, str2, false, str);
        }

        public void onSuccess(String str, String str2, boolean z) {
            String a2 = b.z;
            o0.a(a2, "zip 下载成功： " + str);
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = this.a;
            obtain.arg1 = this.f5404b;
            b.this.x.sendMessage(obtain);
            if (!z) {
                b.this.a(this.a, str, true, "");
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ MBNativeAdvancedWebview a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5406b;

        public c(MBNativeAdvancedWebview mBNativeAdvancedWebview, String str) {
            this.a = mBNativeAdvancedWebview;
            this.f5406b = str;
        }

        public void run() {
            this.a.loadUrl(this.f5406b);
        }
    }

    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        public void handleMessage(@NonNull Message message) {
            Object obj;
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                Object obj2 = message.obj;
                int i2 = message.arg1;
                if (obj2 != null && (obj2 instanceof CampaignEx)) {
                    CampaignEx campaignEx = (CampaignEx) obj2;
                    b.this.a(H5DownLoadManager.getInstance().getH5ResAddress(campaignEx.getAdZip()), campaignEx, i2);
                }
            } else if (i == 2) {
                Object obj3 = message.obj;
                try {
                    if (obj3 instanceof Bundle) {
                        int i3 = ((Bundle) obj3).getInt("type");
                        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i3 == 1 ? 880004 : i3 == 2 ? 880007 : i3 == 3 ? 880006 : 880024);
                        String string = ((Bundle) obj3).getString("msg");
                        CampaignEx campaignEx2 = (CampaignEx) ((Bundle) obj3).getSerializable("campaignex");
                        bVar.c(string);
                        bVar.a(campaignEx2);
                        b bVar2 = b.this;
                        bVar2.a(bVar, bVar2.n, b.this.o, campaignEx2);
                    }
                } catch (Exception e) {
                    com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880000);
                    bVar3.a((Throwable) e);
                    b bVar4 = b.this;
                    bVar4.a(bVar3, bVar4.n, b.this.o, (CampaignEx) null);
                }
            } else if (i == 3) {
                Object obj4 = message.obj;
                if (obj4 != null && (obj4 instanceof CampaignEx)) {
                    b bVar5 = b.this;
                    bVar5.i((CampaignEx) obj4, bVar5.o);
                }
            } else if (i == 4) {
                Object obj5 = message.obj;
                if (obj5 != null && (obj5 instanceof CampaignEx)) {
                    if (b.this.f != null) {
                        b.this.f.setEndCardReady(true);
                    }
                    b bVar6 = b.this;
                    bVar6.i((CampaignEx) obj5, bVar6.o);
                }
            } else if (i == 5 && (obj = message.obj) != null && (obj instanceof CampaignEx)) {
                if (b.this.f != null) {
                    b.this.f.setVideoReady(true);
                }
                b bVar7 = b.this;
                bVar7.i((CampaignEx) obj, bVar7.o);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        public void run() {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880010);
            b bVar2 = b.this;
            bVar2.a(bVar, bVar2.n, b.this.o, (CampaignEx) null);
        }
    }

    public class g extends com.mbridge.msdk.advanced.request.b {
        final /* synthetic */ String e;
        final /* synthetic */ int f;

        public class a implements Runnable {
            final /* synthetic */ Exception a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f5408b;
            final /* synthetic */ CampaignUnit c;

            public a(Exception exc, int i, CampaignUnit campaignUnit) {
                this.a = exc;
                this.f5408b = i;
                this.c = campaignUnit;
            }

            public void run() {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880003);
                bVar.a((Throwable) this.a);
                g gVar = g.this;
                b bVar2 = b.this;
                String str = gVar.e;
                int i = this.f5408b;
                CampaignUnit campaignUnit = this.c;
                bVar2.a(bVar, str, i, (campaignUnit == null || campaignUnit.getAds() == null || this.c.getAds().size() == 0) ? null : this.c.getAds().get(0));
            }
        }

        /* renamed from: com.mbridge.msdk.advanced.manager.b$g$b  reason: collision with other inner class name */
        public class C0156b implements Runnable {
            final /* synthetic */ String a;

            public C0156b(String str) {
                this.a = str;
            }

            public void run() {
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880002);
                bVar.c(this.a);
                g gVar = g.this;
                b.this.a(bVar, gVar.e, gVar.f, (CampaignEx) null);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(int i, String str, int i2) {
            super(i);
            this.e = str;
            this.f = i2;
        }

        public void a(CampaignUnit campaignUnit, int i) {
            try {
                b bVar = b.this;
                bVar.a(campaignUnit, i, bVar.a, this.e);
                String unused = b.this.w = campaignUnit.getRequestId();
                List unused2 = b.this.h = campaignUnit.getAds();
            } catch (Exception e2) {
                o0.b(b.z, e2.getMessage());
                o0.c(b.z, "onLoadCompaginSuccess 数据刚请求失败");
                if (b.this.x != null) {
                    b.this.x.post(new a(e2, i, campaignUnit));
                }
                b.this.f();
            }
        }

        public void b(int i, String str) {
            o0.b(b.z, str);
            String a2 = b.z;
            o0.c(a2, "onLoadCompaginFailed load failed errorCode:" + i + " msg:" + str);
            if (b.this.x != null) {
                b.this.x.post(new C0156b(str));
            }
            b.this.f();
        }
    }

    public class h extends c.a {
        final /* synthetic */ CampaignEx a;

        public h(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            this.a = campaignEx;
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.advanced.report.a.a(str, cVar, this.a, b.this.e, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
    }

    public class i implements Runnable {
        final /* synthetic */ CampaignEx a;

        public i(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void run() {
            com.mbridge.msdk.foundation.db.j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(b.this.e)).a();
            w.a(b.this.e, this.a);
        }
    }

    public class j implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5412b;

        public class a implements Runnable {
            public a() {
            }

            public void run() {
                j jVar = j.this;
                b.this.i(jVar.a, jVar.f5412b);
            }
        }

        /* renamed from: com.mbridge.msdk.advanced.manager.b$j$b  reason: collision with other inner class name */
        public class C0157b implements Runnable {
            public C0157b() {
            }

            public void run() {
                j jVar = j.this;
                b.this.i(jVar.a, jVar.f5412b);
            }
        }

        public j(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5412b = i;
        }

        public void onFailedLoad(String str, String str2) {
            C5436HISPj7KHQ7.OooO("gifurl 下载失败： ", str2, b.z);
            if (b.this.x != null) {
                b.this.x.post(new C0157b());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            C5436HISPj7KHQ7.OooO("giturl 下载成功： ", str, b.z);
            if (b.this.x != null) {
                b.this.x.post(new a());
            }
        }
    }

    public class k implements H5DownLoadManager.ZipDownloadListener {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5413b;

        public k(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5413b = i;
        }

        public void onFailed(String str, String str2) {
            C5436HISPj7KHQ7.OooO("endcard 下载失败： ", str2, b.z);
            if (b.this.f != null) {
                b.this.f.setEndCardReady(false);
            }
            Message obtain = Message.obtain();
            obtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            obtain.obj = bundle;
            b.this.x.sendMessage(obtain);
        }

        public void onSuccess(String str, String str2, boolean z) {
            C5436HISPj7KHQ7.OooO("endcard 下载成功： ", str, b.z);
            if (b.this.x != null) {
                Message obtain = Message.obtain();
                obtain.what = 4;
                obtain.obj = this.a;
                obtain.arg1 = this.f5413b;
                b.this.x.sendMessage(obtain);
            }
        }
    }

    public class l implements com.mbridge.msdk.foundation.same.image.c {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5414b;

        public class a implements Runnable {
            public a() {
            }

            public void run() {
                l lVar = l.this;
                b.this.i(lVar.a, lVar.f5414b);
            }
        }

        /* renamed from: com.mbridge.msdk.advanced.manager.b$l$b  reason: collision with other inner class name */
        public class C0158b implements Runnable {
            public C0158b() {
            }

            public void run() {
                l lVar = l.this;
                b.this.i(lVar.a, lVar.f5414b);
            }
        }

        public l(CampaignEx campaignEx, int i) {
            this.a = campaignEx;
            this.f5414b = i;
        }

        public void onFailedLoad(String str, String str2) {
            C5436HISPj7KHQ7.OooO("image 下载失败： ", str2, b.z);
            if (b.this.x != null) {
                b.this.x.post(new C0158b());
            }
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            C5436HISPj7KHQ7.OooO("image 下载成功： ", str, b.z);
            if (b.this.x != null) {
                b.this.x.post(new a());
            }
        }
    }

    public class m implements Runnable {
        final /* synthetic */ File a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5415b;
        final /* synthetic */ int c;

        public m(File file, CampaignEx campaignEx, int i) {
            this.a = file;
            this.f5415b = campaignEx;
            this.c = i;
        }

        public void run() {
            b bVar = b.this;
            bVar.a("file:////" + this.a.getAbsolutePath(), this.f5415b, this.c);
        }
    }

    public b(String str, String str2, long j2) {
        this.f5403b = str;
        this.a = str2;
    }

    /* access modifiers changed from: private */
    public void i(CampaignEx campaignEx, int i2) {
        if (d.a(this.f, campaignEx, this.f5403b, this.a) && !this.q) {
            b();
            d.a(campaignEx, this.a);
            this.q = true;
            com.mbridge.msdk.advanced.middle.b bVar = this.d;
            if (bVar != null) {
                bVar.a(campaignEx, i2);
            }
        }
    }

    private void j(CampaignEx campaignEx, int i2) {
        this.i = campaignEx;
        if (d.a(this.f, campaignEx, this.f5403b, this.a)) {
            i(campaignEx, i2);
        } else {
            e(campaignEx, i2);
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        this.v = 0;
    }

    private void g() {
        try {
            int i2 = this.v + 1;
            this.v = i2;
            com.mbridge.msdk.setting.l lVar = this.g;
            if (lVar != null) {
                if (i2 > lVar.y()) {
                }
                String str = z;
                o0.c(str, "onload 算出 下次的offset是:" + this.v);
            }
            o0.c(z, "onload 重置offset为0");
            this.v = 0;
            String str2 = z;
            o0.c(str2, "onload 算出 下次的offset是:" + this.v);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void h(CampaignEx campaignEx, int i2) {
        if (this.f.isH5Ready()) {
            i(campaignEx, i2);
            com.mbridge.msdk.advanced.report.a.a(1, "", this.a, campaignEx);
        }
    }

    public String c() {
        return com.mbridge.msdk.foundation.same.c.b(this.h);
    }

    public String d() {
        return this.w;
    }

    public void e() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.r != null) {
            this.r = null;
        }
        if (this.s != null) {
            this.s = null;
        }
    }

    private void c(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getImageUrl(), new l(campaignEx, i2));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.io.File} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.io.File} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.io.FileOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: java.io.FileOutputStream} */
    /* JADX WARNING: type inference failed for: r9v0, types: [java.io.File] */
    /* JADX WARNING: type inference failed for: r9v1 */
    /* JADX WARNING: type inference failed for: r9v7 */
    /* JADX WARNING: type inference failed for: r9v8 */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:35|36|72|73|(3:75|76|88)(1:86)) */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b2, code lost:
        r11 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0149, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x014a, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(z, r12.getMessage());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:72:0x0129 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ce A[SYNTHETIC, Splitter:B:46:0x00ce] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e4 A[Catch:{ Exception -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ff A[Catch:{ Exception -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0117 A[SYNTHETIC, Splitter:B:60:0x0117] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0120 A[SYNTHETIC, Splitter:B:65:0x0120] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0135 A[SYNTHETIC, Splitter:B:75:0x0135] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0145 A[SYNTHETIC, Splitter:B:79:0x0145] */
    /* JADX WARNING: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d(com.mbridge.msdk.foundation.entity.CampaignEx r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = "m_download_end"
            java.lang.String r1 = "8"
            java.lang.String r2 = ""
            java.lang.String r3 = "<script>"
            r4 = 880013(0xd6d8d, float:1.233161E-39)
            r5 = 0
            java.lang.String r6 = "m_download_start"
            java.lang.String r7 = r10.a     // Catch:{ Exception -> 0x00b9 }
            com.mbridge.msdk.foundation.same.report.g.a(r6, r11, r2, r7, r1)     // Catch:{ Exception -> 0x00b9 }
            java.lang.String r6 = r11.getAdHtml()     // Catch:{ Exception -> 0x00b9 }
            java.io.File r7 = new java.io.File     // Catch:{ Exception -> 0x00b9 }
            r7.<init>(r6)     // Catch:{ Exception -> 0x00b9 }
            boolean r6 = r7.exists()     // Catch:{ Exception -> 0x0046 }
            if (r6 != 0) goto L_0x00a6
            com.mbridge.msdk.foundation.same.directory.c r6 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML     // Catch:{ Exception -> 0x0046 }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.directory.e.b(r6)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r8 = r11.getAdHtml()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r8 = com.mbridge.msdk.foundation.tools.z0.b(r8)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r8 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r8)     // Catch:{ Exception -> 0x0046 }
            boolean r9 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x0046 }
            if (r9 == 0) goto L_0x0049
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0046 }
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ Exception -> 0x0046 }
            goto L_0x0049
        L_0x0043:
            r0 = move-exception
            goto L_0x011d
        L_0x0046:
            r3 = move-exception
            goto L_0x00bd
        L_0x0049:
            java.lang.String r9 = ".html"
            java.lang.String r8 = r8.concat(r9)     // Catch:{ Exception -> 0x0046 }
            java.io.File r9 = new java.io.File     // Catch:{ Exception -> 0x0046 }
            r9.<init>(r6, r8)     // Catch:{ Exception -> 0x0046 }
            boolean r6 = r9.exists()     // Catch:{ Exception -> 0x00a4 }
            if (r6 != 0) goto L_0x00a7
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a4 }
            r6.<init>(r9)     // Catch:{ Exception -> 0x00a4 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            r5.<init>(r3)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            com.mbridge.msdk.setting.util.a r3 = com.mbridge.msdk.setting.util.a.a()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            java.lang.String r3 = r3.b()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            r5.append(r3)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            java.lang.String r3 = "</script>"
            r5.append(r3)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            java.lang.String r3 = r11.getAdHtml()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            r5.append(r3)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            java.lang.String r3 = com.mbridge.msdk.MBridgeConstans.OMID_JS_SERVICE_CONTENT     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            java.lang.String r3 = com.iab.omid.library.mmadbridge.ScriptInjector.injectScriptContentIntoHtml(r3, r5)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            boolean r5 = r11.isActiveOm()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            if (r5 == 0) goto L_0x0095
            java.lang.String r3 = com.mbridge.msdk.omsdk.b.a((java.lang.String) r3)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            goto L_0x0095
        L_0x0090:
            r0 = move-exception
            goto L_0x011e
        L_0x0093:
            r3 = move-exception
            goto L_0x00a1
        L_0x0095:
            byte[] r3 = r3.getBytes()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            r6.write(r3)     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            r6.flush()     // Catch:{ Exception -> 0x0093, all -> 0x0090 }
            r5 = r6
            goto L_0x00a7
        L_0x00a1:
            r5 = r6
        L_0x00a2:
            r7 = r9
            goto L_0x00bd
        L_0x00a4:
            r3 = move-exception
            goto L_0x00a2
        L_0x00a6:
            r9 = r7
        L_0x00a7:
            java.lang.String r3 = r10.a     // Catch:{ Exception -> 0x00b5 }
            com.mbridge.msdk.foundation.same.report.g.a(r0, r11, r2, r3, r1)     // Catch:{ Exception -> 0x00b5 }
            if (r5 == 0) goto L_0x00d2
            r5.close()     // Catch:{ Exception -> 0x0129 }
            goto L_0x00d2
        L_0x00b2:
            r11 = move-exception
            goto L_0x0143
        L_0x00b5:
            r3 = move-exception
            r6 = r5
            r5 = r9
            goto L_0x00bb
        L_0x00b9:
            r3 = move-exception
            r6 = r5
        L_0x00bb:
            r7 = r5
            r5 = r6
        L_0x00bd:
            r3.printStackTrace()     // Catch:{ all -> 0x0043 }
            r11.setMraid(r2)     // Catch:{ all -> 0x0043 }
            java.lang.String r2 = r3.getMessage()     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = r10.a     // Catch:{ all -> 0x0043 }
            com.mbridge.msdk.foundation.same.report.g.a(r0, r11, r2, r3, r1)     // Catch:{ all -> 0x0043 }
            if (r5 == 0) goto L_0x00d1
            r5.close()     // Catch:{ Exception -> 0x0129 }
        L_0x00d1:
            r9 = r7
        L_0x00d2:
            boolean r0 = r9.exists()     // Catch:{ Exception -> 0x0129 }
            if (r0 == 0) goto L_0x00ff
            boolean r0 = r9.isFile()     // Catch:{ Exception -> 0x0129 }
            if (r0 == 0) goto L_0x00ff
            boolean r0 = r9.canRead()     // Catch:{ Exception -> 0x0129 }
            if (r0 == 0) goto L_0x00ff
            java.lang.String r0 = r9.getAbsolutePath()     // Catch:{ Exception -> 0x0129 }
            r11.setAdHtml(r0)     // Catch:{ Exception -> 0x0129 }
            java.lang.String r0 = z     // Catch:{ Exception -> 0x0129 }
            java.lang.String r1 = "开始渲染 HTML： "
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ Exception -> 0x0129 }
            android.os.Handler r0 = r10.x     // Catch:{ Exception -> 0x0129 }
            if (r0 == 0) goto L_0x0115
            com.mbridge.msdk.advanced.manager.b$m r1 = new com.mbridge.msdk.advanced.manager.b$m     // Catch:{ Exception -> 0x0129 }
            r1.<init>(r9, r11, r12)     // Catch:{ Exception -> 0x0129 }
            r0.post(r1)     // Catch:{ Exception -> 0x0129 }
            goto L_0x0115
        L_0x00ff:
            java.lang.String r0 = z     // Catch:{ Exception -> 0x0129 }
            java.lang.String r1 = "渲染 HTML 失败： html file write failed"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r1)     // Catch:{ Exception -> 0x0129 }
            com.mbridge.msdk.foundation.error.b r0 = new com.mbridge.msdk.foundation.error.b     // Catch:{ Exception -> 0x0129 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x0129 }
            java.lang.String r1 = r10.n     // Catch:{ Exception -> 0x0129 }
            r10.a((com.mbridge.msdk.foundation.error.b) r0, (java.lang.String) r1, (int) r12, (com.mbridge.msdk.foundation.entity.CampaignEx) r11)     // Catch:{ Exception -> 0x0129 }
            java.lang.String r1 = r10.n     // Catch:{ Exception -> 0x0129 }
            r10.a((com.mbridge.msdk.foundation.error.b) r0, (java.lang.String) r1, (int) r12, (com.mbridge.msdk.foundation.entity.CampaignEx) r11)     // Catch:{ Exception -> 0x0129 }
        L_0x0115:
            if (r5 == 0) goto L_0x0142
            r5.close()     // Catch:{ IOException -> 0x011b }
            goto L_0x0142
        L_0x011b:
            r11 = move-exception
            goto L_0x0139
        L_0x011d:
            r6 = r5
        L_0x011e:
            if (r6 == 0) goto L_0x0127
            r6.close()     // Catch:{ Exception -> 0x0128, all -> 0x0124 }
            goto L_0x0127
        L_0x0124:
            r11 = move-exception
            r5 = r6
            goto L_0x0143
        L_0x0127:
            throw r0     // Catch:{ Exception -> 0x0128, all -> 0x0124 }
        L_0x0128:
            r5 = r6
        L_0x0129:
            com.mbridge.msdk.foundation.error.b r0 = new com.mbridge.msdk.foundation.error.b     // Catch:{ all -> 0x00b2 }
            r0.<init>(r4)     // Catch:{ all -> 0x00b2 }
            java.lang.String r1 = r10.n     // Catch:{ all -> 0x00b2 }
            r10.a((com.mbridge.msdk.foundation.error.b) r0, (java.lang.String) r1, (int) r12, (com.mbridge.msdk.foundation.entity.CampaignEx) r11)     // Catch:{ all -> 0x00b2 }
            if (r5 == 0) goto L_0x0142
            r5.close()     // Catch:{ IOException -> 0x011b }
            goto L_0x0142
        L_0x0139:
            java.lang.String r12 = z
            java.lang.String r11 = r11.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11)
        L_0x0142:
            return
        L_0x0143:
            if (r5 == 0) goto L_0x0153
            r5.close()     // Catch:{ IOException -> 0x0149 }
            goto L_0x0153
        L_0x0149:
            r12 = move-exception
            java.lang.String r0 = z
            java.lang.String r12 = r12.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r12)
        L_0x0153:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.manager.b.d(com.mbridge.msdk.foundation.entity.CampaignEx, int):void");
    }

    private void f(CampaignEx campaignEx, int i2) {
        this.r = new d(campaignEx);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(campaignEx);
        com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.e, this.a, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, 298, this.r);
        if (!com.mbridge.msdk.videocommon.download.b.getInstance().b(298, this.a, campaignEx.isBidCampaign())) {
            o0.a(z, " load Video");
            com.mbridge.msdk.videocommon.download.b.getInstance().load(this.a);
            return;
        }
        o0.a(z, " load Video isReady true");
        this.f.setVideoReady(true);
        i(campaignEx, i2);
    }

    public void b(String str, int i2) {
        CampaignEx campaignEx;
        this.q = false;
        this.n = str;
        this.o = i2;
        this.i = null;
        if (this.f == null) {
            a(new com.mbridge.msdk.foundation.error.b(880030), str, i2, (CampaignEx) null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            campaignEx = d.a(this.f, this.f5403b, this.a, str, this.j, false, false);
        } else {
            campaignEx = d.a(this.f, this.f5403b, this.a, str, this.j, false, true);
        }
        long timestamp = campaignEx != null ? campaignEx.getTimestamp() : 0;
        com.mbridge.msdk.setting.l lVar = this.g;
        if (lVar == null || lVar.t() != 1 || this.f == null || campaignEx == null) {
            this.p = false;
            com.mbridge.msdk.setting.l lVar2 = this.g;
            if (lVar2 != null) {
                List<Integer> c2 = lVar2.c();
                if (c2 == null || c2.size() <= 0) {
                    this.c = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
                } else {
                    this.c = (long) (c2.get(0).intValue() * 1000);
                }
            } else {
                this.c = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            }
            String str2 = z;
            o0.a(str2, "开始从V3请求新的 offer，超时 ：" + this.c);
            if (this.g == null || timestamp <= 0 || !TextUtils.isEmpty(str)) {
                a(this.c);
                a(this.e, str, i2);
            } else if (System.currentTimeMillis() - timestamp > ((long) (this.g.v() * 1000))) {
                a(this.c);
                a(this.e, str, i2);
            } else {
                j(campaignEx, i2);
            }
        } else {
            j(campaignEx, i2);
        }
    }

    public class d implements com.mbridge.msdk.videocommon.listener.a {
        final /* synthetic */ CampaignEx a;

        public d(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void a(String str) {
            String a2 = b.z;
            o0.a(a2, "Video 下载成功： " + str);
            Message obtain = Message.obtain();
            obtain.obj = this.a;
            obtain.what = 5;
            b.this.x.sendMessage(obtain);
        }

        public void a(String str, String str2) {
            String a2 = b.z;
            o0.a(a2, "Video 下载失败： " + str);
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            obtain.obj = bundle;
            obtain.what = 2;
            b.this.x.sendMessage(obtain);
        }
    }

    /* renamed from: com.mbridge.msdk.advanced.manager.b$b  reason: collision with other inner class name */
    public class C0155b extends com.mbridge.msdk.mbsignalcommon.listener.b {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5405b;
        final /* synthetic */ long c;

        public C0155b(CampaignEx campaignEx, int i, long j) {
            this.a = campaignEx;
            this.f5405b = i;
            this.c = j;
        }

        public void a(WebView webView, int i) {
            super.a(webView, i);
            o0.b("NativeAdvancedLoadManager", "=========readyState: " + i);
            if (i == 1) {
                b.this.f.setH5Ready(true);
                com.mbridge.msdk.advanced.common.c.a(b.this.f5403b + b.this.a + this.a.getRequestId(), true);
                b.this.h(this.a, this.f5405b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "", this.c, 1);
                return;
            }
            b.this.a(this.a, "readyState 2", this.f5405b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "readyState 2", this.c, 3);
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            o0.b("NativeAdvancedLoadManager", "onReceivedError： " + i + "  " + str + "  " + str2);
            b.this.a(this.a, str, this.f5405b);
            com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, OooOOO0.SJowARcXwM("error code:", i, str), this.c, 3);
        }

        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.a(webView, sslErrorHandler, sslError);
            o0.b("NativeAdvancedLoadManager", "onReceivedSslError: " + sslError.getPrimaryError());
            b bVar = b.this;
            CampaignEx campaignEx = this.a;
            bVar.a(campaignEx, "onReceivedSslError:" + sslError.getUrl(), this.f5405b);
            Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
            CampaignEx campaignEx2 = this.a;
            String h = b.this.a;
            com.mbridge.msdk.advanced.report.a.a(d2, campaignEx2, h, "error url:" + sslError.getUrl(), this.c, 3);
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            o0.b("NativeAdvancedLoadManager", "onPageFinished");
            if (!this.a.isHasMBTplMark()) {
                b.this.f.setH5Ready(true);
                o0.b("NativeAdvancedLoadManager", "=======onPageFinished OK");
                com.mbridge.msdk.advanced.common.c.a(b.this.f5403b + b.this.a + this.a.getRequestId(), true);
                b.this.h(this.a, this.f5405b);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a, b.this.a, "", this.c, 1);
            }
            com.mbridge.msdk.advanced.signal.a.a(webView);
        }
    }

    private void e(CampaignEx campaignEx, int i2) {
        MBNativeAdvancedView mBNativeAdvancedView = this.f;
        if (mBNativeAdvancedView != null) {
            mBNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(campaignEx.getAdZip())) {
            String str = z;
            o0.a(str, "开始下载zip： " + campaignEx.getAdZip());
            g(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getAdHtml())) {
            String str2 = z;
            o0.a(str2, "开始下载HTML： " + campaignEx.getAdHtml());
            d(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            String str3 = z;
            o0.a(str3, "开始下载Video： " + campaignEx.getVideoUrlEncode());
            f(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
            String str4 = z;
            o0.a(str4, "开始下载image： " + campaignEx.getImageUrl());
            c(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getendcard_url())) {
            String str5 = z;
            o0.a(str5, "开始下载EndCard： " + campaignEx.getendcard_url());
            a(campaignEx, i2);
        }
        if (!TextUtils.isEmpty(campaignEx.getGifUrl())) {
            String str6 = z;
            o0.a(str6, "开始下载gitUrl： " + campaignEx.getGifUrl());
            b(campaignEx, i2);
        }
    }

    private void g(CampaignEx campaignEx, int i2) {
        String str;
        this.s = new a(campaignEx, i2);
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        int i3 = 0;
        if (campaignEx != null) {
            if (campaignEx.getAabEntity() != null) {
                i3 = campaignEx.getAabEntity().h3c;
            }
            str = campaignEx.getAdZip();
        } else {
            str = "";
        }
        cVar.f(i3);
        cVar.e(2);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, str, this.s);
    }

    public void a(com.mbridge.msdk.setting.l lVar) {
        this.g = lVar;
    }

    public void a(MBNativeAdvancedView mBNativeAdvancedView) {
        this.f = mBNativeAdvancedView;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public void a(int i2, int i3) {
        this.m = i2;
        this.l = i3;
    }

    private void a(long j2) {
        this.x.postDelayed(this.y, j2);
    }

    private void a(Context context, String str, int i2) {
        if (context == null) {
            try {
                a(new com.mbridge.msdk.foundation.error.b(880025), str, i2, (CampaignEx) null);
            } catch (Exception e2) {
                o0.b(z, e2.getMessage());
                com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880020);
                bVar.a((Throwable) e2);
                a(bVar, str, i2, (CampaignEx) null);
                f();
            }
        } else if (y0.a(this.a)) {
            a(new com.mbridge.msdk.foundation.error.b(880032), str, i2, (CampaignEx) null);
        } else {
            try {
                d.b(this.a);
            } catch (Throwable th) {
                o0.b(z, th.getMessage());
            }
            o0.c(z, "load 开始准备请求参数");
            MBridgeIds mBridgeIds = new MBridgeIds(this.f5403b, this.a);
            com.mbridge.msdk.advanced.request.f fVar = new com.mbridge.msdk.advanced.request.f();
            fVar.d(i2);
            fVar.c(this.v);
            fVar.a(this.u);
            fVar.b(this.m);
            fVar.a(this.l);
            com.mbridge.msdk.foundation.same.net.wrapper.e b2 = com.mbridge.msdk.advanced.request.e.b(context, mBridgeIds, fVar);
            if (b2 == null) {
                o0.c(z, "load 请求参数为空 load失败");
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
            new com.mbridge.msdk.advanced.request.c(context).choiceV3OrV5BySetting(1, b2, a(str, i2), str, com.mbridge.msdk.foundation.same.c.a(this.c, (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
        }
    }

    private void b() {
        this.x.removeCallbacks(this.y);
    }

    private void b(CampaignEx campaignEx, int i2) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getGifUrl(), new j(campaignEx, i2));
    }

    @NonNull
    private com.mbridge.msdk.advanced.request.b a(String str, int i2) {
        g gVar = new g(i2, str, i2);
        gVar.a(str);
        gVar.setUnitId(this.a);
        gVar.setPlacementId(this.f5403b);
        gVar.setAdType(298);
        return gVar;
    }

    /* access modifiers changed from: private */
    public void a(CampaignUnit campaignUnit, int i2, String str, String str2) {
        List<CampaignEx> a2 = a(campaignUnit);
        if (a2 == null || a2.size() <= 0) {
            o0.c(z, "onload load失败 返回的compaign没有可以用的");
            a(new com.mbridge.msdk.foundation.error.b(880033), str2, i2, (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() == 0) ? null : campaignUnit.getAds().get(0));
            return;
        }
        g();
        String str3 = z;
        o0.c(str3, "onload load成功 size:" + a2.size());
        CampaignEx campaignEx = a2.get(0);
        if (!TextUtils.isEmpty(campaignEx.getAdZip()) || (!TextUtils.isEmpty(campaignEx.getAdHtml()) && campaignEx.getAdHtml().contains("<MBTPLMARK>"))) {
            campaignEx.setHasMBTplMark(true);
            campaignEx.setIsMraid(false);
        } else {
            campaignEx.setHasMBTplMark(false);
            campaignEx.setIsMraid(true);
        }
        j(campaignEx, i2);
    }

    private List<CampaignEx> a(CampaignUnit campaignUnit) {
        if (campaignUnit == null || campaignUnit.getAds() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = campaignUnit.getAds().get(0);
        campaignEx.setCampaignUnitId(this.a);
        a(campaignEx);
        this.u = campaignUnit.getSessionId();
        if (campaignEx.getOfferType() != 99 && (!TextUtils.isEmpty(campaignEx.getAdZip()) || !TextUtils.isEmpty(campaignEx.getAdHtml()))) {
            if (t0.c(campaignEx)) {
                campaignEx.setRtinsType(t0.c(this.e, campaignEx.getPackageName()) ? 1 : 2);
            }
            if (com.mbridge.msdk.foundation.same.c.b(this.e, campaignEx)) {
                arrayList.add(campaignEx);
            } else {
                t0.a(this.a, campaignEx, com.mbridge.msdk.foundation.same.a.x);
            }
            a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
        }
        return arrayList;
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.e, cVar, new h(campaignEx, aVar));
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        new Thread(new i(campaignEx)).start();
    }

    public void a(com.mbridge.msdk.advanced.middle.b bVar) {
        this.d = bVar;
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, String str, int i2, CampaignEx campaignEx) {
        if (this.p) {
            this.p = false;
            a(bVar, i2, str);
            return;
        }
        if (bVar != null) {
            bVar.a(campaignEx);
        }
        a(bVar, i2, campaignEx);
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i2, String str) {
        CampaignEx a2 = d.a(this.f, this.f5403b, this.a, str, this.j, true, true);
        if (a2 != null) {
            o0.b(z, "load failed cache ");
            j(a2, i2);
            return;
        }
        a(bVar, i2, a2);
    }

    private void a(com.mbridge.msdk.foundation.error.b bVar, int i2, CampaignEx campaignEx) {
        if (!this.q) {
            b();
            if (bVar != null) {
                String str = z;
                o0.b(str, "real failed: " + bVar.g());
            }
            this.q = true;
            com.mbridge.msdk.advanced.middle.b bVar2 = this.d;
            if (bVar2 != null) {
                bVar2.a(bVar, i2);
            }
        }
    }

    private void a(CampaignEx campaignEx, int i2) {
        String str;
        this.t = new k(campaignEx, i2);
        int i3 = 0;
        if (campaignEx != null) {
            if (campaignEx.getAabEntity() != null) {
                i3 = campaignEx.getAabEntity().h3c;
            }
            str = campaignEx.getendcard_url();
        } else {
            str = "";
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a(campaignEx);
        cVar.f(i3);
        H5DownLoadManager.getInstance().downloadH5Res(cVar, str, this.t);
    }

    /* access modifiers changed from: private */
    public void a(String str, CampaignEx campaignEx, int i2) {
        MBNativeAdvancedView mBNativeAdvancedView = this.f;
        if (mBNativeAdvancedView != null && mBNativeAdvancedView.getAdvancedNativeWebview() != null) {
            com.mbridge.msdk.advanced.report.a.b(this.a, campaignEx);
            com.mbridge.msdk.advanced.signal.b bVar = new com.mbridge.msdk.advanced.signal.b(this.f.getContext(), this.f5403b, this.a);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            bVar.a((List<CampaignEx>) arrayList);
            bVar.a(this.j);
            bVar.b(this.k);
            this.f.setAdvancedNativeSignalCommunicationImpl(bVar);
            long currentTimeMillis = System.currentTimeMillis();
            MBNativeAdvancedWebview advancedNativeWebview = this.f.getAdvancedNativeWebview();
            if (advancedNativeWebview == null) {
                a(campaignEx, "webview is null", i2);
            } else if (advancedNativeWebview.isDestoryed()) {
                a(campaignEx, "webview is destroyed", i2);
            } else {
                advancedNativeWebview.setWebViewListener(new C0155b(campaignEx, i2, currentTimeMillis));
                if (!advancedNativeWebview.isDestoryed()) {
                    C5436HISPj7KHQ7.OooOOo("=======开始渲染: ", str, z);
                    Handler handler = this.x;
                    if (handler != null) {
                        handler.post(new c(advancedNativeWebview, str));
                        return;
                    }
                    return;
                }
                a(new com.mbridge.msdk.foundation.error.b(880031), this.n, i2, campaignEx);
                com.mbridge.msdk.advanced.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, this.a, "webview had destory", currentTimeMillis, 3);
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, int i2) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880009);
        bVar.c(str);
        a(bVar, this.n, i2, campaignEx);
        com.mbridge.msdk.advanced.report.a.a(2, str, this.a, campaignEx);
    }

    public String a(String str) {
        int j2;
        if (this.i == null) {
            return "";
        }
        try {
            com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.a, this.i.getId() + this.i.getVideoUrlEncode() + this.i.getBidToken());
            if (a2 == null || (j2 = a2.j()) != 5) {
                return str;
            }
            String k2 = a2.k();
            if (!new File(k2).exists()) {
                return str;
            }
            String str2 = z;
            o0.b(str2, "本地已下载完 拿本地播放地址：" + k2 + " state：" + j2);
            return k2;
        } catch (Exception e2) {
            o0.b(z, e2.getMessage());
            return str;
        }
    }

    /* access modifiers changed from: private */
    public void a(CampaignEx campaignEx, String str, boolean z2, String str2) {
        try {
            com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m();
            mVar.e(2);
            mVar.j("m_download_end");
            if (campaignEx != null) {
                mVar.b(campaignEx.isMraid() ? com.mbridge.msdk.foundation.entity.m.N : com.mbridge.msdk.foundation.entity.m.O);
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
                o0.b(z, e2.getMessage());
            }
        }
    }
}
