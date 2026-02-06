package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbnative.controller.c;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnImageLoadListener;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class NativeController extends a {
    /* access modifiers changed from: private */
    public static final String c0 = "NativeController";
    public static Map<String, Long> d0 = new HashMap();
    /* access modifiers changed from: private */
    public static boolean e0;
    private int A;
    private int B;
    private com.mbridge.msdk.foundation.same.task.b C;
    private List<c> D;
    private List<c.d> E;
    /* access modifiers changed from: private */
    public CopyOnWriteArrayList<com.mbridge.msdk.foundation.same.task.a> F;
    private Hashtable<String, AdSession> G;
    private int H;
    private int I;
    private n J;
    private boolean K;
    private boolean L;
    private Timer M;
    /* access modifiers changed from: private */
    public String N;
    /* access modifiers changed from: private */
    public String O;
    private ViewTreeObserver.OnGlobalLayoutListener P;
    private com.mbridge.msdk.setting.l Q;
    private long R;
    /* access modifiers changed from: private */
    public int S;
    private int T;
    /* access modifiers changed from: private */
    public boolean U;
    /* access modifiers changed from: private */
    public int V;
    /* access modifiers changed from: private */
    public int W;
    private boolean X;
    /* access modifiers changed from: private */
    public List<Campaign> Y;
    /* access modifiers changed from: private */
    public String Z;
    private AdSession a0;

    /* renamed from: b  reason: collision with root package name */
    protected List<Integer> f5704b;
    private AdEvents b0;
    protected List<Integer> c;
    Map<String, Object> d;
    private com.mbridge.msdk.setting.j e;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.mbnative.listener.a f;
    private NativeListener.NativeTrackingListener g;
    /* access modifiers changed from: private */
    public Context h;
    /* access modifiers changed from: private */
    public String i;
    private String j;
    private Queue<Integer> k;
    private Queue<Long> l;
    private String m;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.h n;
    /* access modifiers changed from: private */
    public String o;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.click.a p;
    private int q;
    /* access modifiers changed from: private */
    public int r;
    /* access modifiers changed from: private */
    public int s;
    /* access modifiers changed from: private */
    public int t;
    private String u;
    /* access modifiers changed from: private */
    public boolean v;
    /* access modifiers changed from: private */
    public boolean w;
    private boolean x;
    private int y;
    private int z;

    public class a implements Runnable {
        final /* synthetic */ List a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NativeListener.NativeAdListener f5705b;
        final /* synthetic */ int c;

        public a(List list, NativeListener.NativeAdListener nativeAdListener, int i) {
            this.a = list;
            this.f5705b = nativeAdListener;
            this.c = i;
        }

        public void run() {
            List list = this.a;
            if (list != null && list.size() > 0) {
                String unused = NativeController.this.O = ((CampaignEx) this.a.get(0)).getRequestId();
                List unused2 = NativeController.this.Y = this.a;
            }
            boolean unused3 = NativeController.this.v = true;
            this.f5705b.onAdLoaded(this.a, this.c);
            com.mbridge.msdk.mbnative.report.a.a(NativeController.this.h, (List<Campaign>) this.a, NativeController.this.i);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.mbridge.msdk.mbnative.listener.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5706b;
        final /* synthetic */ String c;

        public b(com.mbridge.msdk.mbnative.listener.a aVar, CampaignEx campaignEx, String str) {
            this.a = aVar;
            this.f5706b = campaignEx;
            this.c = str;
        }

        public void run() {
            this.a.a(this.f5706b, this.c);
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {
        public c() {
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
        }
    }

    public class d extends TimerTask {
        final /* synthetic */ long a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o f5707b;
        final /* synthetic */ List c;

        public d(long j, o oVar, List list) {
            this.a = j;
            this.f5707b = oVar;
            this.c = list;
        }

        public void run() {
            boolean z;
            if (System.currentTimeMillis() - this.a >= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
                this.f5707b.a();
                NativeController.this.c();
                return;
            }
            int s = k0.s(NativeController.this.h);
            int q = NativeController.this.h().q();
            if (s != 9 && q == 2) {
                this.f5707b.a();
                NativeController.this.c();
            } else if (q == 3) {
                this.f5707b.a();
                NativeController.this.c();
            } else {
                loop0:
                while (true) {
                    z = false;
                    for (Campaign campaign : this.c) {
                        String id = campaign.getId();
                        if (campaign instanceof CampaignEx) {
                            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(id);
                            CampaignEx campaignEx = (CampaignEx) campaign;
                            OooOO0O.append(campaignEx.getVideoUrlEncode());
                            OooOO0O.append(campaignEx.getBidToken());
                            id = OooOO0O.toString();
                        }
                        com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(NativeController.this.i, id);
                        if (a2 != null && com.mbridge.msdk.videocommon.download.l.a(a2, NativeController.this.h().C())) {
                            z = true;
                        }
                    }
                    break loop0;
                }
                if (z) {
                    this.f5707b.a();
                    NativeController.this.c();
                }
            }
        }
    }

    public class e implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ImageView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f5708b;

        public e(ImageView imageView, View view) {
            this.a = imageView;
            this.f5708b = view;
        }

        public void onGlobalLayout() {
            if (this.a != null) {
                this.a.setLayoutParams(new FrameLayout.LayoutParams(this.f5708b.getWidth(), this.f5708b.getHeight()));
            }
        }
    }

    public class f extends com.mbridge.msdk.widget.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5709b;

        public f(CampaignEx campaignEx) {
            this.f5709b = campaignEx;
        }

        public void a(View view) {
            NativeController.this.b(view.getContext(), this.f5709b);
        }
    }

    public class g extends com.mbridge.msdk.widget.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5710b;

        public g(CampaignEx campaignEx) {
            this.f5710b = campaignEx;
        }

        public void a(View view) {
            NativeController.this.b(view.getContext(), this.f5710b);
        }
    }

    public class h implements com.mbridge.msdk.widget.dialog.b {
        final /* synthetic */ CampaignEx a;

        public h(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void a() {
        }

        public void b() {
            NativeController.this.p.a(this.a, (NativeListener.NativeAdListener) NativeController.this.f);
            NativeController.this.b(this.a);
        }

        public void c() {
        }
    }

    public class i extends com.mbridge.msdk.widget.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5712b;

        public i(CampaignEx campaignEx) {
            this.f5712b = campaignEx;
        }

        public void a(View view) {
            NativeController.this.b(view.getContext(), this.f5712b);
        }
    }

    public class j implements a.C0179a {
        final /* synthetic */ s a;

        public j(s sVar) {
            this.a = sVar;
        }

        public void a(a.b bVar) {
            if (bVar == a.b.FINISH && NativeController.this.F != null && NativeController.this.F.size() > 0 && NativeController.this.F.contains(this.a)) {
                NativeController.this.F.remove(this.a);
            }
        }
    }

    public class k implements c.d {
        final /* synthetic */ CampaignEx a;

        public k(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void a(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
            if (arrayList != null && arrayList.size() > 0) {
                com.mbridge.msdk.mbnative.report.b.a(this.a, NativeController.this.h, NativeController.this.i, NativeController.this.f);
            }
        }
    }

    public class l implements o {
        final /* synthetic */ List a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5715b;
        final /* synthetic */ com.mbridge.msdk.mbnative.listener.a c;
        final /* synthetic */ List d;

        public l(List list, int i, com.mbridge.msdk.mbnative.listener.a aVar, List list2) {
            this.a = list;
            this.f5715b = i;
            this.c = aVar;
            this.d = list2;
        }

        public void a() {
            List a2 = NativeController.this.a((List<Campaign>) this.a, true);
            if (a2 == null || a2.size() <= 0) {
                NativeController.this.a(this.c, "has no ads", (CampaignEx) this.d.get(0));
            } else {
                NativeController.this.a((List<Campaign>) a2, this.f5715b, (NativeListener.NativeAdListener) this.c);
            }
        }
    }

    public class m implements o {
        final /* synthetic */ List a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5716b;
        final /* synthetic */ com.mbridge.msdk.mbnative.listener.a c;

        public m(List list, int i, com.mbridge.msdk.mbnative.listener.a aVar) {
            this.a = list;
            this.f5716b = i;
            this.c = aVar;
        }

        public void a() {
            List a2 = NativeController.this.a((List<Campaign>) this.a, false);
            if (a2 == null || a2.size() <= 0) {
                NativeController.this.a(this.c, "has no ads", (CampaignEx) null);
            } else {
                NativeController.this.a((List<Campaign>) a2, this.f5716b, (NativeListener.NativeAdListener) this.c);
            }
        }
    }

    public class n extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {
        private boolean c = false;
        private Runnable d;
        private boolean e = true;
        private List<String> f = null;

        public class a extends c.a {
            final /* synthetic */ CampaignEx a;

            public a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.a = campaignEx;
            }

            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.a, NativeController.this.h, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        public n() {
        }

        public void a(boolean z) {
            this.c = z;
        }

        public void b(boolean z) {
            this.e = z;
        }

        public void a(List<com.mbridge.msdk.tracker.network.g> list, CampaignUnit campaignUnit) {
            Integer num;
            CampaignUnit campaignUnit2 = campaignUnit;
            boolean z = true;
            boolean unused = NativeController.this.U = true;
            com.mbridge.msdk.foundation.db.j a2 = com.mbridge.msdk.foundation.db.j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(NativeController.this.h));
            a2.a();
            Runnable runnable = this.d;
            if (runnable != null) {
                NativeController.this.a.removeCallbacks(runnable);
            }
            if (com.mbridge.msdk.util.b.a()) {
                NativeController.this.a(campaignUnit2);
            }
            int i = 0;
            if (campaignUnit2 == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
                this.unitId = "0_" + this.unitId;
                d.b(NativeController.this.s, this.unitId);
                int unused2 = NativeController.this.t = 0;
                return;
            }
            String unused3 = NativeController.this.o = campaignUnit.getSessionId();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (NativeController.this.S <= 0) {
                if (NativeController.this.S == -3) {
                    int unused4 = NativeController.this.S = campaignUnit.getAds().size();
                } else {
                    NativeController nativeController = NativeController.this;
                    int unused5 = nativeController.S = nativeController.r;
                }
                if (NativeController.this.V != 0 && campaignUnit.getTemplate() == 2) {
                    NativeController nativeController2 = NativeController.this;
                    int unused6 = nativeController2.S = nativeController2.V;
                }
                if (NativeController.this.W != 0 && campaignUnit.getTemplate() == 3) {
                    NativeController nativeController3 = NativeController.this;
                    int unused7 = nativeController3.S = nativeController3.W;
                }
            }
            int i2 = 0;
            while (i2 < campaignUnit.getAds().size()) {
                CampaignEx campaignEx = campaignUnit.getAds().get(i2);
                campaignEx.setCampaignUnitId(this.unitId);
                if (!TextUtils.isEmpty(NativeController.this.N)) {
                    campaignEx.setBidToken(NativeController.this.N);
                    campaignEx.setIsBidCampaign(z);
                }
                if (NativeController.e0) {
                    campaignEx.loadIconUrlAsyncWithBlock((OnImageLoadListener) null);
                    campaignEx.loadImageUrlAsyncWithBlock((OnImageLoadListener) null);
                }
                boolean c2 = t0.c(NativeController.this.h, campaignEx.getPackageName());
                NativeController nativeController4 = NativeController.this;
                nativeController4.a(nativeController4.h, campaignEx);
                if (i2 < NativeController.this.r && campaignEx.getOfferType() != 99) {
                    if (t0.c(campaignEx)) {
                        campaignEx.setRtinsType(c2 ? z : true ? 1 : 0);
                    }
                    if (com.mbridge.msdk.foundation.same.c.b(NativeController.this.h, campaignEx)) {
                        arrayList.add(campaignEx);
                        if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                            arrayList3.add(campaignEx);
                        }
                    } else {
                        t0.a(this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                        String unused8 = NativeController.this.Z = "APP ALREADY INSTALLED";
                    }
                    a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
                }
                if (i2 < NativeController.this.S && campaignEx.getOfferType() != 99) {
                    if (t0.c(campaignEx)) {
                        campaignEx.setRtinsType(c2 ? 1 : 2);
                    }
                    if (!c2) {
                        arrayList2.add(campaignEx);
                    } else if (t0.c(campaignEx)) {
                        arrayList2.add(campaignEx);
                    }
                }
                if (!a2.a(campaignEx.getId())) {
                    com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                    gVar.a(campaignEx.getId());
                    gVar.b(campaignEx.getFca());
                    gVar.c(campaignEx.getFcb());
                    gVar.a(0);
                    gVar.d(0);
                    gVar.a(System.currentTimeMillis());
                    a2.b(gVar);
                }
                com.mbridge.msdk.click.c.a(NativeController.this.h, campaignEx.getMaitve(), campaignEx.getMaitve_src());
                i2++;
                z = true;
            }
            NativeController.this.d((List<CampaignEx>) arrayList3);
            int type = campaignUnit.getAds().get(0) != null ? campaignUnit.getAds().get(0).getType() : 1;
            com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a3 = com.mbridge.msdk.mbnative.cache.c.a(type);
            if (a3 != null) {
                a3.a(this.unitId, arrayList2, NativeController.this.N);
            }
            if (arrayList.size() != 0) {
                NativeController nativeController5 = NativeController.this;
                boolean unused9 = nativeController5.c((List<Campaign>) nativeController5.a(type, (List<Campaign>) nativeController5.a((List<Campaign>) arrayList)));
                if (!d.g().containsKey(this.unitId) || !Boolean.TRUE.equals(d.g().get(this.unitId))) {
                    int intValue = (!d.d().containsKey(this.unitId) || (num = d.d().get(this.unitId)) == null) ? 1 : num.intValue();
                    int n = NativeController.this.t + NativeController.this.r;
                    if (n <= intValue) {
                        i = n;
                    }
                    int unused10 = NativeController.this.t = i;
                    return;
                }
                d.a(NativeController.this.s, this.unitId);
            } else if (NativeController.this.Z.contains("INSTALLED")) {
                NativeController.this.a("APP ALREADY INSTALLED", a(), b(), campaignUnit.getAds().get(0));
                new com.mbridge.msdk.foundation.error.b(880021, "APP ALREADY INSTALLED");
            } else {
                NativeController.this.a("v3 response error", a(), b(), campaignUnit.getAds().get(0));
                new com.mbridge.msdk.foundation.error.b(880003);
            }
        }

        public void b(List<String> list) {
            this.f = list;
        }

        private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                com.mbridge.msdk.foundation.same.c.a(campaignEx, NativeController.this.h, cVar, new a(campaignEx, aVar));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }

        public void a(int i, String str) {
            boolean unused = NativeController.this.U = true;
            if (!this.c) {
                if (i == -1) {
                    d.b(NativeController.this.s, this.unitId);
                    int unused2 = NativeController.this.t = 0;
                }
                Runnable runnable = this.d;
                if (runnable != null) {
                    NativeController.this.a.removeCallbacks(runnable);
                }
                if (NativeController.this.v) {
                    return;
                }
                if (a() == 1 || this.e) {
                    NativeController.this.a(str, a(), b(), (CampaignEx) null);
                }
            } else if (!NativeController.this.v && this.e) {
                NativeController.this.a(str, a(), b(), (CampaignEx) null);
            }
        }

        public void a(Runnable runnable) {
            this.d = runnable;
        }

        public void a(List<Frame> list) {
            if (!this.c) {
                Runnable runnable = this.d;
                if (runnable != null) {
                    NativeController.this.a.removeCallbacks(runnable);
                }
                if (list != null && list.size() != 0) {
                    for (Frame campaigns : list) {
                        List<CampaignEx> campaigns2 = campaigns.getCampaigns();
                        if (campaigns2 != null && campaigns2.size() != 0) {
                            for (Campaign next : campaigns2) {
                                if (NativeController.e0) {
                                    next.loadImageUrlAsyncWithBlock((OnImageLoadListener) null);
                                    next.loadIconUrlAsyncWithBlock((OnImageLoadListener) null);
                                }
                            }
                        } else if (NativeController.this.f != null) {
                            boolean unused = NativeController.this.v = true;
                            NativeController.this.f.onAdLoadError("ads in frame is empty");
                            return;
                        } else {
                            return;
                        }
                    }
                    if (NativeController.this.f != null) {
                        NativeController.this.f.onAdFramesLoaded(list);
                    }
                } else if (NativeController.this.f != null) {
                    boolean unused2 = NativeController.this.v = true;
                    NativeController.this.f.onAdLoadError("frame is empty");
                }
            }
        }
    }

    public interface o {
        void a();
    }

    public class p implements Runnable {
        private int a;

        /* renamed from: b  reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.task.d f5718b;
        private int c;
        private String d;

        public p(int i, com.mbridge.msdk.foundation.same.task.d dVar, int i2, String str) {
            this.a = i;
            this.f5718b = dVar;
            this.c = i2;
            this.d = str;
        }

        public void run() {
            this.f5718b.a(true);
            int i = this.a;
            if (i == 1) {
                boolean unused = NativeController.this.U = true;
                NativeController.this.a("REQUEST_TIMEOUT", this.c, this.d, (CampaignEx) null);
            } else if (i == 2) {
                if (!NativeController.this.v || this.c == 1) {
                    NativeController.this.a("REQUEST_TIMEOUT", this.c, this.d, (CampaignEx) null);
                }
            }
        }
    }

    public static class q implements H5DownLoadManager.IH5SourceDownloadListener {
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private CampaignEx f5719b;
        private long c = System.currentTimeMillis();
        private boolean d = true;

        public q(String str, CampaignEx campaignEx, boolean z) {
            this.a = str;
            this.f5719b = campaignEx;
            this.d = z;
        }

        public void onFailed(String str, String str2) {
            try {
                if (this.d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.c;
                    com.mbridge.msdk.foundation.db.n.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("2000043", 3, currentTimeMillis + "", str, this.f5719b.getId(), this.a, str2, "2");
                    mVar.n(this.f5719b.getRequestId());
                    mVar.k(this.f5719b.getCurrentLocalRid());
                    mVar.o(this.f5719b.getRequestIdNotice());
                    CampaignEx campaignEx = this.f5719b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        mVar.b(this.f5719b.getId());
                    }
                    CampaignEx campaignEx2 = this.f5719b;
                    if (campaignEx2 != null) {
                        mVar.a(campaignEx2.getAdSpaceT());
                    }
                    mVar.a("1");
                    com.mbridge.msdk.foundation.same.report.g.a(mVar, this.a, this.f5719b);
                }
            } catch (Exception e) {
                o0.b(NativeController.c0, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            try {
                if (this.d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.c;
                    com.mbridge.msdk.foundation.db.n.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("2000043", 1, currentTimeMillis + "", str, this.f5719b.getId(), this.a, "", "2");
                    CampaignEx campaignEx = this.f5719b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        mVar.b(this.f5719b.getId());
                    }
                    CampaignEx campaignEx2 = this.f5719b;
                    if (campaignEx2 != null) {
                        mVar.n(campaignEx2.getRequestId());
                        mVar.o(this.f5719b.getRequestIdNotice());
                        mVar.k(this.f5719b.getCurrentLocalRid());
                        mVar.a(this.f5719b.getAdSpaceT());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        mVar.q(str2);
                    }
                    mVar.a("1");
                    com.mbridge.msdk.foundation.same.report.g.a(mVar, this.a, this.f5719b);
                }
            } catch (Exception e) {
                o0.b(NativeController.c0, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }
    }

    public static class r extends Handler {
        private WeakReference<NativeController> a;

        public r(NativeController nativeController) {
            this.a = new WeakReference<>(nativeController);
        }

        public void handleMessage(Message message) {
            WeakReference<NativeController> weakReference;
            NativeController nativeController;
            super.handleMessage(message);
            try {
                if (!(message.what != 0 || (weakReference = this.a) == null || (nativeController = weakReference.get()) == null)) {
                    nativeController.n.a(message.arg1, (String) message.obj);
                }
                if (message.what == 1) {
                    WeakReference<NativeController> weakReference2 = this.a;
                    NativeController nativeController2 = (weakReference2 == null || weakReference2.get() == null) ? null : this.a.get();
                    if (nativeController2 != null) {
                        boolean unused = nativeController2.w = true;
                        List<Campaign> a2 = nativeController2.a(nativeController2.i, nativeController2.r, nativeController2.N);
                        if (!nativeController2.v) {
                            boolean unused2 = nativeController2.c(a2);
                        }
                    }
                }
            } catch (Exception e) {
                o0.b(NativeController.c0, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }
    }

    public static class s extends com.mbridge.msdk.foundation.same.task.a {
        private CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        private WeakReference<View> f5720b;
        private WeakReference<List<View>> c;
        private WeakReference<NativeController> d;
        private WeakReference<AdSession> e;

        public s(CampaignEx campaignEx, View view, List<View> list, NativeController nativeController, AdSession adSession) {
            this.a = campaignEx;
            this.f5720b = new WeakReference<>(view);
            this.c = new WeakReference<>(list);
            this.d = new WeakReference<>(nativeController);
            this.e = new WeakReference<>(adSession);
        }

        public void cancelTask() {
        }

        public void pauseTask(boolean z) {
        }

        public void runTask() {
            WeakReference<View> weakReference;
            try {
                if (this.d != null && (weakReference = this.f5720b) != null && this.c != null) {
                    View view = weakReference.get();
                    List list = this.c.get();
                    NativeController nativeController = this.d.get();
                    WeakReference<AdSession> weakReference2 = this.e;
                    AdSession adSession = weakReference2 != null ? weakReference2.get() : null;
                    if (view != null && nativeController != null) {
                        nativeController.a(this.a, view, (List<View>) list, adSession);
                    }
                }
            } catch (Exception e2) {
                o0.b(NativeController.c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            }
        }
    }

    public static final class t implements H5DownLoadManager.ZipDownloadListener {
        String a;

        /* renamed from: b  reason: collision with root package name */
        CampaignEx f5721b;
        private long c = System.currentTimeMillis();
        private boolean d = true;

        public t(String str, CampaignEx campaignEx, boolean z) {
            this.a = str;
            this.f5721b = campaignEx;
            this.d = z;
        }

        public void onFailed(String str, String str2) {
            try {
                if (this.d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.c;
                    com.mbridge.msdk.foundation.db.n.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("2000043", 3, currentTimeMillis + "", str2, this.f5721b.getId(), this.a, str, "1");
                    CampaignEx campaignEx = this.f5721b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        mVar.b(this.f5721b.getId());
                    }
                    CampaignEx campaignEx2 = this.f5721b;
                    if (campaignEx2 != null) {
                        mVar.n(campaignEx2.getRequestId());
                        mVar.k(this.f5721b.getCurrentLocalRid());
                        mVar.o(this.f5721b.getRequestIdNotice());
                        mVar.a(this.f5721b.getAdSpaceT());
                    }
                    mVar.a("2");
                    com.mbridge.msdk.foundation.same.report.g.a(mVar, this.a, this.f5721b);
                }
            } catch (Exception e) {
                o0.b(NativeController.c0, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }

        public void onSuccess(String str, String str2, boolean z) {
            try {
                if (this.d) {
                    long currentTimeMillis = System.currentTimeMillis() - this.c;
                    com.mbridge.msdk.foundation.db.n.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                    com.mbridge.msdk.foundation.entity.m mVar = new com.mbridge.msdk.foundation.entity.m("2000043", 1, currentTimeMillis + "", str, this.f5721b.getId(), this.a, "", "1");
                    CampaignEx campaignEx = this.f5721b;
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getId())) {
                        mVar.b(this.f5721b.getId());
                    }
                    CampaignEx campaignEx2 = this.f5721b;
                    if (campaignEx2 != null) {
                        mVar.n(campaignEx2.getRequestId());
                        mVar.k(this.f5721b.getCurrentLocalRid());
                        mVar.o(this.f5721b.getRequestIdNotice());
                        mVar.a(this.f5721b.getAdSpaceT());
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        mVar.q(str2);
                    }
                    mVar.a("2");
                    com.mbridge.msdk.foundation.same.report.g.a(mVar, this.a, this.f5721b);
                }
            } catch (Exception e) {
                o0.b(NativeController.c0, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }
    }

    public NativeController(com.mbridge.msdk.mbnative.listener.a aVar, NativeListener.NativeTrackingListener nativeTrackingListener, Map<String, Object> map, Context context) {
        int i2;
        Object obj;
        Class<String> cls = String.class;
        this.q = 1;
        this.r = 1;
        this.s = -1;
        this.t = 0;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.F = new CopyOnWriteArrayList<>();
        this.G = new Hashtable<>();
        this.H = 1;
        this.I = 2;
        this.N = "";
        this.O = "";
        this.Z = "";
        this.h = context;
        this.d = map;
        this.e = new com.mbridge.msdk.setting.j();
        this.f = aVar;
        this.g = nativeTrackingListener;
        this.D = new ArrayList();
        this.E = new ArrayList();
        String str = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
        this.i = str;
        if (!TextUtils.isEmpty(str)) {
            if (!map.containsKey(MBridgeConstans.PLACEMENT_ID) || map.get(MBridgeConstans.PLACEMENT_ID) == null) {
                this.j = "";
            } else {
                this.j = (String) map.get(MBridgeConstans.PLACEMENT_ID);
            }
            if (map.containsKey(MBridgeConstans.PREIMAGE) && (obj = map.get(MBridgeConstans.PREIMAGE)) != null) {
                e0 = ((Boolean) obj).booleanValue();
            }
            this.k = new LinkedList();
            this.l = new LinkedList();
            this.C = new com.mbridge.msdk.foundation.same.task.b(this.h);
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            this.a = new r(this);
            if (map.containsKey(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY)) {
                this.u = (String) map.get(MBridgeConstans.PROPERTIES_API_REUQEST_CATEGORY);
            }
            try {
                boolean equals = d.g().containsKey(this.i) ? Boolean.TRUE.equals(d.g().get(this.i)) : false;
                Object obj2 = map.get("ad_num");
                Object obj3 = map.get(MBridgeConstans.PROPERTIES_AD_FRAME_NUM);
                if (!equals) {
                    if (map.containsKey("ad_num") && obj2 != null) {
                        try {
                            i2 = ((Integer) obj2).intValue();
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b(c0, e2.getMessage());
                            }
                            i2 = 1;
                        }
                        i2 = i2 < 1 ? 1 : i2;
                        i2 = i2 > 10 ? 10 : i2;
                        this.r = i2;
                        this.q = i2;
                    }
                    if (map.containsKey(MBridgeConstans.PROPERTIES_AD_FRAME_NUM) && obj3 != null) {
                        try {
                            this.A = ((Integer) obj3).intValue();
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                o0.b(c0, e3.getMessage());
                            }
                        }
                    }
                } else if (d.c().containsKey(this.i)) {
                    Integer num = d.c().get(this.i);
                    if (num != null) {
                        this.r = num.intValue();
                    }
                    if (map.containsKey("ad_num") && obj2 != null) {
                        int intValue = ((Integer) obj2).intValue();
                        this.y = intValue;
                        this.q = intValue;
                    }
                    if (map.containsKey(MBridgeConstans.PROPERTIES_AD_FRAME_NUM) && obj3 != null) {
                        int intValue2 = ((Integer) obj3).intValue();
                        this.z = intValue2;
                        this.A = intValue2;
                    }
                }
            } catch (Exception e4) {
                o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e4));
            }
            this.n = new com.mbridge.msdk.foundation.same.report.h(this.h);
            this.p = new com.mbridge.msdk.click.a(this.h, this.i);
            try {
                int i3 = MBMediaView.p0;
                this.L = true;
                Map<String, Object> map2 = this.d;
                if (map2 != null && (map2.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) || this.d.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) || map.containsKey(MBridgeConstans.NATIVE_VIDEO_SUPPORT))) {
                    this.K = true;
                }
                e.a(this.h, this.i);
                m0.a();
                if (!TextUtils.isEmpty(this.i)) {
                    com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.h)).a();
                    int a2 = a(map.containsKey(MBridgeConstans.NATIVE_INFO) ? (String) map.get(MBridgeConstans.NATIVE_INFO) : null);
                    List<Campaign> a3 = a(this.i, a2 <= 0 ? this.q : a2);
                    if (a3 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i4 = 0; i4 < a3.size(); i4++) {
                            CampaignEx campaignEx = (CampaignEx) a3.get(i4);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList.add(campaignEx);
                            }
                        }
                        if (arrayList.size() > 0) {
                            Class<com.mbridge.msdk.videocommon.download.b> cls2 = com.mbridge.msdk.videocommon.download.b.class;
                            Object invoke = cls2.getMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null);
                            cls2.getMethod("createUnitCache", new Class[]{Context.class, cls, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class}).invoke(invoke, new Object[]{context, this.i, new CopyOnWriteArrayList(arrayList), 1, null});
                            cls2.getMethod("load", new Class[]{cls}).invoke(invoke, new Object[]{this.i});
                        }
                    }
                }
            } catch (Throwable unused) {
                o0.b(c0, "please import the nativex aar");
            }
        }
    }

    private List<Campaign> e(List<Campaign> list) {
        if (list != null) {
            CampaignEx campaignEx = null;
            for (int size = list.size() - 1; size >= 0; size--) {
                try {
                    campaignEx = (CampaignEx) list.get(size);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                    Campaign remove = list.remove(size);
                    com.mbridge.msdk.mbnative.cache.c.a(campaignEx.getType()).a(this.i, remove, this.N);
                    o0.a(c0, "remove no videoURL ads:" + remove);
                }
            }
        }
        return list;
    }

    private void f() {
        try {
            if (this.m != null) {
                JSONArray jSONArray = new JSONArray(this.m);
                if (jSONArray.length() > 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject = (JSONObject) jSONArray.opt(i2);
                        int optInt = jSONObject.optInt("id", 0);
                        if (2 == optInt) {
                            this.V = jSONObject.optInt("ad_num");
                            if (this.T > 0) {
                                jSONObject.remove("ad_num");
                                jSONObject.put("ad_num", this.T);
                            }
                        } else if (3 == optInt) {
                            this.W = jSONObject.optInt("ad_num");
                            if (this.T > 0) {
                                jSONObject.remove("ad_num");
                                jSONObject.put("ad_num", this.T);
                            }
                        }
                    }
                }
                this.H = Math.max(this.V, this.W);
                this.m = jSONArray.toString();
            }
        } catch (JSONException e2) {
            o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
    }

    /* access modifiers changed from: private */
    public com.mbridge.msdk.setting.l h() {
        com.mbridge.msdk.setting.l e2 = com.mbridge.msdk.setting.h.b().e("", this.i);
        this.Q = e2;
        if (e2 == null) {
            this.Q = com.mbridge.msdk.setting.l.i(this.i);
        }
        return this.Q;
    }

    public String g() {
        return this.O;
    }

    public void i() {
        com.mbridge.msdk.foundation.same.task.a next;
        com.mbridge.msdk.foundation.same.task.b bVar = this.C;
        if (bVar != null) {
            bVar.a();
            this.C = null;
        }
        Hashtable<String, AdSession> hashtable = this.G;
        if (hashtable != null) {
            for (AdSession next2 : hashtable.values()) {
                if (next2 != null) {
                    next2.finish();
                }
            }
            this.G.clear();
        }
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.g = null;
        this.p.c();
        try {
            Context context = this.h;
            if (context != null) {
                com.mbridge.msdk.foundation.same.image.b.a(context).b();
            }
            List<c> list = this.D;
            if (list != null && list.size() > 0) {
                for (c a2 : this.D) {
                    a2.a();
                }
                this.D.clear();
                this.D = null;
            }
            List<c.d> list2 = this.E;
            if (list2 != null && list2.size() > 0) {
                for (c.d next3 : this.E) {
                }
                this.E.clear();
                this.E = null;
            }
            CopyOnWriteArrayList<com.mbridge.msdk.foundation.same.task.a> copyOnWriteArrayList = this.F;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                Iterator<com.mbridge.msdk.foundation.same.task.a> it2 = this.F.iterator();
                if (it2.hasNext() && (next = it2.next()) != null) {
                    next.cancel();
                    this.a.removeCallbacks(next);
                }
                this.F.clear();
            }
        } catch (Exception unused) {
        }
    }

    public void j() {
        List<Integer> list = this.f5704b;
        if (list != null && list.size() > 0) {
            Queue<Integer> queue = this.k;
            if (queue != null && queue.size() > 0) {
                this.k.clear();
            }
            for (Integer next : this.f5704b) {
                Queue<Integer> queue2 = this.k;
                if (queue2 != null) {
                    queue2.add(next);
                }
            }
        }
        List<Integer> list2 = this.c;
        if (list2 != null && list2.size() > 0) {
            Queue<Long> queue3 = this.l;
            if (queue3 != null && queue3.size() > 0) {
                this.l.clear();
            }
            for (Integer next2 : this.c) {
                Queue<Long> queue4 = this.l;
                if (queue4 != null) {
                    queue4.add(Long.valueOf((long) (next2.intValue() * 1000)));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:35|36|50) */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(c0, "please import the videocommon and nativex aar");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00fa */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r10) {
        /*
            r9 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r10 == 0) goto L_0x010a
            int r1 = r10.size()     // Catch:{ all -> 0x0102 }
            if (r1 <= 0) goto L_0x010a
            int r1 = com.mbridge.msdk.nativex.view.MBMediaView.p0     // Catch:{ all -> 0x00fa }
            java.lang.Class<com.mbridge.msdk.videocommon.download.b> r1 = com.mbridge.msdk.videocommon.download.b.class
            java.lang.Class<com.mbridge.msdk.videocommon.listener.a> r2 = com.mbridge.msdk.videocommon.listener.a.class
            java.lang.String r3 = "getInstance"
            r4 = 0
            java.lang.reflect.Method r3 = r1.getMethod(r3, r4)     // Catch:{ all -> 0x00fa }
            java.lang.Object r3 = r3.invoke(r4, r4)     // Catch:{ all -> 0x00fa }
            if (r3 == 0) goto L_0x0055
            java.lang.String r5 = "createUnitCache"
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            java.lang.Class<java.util.concurrent.CopyOnWriteArrayList> r7 = java.util.concurrent.CopyOnWriteArrayList.class
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00fa }
            java.lang.Class[] r2 = new java.lang.Class[]{r6, r0, r7, r8, r2}     // Catch:{ all -> 0x00fa }
            java.lang.reflect.Method r2 = r1.getMethod(r5, r2)     // Catch:{ all -> 0x00fa }
            android.content.Context r5 = r9.h     // Catch:{ all -> 0x00fa }
            java.lang.String r6 = r9.i     // Catch:{ all -> 0x00fa }
            java.util.concurrent.CopyOnWriteArrayList r7 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ all -> 0x00fa }
            r7.<init>(r10)     // Catch:{ all -> 0x00fa }
            r8 = 1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x00fa }
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r6, r7, r8, r4}     // Catch:{ all -> 0x00fa }
            r2.invoke(r3, r4)     // Catch:{ all -> 0x00fa }
            java.lang.String r2 = "load"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch:{ all -> 0x00fa }
            java.lang.reflect.Method r0 = r1.getMethod(r2, r0)     // Catch:{ all -> 0x00fa }
            java.lang.String r1 = r9.i     // Catch:{ all -> 0x00fa }
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch:{ all -> 0x00fa }
            r0.invoke(r3, r1)     // Catch:{ all -> 0x00fa }
        L_0x0055:
            java.util.Iterator r10 = r10.iterator()     // Catch:{ all -> 0x00fa }
        L_0x0059:
            boolean r0 = r10.hasNext()     // Catch:{ all -> 0x00fa }
            if (r0 == 0) goto L_0x010a
            java.lang.Object r0 = r10.next()     // Catch:{ all -> 0x00fa }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ all -> 0x00fa }
            if (r0 == 0) goto L_0x0089
            java.lang.String r1 = r0.getImageUrl()     // Catch:{ all -> 0x00fa }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x00fa }
            if (r1 != 0) goto L_0x0089
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00fa }
            android.content.Context r1 = r1.d()     // Catch:{ all -> 0x00fa }
            com.mbridge.msdk.foundation.same.image.b r1 = com.mbridge.msdk.foundation.same.image.b.a((android.content.Context) r1)     // Catch:{ all -> 0x00fa }
            java.lang.String r2 = r0.getImageUrl()     // Catch:{ all -> 0x00fa }
            com.mbridge.msdk.mbnative.controller.NativeController$c r3 = new com.mbridge.msdk.mbnative.controller.NativeController$c     // Catch:{ all -> 0x00fa }
            r3.<init>()     // Catch:{ all -> 0x00fa }
            r1.a(r2, r3)     // Catch:{ all -> 0x00fa }
        L_0x0089:
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0091
            java.lang.String r1 = r0.getendcard_url()     // Catch:{ Exception -> 0x0059 }
        L_0x0091:
            com.mbridge.msdk.foundation.same.report.metrics.c r2 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x0059 }
            r2.<init>()     // Catch:{ Exception -> 0x0059 }
            r2.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0)     // Catch:{ Exception -> 0x0059 }
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0059 }
            if (r3 != 0) goto L_0x0059
            if (r0 == 0) goto L_0x00ae
            com.mbridge.msdk.foundation.entity.AabEntity r3 = r0.getAabEntity()     // Catch:{ Exception -> 0x0059 }
            if (r3 == 0) goto L_0x00ae
            com.mbridge.msdk.foundation.entity.AabEntity r3 = r0.getAabEntity()     // Catch:{ Exception -> 0x0059 }
            int r3 = r3.h3c     // Catch:{ Exception -> 0x0059 }
            goto L_0x00af
        L_0x00ae:
            r3 = 0
        L_0x00af:
            r2.f((int) r3)     // Catch:{ Exception -> 0x0059 }
            java.lang.String r3 = ".zip"
            boolean r3 = r1.contains(r3)     // Catch:{ Exception -> 0x0059 }
            if (r3 == 0) goto L_0x00de
            java.lang.String r3 = "md5filename"
            boolean r3 = r1.contains(r3)     // Catch:{ Exception -> 0x0059 }
            if (r3 == 0) goto L_0x00de
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager r3 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x0059 }
            java.lang.String r3 = r3.getH5ResAddress(r1)     // Catch:{ Exception -> 0x0059 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0059 }
            com.mbridge.msdk.mbnative.controller.NativeController$t r4 = new com.mbridge.msdk.mbnative.controller.NativeController$t     // Catch:{ Exception -> 0x0059 }
            java.lang.String r5 = r9.i     // Catch:{ Exception -> 0x0059 }
            r4.<init>(r5, r0, r3)     // Catch:{ Exception -> 0x0059 }
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x0059 }
            r0.downloadH5Res(r2, r1, r4)     // Catch:{ Exception -> 0x0059 }
            goto L_0x0059
        L_0x00de:
            com.mbridge.msdk.foundation.download.download.HTMLResourceManager r3 = com.mbridge.msdk.foundation.download.download.HTMLResourceManager.getInstance()     // Catch:{ Exception -> 0x0059 }
            java.lang.String r3 = r3.getHtmlContentFromUrl(r1)     // Catch:{ Exception -> 0x0059 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0059 }
            com.mbridge.msdk.mbnative.controller.NativeController$q r4 = new com.mbridge.msdk.mbnative.controller.NativeController$q     // Catch:{ Exception -> 0x0059 }
            java.lang.String r5 = r9.i     // Catch:{ Exception -> 0x0059 }
            r4.<init>(r5, r0, r3)     // Catch:{ Exception -> 0x0059 }
            com.mbridge.msdk.foundation.download.download.H5DownLoadManager r0 = com.mbridge.msdk.foundation.download.download.H5DownLoadManager.getInstance()     // Catch:{ Exception -> 0x0059 }
            r0.downloadH5Res(r2, r1, r4)     // Catch:{ Exception -> 0x0059 }
            goto L_0x0059
        L_0x00fa:
            java.lang.String r10 = c0     // Catch:{ all -> 0x0102 }
            java.lang.String r0 = "please import the videocommon and nativex aar"
            com.mbridge.msdk.foundation.tools.o0.b(r10, r0)     // Catch:{ all -> 0x0102 }
            goto L_0x010a
        L_0x0102:
            r10 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L_0x010a
            r10.printStackTrace()
        L_0x010a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.NativeController.d(java.util.List):void");
    }

    /* access modifiers changed from: private */
    public boolean c(List<Campaign> list) {
        if ((!TextUtils.isEmpty(this.N) && list != null && list.size() == 0) || list == null || list.size() <= 0) {
            return false;
        }
        com.mbridge.msdk.mbnative.listener.a aVar = this.f;
        if (aVar == null) {
            return true;
        }
        CampaignEx campaignEx = (CampaignEx) list.get(0);
        if (campaignEx != null && campaignEx.isActiveOm()) {
            AdSession a2 = a(campaignEx);
            this.a0 = a2;
            if (a2 != null) {
                a2.start();
                AdEvents createAdEvents = AdEvents.createAdEvents(this.a0);
                this.b0 = createAdEvents;
                createAdEvents.loaded();
            }
        }
        int template = campaignEx != null ? campaignEx.getTemplate() : 2;
        com.mbridge.msdk.foundation.db.j a3 = com.mbridge.msdk.foundation.db.j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.h));
        a3.a();
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx2 = (CampaignEx) list.get(i2);
            if (!a3.a(campaignEx2.getId())) {
                com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                gVar.a(campaignEx2.getId());
                gVar.b(campaignEx2.getFca());
                gVar.c(campaignEx2.getFcb());
                gVar.a(0);
                gVar.d(0);
                gVar.a(System.currentTimeMillis());
                a3.b(gVar);
            }
        }
        if (!this.L || !this.K) {
            if (list.size() > 0) {
                for (Campaign videoLength : list) {
                    videoLength.setVideoLength(0);
                }
                a(list, template, (NativeListener.NativeAdListener) aVar);
                return true;
            }
            a(aVar, "has no ads", (CampaignEx) null);
            return true;
        } else if (h().m() == 3) {
            List<Campaign> e2 = e(list);
            if (list.size() > 0) {
                a(list, (o) new l(e2, template, aVar, list));
                return true;
            }
            a(aVar, "has no ads", (CampaignEx) null);
            return true;
        } else {
            List<Campaign> b2 = b(list);
            if (b2 == null || b2.size() <= 0) {
                a(list, template, (NativeListener.NativeAdListener) aVar);
                return true;
            }
            a(b2, (o) new m(list, template, aVar));
            return true;
        }
    }

    public static boolean b(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        try {
            if (!map.containsKey("app_id") || !map.containsKey("app_key") || !map.containsKey(MBridgeConstans.KEY_WORD) || map.get(MBridgeConstans.KEY_WORD) == null) {
                return false;
            }
            return true;
        } catch (Exception e2) {
            o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            return false;
        }
    }

    public void b(int i2, String str) {
        com.mbridge.msdk.mbnative.listener.a aVar;
        Long poll;
        Queue<Integer> queue = this.k;
        int i3 = 1;
        if (queue != null && queue.size() > 0) {
            Integer poll2 = this.k.poll();
            if (poll2 != null) {
                i3 = poll2.intValue();
            }
            int i4 = i3;
            this.R = (long) MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.l;
            if (!(queue2 == null || queue2.size() <= 0 || (poll = this.l.poll()) == null)) {
                this.R = poll.longValue();
            }
            b(i4, this.R, i2, str);
        } else if (!this.v && (aVar = this.f) != null) {
            this.v = true;
            aVar.onAdLoadError("no ad source");
        }
    }

    public String e() {
        ArrayList arrayList = new ArrayList();
        List<Campaign> list = this.Y;
        if (list != null) {
            for (Campaign creativeId : list) {
                CampaignEx campaignEx = new CampaignEx();
                campaignEx.setCreativeId(creativeId.getCreativeId());
                arrayList.add(campaignEx);
            }
        }
        return com.mbridge.msdk.foundation.same.c.b((List<CampaignEx>) arrayList);
    }

    public static List<String> a(Map<String, Object> map) {
        Exception e2;
        ArrayList arrayList = null;
        try {
            if (!(map.get(MBridgeConstans.KEY_WORD) instanceof String)) {
                return null;
            }
            String str = (String) map.get(MBridgeConstans.KEY_WORD);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            while (i2 < jSONArray.length()) {
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString(TtmlNode.TAG_P);
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList2.add(optString);
                        }
                    }
                    i2++;
                } catch (Exception e3) {
                    e2 = e3;
                    arrayList = arrayList2;
                    o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e2));
                    return arrayList;
                }
            }
            return arrayList2;
        } catch (Exception e4) {
            e2 = e4;
            o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e2));
            return arrayList;
        }
    }

    public void b(int i2, long j2, int i3, String str) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2;
        if (i3 == 0 && (a2 = com.mbridge.msdk.mbnative.cache.c.a(i2)) != null) {
            if ((i2 == 1 || i2 == 2) && this.d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                this.r = this.H;
            } else {
                this.r = this.q;
            }
            if (c(a(i2, a(a2.a(this.i, this.r))))) {
                return;
            }
        }
        if (i2 == 1) {
            a(j2, i3, true, this.i, str);
        } else if (i2 != 2) {
            a(i2, j2, i3, str);
        } else {
            a(2, j2, i3, str);
        }
    }

    public List<Campaign> a(String str, int i2) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2;
        com.mbridge.msdk.setting.l e2 = com.mbridge.msdk.setting.h.b().e("", str);
        this.Q = e2;
        if (e2 == null) {
            this.Q = com.mbridge.msdk.setting.l.i(str);
        }
        List<Integer> b2 = this.Q.b();
        this.f5704b = b2;
        if (b2 == null || b2.size() <= 0 || !this.f5704b.contains(1) || (a2 = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return a2.a(str, i2);
    }

    /* access modifiers changed from: private */
    public void b(Context context, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.needShowIDialog() && com.mbridge.msdk.util.b.a()) {
                    h hVar = new h(campaignEx);
                    if (com.mbridge.msdk.click.c.a(campaignEx) && campaignEx.needShowIDialog()) {
                        if (!a(this.p, context, campaignEx, this.i, (com.mbridge.msdk.widget.dialog.b) hVar)) {
                            b(campaignEx);
                            this.f.onAdClick(campaignEx);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                o0.a(c0, th.getMessage());
            }
        }
        this.p.a(campaignEx, (NativeListener.NativeAdListener) this.f);
        b(campaignEx);
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i2);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e2) {
            o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
        return 0;
    }

    public void d() {
        m0.b();
    }

    /* access modifiers changed from: private */
    public void b(CampaignEx campaignEx) {
        if (campaignEx != null && !campaignEx.isReportClick()) {
            campaignEx.setReportClick(true);
            if (campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().d() != null) {
                com.mbridge.msdk.click.a.a(this.h, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().d(), false, false);
            }
        }
    }

    public void a(String str, String str2) {
        this.e.a(this.h, str, str2, this.i);
    }

    public void a(int i2, String str) {
        boolean z2 = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.U = false;
        this.N = str;
        this.f.a(!TextUtils.isEmpty(str));
        this.J = null;
        Map<String, Long> map = d0;
        if (map != null && map.size() > 0) {
            d0.clear();
        }
        if (d.g() != null && d.g().containsKey(this.i)) {
            z2 = Boolean.TRUE.equals(d.g().get(this.i));
        }
        a(z2, i2);
    }

    public void b(Campaign campaign, View view) {
        b(campaign, view, (List<View>) null);
    }

    /* access modifiers changed from: private */
    public void c() {
        Timer timer = this.M;
        if (timer != null) {
            timer.cancel();
            this.M = null;
        }
    }

    public void b(Campaign campaign, View view, List<View> list) {
        if (!(view == null || this.P == null)) {
            try {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.P);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (campaign != null) {
            int type = campaign.getType();
            if (type == 1 || type == 2) {
                Class<MBMediaView> cls = MBMediaView.class;
                try {
                    int i2 = MBMediaView.p0;
                } catch (Throwable unused) {
                    cls = null;
                }
                if (list != null && list.size() > 0) {
                    for (View a2 : list) {
                        a(a2, (Class) cls);
                    }
                } else if (view != null) {
                    a(view, (Class) cls);
                }
            }
        }
    }

    private List<Campaign> b(List<Campaign> list) {
        ArrayList arrayList = null;
        if (list != null) {
            for (Campaign next : list) {
                if (next instanceof CampaignEx) {
                    CampaignEx campaignEx = (CampaignEx) next;
                    if (TextUtils.isEmpty(campaignEx.getImageUrl()) && !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(next);
                    }
                }
            }
        }
        return arrayList;
    }

    private void a(boolean z2, int i2) {
        boolean z3;
        if (!z2 || i2 != 1 || !a(i2)) {
            String b2 = com.mbridge.msdk.foundation.controller.c.m().b();
            String c2 = com.mbridge.msdk.foundation.controller.c.m().c();
            if (this.d.containsKey("app_id") && this.d.containsKey("app_key") && this.d.containsKey(MBridgeConstans.KEY_WORD)) {
                b2 = (String) this.d.get("app_id");
                c2 = (String) this.d.get("app_key");
            }
            a(b2, c2);
            com.mbridge.msdk.setting.l e2 = com.mbridge.msdk.setting.h.b().e(b2, this.i);
            this.Q = e2;
            if (e2 == null) {
                this.Q = com.mbridge.msdk.setting.l.i(this.i);
            }
            d.d().put(this.i, Integer.valueOf(this.Q.y() * this.r));
            this.f5704b = this.Q.b();
            this.c = this.Q.c();
            this.T = this.Q.f();
            this.S = this.Q.e();
            this.r = this.q;
            List<Integer> list = this.f5704b;
            if (list == null || list.size() == 0) {
                com.mbridge.msdk.mbnative.listener.a aVar = this.f;
                if (aVar != null) {
                    this.v = true;
                    aVar.onAdLoadError("do not have sorceList");
                    return;
                }
                return;
            }
            try {
                z3 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(com.mbridge.msdk.foundation.controller.c.m().d());
            } catch (Exception unused) {
                z3 = false;
            }
            if (!z3) {
                com.mbridge.msdk.mbnative.listener.a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.onAdLoadError("webview is not available");
                    return;
                }
                return;
            }
            if (this.d.containsKey(MBridgeConstans.NATIVE_INFO) && this.m == null) {
                this.m = (String) this.d.get(MBridgeConstans.NATIVE_INFO);
                f();
            }
            if ((this.f5704b.contains(1) && this.f5704b.get(0).intValue() != 1) || i2 != 0 || !c(a(this.i, this.r, this.N))) {
                this.X = true;
                if (this.f5704b.contains(1) && i2 == 0 && this.f5704b.get(0).intValue() != 1) {
                    int intValue = this.f5704b.get(0).intValue();
                    com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2 = com.mbridge.msdk.mbnative.cache.c.a(intValue);
                    if (intValue != 2 || !this.d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        this.r = this.q;
                    } else {
                        this.r = this.H;
                    }
                    if (a2 == null || !c(a(intValue, a(a2.a(this.i, this.r))))) {
                        this.X = false;
                        try {
                            a((long) (this.c.get(this.f5704b.indexOf(1)).intValue() * 1000), i2, false, this.i, this.N);
                        } catch (Exception unused2) {
                        }
                    } else {
                        return;
                    }
                }
                this.a.sendEmptyMessageDelayed(1, (long) (this.Q.K() * 1000));
                j();
                b(i2, this.N);
            }
        }
    }

    public NativeController() {
        this.q = 1;
        this.r = 1;
        this.s = -1;
        this.t = 0;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.F = new CopyOnWriteArrayList<>();
        this.G = new Hashtable<>();
        this.H = 1;
        this.I = 2;
        this.N = "";
        this.O = "";
        this.Z = "";
    }

    public boolean a(int i2) {
        int i3;
        int i4;
        int i5;
        com.mbridge.msdk.mbnative.listener.a aVar;
        int i6 = 0;
        if (d.g().containsKey(this.i) && Boolean.TRUE.equals(d.g().get(this.i))) {
            Map<String, Map<Long, Object>> f2 = d.f();
            Map map = f2.get(i2 + "_" + this.i);
            Integer num = d.c().get(this.i);
            com.mbridge.msdk.setting.g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(com.mbridge.msdk.setting.h.b());
            if (num != null) {
                this.r = num.intValue();
            }
            if (map != null && map.size() > 0) {
                Long l2 = (Long) map.keySet().iterator().next();
                long currentTimeMillis = System.currentTimeMillis();
                if (DxDJysLV5r == null) {
                    DxDJysLV5r = com.mbridge.msdk.setting.h.b().a();
                }
                if (currentTimeMillis - l2.longValue() >= DxDJysLV5r.Z() * 1000) {
                    f2.remove(i2 + "_" + this.i);
                } else if (i2 == 1) {
                    List<Frame> list = (List) map.get(l2);
                    if (list == null || list.size() <= 0 || (aVar = this.f) == null) {
                        return false;
                    }
                    if (this.A >= list.size()) {
                        f2.remove(i2 + "_" + this.i);
                        aVar.onAdFramesLoaded(list);
                        return true;
                    } else if (this.A == 0) {
                        return false;
                    } else {
                        List subList = list.subList(0, this.z);
                        aVar.onAdFramesLoaded(list);
                        list.removeAll(subList);
                        map.put(l2, subList);
                        ArrayList arrayList = new ArrayList();
                        for (Frame frame : list) {
                            if (i6 >= this.A) {
                                arrayList.add(frame);
                            }
                            i6++;
                        }
                        map.put(l2, arrayList);
                        f2.put(i2 + "_" + this.i, map);
                        aVar.onAdFramesLoaded(subList);
                        return true;
                    }
                } else {
                    List list2 = (List) map.get(l2);
                    if (list2 != null && list2.size() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        if (((CampaignEx) list2.get(0)).getType() == 1) {
                            if (TextUtils.isEmpty(this.m)) {
                                i3 = Math.min(this.y, list2.size());
                            } else {
                                try {
                                    JSONArray jSONArray = new JSONArray(this.m);
                                    if (jSONArray.length() > 0) {
                                        i5 = 0;
                                        i4 = 0;
                                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                                            JSONObject jSONObject = (JSONObject) jSONArray.opt(i7);
                                            int optInt = jSONObject.optInt("id", 0);
                                            if (2 == optInt) {
                                                i5 = jSONObject.optInt("ad_num");
                                            } else if (3 == optInt) {
                                                i4 = jSONObject.optInt("ad_num");
                                            }
                                        }
                                    } else {
                                        i5 = 0;
                                        i4 = 0;
                                    }
                                    if (3 == ((CampaignEx) list2.get(0)).getTemplate()) {
                                        i3 = Math.min(i4, list2.size());
                                    } else {
                                        i3 = Math.min(i5, list2.size());
                                    }
                                } catch (Exception unused) {
                                    o0.b(c0, "load from catch error in get nativeinfo adnum");
                                    i3 = 0;
                                }
                            }
                            if (i3 <= 0) {
                                return false;
                            }
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext() && i6 != i3) {
                                CampaignEx campaignEx = (CampaignEx) it2.next();
                                campaignEx.getTemplate();
                                arrayList2.add(campaignEx);
                                it2.remove();
                                i6++;
                            }
                        } else {
                            int min = Math.min(this.y, list2.size());
                            if (min > 0) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext() && i6 != min) {
                                    CampaignEx campaignEx2 = (CampaignEx) it3.next();
                                    campaignEx2.getTemplate();
                                    arrayList2.add(campaignEx2);
                                    it3.remove();
                                    i6++;
                                }
                            }
                        }
                        c((List<Campaign>) arrayList2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void a(String str, int i2, String str2, CampaignEx campaignEx) {
        Queue<Integer> queue = this.k;
        if ((queue == null || queue.size() > 0) && this.k != null) {
            b(i2, str2);
            return;
        }
        com.mbridge.msdk.mbnative.listener.a aVar = this.f;
        if (aVar != null && !this.v) {
            this.v = true;
            aVar.a(campaignEx, str);
        }
    }

    public synchronized void a(int i2, long j2, int i3, String str) {
        com.mbridge.msdk.foundation.same.net.wrapper.e eVar;
        n nVar;
        com.mbridge.msdk.mbnative.service.net.a aVar;
        p pVar;
        int i4;
        com.mbridge.msdk.foundation.entity.k kVar;
        int i5 = i2;
        long j3 = j2;
        int i6 = i3;
        String str2 = str;
        synchronized (this) {
            if (this.d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                this.r = Math.max(this.V, this.W);
            }
            String str3 = null;
            if (i6 == 0) {
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2 = com.mbridge.msdk.mbnative.cache.c.a(i2);
                if (a2 == null || !c(a(1, a(a2.a(this.i, this.r))))) {
                    try {
                        n nVar2 = this.J;
                        if (nVar2 != null && !this.U) {
                            nVar2.b(true);
                        }
                        if (this.U && !this.v) {
                            a("mb load failed", i6, str2, (CampaignEx) null);
                        }
                        if (!this.X) {
                            return;
                        }
                    } catch (Exception e2) {
                        Exception exc = e2;
                        String str4 = c0;
                        o0.b(str4, com.mbridge.msdk.mbnative.common.a.a(exc));
                        o0.b(str4, exc.getMessage());
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    return;
                }
            }
            int i7 = this.s;
            if (i7 == -1) {
                this.s = i5;
            } else if (i7 != i5) {
                this.t = 0;
            }
            com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.h)).a();
            com.mbridge.msdk.mbnative.service.net.a aVar2 = new com.mbridge.msdk.mbnative.service.net.a(this.h);
            com.mbridge.msdk.foundation.same.net.wrapper.e eVar2 = new com.mbridge.msdk.foundation.same.net.wrapper.e();
            String b2 = com.mbridge.msdk.foundation.controller.c.m().b();
            String c2 = com.mbridge.msdk.foundation.controller.c.m().c();
            Map<String, Object> map = this.d;
            if (map != null && map.containsKey("app_id") && this.d.containsKey("app_key") && this.d.containsKey(MBridgeConstans.KEY_WORD) && this.d.get(MBridgeConstans.KEY_WORD) != null) {
                if (this.d.get("app_id") instanceof String) {
                    b2 = (String) this.d.get("app_id");
                }
                if (this.d.get("app_key") instanceof String) {
                    c2 = (String) this.d.get("app_key");
                }
                if (this.d.get(MBridgeConstans.KEY_WORD) instanceof String) {
                    str3 = (String) this.d.get(MBridgeConstans.KEY_WORD);
                }
                if (!TextUtils.isEmpty(str3)) {
                    eVar2.a("smart", i0.b(str3));
                }
            }
            eVar2.a("app_id", b2);
            eVar2.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.i);
            if (!TextUtils.isEmpty(this.j)) {
                eVar2.a(MBridgeConstans.PLACEMENT_ID, this.j);
            }
            eVar2.a("req_type", "2");
            if (!TextUtils.isEmpty(this.u)) {
                eVar2.a("category", this.u);
            }
            eVar2.a("sign", SameMD5.getMD5(b2 + c2));
            if (this.T <= 0 || i6 != 0) {
                eVar2.a("ad_num", this.q + "");
            } else {
                eVar2.a("ad_num", this.T + "");
            }
            String d2 = t0.d(this.i);
            if (!TextUtils.isEmpty(d2)) {
                eVar2.a(com.mbridge.msdk.foundation.same.report.j.f5602b, d2);
            }
            eVar2.a("only_impression", "1");
            eVar2.a("ping_mode", "1");
            if (this.A != 0) {
                eVar2.a("frame_num", this.A + "");
            }
            if (!TextUtils.isEmpty(this.m)) {
                eVar2.a(MBridgeConstans.NATIVE_INFO, this.m);
                if (i5 == 1) {
                    eVar2.a("tnum", this.H + "");
                }
            } else if (i5 == 1) {
                eVar2.a("tnum", this.q + "");
            }
            a(eVar2, i5);
            String a3 = com.mbridge.msdk.foundation.same.buffer.b.a(this.i, "native");
            if (!TextUtils.isEmpty(a3)) {
                eVar2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.g, a3);
            }
            if (this.d.containsKey(MBridgeConstans.NATIVE_VIDEO_WIDTH) && (this.d.get(MBridgeConstans.NATIVE_VIDEO_WIDTH) instanceof Integer)) {
                eVar2.a("video_width", ((Integer) this.d.get(MBridgeConstans.NATIVE_VIDEO_WIDTH)).intValue() + "");
            }
            if (this.d.containsKey(MBridgeConstans.NATIVE_VIDEO_HEIGHT) && (this.d.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT) instanceof Integer)) {
                eVar2.a("video_height", ((Integer) this.d.get(MBridgeConstans.NATIVE_VIDEO_HEIGHT)).intValue() + "");
            }
            if (this.d.containsKey(MBridgeConstans.NATIVE_VIDEO_SUPPORT) && (this.d.get(MBridgeConstans.NATIVE_VIDEO_SUPPORT) instanceof Boolean)) {
                ((Boolean) this.d.get(MBridgeConstans.NATIVE_VIDEO_SUPPORT)).getClass();
            }
            eVar2.a("video_version", "2.0");
            if (com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b()) == null) {
                com.mbridge.msdk.setting.h.b().a();
            }
            if (!b(this.d)) {
                JSONArray b3 = t0.b(this.h, this.i);
                if (b3.length() > 0) {
                    eVar2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.h, t0.a(b3));
                }
            }
            if (d.g().containsKey(this.i) && d.g().get(this.i).booleanValue() && d.e().get(this.i) != null && (kVar = d.e().get(this.i)) != null) {
                if (i5 == 1) {
                    this.t = kVar.a();
                } else if (i5 == 2) {
                    this.t = kVar.b();
                }
            }
            eVar2.a("offset", this.t + "");
            eVar2.a("ad_type", "42");
            eVar2.a(CampaignEx.JSON_KEY_AD_SOURCE_ID, i5 + "");
            if (!TextUtils.isEmpty(this.o)) {
                eVar2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.i, this.o);
            }
            n nVar3 = new n();
            nVar3.b(a(this.d));
            nVar3.setUnitId(this.i);
            nVar3.setPlacementId(this.j);
            nVar3.setAdType(42);
            nVar3.b(true);
            p pVar2 = r1;
            p pVar3 = new p(1, nVar3, i3, str);
            nVar3.a((Runnable) pVar2);
            nVar3.a(i6);
            nVar3.a(str2);
            if (i6 == 0) {
                if (!TextUtils.isEmpty(str)) {
                    eVar2.a("token", str2);
                }
                nVar = nVar3;
                eVar = eVar2;
                aVar = aVar2;
                pVar = pVar2;
                i4 = 1;
                aVar2.choiceV3OrV5BySetting(1, eVar, nVar, str, com.mbridge.msdk.foundation.same.c.a(j3, (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
            } else {
                nVar = nVar3;
                eVar = eVar2;
                aVar = aVar2;
                pVar = pVar2;
                i4 = 1;
            }
            if (i6 == i4) {
                aVar.getLoadOrSetting(1, com.mbridge.msdk.foundation.same.net.utils.d.h().b0, eVar, nVar, "campaign", com.mbridge.msdk.foundation.same.c.a(j3, (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
            }
            this.a.postDelayed(pVar, j3);
        }
    }

    private void a(View view, CampaignEx campaignEx) {
        BitmapDrawable a2;
        ImageView imageView;
        if ((view instanceof FrameLayout) && (a2 = com.mbridge.msdk.foundation.controller.c.m().a(this.i, campaignEx.getAdType())) != null) {
            try {
                int childCount = ((ViewGroup) view).getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        imageView = null;
                        break;
                    }
                    View childAt = ((ViewGroup) view).getChildAt(i2);
                    if ((childAt instanceof ImageView) && childAt.getTag() != null && "mb_wm".equals((String) childAt.getTag())) {
                        ((ImageView) childAt).setLayoutParams(new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                        imageView = (ImageView) childAt;
                        break;
                    }
                    i2++;
                }
                if (imageView == null) {
                    imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                    imageView.setTag("mb_wm");
                    t0.a(imageView, a2, view.getResources().getDisplayMetrics());
                    if (imageView.getParent() == null) {
                        ((FrameLayout) view).addView(imageView, new FrameLayout.LayoutParams(view.getWidth(), view.getHeight()));
                    }
                    AdSession adSession = this.a0;
                    if (adSession != null) {
                        adSession.addFriendlyObstruction(imageView, FriendlyObstructionPurpose.OTHER, (String) null);
                    }
                }
                this.P = new e(imageView, view);
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.P);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(Campaign campaign, View view, List<View> list) {
        try {
            a(view, (CampaignEx) campaign);
            NativeListener.NativeTrackingListener nativeTrackingListener = this.g;
            if (nativeTrackingListener != null) {
                this.p.a(nativeTrackingListener);
            }
            com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.i, campaign, this.N);
            CampaignEx campaignEx = (CampaignEx) campaign;
            Class<MBMediaView> cls = MBMediaView.class;
            try {
                int i2 = MBMediaView.p0;
            } catch (Throwable unused) {
                cls = null;
            }
            com.mbridge.msdk.foundation.same.buffer.b.a(this.i, campaignEx, "native");
            if (view != null) {
                if (cls == null || !cls.isInstance(view)) {
                    view.setOnClickListener(new f(campaignEx));
                } else {
                    return;
                }
            }
            if (list != null && list.size() > 0) {
                Iterator<View> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    View next = it2.next();
                    if (cls != null && cls.isInstance(next)) {
                        break;
                    }
                    next.setOnClickListener(new g(campaignEx));
                }
            }
            if (!campaignEx.isReport()) {
                a(campaignEx, view, list);
                String str = c0;
                Log.e(str, "sendImpression" + campaignEx);
            }
        } catch (Exception unused2) {
            o0.b(c0, "registerview exception!");
        }
    }

    public void a(Campaign campaign, View view) {
        try {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.g;
            if (nativeTrackingListener != null) {
                this.p.a(nativeTrackingListener);
            }
            com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.i, campaign, this.N);
            CampaignEx campaignEx = (CampaignEx) campaign;
            com.mbridge.msdk.foundation.same.buffer.b.a(this.i, campaignEx, "native");
            i iVar = new i(campaignEx);
            Class<MBMediaView> cls = MBMediaView.class;
            try {
                int i2 = MBMediaView.p0;
                a(view, (View.OnClickListener) iVar, (Class) cls);
            } catch (Throwable unused) {
                a(view, (View.OnClickListener) iVar, (Class) null);
            }
            if (!com.mbridge.msdk.util.b.a()) {
                a(view, (CampaignEx) campaign);
            }
            if (!campaignEx.isReport()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                a(campaignEx, view, (List<View>) arrayList);
                String str = c0;
                o0.c(str, "sendImpression" + campaignEx);
            }
        } catch (Exception unused2) {
            o0.b(c0, "registerview exception!");
        }
    }

    private AdSession a(CampaignEx campaignEx) {
        if (this.G == null) {
            this.G = new Hashtable<>();
        }
        String requestIdNotice = campaignEx.getRequestIdNotice();
        AdSession adSession = this.G.get(requestIdNotice);
        if (adSession == null && campaignEx.isActiveOm() && TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
            adSession = com.mbridge.msdk.omsdk.b.a(this.h, true, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.i, "", campaignEx.getRequestIdNotice());
        }
        if (adSession != null) {
            this.G.put(requestIdNotice, adSession);
        }
        return adSession;
    }

    private void a(CampaignEx campaignEx, View view, List<View> list) {
        AdSession adSession;
        try {
            if (this.h == null || campaignEx == null) {
                adSession = null;
            } else {
                adSession = a(campaignEx);
                if (adSession != null) {
                    adSession.registerAdView(view);
                    adSession.start();
                }
            }
            AdSession adSession2 = adSession;
            com.mbridge.msdk.setting.l lVar = this.Q;
            int s2 = lVar != null ? lVar.s() : 0;
            if (campaignEx != null && campaignEx.getImpReportType() == 1) {
                s2 = 0;
            }
            s sVar = new s(campaignEx, view, list, this, adSession2);
            if (this.F == null) {
                this.F = new CopyOnWriteArrayList<>();
            }
            this.F.add(sVar);
            sVar.setOnStateChangeListener(new j(sVar));
            Handler handler = this.a;
            if (handler != null) {
                handler.postDelayed(sVar, (long) (s2 * 1000));
            }
        } catch (Exception e2) {
            o0.b(c0, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
    }

    private void a(View view, View.OnClickListener onClickListener, Class cls) {
        if (view != null && onClickListener != null) {
            if (cls != null) {
                try {
                    if (cls.isInstance(view)) {
                        return;
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
            view.setOnClickListener(onClickListener);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    a(viewGroup.getChildAt(i2), onClickListener, cls);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(CampaignEx campaignEx, View view, List<View> list, AdSession adSession) {
        try {
            k kVar = new k(campaignEx);
            c cVar = new c(list, kVar, new Handler(Looper.getMainLooper()), campaignEx.getImpReportType());
            cVar.a(view);
            List<c> list2 = this.D;
            if (list2 != null) {
                list2.add(cVar);
            }
            List<c.d> list3 = this.E;
            if (list3 != null) {
                list3.add(kVar);
            }
            AdEvents adEvents = this.b0;
            if (adEvents != null) {
                adEvents.impressionOccurred();
            }
        } catch (Exception unused) {
        }
    }

    private void a(View view, Class cls) {
        if (view != null) {
            if (cls != null) {
                try {
                    if (cls.isInstance(view)) {
                        return;
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
            view.setOnClickListener((View.OnClickListener) null);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    a(viewGroup.getChildAt(i2), cls);
                }
            }
        }
    }

    public List<Campaign> a(String str, int i2, String str2) {
        int i3;
        int i4;
        List<Campaign> list = null;
        if (this.f5704b != null) {
            ArrayList arrayList = new ArrayList(this.f5704b);
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2 = com.mbridge.msdk.mbnative.cache.c.a(((Integer) arrayList.get(i5)).intValue());
                if (a2 != null) {
                    if ((((Integer) arrayList.get(i5)).intValue() == 1 || ((Integer) arrayList.get(i5)).intValue() == 2) && this.d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        i4 = this.H;
                    } else {
                        i4 = this.q;
                    }
                    list = a(((Integer) arrayList.get(i5)).intValue(), a2.a(str, i4));
                    if (list != null) {
                        break;
                    }
                }
            }
            if (list == null) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a3 = com.mbridge.msdk.mbnative.cache.c.a(((Integer) arrayList.get(i6)).intValue());
                    if ((((Integer) arrayList.get(i6)).intValue() == 1 || ((Integer) arrayList.get(i6)).intValue() == 2) && this.d.containsKey(MBridgeConstans.NATIVE_INFO)) {
                        i3 = this.H;
                    } else {
                        i3 = this.q;
                    }
                    list = a(((Integer) arrayList.get(i6)).intValue(), a3.b(str, i3));
                    if (list != null) {
                        break;
                    }
                }
            }
        }
        return a(list);
    }

    /* access modifiers changed from: private */
    public void a(List<Campaign> list, int i2, NativeListener.NativeAdListener nativeAdListener) {
        this.a.post(new a(list, nativeAdListener, i2));
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.mbnative.listener.a aVar, String str, CampaignEx campaignEx) {
        this.a.post(new b(aVar, campaignEx, str));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0035, code lost:
        r0 = r4.size();
        r1 = r2.W;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.out.Campaign> a(int r3, java.util.List<com.mbridge.msdk.out.Campaign> r4) {
        /*
            r2 = this;
            r0 = 1
            if (r3 != r0) goto L_0x0041
            java.util.Map<java.lang.String, java.lang.Object> r3 = r2.d
            java.lang.String r1 = "native_info"
            boolean r3 = r3.containsKey(r1)
            if (r3 == 0) goto L_0x0041
            if (r4 == 0) goto L_0x0041
            int r3 = r4.size()
            if (r3 <= 0) goto L_0x0041
            r3 = 0
            java.lang.Object r1 = r4.get(r3)
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = (com.mbridge.msdk.foundation.entity.CampaignEx) r1
            if (r1 == 0) goto L_0x0022
            int r0 = r1.getTemplate()
        L_0x0022:
            r1 = 2
            if (r0 != r1) goto L_0x0032
            int r0 = r4.size()
            int r1 = r2.V
            if (r0 < r1) goto L_0x0041
            java.util.List r4 = r4.subList(r3, r1)
            goto L_0x0041
        L_0x0032:
            r1 = 3
            if (r0 != r1) goto L_0x0041
            int r0 = r4.size()
            int r1 = r2.W
            if (r0 < r1) goto L_0x0041
            java.util.List r4 = r4.subList(r3, r1)
        L_0x0041:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.NativeController.a(int, java.util.List):java.util.List");
    }

    private void a(List<Campaign> list, o oVar) {
        c();
        long currentTimeMillis = System.currentTimeMillis();
        Timer timer = new Timer();
        this.M = timer;
        timer.schedule(new d(currentTimeMillis, oVar, list), 0, 1000);
    }

    /* access modifiers changed from: private */
    public List<Campaign> a(List<Campaign> list, boolean z2) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                Campaign campaign = list.get(size);
                String id = campaign.getId();
                boolean z3 = campaign instanceof CampaignEx;
                if (z3) {
                    StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(id);
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    OooOO0O.append(campaignEx.getVideoUrlEncode());
                    OooOO0O.append(campaignEx.getBidToken());
                    id = OooOO0O.toString();
                }
                com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.i, id);
                if (z2) {
                    if (a2 == null || !com.mbridge.msdk.videocommon.download.l.a(a2, h().C())) {
                        com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.i, list.remove(size), this.N);
                    }
                } else if (z3) {
                    CampaignEx campaignEx2 = (CampaignEx) campaign;
                    if (TextUtils.isEmpty(campaignEx2.getImageUrl()) && !TextUtils.isEmpty(campaignEx2.getVideoUrlEncode()) && (a2 == null || !com.mbridge.msdk.videocommon.download.l.a(a2, h().C()))) {
                        com.mbridge.msdk.mbnative.cache.c.a(campaign.getType()).a(this.i, list.remove(size), this.N);
                    }
                }
            }
        }
        return list;
    }

    /* access modifiers changed from: private */
    public List<Campaign> a(List<Campaign> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (Campaign next : list) {
            if (next instanceof CampaignEx) {
                CampaignEx campaignEx = (CampaignEx) next;
                if (TextUtils.isEmpty(this.N) && TextUtils.isEmpty(campaignEx.getBidToken()) && !campaignEx.isBidCampaign()) {
                    arrayList2.add(campaignEx);
                } else if (!TextUtils.isEmpty(this.N) && TextUtils.equals(campaignEx.getBidToken(), this.N)) {
                    arrayList.add(next);
                }
            } else {
                arrayList2.add(next);
            }
        }
        return TextUtils.isEmpty(this.N) ? arrayList2 : arrayList;
    }
}
