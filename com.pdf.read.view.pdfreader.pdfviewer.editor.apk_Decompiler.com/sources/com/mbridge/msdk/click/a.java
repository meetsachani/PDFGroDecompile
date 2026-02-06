package com.mbridge.msdk.click;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.dc;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.h;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class a {
    public static boolean n = false;
    public static Map<String, Long> o = new HashMap();
    public static Set<String> p = new HashSet();
    /* access modifiers changed from: private */
    public String a;

    /* renamed from: b  reason: collision with root package name */
    private long f5430b;
    /* access modifiers changed from: private */
    public g c = null;
    private Context d = null;
    private e e;
    /* access modifiers changed from: private */
    public NativeListener.NativeTrackingListener f = null;
    private final h g;
    private com.mbridge.msdk.setting.g h;
    private final boolean i;
    /* access modifiers changed from: private */
    public boolean j = false;
    private boolean k = true;
    /* access modifiers changed from: private */
    public boolean l;
    private j m;

    public class b implements g {
        public void a(Object obj) {
        }

        public void b(Object obj) {
        }

        public void a(Object obj, String str) {
        }
    }

    public class c implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f5432b;
        final /* synthetic */ CampaignEx c;

        public c(boolean z, boolean z2, CampaignEx campaignEx) {
            this.a = z;
            this.f5432b = z2;
            this.c = campaignEx;
        }

        public void run() {
            if (this.a && !a.n && !a.this.l && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER && !this.f5432b) {
                a.this.c(this.c);
            }
            if (!this.a && a.this.f != null && !a.n && !a.this.l && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                a.this.f.onShowLoading(this.c);
            }
        }
    }

    public class e implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Campaign f5434b;

        public e(boolean z, Campaign campaign) {
            this.a = z;
            this.f5434b = campaign;
        }

        public void run() {
            if (this.a && !a.n && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                a.this.a();
            }
            if (a.this.f != null && !a.n && MBridgeConstans.NATIVE_SHOW_LOADINGPAGER) {
                a.this.f.onDismissLoading(this.f5434b);
            }
        }
    }

    public a(Context context, String str) {
        com.mbridge.msdk.setting.g d2 = com.mbridge.msdk.setting.h.b().d(str);
        this.h = d2;
        if (d2 == null) {
            this.h = com.mbridge.msdk.setting.h.b().a();
        }
        this.i = this.h.J0();
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.a = str;
        if (this.c == null) {
            this.c = g.a(applicationContext);
        }
        this.g = new h(this.d);
    }

    /* access modifiers changed from: private */
    public static String b(int i2) {
        if (i2 == 1) {
            return "2000136";
        }
        if (i2 == 2) {
            return "2000137";
        }
        if (i2 == 3) {
            return "2000139";
        }
        if (i2 != 4) {
            return "";
        }
        return "2000138";
    }

    public void c() {
        try {
            this.f = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void c(CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(this.d, LoadingActivity.class);
            intent.setFlags(268435456);
            intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            this.d.startActivity(intent);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CommonClickControl", "Exception", e2);
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, boolean z, boolean z2) {
        if (context != null) {
            new e(context.getApplicationContext()).a(str, campaignEx, (g) null, str2, z, z2, com.mbridge.msdk.click.retry.a.l);
        }
    }

    public boolean b(CampaignEx campaignEx) {
        Long l2;
        if (campaignEx == null) {
            return true;
        }
        try {
            if (2 != campaignEx.getLinkType()) {
                if (3 != campaignEx.getLinkType()) {
                    return true;
                }
            }
            String id = campaignEx.getId();
            Map<String, Long> map = o;
            if (map == null) {
                return true;
            }
            if (map.containsKey(id) && (l2 = o.get(id)) != null) {
                if (l2.longValue() > System.currentTimeMillis() || p.contains(campaignEx.getId())) {
                    return false;
                }
            }
            o.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + ((long) (campaignEx.getClickTimeOutInterval() * 1000))));
            return true;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return true;
            }
            e2.printStackTrace();
            return true;
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, boolean z, boolean z2, int i2) {
        if (context != null) {
            int i3 = TextUtils.isEmpty(str2) ? -1 : str2.startsWith("tcp") ? 1 : 0;
            a(i2, campaignEx, i3);
            new e(context.getApplicationContext()).a(str, campaignEx, new C0161a(i3, str2, i2, campaignEx), str2, z, z2, i2);
        }
    }

    private static void a(int i2, CampaignEx campaignEx, int i3) {
        if (campaignEx != null) {
            try {
                String b2 = b(i2);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("net_ty", Integer.valueOf(i3));
                eVar.a("result", 3);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(b2, campaignEx, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private int b() {
        try {
            com.mbridge.msdk.setting.g gVar = this.h;
            if (gVar != null) {
                return gVar.V();
            }
            return 1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    /* renamed from: com.mbridge.msdk.click.a$a  reason: collision with other inner class name */
    public class C0161a implements g {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5431b;
        final /* synthetic */ int c;
        final /* synthetic */ CampaignEx d;

        public C0161a(int i, String str, int i2, CampaignEx campaignEx) {
            this.a = i;
            this.f5431b = str;
            this.c = i2;
            this.d = campaignEx;
        }

        public void a(Object obj) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 2);
                eVar.a("net_ty", String.valueOf(this.a));
                if (obj != null && (obj instanceof JumpLoaderResult)) {
                    JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                    String str = jumpLoaderResult.getStatusCode() + "";
                    eVar.a("status_code", str);
                    if (str.startsWith("2")) {
                        eVar.a("result", 1);
                    } else {
                        String exceptionMsg = jumpLoaderResult.getExceptionMsg();
                        if (TextUtils.isEmpty(exceptionMsg)) {
                            exceptionMsg = "UNKNOWN EXCEPTION and Status Code is : ".concat(str);
                        }
                        eVar.a("failingURL", z0.d(this.f5431b));
                        eVar.a("reason", exceptionMsg);
                    }
                }
                String a2 = a.b(this.c);
                if (this.d != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(a2, this.d, eVar);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CommonClickControl", e.getMessage());
                }
            }
        }

        public void b(Object obj) {
        }

        public void a(Object obj, String str) {
            try {
                String a2 = a.b(this.c);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", 2);
                if (obj instanceof JumpLoaderResult) {
                    JumpLoaderResult jumpLoaderResult = (JumpLoaderResult) obj;
                    String exceptionMsg = jumpLoaderResult.getExceptionMsg();
                    if (!TextUtils.isEmpty(exceptionMsg)) {
                        str = exceptionMsg;
                    }
                    eVar.a("reason", str);
                    eVar.a("status_code", Integer.valueOf(jumpLoaderResult.getStatusCode()));
                }
                eVar.a("code", "");
                eVar.a("failingURL", z0.d(this.f5431b));
                eVar.a("net_ty", String.valueOf(this.a));
                if (this.d != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(a2, this.d, eVar);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CommonClickControl", e.getMessage());
                }
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String[] strArr, boolean z, boolean z2) {
        if (context != null && campaignEx != null && !TextUtils.isEmpty(str) && strArr != null) {
            e eVar = new e(context.getApplicationContext());
            for (String a2 : strArr) {
                eVar.a(str, campaignEx, new b(), a2, z, z2, com.mbridge.msdk.click.retry.a.l);
            }
        }
    }

    public class d implements g {
        final /* synthetic */ CampaignEx a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f5433b;
        final /* synthetic */ Boolean c;
        final /* synthetic */ List d;
        final /* synthetic */ boolean e;

        public d(CampaignEx campaignEx, boolean z, Boolean bool, List list, boolean z2) {
            this.a = campaignEx;
            this.f5433b = z;
            this.c = bool;
            this.d = list;
            this.e = z2;
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0072 A[Catch:{ all -> 0x0080 }] */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0086 A[Catch:{ all -> 0x0080 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(java.lang.Object r12) {
            /*
                r11 = this;
                java.util.Set<java.lang.String> r0 = com.mbridge.msdk.click.a.p
                if (r0 == 0) goto L_0x000d
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.a
                java.lang.String r1 = r1.getId()
                r0.remove(r1)
            L_0x000d:
                java.lang.String r0 = "CommonClickControl"
                r1 = 0
                if (r12 == 0) goto L_0x0064
                boolean r2 = r12 instanceof com.mbridge.msdk.click.entity.JumpLoaderResult     // Catch:{ all -> 0x0058 }
                if (r2 == 0) goto L_0x0064
                com.mbridge.msdk.click.entity.JumpLoaderResult r12 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r12     // Catch:{ all -> 0x0058 }
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.a     // Catch:{ all -> 0x004b }
                r1.setJumpResult(r12)     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.click.a r3 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r11.a     // Catch:{ all -> 0x004b }
                boolean r6 = r11.f5433b     // Catch:{ all -> 0x004b }
                boolean r7 = r3.j     // Catch:{ all -> 0x004b }
                java.lang.Boolean r8 = r11.c     // Catch:{ all -> 0x004b }
                java.util.List r9 = r11.d     // Catch:{ all -> 0x004b }
                r5 = r12
                r3.a((com.mbridge.msdk.foundation.entity.CampaignEx) r4, (com.mbridge.msdk.click.entity.JumpLoaderResult) r5, (boolean) r6, (boolean) r7, (java.lang.Boolean) r8, (java.util.List<java.lang.String>) r9)     // Catch:{ all -> 0x004b }
                boolean r1 = r12.isjumpDone()     // Catch:{ all -> 0x004b }
                if (r1 == 0) goto L_0x004d
                com.mbridge.msdk.click.a r1 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.foundation.db.g r1 = r1.c     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.foundation.db.d r1 = com.mbridge.msdk.foundation.db.d.a(r1)     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r11.a     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.click.a r3 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x004b }
                java.lang.String r3 = r3.a     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.click.b.a(r1, r2, r3)     // Catch:{ all -> 0x004b }
                goto L_0x004d
            L_0x004b:
                r1 = move-exception
                goto L_0x005c
            L_0x004d:
                com.mbridge.msdk.click.a r1 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x004b }
                boolean r2 = r11.e     // Catch:{ all -> 0x004b }
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r11.a     // Catch:{ all -> 0x004b }
                r1.a((boolean) r2, (com.mbridge.msdk.out.Campaign) r3)     // Catch:{ all -> 0x004b }
            L_0x0056:
                r1 = r12
                goto L_0x0064
            L_0x0058:
                r12 = move-exception
                r10 = r1
                r1 = r12
                r12 = r10
            L_0x005c:
                java.lang.String r1 = r1.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
                goto L_0x0056
            L_0x0064:
                com.mbridge.msdk.foundation.same.report.metrics.e r12 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ all -> 0x0080 }
                r12.<init>()     // Catch:{ all -> 0x0080 }
                java.lang.String r2 = "result"
                java.lang.String r3 = "1"
                r12.a(r2, r3)     // Catch:{ all -> 0x0080 }
                if (r1 == 0) goto L_0x0082
                java.lang.String r2 = "status_code"
                int r1 = r1.getStatusCode()     // Catch:{ all -> 0x0080 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0080 }
                r12.a(r2, r1)     // Catch:{ all -> 0x0080 }
                goto L_0x0082
            L_0x0080:
                r12 = move-exception
                goto L_0x00ad
            L_0x0082:
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r11.a     // Catch:{ all -> 0x0080 }
                if (r1 == 0) goto L_0x0097
                java.lang.String r1 = r1.getClickURL()     // Catch:{ all -> 0x0080 }
                boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0080 }
                if (r2 != 0) goto L_0x0097
                java.lang.String r2 = "tcp"
                boolean r1 = r1.startsWith(r2)     // Catch:{ all -> 0x0080 }
                goto L_0x0098
            L_0x0097:
                r1 = -1
            L_0x0098:
                java.lang.String r2 = "net_ty"
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0080 }
                r12.a(r2, r1)     // Catch:{ all -> 0x0080 }
                com.mbridge.msdk.foundation.same.report.metrics.d r1 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ all -> 0x0080 }
                java.lang.String r2 = "2000138"
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r11.a     // Catch:{ all -> 0x0080 }
                r1.a((java.lang.String) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r3, (com.mbridge.msdk.foundation.same.report.metrics.e) r12)     // Catch:{ all -> 0x0080 }
                goto L_0x00b8
            L_0x00ad:
                boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r1 == 0) goto L_0x00b8
                java.lang.String r12 = r12.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r12)
            L_0x00b8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.d.a(java.lang.Object):void");
        }

        public void b(Object obj) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0052 A[Catch:{ all -> 0x0063 }] */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x007d A[Catch:{ all -> 0x0063 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(java.lang.Object r6, java.lang.String r7) {
            /*
                r5 = this;
                java.util.Set<java.lang.String> r0 = com.mbridge.msdk.click.a.p
                if (r0 == 0) goto L_0x000d
                com.mbridge.msdk.foundation.entity.CampaignEx r1 = r5.a
                java.lang.String r1 = r1.getId()
                r0.remove(r1)
            L_0x000d:
                java.lang.String r0 = "CommonClickControl"
                r1 = 0
                if (r6 == 0) goto L_0x002a
                boolean r2 = r6 instanceof com.mbridge.msdk.click.entity.JumpLoaderResult     // Catch:{ all -> 0x0028 }
                if (r2 == 0) goto L_0x002a
                r2 = r6
                com.mbridge.msdk.click.entity.JumpLoaderResult r2 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r2     // Catch:{ all -> 0x0028 }
                com.mbridge.msdk.click.a r1 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x0025 }
                com.mbridge.msdk.click.entity.JumpLoaderResult r6 = (com.mbridge.msdk.click.entity.JumpLoaderResult) r6     // Catch:{ all -> 0x0025 }
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r5.a     // Catch:{ all -> 0x0025 }
                r4 = 1
                r1.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r6, (com.mbridge.msdk.foundation.entity.CampaignEx) r3, (boolean) r4)     // Catch:{ all -> 0x0025 }
                r1 = r2
                goto L_0x002a
            L_0x0025:
                r6 = move-exception
                r1 = r2
                goto L_0x0047
            L_0x0028:
                r6 = move-exception
                goto L_0x0047
            L_0x002a:
                com.mbridge.msdk.click.a r6 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x0028 }
                com.mbridge.msdk.out.NativeListener$NativeTrackingListener r6 = r6.f     // Catch:{ all -> 0x0028 }
                if (r6 == 0) goto L_0x003d
                com.mbridge.msdk.click.a r6 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x0028 }
                com.mbridge.msdk.out.NativeListener$NativeTrackingListener r6 = r6.f     // Catch:{ all -> 0x0028 }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.a     // Catch:{ all -> 0x0028 }
                r6.onRedirectionFailed(r2, r7)     // Catch:{ all -> 0x0028 }
            L_0x003d:
                com.mbridge.msdk.click.a r6 = com.mbridge.msdk.click.a.this     // Catch:{ all -> 0x0028 }
                boolean r7 = r5.e     // Catch:{ all -> 0x0028 }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.a     // Catch:{ all -> 0x0028 }
                r6.a((boolean) r7, (com.mbridge.msdk.out.Campaign) r2)     // Catch:{ all -> 0x0028 }
                goto L_0x004e
            L_0x0047:
                java.lang.String r6 = r6.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r6)
            L_0x004e:
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = r5.a     // Catch:{ all -> 0x0063 }
                if (r6 == 0) goto L_0x0065
                java.lang.String r6 = r6.getClickURL()     // Catch:{ all -> 0x0063 }
                boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0063 }
                if (r7 != 0) goto L_0x0065
                java.lang.String r7 = "tcp"
                boolean r6 = r6.startsWith(r7)     // Catch:{ all -> 0x0063 }
                goto L_0x0066
            L_0x0063:
                r6 = move-exception
                goto L_0x0096
            L_0x0065:
                r6 = -1
            L_0x0066:
                com.mbridge.msdk.foundation.same.report.metrics.e r7 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ all -> 0x0063 }
                r7.<init>()     // Catch:{ all -> 0x0063 }
                java.lang.String r2 = "result"
                java.lang.String r3 = "2"
                r7.a(r2, r3)     // Catch:{ all -> 0x0063 }
                java.lang.String r2 = "net_ty"
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0063 }
                r7.a(r2, r6)     // Catch:{ all -> 0x0063 }
                if (r1 == 0) goto L_0x008a
                java.lang.String r6 = "status_code"
                int r1 = r1.getStatusCode()     // Catch:{ all -> 0x0063 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0063 }
                r7.a(r6, r1)     // Catch:{ all -> 0x0063 }
            L_0x008a:
                com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ all -> 0x0063 }
                java.lang.String r1 = "2000138"
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = r5.a     // Catch:{ all -> 0x0063 }
                r6.a((java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.foundation.same.report.metrics.e) r7)     // Catch:{ all -> 0x0063 }
                goto L_0x00a1
            L_0x0096:
                boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r7 == 0) goto L_0x00a1
                java.lang.String r6 = r6.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r0, r6)
            L_0x00a1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.d.a(java.lang.Object, java.lang.String):void");
        }
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.f = nativeTrackingListener;
    }

    public void a(j jVar) {
        this.m = jVar;
    }

    public void a(boolean z) {
        this.k = z;
    }

    public void a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (!(nativeAdListener == null || campaignEx == null)) {
            nativeAdListener.onAdClick(campaignEx);
        }
        a(campaignEx);
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x025a A[Catch:{ Exception -> 0x0128, all -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x02a7 A[Catch:{ Exception -> 0x0128, all -> 0x003d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.mbridge.msdk.foundation.entity.CampaignEx r18) {
        /*
            r17 = this;
            r7 = r17
            r8 = r18
            java.lang.String r9 = "CommonClickControl"
            if (r8 != 0) goto L_0x0009
            return
        L_0x0009:
            boolean r0 = r17.b((com.mbridge.msdk.foundation.entity.CampaignEx) r18)     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x0010
            return
        L_0x0010:
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ all -> 0x003d }
            java.lang.String r1 = "2000149"
            r0.a((java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ all -> 0x003d }
            java.lang.String r0 = r18.getNoticeUrl()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.db.g r1 = r7.c     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.db.d r1 = com.mbridge.msdk.foundation.db.d.a(r1)     // Catch:{ all -> 0x003d }
            r1.a()     // Catch:{ all -> 0x003d }
            java.lang.String r2 = r18.getId()     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.entity.JumpLoaderResult r10 = r1.b(r2, r3)     // Catch:{ all -> 0x003d }
            r2 = 0
            if (r10 == 0) goto L_0x0048
            java.lang.String r3 = r10.getNoticeurl()     // Catch:{ all -> 0x003d }
            if (r3 == 0) goto L_0x0040
            r10.setNoticeurl(r2)     // Catch:{ all -> 0x003d }
            goto L_0x0040
        L_0x003d:
            r0 = move-exception
            goto L_0x0398
        L_0x0040:
            r8.setJumpResult(r10)     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a(r1, r8, r3)     // Catch:{ all -> 0x003d }
        L_0x0048:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x003d }
            r6.<init>()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.scheme.applet.AppletModelManager r1 = com.mbridge.msdk.scheme.applet.AppletModelManager.getInstance()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.scheme.applet.AppletsModel r1 = r1.get(r8)     // Catch:{ all -> 0x003d }
            boolean r3 = com.mbridge.msdk.foundation.tools.t0.b((com.mbridge.msdk.foundation.entity.CampaignEx) r18)     // Catch:{ all -> 0x003d }
            java.lang.String r4 = "&opdptype=0"
            java.lang.String r5 = "&opdptype=1"
            r11 = 3
            r12 = -1
            r13 = 1
            if (r3 == 0) goto L_0x00c3
            com.mbridge.msdk.foundation.tools.MIMManager r3 = com.mbridge.msdk.foundation.tools.MIMManager.b()     // Catch:{ all -> 0x003d }
            r3.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ all -> 0x003d }
            java.lang.String r3 = "deep_link"
            r6.add(r3)     // Catch:{ all -> 0x003d }
            android.content.Context r3 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r14 = r18.getDeepLinkURL()     // Catch:{ all -> 0x003d }
            boolean r3 = com.mbridge.msdk.click.c.d(r3, r14)     // Catch:{ all -> 0x003d }
            if (r3 == 0) goto L_0x00ad
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0085
            java.lang.String r2 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r1.onStartRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x0085:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r1.<init>()     // Catch:{ all -> 0x003d }
            r1.append(r0)     // Catch:{ all -> 0x003d }
            r1.append(r5)     // Catch:{ all -> 0x003d }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x003d }
            android.content.Context r1 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r2 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a((android.content.Context) r1, (java.lang.String) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r0, (int) r12)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a(r18)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x00a9
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onFinishRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x00a9:
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (int) r11, (int) r13, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            return
        L_0x00ad:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r3.<init>()     // Catch:{ all -> 0x003d }
            r3.append(r0)     // Catch:{ all -> 0x003d }
            r3.append(r4)     // Catch:{ all -> 0x003d }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.MIMManager r3 = com.mbridge.msdk.foundation.tools.MIMManager.b()     // Catch:{ all -> 0x003d }
            r3.b((com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ all -> 0x003d }
        L_0x00c3:
            r3 = r0
            int r0 = r18.getLinkType()     // Catch:{ all -> 0x003d }
            r14 = 12
            if (r0 != r14) goto L_0x00ef
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x00d7
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onStartRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x00d7:
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a((android.content.Context) r0, (java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r3, (int) r12)     // Catch:{ all -> 0x003d }
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            r7.a((android.content.Context) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x00ee
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onFinishRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x00ee:
            return
        L_0x00ef:
            if (r1 == 0) goto L_0x01b7
            boolean r0 = r1.isSupportWxScheme()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01b7
            boolean r0 = r1.isRequestSuccess()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0169
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r1.getDeepLink()     // Catch:{ all -> 0x003d }
            boolean r0 = com.mbridge.msdk.click.c.d(r0, r1)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0159
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0114
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onStartRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x0114:
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0134
            android.content.Intent r0 = new android.content.Intent     // Catch:{ all -> 0x003d }
            r0.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r1 = "mb_dp_close_broadcast_receiver"
            r0.setAction(r1)     // Catch:{ all -> 0x003d }
            android.content.Context r1 = r7.d     // Catch:{ Exception -> 0x0128 }
            r1.sendBroadcast(r0)     // Catch:{ Exception -> 0x0128 }
            goto L_0x0134
        L_0x0128:
            r0 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0134
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.o0.b(r9, r0)     // Catch:{ all -> 0x003d }
        L_0x0134:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r0.<init>()     // Catch:{ all -> 0x003d }
            r0.append(r3)     // Catch:{ all -> 0x003d }
            r0.append(r5)     // Catch:{ all -> 0x003d }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x003d }
            android.content.Context r1 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r2 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a((android.content.Context) r1, (java.lang.String) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r0, (int) r12)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a(r18)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0158
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onFinishRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x0158:
            return
        L_0x0159:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r0.<init>()     // Catch:{ all -> 0x003d }
            r0.append(r3)     // Catch:{ all -> 0x003d }
            r0.append(r4)     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r0.toString()     // Catch:{ all -> 0x003d }
            goto L_0x01b7
        L_0x0169:
            boolean r0 = r1.isRequesting()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0184
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x017a
            java.lang.String r2 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onStartRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x017a:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.scheme.applet.AppletSchemeCallBack r0 = r7.a((com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (com.mbridge.msdk.scheme.applet.AppletsModel) r1, (com.mbridge.msdk.click.a) r7)     // Catch:{ all -> 0x003d }
            r1.setAppletSchemeCallBack(r0)     // Catch:{ all -> 0x003d }
            return
        L_0x0184:
            boolean r0 = r1.can(r13)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01b7
            boolean r0 = r1.isRequestTimesMaxPerDay()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01a2
            java.lang.String r0 = r1.getReBuildClickUrl()     // Catch:{ all -> 0x003d }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x01b7
            java.lang.String r0 = r1.getReBuildClickUrl()     // Catch:{ all -> 0x003d }
            r8.setClickURL(r0)     // Catch:{ all -> 0x003d }
            goto L_0x01b7
        L_0x01a2:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01ad
            java.lang.String r2 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onStartRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x01ad:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.scheme.applet.AppletSchemeCallBack r0 = r7.a((com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (com.mbridge.msdk.scheme.applet.AppletsModel) r1, (com.mbridge.msdk.click.a) r7)     // Catch:{ all -> 0x003d }
            r1.requestWxAppletsScheme(r13, r0)     // Catch:{ all -> 0x003d }
            return
        L_0x01b7:
            boolean r0 = com.mbridge.msdk.util.b.b()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01c4
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a((android.content.Context) r0, (java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r3, (int) r12)     // Catch:{ all -> 0x003d }
        L_0x01c4:
            boolean r0 = r18.getUserActivation()     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x0219
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r18.getPackageName()     // Catch:{ all -> 0x003d }
            boolean r0 = com.mbridge.msdk.click.c.a((android.content.Context) r0, (java.lang.String) r1)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0219
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r18.getPackageName()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.c.b(r0, r1)     // Catch:{ all -> 0x003d }
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01ee
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r7.a     // Catch:{ all -> 0x003d }
            int r4 = com.mbridge.msdk.foundation.same.a.N     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a((android.content.Context) r0, (java.lang.String) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r3, (int) r4)     // Catch:{ all -> 0x003d }
        L_0x01ee:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x01f9
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onStartRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x01f9:
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0205
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x003d }
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r13, (java.lang.Boolean) r0, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            goto L_0x0208
        L_0x0205:
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r13, (java.lang.Boolean) r2, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
        L_0x0208:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0218
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onFinishRedirection(r8, r1)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.s0.a((com.mbridge.msdk.out.BaseTrackingListener) r0)     // Catch:{ all -> 0x003d }
        L_0x0218:
            return
        L_0x0219:
            int r0 = r18.getLinkType()     // Catch:{ all -> 0x003d }
            int r4 = r17.b()     // Catch:{ all -> 0x003d }
            boolean r1 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0230
            if (r0 == r11) goto L_0x0230
            android.content.Context r1 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r5 = r7.a     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.click.b.a((android.content.Context) r1, (java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.lang.String) r3, (int) r12)     // Catch:{ all -> 0x003d }
        L_0x0230:
            r1 = 4
            r3 = 9
            r5 = 8
            r12 = 0
            if (r0 == r5) goto L_0x023f
            if (r0 == r3) goto L_0x023f
            if (r0 != r1) goto L_0x023d
            goto L_0x023f
        L_0x023d:
            r14 = r12
            goto L_0x0240
        L_0x023f:
            r14 = r13
        L_0x0240:
            java.lang.String r15 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            boolean r16 = android.text.TextUtils.isEmpty(r15)     // Catch:{ all -> 0x003d }
            if (r16 != 0) goto L_0x02a7
            java.lang.String r11 = "market://"
            boolean r11 = r15.startsWith(r11)     // Catch:{ all -> 0x003d }
            if (r11 != 0) goto L_0x025a
            java.lang.String r11 = "https://play.google.com/"
            boolean r11 = r15.startsWith(r11)     // Catch:{ all -> 0x003d }
            if (r11 == 0) goto L_0x02a7
        L_0x025a:
            java.lang.String r0 = "google_play"
            r6.add(r0)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x026a
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onStartRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x026a:
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r2 = r7.f     // Catch:{ all -> 0x003d }
            boolean r0 = com.mbridge.msdk.foundation.tools.s0.a.a(r0, r1, r2)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x028a
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0286
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onFinishRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x0286:
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (int) r13, (int) r13, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            return
        L_0x028a:
            java.lang.String r3 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r5 = r7.f     // Catch:{ all -> 0x003d }
            r1 = r17
            r2 = r4
            r4 = r18
            r1.a((int) r2, (java.lang.String) r3, (com.mbridge.msdk.foundation.entity.CampaignEx) r4, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r5, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x02a6
            java.lang.String r1 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            r0.onFinishRedirection(r8, r1)     // Catch:{ all -> 0x003d }
        L_0x02a6:
            return
        L_0x02a7:
            r11 = 2
            if (r14 == 0) goto L_0x0333
            java.lang.String r2 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r14 = r7.f     // Catch:{ all -> 0x003d }
            if (r14 == 0) goto L_0x02b5
            r14.onStartRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x02b5:
            boolean r14 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x003d }
            if (r14 == 0) goto L_0x02c6
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x02c2
            r0.onRedirectionFailed(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x02c2:
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r13)     // Catch:{ all -> 0x003d }
            return
        L_0x02c6:
            if (r0 != r5) goto L_0x0300
            com.mbridge.msdk.foundation.entity.AabEntity r0 = r18.getAabEntity()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x02ee
            com.mbridge.msdk.foundation.entity.AabEntity r0 = r18.getAabEntity()     // Catch:{ all -> 0x003d }
            int r0 = r0.getHlp()     // Catch:{ all -> 0x003d }
            if (r0 != r13) goto L_0x02ee
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 != 0) goto L_0x02e3
            com.mbridge.msdk.click.j r0 = r7.m     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x02e3
            r0.onStartRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x02e3:
            r5 = r0
            android.content.Context r1 = r7.d     // Catch:{ all -> 0x003d }
            r3 = r18
            r4 = r17
            com.mbridge.msdk.foundation.tools.s0.a(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x003d }
            goto L_0x02fc
        L_0x02ee:
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r0, (java.lang.String) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r1, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x02fc
            r0.onFinishRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x02fc:
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12)     // Catch:{ all -> 0x003d }
            return
        L_0x0300:
            if (r0 != r3) goto L_0x0314
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r0, (java.lang.String) r2, (com.mbridge.msdk.out.BaseTrackingListener) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12)     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0313
            r0.onFinishRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x0313:
            return
        L_0x0314:
            if (r0 != r1) goto L_0x0327
            if (r4 != r11) goto L_0x0320
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r0, (java.lang.String) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r1, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            goto L_0x0327
        L_0x0320:
            android.content.Context r0 = r7.d     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r0, (java.lang.String) r2, (com.mbridge.msdk.out.BaseTrackingListener) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
        L_0x0327:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x032e
            r0.onFinishRedirection(r8, r2)     // Catch:{ all -> 0x003d }
        L_0x032e:
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x0333:
            if (r0 != r11) goto L_0x0345
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0341
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x003d }
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12, (java.lang.Boolean) r0, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x0341:
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12, (java.lang.Boolean) r2, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x0345:
            r1 = 3
            if (r0 != r1) goto L_0x0360
            java.lang.String r0 = "apk"
            r6.add(r0)     // Catch:{ all -> 0x003d }
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x035c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x003d }
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12, (java.lang.Boolean) r0, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (int) r11, (int) r13, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x035c:
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12, (java.lang.Boolean) r2, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x0360:
            java.lang.String r0 = r18.getClickURL()     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x036b
            r1.onStartRedirection(r8, r0)     // Catch:{ all -> 0x003d }
        L_0x036b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x037c
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0378
            r1.onRedirectionFailed(r8, r0)     // Catch:{ all -> 0x003d }
        L_0x0378:
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r13)     // Catch:{ all -> 0x003d }
            return
        L_0x037c:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ all -> 0x003d }
            if (r1 == 0) goto L_0x0383
            r1.onFinishRedirection(r8, r0)     // Catch:{ all -> 0x003d }
        L_0x0383:
            android.content.Context r1 = r7.d     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r2 = r7.f     // Catch:{ all -> 0x003d }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r1, (java.lang.String) r0, (com.mbridge.msdk.out.BaseTrackingListener) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (java.util.List<java.lang.String>) r6)     // Catch:{ all -> 0x003d }
            boolean r0 = com.mbridge.msdk.util.b.a()     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0394
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r12)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x0394:
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r8, (boolean) r13)     // Catch:{ all -> 0x003d }
            goto L_0x03a3
        L_0x0398:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x03a3
            java.lang.String r1 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r9, r1, r0)
        L_0x03a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx):void");
    }

    private AppletSchemeCallBack a(NativeListener.NativeTrackingListener nativeTrackingListener, CampaignEx campaignEx, AppletsModel appletsModel, a aVar) {
        return new h(nativeTrackingListener, campaignEx, appletsModel, aVar);
    }

    private void a(Context context, CampaignEx campaignEx, List<String> list) {
        if (context == null) {
            j.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, 2, "context is null", this.a);
            return;
        }
        boolean z = false;
        boolean z2 = k0.D() == 1;
        if (k0.D(context) == 1) {
            z = true;
        }
        if (!z2 || !z) {
            j.a(context, campaignEx, 2, "integrated:" + z2 + "-hasWx:" + z, this.a);
            a(campaignEx, list);
            return;
        }
        String ghId = campaignEx.getGhId();
        String ghPath = campaignEx.getGhPath();
        String bindId = campaignEx.getBindId();
        String i2 = com.mbridge.msdk.foundation.controller.c.m().i();
        if (!TextUtils.isEmpty(ghId)) {
            try {
                if (!TextUtils.isEmpty(i2)) {
                    bindId = i2;
                }
                Object d2 = k0.d(bindId);
                Class<?> cls = Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram$Req");
                Object newInstance = cls.newInstance();
                cls.getField("userName").set(newInstance, ghId);
                cls.getField("path").set(newInstance, ghPath);
                cls.getField("miniprogramType").set(newInstance, cls.getField("MINIPTOGRAM_TYPE_RELEASE").get((Object) null));
                Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("sendReq", new Class[]{Class.forName("com.tencent.mm.opensdk.modelbase.BaseReq")}).invoke(d2, new Object[]{newInstance});
                j.a(context, campaignEx, 1, "", this.a);
            } catch (Throwable th) {
                j.a(context, campaignEx, 2, th.getMessage(), this.a);
                a(campaignEx, list);
            }
        } else {
            a(campaignEx, list);
            j.a(context, campaignEx, 2, "ghid is empty", this.a);
        }
    }

    private void a(CampaignEx campaignEx, List<String> list) {
        if (b() == 2) {
            s0.a(this.d, campaignEx.getClickURL(), campaignEx, this.f, list);
        } else {
            s0.a(this.d, campaignEx.getClickURL(), (BaseTrackingListener) this.f, campaignEx, list);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x0102 A[Catch:{ Exception -> 0x0026 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0113 A[Catch:{ Exception -> 0x0026 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0124 A[Catch:{ Exception -> 0x0026 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.mbridge.msdk.foundation.entity.CampaignEx r16, boolean r17, java.lang.Boolean r18, java.util.List<java.lang.String> r19) {
        /*
            r15 = this;
            r8 = r15
            r0 = r16
            r9 = r17
            r10 = r19
            java.lang.String r11 = "market://details?id="
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0026 }
            r8.f5430b = r1     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r8.f     // Catch:{ Exception -> 0x0026 }
            r12 = 1
            if (r1 == 0) goto L_0x0029
            if (r9 != 0) goto L_0x0029
            java.lang.String r2 = r16.getClickURL()     // Catch:{ Exception -> 0x0026 }
            r1.onStartRedirection(r0, r2)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r8.f     // Catch:{ Exception -> 0x0026 }
            boolean r1 = r1.onInterceptDefaultLoadingDialog()     // Catch:{ Exception -> 0x0026 }
            r1 = r1 ^ r12
            r13 = r1
            goto L_0x002a
        L_0x0026:
            r0 = move-exception
            goto L_0x014c
        L_0x0029:
            r13 = r12
        L_0x002a:
            r14 = 0
            r8.l = r14     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.click.entity.JumpLoaderResult r1 = r16.getJumpResult()     // Catch:{ Exception -> 0x0026 }
            r4 = 1
            if (r1 == 0) goto L_0x004b
            if (r9 != 0) goto L_0x0046
            com.mbridge.msdk.click.entity.JumpLoaderResult r3 = r16.getJumpResult()     // Catch:{ Exception -> 0x0026 }
            boolean r5 = r8.j     // Catch:{ Exception -> 0x0026 }
            r1 = r15
            r2 = r16
            r6 = r18
            r7 = r19
            r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.click.entity.JumpLoaderResult) r3, (boolean) r4, (boolean) r5, (java.lang.Boolean) r6, (java.util.List<java.lang.String>) r7)     // Catch:{ Exception -> 0x0026 }
        L_0x0046:
            r8.l = r12     // Catch:{ Exception -> 0x0026 }
            r8.j = r14     // Catch:{ Exception -> 0x0026 }
            r4 = r14
        L_0x004b:
            com.mbridge.msdk.foundation.db.g r1 = r8.c     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.foundation.db.d r1 = com.mbridge.msdk.foundation.db.d.a(r1)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r2 = r16.getId()     // Catch:{ Exception -> 0x0026 }
            java.lang.String r3 = r8.a     // Catch:{ Exception -> 0x0026 }
            boolean r1 = r1.c(r2, r3)     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x0063
            com.mbridge.msdk.click.entity.JumpLoaderResult r1 = r16.getJumpResult()     // Catch:{ Exception -> 0x0026 }
            if (r1 != 0) goto L_0x014f
        L_0x0063:
            com.mbridge.msdk.foundation.db.g r1 = r8.c     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.foundation.db.d r1 = com.mbridge.msdk.foundation.db.d.a(r1)     // Catch:{ Exception -> 0x0026 }
            r1.a()     // Catch:{ Exception -> 0x0026 }
            java.lang.String r2 = r16.getId()     // Catch:{ Exception -> 0x0026 }
            java.lang.String r3 = r8.a     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.click.entity.JumpLoaderResult r3 = r1.b(r2, r3)     // Catch:{ Exception -> 0x0026 }
            if (r3 == 0) goto L_0x0091
            if (r9 != 0) goto L_0x0091
            r0.setJumpResult(r3)     // Catch:{ Exception -> 0x0026 }
            if (r4 == 0) goto L_0x00ed
            boolean r5 = r8.j     // Catch:{ Exception -> 0x0026 }
            r1 = r15
            r2 = r16
            r6 = r18
            r7 = r19
            r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.click.entity.JumpLoaderResult) r3, (boolean) r4, (boolean) r5, (java.lang.Boolean) r6, (java.util.List<java.lang.String>) r7)     // Catch:{ Exception -> 0x0026 }
            r8.l = r12     // Catch:{ Exception -> 0x0026 }
            r8.j = r14     // Catch:{ Exception -> 0x0026 }
        L_0x008f:
            r4 = r14
            goto L_0x00ed
        L_0x0091:
            java.lang.String r1 = r16.getClick_mode()     // Catch:{ Exception -> 0x0026 }
            java.lang.String r2 = "6"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x00e6
            java.lang.String r1 = r16.getPackageName()     // Catch:{ Exception -> 0x0026 }
            boolean r1 = r1.isEmpty()     // Catch:{ Exception -> 0x0026 }
            if (r1 != 0) goto L_0x00e6
            int r1 = r16.getLinkType()     // Catch:{ Exception -> 0x0026 }
            r2 = 2
            if (r1 != r2) goto L_0x00e6
            if (r9 != 0) goto L_0x00e6
            android.content.Context r1 = r8.d     // Catch:{ Exception -> 0x0026 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0026 }
            r2.<init>(r11)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r3 = r16.getPackageName()     // Catch:{ Exception -> 0x0026 }
            r2.append(r3)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r3 = r8.f     // Catch:{ Exception -> 0x0026 }
            boolean r1 = com.mbridge.msdk.foundation.tools.s0.a.a(r1, r2, r3)     // Catch:{ Exception -> 0x0026 }
            if (r10 == 0) goto L_0x00cf
            java.lang.String r2 = "google_play"
            r10.add(r2)     // Catch:{ Exception -> 0x0026 }
        L_0x00cf:
            if (r1 == 0) goto L_0x00d4
            r15.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0, (int) r12, (int) r12, (java.util.List<java.lang.String>) r10)     // Catch:{ Exception -> 0x0026 }
        L_0x00d4:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r8.f     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x00e3
            if (r4 == 0) goto L_0x00e3
            r1.onDismissLoading(r0)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r8.f     // Catch:{ Exception -> 0x0026 }
            r2 = 0
            r1.onFinishRedirection(r0, r2)     // Catch:{ Exception -> 0x0026 }
        L_0x00e3:
            r8.l = r12     // Catch:{ Exception -> 0x0026 }
            r4 = r14
        L_0x00e6:
            if (r9 == 0) goto L_0x00ed
            r8.l = r12     // Catch:{ Exception -> 0x0026 }
            r8.j = r14     // Catch:{ Exception -> 0x0026 }
            goto L_0x008f
        L_0x00ed:
            android.os.Handler r1 = new android.os.Handler     // Catch:{ Exception -> 0x0026 }
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch:{ Exception -> 0x0026 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.click.a$c r2 = new com.mbridge.msdk.click.a$c     // Catch:{ Exception -> 0x0026 }
            r2.<init>(r13, r9, r0)     // Catch:{ Exception -> 0x0026 }
            r1.post(r2)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.click.e r1 = r8.e     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x0105
            r1.a()     // Catch:{ Exception -> 0x0026 }
        L_0x0105:
            java.util.Set<java.lang.String> r1 = p     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x0124
            java.lang.String r2 = r16.getId()     // Catch:{ Exception -> 0x0026 }
            boolean r1 = r1.contains(r2)     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x0124
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r8.f     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x0123
            r1.onDismissLoading(r0)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r8.f     // Catch:{ Exception -> 0x0026 }
            java.lang.String r2 = r16.getClickURL()     // Catch:{ Exception -> 0x0026 }
            r1.onFinishRedirection(r0, r2)     // Catch:{ Exception -> 0x0026 }
        L_0x0123:
            return
        L_0x0124:
            java.util.Set<java.lang.String> r1 = p     // Catch:{ Exception -> 0x0026 }
            if (r1 == 0) goto L_0x012f
            java.lang.String r2 = r16.getId()     // Catch:{ Exception -> 0x0026 }
            r1.add(r2)     // Catch:{ Exception -> 0x0026 }
        L_0x012f:
            com.mbridge.msdk.click.e r9 = new com.mbridge.msdk.click.e     // Catch:{ Exception -> 0x0026 }
            android.content.Context r1 = r8.d     // Catch:{ Exception -> 0x0026 }
            r9.<init>(r1)     // Catch:{ Exception -> 0x0026 }
            r8.e = r9     // Catch:{ Exception -> 0x0026 }
            java.lang.String r11 = r8.a     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.click.a$d r12 = new com.mbridge.msdk.click.a$d     // Catch:{ Exception -> 0x0026 }
            r1 = r12
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r13
            r1.<init>(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x0026 }
            r9.a(r11, r0, r12)     // Catch:{ Exception -> 0x0026 }
            goto L_0x014f
        L_0x014c:
            r0.printStackTrace()
        L_0x014f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx, boolean, java.lang.Boolean, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public void a(boolean z, Campaign campaign) {
        new Handler(Looper.getMainLooper()).post(new e(z, campaign));
    }

    public void a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, int i2, boolean z) {
        if (campaignEx != null && jumpLoaderResult != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis() - this.f5430b;
                com.mbridge.msdk.foundation.entity.e eVar = new com.mbridge.msdk.foundation.entity.e();
                int s = k0.s(this.d);
                eVar.e(s);
                eVar.h(k0.a(this.d, s));
                eVar.i(campaignEx.getRequestId());
                eVar.j(campaignEx.getRequestIdNotice());
                eVar.a(i2);
                eVar.c(currentTimeMillis + "");
                eVar.a(campaignEx.getId());
                eVar.f(jumpLoaderResult.getType());
                if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                    eVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), dc.N));
                }
                eVar.b((this.f5430b / 1000) + "");
                eVar.c(Integer.parseInt(campaignEx.getLandingType()));
                eVar.d(campaignEx.getLinkType());
                eVar.k(this.a);
                eVar.f(jumpLoaderResult.getType());
                if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                    eVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), dc.N));
                }
                if (this.i) {
                    eVar.b(jumpLoaderResult.getStatusCode());
                    if (!TextUtils.isEmpty(jumpLoaderResult.getHeader())) {
                        eVar.f(URLEncoder.encode(jumpLoaderResult.getHeader(), dc.N));
                    }
                    if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                        eVar.d(URLEncoder.encode(jumpLoaderResult.getContent(), C.UTF8_NAME));
                    }
                    if (!TextUtils.isEmpty(jumpLoaderResult.getExceptionMsg())) {
                        eVar.e(URLEncoder.encode(jumpLoaderResult.getExceptionMsg(), dc.N));
                    }
                }
                if (z) {
                    this.g.a("click_jump_error", eVar, this.a);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(eVar);
                ArrayList<JSONObject> a2 = com.mbridge.msdk.foundation.entity.e.a((List<com.mbridge.msdk.foundation.entity.e>) arrayList);
                if (a2 != null && !a2.isEmpty()) {
                    Iterator<JSONObject> it2 = a2.iterator();
                    while (it2.hasNext()) {
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a(it2.next());
                    }
                }
            } catch (Throwable th) {
                o0.b("CommonClickControl", th.getMessage());
            }
        }
    }

    public void a(Campaign campaign, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (campaign != null) {
                CampaignEx campaignEx = campaign instanceof CampaignEx ? (CampaignEx) campaign : null;
                if (!str.startsWith("market://")) {
                    if (!str.startsWith("https://play.google.com/")) {
                        b.a(str, this.d, this.a, campaignEx, this.f);
                        return;
                    }
                }
                if (!s0.a.a(this.d, str, this.f) && campaignEx != null) {
                    if (!TextUtils.isEmpty(campaignEx.getPackageName())) {
                        Context context = this.d;
                        s0.a.a(context, "market://details?id=" + campaignEx.getPackageName(), this.f);
                    } else if (b() == 2) {
                        s0.a(this.d, campaignEx.getClickURL(), campaignEx, this.f, (List<String>) new ArrayList());
                    } else {
                        s0.a(this.d, campaignEx.getClickURL(), (BaseTrackingListener) this.f, campaignEx, (List<String>) new ArrayList());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public void a(JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean z) {
        a(jumpLoaderResult, campaignEx, 1, z);
    }

    private void a(int i2, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener, List<String> list) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (i2 == 2) {
                s0.a(this.d, str, campaignEx, nativeTrackingListener, list);
            } else {
                s0.a(this.d, str, (BaseTrackingListener) nativeTrackingListener, campaignEx, list);
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CommonClickControl", th.getMessage(), th);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x009f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean a(com.mbridge.msdk.foundation.entity.CampaignEx r10, com.mbridge.msdk.click.entity.JumpLoaderResult r11, boolean r12, int r13, java.util.List<java.lang.String> r14) {
        /*
            r9 = this;
            java.lang.String r0 = "market://details?id="
            r1 = 1
            r2 = 0
            if (r12 == 0) goto L_0x0079
            java.lang.String r3 = r10.getLandingType()     // Catch:{ all -> 0x001c }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ all -> 0x001c }
            if (r3 != r1) goto L_0x0020
            android.content.Context r13 = r9.d     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r11.getUrl()     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r3 = r9.f     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r13, (java.lang.String) r0, (com.mbridge.msdk.out.BaseTrackingListener) r3, (com.mbridge.msdk.foundation.entity.CampaignEx) r10, (java.util.List<java.lang.String>) r14)     // Catch:{ all -> 0x001c }
            goto L_0x002e
        L_0x001c:
            r10 = move-exception
            r1 = r2
            goto L_0x009b
        L_0x0020:
            r4 = 2
            if (r3 != r4) goto L_0x0030
            android.content.Context r13 = r9.d     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r11.getUrl()     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r3 = r9.f     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r13, (java.lang.String) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r10, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r3, (java.util.List<java.lang.String>) r14)     // Catch:{ all -> 0x001c }
        L_0x002e:
            r2 = r1
            goto L_0x0079
        L_0x0030:
            java.lang.String r3 = r10.getPackageName()     // Catch:{ all -> 0x001c }
            if (r3 == 0) goto L_0x006c
            android.content.Context r3 = r9.d     // Catch:{ all -> 0x001c }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x001c }
            r4.<init>(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r10.getPackageName()     // Catch:{ all -> 0x001c }
            r4.append(r0)     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r4 = r9.f     // Catch:{ all -> 0x001c }
            boolean r0 = com.mbridge.msdk.foundation.tools.s0.a.a(r3, r0, r4)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x005e
            if (r14 == 0) goto L_0x005a
            java.lang.String r13 = "google_play"
            r14.add(r13)     // Catch:{ all -> 0x0058 }
            goto L_0x005a
        L_0x0058:
            r10 = move-exception
            goto L_0x009b
        L_0x005a:
            r9.a((com.mbridge.msdk.foundation.entity.CampaignEx) r10, (int) r1, (int) r1, (java.util.List<java.lang.String>) r14)     // Catch:{ all -> 0x0058 }
            goto L_0x002e
        L_0x005e:
            java.lang.String r5 = r11.getUrl()     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r7 = r9.f     // Catch:{ all -> 0x001c }
            r3 = r9
            r4 = r13
            r6 = r10
            r8 = r14
            r3.a((int) r4, (java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r6, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r7, (java.util.List<java.lang.String>) r8)     // Catch:{ all -> 0x001c }
            goto L_0x0079
        L_0x006c:
            java.lang.String r5 = r11.getUrl()     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r7 = r9.f     // Catch:{ all -> 0x001c }
            r3 = r9
            r4 = r13
            r6 = r10
            r8 = r14
            r3.a((int) r4, (java.lang.String) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r6, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r7, (java.util.List<java.lang.String>) r8)     // Catch:{ all -> 0x001c }
        L_0x0079:
            if (r2 == 0) goto L_0x008a
            r9.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r11, (com.mbridge.msdk.foundation.entity.CampaignEx) r10, (boolean) r1)     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r12 = r9.f     // Catch:{ all -> 0x001c }
            if (r12 == 0) goto L_0x00a9
            java.lang.String r11 = r11.getUrl()     // Catch:{ all -> 0x001c }
            r12.onFinishRedirection(r10, r11)     // Catch:{ all -> 0x001c }
            goto L_0x00a9
        L_0x008a:
            r9.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r11, (com.mbridge.msdk.foundation.entity.CampaignEx) r10, (boolean) r1)     // Catch:{ all -> 0x001c }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r13 = r9.f     // Catch:{ all -> 0x001c }
            if (r13 == 0) goto L_0x00a9
            if (r12 == 0) goto L_0x00a9
            java.lang.String r11 = r11.getUrl()     // Catch:{ all -> 0x001c }
            r13.onRedirectionFailed(r10, r11)     // Catch:{ all -> 0x001c }
            goto L_0x00a9
        L_0x009b:
            boolean r11 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r11 == 0) goto L_0x00a8
            java.lang.String r11 = r10.getMessage()
            java.lang.String r12 = "CommonClickControl"
            com.mbridge.msdk.foundation.tools.o0.b(r12, r11, r10)
        L_0x00a8:
            r2 = r1
        L_0x00a9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.click.entity.JumpLoaderResult, boolean, int, java.util.List):boolean");
    }

    private boolean a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, boolean z, List<String> list) {
        boolean z2 = false;
        if (z) {
            try {
                if (com.mbridge.msdk.util.b.a()) {
                    b.a(this.d, this.a, campaignEx, campaignEx.getNoticeUrl(), com.mbridge.msdk.foundation.same.a.M);
                }
                s0.a(this.d, campaignEx.getClickURL(), (BaseTrackingListener) this.f, campaignEx, list);
                z2 = true;
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("CommonClickControl", th.getMessage(), th);
                }
            }
        }
        a(jumpLoaderResult, campaignEx, true);
        if (z2) {
            NativeListener.NativeTrackingListener nativeTrackingListener = this.f;
            if (nativeTrackingListener != null) {
                nativeTrackingListener.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            if (com.mbridge.msdk.util.b.a()) {
                a(jumpLoaderResult, campaignEx, true);
            }
            NativeListener.NativeTrackingListener nativeTrackingListener2 = this.f;
            if (nativeTrackingListener2 != null) {
                nativeTrackingListener2.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f0, code lost:
        if (com.mbridge.msdk.foundation.tools.s0.a.a(r7.d, "market://details?id=" + r17.getPackageName(), r7.f) == false) goto L_0x00f2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.mbridge.msdk.foundation.entity.CampaignEx r17, com.mbridge.msdk.click.entity.JumpLoaderResult r18, boolean r19, boolean r20, java.lang.Boolean r21, java.util.List<java.lang.String> r22) {
        /*
            r16 = this;
            r7 = r16
            r0 = r17
            r15 = r18
            r14 = r19
            r6 = r22
            java.lang.String r1 = "market://details?id="
            boolean r2 = r7.k     // Catch:{ Exception -> 0x003f }
            if (r2 != 0) goto L_0x0011
            return
        L_0x0011:
            com.mbridge.msdk.click.b.a()     // Catch:{ Exception -> 0x003f }
            r13 = 1
            if (r0 == 0) goto L_0x0019
            if (r15 != 0) goto L_0x001d
        L_0x0019:
            r2 = r13
            r4 = r14
            goto L_0x019d
        L_0x001d:
            int r2 = r16.b()     // Catch:{ Exception -> 0x003f }
            int r3 = r18.getCode()     // Catch:{ Exception -> 0x003f }
            if (r21 == 0) goto L_0x0042
            boolean r4 = r21.booleanValue()     // Catch:{ Exception -> 0x003f }
            if (r4 != 0) goto L_0x0042
            android.content.Context r9 = r7.d     // Catch:{ Exception -> 0x003f }
            java.lang.String r10 = r7.a     // Catch:{ Exception -> 0x003f }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r13 = r7.f     // Catch:{ Exception -> 0x003f }
            r8 = r18
            r11 = r17
            r14 = r22
            com.mbridge.msdk.click.b.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r8, (android.content.Context) r9, (java.lang.String) r10, (com.mbridge.msdk.foundation.entity.CampaignEx) r11, (java.lang.Boolean) r12, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r13, (java.util.List<java.lang.String>) r14)     // Catch:{ Exception -> 0x003f }
            return
        L_0x003f:
            r0 = move-exception
            goto L_0x01ab
        L_0x0042:
            java.lang.String r4 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x003f }
            r5 = 2
            r8 = 3
            if (r4 == 0) goto L_0x0088
            if (r14 == 0) goto L_0x0088
            int r1 = r17.getLinkType()     // Catch:{ Exception -> 0x003f }
            if (r1 != r5) goto L_0x0068
            int r5 = r16.b()     // Catch:{ Exception -> 0x003f }
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r22
            r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.click.entity.JumpLoaderResult) r3, (boolean) r4, (int) r5, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            return
        L_0x0068:
            if (r1 != r8) goto L_0x006e
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0, (com.mbridge.msdk.click.entity.JumpLoaderResult) r15, (boolean) r14, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            return
        L_0x006e:
            android.content.Context r1 = r7.d     // Catch:{ Exception -> 0x003f }
            java.lang.String r2 = r17.getClickURL()     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r3 = r7.f     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r1, (java.lang.String) r2, (com.mbridge.msdk.out.BaseTrackingListener) r3, (com.mbridge.msdk.foundation.entity.CampaignEx) r0, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r15, (com.mbridge.msdk.foundation.entity.CampaignEx) r0, (boolean) r13)     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x0087
            java.lang.String r2 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            r1.onFinishRedirection(r0, r2)     // Catch:{ Exception -> 0x003f }
        L_0x0087:
            return
        L_0x0088:
            if (r3 != r13) goto L_0x0112
            java.lang.String r3 = r17.getPackageName()     // Catch:{ Exception -> 0x003f }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x003f }
            if (r3 != 0) goto L_0x00cc
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x003f }
            if (r3 != 0) goto L_0x00cc
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = r17.getPackageName()     // Catch:{ Exception -> 0x003f }
            boolean r3 = r3.contains(r4)     // Catch:{ Exception -> 0x003f }
            if (r3 == 0) goto L_0x00cc
            if (r14 == 0) goto L_0x00cc
            android.content.Context r1 = r7.d     // Catch:{ Exception -> 0x003f }
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r4 = r7.f     // Catch:{ Exception -> 0x003f }
            boolean r1 = com.mbridge.msdk.foundation.tools.s0.a.a(r1, r3, r4)     // Catch:{ Exception -> 0x003f }
            if (r1 != 0) goto L_0x0101
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r5 = r7.f     // Catch:{ Exception -> 0x003f }
            r1 = r16
            r4 = r17
            r6 = r22
            r1.a((int) r2, (java.lang.String) r3, (com.mbridge.msdk.foundation.entity.CampaignEx) r4, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r5, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            goto L_0x0101
        L_0x00cc:
            if (r14 == 0) goto L_0x0101
            java.lang.String r3 = r17.getPackageName()     // Catch:{ Exception -> 0x003f }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x003f }
            if (r3 != 0) goto L_0x00f2
            android.content.Context r3 = r7.d     // Catch:{ Exception -> 0x003f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003f }
            r4.<init>(r1)     // Catch:{ Exception -> 0x003f }
            java.lang.String r1 = r17.getPackageName()     // Catch:{ Exception -> 0x003f }
            r4.append(r1)     // Catch:{ Exception -> 0x003f }
            java.lang.String r1 = r4.toString()     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r4 = r7.f     // Catch:{ Exception -> 0x003f }
            boolean r1 = com.mbridge.msdk.foundation.tools.s0.a.a(r3, r1, r4)     // Catch:{ Exception -> 0x003f }
            if (r1 != 0) goto L_0x0101
        L_0x00f2:
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r5 = r7.f     // Catch:{ Exception -> 0x003f }
            r1 = r16
            r4 = r17
            r6 = r22
            r1.a((int) r2, (java.lang.String) r3, (com.mbridge.msdk.foundation.entity.CampaignEx) r4, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r5, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
        L_0x0101:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x010e
            if (r14 == 0) goto L_0x010e
            java.lang.String r2 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            r1.onFinishRedirection(r0, r2)     // Catch:{ Exception -> 0x003f }
        L_0x010e:
            r2 = r13
            r4 = r14
            goto L_0x0177
        L_0x0112:
            if (r3 != r8) goto L_0x013b
            if (r14 == 0) goto L_0x012b
            android.content.Context r8 = r7.d     // Catch:{ Exception -> 0x003f }
            java.lang.String r10 = r7.a     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ Exception -> 0x003f }
            r9 = r17
            r11 = r18
            r12 = r21
            r2 = r13
            r13 = r1
            r4 = r14
            r14 = r22
            com.mbridge.msdk.click.b.a((android.content.Context) r8, (com.mbridge.msdk.foundation.entity.CampaignEx) r9, (java.lang.String) r10, (com.mbridge.msdk.click.entity.JumpLoaderResult) r11, (java.lang.Boolean) r12, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r13, (java.util.List<java.lang.String>) r14)     // Catch:{ Exception -> 0x003f }
            goto L_0x012d
        L_0x012b:
            r2 = r13
            r4 = r14
        L_0x012d:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x0177
            if (r4 == 0) goto L_0x0177
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            r1.onFinishRedirection(r0, r3)     // Catch:{ Exception -> 0x003f }
            goto L_0x0177
        L_0x013b:
            r2 = r13
            r4 = r14
            if (r4 == 0) goto L_0x0177
            int r1 = r17.getLinkType()     // Catch:{ Exception -> 0x003f }
            if (r8 != r1) goto L_0x0149
            r7.a((com.mbridge.msdk.foundation.entity.CampaignEx) r0, (com.mbridge.msdk.click.entity.JumpLoaderResult) r15, (boolean) r4, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            return
        L_0x0149:
            int r1 = r17.getLinkType()     // Catch:{ Exception -> 0x003f }
            if (r5 != r1) goto L_0x0161
            int r5 = r16.b()     // Catch:{ Exception -> 0x003f }
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r22
            r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.click.entity.JumpLoaderResult) r3, (boolean) r4, (int) r5, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            return
        L_0x0161:
            android.content.Context r1 = r7.d     // Catch:{ Exception -> 0x003f }
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r5 = r7.f     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.foundation.tools.s0.a((android.content.Context) r1, (java.lang.String) r3, (com.mbridge.msdk.out.BaseTrackingListener) r5, (com.mbridge.msdk.foundation.entity.CampaignEx) r0, (java.util.List<java.lang.String>) r6)     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x0177
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            r1.onFinishRedirection(r0, r3)     // Catch:{ Exception -> 0x003f }
        L_0x0177:
            int r1 = r17.getLinkType()     // Catch:{ Exception -> 0x003f }
            java.lang.String r3 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            boolean r1 = r7.a((int) r1, (java.lang.String) r3)     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x018a
            r1 = 0
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r15, (com.mbridge.msdk.foundation.entity.CampaignEx) r0, (boolean) r1)     // Catch:{ Exception -> 0x003f }
            goto L_0x018d
        L_0x018a:
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r15, (com.mbridge.msdk.foundation.entity.CampaignEx) r0, (boolean) r2)     // Catch:{ Exception -> 0x003f }
        L_0x018d:
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r1 = r7.f     // Catch:{ Exception -> 0x003f }
            if (r1 == 0) goto L_0x01ae
            if (r4 != 0) goto L_0x01ae
            if (r20 == 0) goto L_0x01ae
            java.lang.String r2 = r18.getUrl()     // Catch:{ Exception -> 0x003f }
            r1.onFinishRedirection(r0, r2)     // Catch:{ Exception -> 0x003f }
            goto L_0x01ae
        L_0x019d:
            if (r4 == 0) goto L_0x01aa
            r7.a((com.mbridge.msdk.click.entity.JumpLoaderResult) r15, (com.mbridge.msdk.foundation.entity.CampaignEx) r0, (boolean) r2)     // Catch:{ Exception -> 0x003f }
            com.mbridge.msdk.out.NativeListener$NativeTrackingListener r0 = r7.f     // Catch:{ Exception -> 0x003f }
            if (r0 == 0) goto L_0x01aa
            r1 = 0
            r0.onRedirectionFailed(r1, r1)     // Catch:{ Exception -> 0x003f }
        L_0x01aa:
            return
        L_0x01ab:
            r0.printStackTrace()
        L_0x01ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.click.entity.JumpLoaderResult, boolean, boolean, java.lang.Boolean, java.util.List):void");
    }

    private boolean a(int i2, String str) {
        if (i2 == 2) {
            try {
                if (s0.a.b(str)) {
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return false;
        } else if (!TextUtils.isEmpty(str)) {
            return true;
        } else {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void a() {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            this.d.sendBroadcast(intent);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CommonClickControl", "Exception", e2);
            }
        }
    }

    private void a(CampaignEx campaignEx, int i2, int i3, List<String> list) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", Integer.valueOf(i2));
            eVar.a("result", Integer.valueOf(i3));
            if (list != null) {
                eVar.a("click_path", list.toString());
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000150", campaignEx, eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("CommonClickControl", e2.getMessage());
            }
        }
    }
}
