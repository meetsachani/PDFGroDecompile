package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.videocommon.setting.c;
import java.io.File;
import java.io.Serializable;
import java.net.URL;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class a implements Serializable {
    private int A;
    private File B;
    /* access modifiers changed from: private */
    public int C = 1;
    private int D;
    private int E;
    private int F;
    private boolean G = false;
    private l H;
    private c I;
    private l J;
    private boolean K = false;
    private boolean L = false;
    private boolean M = false;
    private boolean N = false;
    private boolean O = false;
    private boolean P = false;
    private boolean Q = false;
    private OnDownloadStateListener R = new C0260a();
    private OnProgressStateListener S = new b();
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private int f6241b = 1;
    /* access modifiers changed from: private */
    public int c;
    /* access modifiers changed from: private */
    public boolean d = false;
    /* access modifiers changed from: private */
    public volatile int e = 0;
    private CopyOnWriteArrayList<c> f = new CopyOnWriteArrayList<>();
    private com.mbridge.msdk.videocommon.listener.a g;
    private com.mbridge.msdk.videocommon.listener.a h;
    /* access modifiers changed from: private */
    public CampaignEx i;
    private String j;
    private Context k;
    /* access modifiers changed from: private */
    public long l;
    /* access modifiers changed from: private */
    public String m;
    private String n;
    /* access modifiers changed from: private */
    public long o = 0;
    /* access modifiers changed from: private */
    public String p;
    private boolean q = false;
    private long r;
    /* access modifiers changed from: private */
    public int s = 100;
    private boolean t = false;
    /* access modifiers changed from: private */
    public m u;
    private boolean v = false;
    private String w;
    /* access modifiers changed from: private */
    public DownloadRequest x;
    /* access modifiers changed from: private */
    public int y;
    /* access modifiers changed from: private */
    public boolean z;

    /* renamed from: com.mbridge.msdk.videocommon.download.a$a  reason: collision with other inner class name */
    public class C0260a implements OnDownloadStateListener {
        public C0260a() {
        }

        public void onCancelDownload(DownloadMessage downloadMessage) {
        }

        public void onDownloadComplete(DownloadMessage downloadMessage) {
            String str;
            try {
                o0.b("CampaignDownLoadTask", "onDownloadComplete callback : " + a.this.o + "    " + a.this.l);
                if (a.this.u == null) {
                    m unused = a.this.u = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                }
                a.this.u.a(a.this.m, a.this.o, 5);
                if (downloadMessage != null) {
                    try {
                        str = (String) downloadMessage.getExtra("responseHeaders");
                    } catch (Throwable th) {
                        o0.b("CampaignDownLoadTask", th.getMessage());
                    }
                    a aVar = a.this;
                    aVar.a(aVar.o, true, str);
                    a.this.u.a(a.this.m, a.this.o, 5);
                    a aVar2 = a.this;
                    aVar2.a(aVar2.o, true, "");
                    a.this.a(1, true, "");
                }
                str = "";
                a aVar3 = a.this;
                aVar3.a(aVar3.o, true, str);
                a.this.u.a(a.this.m, a.this.o, 5);
                a aVar22 = a.this;
                aVar22.a(aVar22.o, true, "");
                a.this.a(1, true, "");
            } catch (Exception e) {
                o0.b("CampaignDownLoadTask", e.getMessage());
            }
        }

        public void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            if (a.this.x != null && a.this.x.getStatus() != DownloadStatus.CANCELLED) {
                e eVar = new e();
                eVar.a("cache", a.this.x.get("cache", "2"));
                a aVar = a.this;
                aVar.a(aVar.i, eVar);
                String message = (downloadError == null || downloadError.getException() == null) ? "Video Download Error" : downloadError.getException().getMessage();
                a.this.m();
                a.this.a(3, message, "");
                a.this.b(message);
                a aVar2 = a.this;
                aVar2.a(3, aVar2.z, message);
            }
        }

        public void onDownloadStart(DownloadMessage downloadMessage) {
            int unused = a.this.e = 1;
            if (a.this.u == null) {
                m unused2 = a.this.u = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
            }
            a.this.u.a(a.this.i, a.this.l, a.this.p, a.this.e);
        }
    }

    public class b implements OnProgressStateListener {
        public b() {
        }

        public void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                e eVar = new e();
                eVar.a("cache", a.this.x.get("cache", "2"));
                a aVar = a.this;
                aVar.a(aVar.i, eVar);
                long unused = a.this.o = downloadProgress.getCurrent();
                long unused2 = a.this.l = downloadProgress.getTotal();
                int unused3 = a.this.y = downloadProgress.getCurrentDownloadRate();
                if (a.this.s != 100 && downloadProgress.getCurrentDownloadRate() >= a.this.s) {
                    o0.b("CampaignDownLoadTask", "Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate = " + a.this.s + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + a.this.c);
                    if (!a.this.d) {
                        boolean unused4 = a.this.d = true;
                        if (!a.this.z) {
                            a.this.a(1, true, "");
                            a.this.a(downloadProgress.getCurrent(), false, "");
                        }
                        if (a.this.x != null && a.this.C == 2 && !a.this.z) {
                            a.this.x.cancel(downloadMessage);
                        }
                    }
                }
            } catch (Exception e) {
                o0.b("CampaignDownLoadTask", e.getMessage());
            }
        }
    }

    public a(Context context, CampaignEx campaignEx, String str, int i2) {
        if (context != null || campaignEx != null) {
            com.mbridge.msdk.setting.g b2 = h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
            if (b2 != null) {
                this.G = b2.D0();
            }
            this.D = com.mbridge.msdk.foundation.same.a.u;
            this.E = com.mbridge.msdk.foundation.same.a.v;
            this.F = com.mbridge.msdk.foundation.same.a.t;
            this.r = System.currentTimeMillis();
            this.k = com.mbridge.msdk.foundation.controller.c.m().d();
            this.i = campaignEx;
            this.j = str;
            this.f6241b = i2;
            if (campaignEx != null) {
                this.m = campaignEx.getVideoUrlEncode();
            }
            this.w = m0.d(this.m);
            this.n = com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_VC) + File.separator;
            this.p = this.n + this.w;
            o0.c("CampaignDownLoadTask", this.i.getAppName() + " videoLocalPath:" + this.p + " videoUrl: " + this.i.getVideoUrlEncode() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.s);
            l();
        }
    }

    private void u() {
        m a2 = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        com.mbridge.msdk.foundation.entity.l b2 = a2.b(this.m, "");
        if (b2 != null) {
            this.o = b2.c();
            if (this.e != 2) {
                this.e = b2.b();
            }
            if (this.e == 1) {
                this.e = 2;
            }
            this.l = (long) b2.d();
            if (b2.a() > 0) {
                this.r = b2.a();
            }
            if (this.e == 5) {
                if (Objects.exists(new File(this.n + this.w), this.n, this.w)) {
                    this.p = this.n + this.w;
                } else {
                    a();
                }
            } else if (this.e != 0) {
                this.p = this.n + this.w;
            }
        } else {
            a2.a(this.m, this.r);
        }
        try {
            long j2 = this.l;
            if (j2 > 0 && this.o * 100 >= j2 * ((long) c(this.i))) {
                if (c(this.i) != 100) {
                    if (this.e != 5) {
                        return;
                    }
                }
                e eVar = new e();
                eVar.a("cache", 1);
                a(this.i, eVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public boolean o() {
        return this.v;
    }

    public boolean p() {
        return this.L;
    }

    public boolean q() {
        return this.Q;
    }

    public boolean r() {
        return this.N;
    }

    public boolean s() {
        return this.M;
    }

    public void t() {
        if (this.f != null) {
            this.f = null;
        }
    }

    public void v() {
        if (!this.Q) {
            try {
                this.z = true;
                if (this.C == 1) {
                    o0.b("CampaignDownLoadTask", "Can not call resume(), because videoCtnType = " + this.C);
                } else if (this.f6241b == 3) {
                    o0.b("CampaignDownLoadTask", "Can not call resume(), because dlnet = " + this.f6241b);
                } else {
                    o0.b("CampaignDownLoadTask", "resume()");
                    this.O = false;
                    this.P = false;
                    DownloadMessage downloadMessage = new DownloadMessage(new Object(), this.m, this.w, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
                    downloadMessage.setUseCronetDownload(a(this.i));
                    DownloadRequest<?> a2 = a(downloadMessage, this.R, this.S, "2");
                    this.x = a2;
                    a2.start();
                }
            } catch (Exception e2) {
                o0.b("CampaignDownLoadTask", e2.getMessage());
            }
        }
    }

    public void w() {
        o0.b("CampaignDownLoadTask", "start()");
        try {
            if (!TextUtils.isEmpty(this.m)) {
                if (d() != null) {
                    o0.b("CampaignDownLoadTask", new URL(d()).getPath());
                }
                if (this.s == 0 && this.C == 2) {
                    o0.b("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                    return;
                }
                DownloadRequest downloadRequest = this.x;
                if (downloadRequest != null) {
                    downloadRequest.start();
                }
            }
        } catch (Throwable unused) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.g;
            if (aVar != null) {
                aVar.a("VideoUrl is not illegal, Please check it.", "");
            }
            com.mbridge.msdk.videocommon.listener.a aVar2 = this.h;
            if (aVar2 != null) {
                aVar2.a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    public void x() {
        o0.b("CampaignDownLoadTask", "startForLoadRefactor()");
        try {
            if (TextUtils.isEmpty(this.m)) {
                com.mbridge.msdk.videocommon.listener.a aVar = this.g;
                if (aVar != null) {
                    aVar.a(this.m);
                    return;
                }
                return;
            }
            if (d() != null) {
                o0.b("CampaignDownLoadTask", new URL(d()).getPath());
            }
            if (this.f6241b == 3) {
                o0.b("CampaignDownLoadTask", "startForLoadRefactor: Dlnet is 3, Will callback.");
                com.mbridge.msdk.videocommon.listener.a aVar2 = this.g;
                if (aVar2 != null) {
                    aVar2.a(this.m);
                }
            } else if (this.s == 0 && this.C == 2) {
                o0.b("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.g;
                if (aVar3 != null) {
                    aVar3.a(this.m);
                }
            } else {
                try {
                    if (this.e == 5 && Utils.getDownloadRate(this.l, this.o) >= this.s) {
                        if (Objects.exists(new File(this.n + this.w), this.n, this.w)) {
                            this.p = this.n + this.w;
                            com.mbridge.msdk.videocommon.listener.a aVar4 = this.g;
                            if (aVar4 != null) {
                                aVar4.a(this.m);
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e2) {
                    o0.b("CampaignDownLoadTask", "startForLoadRefactor: " + e2.getMessage());
                }
                DownloadRequest downloadRequest = this.x;
                if (downloadRequest != null) {
                    downloadRequest.start();
                }
            }
        } catch (Throwable unused) {
            com.mbridge.msdk.videocommon.listener.a aVar5 = this.g;
            if (aVar5 != null) {
                aVar5.a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    private void l() {
        File file;
        File file2;
        try {
            if (!TextUtils.isEmpty(this.m)) {
                if (!TextUtils.isEmpty(this.n)) {
                    file = new File(this.n);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                } else {
                    file = null;
                }
                if (file != null && file.exists() && ((file2 = this.B) == null || !file2.exists())) {
                    File file3 = new File(file + "/.nomedia");
                    this.B = file3;
                    if (!file3.exists()) {
                        this.B.createNewFile();
                    }
                }
                u();
                a(this.m);
            }
        } catch (Exception e2) {
            o0.c("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void m() {
        try {
            t0.a(this.j, this.i, com.mbridge.msdk.foundation.same.a.x);
        } catch (Exception e2) {
            o0.b("CampaignDownLoadTask", e2.getMessage());
        }
    }

    public void c(boolean z2) {
        this.L = z2;
    }

    public String d() {
        return this.m;
    }

    public void e(boolean z2) {
        this.N = z2;
    }

    public void f(boolean z2) {
        this.M = z2;
    }

    public String g() {
        if (this.Q) {
            try {
                File file = new File(this.p);
                if (!file.exists() || !file.isFile()) {
                    return this.m;
                }
                return this.p;
            } catch (Exception e2) {
                o0.b("CampaignDownLoadTask", e2.getMessage());
                return this.m;
            }
        } else {
            try {
                File file2 = new File(this.p);
                if (Objects.exists(file2, this.n, this.w) && file2.isFile()) {
                    return this.p;
                }
            } catch (Exception e3) {
                o0.b("CampaignDownLoadTask", e3.getMessage());
            }
            return this.m;
        }
    }

    public long h() {
        return this.o;
    }

    public long i() {
        return this.r;
    }

    public int j() {
        return this.e;
    }

    public String k() {
        return this.p;
    }

    public boolean n() {
        return this.K;
    }

    public void c(int i2) {
        this.f6241b = i2;
    }

    public void d(boolean z2) {
        this.q = z2;
    }

    public long e() {
        return this.l;
    }

    public String f() {
        String str = "";
        if (this.f6241b == 3) {
            return str;
        }
        String str2 = this.n + this.w;
        File file = new File(str2);
        try {
            if (!Objects.exists(file, this.n, this.w)) {
                str = "file is not exist ";
            } else if (!file.isFile()) {
                str = "file is not file ";
            } else if (!file.canRead()) {
                str = "file can not read ";
            } else if (file.length() > 0) {
                this.p = str2;
            } else {
                str = "file length is 0 ";
            }
        } catch (Throwable th) {
            o0.b("CampaignDownLoadTask", th.getMessage());
            str = th.getMessage();
        }
        if (this.e == 5 && !TextUtils.isEmpty(str)) {
            a();
        }
        return str;
    }

    public void b(int i2) {
        this.c = i2;
    }

    public CampaignEx c() {
        return this.i;
    }

    public void d(int i2) {
        o0.a("CampaignDownLoadTask", "set ready rate: " + i2);
        this.s = i2;
    }

    public void e(CampaignEx campaignEx) {
        this.i = campaignEx;
    }

    private int c(CampaignEx campaignEx) {
        int i2;
        if (campaignEx == null) {
            return 100;
        }
        if (campaignEx.getReady_rate() != -1) {
            i2 = campaignEx.getReady_rate();
            o0.a("CampaignDownLoadTask", "ready_rate(campaign): " + i2);
        } else {
            i2 = d(campaignEx);
            o0.a("CampaignDownLoadTask", "ready_rate(reward_unit_setting): " + i2);
        }
        try {
            return Math.max(i2, 0);
        } catch (Exception unused) {
            return 100;
        }
    }

    public void b(boolean z2) {
        this.v = z2;
    }

    public void e(int i2) {
        this.C = i2;
    }

    private int d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 100;
        }
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.H == null) {
                    this.H = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return this.H.C();
            } else if (campaignEx.getAdType() == 42) {
                if (this.J == null) {
                    this.J = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return b((CampaignEx) null);
            } else {
                if (this.I == null) {
                    this.I = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j, false);
                }
                return this.I.w();
            }
        } catch (Throwable th) {
            o0.b("CampaignDownLoadTask", th.getMessage(), th);
            return 100;
        }
    }

    public void b(String str) {
        com.mbridge.msdk.videocommon.listener.a aVar = this.g;
        if (aVar != null) {
            aVar.a(str, this.m);
        }
        com.mbridge.msdk.videocommon.listener.a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.a(str, this.m);
        }
        C5436HISPj7KHQ7.OooOOo("Video download stop : ", str, "CampaignDownLoadTask");
        if (this.e != 4 && this.e != 2 && this.e != 5) {
            this.e = 4;
            CampaignEx campaignEx = this.i;
            if (campaignEx == null || campaignEx.getRsIgnoreCheckRule() == null || this.i.getRsIgnoreCheckRule().size() <= 0 || !this.i.getRsIgnoreCheckRule().contains(0)) {
                a(this.o, this.e);
            } else {
                o0.c("CampaignDownLoadTask", "Is not check video download status");
            }
        }
    }

    public void a(boolean z2) {
        this.K = z2;
    }

    public void a(int i2, int i3) {
        this.e = i2;
        if (this.u == null) {
            this.u = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        this.u.a(this.m, (long) i3, i2);
    }

    public void c(String str) {
        m();
        a(2, str, "");
        this.e = 4;
    }

    public void a(int i2) {
        this.A = i2;
    }

    public void a(String str) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            this.h.a("VideoUrl is NULL, Please check it.", "");
        } else if (this.e == 1) {
            o0.a("CampaignDownLoadTask", "Run : Task is RUNNING, Will return.");
        } else if (this.e == 5 && Utils.getDownloadRate(this.l, this.o) >= this.s) {
            o0.a("CampaignDownLoadTask", "Run : Video Done, Will callback.");
            com.mbridge.msdk.videocommon.listener.a aVar = this.g;
            if (aVar != null) {
                aVar.a(this.m);
            }
            com.mbridge.msdk.videocommon.listener.a aVar2 = this.h;
            if (aVar2 != null) {
                aVar2.a(this.m);
            }
            try {
                File file = new File(this.p);
                if (Objects.exists(file, this.n, this.w) && file.isFile()) {
                    file.setLastModified(System.currentTimeMillis());
                }
            } catch (Exception e2) {
                o0.b("CampaignDownLoadTask", e2.getMessage());
            }
            e eVar = new e();
            eVar.a("cache", 1);
            a(this.i, eVar);
        } else if (this.f6241b == 3) {
            o0.a("CampaignDownLoadTask", "Run : Dlnet is 3, Will callback.");
            a(0, false, "");
            e eVar2 = new e();
            eVar2.a("cache", 1);
            a(this.i, eVar2);
        } else {
            try {
                i2 = c(this.i);
            } catch (Exception unused) {
                i2 = 100;
            }
            d(i2);
            if (i2 == 0) {
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.g;
                if (aVar3 != null) {
                    aVar3.a(this.m);
                }
                com.mbridge.msdk.videocommon.listener.a aVar4 = this.h;
                if (aVar4 != null) {
                    aVar4.a(this.m);
                }
            }
            DownloadMessage downloadMessage = new DownloadMessage(this.i, str, this.w, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
            downloadMessage.setUseCronetDownload(a(this.i));
            downloadMessage.addExtra("resource_type", 4);
            this.x = a(downloadMessage, this.R, this.S, "1");
        }
    }

    private int b(CampaignEx campaignEx) {
        try {
            l lVar = this.J;
            if (lVar != null) {
                return lVar.C();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CampaignDownLoadTask", e2.getMessage());
            }
        }
        return 100;
    }

    public void b(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.h = aVar;
    }

    public void b() {
        try {
            a();
            CampaignEx campaignEx = this.i;
            if (campaignEx == null || campaignEx.getPlayable_ads_without_video() != 2) {
                com.mbridge.msdk.videocommon.cache.a a2 = com.mbridge.msdk.videocommon.cache.a.a();
                if (a2 != null) {
                    a2.a(this.i);
                }
                this.e = 0;
            }
        } catch (Exception unused) {
            o0.b("CampaignDownLoadTask", "del file is failed");
        } finally {
            this.e = 0;
        }
    }

    private DownloadRequest<?> a(DownloadMessage downloadMessage, OnDownloadStateListener onDownloadStateListener, OnProgressStateListener onProgressStateListener, String str) {
        return MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout((long) this.D).withConnectTimeout((long) this.F).withWriteTimeout((long) this.E).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.n).withDownloadStateListener(onDownloadStateListener).withProgressStateListener(onProgressStateListener).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).with("do_us_fi_re", Boolean.toString(this.G)).with("download_scene", "download_video").with(CampaignEx.JSON_KEY_READY_RATE, String.valueOf(this.s)).with("scenes", str).build();
    }

    public void a(long j2, boolean z2, String str) {
        m mVar;
        StringBuilder sb = new StringBuilder("setStateToDone 下载完成  ： mProgressSize");
        sb.append(this.o);
        OooOOO0.OooOOo(sb, "  progressSize ", j2, "  ");
        sb.append(this.y);
        sb.append("%   FileSize : ");
        sb.append(this.l);
        sb.append("  ");
        sb.append(this.i.getAppName());
        o0.b("CampaignDownLoadTask", sb.toString());
        long j3 = 0;
        if (this.s != 100 || this.f6241b == 3 || j2 == this.l || z2) {
            this.e = 5;
            if (j2 == this.l) {
                a(1, "", str);
            }
            long j4 = this.l;
            if (!(j4 == 0 || (mVar = this.u) == null)) {
                mVar.b(this.m, j4);
            }
            this.a = false;
            a(j2, this.e);
            return;
        }
        File file = new File(this.p);
        if (Objects.exists(file, this.n, this.w)) {
            j3 = file.length();
        }
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("progressSize = ", " fileSize = ", j2);
        OooOO0o.append(this.l);
        OooOO0o.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        OooOO0o.append(z2);
        OooOO0o.append(" absFileSize = ");
        OooOO0o.append(j3);
        o0.b("CampaignDownLoadTask", OooOO0o.toString());
        b("File size is not match witch download size.");
    }

    public void a(c cVar) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(cVar);
        }
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.g = aVar;
    }

    private void a(long j2, int i2) {
        this.o = j2;
        int i3 = this.s;
        if (100 * j2 >= ((long) i3) * this.l && !this.t && i2 != 4) {
            if (i3 != 100 || i2 == 5) {
                this.t = true;
                o0.b("CampaignDownLoadTask", "UpdateListener : state: " + i2 + " progress : " + j2);
                String f2 = f();
                if (TextUtils.isEmpty(f2)) {
                    com.mbridge.msdk.videocommon.listener.a aVar = this.g;
                    if (aVar != null) {
                        aVar.a(this.m);
                    }
                    com.mbridge.msdk.videocommon.listener.a aVar2 = this.h;
                    if (aVar2 != null) {
                        aVar2.a(this.m);
                    }
                } else {
                    com.mbridge.msdk.videocommon.listener.a aVar3 = this.g;
                    if (aVar3 != null) {
                        aVar3.a(C0810OooO0o.OooO0o("file is not effective ", f2), this.m);
                    }
                    com.mbridge.msdk.videocommon.listener.a aVar4 = this.h;
                    if (aVar4 != null) {
                        aVar4.a(C0810OooO0o.OooO0o("file is not effective ", f2), this.m);
                    }
                }
            } else {
                this.e = 5;
                return;
            }
        }
        if (!this.a && j2 > 0) {
            this.a = true;
            if (this.u == null) {
                this.u = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
            }
            this.u.a(this.m, j2, this.e);
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            Iterator<c> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                c next = it2.next();
                if (next != null) {
                    next.onProgress(j2, i2);
                }
            }
        }
    }

    private void a() {
        if (this.u == null) {
            this.u = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        try {
            this.u.a(this.m);
            if (!q0.a().a("r_d_v_b_l", true)) {
                File file = new File(this.p);
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
            o0.b("CampaignDownLoadTask", "del DB or file failed");
        } finally {
            this.e = 0;
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2, String str, String str2) {
        long j2 = 0;
        if (this.r != 0) {
            j2 = System.currentTimeMillis() - this.r;
        }
        com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m(this.k, this.i, i2, Long.toString(j2), this.l, this.A);
        mVar.b(this.i.getId());
        mVar.v(this.i.getVideoUrlEncode());
        mVar.m(str);
        mVar.n(this.i.getRequestId());
        mVar.k(this.i.getCurrentLocalRid());
        mVar.o(this.i.getRequestIdNotice());
        mVar.u(this.j);
        mVar.q(str2);
        mVar.b(CampaignEx.JSON_KEY_READY_RATE, String.valueOf(this.s));
        mVar.b("url", this.i.getVideoUrlEncode());
        mVar.e(4);
        DownloadRequest downloadRequest = this.x;
        if (downloadRequest != null) {
            mVar.b("scenes", downloadRequest.get("scenes", ""));
            mVar.b("resumed_breakpoint", this.x.get("resumed_breakpoint", ""));
        }
        int i3 = this.A;
        if (i3 != 94 && i3 != 287) {
            n.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(mVar);
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAabEntity() != null) {
                    return campaignEx.getAabEntity().h3c;
                }
            } catch (Throwable th) {
                o0.b("CampaignDownLoadTask", th.getMessage());
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public void a(int i2, boolean z2, String str) {
        if (!this.P) {
            try {
                this.P = true;
                e eVar = new e();
                DownloadRequest downloadRequest = this.x;
                if (downloadRequest != null) {
                    eVar.a("scenes", downloadRequest.get("scenes", ""));
                    eVar.a("url", this.m);
                    eVar.a("resumed_breakpoint", this.x.get("resumed_breakpoint", ""));
                    eVar.a("h3c", "");
                }
                eVar.a("resource_type", 4);
                eVar.a("file_size", Long.valueOf(this.l));
                eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(this.s));
                eVar.a("result", Integer.valueOf(i2));
                eVar.a("reason", str);
                d.b().a("m_download_end", this.i, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(CampaignEx campaignEx, e eVar) {
        if (!this.O && campaignEx != null && eVar != null) {
            this.O = true;
            try {
                eVar.a("resource_type", 4);
                DownloadRequest downloadRequest = this.x;
                if (downloadRequest != null) {
                    eVar.a("scenes", downloadRequest.get("scenes", "1"));
                    eVar.a("resumed_breakpoint", this.x.get("resumed_breakpoint", "2"));
                } else {
                    eVar.a("scenes", "1");
                    eVar.a("resumed_breakpoint", "1");
                }
                eVar.a("url", campaignEx.getVideoUrlEncode());
                eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(c(campaignEx)));
                d.b().a("m_download_start", campaignEx, eVar);
            } catch (Exception e2) {
                o0.b("CampaignDownLoadTask", e2.getMessage());
            }
        }
    }
}
