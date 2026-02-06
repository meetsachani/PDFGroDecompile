package com.mbridge.msdk.reward.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.cache.a;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    public static String b0 = "";
    public static String c0;
    private static ConcurrentHashMap<String, Integer> d0 = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, String> e0 = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, i> f0 = new ConcurrentHashMap<>();
    private String A = "";
    /* access modifiers changed from: private */
    public ArrayList<Integer> B = new ArrayList<>(7);
    /* access modifiers changed from: private */
    public boolean C = false;
    private final Object D = new Object();
    public boolean E = false;
    int F = 25;
    int G = 1;
    /* access modifiers changed from: private */
    public List<CampaignEx> H = new ArrayList();
    private Queue<Integer> I;
    private String J;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.db.g K = null;
    private volatile boolean L = true;
    private volatile boolean M = false;
    /* access modifiers changed from: private */
    public volatile boolean N = false;
    /* access modifiers changed from: private */
    public volatile boolean O = false;
    /* access modifiers changed from: private */
    public volatile boolean P = false;
    /* access modifiers changed from: private */
    public volatile boolean Q = false;
    /* access modifiers changed from: private */
    public volatile boolean R = false;
    /* access modifiers changed from: private */
    public CopyOnWriteArrayList<CampaignEx> S;
    /* access modifiers changed from: private */
    public List<CampaignEx> T;
    volatile boolean U = false;
    volatile boolean V = false;
    volatile boolean W = false;
    volatile boolean X = false;
    volatile boolean Y = false;
    private JSONArray Z = new JSONArray();
    /* access modifiers changed from: private */
    public Context a;
    /* access modifiers changed from: private */
    public int a0 = 1;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public com.mbridge.msdk.reward.adapter.c f5815b;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.videocommon.setting.c c;
    private com.mbridge.msdk.videocommon.setting.a d;
    /* access modifiers changed from: private */
    public volatile InterVideoOutListener e;
    /* access modifiers changed from: private */
    public volatile h f;
    private String g;
    /* access modifiers changed from: private */
    public String h;
    /* access modifiers changed from: private */
    public MBridgeIds i;
    g j;
    private String k;
    /* access modifiers changed from: private */
    public volatile String l;
    /* access modifiers changed from: private */
    public String m;
    private int n = 0;
    /* access modifiers changed from: private */
    public Handler o = new b(this);
    /* access modifiers changed from: private */
    public int p = 2;
    private int q;
    private int r;
    private int s;
    /* access modifiers changed from: private */
    public boolean t = false;
    /* access modifiers changed from: private */
    public boolean u = false;
    private boolean v = false;
    private boolean w = false;
    /* access modifiers changed from: private */
    public boolean x;
    /* access modifiers changed from: private */
    public boolean y = false;
    private String z = "";

    /* renamed from: com.mbridge.msdk.reward.controller.a$a  reason: collision with other inner class name */
    public class C0213a implements com.mbridge.msdk.videocommon.net.c {
        public C0213a() {
        }

        public void a(String str) {
        }

        public void onFailed(String str) {
        }
    }

    public class c implements b.n {
        com.mbridge.msdk.foundation.same.report.metrics.c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5819b;
        final /* synthetic */ CopyOnWriteArrayList c;
        final /* synthetic */ boolean d;
        final /* synthetic */ int e;

        public c(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, boolean z, int i) {
            this.f5819b = campaignEx;
            this.c = copyOnWriteArrayList;
            this.d = z;
            this.e = i;
            this.a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        public void a(String str, String str2, String str3, String str4) {
        }

        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            String unitId = bVar == null ? "" : bVar.e().getUnitId();
            a aVar = a.this;
            aVar.c(unitId, (List<CampaignEx>) aVar.T);
            if (bVar != null) {
                bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (this.a == null) {
                this.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.a.b((List<CampaignEx>) this.c);
            this.a.a(bVar);
            if (this.d || a.this.f == null) {
                if (this.e == 1 && !a.this.X && a.this.f != null) {
                    a.this.X = true;
                    a.this.f.b(bVar, this.a);
                }
            } else if (!a.this.X) {
                a.this.X = true;
                a.this.f.b(bVar, this.a);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        public void run() {
            try {
                if (a.this.K == null) {
                    com.mbridge.msdk.foundation.db.g unused = a.this.K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d());
                }
                com.mbridge.msdk.foundation.db.h a2 = com.mbridge.msdk.foundation.db.h.a((com.mbridge.msdk.foundation.db.f) a.this.K);
                if (a2 != null) {
                    a2.b(a.this.h);
                }
            } catch (Throwable unused2) {
                o0.b("RewardVideoController", "can't find DailyPlayCapDao");
            }
        }
    }

    public class f implements Runnable {
        private final com.mbridge.msdk.reward.adapter.c a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5822b;
        private final boolean c;
        private boolean d = false;
        private int e;
        private String f;
        private com.mbridge.msdk.foundation.same.report.metrics.c g;

        public f(com.mbridge.msdk.reward.adapter.c cVar, int i, boolean z, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar2) {
            this.a = cVar;
            this.f5822b = i;
            this.c = z;
            if (cVar != null) {
                cVar.c(false);
            }
            this.f = str;
            this.g = cVar2;
        }

        public void a() {
            this.d = true;
        }

        public void run() {
            if (!this.d) {
                com.mbridge.msdk.reward.adapter.c cVar = this.a;
                if (cVar != null) {
                    cVar.c(true);
                }
                o0.b("RewardVideoController", "adSource=" + this.f5822b + " CommonCancelTimeTask mIsDevCall：" + this.c);
                a.this.a(com.mbridge.msdk.foundation.error.a.a(880023, "v3 is timeout"), this.g);
            }
        }

        public void a(int i) {
            this.e = i;
        }
    }

    public class g implements com.mbridge.msdk.reward.adapter.a {
        private com.mbridge.msdk.reward.adapter.c a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5823b;
        private f c;

        public g(com.mbridge.msdk.reward.adapter.c cVar, boolean z) {
            this.a = cVar;
            this.f5823b = z;
        }

        public void a(f fVar) {
            this.c = fVar;
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.c;
            if (fVar != null) {
                fVar.a();
                a.this.o.removeCallbacks(this.c);
            }
            if (a.this.f != null) {
                a.this.f.a(a.this.l, a.this.h, cVar);
            }
        }

        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.c;
            if (fVar != null) {
                fVar.a();
                a.this.o.removeCallbacks(this.c);
            }
            a.this.a(list);
            if (a.this.f != null) {
                if (list != null && list.size() == 1) {
                    CampaignEx campaignEx = list.get(0);
                    if (!com.mbridge.msdk.foundation.same.c.a(a.this.a, campaignEx) && campaignEx.getFilterAdsVideoCallState() == 0) {
                        if (a.this.a0 <= 1) {
                            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880020, "load exception second");
                            if (cVar != null) {
                                cVar.a(a2);
                                cVar.b(true);
                            }
                            a.this.f.a(a2, cVar);
                            return;
                        }
                        a.m(a.this);
                        return;
                    }
                }
                a.this.f.c(a.this.l, a.this.h, cVar);
            }
        }

        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.c;
            if (fVar != null) {
                fVar.a();
                a.this.o.removeCallbacks(this.c);
            }
            com.mbridge.msdk.reward.adapter.c cVar2 = this.a;
            if (cVar2 != null) {
                cVar2.a((com.mbridge.msdk.reward.adapter.a) null);
                this.a = null;
            }
            a.this.a(list);
            if (a.this.f != null) {
                a.this.f.a(bVar, cVar);
            }
        }
    }

    public final class h {
        private WeakReference<InterVideoOutListener> a;

        /* renamed from: b  reason: collision with root package name */
        private volatile AtomicInteger f5824b;
        private Handler c;
        private String d;
        private boolean e;

        public /* synthetic */ h(a aVar, InterVideoOutListener interVideoOutListener, Handler handler, String str, C0213a aVar2) {
            this(interVideoOutListener, handler, str);
        }

        public void c(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f5824b.get() != 2 && this.c != null) {
                a.m(a.this);
                this.f5824b.set(2);
                if (!a.this.O) {
                    boolean unused = a.this.O = true;
                    if (cVar == null) {
                        cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    cVar.b((List<CampaignEx>) a.this.H);
                    a.this.a("2000048", cVar, interVideoOutListener);
                    if (interVideoOutListener != null) {
                        Message obtain = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                        bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                        bundle.putString("metrics_data_lrid", cVar.o());
                        obtain.setData(bundle);
                        obtain.obj = str2;
                        obtain.what = 9;
                        this.c.sendMessage(obtain);
                    }
                }
            }
        }

        public void d(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f5824b.get() != 2 && this.c != null) {
                if (this.f5824b.get() == 1) {
                    this.f5824b.set(3);
                }
                if (!a.this.O) {
                    boolean unused = a.this.O = true;
                    if (cVar == null) {
                        cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    cVar.a(true);
                    cVar.b((List<CampaignEx>) a.this.H);
                    a.this.a("2000048", cVar, interVideoOutListener);
                    if (interVideoOutListener != null) {
                        Message obtain = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                        bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                        bundle.putSerializable("metrics_data_lrid", cVar.o());
                        obtain.setData(bundle);
                        obtain.obj = str2;
                        obtain.what = 9;
                        this.c.sendMessage(obtain);
                    }
                    if (a.this.P) {
                        this.f5824b.set(2);
                    }
                }
            }
        }

        private h(InterVideoOutListener interVideoOutListener, Handler handler, String str) {
            this.a = new WeakReference<>(interVideoOutListener);
            this.f5824b = new AtomicInteger(0);
            this.c = handler;
            this.d = str;
        }

        /* access modifiers changed from: private */
        public void b(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.c != null && !a.this.N) {
                boolean unused = a.this.N = true;
                a.this.a("2000127", cVar, interVideoOutListener);
                if (interVideoOutListener != null) {
                    Message obtain = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                    bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, true);
                    if (cVar != null) {
                        bundle.putString("metrics_data_lrid", cVar.o());
                    }
                    obtain.setData(bundle);
                    obtain.obj = str2;
                    obtain.what = 17;
                    this.c.sendMessage(obtain);
                    if (q0.a().a("l_s_i_l_v_s", false)) {
                        d(str, str2, cVar);
                    }
                }
            }
        }

        /* access modifiers changed from: private */
        public int a() {
            return this.f5824b.get();
        }

        /* access modifiers changed from: private */
        public void a(int i) {
            this.f5824b.set(i);
        }

        /* access modifiers changed from: private */
        public void a(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if ((this.f5824b.get() == 1 || this.f5824b.get() == 3) && this.c != null && !a.this.N) {
                boolean unused = a.this.N = true;
                a.this.a("2000127", cVar, interVideoOutListener);
                if (interVideoOutListener != null) {
                    Message obtain = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                    bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, false);
                    if (cVar != null) {
                        bundle.putString("metrics_data_lrid", cVar.o());
                    }
                    obtain.setData(bundle);
                    obtain.obj = str2;
                    obtain.what = 17;
                    this.c.sendMessage(obtain);
                    if (q0.a().a("l_s_i_l_v_s", false)) {
                        c(str, str2, cVar);
                    }
                }
            }
        }

        /* access modifiers changed from: private */
        public void b(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.a;
            a.this.a("2000047", cVar, weakReference != null ? weakReference.get() : null);
            if (this.c != null) {
                Message obtain = Message.obtain();
                obtain.obj = str;
                obtain.what = 18;
                if (cVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", cVar.o());
                    obtain.setData(bundle);
                }
                this.c.sendMessage(obtain);
            }
        }

        public void a(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            String str;
            CampaignEx campaignEx;
            if (bVar == null || cVar == null) {
                str = "";
            } else {
                str = bVar.g();
                cVar.a(bVar);
            }
            InterVideoOutListener interVideoOutListener = null;
            if (a.this.f5815b != null && a.this.a0 == 1) {
                a.this.f5815b.a((com.mbridge.msdk.reward.adapter.a) a.this.j);
                CopyOnWriteArrayList<CampaignEx> f2 = a.this.f5815b.f();
                CampaignEx campaignEx2 = (a.this.H == null || a.this.H.size() == 0) ? null : (CampaignEx) a.this.H.get(0);
                if (campaignEx2 == null) {
                    if (f2 == null || f2.size() == 0) {
                        campaignEx = null;
                        if (a.this.u || ((campaignEx != null && !TextUtils.isEmpty(campaignEx.getNLRid())) || (!(f2 == null || f2.size() == 0) || !a.this.f5815b.a(campaignEx, true, bVar, 2, cVar)))) {
                            a.this.f5815b.a((com.mbridge.msdk.reward.adapter.a) null);
                        } else {
                            return;
                        }
                    } else {
                        campaignEx2 = f2.get(0);
                    }
                }
                campaignEx = campaignEx2;
                if (a.this.u) {
                }
                a.this.f5815b.a((com.mbridge.msdk.reward.adapter.a) null);
            }
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.a;
            if (weakReference != null) {
                interVideoOutListener = weakReference.get();
            }
            if (this.f5824b.get() != 2 && this.c != null) {
                boolean unused = a.this.P = true;
                if (!a.this.R || str.contains("resource load timeout")) {
                    boolean unused2 = a.this.Q = true;
                }
                if (a.this.O) {
                    this.f5824b.set(2);
                }
                if (a.this.P && a.this.Q && !a.this.O) {
                    if (a.this.a0 > 1) {
                        a.m(a.this);
                        a.this.f5815b.a((com.mbridge.msdk.reward.adapter.a) a.this.j);
                        return;
                    }
                    this.f5824b.set(2);
                    a.this.a("2000047", cVar, interVideoOutListener);
                    if (interVideoOutListener != null) {
                        Message obtain = Message.obtain();
                        obtain.obj = str;
                        obtain.what = 16;
                        if (cVar != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("metrics_data_lrid", cVar.o());
                            obtain.setData(bundle);
                        }
                        this.c.sendMessage(obtain);
                    }
                }
            }
        }

        /* access modifiers changed from: private */
        public void b(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            String str;
            WeakReference<InterVideoOutListener> weakReference = this.a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f5824b.get() != 2 && this.c != null) {
                boolean unused = a.this.Q = true;
                if (bVar != null) {
                    str = bVar.g();
                } else {
                    str = "";
                }
                if (str.contains("resource load timeout")) {
                    boolean unused2 = a.this.P = true;
                }
                if (a.this.Q && a.this.P && !a.this.O) {
                    this.f5824b.set(2);
                    if (interVideoOutListener != null) {
                        Message obtain = Message.obtain();
                        obtain.obj = str;
                        obtain.what = 16;
                        if (cVar != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("metrics_data_lrid", cVar.o());
                            obtain.setData(bundle);
                        }
                        this.c.sendMessage(obtain);
                    }
                    if (cVar == null) {
                        cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    cVar.a(true);
                    a.this.a("2000047", cVar, interVideoOutListener);
                }
            }
        }

        /* access modifiers changed from: private */
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.f5824b.set(2);
            b(str, cVar);
        }

        public void a(boolean z) {
            this.e = z;
        }
    }

    public final class i extends com.mbridge.msdk.video.bt.module.orglistener.b {
        /* access modifiers changed from: private */
        public a c;
        private Handler d;
        private int e;

        /* renamed from: com.mbridge.msdk.reward.controller.a$i$a  reason: collision with other inner class name */
        public class C0220a implements Runnable {
            public C0220a() {
            }

            public void run() {
                if (i.this.c != null) {
                    i.this.c.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, a.this.t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, a.this.h, true, 1));
                }
            }
        }

        public /* synthetic */ i(a aVar, a aVar2, Handler handler, C0213a aVar3) {
            this(aVar2, handler);
        }

        public void b(String str, String str2) {
            try {
                a aVar = this.c;
                if (aVar != null && aVar.e != null) {
                    try {
                        this.c.e.onVideoComplete(a.this.i);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e2.getMessage());
                        }
                    }
                    this.e = 5;
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e3.getMessage());
                }
            }
        }

        public void e() {
            a.this.B.clear();
            this.c = null;
        }

        private i(a aVar, Handler handler) {
            this.e = 0;
            this.c = aVar;
            this.d = handler;
        }

        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            String str;
            a aVar = a.this;
            aVar.E = false;
            try {
                com.mbridge.msdk.reward.candidate.a aVar2 = new com.mbridge.msdk.reward.candidate.a(aVar.h, a.this.t);
                a aVar3 = this.c;
                if (aVar3 == null || aVar3.f5815b == null) {
                    str = "";
                } else {
                    str = this.c.f5815b.H;
                }
                aVar2.a(cVar.o(), str, 3, a.b0);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e2.getMessage());
                }
            }
            try {
                a aVar4 = this.c;
                if (aVar4 != null) {
                    boolean unused = aVar4.C = true;
                    if (this.c.f5815b != null) {
                        this.c.f5815b.H = "";
                    }
                    this.c.q();
                    if (a.this.u) {
                        a.this.a();
                    }
                    a aVar5 = a.this;
                    aVar5.a("2000130", cVar, aVar5.e, "");
                    b();
                    if (this.c.e != null) {
                        this.c.e.onAdShow(a.this.i);
                        this.e = 2;
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", th.getMessage());
                }
            }
        }

        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z, com.mbridge.msdk.videocommon.entity.c cVar2) {
            try {
                a aVar = this.c;
                if (!(aVar == null || aVar.e == null)) {
                    if (cVar2 == null) {
                        cVar2 = com.mbridge.msdk.videocommon.entity.c.a(this.c.m);
                    }
                    if (a.this.u) {
                        a.this.a();
                        a.this.v();
                        com.mbridge.msdk.foundation.same.buffer.b.d(a.this.h, a.this.m());
                    }
                    this.c.e.onAdClose(a.this.i, new RewardInfo(z, cVar2.c(), String.valueOf(cVar2.a())));
                    this.e = 7;
                    boolean unused = this.c.C = false;
                    e();
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().b("2000152", cVar, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e2.getMessage());
                }
            }
        }

        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
            try {
                a aVar = a.this;
                aVar.E = false;
                if (this.c != null) {
                    if (aVar.u) {
                        a.this.a();
                    }
                    boolean unused = this.c.C = false;
                    a.this.a("2000131", cVar, this.c.e, str);
                    a();
                    if (this.c.e != null) {
                        try {
                            this.c.e.onShowFail(cVar, a.this.i, str);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("RewardVideoController", e2.getMessage());
                            }
                        }
                        this.e = 4;
                    }
                }
            } catch (Exception e3) {
                this.e = 0;
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e3.getMessage());
                }
            }
        }

        public void a(boolean z, String str, String str2) {
            try {
                a aVar = this.c;
                if (aVar != null && aVar.e != null) {
                    if (a.this.u) {
                        a.this.a();
                    }
                    boolean unused = this.c.C = false;
                    try {
                        this.c.e.onVideoAdClicked(z, a.this.i);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e2.getMessage());
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e3.getMessage());
                }
            }
        }

        public void a(boolean z, int i) {
            try {
                a aVar = this.c;
                if (aVar != null && aVar.e != null) {
                    try {
                        this.c.e.onAdCloseWithIVReward(a.this.i, new RewardInfo(z, i));
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e2.getMessage());
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e3.getMessage());
                }
            }
        }

        public void a(String str, String str2) {
            try {
                a aVar = this.c;
                if (aVar != null && aVar.e != null) {
                    try {
                        this.c.e.onEndcardShow(a.this.i);
                        com.mbridge.msdk.foundation.feedback.b b2 = com.mbridge.msdk.foundation.feedback.b.b();
                        b2.a(str2 + "_2", 2);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e2.getMessage());
                        }
                    }
                    this.e = 6;
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e3.getMessage());
                }
            }
        }

        public void a(int i, String str, String str2) {
            this.e = i;
            a aVar = this.c;
            if (aVar != null && !aVar.u && !this.c.t && this.c.c != null && this.c.c.a(this.e) && this.c.f != null && this.c.f.a() != 1 && this.c.f.a() != 3 && !a.this.B.contains(Integer.valueOf(this.e))) {
                a.this.B.add(Integer.valueOf(this.e));
                int f2 = this.c.c.f() * 1000;
                if (this.e == 4) {
                    f2 = IronSourceError.ERROR_CAPPING_VALIDATION_FAILED;
                }
                Handler handler = this.d;
                if (handler != null) {
                    handler.removeMessages(1001001);
                    this.d.sendEmptyMessageDelayed(1001001, (long) f2);
                    return;
                }
                new Handler(Looper.getMainLooper()).postDelayed(new C0220a(), (long) f2);
            }
        }
    }

    public class j {
        public j() {
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a aVar = a.this;
            int unused = aVar.a0 = aVar.a0 + 1;
            a aVar2 = a.this;
            aVar2.b(aVar2.x, str, cVar);
        }
    }

    public static /* synthetic */ int m(a aVar) {
        int i2 = aVar.a0;
        aVar.a0 = i2 - 1;
        return i2;
    }

    private void w() {
        com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a)).b(this.h);
    }

    private void x() {
        try {
            List<CampaignEx> c2 = com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a)).c(this.h);
            if (c2 != null && c2.size() > 0) {
                for (CampaignEx next : c2) {
                    if (!TextUtils.isEmpty(next.getCMPTEntryUrl())) {
                        com.mbridge.msdk.videocommon.a.e(this.h + "_" + next.getRequestId() + "_" + next.getCMPTEntryUrl());
                        if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e())) {
                            com.mbridge.msdk.videocommon.a.e(this.h + "_" + next.getId() + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().e());
                        }
                    } else {
                        com.mbridge.msdk.videocommon.a.b(next.getAdType(), next);
                    }
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoController", e2.getMessage());
            }
        }
    }

    public void f(boolean z2) {
        this.y = z2;
    }

    public MBridgeIds g() {
        return this.i;
    }

    public List<CampaignEx> h() {
        return this.T;
    }

    public CopyOnWriteArrayList<CampaignEx> i() {
        return this.S;
    }

    public String j() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f5815b;
        if (cVar != null) {
            return cVar.g();
        }
        return "";
    }

    public h k() {
        return this.f;
    }

    public String l() {
        return this.l;
    }

    public String m() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f5815b;
        if (cVar != null) {
            return cVar.a(this.C);
        }
        return "";
    }

    public com.mbridge.msdk.reward.adapter.c n() {
        return this.f5815b;
    }

    public InterVideoOutListener o() {
        return this.e;
    }

    public String p() {
        return this.h;
    }

    public void q() {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e());
    }

    public boolean r() {
        return this.u;
    }

    public boolean s() {
        return this.x;
    }

    public boolean t() {
        return this.t;
    }

    public boolean u() {
        return (this.e == null || this.f == null) ? false : true;
    }

    public void v() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (this.C && (concurrentHashMap = e0) != null && !concurrentHashMap.containsKey(m())) {
            e0.remove(m());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.foundation.same.report.metrics.c b(boolean r6, java.lang.String r7, com.mbridge.msdk.foundation.same.report.metrics.e r8) {
        /*
            r5 = this;
            java.lang.String r0 = "hb"
            java.lang.String r1 = "adtp"
            com.mbridge.msdk.foundation.same.report.metrics.c r2 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r2.<init>()
            r5.b((boolean) r6)     // Catch:{ Exception -> 0x001b }
            boolean r3 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x001b }
            if (r3 == 0) goto L_0x001e
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.t0.d()     // Catch:{ Exception -> 0x001b }
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r3)     // Catch:{ Exception -> 0x001b }
            goto L_0x0022
        L_0x001b:
            r6 = move-exception
            goto L_0x0090
        L_0x001e:
            java.lang.String r3 = r5.a((java.lang.String) r7)     // Catch:{ Exception -> 0x001b }
        L_0x0022:
            r5.A = r3     // Catch:{ Exception -> 0x001b }
            com.mbridge.msdk.foundation.same.report.metrics.d r4 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x001b }
            com.mbridge.msdk.foundation.same.report.metrics.c r2 = r4.a((java.lang.String) r3)     // Catch:{ Exception -> 0x001b }
            if (r2 != 0) goto L_0x0046
            com.mbridge.msdk.foundation.same.report.metrics.c r4 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x001b }
            r4.<init>()     // Catch:{ Exception -> 0x001b }
            com.mbridge.msdk.foundation.same.report.metrics.d r2 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x0044 }
            java.util.LinkedHashMap r2 = r2.c()     // Catch:{ Exception -> 0x0044 }
            r2.put(r3, r4)     // Catch:{ Exception -> 0x0044 }
            r2 = 1
            r4.d((boolean) r2)     // Catch:{ Exception -> 0x0044 }
            r2 = r4
            goto L_0x0046
        L_0x0044:
            r6 = move-exception
            goto L_0x0091
        L_0x0046:
            r2.h(r3)     // Catch:{ Exception -> 0x001b }
            java.lang.String r3 = r5.h     // Catch:{ Exception -> 0x001b }
            r2.m(r3)     // Catch:{ Exception -> 0x001b }
            java.lang.String r3 = "1"
            if (r8 == 0) goto L_0x007d
            boolean r4 = r8.a((java.lang.String) r1)     // Catch:{ Exception -> 0x001b }
            if (r4 == 0) goto L_0x0065
            java.lang.Object r1 = r8.b(r1)     // Catch:{ Exception -> 0x001b }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x001b }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ Exception -> 0x001b }
            r2.a((int) r1)     // Catch:{ Exception -> 0x001b }
        L_0x0065:
            boolean r1 = r8.a((java.lang.String) r0)     // Catch:{ Exception -> 0x001b }
            if (r1 == 0) goto L_0x007d
            java.lang.Object r8 = r8.b(r0)     // Catch:{ Exception -> 0x001b }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x001b }
            r2.g((java.lang.String) r8)     // Catch:{ Exception -> 0x001b }
            boolean r8 = r8.equals(r3)     // Catch:{ Exception -> 0x001b }
            if (r8 == 0) goto L_0x007d
            r2.f((java.lang.String) r7)     // Catch:{ Exception -> 0x001b }
        L_0x007d:
            if (r6 == 0) goto L_0x0081
            java.lang.String r3 = "2"
        L_0x0081:
            r2.e((java.lang.String) r3)     // Catch:{ Exception -> 0x001b }
            if (r6 == 0) goto L_0x009f
            com.mbridge.msdk.reward.report.metrics.a r6 = com.mbridge.msdk.reward.report.metrics.a.a()     // Catch:{ Exception -> 0x001b }
            java.lang.String r7 = "2000123"
            r6.a(r7, r2)     // Catch:{ Exception -> 0x001b }
            goto L_0x009f
        L_0x0090:
            r4 = r2
        L_0x0091:
            boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r7 == 0) goto L_0x009e
            java.lang.String r6 = r6.getMessage()
            java.lang.String r7 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r7, r6)
        L_0x009e:
            r2 = r4
        L_0x009f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.b(boolean, java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.e):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    /* access modifiers changed from: private */
    public void c(String str, List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0 && !this.O) {
                    com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(list, str);
                }
            } catch (Throwable th) {
                o0.b("RewardVideoController", th.getMessage());
            }
        }
    }

    private void f() {
        com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(this.a, this.l, this.h);
        this.f5815b = cVar;
        cVar.d(this.t);
        this.f5815b.e(this.u);
        if (this.t) {
            this.f5815b.a(this.q, this.r, this.s);
        }
        this.f5815b.a(this.c);
    }

    public void d(boolean z2) {
        this.t = z2;
        if (z2) {
            this.p = com.mbridge.msdk.foundation.same.a.X;
        } else {
            this.p = com.mbridge.msdk.foundation.same.a.W;
        }
    }

    public void e(boolean z2) {
        this.u = z2;
    }

    public class d implements b.n {
        com.mbridge.msdk.foundation.same.report.metrics.c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5820b;
        final /* synthetic */ CopyOnWriteArrayList c;
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c d;
        final /* synthetic */ boolean e;
        final /* synthetic */ int f;

        public d(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar, boolean z, int i) {
            this.f5820b = campaignEx;
            this.c = copyOnWriteArrayList;
            this.d = cVar;
            this.e = z;
            this.f = i;
            this.a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        public void a(String str, String str2, String str3, String str4) {
            a.this.V = true;
            if (a.this.U && !a.this.W && a.this.o != null) {
                a.this.W = true;
                a.this.o.post(new C0218a(str3, str, str2));
            }
        }

        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            String str3;
            if (bVar != null) {
                str3 = bVar.e().getUnitId();
                bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
            } else {
                str3 = "";
            }
            a aVar = a.this;
            aVar.c(str3, (List<CampaignEx>) aVar.T);
            if (this.a == null) {
                this.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.a.a(bVar);
            this.a.b((List<CampaignEx>) this.c);
            a.this.V = false;
            if (a.this.f != null && !a.this.X) {
                a.this.X = true;
                a.this.f.b(bVar, this.a);
            }
        }

        /* renamed from: com.mbridge.msdk.reward.controller.a$d$a  reason: collision with other inner class name */
        public class C0218a implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5821b;
            final /* synthetic */ String c;

            public C0218a(String str, String str2, String str3) {
                this.a = str;
                this.f5821b = str2;
                this.c = str3;
            }

            public void run() {
                com.mbridge.msdk.reward.adapter.b b2 = com.mbridge.msdk.reward.adapter.b.b();
                boolean g = a.this.y;
                Handler e = a.this.o;
                boolean f = a.this.t;
                boolean x = a.this.u;
                String str = this.a;
                String requestIdNotice = d.this.f5820b.getRequestIdNotice();
                String str2 = this.f5821b;
                String str3 = this.c;
                String cMPTEntryUrl = d.this.f5820b.getCMPTEntryUrl();
                int h = a.this.p;
                d dVar = d.this;
                CampaignEx campaignEx = dVar.f5820b;
                CopyOnWriteArrayList copyOnWriteArrayList = dVar.c;
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(d.this.f5820b.getCMPTEntryUrl());
                String str4 = this.c;
                com.mbridge.msdk.reward.adapter.b bVar = b2;
                com.mbridge.msdk.videocommon.setting.c c2 = a.this.c;
                C0219a aVar = r1;
                C0219a aVar2 = new C0219a();
                bVar.a(g, e, f, x, str, requestIdNotice, str2, str3, cMPTEntryUrl, h, campaignEx, copyOnWriteArrayList, h5ResAddress, str4, c2, aVar, true);
            }

            /* renamed from: com.mbridge.msdk.reward.controller.a$d$a$a  reason: collision with other inner class name */
            public class C0219a implements b.o {
                public C0219a() {
                }

                public void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar) {
                    d dVar = d.this;
                    com.mbridge.msdk.reward.adapter.c cVar = dVar.d;
                    if (cVar == null || !cVar.a((List<CampaignEx>) dVar.c, dVar.e, dVar.f)) {
                        a aVar2 = a.this;
                        aVar2.c(str3, (List<CampaignEx>) aVar2.T);
                        if (a.this.f != null && !a.this.X) {
                            a.this.X = true;
                            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                            d dVar2 = d.this;
                            if (dVar2.a == null) {
                                dVar2.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            d dVar3 = d.this;
                            dVar3.a.b((List<CampaignEx>) dVar3.c);
                            d.this.a.a(a2);
                            a.this.f.b(a2, d.this.a);
                        }
                    } else if (a.this.f != null && !a.this.Y) {
                        a.this.Y = true;
                        o0.a("RewardVideoController", "Cache onVideoLoadSuccess");
                        d dVar4 = d.this;
                        a.this.a((List<CampaignEx>) dVar4.c);
                        d dVar5 = d.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = dVar5.a;
                        if (cVar2 != null) {
                            cVar2.b((List<CampaignEx>) dVar5.c);
                        }
                        a.this.f.d(str2, str3, d.this.a);
                    }
                }

                public void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar) {
                    C0218a aVar2 = C0218a.this;
                    a aVar3 = a.this;
                    aVar3.c(aVar2.c, (List<CampaignEx>) aVar3.T);
                    if (a.this.f != null && !a.this.X) {
                        a.this.X = true;
                        if (bVar != null) {
                            bVar.c("errorCode: 3303 errorMessage: tpl temp preload failed");
                        }
                        d dVar = d.this;
                        if (dVar.a == null) {
                            dVar.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        d dVar2 = d.this;
                        dVar2.a.b((List<CampaignEx>) dVar2.c);
                        d.this.a.a(bVar);
                        a.this.f.b(bVar, d.this.a);
                    }
                }
            }
        }
    }

    public void e() {
        m0.b();
    }

    private boolean d() {
        if (this.f5815b == null) {
            f();
        }
        com.mbridge.msdk.reward.adapter.c cVar = this.f5815b;
        if (cVar != null) {
            return cVar.b(true);
        }
        return false;
    }

    public void c(String str, String str2) {
        try {
            this.a = com.mbridge.msdk.foundation.controller.c.m().d();
            this.h = str2;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.l = str;
            this.i = new MBridgeIds(this.l, this.h);
            this.d = com.mbridge.msdk.videocommon.setting.b.b().c();
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c(this.a, this.h));
            if (this.K == null) {
                this.K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d());
            }
        } catch (Throwable th) {
            o0.b("RewardVideoController", th.getMessage(), th);
        }
    }

    public void a(int i2) {
        this.p = i2;
    }

    private void d(String str, String str2) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.m(this.h);
            cVar.a(this.t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("event_name", str);
            eVar.a("reason", str2);
            cVar.a("m_temp_is_ready_check", eVar);
            com.mbridge.msdk.reward.report.metrics.a.a().a("m_temp_is_ready_check", cVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            Context context = this.a;
            w0.b(context, "MBridge_ConfirmTitle" + this.h, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            Context context2 = this.a;
            w0.b(context2, "MBridge_ConfirmContent" + this.h, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            Context context3 = this.a;
            w0.b(context3, "MBridge_CancelText" + this.h, str4.trim());
        }
        if (!TextUtils.isEmpty(str3)) {
            Context context4 = this.a;
            w0.b(context4, "MBridge_ConfirmText" + this.h, str3.trim());
        }
    }

    public class b implements b.h {
        com.mbridge.msdk.foundation.same.report.metrics.c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5816b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c d;
        final /* synthetic */ int e;

        public b(CampaignEx campaignEx, boolean z, com.mbridge.msdk.reward.adapter.c cVar, int i) {
            this.f5816b = campaignEx;
            this.c = z;
            this.d = cVar;
            this.e = i;
            this.a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        public void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            a.this.U = true;
            if (!this.c) {
                Iterator<CampaignEx> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    CampaignEx next = it2.next();
                    if (next == null || next.getRewardTemplateMode() == null || TextUtils.isEmpty(next.getRewardTemplateMode().e()) || next.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) || a.this.o == null) {
                        com.mbridge.msdk.reward.adapter.c cVar = this.d;
                        if (cVar == null || !cVar.a((List<CampaignEx>) copyOnWriteArrayList, this.c, this.e)) {
                            a aVar = a.this;
                            aVar.c(str2, (List<CampaignEx>) aVar.T);
                            if (a.this.f != null && !a.this.X) {
                                a.this.X = true;
                                com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                                if (this.a == null) {
                                    this.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                                }
                                this.a.b((List<CampaignEx>) a.this.S);
                                this.a.a(a2);
                                a.this.f.b(a2, this.a);
                            }
                        } else if (a.this.f != null && !a.this.Y) {
                            a.this.Y = true;
                            o0.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                            a.this.a((List<CampaignEx>) copyOnWriteArrayList);
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = this.a;
                            if (cVar2 != null) {
                                cVar2.b((List<CampaignEx>) copyOnWriteArrayList);
                            }
                            a.this.f.d(str, str2, this.a);
                        }
                    } else {
                        a.this.o.post(new C0214a(next, copyOnWriteArrayList, str, str2, str3));
                    }
                }
            } else if (a.this.V && !a.this.W && a.this.o != null) {
                a.this.W = true;
                a.this.o.post(new C0216b(str3, str, str2, copyOnWriteArrayList));
            }
        }

        /* renamed from: com.mbridge.msdk.reward.controller.a$b$a  reason: collision with other inner class name */
        public class C0214a implements Runnable {
            final /* synthetic */ CampaignEx a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f5817b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ String e;

            public C0214a(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, String str2, String str3) {
                this.a = campaignEx;
                this.f5817b = copyOnWriteArrayList;
                this.c = str;
                this.d = str2;
                this.e = str3;
            }

            public void run() {
                com.mbridge.msdk.reward.adapter.b b2 = com.mbridge.msdk.reward.adapter.b.b();
                boolean g = a.this.y;
                Handler e2 = a.this.o;
                boolean f2 = a.this.t;
                boolean x = a.this.u;
                String e3 = this.a.getRewardTemplateMode().e();
                int h = a.this.p;
                CampaignEx campaignEx = b.this.f5816b;
                CopyOnWriteArrayList copyOnWriteArrayList = this.f5817b;
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(this.a.getRewardTemplateMode().e());
                String str = this.c;
                String str2 = this.d;
                String str3 = this.e;
                String requestIdNotice = this.a.getRequestIdNotice();
                com.mbridge.msdk.videocommon.setting.c c2 = a.this.c;
                C0215a aVar = r6;
                C0215a aVar2 = new C0215a();
                b2.a(g, e2, f2, x, (WindVaneWebView) null, e3, h, campaignEx, copyOnWriteArrayList, h5ResAddress, str, str2, str3, requestIdNotice, c2, aVar);
            }

            /* renamed from: com.mbridge.msdk.reward.controller.a$b$a$a  reason: collision with other inner class name */
            public class C0215a implements b.o {
                public C0215a() {
                }

                public void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar) {
                    C0214a aVar2 = C0214a.this;
                    b bVar = b.this;
                    com.mbridge.msdk.reward.adapter.c cVar = bVar.d;
                    if (cVar == null || !cVar.a((List<CampaignEx>) aVar2.f5817b, bVar.c, bVar.e)) {
                        a aVar3 = a.this;
                        aVar3.c(str3, (List<CampaignEx>) aVar3.T);
                        if (a.this.f != null && !a.this.X) {
                            a.this.X = true;
                            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                            b bVar2 = b.this;
                            if (bVar2.a == null) {
                                bVar2.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            C0214a aVar4 = C0214a.this;
                            b.this.a.b((List<CampaignEx>) aVar4.f5817b);
                            b.this.a.a(a2);
                            a.this.f.b(a2, b.this.a);
                        }
                    } else if (a.this.f != null && !a.this.Y) {
                        a.this.Y = true;
                        C0214a aVar5 = C0214a.this;
                        a.this.a((List<CampaignEx>) aVar5.f5817b);
                        a.this.f.d(str2, str3, b.this.a);
                    }
                }

                public void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar) {
                    C0214a aVar2 = C0214a.this;
                    a aVar3 = a.this;
                    aVar3.c(aVar2.d, (List<CampaignEx>) aVar3.T);
                    if (a.this.f != null && !a.this.X) {
                        a.this.X = true;
                        bVar.c("errorCode: 3301 errorMessage: temp preload failed");
                        b bVar2 = b.this;
                        if (bVar2.a == null) {
                            bVar2.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        b bVar3 = b.this;
                        bVar3.a.b((List<CampaignEx>) a.this.S);
                        b.this.a.a(bVar);
                        a.this.f.b(bVar, b.this.a);
                    }
                }
            }
        }

        /* renamed from: com.mbridge.msdk.reward.controller.a$b$b  reason: collision with other inner class name */
        public class C0216b implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5818b;
            final /* synthetic */ String c;
            final /* synthetic */ CopyOnWriteArrayList d;

            public C0216b(String str, String str2, String str3, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.a = str;
                this.f5818b = str2;
                this.c = str3;
                this.d = copyOnWriteArrayList;
            }

            public void run() {
                com.mbridge.msdk.reward.adapter.b b2 = com.mbridge.msdk.reward.adapter.b.b();
                boolean g = a.this.y;
                Handler e2 = a.this.o;
                boolean f = a.this.t;
                boolean x = a.this.u;
                String str = this.a;
                String requestIdNotice = b.this.f5816b.getRequestIdNotice();
                String str2 = this.f5818b;
                String str3 = this.c;
                String cMPTEntryUrl = b.this.f5816b.getCMPTEntryUrl();
                int h = a.this.p;
                CampaignEx campaignEx = b.this.f5816b;
                CopyOnWriteArrayList copyOnWriteArrayList = this.d;
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(b.this.f5816b.getCMPTEntryUrl());
                String str4 = this.c;
                com.mbridge.msdk.reward.adapter.b bVar = b2;
                com.mbridge.msdk.videocommon.setting.c c2 = a.this.c;
                C0217a aVar = r1;
                C0217a aVar2 = new C0217a();
                bVar.a(g, e2, f, x, str, requestIdNotice, str2, str3, cMPTEntryUrl, h, campaignEx, copyOnWriteArrayList, h5ResAddress, str4, c2, aVar, true);
            }

            /* renamed from: com.mbridge.msdk.reward.controller.a$b$b$a  reason: collision with other inner class name */
            public class C0217a implements b.o {
                public C0217a() {
                }

                public void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar) {
                    C0216b bVar = C0216b.this;
                    b bVar2 = b.this;
                    com.mbridge.msdk.reward.adapter.c cVar = bVar2.d;
                    if (cVar == null || !cVar.a((List<CampaignEx>) bVar.d, bVar2.c, bVar2.e)) {
                        a aVar2 = a.this;
                        aVar2.c(str3, (List<CampaignEx>) aVar2.T);
                        if (a.this.f != null && !a.this.X) {
                            a.this.X = true;
                            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                            b bVar3 = b.this;
                            if (bVar3.a == null) {
                                bVar3.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            b.this.a.a(a2);
                            C0216b bVar4 = C0216b.this;
                            b.this.a.b((List<CampaignEx>) bVar4.d);
                            a.this.f.b(a2, b.this.a);
                        }
                    } else if (a.this.f != null && !a.this.Y) {
                        a.this.Y = true;
                        o0.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                        C0216b bVar5 = C0216b.this;
                        a.this.a((List<CampaignEx>) bVar5.d);
                        C0216b bVar6 = C0216b.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = b.this.a;
                        if (cVar2 != null) {
                            cVar2.b((List<CampaignEx>) bVar6.d);
                        }
                        a.this.f.d(str2, str3, b.this.a);
                    }
                }

                public void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar) {
                    C0216b bVar2 = C0216b.this;
                    a aVar2 = a.this;
                    aVar2.c(bVar2.c, (List<CampaignEx>) aVar2.T);
                    if (a.this.f != null && !a.this.X) {
                        a.this.X = true;
                        if (bVar != null) {
                            bVar.c("errorCode: 3302 errorMessage: tpl preload failed");
                        }
                        b bVar3 = b.this;
                        if (bVar3.a == null) {
                            bVar3.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        C0216b bVar4 = C0216b.this;
                        b.this.a.b((List<CampaignEx>) bVar4.d);
                        b.this.a.a(bVar);
                        a.this.f.b(bVar, b.this.a);
                    }
                }
            }
        }

        public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
            a.this.U = false;
            a aVar = a.this;
            aVar.c(aVar.h, (List<CampaignEx>) a.this.T);
            if (a.this.f != null && !a.this.X) {
                a.this.X = true;
                if (this.a == null) {
                    this.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                this.a.b((List<CampaignEx>) copyOnWriteArrayList);
                if (bVar != null) {
                    bVar.c("errorCode: 3201 errorMessage: campaign resource download failed");
                }
                this.a.a(bVar);
                a.this.f.b(bVar, this.a);
            }
        }
    }

    public boolean c(boolean z2) {
        boolean d2;
        try {
            if (!c()) {
                if (this.u) {
                    d2 = a(z2);
                } else {
                    d2 = d();
                }
                return d2;
            } else if (!z2) {
                return false;
            } else {
                d("is_ready_start", "over cap check error");
                com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 10);
                cVar.a("m_offer_ready", eVar);
                a(false, cVar, (List<CampaignEx>) this.f5815b.h());
                return false;
            }
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            o0.b("RewardVideoController", e2.getMessage());
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            o0.b("RewardVideoController", th.getMessage());
            return false;
        }
    }

    public void a(int i2, int i3, int i4) {
        this.q = i2;
        this.r = i3;
        if (i3 == com.mbridge.msdk.foundation.same.a.K) {
            this.s = i4 < 0 ? 5 : i4;
        }
        if (i3 == com.mbridge.msdk.foundation.same.a.J) {
            this.s = i4 < 0 ? 80 : i4;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            int i5 = 1;
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i2 == com.mbridge.msdk.foundation.same.a.H ? 0 : 1);
            if (i3 == com.mbridge.msdk.foundation.same.a.J) {
                i5 = 0;
            }
            jSONObject.put("ivRewardPlayValueMode", i5);
            jSONObject.put("ivRewardPlayValue", i4);
            com.mbridge.msdk.setting.h.b().i(this.h, jSONObject.toString());
        } catch (Exception unused) {
            o0.b("RewardVideoController", "setIVRewardEnable to SP was ERROR");
        }
    }

    private void b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f != null) {
            String b2 = com.mbridge.msdk.foundation.error.a.b(880001, "");
            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880001, "");
            if (cVar != null) {
                cVar.a(a2);
                cVar.b(true);
            }
            this.f.a(b2, cVar);
        }
    }

    private boolean c() {
        try {
            if (this.K == null) {
                this.K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d());
            }
            com.mbridge.msdk.foundation.db.h a2 = com.mbridge.msdk.foundation.db.h.a((com.mbridge.msdk.foundation.db.f) this.K);
            if (this.c == null) {
                this.c = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.h, this.t);
            }
            int k2 = this.c.k();
            if (a2 == null || !a2.a(this.h, k2)) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            o0.b("RewardVideoController", "cap check error");
        }
    }

    public static void a(String str, int i2) {
        try {
            if (d0 != null && y0.b(str)) {
                d0.put(str, Integer.valueOf(i2));
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoController", e2.getMessage());
            }
        }
    }

    private CopyOnWriteArrayList<CampaignEx> b(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int i2 = 1;
                    for (CampaignEx next : list) {
                        if (next != null) {
                            if (next.getVcn() > i2) {
                                i2 = next.getVcn();
                            }
                            if (next.getTokenRule() == 1) {
                                String requestId = next.getRequestId();
                                if (!TextUtils.isEmpty(requestId)) {
                                    if (linkedHashMap.containsKey(requestId)) {
                                        List list2 = (List) linkedHashMap.get(requestId);
                                        if (list2 != null) {
                                            list2.add(next);
                                        }
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(next);
                                        linkedHashMap.put(requestId, arrayList);
                                    }
                                }
                            } else {
                                String requestId2 = next.getRequestId();
                                if (!TextUtils.isEmpty(requestId2)) {
                                    if (linkedHashMap2.containsKey(requestId2)) {
                                        List list3 = (List) linkedHashMap2.get(requestId2);
                                        if (list3 != null) {
                                            list3.add(next);
                                        }
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(next);
                                        linkedHashMap2.put(requestId2, arrayList2);
                                    }
                                }
                            }
                        }
                    }
                    if (!(linkedHashMap2.size() + linkedHashMap.size() < i2 || linkedHashMap.size() <= 0 || linkedHashMap.entrySet() == null || linkedHashMap.entrySet().iterator() == null || linkedHashMap.entrySet().iterator().next() == null || ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue() == null)) {
                        copyOnWriteArrayList.addAll((Collection) ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue());
                        com.mbridge.msdk.foundation.same.buffer.b.a(this.h, str, i2);
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e2.getMessage());
                }
            }
        }
        return copyOnWriteArrayList;
    }

    public static void a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (concurrentHashMap = e0) != null && !concurrentHashMap.containsKey(str)) {
            e0.put(str, str2);
        }
    }

    public void a() {
        String str = "";
        try {
            MBridgeIds mBridgeIds = this.i;
            if (mBridgeIds == null) {
                return;
            }
            if (!this.C) {
                mBridgeIds.setBidToken(str);
                return;
            }
            String m2 = m();
            if (!TextUtils.isEmpty(m2)) {
                ConcurrentHashMap<String, String> concurrentHashMap = e0;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(m2) && !TextUtils.isEmpty(e0.get(m2))) {
                    str = e0.get(m2);
                }
                this.i.setBidToken(str);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(InterVideoOutListener interVideoOutListener) {
        this.e = interVideoOutListener;
        this.f = new h(this, interVideoOutListener, this.o, this.h, (C0213a) null);
    }

    public void a(boolean z2, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        a(z2, "", eVar);
    }

    public void a(boolean z2, String str, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c b2 = b(z2, str, eVar);
        this.z = str;
        if (this.f == null) {
            this.f = new h(this, (InterVideoOutListener) null, this.o, this.h, (C0213a) null);
        }
        if (this.f == null || this.f.a() != 1) {
            this.a0 = 1;
            if (this.f == null || this.f.a() != 3) {
                this.L = true;
                if (this.f != null) {
                    this.f.a(1);
                }
            } else {
                this.L = false;
            }
            this.x = z2;
            this.o.removeMessages(1001001);
            this.O = false;
            this.N = false;
            this.P = false;
            this.Q = false;
            x();
            w();
            com.mbridge.msdk.reward.adapter.b.b().c();
            try {
                if (TextUtils.isEmpty(str)) {
                    if (this.t) {
                        com.mbridge.msdk.timer.b.getInstance().addInterstitialList(this.l, this.h);
                    } else {
                        com.mbridge.msdk.timer.b.getInstance().addRewardList(this.l, this.h);
                    }
                }
                if (this.u && TextUtils.isEmpty(str)) {
                    a(b2);
                } else if (com.mbridge.msdk.system.a.map == null) {
                    b(b2);
                } else {
                    com.mbridge.msdk.videocommon.setting.c c2 = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.h);
                    this.c = c2;
                    if (c2 == null) {
                        this.J = com.mbridge.msdk.foundation.controller.c.m().b();
                        com.mbridge.msdk.videocommon.setting.b.b().a(this.J, com.mbridge.msdk.foundation.controller.c.m().c(), this.h, new C0213a());
                        this.c = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.h, this.t);
                    }
                    if (!TextUtils.isEmpty(this.l)) {
                        this.c.f(this.l);
                    }
                    int n2 = this.c.n() * 1000;
                    if (this.o != null) {
                        Message obtain = Message.obtain();
                        obtain.what = 1001002;
                        if (b2 != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("metrics_data_lrid", b2.o());
                            obtain.setData(bundle);
                        }
                        this.o.sendMessageDelayed(obtain, (long) n2);
                    }
                    this.I = this.c.z();
                    try {
                        a(z2, str, b2);
                    } catch (Exception e2) {
                        if (this.f != null) {
                            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880020, "load exception");
                            if (b2 != null) {
                                b2.a(a2);
                                b2.b(true);
                            }
                            this.f.a(a2, b2);
                        }
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e2.getMessage());
                        }
                    }
                }
            } catch (Exception e3) {
                if (this.f != null) {
                    com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880001, "");
                    if (b2 != null) {
                        b2.a(a3);
                        b2.b(true);
                    }
                    this.f.a(a3, b2);
                }
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e3.getMessage());
                }
            }
        } else {
            a(z2, b2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0098  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean b(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.mbridge.msdk.reward.adapter.c r0 = r4.f5815b     // Catch:{ Exception -> 0x000f }
            if (r0 == 0) goto L_0x0011
            java.lang.String r0 = r0.j()     // Catch:{ Exception -> 0x000f }
            boolean r0 = r5.equals(r0)     // Catch:{ Exception -> 0x000f }
            if (r0 != 0) goto L_0x0028
            goto L_0x0011
        L_0x000f:
            r0 = move-exception
            goto L_0x0037
        L_0x0011:
            com.mbridge.msdk.reward.adapter.c r0 = new com.mbridge.msdk.reward.adapter.c     // Catch:{ Exception -> 0x000f }
            android.content.Context r1 = r4.a     // Catch:{ Exception -> 0x000f }
            java.lang.String r2 = r4.l     // Catch:{ Exception -> 0x000f }
            r0.<init>(r1, r2, r5)     // Catch:{ Exception -> 0x000f }
            r4.f5815b = r0     // Catch:{ Exception -> 0x000f }
            boolean r1 = r4.t     // Catch:{ Exception -> 0x000f }
            r0.d((boolean) r1)     // Catch:{ Exception -> 0x000f }
            com.mbridge.msdk.reward.adapter.c r0 = r4.f5815b     // Catch:{ Exception -> 0x000f }
            boolean r1 = r4.u     // Catch:{ Exception -> 0x000f }
            r0.e((boolean) r1)     // Catch:{ Exception -> 0x000f }
        L_0x0028:
            com.mbridge.msdk.reward.adapter.c r0 = r4.f5815b     // Catch:{ Exception -> 0x000f }
            int r1 = r4.p     // Catch:{ Exception -> 0x000f }
            r0.a((int) r1)     // Catch:{ Exception -> 0x000f }
            com.mbridge.msdk.reward.adapter.c r0 = r4.f5815b     // Catch:{ Exception -> 0x000f }
            com.mbridge.msdk.videocommon.setting.c r1 = r4.c     // Catch:{ Exception -> 0x000f }
            r0.a((com.mbridge.msdk.videocommon.setting.c) r1)     // Catch:{ Exception -> 0x000f }
            goto L_0x0044
        L_0x0037:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x0044
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x0044:
            com.mbridge.msdk.videocommon.cache.a r0 = com.mbridge.msdk.videocommon.cache.a.a()
            boolean r1 = r4.u
            r2 = 1
            java.util.List r0 = r0.b(r5, r2, r1)
            com.mbridge.msdk.videocommon.cache.a r1 = com.mbridge.msdk.videocommon.cache.a.a()
            boolean r3 = r4.u
            java.util.List r1 = r1.a((java.lang.String) r5, (int) r2, (boolean) r3)
            r4.T = r1
            if (r0 == 0) goto L_0x0098
            int r1 = r0.size()
            if (r1 <= 0) goto L_0x0098
            com.mbridge.msdk.videocommon.cache.a r1 = com.mbridge.msdk.videocommon.cache.a.a()
            r1.a((java.lang.String) r5, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r0, (java.lang.String) r6)
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r5 = r4.S
            if (r5 != 0) goto L_0x0076
            java.util.concurrent.CopyOnWriteArrayList r5 = new java.util.concurrent.CopyOnWriteArrayList
            r5.<init>()
            r4.S = r5
            goto L_0x0079
        L_0x0076:
            r5.clear()
        L_0x0079:
            java.util.Iterator r5 = r0.iterator()
        L_0x007d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0092
            java.lang.Object r0 = r5.next()
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0
            r0.setLocalRequestId(r6)
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r1 = r4.S
            r1.add(r0)
            goto L_0x007d
        L_0x0092:
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r5 = r4.S
            r4.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r5)
            return r2
        L_0x0098:
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r5 = r4.S
            if (r5 == 0) goto L_0x009f
            r5.clear()
        L_0x009f:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.b(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x005d A[Catch:{ Exception -> 0x003d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(boolean r10, java.lang.String r11, com.mbridge.msdk.foundation.same.report.metrics.c r12) {
        /*
            r9 = this;
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()
            com.mbridge.msdk.foundation.same.report.metrics.c r12 = r0.a((com.mbridge.msdk.foundation.same.report.metrics.c) r12)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r12.o()
            r0.append(r1)
            java.lang.String r1 = "label_second"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.h(r0)
            com.mbridge.msdk.foundation.same.report.metrics.d r1 = com.mbridge.msdk.foundation.same.report.metrics.d.b()
            java.util.LinkedHashMap r1 = r1.c()
            r1.put(r0, r12)
            r0 = 1
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            if (r1 == 0) goto L_0x0040
            java.lang.String r2 = r9.h     // Catch:{ Exception -> 0x003d }
            java.lang.String r1 = r1.j()     // Catch:{ Exception -> 0x003d }
            boolean r1 = r2.equals(r1)     // Catch:{ Exception -> 0x003d }
            if (r1 != 0) goto L_0x0059
            goto L_0x0040
        L_0x003d:
            r10 = move-exception
            goto L_0x00dd
        L_0x0040:
            com.mbridge.msdk.reward.adapter.c r1 = new com.mbridge.msdk.reward.adapter.c     // Catch:{ Exception -> 0x003d }
            android.content.Context r2 = r9.a     // Catch:{ Exception -> 0x003d }
            java.lang.String r3 = r9.l     // Catch:{ Exception -> 0x003d }
            java.lang.String r4 = r9.h     // Catch:{ Exception -> 0x003d }
            r1.<init>(r2, r3, r4)     // Catch:{ Exception -> 0x003d }
            r9.f5815b = r1     // Catch:{ Exception -> 0x003d }
            boolean r2 = r9.t     // Catch:{ Exception -> 0x003d }
            r1.d((boolean) r2)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            boolean r2 = r9.u     // Catch:{ Exception -> 0x003d }
            r1.e((boolean) r2)     // Catch:{ Exception -> 0x003d }
        L_0x0059:
            boolean r1 = r9.t     // Catch:{ Exception -> 0x003d }
            if (r1 == 0) goto L_0x0068
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            int r2 = r9.q     // Catch:{ Exception -> 0x003d }
            int r3 = r9.r     // Catch:{ Exception -> 0x003d }
            int r4 = r9.s     // Catch:{ Exception -> 0x003d }
            r1.a((int) r2, (int) r3, (int) r4)     // Catch:{ Exception -> 0x003d }
        L_0x0068:
            java.util.List r1 = r12.j()     // Catch:{ Exception -> 0x003d }
            if (r1 == 0) goto L_0x008c
            java.util.List r1 = r12.j()     // Catch:{ Exception -> 0x003d }
            boolean r1 = r1.isEmpty()     // Catch:{ Exception -> 0x003d }
            if (r1 != 0) goto L_0x008c
            java.util.List r1 = r12.j()     // Catch:{ Exception -> 0x003d }
            r2 = 0
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = (com.mbridge.msdk.foundation.entity.CampaignEx) r1     // Catch:{ Exception -> 0x003d }
            org.json.JSONArray r2 = r9.Z     // Catch:{ Exception -> 0x003d }
            java.lang.String r1 = r1.getId()     // Catch:{ Exception -> 0x003d }
            r2.put(r1)     // Catch:{ Exception -> 0x003d }
        L_0x008c:
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            int r2 = r9.p     // Catch:{ Exception -> 0x003d }
            r1.a((int) r2)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.videocommon.setting.c r2 = r9.c     // Catch:{ Exception -> 0x003d }
            r1.a((com.mbridge.msdk.videocommon.setting.c) r2)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.controller.a$f r8 = new com.mbridge.msdk.reward.controller.a$f     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.adapter.c r3 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            int r4 = r9.G     // Catch:{ Exception -> 0x003d }
            r1 = r8
            r2 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r1.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x003d }
            int r1 = r9.F     // Catch:{ Exception -> 0x003d }
            r8.a(r1)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.controller.a$g r1 = r9.j     // Catch:{ Exception -> 0x003d }
            r1.a(r8)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.controller.a$g r2 = r9.j     // Catch:{ Exception -> 0x003d }
            r1.a((com.mbridge.msdk.reward.adapter.a) r2)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            org.json.JSONArray r2 = r9.Z     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x003d }
            r1.a((int) r0, (java.lang.String) r2)     // Catch:{ Exception -> 0x003d }
            com.mbridge.msdk.reward.adapter.c r1 = r9.f5815b     // Catch:{ Exception -> 0x003d }
            int r2 = r9.G     // Catch:{ Exception -> 0x003d }
            int r3 = r9.F     // Catch:{ Exception -> 0x003d }
            boolean r6 = r9.y     // Catch:{ Exception -> 0x003d }
            r4 = r10
            r5 = r11
            r7 = r12
            r1.a((int) r2, (int) r3, (boolean) r4, (java.lang.String) r5, (boolean) r6, (com.mbridge.msdk.foundation.same.report.metrics.c) r7)     // Catch:{ Exception -> 0x003d }
            android.os.Handler r10 = r9.o     // Catch:{ Exception -> 0x003d }
            int r11 = r9.F     // Catch:{ Exception -> 0x003d }
            int r11 = r11 * 1000
            long r1 = (long) r11     // Catch:{ Exception -> 0x003d }
            r10.postDelayed(r8, r1)     // Catch:{ Exception -> 0x003d }
            goto L_0x00fe
        L_0x00dd:
            java.lang.String r11 = r10.getMessage()
            r1 = 880020(0xd6d94, float:1.23317E-39)
            com.mbridge.msdk.foundation.error.b r11 = com.mbridge.msdk.foundation.error.a.a(r1, r11)
            r12.a((com.mbridge.msdk.foundation.error.b) r11)
            r12.b((boolean) r0)
            r9.a((com.mbridge.msdk.foundation.error.b) r11, (com.mbridge.msdk.foundation.same.report.metrics.c) r12)
            boolean r11 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r11 == 0) goto L_0x00fe
            java.lang.String r10 = r10.getMessage()
            java.lang.String r11 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r11, r10)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.b(boolean, java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.c):void");
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f != null) {
            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880035, "");
            if (cVar != null) {
                cVar.a(a2);
                cVar.b(true);
            }
            this.f.a("bidToken is empty", cVar);
        }
    }

    private boolean b() {
        if (this.f5815b == null) {
            f();
        }
        List<com.mbridge.msdk.foundation.entity.c> a2 = com.mbridge.msdk.videocommon.cache.a.a().a(this.h);
        if (a2 == null || a2.size() <= 0) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.c next : a2) {
            if (next != null) {
                this.f5815b.c(next.a());
                this.f5815b.b(next.d());
                if (this.f5815b.m()) {
                    return true;
                }
                com.mbridge.msdk.videocommon.cache.a.a().d(this.h, next.a());
            }
        }
        return false;
    }

    private void a(boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.x) {
            if (z2) {
                String b2 = com.mbridge.msdk.foundation.error.a.b(880016, "errorCode: 3501 errorMessage: current unit is loading");
                com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880016, "errorCode: 3501 errorMessage: current unit is loading");
                if (cVar != null) {
                    cVar.a(a2);
                    cVar.b(true);
                }
                this.f.b(b2, cVar);
            }
        } else if (z2) {
            this.x = z2;
        }
    }

    private void b(boolean z2) {
        List<String> e2;
        if (z2) {
            try {
                com.mbridge.msdk.foundation.db.e a2 = com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a));
                if (!(a2 == null || (e2 = a2.e(this.h)) == null || e2.size() <= 0)) {
                    for (String c2 : e2) {
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().c(c2);
                    }
                }
                LinkedHashMap<String, com.mbridge.msdk.foundation.same.report.metrics.c> c3 = com.mbridge.msdk.foundation.same.report.metrics.d.b().c();
                if (c3 != null && c3.size() > 0) {
                    Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c>> it2 = c3.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry next = it2.next();
                        if (next != null && ((com.mbridge.msdk.foundation.same.report.metrics.c) next.getValue()).z()) {
                            it2.remove();
                        }
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }

    private void a(boolean z2, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.reward.candidate.a aVar;
        com.mbridge.msdk.reward.candidate.a aVar2;
        boolean z3 = z2;
        String str2 = str;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = cVar;
        if (this.f == null) {
            return;
        }
        if (!this.u) {
            this.R = b(this.h, cVar.o());
            if (this.R) {
                if (!c()) {
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.S;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                        try {
                            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                            eVar.a("cache", 1);
                            cVar2.a("2000127", eVar);
                            cVar2.a("2000048", eVar);
                            cVar2.a((List<CampaignEx>) copyOnWriteArrayList);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b("RewardVideoController", e2.getMessage());
                            }
                        }
                        this.f.b(this.l, this.h, cVar2);
                        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
                        this.f.a(this.u);
                        com.mbridge.msdk.reward.adapter.c cVar3 = this.f5815b;
                        if (cVar3 == null || !cVar3.a((List<CampaignEx>) copyOnWriteArrayList, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
                            a(copyOnWriteArrayList, this.f5815b);
                        } else {
                            a((List<CampaignEx>) copyOnWriteArrayList);
                            this.f.d(this.l, this.h, cVar2);
                        }
                        if (this.L) {
                            com.mbridge.msdk.reward.adapter.c cVar4 = this.f5815b;
                            if (cVar4 != null) {
                                cVar4.c((List<CampaignEx>) this.S);
                            }
                            a(this.I, z3, str2, cVar2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                o0.a("RewardVideoController", "非BID，本地存在可用的缓存，超过上限");
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.S;
                if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
                    Iterator<CampaignEx> it2 = this.S.iterator();
                    while (it2.hasNext()) {
                        com.mbridge.msdk.videocommon.cache.a.a().a(it2.next(), this.h);
                    }
                }
                com.mbridge.msdk.reward.adapter.c cVar5 = this.f5815b;
                if (cVar5 != null) {
                    cVar5.c((List<CampaignEx>) this.S);
                }
                if (!z3) {
                    this.R = false;
                    this.f.a(this.u);
                    a(this.I, z3, str2, cVar2);
                } else if (this.f != null) {
                    String b2 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                    cVar2.a(com.mbridge.msdk.foundation.error.a.a(880019, ""));
                    cVar2.b(true);
                    this.f.a(b2, cVar2);
                }
            } else if (!c()) {
                this.R = false;
                com.mbridge.msdk.reward.adapter.c cVar6 = this.f5815b;
                if (cVar6 != null) {
                    cVar6.c((List<CampaignEx>) this.S);
                }
                this.f.a(this.u);
                a(this.I, z3, str2, cVar2);
            } else if (!z3) {
                this.R = false;
                com.mbridge.msdk.reward.adapter.c cVar7 = this.f5815b;
                if (cVar7 != null) {
                    cVar7.c((List<CampaignEx>) this.S);
                }
                this.f.a(this.u);
                a(this.I, z3, str2, cVar2);
            } else if (this.f != null) {
                String b3 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                cVar2.a(com.mbridge.msdk.foundation.error.a.a(880019, ""));
                cVar2.b(true);
                this.f.a(b3, cVar2);
            }
        } else {
            CopyOnWriteArrayList<CampaignEx> b4 = com.mbridge.msdk.videocommon.cache.a.a().b(this.h, 1, this.u, "");
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList3 = null;
            if (b4 == null || b4.size() <= 0) {
                if (!c()) {
                    try {
                        com.mbridge.msdk.reward.candidate.a aVar3 = new com.mbridge.msdk.reward.candidate.a(this.h, this.t);
                        com.mbridge.msdk.foundation.cache.c cVar8 = new com.mbridge.msdk.foundation.cache.c();
                        if (aVar3.a(str2)) {
                            if (this.f5815b == null) {
                                com.mbridge.msdk.reward.adapter.c cVar9 = new com.mbridge.msdk.reward.adapter.c(this.a, this.l, this.h);
                                this.f5815b = cVar9;
                                cVar9.d(this.t);
                                this.f5815b.e(this.u);
                                if (this.t) {
                                    this.f5815b.a(this.q, this.r, this.s);
                                }
                                this.f5815b.a(this.p);
                                this.f5815b.a(this.c);
                            }
                            aVar = aVar3;
                            cVar8 = aVar3.a(str, cVar, (CampaignEx) null, new com.mbridge.msdk.foundation.error.b(880038), 1, this.f5815b);
                            if (!(cVar8 == null || cVar8.g() != com.mbridge.msdk.foundation.cache.c.l || cVar8.c() == null || cVar8.c().size() <= 0 || this.f5815b == null)) {
                                CopyOnWriteArrayList<CampaignEx> c2 = cVar8.c();
                                if (b4 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<CampaignEx> it3 = b4.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        CampaignEx next = it3.next();
                                        if (next != null) {
                                            String requestId = next.getRequestId();
                                            if (!TextUtils.isEmpty(requestId)) {
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 >= c2.size()) {
                                                        break;
                                                    }
                                                    CampaignEx campaignEx2 = c2.get(i2);
                                                    if (campaignEx2 != null) {
                                                        if (requestId.equals(campaignEx2.getRequestId())) {
                                                            break;
                                                        } else if (i2 == c2.size() - 1) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                    i2++;
                                                }
                                                if (c2.size() == 0) {
                                                    arrayList.add(next);
                                                }
                                            }
                                        }
                                    }
                                    this.f5815b.c((List<CampaignEx>) arrayList);
                                }
                                this.f5815b.a(cVar8.c(), false, true, true);
                                copyOnWriteArrayList3 = new CopyOnWriteArrayList<>(cVar8.c());
                            }
                        } else {
                            aVar = aVar3;
                            copyOnWriteArrayList3 = b(str2, (List<CampaignEx>) b4);
                            if (copyOnWriteArrayList3.size() > 0) {
                                com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str2, (List<CampaignEx>) copyOnWriteArrayList3);
                            }
                            cVar8.d("cb is closed 2");
                            cVar8.a(com.mbridge.msdk.foundation.cache.c.k);
                        }
                        aVar.a(cVar, str, cVar8, (List<a.b>) null, (JSONObject) null, 1);
                        if (copyOnWriteArrayList3 != null && copyOnWriteArrayList3.size() > 0) {
                            a(copyOnWriteArrayList3, str2, cVar2);
                            if (this.f5815b != null && !aVar.a(str2)) {
                                this.f5815b.c((List<CampaignEx>) copyOnWriteArrayList3);
                            }
                        }
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e3.getMessage());
                        }
                    }
                    this.R = false;
                    this.f.a(this.u);
                    a(this.I, z3, str2, cVar2);
                    return;
                }
                com.mbridge.msdk.videocommon.cache.a.a().b(this.h, str2);
                if (z3 && this.f != null) {
                    String b5 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                    com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880019, "");
                    if (cVar2 != null) {
                        cVar2.a(a2);
                        cVar2.b(true);
                    }
                    this.f.a(b5, cVar2);
                }
            } else if (!c()) {
                if (this.f5815b == null) {
                    f();
                }
                CopyOnWriteArrayList<CampaignEx> a3 = a(str2, (List<CampaignEx>) b4);
                if (a3 == null || a3.size() <= 0) {
                    try {
                        com.mbridge.msdk.reward.candidate.a aVar4 = new com.mbridge.msdk.reward.candidate.a(this.h, this.t);
                        com.mbridge.msdk.foundation.cache.c cVar10 = new com.mbridge.msdk.foundation.cache.c();
                        if (aVar4.a(str2)) {
                            aVar2 = aVar4;
                            cVar10 = aVar4.a(str, cVar, (CampaignEx) null, new com.mbridge.msdk.foundation.error.b(880038), 1, this.f5815b);
                            if (!(cVar10 == null || cVar10.g() != com.mbridge.msdk.foundation.cache.c.l || cVar10.c() == null || cVar10.c().size() <= 0 || this.f5815b == null)) {
                                CopyOnWriteArrayList<CampaignEx> c3 = cVar10.c();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<CampaignEx> it4 = b4.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    CampaignEx next2 = it4.next();
                                    if (next2 != null) {
                                        String requestId2 = next2.getRequestId();
                                        if (!TextUtils.isEmpty(requestId2)) {
                                            int i3 = 0;
                                            while (true) {
                                                if (i3 >= c3.size()) {
                                                    break;
                                                }
                                                CampaignEx campaignEx3 = c3.get(i3);
                                                if (campaignEx3 != null) {
                                                    if (requestId2.equals(campaignEx3.getRequestId())) {
                                                        break;
                                                    } else if (i3 == c3.size() - 1) {
                                                        arrayList2.add(next2);
                                                    }
                                                }
                                                i3++;
                                            }
                                            if (c3.size() == 0) {
                                                arrayList2.add(next2);
                                            }
                                        }
                                    }
                                }
                                this.f5815b.c((List<CampaignEx>) arrayList2);
                                this.f5815b.a(cVar10.c(), false, true, true);
                                copyOnWriteArrayList3 = new CopyOnWriteArrayList<>(cVar10.c());
                            }
                        } else {
                            aVar2 = aVar4;
                            copyOnWriteArrayList3 = b(str2, (List<CampaignEx>) b4);
                            if (copyOnWriteArrayList3.size() > 0) {
                                com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str2, (List<CampaignEx>) copyOnWriteArrayList3);
                            }
                            cVar10.d("cb is closed");
                            cVar10.a(com.mbridge.msdk.foundation.cache.c.k);
                        }
                        aVar2.a(cVar, str, cVar10, (List<a.b>) null, (JSONObject) null, 1);
                        if (copyOnWriteArrayList3 != null && copyOnWriteArrayList3.size() > 0) {
                            a(copyOnWriteArrayList3, str2, cVar2);
                            if (this.f5815b != null && !aVar2.a(str2)) {
                                this.f5815b.c((List<CampaignEx>) copyOnWriteArrayList3);
                            }
                        }
                    } catch (Exception e4) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoController", e4.getMessage());
                        }
                    }
                    this.R = false;
                    this.f.a(this.u);
                    a(this.I, z3, str2, cVar2);
                    return;
                }
                a(a3, str2, cVar2);
            } else {
                com.mbridge.msdk.videocommon.cache.a.a().b(this.h, str2);
                if (z3 && this.f != null) {
                    String b6 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                    com.mbridge.msdk.foundation.error.b a4 = com.mbridge.msdk.foundation.error.a.a(880019, "");
                    if (cVar2 != null) {
                        cVar2.a(a4);
                        cVar2.b(true);
                    }
                    this.f.a(b6, cVar2);
                }
            }
        }
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("cache", 1);
                cVar.a("2000127", eVar);
                cVar.a("2000048", eVar);
                cVar.a((List<CampaignEx>) copyOnWriteArrayList);
            } catch (Exception e2) {
                o0.b("RewardVideoController", e2.getMessage());
            }
            this.R = true;
            this.f.a(this.u);
            this.f.b(this.l, this.h, cVar);
            CampaignEx campaignEx = copyOnWriteArrayList.get(0);
            a(campaignEx.getRequestId(), str);
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f5815b;
            if (cVar2 == null || !cVar2.a((List<CampaignEx>) copyOnWriteArrayList, true ^ TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
                a(copyOnWriteArrayList, this.f5815b);
                return;
            }
            a((List<CampaignEx>) copyOnWriteArrayList);
            this.f.d(this.l, this.h, cVar);
        }
    }

    private CopyOnWriteArrayList<CampaignEx> a(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            for (CampaignEx next : list) {
                if (next != null && str.equals(next.getBidToken())) {
                    copyOnWriteArrayList.add(next);
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar) {
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        boolean z2 = !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        int nscpt = campaignEx.getNscpt();
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        CampaignEx campaignEx2 = campaignEx;
        int i2 = nscpt;
        com.mbridge.msdk.reward.adapter.b.b().a(this.a, z2, nscpt, this.u, this.t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, this.l, this.h, campaignEx.getRequestId(), copyOnWriteArrayList, (b.h) new b(campaignEx2, z2, cVar, i2), (b.n) new c(campaignEx2, copyOnWriteArrayList, z2, i2));
        if (z2) {
            com.mbridge.msdk.reward.adapter.b.b().a(this.a, campaignEx, this.l, this.h, campaignEx.getRequestId(), new d(campaignEx, copyOnWriteArrayList, cVar, z2, nscpt));
        }
    }

    private void a(Queue<Integer> queue, boolean z2, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        Integer poll;
        try {
            this.F = 25;
            this.G = 1;
            if (!(queue == null || queue.size() <= 0 || (poll = queue.poll()) == null)) {
                this.F = poll.intValue();
            }
            try {
                a(this.G, this.F, z2, str, cVar);
            } catch (Exception e2) {
                com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880020, "load mv api error:" + e2.getMessage());
                if (cVar != null) {
                    cVar.a(a2);
                    cVar.b(true);
                }
                a(a2, cVar);
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoController", e2.getMessage());
                }
            }
        } catch (Exception e3) {
            com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880020, "load mv api error:" + e3.getMessage());
            if (cVar != null) {
                cVar.a(a3);
                cVar.b(true);
            }
            a(a3, cVar);
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoController", e3.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f != null) {
            this.Q = true;
            this.f.a(bVar, cVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031 A[Catch:{ Exception -> 0x0011 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r11, int r12, boolean r13, java.lang.String r14, com.mbridge.msdk.foundation.same.report.metrics.c r15) {
        /*
            r10 = this;
            com.mbridge.msdk.reward.adapter.c r0 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            if (r0 == 0) goto L_0x0014
            java.lang.String r1 = r10.h     // Catch:{ Exception -> 0x0011 }
            java.lang.String r0 = r0.j()     // Catch:{ Exception -> 0x0011 }
            boolean r0 = r1.equals(r0)     // Catch:{ Exception -> 0x0011 }
            if (r0 != 0) goto L_0x002d
            goto L_0x0014
        L_0x0011:
            r11 = move-exception
            goto L_0x009b
        L_0x0014:
            com.mbridge.msdk.reward.adapter.c r0 = new com.mbridge.msdk.reward.adapter.c     // Catch:{ Exception -> 0x0011 }
            android.content.Context r1 = r10.a     // Catch:{ Exception -> 0x0011 }
            java.lang.String r2 = r10.l     // Catch:{ Exception -> 0x0011 }
            java.lang.String r3 = r10.h     // Catch:{ Exception -> 0x0011 }
            r0.<init>(r1, r2, r3)     // Catch:{ Exception -> 0x0011 }
            r10.f5815b = r0     // Catch:{ Exception -> 0x0011 }
            boolean r1 = r10.t     // Catch:{ Exception -> 0x0011 }
            r0.d((boolean) r1)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r0 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            boolean r1 = r10.u     // Catch:{ Exception -> 0x0011 }
            r0.e((boolean) r1)     // Catch:{ Exception -> 0x0011 }
        L_0x002d:
            boolean r0 = r10.t     // Catch:{ Exception -> 0x0011 }
            if (r0 == 0) goto L_0x003c
            com.mbridge.msdk.reward.adapter.c r0 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            int r1 = r10.q     // Catch:{ Exception -> 0x0011 }
            int r2 = r10.r     // Catch:{ Exception -> 0x0011 }
            int r3 = r10.s     // Catch:{ Exception -> 0x0011 }
            r0.a((int) r1, (int) r2, (int) r3)     // Catch:{ Exception -> 0x0011 }
        L_0x003c:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x0011 }
            r0.<init>()     // Catch:{ Exception -> 0x0011 }
            r10.H = r0     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r0 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            int r1 = r10.p     // Catch:{ Exception -> 0x0011 }
            r0.a((int) r1)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r0 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.videocommon.setting.c r1 = r10.c     // Catch:{ Exception -> 0x0011 }
            r0.a((com.mbridge.msdk.videocommon.setting.c) r1)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.controller.a$f r0 = new com.mbridge.msdk.reward.controller.a$f     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r4 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            r2 = r0
            r3 = r10
            r5 = r11
            r6 = r13
            r7 = r14
            r8 = r15
            r2.<init>(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0011 }
            r0.a(r12)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.controller.a$g r1 = new com.mbridge.msdk.reward.controller.a$g     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r2 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            r1.<init>(r2, r13)     // Catch:{ Exception -> 0x0011 }
            r10.j = r1     // Catch:{ Exception -> 0x0011 }
            r1.a(r0)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r1 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.controller.a$g r2 = r10.j     // Catch:{ Exception -> 0x0011 }
            r1.a((com.mbridge.msdk.reward.adapter.a) r2)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r1 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            java.lang.String r2 = ""
            r3 = 0
            r1.a((int) r3, (java.lang.String) r2)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r1 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.controller.a$j r2 = new com.mbridge.msdk.reward.controller.a$j     // Catch:{ Exception -> 0x0011 }
            r2.<init>()     // Catch:{ Exception -> 0x0011 }
            r1.a((com.mbridge.msdk.reward.controller.a.j) r2)     // Catch:{ Exception -> 0x0011 }
            com.mbridge.msdk.reward.adapter.c r3 = r10.f5815b     // Catch:{ Exception -> 0x0011 }
            boolean r8 = r10.y     // Catch:{ Exception -> 0x0011 }
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r9 = r15
            r3.a((int) r4, (int) r5, (boolean) r6, (java.lang.String) r7, (boolean) r8, (com.mbridge.msdk.foundation.same.report.metrics.c) r9)     // Catch:{ Exception -> 0x0011 }
            android.os.Handler r11 = r10.o     // Catch:{ Exception -> 0x0011 }
            int r12 = r12 * 1000
            long r12 = (long) r12     // Catch:{ Exception -> 0x0011 }
            r11.postDelayed(r0, r12)     // Catch:{ Exception -> 0x0011 }
            goto L_0x00bf
        L_0x009b:
            java.lang.String r12 = r11.getMessage()
            r13 = 880020(0xd6d94, float:1.23317E-39)
            com.mbridge.msdk.foundation.error.b r12 = com.mbridge.msdk.foundation.error.a.a(r13, r12)
            if (r15 == 0) goto L_0x00af
            r15.a((com.mbridge.msdk.foundation.error.b) r12)
            r13 = 1
            r15.b((boolean) r13)
        L_0x00af:
            r10.a((com.mbridge.msdk.foundation.error.b) r12, (com.mbridge.msdk.foundation.same.report.metrics.c) r15)
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r12 == 0) goto L_0x00bf
            java.lang.String r11 = r11.getMessage()
            java.lang.String r12 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11)
        L_0x00bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(int, int, boolean, java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.c):void");
    }

    private void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.videocommon.setting.c cVar2;
        com.mbridge.msdk.videocommon.setting.c cVar3;
        boolean z2;
        boolean z3;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar4 = cVar;
        try {
            if (this.f5815b == null) {
                f();
            }
            if (this.f5815b != null) {
                o0.b("RewardVideoController", "controller 819");
                if (this.u) {
                    z2 = a(false);
                } else {
                    z2 = this.f5815b.l();
                }
                if (z2) {
                    o0.c("RewardVideoController", "invoke adapter show isReady");
                    i iVar = new i(this, this, this.o, (C0213a) null);
                    f0.put(this.h, iVar);
                    this.f5815b.a((com.mbridge.msdk.video.bt.module.orglistener.h) iVar, str, this.g, this.p, this.k, cVar);
                    this.E = false;
                    return;
                }
                if (this.u) {
                    z3 = b();
                } else {
                    z3 = this.f5815b.m();
                }
                if (z3) {
                    o0.c("RewardVideoController", "invoke adapter show isSpareOfferReady");
                    i iVar2 = new i(this, this, this.o, (C0213a) null);
                    f0.put(this.h, iVar2);
                    this.f5815b.a((com.mbridge.msdk.video.bt.module.orglistener.h) iVar2, str, this.g, this.p, this.k, cVar);
                    this.E = false;
                    return;
                }
            }
            this.E = false;
            a("2000131", cVar4, this.e, "can't show because load is failed");
            if (this.e != null) {
                try {
                    this.e.onShowFail(cVar4, this.i, "can't show because load is failed");
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardVideoController", e2.getMessage());
                    }
                }
            }
            if (!this.t && !this.u && (cVar3 = this.c) != null && cVar3.a(4) && this.f != null && this.f.a() != 1 && this.f.a() != 3) {
                a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, this.h, true, 1));
            }
        } catch (Exception e3) {
            this.E = false;
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoController", e3.getLocalizedMessage());
            }
            a("2000131", cVar4, this.e, "show exception");
            if (this.e != null) {
                try {
                    this.e.onShowFail(cVar4, this.i, "show exception");
                } catch (Exception unused) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardVideoController", e3.getMessage());
                    }
                }
            }
            if (!this.t && !this.u && (cVar2 = this.c) != null && cVar2.a(4) && this.f != null && this.f.a() != 1 && this.f.a() != 3) {
                a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, this.h, true, 1));
            }
        }
    }

    private boolean a(boolean z2) {
        if (this.f5815b == null) {
            f();
        }
        List<com.mbridge.msdk.foundation.entity.c> a2 = com.mbridge.msdk.videocommon.cache.a.a().a(this.h);
        String str = this.A;
        boolean z3 = false;
        if (a2 != null && a2.size() > 0) {
            String d2 = com.mbridge.msdk.foundation.same.buffer.b.d(this.h);
            if (!TextUtils.isEmpty(d2)) {
                z3 = a(a2, d2, z2);
            }
            if (z2) {
                d("is_ready_ctir_" + z3, "");
            }
            if (!z3) {
                for (com.mbridge.msdk.foundation.entity.c next : a2) {
                    if (next != null) {
                        this.f5815b.c(next.a());
                        this.f5815b.b(next.d());
                        if (this.f5815b.b(z2)) {
                            next.d();
                            return true;
                        }
                    }
                }
                return z3;
            } else if (!z2) {
                return z3;
            } else {
                com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.h(str);
                a(z3, cVar, (List<CampaignEx>) this.f5815b.h());
                return z3;
            }
        } else if (!z2) {
            return false;
        } else {
            d("is_ready_ctir_false", "no effective campaign list");
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar2.h(str);
            cVar2.f(this.z);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 8);
            cVar2.a("m_offer_ready", eVar);
            a(false, cVar2, (List<CampaignEx>) this.f5815b.h());
            return false;
        }
    }

    private boolean a(List<com.mbridge.msdk.foundation.entity.c> list, String str, boolean z2) {
        if (list == null) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.c next : list) {
            if (next != null && str.equals(next.b())) {
                this.f5815b.c(next.a());
                this.f5815b.b(next.d());
                if (this.f5815b.l()) {
                    if (z2) {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        cVar.h(next.d());
                        a(false, cVar, (List<CampaignEx>) this.f5815b.h());
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0155, code lost:
        if (r11 == null) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x015b, code lost:
        if (r11.a(4) == false) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x015f, code lost:
        if (r10.f == null) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0167, code lost:
        if (com.mbridge.msdk.reward.controller.a.h.a(r10.f) == 1) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x016f, code lost:
        if (com.mbridge.msdk.reward.controller.a.h.a(r10.f) == 3) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0171, code lost:
        a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, r10.h, true, 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0183, code lost:
        r10.E = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0185, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x018c, code lost:
        if (android.text.TextUtils.isEmpty(r10.g) == false) goto L_0x0194;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x018e, code lost:
        r10.g = com.mbridge.msdk.foundation.tools.f.d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:?, code lost:
        r12 = new java.text.SimpleDateFormat("dd").format(new java.util.Date());
        r13 = (java.lang.String) com.mbridge.msdk.foundation.tools.w0.a(r10.a, "reward_date", "0");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x01b4, code lost:
        if (android.text.TextUtils.isEmpty(r13) != false) goto L_0x01d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01ba, code lost:
        if (android.text.TextUtils.isEmpty(r12) != false) goto L_0x01d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01c0, code lost:
        if (r13.equals(r12) != false) goto L_0x01d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x01c2, code lost:
        com.mbridge.msdk.foundation.tools.w0.b(r10.a, "reward_date", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x01ca, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x01cd, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L_0x01cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01cf, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("RewardVideoController", r12.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01d8, code lost:
        a(r11, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r12 = r10.a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
        if (r12 != null) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0046, code lost:
        a("2000131", r14, r10.e, "context is null");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0051, code lost:
        if (r10.e == null) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r10.e.onShowFail(r14, r10.i, "context is null");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005d, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0060, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0062, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("RewardVideoController", r11.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0071, code lost:
        if (r10.t != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0075, code lost:
        if (r10.u != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0077, code lost:
        r11 = r10.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0079, code lost:
        if (r11 == null) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007f, code lost:
        if (r11.a(4) == false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0083, code lost:
        if (r10.f == null) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008b, code lost:
        if (com.mbridge.msdk.reward.controller.a.h.a(r10.f) == 1) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0093, code lost:
        if (com.mbridge.msdk.reward.controller.a.h.a(r10.f) == 3) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0095, code lost:
        a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, r10.h, true, 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a7, code lost:
        r10.E = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00a9, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ac, code lost:
        if (r10.t == false) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b2, code lost:
        if (com.mbridge.msdk.foundation.tools.t0.l(r12) != false) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00be, code lost:
        if (com.mbridge.msdk.foundation.tools.q0.a().a("s_a_w_n_c", true) == false) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00c0, code lost:
        a("2000131", r14, r10.e, "network exception");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00cb, code lost:
        if (r10.e == null) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        r10.e.onShowFail(r14, r10.i, "network exception");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00d7, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00da, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00dc, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("RewardVideoController", r11.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00e7, code lost:
        if (r10.t != false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00eb, code lost:
        if (r10.u != false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00ed, code lost:
        r11 = r10.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00ef, code lost:
        if (r11 == null) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00f5, code lost:
        if (r11.a(4) == false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00f9, code lost:
        if (r10.f == null) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0101, code lost:
        if (com.mbridge.msdk.reward.controller.a.h.a(r10.f) == 1) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0109, code lost:
        if (com.mbridge.msdk.reward.controller.a.h.a(r10.f) == 3) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x010b, code lost:
        a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, r10.h, true, 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x011d, code lost:
        r10.E = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x011f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0124, code lost:
        if (c() == false) goto L_0x0186;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0126, code lost:
        a("2000131", r14, r10.e, "Play more than limit");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0131, code lost:
        if (r10.e == null) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:?, code lost:
        r10.e.onShowFail(r14, r10.i, "Play more than limit");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x013d, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0140, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0142, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("RewardVideoController", r11.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x014d, code lost:
        if (r10.t != false) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0151, code lost:
        if (r10.u != false) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0153, code lost:
        r11 = r10.c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r11, java.lang.String r12, java.lang.String r13, com.mbridge.msdk.foundation.same.report.metrics.e r14) {
        /*
            r10 = this;
            com.mbridge.msdk.foundation.same.report.metrics.c r14 = r10.a((com.mbridge.msdk.foundation.same.report.metrics.e) r14)
            r0 = 3
            r1 = 4
            r2 = 1
            r3 = 0
            r10.m = r11     // Catch:{ Exception -> 0x006c }
            r10.g = r12     // Catch:{ Exception -> 0x006c }
            r10.k = r13     // Catch:{ Exception -> 0x006c }
            java.lang.Object r12 = r10.D     // Catch:{ Exception -> 0x006c }
            monitor-enter(r12)     // Catch:{ Exception -> 0x006c }
            boolean r13 = r10.E     // Catch:{ all -> 0x002c }
            if (r13 == 0) goto L_0x003f
            java.lang.String r11 = "2000131"
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r13 = r10.e     // Catch:{ all -> 0x002c }
            java.lang.String r4 = "campaing is show progressing "
            r10.a((java.lang.String) r11, (com.mbridge.msdk.foundation.same.report.metrics.c) r14, (com.mbridge.msdk.videocommon.listener.InterVideoOutListener) r13, (java.lang.String) r4)     // Catch:{ all -> 0x002c }
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ all -> 0x002c }
            if (r11 == 0) goto L_0x003d
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x002f }
            com.mbridge.msdk.out.MBridgeIds r13 = r10.i     // Catch:{ Exception -> 0x002f }
            java.lang.String r4 = "campaing is show progressing "
            r11.onShowFail(r14, r13, r4)     // Catch:{ Exception -> 0x002f }
            goto L_0x003d
        L_0x002c:
            r11 = move-exception
            goto L_0x01dc
        L_0x002f:
            r11 = move-exception
            boolean r13 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x002c }
            if (r13 == 0) goto L_0x003d
            java.lang.String r13 = "RewardVideoController"
            java.lang.String r11 = r11.getMessage()     // Catch:{ all -> 0x002c }
            com.mbridge.msdk.foundation.tools.o0.b(r13, r11)     // Catch:{ all -> 0x002c }
        L_0x003d:
            monitor-exit(r12)     // Catch:{ all -> 0x002c }
            return
        L_0x003f:
            r10.E = r2     // Catch:{ all -> 0x002c }
            monitor-exit(r12)     // Catch:{ all -> 0x002c }
            android.content.Context r12 = r10.a     // Catch:{ Exception -> 0x006c }
            if (r12 != 0) goto L_0x00aa
            java.lang.String r11 = "2000131"
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r12 = r10.e     // Catch:{ Exception -> 0x006c }
            java.lang.String r13 = "context is null"
            r10.a((java.lang.String) r11, (com.mbridge.msdk.foundation.same.report.metrics.c) r14, (com.mbridge.msdk.videocommon.listener.InterVideoOutListener) r12, (java.lang.String) r13)     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x006f
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x005d }
            com.mbridge.msdk.out.MBridgeIds r12 = r10.i     // Catch:{ Exception -> 0x005d }
            java.lang.String r13 = "context is null"
            r11.onShowFail(r14, r12, r13)     // Catch:{ Exception -> 0x005d }
            goto L_0x006f
        L_0x005d:
            r11 = move-exception
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x006c }
            if (r12 == 0) goto L_0x006f
            java.lang.String r12 = "RewardVideoController"
            java.lang.String r11 = r11.getMessage()     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11)     // Catch:{ Exception -> 0x006c }
            goto L_0x006f
        L_0x006c:
            r11 = move-exception
            goto L_0x01de
        L_0x006f:
            boolean r11 = r10.t     // Catch:{ Exception -> 0x006c }
            if (r11 != 0) goto L_0x00a7
            boolean r11 = r10.u     // Catch:{ Exception -> 0x006c }
            if (r11 != 0) goto L_0x00a7
            com.mbridge.msdk.videocommon.setting.c r11 = r10.c     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x00a7
            boolean r11 = r11.a((int) r1)     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x00a7
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x00a7
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            int r11 = r11.a()     // Catch:{ Exception -> 0x006c }
            if (r11 == r2) goto L_0x00a7
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            int r11 = r11.a()     // Catch:{ Exception -> 0x006c }
            if (r11 == r0) goto L_0x00a7
            com.mbridge.msdk.foundation.same.report.metrics.d r4 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x006c }
            java.lang.String r7 = r10.h     // Catch:{ Exception -> 0x006c }
            r8 = 1
            r9 = 1
            r5 = 0
            r6 = 94
            com.mbridge.msdk.foundation.same.report.metrics.e r11 = r4.a((int) r5, (int) r6, (java.lang.String) r7, (boolean) r8, (int) r9)     // Catch:{ Exception -> 0x006c }
            r10.a((boolean) r3, (com.mbridge.msdk.foundation.same.report.metrics.e) r11)     // Catch:{ Exception -> 0x006c }
        L_0x00a7:
            r10.E = r3     // Catch:{ Exception -> 0x006c }
            return
        L_0x00aa:
            boolean r13 = r10.t     // Catch:{ Exception -> 0x006c }
            if (r13 == 0) goto L_0x0120
            boolean r12 = com.mbridge.msdk.foundation.tools.t0.l((android.content.Context) r12)     // Catch:{ Exception -> 0x006c }
            if (r12 != 0) goto L_0x0120
            com.mbridge.msdk.foundation.tools.q0 r12 = com.mbridge.msdk.foundation.tools.q0.a()     // Catch:{ Exception -> 0x006c }
            java.lang.String r13 = "s_a_w_n_c"
            boolean r12 = r12.a((java.lang.String) r13, (boolean) r2)     // Catch:{ Exception -> 0x006c }
            if (r12 == 0) goto L_0x0120
            java.lang.String r11 = "2000131"
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r12 = r10.e     // Catch:{ Exception -> 0x006c }
            java.lang.String r13 = "network exception"
            r10.a((java.lang.String) r11, (com.mbridge.msdk.foundation.same.report.metrics.c) r14, (com.mbridge.msdk.videocommon.listener.InterVideoOutListener) r12, (java.lang.String) r13)     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x00e5
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x00d7 }
            com.mbridge.msdk.out.MBridgeIds r12 = r10.i     // Catch:{ Exception -> 0x00d7 }
            java.lang.String r13 = "network exception"
            r11.onShowFail(r14, r12, r13)     // Catch:{ Exception -> 0x00d7 }
            goto L_0x00e5
        L_0x00d7:
            r11 = move-exception
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x006c }
            if (r12 == 0) goto L_0x00e5
            java.lang.String r12 = "RewardVideoController"
            java.lang.String r11 = r11.getMessage()     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11)     // Catch:{ Exception -> 0x006c }
        L_0x00e5:
            boolean r11 = r10.t     // Catch:{ Exception -> 0x006c }
            if (r11 != 0) goto L_0x011d
            boolean r11 = r10.u     // Catch:{ Exception -> 0x006c }
            if (r11 != 0) goto L_0x011d
            com.mbridge.msdk.videocommon.setting.c r11 = r10.c     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x011d
            boolean r11 = r11.a((int) r1)     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x011d
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x011d
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            int r11 = r11.a()     // Catch:{ Exception -> 0x006c }
            if (r11 == r2) goto L_0x011d
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            int r11 = r11.a()     // Catch:{ Exception -> 0x006c }
            if (r11 == r0) goto L_0x011d
            com.mbridge.msdk.foundation.same.report.metrics.d r4 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x006c }
            java.lang.String r7 = r10.h     // Catch:{ Exception -> 0x006c }
            r8 = 1
            r9 = 1
            r5 = 0
            r6 = 94
            com.mbridge.msdk.foundation.same.report.metrics.e r11 = r4.a((int) r5, (int) r6, (java.lang.String) r7, (boolean) r8, (int) r9)     // Catch:{ Exception -> 0x006c }
            r10.a((boolean) r3, (com.mbridge.msdk.foundation.same.report.metrics.e) r11)     // Catch:{ Exception -> 0x006c }
        L_0x011d:
            r10.E = r3     // Catch:{ Exception -> 0x006c }
            return
        L_0x0120:
            boolean r12 = r10.c()     // Catch:{ Exception -> 0x006c }
            if (r12 == 0) goto L_0x0186
            java.lang.String r11 = "2000131"
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r12 = r10.e     // Catch:{ Exception -> 0x006c }
            java.lang.String r13 = "Play more than limit"
            r10.a((java.lang.String) r11, (com.mbridge.msdk.foundation.same.report.metrics.c) r14, (com.mbridge.msdk.videocommon.listener.InterVideoOutListener) r12, (java.lang.String) r13)     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x014b
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r11 = r10.e     // Catch:{ Exception -> 0x013d }
            com.mbridge.msdk.out.MBridgeIds r12 = r10.i     // Catch:{ Exception -> 0x013d }
            java.lang.String r13 = "Play more than limit"
            r11.onShowFail(r14, r12, r13)     // Catch:{ Exception -> 0x013d }
            goto L_0x014b
        L_0x013d:
            r11 = move-exception
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x006c }
            if (r12 == 0) goto L_0x014b
            java.lang.String r12 = "RewardVideoController"
            java.lang.String r11 = r11.getMessage()     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11)     // Catch:{ Exception -> 0x006c }
        L_0x014b:
            boolean r11 = r10.t     // Catch:{ Exception -> 0x006c }
            if (r11 != 0) goto L_0x0183
            boolean r11 = r10.u     // Catch:{ Exception -> 0x006c }
            if (r11 != 0) goto L_0x0183
            com.mbridge.msdk.videocommon.setting.c r11 = r10.c     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x0183
            boolean r11 = r11.a((int) r1)     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x0183
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            if (r11 == 0) goto L_0x0183
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            int r11 = r11.a()     // Catch:{ Exception -> 0x006c }
            if (r11 == r2) goto L_0x0183
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f     // Catch:{ Exception -> 0x006c }
            int r11 = r11.a()     // Catch:{ Exception -> 0x006c }
            if (r11 == r0) goto L_0x0183
            com.mbridge.msdk.foundation.same.report.metrics.d r4 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x006c }
            java.lang.String r7 = r10.h     // Catch:{ Exception -> 0x006c }
            r8 = 1
            r9 = 1
            r5 = 0
            r6 = 94
            com.mbridge.msdk.foundation.same.report.metrics.e r11 = r4.a((int) r5, (int) r6, (java.lang.String) r7, (boolean) r8, (int) r9)     // Catch:{ Exception -> 0x006c }
            r10.a((boolean) r3, (com.mbridge.msdk.foundation.same.report.metrics.e) r11)     // Catch:{ Exception -> 0x006c }
        L_0x0183:
            r10.E = r3     // Catch:{ Exception -> 0x006c }
            return
        L_0x0186:
            java.lang.String r12 = r10.g     // Catch:{ Exception -> 0x006c }
            boolean r12 = android.text.TextUtils.isEmpty(r12)     // Catch:{ Exception -> 0x006c }
            if (r12 == 0) goto L_0x0194
            java.lang.String r12 = com.mbridge.msdk.foundation.tools.f.d()     // Catch:{ Exception -> 0x006c }
            r10.g = r12     // Catch:{ Exception -> 0x006c }
        L_0x0194:
            java.text.SimpleDateFormat r12 = new java.text.SimpleDateFormat     // Catch:{ Exception -> 0x01ca }
            java.lang.String r13 = "dd"
            r12.<init>(r13)     // Catch:{ Exception -> 0x01ca }
            java.util.Date r13 = new java.util.Date     // Catch:{ Exception -> 0x01ca }
            r13.<init>()     // Catch:{ Exception -> 0x01ca }
            java.lang.String r12 = r12.format(r13)     // Catch:{ Exception -> 0x01ca }
            android.content.Context r13 = r10.a     // Catch:{ Exception -> 0x01ca }
            java.lang.String r4 = "reward_date"
            java.lang.String r5 = "0"
            java.lang.Object r13 = com.mbridge.msdk.foundation.tools.w0.a(r13, r4, r5)     // Catch:{ Exception -> 0x01ca }
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x01ca }
            boolean r4 = android.text.TextUtils.isEmpty(r13)     // Catch:{ Exception -> 0x01ca }
            if (r4 != 0) goto L_0x01d8
            boolean r4 = android.text.TextUtils.isEmpty(r12)     // Catch:{ Exception -> 0x01ca }
            if (r4 != 0) goto L_0x01d8
            boolean r13 = r13.equals(r12)     // Catch:{ Exception -> 0x01ca }
            if (r13 != 0) goto L_0x01d8
            android.content.Context r13 = r10.a     // Catch:{ Exception -> 0x01ca }
            java.lang.String r4 = "reward_date"
            com.mbridge.msdk.foundation.tools.w0.b(r13, r4, r12)     // Catch:{ Exception -> 0x01ca }
            goto L_0x01d8
        L_0x01ca:
            r12 = move-exception
            boolean r13 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x006c }
            if (r13 == 0) goto L_0x01d8
            java.lang.String r13 = "RewardVideoController"
            java.lang.String r12 = r12.getMessage()     // Catch:{ Exception -> 0x006c }
            com.mbridge.msdk.foundation.tools.o0.b(r13, r12)     // Catch:{ Exception -> 0x006c }
        L_0x01d8:
            r10.a((java.lang.String) r11, (com.mbridge.msdk.foundation.same.report.metrics.c) r14)     // Catch:{ Exception -> 0x006c }
            goto L_0x0249
        L_0x01dc:
            monitor-exit(r12)     // Catch:{ all -> 0x002c }
            throw r11     // Catch:{ Exception -> 0x006c }
        L_0x01de:
            r10.E = r3
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r12 == 0) goto L_0x01ed
            java.lang.String r12 = r11.getLocalizedMessage()
            java.lang.String r13 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r13, r12)
        L_0x01ed:
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r12 = r10.e
            java.lang.String r13 = "2000131"
            java.lang.String r4 = "show exception"
            r10.a((java.lang.String) r13, (com.mbridge.msdk.foundation.same.report.metrics.c) r14, (com.mbridge.msdk.videocommon.listener.InterVideoOutListener) r12, (java.lang.String) r4)
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r12 = r10.e
            if (r12 == 0) goto L_0x0211
            com.mbridge.msdk.videocommon.listener.InterVideoOutListener r12 = r10.e     // Catch:{ Exception -> 0x0204 }
            com.mbridge.msdk.out.MBridgeIds r13 = r10.i     // Catch:{ Exception -> 0x0204 }
            java.lang.String r4 = "show exception"
            r12.onShowFail(r14, r13, r4)     // Catch:{ Exception -> 0x0204 }
            goto L_0x0211
        L_0x0204:
            boolean r12 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r12 == 0) goto L_0x0211
            java.lang.String r11 = r11.getMessage()
            java.lang.String r12 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11)
        L_0x0211:
            boolean r11 = r10.t
            if (r11 != 0) goto L_0x0249
            boolean r11 = r10.u
            if (r11 != 0) goto L_0x0249
            com.mbridge.msdk.videocommon.setting.c r11 = r10.c
            if (r11 == 0) goto L_0x0249
            boolean r11 = r11.a((int) r1)
            if (r11 == 0) goto L_0x0249
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f
            if (r11 == 0) goto L_0x0249
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f
            int r11 = r11.a()
            if (r11 == r2) goto L_0x0249
            com.mbridge.msdk.reward.controller.a$h r11 = r10.f
            int r11 = r11.a()
            if (r11 == r0) goto L_0x0249
            com.mbridge.msdk.foundation.same.report.metrics.d r4 = com.mbridge.msdk.foundation.same.report.metrics.d.b()
            java.lang.String r7 = r10.h
            r8 = 1
            r9 = 1
            r5 = 0
            r6 = 94
            com.mbridge.msdk.foundation.same.report.metrics.e r11 = r4.a((int) r5, (int) r6, (java.lang.String) r7, (boolean) r8, (int) r9)
            r10.a((boolean) r3, (com.mbridge.msdk.foundation.same.report.metrics.e) r11)
        L_0x0249:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.e):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.foundation.same.report.metrics.c a(com.mbridge.msdk.foundation.same.report.metrics.e r7) {
        /*
            r6 = this;
            r0 = 0
            com.mbridge.msdk.videocommon.download.b r1 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ Exception -> 0x0023 }
            java.lang.String r2 = r6.h     // Catch:{ Exception -> 0x0023 }
            java.util.concurrent.CopyOnWriteArrayList r1 = r1.b((java.lang.String) r2)     // Catch:{ Exception -> 0x0023 }
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x0025
            int r3 = r1.size()     // Catch:{ Exception -> 0x0023 }
            if (r3 <= 0) goto L_0x0025
            r3 = 0
            java.lang.Object r3 = r1.get(r3)     // Catch:{ Exception -> 0x0023 }
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = (com.mbridge.msdk.foundation.entity.CampaignEx) r3     // Catch:{ Exception -> 0x0023 }
            if (r3 == 0) goto L_0x0025
            java.lang.String r2 = r3.getCurrentLocalRid()     // Catch:{ Exception -> 0x0023 }
            goto L_0x0025
        L_0x0023:
            r7 = move-exception
            goto L_0x0095
        L_0x0025:
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0023 }
            if (r3 != 0) goto L_0x003a
            com.mbridge.msdk.foundation.same.report.metrics.d r3 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x0023 }
            java.util.LinkedHashMap r3 = r3.c()     // Catch:{ Exception -> 0x0023 }
            java.lang.Object r3 = r3.get(r2)     // Catch:{ Exception -> 0x0023 }
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = (com.mbridge.msdk.foundation.same.report.metrics.c) r3     // Catch:{ Exception -> 0x0023 }
            r0 = r3
        L_0x003a:
            java.lang.String r3 = "2000128"
            if (r0 == 0) goto L_0x0054
            r0.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r1)     // Catch:{ Exception -> 0x0023 }
            r0.a(r3, r7)     // Catch:{ Exception -> 0x0023 }
            r0.h(r2)     // Catch:{ Exception -> 0x0023 }
            java.lang.String r7 = r6.h     // Catch:{ Exception -> 0x0023 }
            r0.m(r7)     // Catch:{ Exception -> 0x0023 }
            com.mbridge.msdk.reward.report.metrics.a r7 = com.mbridge.msdk.reward.report.metrics.a.a()     // Catch:{ Exception -> 0x0023 }
            r7.a(r3, r0)     // Catch:{ Exception -> 0x0023 }
            return r0
        L_0x0054:
            com.mbridge.msdk.foundation.same.report.metrics.c r4 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x0023 }
            r4.<init>()     // Catch:{ Exception -> 0x0023 }
            java.lang.String r0 = r6.h     // Catch:{ Exception -> 0x007a }
            r4.m(r0)     // Catch:{ Exception -> 0x007a }
            java.lang.String r0 = "metrics_data_reason"
            java.lang.String r5 = "未获取到待展示的campaign信息 本地new metricsData"
            r7.a(r0, r5)     // Catch:{ Exception -> 0x007a }
            r4.a(r3, r7)     // Catch:{ Exception -> 0x007a }
            boolean r7 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x007a }
            if (r7 == 0) goto L_0x007c
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.t0.d()     // Catch:{ Exception -> 0x007a }
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r7)     // Catch:{ Exception -> 0x007a }
            r4.h(r7)     // Catch:{ Exception -> 0x007a }
            goto L_0x008d
        L_0x007a:
            r7 = move-exception
            goto L_0x0096
        L_0x007c:
            r4.h(r2)     // Catch:{ Exception -> 0x007a }
            r4.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r1)     // Catch:{ Exception -> 0x007a }
            com.mbridge.msdk.foundation.same.report.metrics.d r7 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x007a }
            java.util.LinkedHashMap r7 = r7.c()     // Catch:{ Exception -> 0x007a }
            r7.put(r2, r4)     // Catch:{ Exception -> 0x007a }
        L_0x008d:
            com.mbridge.msdk.reward.report.metrics.a r7 = com.mbridge.msdk.reward.report.metrics.a.a()     // Catch:{ Exception -> 0x007a }
            r7.a(r3, r4)     // Catch:{ Exception -> 0x007a }
            goto L_0x00a3
        L_0x0095:
            r4 = r0
        L_0x0096:
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L_0x00a3
            java.lang.String r7 = r7.getMessage()
            java.lang.String r0 = "RewardVideoController"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r7)
        L_0x00a3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(com.mbridge.msdk.foundation.same.report.metrics.e):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    public void a(List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            this.H = new ArrayList();
        } else {
            this.H = list;
        }
    }

    private String a(String str) {
        String str2 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = SameMD5.getMD5(t0.d());
            }
            String[] split = str.split("_");
            if (split != null && split.length >= 3) {
                str2 = split[2];
            }
            if (TextUtils.isEmpty(str2)) {
                return SameMD5.getMD5(t0.d());
            }
            return str2;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return str2;
            }
            e2.printStackTrace();
            return str2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(android.os.Message r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x001f
            android.os.Bundle r3 = r3.getData()     // Catch:{ Exception -> 0x0017 }
            if (r3 == 0) goto L_0x001f
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x0017 }
            java.lang.String r1 = "metrics_data_lrid"
            java.lang.String r3 = r3.getString(r1)     // Catch:{ Exception -> 0x0017 }
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = r0.a((java.lang.String) r3)     // Catch:{ Exception -> 0x0017 }
            goto L_0x0020
        L_0x0017:
            r3 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L_0x001f
            r3.printStackTrace()
        L_0x001f:
            r3 = 0
        L_0x0020:
            if (r3 != 0) goto L_0x0027
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r3.<init>()
        L_0x0027:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(android.os.Message):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    /* access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, InterVideoOutListener interVideoOutListener) {
        if (this.x) {
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.b(this.H);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                if (interVideoOutListener != null) {
                    eVar.a("listener_state", 1);
                } else {
                    eVar.a("listener_state", 2);
                }
                cVar.a(str, eVar);
                com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, InterVideoOutListener interVideoOutListener, String str2) {
        if (cVar == null) {
            try {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.b(this.H);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        if (!TextUtils.isEmpty(str2)) {
            eVar.a("reason", str2);
        }
        if (interVideoOutListener != null) {
            eVar.a("listener_state", 1);
        } else {
            eVar.a("listener_state", 2);
        }
        cVar.a(str, eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f A[Catch:{ Exception -> 0x002b }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040 A[Catch:{ Exception -> 0x002b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r5, com.mbridge.msdk.foundation.same.report.metrics.c r6) {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.same.report.metrics.c r0 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r0.<init>()
            java.lang.String r1 = ""
            if (r5 == 0) goto L_0x0038
            int r2 = r5.size()     // Catch:{ Exception -> 0x002b }
            if (r2 <= 0) goto L_0x0038
            r2 = 0
            java.lang.Object r3 = r5.get(r2)     // Catch:{ Exception -> 0x002b }
            if (r3 == 0) goto L_0x002e
            java.lang.Object r1 = r5.get(r2)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = (com.mbridge.msdk.foundation.entity.CampaignEx) r1     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = r1.getLocalRequestId()     // Catch:{ Exception -> 0x002b }
            java.lang.Object r2 = r5.get(r2)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ Exception -> 0x002b }
            java.lang.String r2 = r2.getNLRid()     // Catch:{ Exception -> 0x002b }
            goto L_0x002f
        L_0x002b:
            r5 = move-exception
            goto L_0x00a2
        L_0x002e:
            r2 = r1
        L_0x002f:
            r0.h(r1)     // Catch:{ Exception -> 0x002b }
            r0.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r5)     // Catch:{ Exception -> 0x002b }
            r5 = r1
            r1 = r2
            goto L_0x0039
        L_0x0038:
            r5 = r1
        L_0x0039:
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x002b }
            if (r1 == 0) goto L_0x0040
            return r6
        L_0x0040:
            com.mbridge.msdk.foundation.same.report.metrics.e r6 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x002b }
            r6.<init>()     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "cache"
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002b }
            r6.a(r1, r3)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "hb"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002b }
            r6.a(r1, r2)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "auto_load"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002b }
            r6.a(r1, r2)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "2000127"
            r0.a(r1, r6)     // Catch:{ Exception -> 0x002b }
            java.lang.String r1 = "2000048"
            r0.a(r1, r6)     // Catch:{ Exception -> 0x002b }
            boolean r6 = r4.t     // Catch:{ Exception -> 0x002b }
            if (r6 == 0) goto L_0x0073
            r6 = 287(0x11f, float:4.02E-43)
            goto L_0x0075
        L_0x0073:
            r6 = 94
        L_0x0075:
            r0.a((int) r6)     // Catch:{ Exception -> 0x002b }
            java.lang.String r6 = "1"
            r0.g((java.lang.String) r6)     // Catch:{ Exception -> 0x002b }
            java.lang.String r6 = "2"
            r0.e((java.lang.String) r6)     // Catch:{ Exception -> 0x002b }
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x002b }
            if (r6 != 0) goto L_0x00a9
            com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x002b }
            java.util.LinkedHashMap r6 = r6.c()     // Catch:{ Exception -> 0x002b }
            boolean r6 = r6.containsKey(r5)     // Catch:{ Exception -> 0x002b }
            if (r6 != 0) goto L_0x00a9
            com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x002b }
            java.util.LinkedHashMap r6 = r6.c()     // Catch:{ Exception -> 0x002b }
            r6.put(r5, r0)     // Catch:{ Exception -> 0x002b }
            goto L_0x00a9
        L_0x00a2:
            boolean r6 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r6 == 0) goto L_0x00a9
            r5.printStackTrace()
        L_0x00a9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(java.util.List, com.mbridge.msdk.foundation.same.report.metrics.c):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    private void a(boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar, List<CampaignEx> list) {
        if (cVar == null) {
            cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null) {
                cVar.h(campaignEx.getLocalRequestId());
                cVar.f(campaignEx.getBidToken());
            }
            cVar.b(list);
        }
        a(z2, cVar, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
    }

    private void a(boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        if (eVar == null) {
            eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        }
        cVar.m(this.h);
        cVar.a(this.t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
        eVar.a("result", Integer.valueOf(z2 ? 1 : 2));
        eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.u ? 1 : 0));
        cVar.a("m_offer_ready", eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a("m_offer_ready", cVar);
    }
}
