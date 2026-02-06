package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.OnImageLoadListener;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

public class d extends b {
    private static final String r = "d";
    /* access modifiers changed from: private */
    public static Map<String, Map<Long, Object>> s = new HashMap();
    private static Map<String, Boolean> t = new HashMap();
    private static Map<String, k> u = new HashMap();
    /* access modifiers changed from: private */
    public static Map<String, Integer> v = new HashMap();
    private static Map<String, Integer> w = new HashMap();
    private static d x = null;
    private static int y = -1;
    private static int z = -2;

    /* renamed from: b  reason: collision with root package name */
    private j f5724b;
    private com.mbridge.msdk.click.a c;
    private l d;
    private String e;
    Queue<Integer> f = null;
    Queue<Long> g = null;
    private int h = 0;
    private Map<String, Object> i;
    private List<Integer> j;
    protected List<Integer> k;
    private List<Integer> l;
    /* access modifiers changed from: private */
    public boolean m;
    /* access modifiers changed from: private */
    public boolean n;
    private int o;
    private int p;
    private com.mbridge.msdk.foundation.same.task.b q = new com.mbridge.msdk.foundation.same.task.b(com.mbridge.msdk.foundation.controller.c.m().d());

    public class a extends Handler {
        public a() {
        }

        public void handleMessage(Message message) {
        }
    }

    public class b extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {
        /* access modifiers changed from: private */
        public int c;
        /* access modifiers changed from: private */
        public int d;
        /* access modifiers changed from: private */
        public int e;
        /* access modifiers changed from: private */
        public int f;
        /* access modifiers changed from: private */
        public int g;
        private List<String> h = null;
        /* access modifiers changed from: private */
        public boolean i = false;
        /* access modifiers changed from: private */
        public Runnable j;
        /* access modifiers changed from: private */
        public boolean k = true;
        /* access modifiers changed from: private */
        public com.mbridge.msdk.preload.listenter.a l;

        public class a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            public void run() {
                boolean z;
                int i = 1;
                if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                    z = false;
                } else {
                    Looper.prepare();
                    z = true;
                }
                if (b.this.j != null) {
                    b bVar = b.this;
                    d.this.a.removeCallbacks(bVar.j);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    d.this.a(this.a);
                }
                if (d.s.containsKey("0_" + b.this.unitId)) {
                    d.s.remove("0_" + b.this.unitId);
                }
                if (b.this.g > 0) {
                    if (this.a.ads.size() > b.this.g) {
                        b bVar2 = b.this;
                        int unused = bVar2.d = bVar2.g;
                    } else {
                        int unused2 = b.this.d = this.a.ads.size();
                    }
                } else if (b.this.g == -1) {
                    int unused3 = b.this.d = 0;
                } else if (b.this.g == -3) {
                    int unused4 = b.this.d = this.a.ads.size();
                } else if (b.this.g == -2) {
                    if (this.a.getTemplate() == 3) {
                        if (b.this.f != 0) {
                            b bVar3 = b.this;
                            int unused5 = bVar3.d = bVar3.f;
                        }
                    } else if (b.this.e != 0) {
                        b bVar4 = b.this;
                        int unused6 = bVar4.d = bVar4.e;
                    }
                    if (b.this.d <= 0) {
                        int unused7 = b.this.d = ((Integer) d.v.get(b.this.unitId)).intValue();
                    }
                }
                if (this.a.ads.size() < b.this.d) {
                    int unused8 = b.this.d = this.a.ads.size();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < this.a.ads.size(); i2++) {
                    CampaignEx campaignEx = this.a.ads.get(i2);
                    campaignEx.setCampaignUnitId(b.this.unitId);
                    boolean c = t0.c(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx.getPackageName());
                    d.this.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
                    if (arrayList.size() < b.this.d && campaignEx.getOfferType() != 99) {
                        if (t0.c(campaignEx)) {
                            campaignEx.setRtinsType(c ? 1 : 2);
                        }
                        if (com.mbridge.msdk.foundation.same.c.b(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        } else {
                            t0.a(b.this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                        }
                        b.this.a(campaignEx, (com.mbridge.msdk.foundation.same.report.metrics.c) null, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
                    }
                    d dVar = d.this;
                    dVar.a(dVar.m, (Campaign) campaignEx);
                }
                b bVar5 = b.this;
                d.this.a((List<CampaignEx>) arrayList2, bVar5.unitId);
                if (this.a.getAds().get(0) != null) {
                    i = this.a.getAds().get(0).getType();
                }
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2 = com.mbridge.msdk.mbnative.cache.c.a(i);
                if (a2 != null) {
                    a2.a(b.this.unitId, arrayList);
                }
                d.a(b.this.c, b.this.unitId);
                if (Looper.myLooper() != null && z) {
                    Looper.loop();
                }
                if (this.a.getAds().get(0) != null) {
                    com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a.getAds().get(0).getMaitve(), this.a.getAds().get(0).getMaitve_src());
                }
            }
        }

        /* renamed from: com.mbridge.msdk.mbnative.controller.d$b$b  reason: collision with other inner class name */
        public class C0196b extends c.a {
            final /* synthetic */ CampaignEx a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Context f5726b;

            public C0196b(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.a = campaignEx;
                this.f5726b = context;
            }

            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.a, this.f5726b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f5727b;

            public c(String str, int i) {
                this.a = str;
                this.f5727b = i;
            }

            public void run() {
                boolean z;
                if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                    z = false;
                } else {
                    Looper.prepare();
                    z = true;
                }
                if (!b.this.i) {
                    if (b.this.j != null) {
                        b bVar = b.this;
                        d.this.a.removeCallbacks(bVar.j);
                    }
                    if (b.this.a() == 1 || b.this.k) {
                        b bVar2 = b.this;
                        d dVar = d.this;
                        String str = this.a;
                        int a2 = bVar2.a();
                        b bVar3 = b.this;
                        dVar.a(str, a2, bVar3.unitId, bVar3.placementId, bVar3.l);
                    }
                } else if (b.this.k) {
                    b bVar4 = b.this;
                    d dVar2 = d.this;
                    String str2 = this.a;
                    int a3 = bVar4.a();
                    b bVar5 = b.this;
                    dVar2.a(str2, a3, bVar5.unitId, bVar5.placementId, bVar5.l);
                }
                if (this.f5727b == -1) {
                    d.b(b.this.c, b.this.unitId);
                }
                if (Looper.myLooper() != null && z) {
                    Looper.loop();
                }
            }
        }

        /* renamed from: com.mbridge.msdk.mbnative.controller.d$b$d  reason: collision with other inner class name */
        public class C0197d implements Runnable {
            final /* synthetic */ List a;

            public C0197d(List list) {
                this.a = list;
            }

            public void run() {
                boolean z;
                if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD || Looper.myLooper() != null) {
                    z = false;
                } else {
                    Looper.prepare();
                    z = true;
                }
                if (!b.this.i && b.this.j != null) {
                    b bVar = b.this;
                    d.this.a.removeCallbacks(bVar.j);
                }
                List list = this.a;
                if (list != null && list.size() > 0) {
                    for (Frame campaigns : this.a) {
                        for (CampaignEx a2 : campaigns.getCampaigns()) {
                            d dVar = d.this;
                            dVar.a(dVar.m, (Campaign) a2);
                        }
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(Long.valueOf(System.currentTimeMillis()), this.a);
                    Map a3 = d.s;
                    if (a3.containsKey("1_" + b.this.unitId)) {
                        Map a4 = d.s;
                        a4.remove("1_" + b.this.unitId);
                    }
                    Map a5 = d.s;
                    a5.put("1_" + b.this.unitId, hashMap);
                }
                if (Looper.myLooper() != null && z) {
                    Looper.loop();
                }
            }
        }

        public b(int i2) {
            this.c = i2;
        }

        public void b(List<String> list) {
            this.h = list;
        }

        public void c(int i2) {
            this.e = i2;
        }

        public void d(int i2) {
            this.d = i2;
        }

        public void e(int i2) {
            this.f = i2;
        }

        public void b(int i2) {
            this.g = i2;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.l = aVar;
        }

        public void b(boolean z) {
            this.k = z;
        }

        public void a(boolean z) {
            this.i = z;
        }

        public void a(List<g> list, CampaignUnit campaignUnit) {
            boolean unused = d.this.n = true;
            d.this.a(true, this.l, (String) null);
            d.this.a(new Thread(new a(campaignUnit)));
        }

        /* access modifiers changed from: private */
        public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                com.mbridge.msdk.foundation.same.c.a(campaignEx, d2, cVar, new C0196b(campaignEx, d2, aVar));
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }

        public void a(int i2, String str) {
            d.this.a(new Thread(new c(str, i2)));
        }

        public void a(Runnable runnable) {
            this.j = runnable;
        }

        public void a(List<Frame> list) {
            d.this.a(new Thread(new C0197d(list)));
        }
    }

    public class c implements Runnable {
        private int a;

        /* renamed from: b  reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.task.d f5729b;
        private int c;
        private String d;
        private String e;
        private com.mbridge.msdk.preload.listenter.a f;
        private boolean g = false;

        public c(int i, com.mbridge.msdk.foundation.same.task.d dVar, int i2, String str, String str2) {
            this.a = i;
            this.f5729b = dVar;
            this.c = i2;
            this.d = str;
            this.e = str2;
        }

        public void a(boolean z) {
            this.g = z;
        }

        public void run() {
            this.f5729b.a(true);
            int i = this.a;
            if (i == 1) {
                boolean unused = d.this.n = true;
                if (this.g || this.c == 1) {
                    d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
                }
            } else if (i == 2) {
                d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
            }
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f = aVar;
        }

        public void a(String str) {
            this.d = str;
        }
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.a = new a();
    }

    public static Map<String, Integer> c() {
        return v;
    }

    public static Map<String, Integer> d() {
        return w;
    }

    public static Map<String, k> e() {
        return u;
    }

    public static Map<String, Map<Long, Object>> f() {
        return s;
    }

    public static Map<String, Boolean> g() {
        return t;
    }

    public static void b(int i2, String str) {
        if (u.containsKey(str)) {
            k kVar = u.get(str);
            if (i2 == 1) {
                kVar.a(0);
            } else if (i2 == 2) {
                kVar.b(0);
            }
            u.put(str, kVar);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:55|56) */
    /* JADX WARNING: Code restructure failed: missing block: B:143:?, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(r, "init cam cache failed");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(r, "ADNUM MUST BE INTEGER");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x017e, code lost:
        r3 = r0.get(com.mbridge.msdk.MBridgeConstans.PRELOAD_RESULT_LISTENER);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01f1, code lost:
        if (android.text.TextUtils.isEmpty(r1) != false) goto L_0x01f7;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:114:0x02c5 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:142:0x03a4 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0166 */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x02d6 A[Catch:{ Exception -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02de A[Catch:{ Exception -> 0x006a }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0300 A[Catch:{ all -> 0x03a4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.Map<java.lang.String, java.lang.Object> r21, int r22) {
        /*
            r20 = this;
            r11 = r20
            r0 = r21
            r12 = r22
            r13 = 1
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            java.lang.String r15 = "native_info"
            java.lang.String r1 = "app_key"
            java.lang.String r2 = "app_id"
            java.lang.String r3 = "preload_result_listener"
            java.lang.String r4 = "ad_num"
            java.lang.String r5 = "catetory"
            java.lang.String r6 = "ad_frame_num"
            java.lang.String r7 = "isPreloadImg"
            java.lang.String r8 = "unit_id"
            java.lang.String r9 = "_"
            r11.i = r0     // Catch:{ Exception -> 0x006a }
            r10 = 0
            r11.n = r10     // Catch:{ Exception -> 0x006a }
            boolean r16 = r0.containsKey(r8)     // Catch:{ Exception -> 0x006a }
            if (r16 != 0) goto L_0x0029
            return
        L_0x0029:
            java.lang.Object r8 = r0.get(r8)     // Catch:{ Exception -> 0x006a }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x006a }
            int r16 = r12 + 1
            int r10 = r16 % 2
            java.util.Map<java.lang.String, java.util.Map<java.lang.Long, java.lang.Object>> r13 = s     // Catch:{ Exception -> 0x006a }
            r17 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r14.<init>()     // Catch:{ Exception -> 0x006a }
            r14.append(r10)     // Catch:{ Exception -> 0x006a }
            r14.append(r9)     // Catch:{ Exception -> 0x006a }
            r14.append(r8)     // Catch:{ Exception -> 0x006a }
            java.lang.String r10 = r14.toString()     // Catch:{ Exception -> 0x006a }
            boolean r10 = r13.containsKey(r10)     // Catch:{ Exception -> 0x006a }
            if (r10 == 0) goto L_0x006d
            java.util.Map<java.lang.String, java.util.Map<java.lang.Long, java.lang.Object>> r10 = s     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r13.<init>()     // Catch:{ Exception -> 0x006a }
            r13.append(r12)     // Catch:{ Exception -> 0x006a }
            r13.append(r9)     // Catch:{ Exception -> 0x006a }
            r13.append(r8)     // Catch:{ Exception -> 0x006a }
            java.lang.String r13 = r13.toString()     // Catch:{ Exception -> 0x006a }
            boolean r10 = r10.containsKey(r13)     // Catch:{ Exception -> 0x006a }
            if (r10 != 0) goto L_0x006d
            return
        L_0x006a:
            r0 = move-exception
            goto L_0x03b4
        L_0x006d:
            boolean r10 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x006a }
            if (r10 == 0) goto L_0x0074
            return
        L_0x0074:
            boolean r10 = r0.containsKey(r7)     // Catch:{ Exception -> 0x006a }
            if (r10 == 0) goto L_0x0086
            java.lang.Object r7 = r0.get(r7)     // Catch:{ Exception -> 0x006a }
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ Exception -> 0x006a }
            boolean r7 = r7.booleanValue()     // Catch:{ Exception -> 0x006a }
            r11.m = r7     // Catch:{ Exception -> 0x006a }
        L_0x0086:
            com.mbridge.msdk.click.a r7 = r11.c     // Catch:{ Exception -> 0x006a }
            if (r7 != 0) goto L_0x009a
            com.mbridge.msdk.click.a r7 = new com.mbridge.msdk.click.a     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.foundation.controller.c r10 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x006a }
            android.content.Context r10 = r10.d()     // Catch:{ Exception -> 0x006a }
            r7.<init>(r10, r8)     // Catch:{ Exception -> 0x006a }
            r11.c = r7     // Catch:{ Exception -> 0x006a }
            goto L_0x009d
        L_0x009a:
            r7.a((java.lang.String) r8)     // Catch:{ Exception -> 0x006a }
        L_0x009d:
            boolean r7 = r0.containsKey(r6)     // Catch:{ Exception -> 0x006a }
            if (r7 == 0) goto L_0x00af
            java.lang.Object r6 = r0.get(r6)     // Catch:{ Exception -> 0x006a }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ Exception -> 0x006a }
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x006a }
            r11.h = r6     // Catch:{ Exception -> 0x006a }
        L_0x00af:
            boolean r6 = r0.containsKey(r5)     // Catch:{ Exception -> 0x006a }
            if (r6 == 0) goto L_0x00bd
            java.lang.Object r5 = r0.get(r5)     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x006a }
            r11.e = r5     // Catch:{ Exception -> 0x006a }
        L_0x00bd:
            java.util.Map<java.lang.String, java.lang.Boolean> r5 = t     // Catch:{ Exception -> 0x006a }
            boolean r5 = r5.containsKey(r8)     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x013c
            java.util.Map<java.lang.String, java.lang.Boolean> r5 = t     // Catch:{ Exception -> 0x006a }
            java.lang.Object r5 = r5.get(r8)     // Catch:{ Exception -> 0x006a }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x006a }
            boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x013c
            java.util.Map r5 = f()     // Catch:{ Exception -> 0x006a }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006a }
            r6.<init>()     // Catch:{ Exception -> 0x006a }
            r6.append(r12)     // Catch:{ Exception -> 0x006a }
            r6.append(r9)     // Catch:{ Exception -> 0x006a }
            r6.append(r8)     // Catch:{ Exception -> 0x006a }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x006a }
            java.lang.Object r6 = r5.get(r6)     // Catch:{ Exception -> 0x006a }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.h r7 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.foundation.controller.c r9 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x006a }
            java.lang.String r9 = r9.b()     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.g r7 = r7.d(r9)     // Catch:{ Exception -> 0x006a }
            if (r6 == 0) goto L_0x013c
            int r9 = r6.size()     // Catch:{ Exception -> 0x006a }
            if (r9 <= 0) goto L_0x013c
            java.util.Set r6 = r6.keySet()     // Catch:{ Exception -> 0x006a }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ Exception -> 0x006a }
            java.lang.Object r6 = r6.next()     // Catch:{ Exception -> 0x006a }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ Exception -> 0x006a }
            long r9 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x006a }
            if (r7 != 0) goto L_0x0123
            com.mbridge.msdk.setting.h r7 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.g r7 = r7.a()     // Catch:{ Exception -> 0x006a }
        L_0x0123:
            long r13 = r7.Z()     // Catch:{ Exception -> 0x006a }
            r18 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r18
            long r6 = r6.longValue()     // Catch:{ Exception -> 0x006a }
            long r9 = r9 - r6
            int r6 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x0138
            r5.remove(r8)     // Catch:{ Exception -> 0x006a }
            goto L_0x013c
        L_0x0138:
            r5 = 1
            if (r12 != r5) goto L_0x013c
            return
        L_0x013c:
            java.util.Map<java.lang.String, java.lang.Boolean> r5 = t     // Catch:{ Exception -> 0x006a }
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x006a }
            r5.put(r8, r6)     // Catch:{ Exception -> 0x006a }
            r5 = 1
            r11.p = r5     // Catch:{ Exception -> 0x006a }
            boolean r5 = r0.containsKey(r4)     // Catch:{ Exception -> 0x0166 }
            if (r5 == 0) goto L_0x016d
            java.lang.Object r4 = r0.get(r4)     // Catch:{ Exception -> 0x0166 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ Exception -> 0x0166 }
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x0166 }
            r11.p = r4     // Catch:{ Exception -> 0x0166 }
            r5 = 1
            if (r4 >= r5) goto L_0x015d
            r11.p = r5     // Catch:{ Exception -> 0x0166 }
        L_0x015d:
            int r4 = r11.p     // Catch:{ Exception -> 0x0166 }
            r5 = 10
            if (r4 <= r5) goto L_0x016d
            r11.p = r5     // Catch:{ Exception -> 0x0166 }
            goto L_0x016d
        L_0x0166:
            java.lang.String r4 = r     // Catch:{ Exception -> 0x006a }
            java.lang.String r5 = "ADNUM MUST BE INTEGER"
            com.mbridge.msdk.foundation.tools.o0.b(r4, r5)     // Catch:{ Exception -> 0x006a }
        L_0x016d:
            java.util.Map<java.lang.String, java.lang.Integer> r4 = v     // Catch:{ Exception -> 0x006a }
            int r5 = r11.p     // Catch:{ Exception -> 0x006a }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x006a }
            r4.put(r8, r5)     // Catch:{ Exception -> 0x006a }
            boolean r4 = r0.containsKey(r3)     // Catch:{ Exception -> 0x006a }
            if (r4 == 0) goto L_0x018d
            java.lang.Object r3 = r0.get(r3)     // Catch:{ Exception -> 0x006a }
            if (r3 == 0) goto L_0x018d
            com.mbridge.msdk.out.PreloadListener r3 = (com.mbridge.msdk.out.PreloadListener) r3     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.preload.listenter.a r4 = new com.mbridge.msdk.preload.listenter.a     // Catch:{ Exception -> 0x006a }
            r4.<init>(r3)     // Catch:{ Exception -> 0x006a }
            r14 = r4
            goto L_0x018e
        L_0x018d:
            r14 = 0
        L_0x018e:
            com.mbridge.msdk.foundation.controller.c r3 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x006a }
            java.lang.String r3 = r3.b()     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.foundation.controller.c r4 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x006a }
            java.lang.String r4 = r4.c()     // Catch:{ Exception -> 0x006a }
            boolean r5 = r0.containsKey(r2)     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x01c0
            boolean r5 = r0.containsKey(r1)     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x01c0
            java.lang.String r5 = "key_word"
            boolean r5 = r0.containsKey(r5)     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x01c0
            java.lang.Object r2 = r0.get(r2)     // Catch:{ Exception -> 0x006a }
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x006a }
            java.lang.Object r1 = r0.get(r1)     // Catch:{ Exception -> 0x006a }
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x006a }
        L_0x01c0:
            r11.a((java.lang.String) r3, (java.lang.String) r4, (java.lang.String) r8)     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.h r1 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.l r1 = r1.e(r3, r8)     // Catch:{ Exception -> 0x006a }
            r11.d = r1     // Catch:{ Exception -> 0x006a }
            if (r1 != 0) goto L_0x01d5
            com.mbridge.msdk.setting.l r1 = com.mbridge.msdk.setting.l.i(r8)     // Catch:{ Exception -> 0x006a }
            r11.d = r1     // Catch:{ Exception -> 0x006a }
        L_0x01d5:
            java.lang.String r1 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ Exception -> 0x006a }
            boolean r1 = r0.containsKey(r1)     // Catch:{ Exception -> 0x006a }
            if (r1 == 0) goto L_0x01f7
            java.lang.String r1 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ Exception -> 0x006a }
            java.lang.Object r1 = r0.get(r1)     // Catch:{ Exception -> 0x006a }
            if (r1 == 0) goto L_0x01f7
            java.lang.String r1 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ Exception -> 0x006a }
            java.lang.Object r1 = r0.get(r1)     // Catch:{ Exception -> 0x006a }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x006a }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x006a }
            if (r2 == 0) goto L_0x01f4
            goto L_0x01f7
        L_0x01f4:
            r18 = r1
            goto L_0x01fa
        L_0x01f7:
            java.lang.String r1 = ""
            goto L_0x01f4
        L_0x01fa:
            com.mbridge.msdk.setting.l r1 = r11.d     // Catch:{ Exception -> 0x006a }
            java.util.List r1 = r1.b()     // Catch:{ Exception -> 0x006a }
            r11.j = r1     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.l r1 = r11.d     // Catch:{ Exception -> 0x006a }
            java.util.List r1 = r1.c()     // Catch:{ Exception -> 0x006a }
            r11.k = r1     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.l r1 = r11.d     // Catch:{ Exception -> 0x006a }
            java.util.List r1 = r1.c()     // Catch:{ Exception -> 0x006a }
            r11.l = r1     // Catch:{ Exception -> 0x006a }
            java.util.List<java.lang.Integer> r1 = r11.j     // Catch:{ Exception -> 0x006a }
            if (r1 == 0) goto L_0x03ac
            int r1 = r1.size()     // Catch:{ Exception -> 0x006a }
            if (r1 <= 0) goto L_0x03ac
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch:{ Exception -> 0x006a }
            r1.<init>()     // Catch:{ Exception -> 0x006a }
            r11.f = r1     // Catch:{ Exception -> 0x006a }
            java.util.List<java.lang.Integer> r1 = r11.j     // Catch:{ Exception -> 0x006a }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x006a }
        L_0x0229:
            boolean r2 = r1.hasNext()     // Catch:{ Exception -> 0x006a }
            if (r2 == 0) goto L_0x023b
            java.lang.Object r2 = r1.next()     // Catch:{ Exception -> 0x006a }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ Exception -> 0x006a }
            java.util.Queue<java.lang.Integer> r3 = r11.f     // Catch:{ Exception -> 0x006a }
            r3.add(r2)     // Catch:{ Exception -> 0x006a }
            goto L_0x0229
        L_0x023b:
            java.util.List<java.lang.Integer> r1 = r11.l     // Catch:{ Exception -> 0x006a }
            if (r1 == 0) goto L_0x026f
            int r1 = r1.size()     // Catch:{ Exception -> 0x006a }
            if (r1 <= 0) goto L_0x026f
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch:{ Exception -> 0x006a }
            r1.<init>()     // Catch:{ Exception -> 0x006a }
            r11.g = r1     // Catch:{ Exception -> 0x006a }
            java.util.List<java.lang.Integer> r1 = r11.l     // Catch:{ Exception -> 0x006a }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x006a }
        L_0x0252:
            boolean r2 = r1.hasNext()     // Catch:{ Exception -> 0x006a }
            if (r2 == 0) goto L_0x026f
            java.lang.Object r2 = r1.next()     // Catch:{ Exception -> 0x006a }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ Exception -> 0x006a }
            java.util.Queue<java.lang.Long> r3 = r11.g     // Catch:{ Exception -> 0x006a }
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x006a }
            int r2 = r2 * 1000
            long r4 = (long) r2     // Catch:{ Exception -> 0x006a }
            java.lang.Long r2 = java.lang.Long.valueOf(r4)     // Catch:{ Exception -> 0x006a }
            r3.add(r2)     // Catch:{ Exception -> 0x006a }
            goto L_0x0252
        L_0x026f:
            java.util.List<java.lang.Integer> r1 = r11.j     // Catch:{ Exception -> 0x006a }
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x006a }
            boolean r1 = r1.contains(r3)     // Catch:{ Exception -> 0x006a }
            if (r1 == 0) goto L_0x02c3
            if (r12 != 0) goto L_0x02c3
            java.util.List<java.lang.Integer> r1 = r11.k     // Catch:{ Exception -> 0x02c3 }
            java.util.List<java.lang.Integer> r3 = r11.j     // Catch:{ Exception -> 0x02c3 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x02c3 }
            int r2 = r3.indexOf(r4)     // Catch:{ Exception -> 0x02c3 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x02c3 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x02c3 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x02c3 }
            int r1 = r1 * 1000
            long r3 = (long) r1     // Catch:{ Exception -> 0x02c3 }
            com.mbridge.msdk.setting.l r6 = r11.d     // Catch:{ Exception -> 0x02c3 }
            r9 = 0
            r2 = 1
            r1 = r20
            r5 = r22
            r7 = r8
            r10 = r8
            r8 = r18
            r12 = r10
            r13 = 0
            r10 = r14
            r1.a((int) r2, (long) r3, (int) r5, (com.mbridge.msdk.setting.l) r6, (java.lang.String) r7, (java.lang.String) r8, (boolean) r9, (com.mbridge.msdk.preload.listenter.a) r10)     // Catch:{ Exception -> 0x02c5 }
            r1 = 1
            com.mbridge.msdk.mbnative.cache.b r2 = com.mbridge.msdk.mbnative.cache.c.a(r1)     // Catch:{ Exception -> 0x02c5 }
            if (r2 == 0) goto L_0x02c5
            java.lang.Object r2 = r2.a(r12, (int) r13)     // Catch:{ Exception -> 0x02c5 }
            java.util.List r2 = (java.util.List) r2     // Catch:{ Exception -> 0x02c5 }
            if (r2 == 0) goto L_0x02c5
            int r2 = r2.size()     // Catch:{ Exception -> 0x02c5 }
            if (r2 <= 0) goto L_0x02c5
            r2 = 0
            r11.a((boolean) r1, (com.mbridge.msdk.preload.listenter.a) r14, (java.lang.String) r2)     // Catch:{ Exception -> 0x02c5 }
            goto L_0x02c5
        L_0x02c3:
            r12 = r8
            r13 = 0
        L_0x02c5:
            com.mbridge.msdk.setting.l r3 = r11.d     // Catch:{ Exception -> 0x006a }
            r1 = r20
            r2 = r22
            r4 = r12
            r5 = r18
            r6 = r14
            r1.a((int) r2, (com.mbridge.msdk.setting.l) r3, (java.lang.String) r4, (java.lang.String) r5, (com.mbridge.msdk.preload.listenter.a) r6)     // Catch:{ Exception -> 0x006a }
            com.mbridge.msdk.setting.l r1 = r11.d     // Catch:{ Exception -> 0x006a }
            if (r1 == 0) goto L_0x02de
            int r1 = r1.y()     // Catch:{ Exception -> 0x006a }
            int r2 = r11.p     // Catch:{ Exception -> 0x006a }
            int r1 = r1 * r2
            goto L_0x02df
        L_0x02de:
            r1 = 1
        L_0x02df:
            java.util.Map r2 = d()     // Catch:{ Exception -> 0x006a }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x006a }
            r2.put(r12, r1)     // Catch:{ Exception -> 0x006a }
            int r1 = com.mbridge.msdk.nativex.view.MBMediaView.p0     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x03a4 }
            android.content.Context r1 = r1.d()     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.mbnative.controller.e.a(r1, r12)     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.foundation.tools.m0.a()     // Catch:{ all -> 0x03a4 }
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch:{ all -> 0x03a4 }
            if (r1 != 0) goto L_0x03bd
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x03a4 }
            android.content.Context r1 = r1.d()     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.foundation.db.g r1 = com.mbridge.msdk.foundation.db.g.a((android.content.Context) r1)     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.foundation.db.e r1 = com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) r1)     // Catch:{ all -> 0x03a4 }
            r1.a()     // Catch:{ all -> 0x03a4 }
            boolean r1 = r0.containsKey(r15)     // Catch:{ all -> 0x03a4 }
            if (r1 == 0) goto L_0x0320
            java.lang.Object r0 = r0.get(r15)     // Catch:{ all -> 0x03a4 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x03a4 }
            goto L_0x0321
        L_0x0320:
            r0 = 0
        L_0x0321:
            int r0 = r11.a((java.lang.String) r0)     // Catch:{ all -> 0x03a4 }
            if (r0 > 0) goto L_0x0329
            int r0 = r11.p     // Catch:{ all -> 0x03a4 }
        L_0x0329:
            java.util.List r0 = r11.a((java.lang.String) r12, (int) r0)     // Catch:{ all -> 0x03a4 }
            if (r0 == 0) goto L_0x03bd
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x03a4 }
            r1.<init>()     // Catch:{ all -> 0x03a4 }
            r10 = r13
        L_0x0335:
            int r2 = r0.size()     // Catch:{ all -> 0x03a4 }
            if (r10 >= r2) goto L_0x0351
            java.lang.Object r2 = r0.get(r10)     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ all -> 0x03a4 }
            java.lang.String r3 = r2.getVideoUrlEncode()     // Catch:{ all -> 0x03a4 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x03a4 }
            if (r3 != 0) goto L_0x034e
            r1.add(r2)     // Catch:{ all -> 0x03a4 }
        L_0x034e:
            r2 = 1
            int r10 = r10 + r2
            goto L_0x0335
        L_0x0351:
            int r0 = r1.size()     // Catch:{ all -> 0x03a4 }
            if (r0 <= 0) goto L_0x03bd
            java.lang.Class<com.mbridge.msdk.videocommon.download.b> r0 = com.mbridge.msdk.videocommon.download.b.class
            java.lang.String r2 = "getInstance"
            r3 = 0
            java.lang.reflect.Method r2 = r0.getMethod(r2, r3)     // Catch:{ all -> 0x03a4 }
            java.lang.Object r2 = r2.invoke(r3, r3)     // Catch:{ all -> 0x03a4 }
            java.lang.Class<com.mbridge.msdk.videocommon.listener.a> r3 = com.mbridge.msdk.videocommon.listener.a.class
            java.lang.String r4 = "createUnitCache"
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Class<java.util.concurrent.CopyOnWriteArrayList> r6 = java.util.concurrent.CopyOnWriteArrayList.class
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x03a4 }
            r8 = r17
            java.lang.Class[] r3 = new java.lang.Class[]{r5, r8, r6, r7, r3}     // Catch:{ all -> 0x03a4 }
            java.lang.reflect.Method r3 = r0.getMethod(r4, r3)     // Catch:{ all -> 0x03a4 }
            com.mbridge.msdk.foundation.controller.c r4 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x03a4 }
            android.content.Context r4 = r4.d()     // Catch:{ all -> 0x03a4 }
            java.util.concurrent.CopyOnWriteArrayList r5 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ all -> 0x03a4 }
            r5.<init>(r1)     // Catch:{ all -> 0x03a4 }
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x03a4 }
            r6 = 0
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r12, r5, r1, r6}     // Catch:{ all -> 0x03a4 }
            r3.invoke(r2, r1)     // Catch:{ all -> 0x03a4 }
            java.lang.String r1 = "load"
            java.lang.Class[] r3 = new java.lang.Class[]{r8}     // Catch:{ all -> 0x03a4 }
            java.lang.reflect.Method r0 = r0.getMethod(r1, r3)     // Catch:{ all -> 0x03a4 }
            java.lang.Object[] r1 = new java.lang.Object[]{r12}     // Catch:{ all -> 0x03a4 }
            r0.invoke(r2, r1)     // Catch:{ all -> 0x03a4 }
            goto L_0x03bd
        L_0x03a4:
            java.lang.String r0 = r     // Catch:{ Exception -> 0x006a }
            java.lang.String r1 = "init cam cache failed"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1)     // Catch:{ Exception -> 0x006a }
            goto L_0x03bd
        L_0x03ac:
            if (r14 == 0) goto L_0x03b3
            java.lang.String r0 = "do not have sorceList"
            r14.onPreloadFaild(r0)     // Catch:{ Exception -> 0x006a }
        L_0x03b3:
            return
        L_0x03b4:
            java.lang.String r1 = r
            java.lang.String r0 = com.mbridge.msdk.mbnative.common.a.a(r0)
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x03bd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.Map, int):void");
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
            o0.b(r, com.mbridge.msdk.mbnative.common.a.a(e2));
        }
        return 0;
    }

    public List<Campaign> a(String str, int i2) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2;
        l e2 = h.b().e("", str);
        this.d = e2;
        if (e2 == null) {
            this.d = l.i(str);
        }
        List<Integer> b2 = this.d.b();
        this.j = b2;
        if (b2 == null || b2.size() <= 0 || !this.j.contains(1) || (a2 = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return a2.a(str, i2);
    }

    public void a(int i2, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar) {
        Queue<Integer> queue = this.f;
        if (queue != null && queue.size() > 0) {
            try {
                int intValue = this.f.poll().intValue();
                long j2 = (long) MBridgeConstans.REQUEST_TIME_OUT;
                Queue<Long> queue2 = this.g;
                if (queue2 != null && queue2.size() > 0) {
                    j2 = this.g.poll().longValue();
                }
                String str3 = r;
                o0.c(str3, "preload start queue adsource = " + intValue);
                a(intValue, j2, str, str2, this.i, i2, lVar, aVar);
            } catch (Throwable unused) {
                o0.b(r, "queue poll exception");
            }
        }
    }

    public void a(int i2, long j2, String str, String str2, Map<String, Object> map, int i3, l lVar, com.mbridge.msdk.preload.listenter.a aVar) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> a2;
        int i4 = i2;
        if (i4 == 1 || (a2 = com.mbridge.msdk.mbnative.cache.c.a(i2)) == null) {
            String str3 = str;
        } else {
            List a3 = a2.a(str, this.p);
            if (a3 != null && a3.size() > 0) {
                a(true, aVar, (String) null);
                return;
            }
        }
        com.mbridge.msdk.preload.listenter.a aVar2 = aVar;
        if (i4 == 1) {
            a(i2, j2, i3, lVar, str, str2, true, aVar);
        } else if (i4 != 2) {
            a(i2, j2, i3, lVar, str, str2, aVar, false);
        } else {
            a(2, j2, i3, lVar, str, str2, aVar, false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v56, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v25, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v11, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x029f A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x02ae A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02de A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x02f4 A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02ff  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0317 A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x031a A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0369 A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0439 A[Catch:{ Exception -> 0x00a0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x044d A[Catch:{ Exception -> 0x00a0 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r26, long r27, int r29, com.mbridge.msdk.setting.l r30, java.lang.String r31, java.lang.String r32, com.mbridge.msdk.preload.listenter.a r33, boolean r34) {
        /*
            r25 = this;
            r8 = r25
            r1 = r26
            r9 = r27
            r11 = r29
            r12 = r31
            r7 = r32
            r13 = r33
            r14 = r34
            java.lang.String r2 = "native_video_height"
            java.lang.String r3 = "native_video_width"
            java.lang.String r4 = "1"
            java.lang.String r0 = "app_key"
            java.lang.String r5 = "native_info"
            java.lang.String r6 = "key_word"
            java.lang.String r15 = "nativeinfo"
            com.mbridge.msdk.foundation.controller.c r16 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00a0 }
            android.content.Context r16 = r16.d()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.db.g r16 = com.mbridge.msdk.foundation.db.g.a((android.content.Context) r16)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.db.e r16 = com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) r16)     // Catch:{ Exception -> 0x00a0 }
            r16.a()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.setting.l r9 = r8.d     // Catch:{ Exception -> 0x00a0 }
            int r9 = r9.f()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.setting.l r10 = r8.d     // Catch:{ Exception -> 0x00a0 }
            int r10 = r10.e()     // Catch:{ Exception -> 0x00a0 }
            r30 = r10
            com.mbridge.msdk.mbnative.service.net.a r10 = new com.mbridge.msdk.mbnative.service.net.a     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.controller.c r16 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00a0 }
            r17 = r2
            android.content.Context r2 = r16.d()     // Catch:{ Exception -> 0x00a0 }
            r10.<init>(r2)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.same.net.wrapper.e r2 = new com.mbridge.msdk.foundation.same.net.wrapper.e     // Catch:{ Exception -> 0x00a0 }
            r2.<init>()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.controller.c r16 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r16 = r16.b()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.controller.c r18 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r18 = r18.c()     // Catch:{ Exception -> 0x00a0 }
            r19 = r10
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            r20 = r3
            java.lang.String r3 = "app_id"
            if (r10 == 0) goto L_0x00da
            boolean r10 = r10.containsKey(r3)     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x00da
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            boolean r10 = r10.containsKey(r0)     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x00da
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            boolean r10 = r10.containsKey(r6)     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x00da
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r10 = r10.get(r6)     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x00da
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r10 = r10.get(r3)     // Catch:{ Exception -> 0x00a0 }
            boolean r10 = r10 instanceof java.lang.String     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x00a3
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r10 = r10.get(r3)     // Catch:{ Exception -> 0x00a0 }
            r16 = r10
            java.lang.String r16 = (java.lang.String) r16     // Catch:{ Exception -> 0x00a0 }
            goto L_0x00a3
        L_0x00a0:
            r0 = move-exception
            goto L_0x0481
        L_0x00a3:
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r10 = r10.get(r0)     // Catch:{ Exception -> 0x00a0 }
            boolean r10 = r10 instanceof java.lang.String     // Catch:{ Exception -> 0x00a0 }
            if (r10 == 0) goto L_0x00b7
            java.util.Map<java.lang.String, java.lang.Object> r10 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r0 = r10.get(r0)     // Catch:{ Exception -> 0x00a0 }
            r18 = r0
            java.lang.String r18 = (java.lang.String) r18     // Catch:{ Exception -> 0x00a0 }
        L_0x00b7:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ Exception -> 0x00a0 }
            boolean r0 = r0 instanceof java.lang.String     // Catch:{ Exception -> 0x00a0 }
            if (r0 == 0) goto L_0x00ca
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x00a0 }
            goto L_0x00cb
        L_0x00ca:
            r0 = 0
        L_0x00cb:
            boolean r6 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x00a0 }
            if (r6 != 0) goto L_0x00da
            java.lang.String r6 = "smart"
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.b(r0)     // Catch:{ Exception -> 0x00a0 }
            r2.a(r6, r0)     // Catch:{ Exception -> 0x00a0 }
        L_0x00da:
            r0 = r16
            r6 = r18
            r2.a(r3, r0)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r3 = "unit_id"
            r2.a(r3, r12)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r3 = "req_type"
            r2.a(r3, r4)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r3 = r8.e     // Catch:{ Exception -> 0x00a0 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x00a0 }
            if (r3 != 0) goto L_0x00fa
            java.lang.String r3 = "category"
            java.lang.String r10 = r8.e     // Catch:{ Exception -> 0x00a0 }
            r2.a(r3, r10)     // Catch:{ Exception -> 0x00a0 }
        L_0x00fa:
            boolean r3 = android.text.TextUtils.isEmpty(r32)     // Catch:{ Exception -> 0x00a0 }
            if (r3 != 0) goto L_0x0105
            java.lang.String r3 = com.mbridge.msdk.MBridgeConstans.PLACEMENT_ID     // Catch:{ Exception -> 0x00a0 }
            r2.a(r3, r7)     // Catch:{ Exception -> 0x00a0 }
        L_0x0105:
            java.lang.String r3 = "sign"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r10.<init>()     // Catch:{ Exception -> 0x00a0 }
            r10.append(r0)     // Catch:{ Exception -> 0x00a0 }
            r10.append(r6)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = r10.toString()     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r0)     // Catch:{ Exception -> 0x00a0 }
            r2.a(r3, r0)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = "only_impression"
            r2.a(r0, r4)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.t0.d((java.lang.String) r31)     // Catch:{ Exception -> 0x00a0 }
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x00a0 }
            if (r3 != 0) goto L_0x0131
            java.lang.String r3 = "j"
            r2.a(r3, r0)     // Catch:{ Exception -> 0x00a0 }
        L_0x0131:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = v     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r0 = r0.get(r12)     // Catch:{ Exception -> 0x00a0 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ Exception -> 0x00a0 }
            int r3 = r0.intValue()     // Catch:{ Exception -> 0x00a0 }
            int r0 = y     // Catch:{ Exception -> 0x00a0 }
            if (r9 == r0) goto L_0x0145
            if (r9 == 0) goto L_0x0145
            if (r3 != 0) goto L_0x0149
        L_0x0145:
            r3 = r11
            r10 = r13
            goto L_0x0471
        L_0x0149:
            r10 = 1
            if (r11 != 0) goto L_0x0192
            com.mbridge.msdk.mbnative.cache.b r0 = com.mbridge.msdk.mbnative.cache.c.a(r26)     // Catch:{ Exception -> 0x00a0 }
            if (r14 == 0) goto L_0x017b
            if (r0 == 0) goto L_0x0167
            java.lang.Object r0 = r0.a(r12, (int) r3)     // Catch:{ Exception -> 0x00a0 }
            java.util.List r0 = (java.util.List) r0     // Catch:{ Exception -> 0x00a0 }
            if (r0 == 0) goto L_0x0167
            int r0 = r0.size()     // Catch:{ Exception -> 0x00a0 }
            if (r0 <= 0) goto L_0x0167
            r0 = 0
            r8.a((boolean) r10, (com.mbridge.msdk.preload.listenter.a) r13, (java.lang.String) r0)     // Catch:{ Exception -> 0x00a0 }
            return
        L_0x0167:
            boolean r0 = r8.n     // Catch:{ Exception -> 0x00a0 }
            if (r0 == 0) goto L_0x017a
            java.lang.String r2 = ""
            r1 = r25
            r3 = r29
            r4 = r31
            r5 = r32
            r6 = r33
            r1.a((java.lang.String) r2, (int) r3, (java.lang.String) r4, (java.lang.String) r5, (com.mbridge.msdk.preload.listenter.a) r6)     // Catch:{ Exception -> 0x00a0 }
        L_0x017a:
            return
        L_0x017b:
            if (r1 == r10) goto L_0x0192
            if (r0 == 0) goto L_0x0192
            java.lang.Object r0 = r0.a(r12, (int) r3)     // Catch:{ Exception -> 0x00a0 }
            java.util.List r0 = (java.util.List) r0     // Catch:{ Exception -> 0x00a0 }
            if (r0 == 0) goto L_0x0192
            int r0 = r0.size()     // Catch:{ Exception -> 0x00a0 }
            if (r0 <= 0) goto L_0x0192
            r0 = 0
            r8.a((boolean) r10, (com.mbridge.msdk.preload.listenter.a) r13, (java.lang.String) r0)     // Catch:{ Exception -> 0x00a0 }
            return
        L_0x0192:
            java.lang.String r6 = "ad_num"
            java.lang.String r10 = ""
            if (r3 == 0) goto L_0x01aa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r0.<init>()     // Catch:{ Exception -> 0x00a0 }
            r0.append(r3)     // Catch:{ Exception -> 0x00a0 }
            r0.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r6, r0)     // Catch:{ Exception -> 0x00a0 }
        L_0x01aa:
            int r0 = r8.h     // Catch:{ Exception -> 0x00a0 }
            if (r0 == 0) goto L_0x01c4
            java.lang.String r0 = "frame_num"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r11.<init>()     // Catch:{ Exception -> 0x00a0 }
            int r14 = r8.h     // Catch:{ Exception -> 0x00a0 }
            r11.append(r14)     // Catch:{ Exception -> 0x00a0 }
            r11.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r11 = r11.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r0, r11)     // Catch:{ Exception -> 0x00a0 }
        L_0x01c4:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.i     // Catch:{ Exception -> 0x00a0 }
            boolean r0 = r0.containsKey(r5)     // Catch:{ Exception -> 0x00a0 }
            if (r0 == 0) goto L_0x0269
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ Exception -> 0x00a0 }
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x00a0 }
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x00a0 }
            if (r0 != 0) goto L_0x0272
            java.lang.String r0 = r     // Catch:{ Exception -> 0x00a0 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r14.<init>(r15)     // Catch:{ Exception -> 0x00a0 }
            r14.append(r11)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r14 = r14.toString()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.tools.o0.b(r0, r14)     // Catch:{ Exception -> 0x00a0 }
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0252 }
            r0.<init>(r11)     // Catch:{ JSONException -> 0x0252 }
            int r14 = r0.length()     // Catch:{ JSONException -> 0x0252 }
            r23 = r11
            if (r14 <= 0) goto L_0x0241
            r14 = 0
            r15 = 0
            r22 = 0
        L_0x01fd:
            int r11 = r0.length()     // Catch:{ JSONException -> 0x0238 }
            if (r14 >= r11) goto L_0x023c
            java.lang.Object r11 = r0.opt(r14)     // Catch:{ JSONException -> 0x0238 }
            org.json.JSONObject r11 = (org.json.JSONObject) r11     // Catch:{ JSONException -> 0x0238 }
            r24 = r15
            java.lang.String r15 = "id"
            r13 = 0
            int r15 = r11.optInt(r15, r13)     // Catch:{ JSONException -> 0x0221 }
            r13 = 2
            if (r13 != r15) goto L_0x0225
            int r15 = r11.optInt(r6)     // Catch:{ JSONException -> 0x0221 }
            if (r9 <= 0) goto L_0x0233
            r11.put(r6, r9)     // Catch:{ JSONException -> 0x021f }
            goto L_0x0233
        L_0x021f:
            r0 = move-exception
            goto L_0x0258
        L_0x0221:
            r0 = move-exception
            r15 = r24
            goto L_0x0258
        L_0x0225:
            r13 = 3
            if (r13 != r15) goto L_0x0231
            int r22 = r11.optInt(r6)     // Catch:{ JSONException -> 0x0221 }
            if (r9 <= 0) goto L_0x0231
            r11.put(r6, r9)     // Catch:{ JSONException -> 0x0221 }
        L_0x0231:
            r15 = r24
        L_0x0233:
            int r14 = r14 + 1
            r13 = r33
            goto L_0x01fd
        L_0x0238:
            r0 = move-exception
            r24 = r15
            goto L_0x0258
        L_0x023c:
            r24 = r15
            r9 = r22
            goto L_0x0243
        L_0x0241:
            r9 = 0
            r15 = 0
        L_0x0243:
            int r11 = java.lang.Math.max(r15, r9)     // Catch:{ JSONException -> 0x024e }
            r8.o = r11     // Catch:{ JSONException -> 0x024e }
            java.lang.String r11 = r0.toString()     // Catch:{ JSONException -> 0x024e }
            goto L_0x0265
        L_0x024e:
            r0 = move-exception
            r22 = r9
            goto L_0x0258
        L_0x0252:
            r0 = move-exception
            r23 = r11
            r15 = 0
            r22 = 0
        L_0x0258:
            java.lang.String r9 = r     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r0 = com.mbridge.msdk.mbnative.common.a.a(r0)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.tools.o0.b(r9, r0)     // Catch:{ Exception -> 0x00a0 }
            r9 = r22
            r11 = r23
        L_0x0265:
            r2.a(r5, r11)     // Catch:{ Exception -> 0x00a0 }
            goto L_0x0274
        L_0x0269:
            int r0 = z     // Catch:{ Exception -> 0x00a0 }
            if (r9 == r0) goto L_0x0272
            if (r9 == 0) goto L_0x0272
            r0 = 0
            r15 = 0
            goto L_0x0276
        L_0x0272:
            r9 = 0
            r15 = 0
        L_0x0274:
            r0 = r9
            r9 = r3
        L_0x0276:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r11.<init>()     // Catch:{ Exception -> 0x00a0 }
            r11.append(r9)     // Catch:{ Exception -> 0x00a0 }
            r11.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r9 = r11.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r6, r9)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r6 = "ping_mode"
            r2.a(r6, r4)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.setting.h r4 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.controller.c r6 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r6 = r6.b()     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.setting.g r4 = r4.d(r6)     // Catch:{ Exception -> 0x00a0 }
            if (r4 != 0) goto L_0x02a6
            com.mbridge.msdk.setting.h r4 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x00a0 }
            r4.a()     // Catch:{ Exception -> 0x00a0 }
        L_0x02a6:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.i     // Catch:{ Exception -> 0x00a0 }
            boolean r4 = com.mbridge.msdk.mbnative.controller.NativeController.b((java.util.Map<java.lang.String, java.lang.Object>) r4)     // Catch:{ Exception -> 0x00a0 }
            if (r4 != 0) goto L_0x02c9
            com.mbridge.msdk.foundation.controller.c r4 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00a0 }
            android.content.Context r4 = r4.d()     // Catch:{ Exception -> 0x00a0 }
            org.json.JSONArray r4 = com.mbridge.msdk.foundation.tools.t0.b((android.content.Context) r4, (java.lang.String) r12)     // Catch:{ Exception -> 0x00a0 }
            int r6 = r4.length()     // Catch:{ Exception -> 0x00a0 }
            if (r6 <= 0) goto L_0x02c9
            java.lang.String r6 = com.mbridge.msdk.foundation.same.net.wrapper.e.h     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r4 = com.mbridge.msdk.foundation.tools.t0.a((org.json.JSONArray) r4)     // Catch:{ Exception -> 0x00a0 }
            r2.a(r6, r4)     // Catch:{ Exception -> 0x00a0 }
        L_0x02c9:
            r8.a((com.mbridge.msdk.foundation.same.net.wrapper.e) r2, (int) r1)     // Catch:{ Exception -> 0x00a0 }
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.entity.k> r4 = u     // Catch:{ Exception -> 0x00a0 }
            boolean r4 = r4.containsKey(r12)     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x02f4
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.entity.k> r4 = u     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r4 = r4.get(r12)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.foundation.entity.k r4 = (com.mbridge.msdk.foundation.entity.k) r4     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x02f4
            r6 = 1
            if (r1 == r6) goto L_0x02ef
            r6 = 2
            if (r1 == r6) goto L_0x02ea
            int r4 = r4.a()     // Catch:{ Exception -> 0x00a0 }
        L_0x02e8:
            r14 = r4
            goto L_0x02f5
        L_0x02ea:
            int r4 = r4.b()     // Catch:{ Exception -> 0x00a0 }
            goto L_0x02e8
        L_0x02ef:
            int r4 = r4.a()     // Catch:{ Exception -> 0x00a0 }
            goto L_0x02e8
        L_0x02f4:
            r14 = 0
        L_0x02f5:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.i     // Catch:{ Exception -> 0x00a0 }
            boolean r4 = r4.containsKey(r5)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r5 = "tnum"
            if (r4 == 0) goto L_0x0317
            r4 = 1
            if (r1 != r4) goto L_0x0318
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r4.<init>()     // Catch:{ Exception -> 0x00a0 }
            int r6 = r8.o     // Catch:{ Exception -> 0x00a0 }
            r4.append(r6)     // Catch:{ Exception -> 0x00a0 }
            r4.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r5, r4)     // Catch:{ Exception -> 0x00a0 }
            goto L_0x032e
        L_0x0317:
            r4 = 1
        L_0x0318:
            if (r1 != r4) goto L_0x032e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r4.<init>()     // Catch:{ Exception -> 0x00a0 }
            int r6 = r8.p     // Catch:{ Exception -> 0x00a0 }
            r4.append(r6)     // Catch:{ Exception -> 0x00a0 }
            r4.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r5, r4)     // Catch:{ Exception -> 0x00a0 }
        L_0x032e:
            java.lang.String r4 = "offset"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r5.<init>()     // Catch:{ Exception -> 0x00a0 }
            r5.append(r14)     // Catch:{ Exception -> 0x00a0 }
            r5.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r4, r5)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r4 = "ad_type"
            java.lang.String r5 = "42"
            r2.a(r4, r5)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r4 = "ad_source_id"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r5.<init>()     // Catch:{ Exception -> 0x00a0 }
            r5.append(r1)     // Catch:{ Exception -> 0x00a0 }
            r5.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r4, r5)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r4 = "native"
            java.lang.String r4 = com.mbridge.msdk.foundation.same.buffer.b.a(r12, r4)     // Catch:{ Exception -> 0x00a0 }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x00a0 }
            if (r5 != 0) goto L_0x036e
            java.lang.String r5 = com.mbridge.msdk.foundation.same.net.wrapper.e.g     // Catch:{ Exception -> 0x00a0 }
            r2.a(r5, r4)     // Catch:{ Exception -> 0x00a0 }
        L_0x036e:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.i     // Catch:{ Exception -> 0x00a0 }
            r5 = r20
            boolean r4 = r4.containsKey(r5)     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x03a2
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00a0 }
            boolean r4 = r4 instanceof java.lang.Integer     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x03a2
            java.lang.String r4 = "video_width"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r6.<init>()     // Catch:{ Exception -> 0x00a0 }
            java.util.Map<java.lang.String, java.lang.Object> r9 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r5 = r9.get(r5)     // Catch:{ Exception -> 0x00a0 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ Exception -> 0x00a0 }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x00a0 }
            r6.append(r5)     // Catch:{ Exception -> 0x00a0 }
            r6.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r4, r5)     // Catch:{ Exception -> 0x00a0 }
        L_0x03a2:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.i     // Catch:{ Exception -> 0x00a0 }
            r5 = r17
            boolean r4 = r4.containsKey(r5)     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x03d6
            java.util.Map<java.lang.String, java.lang.Object> r4 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x00a0 }
            boolean r4 = r4 instanceof java.lang.Integer     // Catch:{ Exception -> 0x00a0 }
            if (r4 == 0) goto L_0x03d6
            java.lang.String r4 = "video_height"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a0 }
            r6.<init>()     // Catch:{ Exception -> 0x00a0 }
            java.util.Map<java.lang.String, java.lang.Object> r9 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.lang.Object r5 = r9.get(r5)     // Catch:{ Exception -> 0x00a0 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ Exception -> 0x00a0 }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x00a0 }
            r6.append(r5)     // Catch:{ Exception -> 0x00a0 }
            r6.append(r10)     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x00a0 }
            r2.a(r4, r5)     // Catch:{ Exception -> 0x00a0 }
        L_0x03d6:
            java.lang.String r4 = "video_version"
            java.lang.String r5 = "2.0"
            r2.a(r4, r5)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.mbnative.controller.d$b r9 = new com.mbridge.msdk.mbnative.controller.d$b     // Catch:{ Exception -> 0x00a0 }
            r9.<init>(r1)     // Catch:{ Exception -> 0x00a0 }
            r9.setUnitId(r12)     // Catch:{ Exception -> 0x00a0 }
            r9.setPlacementId(r7)     // Catch:{ Exception -> 0x00a0 }
            r4 = 42
            r9.setAdType(r4)     // Catch:{ Exception -> 0x00a0 }
            r9.d((int) r3)     // Catch:{ Exception -> 0x00a0 }
            r9.c((int) r15)     // Catch:{ Exception -> 0x00a0 }
            r9.e((int) r0)     // Catch:{ Exception -> 0x00a0 }
            r3 = r30
            r9.b((int) r3)     // Catch:{ Exception -> 0x00a0 }
            r10 = r33
            r9.a((com.mbridge.msdk.preload.listenter.a) r10)     // Catch:{ Exception -> 0x00a0 }
            r3 = 1
            r11 = r34
            if (r1 != r3) goto L_0x0407
            if (r11 == 0) goto L_0x040a
        L_0x0407:
            r9.b((boolean) r3)     // Catch:{ Exception -> 0x00a0 }
        L_0x040a:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.i     // Catch:{ Exception -> 0x00a0 }
            java.util.List r0 = com.mbridge.msdk.mbnative.controller.NativeController.a((java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ Exception -> 0x00a0 }
            r9.b((java.util.List<java.lang.String>) r0)     // Catch:{ Exception -> 0x00a0 }
            com.mbridge.msdk.mbnative.controller.d$c r0 = new com.mbridge.msdk.mbnative.controller.d$c     // Catch:{ Exception -> 0x00a0 }
            r3 = 1
            r1 = r0
            r13 = r2
            r2 = r25
            r4 = r9
            r5 = r29
            r6 = r31
            r7 = r32
            r1.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00a0 }
            r9.a((java.lang.Runnable) r0)     // Catch:{ Exception -> 0x00a0 }
            r3 = r29
            r9.a((int) r3)     // Catch:{ Exception -> 0x00a0 }
            r0.a((com.mbridge.msdk.preload.listenter.a) r10)     // Catch:{ Exception -> 0x00a0 }
            r0.a((boolean) r11)     // Catch:{ Exception -> 0x00a0 }
            r0.a((java.lang.String) r12)     // Catch:{ Exception -> 0x00a0 }
            r1 = 30000(0x7530, double:1.4822E-319)
            if (r3 != 0) goto L_0x044d
            java.lang.String r20 = ""
            r4 = r27
            long r21 = com.mbridge.msdk.foundation.same.c.a((long) r4, (long) r1)     // Catch:{ Exception -> 0x00a0 }
            r17 = 1
            r16 = r19
            r18 = r13
            r19 = r9
            r16.choiceV3OrV5BySetting(r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x00a0 }
            goto L_0x046b
        L_0x044d:
            r4 = r27
            r6 = 1
            if (r3 != r6) goto L_0x046b
            com.mbridge.msdk.foundation.same.net.utils.d r3 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r3 = r3.b0     // Catch:{ Exception -> 0x00a0 }
            java.lang.String r21 = "campaign"
            long r22 = com.mbridge.msdk.foundation.same.c.a((long) r4, (long) r1)     // Catch:{ Exception -> 0x00a0 }
            r17 = 1
            r16 = r19
            r18 = r3
            r19 = r13
            r20 = r9
            r16.getLoadOrSetting(r17, r18, r19, r20, r21, r22)     // Catch:{ Exception -> 0x00a0 }
        L_0x046b:
            android.os.Handler r1 = r8.a     // Catch:{ Exception -> 0x00a0 }
            r1.postDelayed(r0, r4)     // Catch:{ Exception -> 0x00a0 }
            goto L_0x0491
        L_0x0471:
            java.lang.String r2 = "The request was refused"
            r1 = r25
            r3 = r29
            r4 = r31
            r5 = r32
            r6 = r33
            r1.a((java.lang.String) r2, (int) r3, (java.lang.String) r4, (java.lang.String) r5, (com.mbridge.msdk.preload.listenter.a) r6)     // Catch:{ Exception -> 0x00a0 }
            return
        L_0x0481:
            java.lang.String r1 = r
            java.lang.String r2 = com.mbridge.msdk.mbnative.common.a.a(r0)
            com.mbridge.msdk.foundation.tools.o0.b(r1, r2)
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x0491:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(int, long, int, com.mbridge.msdk.setting.l, java.lang.String, java.lang.String, com.mbridge.msdk.preload.listenter.a, boolean):void");
    }

    public static void a(int i2, String str) {
        k kVar;
        if (u.containsKey(str)) {
            kVar = u.get(str);
        } else {
            kVar = new k();
        }
        int intValue = v.get(str).intValue();
        int intValue2 = d().containsKey(str) ? d().get(str).intValue() : 1;
        int i3 = 0;
        if (i2 == 1) {
            int a2 = kVar.a() + intValue;
            if (a2 <= intValue2) {
                i3 = a2;
            }
            kVar.a(i3);
        } else if (i2 == 2) {
            int b2 = kVar.b() + intValue;
            if (b2 <= intValue2) {
                i3 = b2;
            }
            kVar.b(i3);
        }
        u.put(str, kVar);
    }

    public void a(String str, int i2, String str2, String str3, com.mbridge.msdk.preload.listenter.a aVar) {
        Log.e(r, str);
        try {
            Queue<Integer> queue = this.f;
            if (queue != null) {
                if (queue.size() > 0) {
                }
                a(false, aVar, str);
            }
            if (this.f != null) {
                a(i2, this.d, str2, str3, aVar);
                return;
            }
            a(false, aVar, str);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.f5724b == null) {
            this.f5724b = new j();
        }
        this.f5724b.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, str3);
    }

    public void a(boolean z2, com.mbridge.msdk.preload.listenter.a aVar, String str) {
        if (z2) {
            if (aVar != null && !aVar.a()) {
                aVar.a(true);
                aVar.onPreloadSucceed();
            }
        } else if (aVar != null && !aVar.a()) {
            aVar.a(true);
            aVar.onPreloadFaild(str);
        }
    }

    public void a(boolean z2, Campaign campaign) {
        if (campaign != null) {
            if (z2 && campaign.getIconDrawable() == null) {
                campaign.loadIconUrlAsyncWithBlock((OnImageLoadListener) null);
            }
            if (z2 && campaign.getBigDrawable() == null) {
                campaign.loadImageUrlAsyncWithBlock((OnImageLoadListener) null);
            }
        }
    }

    public void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:9|10|18) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        com.mbridge.msdk.foundation.tools.o0.b(r, "please import the videocommon aar");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0058 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r10 == 0) goto L_0x006a
            int r1 = r10.size()     // Catch:{ Exception -> 0x0060 }
            if (r1 <= 0) goto L_0x006a
            int r1 = com.mbridge.msdk.nativex.view.MBMediaView.p0     // Catch:{ Exception -> 0x0058 }
            java.lang.Class<com.mbridge.msdk.videocommon.download.b> r1 = com.mbridge.msdk.videocommon.download.b.class
            java.lang.String r2 = "getInstance"
            r3 = 0
            java.lang.reflect.Method r2 = r1.getMethod(r2, r3)     // Catch:{ Exception -> 0x0058 }
            java.lang.Object r2 = r2.invoke(r3, r3)     // Catch:{ Exception -> 0x0058 }
            if (r2 == 0) goto L_0x006a
            java.lang.Class<com.mbridge.msdk.videocommon.listener.a> r4 = com.mbridge.msdk.videocommon.listener.a.class
            java.lang.String r5 = "createUnitCache"
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            java.lang.Class<java.util.concurrent.CopyOnWriteArrayList> r7 = java.util.concurrent.CopyOnWriteArrayList.class
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0058 }
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r0, r7, r8, r4}     // Catch:{ Exception -> 0x0058 }
            java.lang.reflect.Method r4 = r1.getMethod(r5, r4)     // Catch:{ Exception -> 0x0058 }
            com.mbridge.msdk.foundation.controller.c r5 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0058 }
            android.content.Context r5 = r5.d()     // Catch:{ Exception -> 0x0058 }
            java.util.concurrent.CopyOnWriteArrayList r6 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ Exception -> 0x0058 }
            r6.<init>(r10)     // Catch:{ Exception -> 0x0058 }
            r10 = 1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x0058 }
            java.lang.Object[] r10 = new java.lang.Object[]{r5, r11, r6, r10, r3}     // Catch:{ Exception -> 0x0058 }
            r4.invoke(r2, r10)     // Catch:{ Exception -> 0x0058 }
            java.lang.String r10 = "load"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch:{ Exception -> 0x0058 }
            java.lang.reflect.Method r10 = r1.getMethod(r10, r0)     // Catch:{ Exception -> 0x0058 }
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch:{ Exception -> 0x0058 }
            r10.invoke(r2, r11)     // Catch:{ Exception -> 0x0058 }
            goto L_0x006a
        L_0x0058:
            java.lang.String r10 = r     // Catch:{ Exception -> 0x0060 }
            java.lang.String r11 = "please import the videocommon aar"
            com.mbridge.msdk.foundation.tools.o0.b(r10, r11)     // Catch:{ Exception -> 0x0060 }
            goto L_0x006a
        L_0x0060:
            r10 = move-exception
            java.lang.String r11 = r
            java.lang.String r10 = com.mbridge.msdk.mbnative.common.a.a(r10)
            com.mbridge.msdk.foundation.tools.o0.b(r11, r10)
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.List, java.lang.String):void");
    }
}
