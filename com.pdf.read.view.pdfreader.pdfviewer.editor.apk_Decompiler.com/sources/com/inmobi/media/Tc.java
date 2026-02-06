package com.inmobi.media;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.GoogleApiClient;
import com.iab.omid.library.inmobi.Omid;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo0o0.OooO0OO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.jetbrains.annotations.NotNull;

public final class Tc {
    public static final Tc a = new Tc();

    /* renamed from: b  reason: collision with root package name */
    public static boolean f4425b;
    public static final Sc c = new Sc();

    public static final /* synthetic */ void a(Tc tc) {
        tc.getClass();
        b();
    }

    public static final void b(Context context) {
        C8255OooO0o0.OooOOO0(context, "$context");
        try {
            WebView webView = new WebView(context);
            webView.setWebViewClient(new Id());
            webView.clearCache(true);
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:72:0x01b3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d(android.content.Context r10) {
        /*
            java.lang.String r0 = "$context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            com.inmobi.media.Lb r0 = com.inmobi.media.Lb.a
            boolean r1 = r0.b((android.content.Context) r10)
            if (r1 == 0) goto L_0x001b
            java.util.ArrayList r1 = com.inmobi.media.C6001s4.a((android.content.Context) r10)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x001b
            r1 = 0
            r0.a((android.content.Context) r10, (boolean) r1)
        L_0x001b:
            com.inmobi.media.c3 r0 = com.inmobi.media.C5763c3.a
            java.util.LinkedList r0 = new java.util.LinkedList
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = com.inmobi.media.Db.d
            java.lang.Object r1 = r1.getValue()
            r2 = r1
            com.inmobi.media.Y2 r2 = (com.inmobi.media.Y2) r2
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 0
            r9 = 63
            java.util.ArrayList r1 = com.inmobi.media.R1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.<init>(r1)
            com.inmobi.media.C5763c3.f4470b = r0
            java.lang.Object r0 = r0.clone()
            java.lang.String r1 = "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r1)
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            com.inmobi.media.C5763c3.c = r0
            java.util.concurrent.ScheduledExecutorService r0 = com.inmobi.media.C5790e0.a
            java.lang.String r0 = "AdQualityComponent"
            java.lang.String r1 = "starting"
            android.util.Log.i(r0, r1)
            com.inmobi.media.c0 r1 = com.inmobi.media.C5790e0.d
            if (r1 != 0) goto L_0x005c
            com.inmobi.media.c0 r1 = new com.inmobi.media.c0
            com.inmobi.commons.core.configs.AdConfig r2 = com.inmobi.media.C5790e0.e
            r1.<init>(r2)
            com.inmobi.media.C5790e0.d = r1
        L_0x005c:
            com.inmobi.media.c0 r1 = com.inmobi.media.C5790e0.d
            r2 = 0
            java.lang.String r3 = "executor"
            if (r1 == 0) goto L_0x01c5
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f4468b
            boolean r1 = r1.get()
            if (r1 != 0) goto L_0x0077
            com.inmobi.media.c0 r0 = com.inmobi.media.C5790e0.d
            if (r0 == 0) goto L_0x0073
            r0.a()
            goto L_0x007c
        L_0x0073:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            throw r2
        L_0x0077:
            java.lang.String r1 = "already started"
            android.util.Log.i(r0, r1)
        L_0x007c:
            com.inmobi.media.C6030u5.b()
            com.inmobi.media.C6030u5.a()
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.a
            java.util.LinkedHashMap r0 = com.inmobi.media.K2.a
            java.lang.String r0 = "ads"
            java.lang.String r1 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig"
            com.inmobi.commons.core.configs.Config r0 = com.inmobi.media.V4.a(r0, r1, r2)
            com.inmobi.commons.core.configs.AdConfig r0 = (com.inmobi.commons.core.configs.AdConfig) r0
            com.inmobi.media.p0 r1 = r0.getAdReqDeprecateChecker()
            r3 = 1
            if (r1 == 0) goto L_0x009c
            boolean r1 = r1.a(r3)
            goto L_0x009d
        L_0x009c:
            r1 = r3
        L_0x009d:
            com.inmobi.media.N3.e = r1
            com.inmobi.media.N3.e()
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r0 = r0.getRendering()
            boolean r0 = r0.getEnableImmersive()
            if (r0 == 0) goto L_0x0103
            boolean r0 = com.inmobi.media.N3.i
            java.lang.String r1 = "display_info_store"
            if (r0 != 0) goto L_0x00b3
            goto L_0x00d6
        L_0x00b3:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x00ba
            goto L_0x00d6
        L_0x00ba:
            java.util.concurrent.ConcurrentHashMap r4 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r1)
            java.lang.String r4 = "safe_area"
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r0 = r0.getString(r4, r2)
            if (r0 == 0) goto L_0x00d0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00d0 }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x00d0 }
            goto L_0x00d1
        L_0x00d0:
            r4 = r2
        L_0x00d1:
            com.inmobi.media.N3.f = r4
            java.util.Objects.toString(r4)
        L_0x00d6:
            boolean r0 = com.inmobi.media.N3.i
            if (r0 != 0) goto L_0x00db
            goto L_0x0103
        L_0x00db:
            java.lang.Integer r0 = com.inmobi.media.N3.f()
            if (r0 == 0) goto L_0x00e2
            goto L_0x0103
        L_0x00e2:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            if (r0 != 0) goto L_0x00e9
            goto L_0x0103
        L_0x00e9:
            java.util.concurrent.ConcurrentHashMap r4 = com.inmobi.media.C5796e6.f4488b
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r1)
            android.content.SharedPreferences r0 = r0.a
            java.lang.String r1 = "nav_bar_type"
            r4 = -1
            int r0 = r0.getInt(r1, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.inmobi.media.N3.g = r1
            if (r0 != r4) goto L_0x0101
            r1 = r2
        L_0x0101:
            com.inmobi.media.N3.g = r1
        L_0x0103:
            java.lang.String r0 = com.inmobi.media.C5815fa.a
            android.content.Context r0 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x0128 }
            if (r0 != 0) goto L_0x010c
            goto L_0x015f
        L_0x010c:
            com.inmobi.commons.core.configs.SignalsConfig r1 = com.inmobi.media.C5815fa.c     // Catch:{ Exception -> 0x0128 }
            com.inmobi.commons.core.configs.SignalsConfig$Purchases r1 = r1.getPurchases()     // Catch:{ Exception -> 0x0128 }
            boolean r1 = r1.getInapp()     // Catch:{ Exception -> 0x0128 }
            if (r1 != 0) goto L_0x0119
            goto L_0x015f
        L_0x0119:
            android.content.Context r1 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x0128 }
            if (r1 == 0) goto L_0x012a
            java.util.concurrent.ConcurrentHashMap r4 = com.inmobi.media.C5796e6.f4488b     // Catch:{ Exception -> 0x0128 }
            java.lang.String r4 = "purchase_store"
            com.inmobi.media.e6 r1 = com.inmobi.media.C5781d6.a(r1, r4)     // Catch:{ Exception -> 0x0128 }
            goto L_0x012b
        L_0x0128:
            r0 = move-exception
            goto L_0x0152
        L_0x012a:
            r1 = r2
        L_0x012b:
            if (r1 == 0) goto L_0x0135
            java.lang.String r4 = "purchase_pref"
            android.content.SharedPreferences r1 = r1.a     // Catch:{ Exception -> 0x0128 }
            java.lang.String r2 = r1.getString(r4, r2)     // Catch:{ Exception -> 0x0128 }
        L_0x0135:
            if (r2 == 0) goto L_0x0139
            com.inmobi.media.C5815fa.a = r2     // Catch:{ Exception -> 0x0128 }
        L_0x0139:
            boolean r1 = com.inmobi.media.C5815fa.a(r0)     // Catch:{ Exception -> 0x0128 }
            if (r1 != 0) goto L_0x0140
            goto L_0x015f
        L_0x0140:
            com.inmobi.media.C5815fa.d = r3     // Catch:{ Exception -> 0x0128 }
            com.inmobi.media.wa r1 = new com.inmobi.media.wa     // Catch:{ Exception -> 0x0128 }
            r1.<init>()     // Catch:{ Exception -> 0x0128 }
            com.inmobi.media.C5815fa.f4493b = r1     // Catch:{ Exception -> 0x0128 }
            com.inmobi.media.da r2 = new com.inmobi.media.da     // Catch:{ Exception -> 0x0128 }
            r2.<init>()     // Catch:{ Exception -> 0x0128 }
            r1.a((android.content.Context) r0, (com.inmobi.media.C5785da) r2)     // Catch:{ Exception -> 0x0128 }
            goto L_0x015f
        L_0x0152:
            com.inmobi.media.w5 r1 = com.inmobi.media.C6058w5.a
            java.lang.String r1 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r1)
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d
            r1.a((com.inmobi.media.C5777d2) r0)
        L_0x015f:
            b()
            java.lang.Class<oOOO0O0O.o00o0O0.HISPj7KHQ7> r0 = oOOO0O0O.o00o0O0.C2772HISPj7KHQ7.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ NoClassDefFoundError -> 0x01b3 }
            r0.getSimpleName()     // Catch:{ NoClassDefFoundError -> 0x01b3 }
            java.lang.Class<oOOO0O0O.o00o0O0.eyd3OXAZgV> r0 = oOOO0O0O.o00o0O0.C2782eyd3OXAZgV.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ NoClassDefFoundError -> 0x01b3 }
            r0.getSimpleName()     // Catch:{ NoClassDefFoundError -> 0x01b3 }
            java.lang.Class<oOOO0O0O.o00o0O0.OooOO0> r0 = oOOO0O0O.o00o0O0.OooOO0.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ NoClassDefFoundError -> 0x01b3 }
            r0.getSimpleName()     // Catch:{ NoClassDefFoundError -> 0x01b3 }
            oOOO0O0O.o00o0O0.HISPj7KHQ7 r0 = new oOOO0O0O.o00o0O0.HISPj7KHQ7
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.Class<com.inmobi.ads.rendering.InMobiAdActivity> r2 = com.inmobi.ads.rendering.InMobiAdActivity.class
            r1.<init>(r10, r2)
            r0.<init>(r1)
            java.util.Set r0 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooO0O(r0)
            oOOO0O0O.o00o0O0.Wja3o2vx62 r1 = new oOOO0O0O.o00o0O0.Wja3o2vx62
            r1.<init>(r0)
            r1.Wja3o2vx62()
            oOOO0O0O.o00o0O0.eyd3OXAZgV r0 = r1.HISPj7KHQ7()
            android.content.Context r1 = r10.getApplicationContext()
            androidx.window.embedding.Wja3o2vx62 r2 = oOOO0O0O.o00o0O0.SJowARcXwM.HISPj7KHQ7
            java.lang.String r4 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r4)
            r2.getClass()
            oOOO0O0O.o00o0O0.SJowARcXwM r1 = androidx.window.embedding.Wja3o2vx62.HISPj7KHQ7(r1)
            oOOO0O0O.o00o0O0.OooOO0 r2 = new oOOO0O0O.o00o0O0.OooOO0
            r2.<init>(r1)
            r2.HISPj7KHQ7(r0)
        L_0x01b3:
            com.inmobi.media.r1 r0 = com.inmobi.media.C5984r1.a     // Catch:{ Exception -> 0x01bb }
            r0.c()     // Catch:{ Exception -> 0x01bb }
            com.inmobi.media.C5984r1.a()     // Catch:{ Exception -> 0x01bb }
        L_0x01bb:
            com.inmobi.media.Lb r0 = com.inmobi.media.Lb.a
            java.lang.String r1 = "10.8.3"
            r0.a((android.content.Context) r10, (java.lang.String) r1)
            f4425b = r3
            return
        L_0x01c5:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Tc.d(android.content.Context):void");
    }

    public final boolean c() {
        try {
            C8256OooO0oO.Wja3o2vx62(C1653OooO0O0.class).getSimpleName();
            C8256OooO0oO.Wja3o2vx62(Omid.class).getSimpleName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public final void e(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        C5851i1.a.a(context, (C5821g1) c);
    }

    public final void a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            Lb lb = Lb.a;
            if (lb.a(context) != null) {
                if (C8255OooO0o0.OooO0o(lb.a(context), "10.8.3")) {
                    return;
                }
            }
            P6 p6 = (P6) C5914m4.d.getValue();
            OooO0OO oooO0OO = new OooO0OO(context, 6);
            p6.getClass();
            p6.a.post(oooO0OO);
            lb.a(context, C6001s4.b(context));
            Kb kb = Kb.a;
            Context applicationContext = context.getApplicationContext();
            C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
            kb.a(applicationContext);
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void c(@NotNull Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context2, "context");
        if (!f4425b) {
            LinkedHashMap linkedHashMap = K2.a;
            I2.a();
            C5862ic.c();
            Jc.a.a();
            AppSetIdInfo appSetIdInfo = C5791e1.a;
            C8218SJowARcXwM sJowARcXwM = C5930n5.a;
            E3.a.v();
            int i2 = C5770ca.a;
            Context d = Kb.d();
            int i3 = Integer.MIN_VALUE;
            if (i2 != Integer.MIN_VALUE) {
                C5770ca.a = i2;
                if (d != null) {
                    ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d, "user_info_store"), "user_age", i2, false, 4, (Object) null);
                }
            }
            String str10 = C5770ca.c;
            Context d2 = Kb.d();
            if (str10 != null) {
                C5770ca.c = str10;
                if (d2 != null) {
                    ConcurrentHashMap concurrentHashMap2 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d2, "user_info_store"), "user_age_group", str10, false, 4, (Object) null);
                }
            }
            String str11 = C5770ca.d;
            Context d3 = Kb.d();
            C5770ca.d = str11;
            if (!(d3 == null || str11 == null)) {
                ConcurrentHashMap concurrentHashMap3 = C5796e6.f4488b;
                C5796e6.a(C5781d6.a(d3, "user_info_store"), "user_area_code", str11, false, 4, (Object) null);
            }
            String str12 = C5770ca.e;
            Context d4 = Kb.d();
            if (str12 != null) {
                C5770ca.e = str12;
                if (d4 != null) {
                    ConcurrentHashMap concurrentHashMap4 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d4, "user_info_store"), "user_post_code", str12, false, 4, (Object) null);
                }
            }
            String str13 = C5770ca.f;
            Context d5 = Kb.d();
            if (str13 != null) {
                C5770ca.f = str13;
                if (d5 != null) {
                    ConcurrentHashMap concurrentHashMap5 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d5, "user_info_store"), "user_city_code", str13, false, 4, (Object) null);
                }
            }
            String str14 = C5770ca.g;
            Context d6 = Kb.d();
            if (str14 != null) {
                C5770ca.g = str14;
                if (d6 != null) {
                    ConcurrentHashMap concurrentHashMap6 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d6, "user_info_store"), "user_state_code", str14, false, 4, (Object) null);
                }
            }
            String str15 = C5770ca.h;
            Context d7 = Kb.d();
            if (str15 != null) {
                C5770ca.h = str15;
                if (d7 != null) {
                    ConcurrentHashMap concurrentHashMap7 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d7, "user_info_store"), "user_country_code", str15, false, 4, (Object) null);
                }
            }
            int i4 = C5770ca.i;
            Context d8 = Kb.d();
            if (i4 != Integer.MIN_VALUE) {
                C5770ca.i = i4;
                if (d8 != null) {
                    ConcurrentHashMap concurrentHashMap8 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d8, "user_info_store"), "user_yob", i4, false, 4, (Object) null);
                }
            }
            String str16 = C5770ca.j;
            Context d9 = Kb.d();
            if (str16 != null) {
                C5770ca.j = str16;
                if (d9 != null) {
                    ConcurrentHashMap concurrentHashMap9 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d9, "user_info_store"), AuthenticationTokenClaims.JSON_KEY_USER_GENDER, str16, false, 4, (Object) null);
                }
            }
            String str17 = C5770ca.k;
            Context d10 = Kb.d();
            if (str17 != null) {
                C5770ca.k = str17;
                if (d10 != null) {
                    ConcurrentHashMap concurrentHashMap10 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d10, "user_info_store"), "user_education", str17, false, 4, (Object) null);
                }
            }
            String str18 = C5770ca.l;
            Context d11 = Kb.d();
            if (str18 != null) {
                C5770ca.l = str18;
                if (d11 != null) {
                    ConcurrentHashMap concurrentHashMap11 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d11, "user_info_store"), "user_language", str18, false, 4, (Object) null);
                }
            }
            String str19 = C5770ca.m;
            Context d12 = Kb.d();
            if (str19 != null) {
                C5770ca.m = str19;
                if (d12 != null) {
                    ConcurrentHashMap concurrentHashMap12 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d12, "user_info_store"), "user_interest", str19, false, 4, (Object) null);
                }
            }
            Location location = C5770ca.n;
            Context d13 = Kb.d();
            if (location != null) {
                C5770ca.n = location;
                if (d13 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(location.getLatitude());
                    sb.append(',');
                    sb.append(location.getLongitude());
                    sb.append(',');
                    sb.append((int) location.getAccuracy());
                    sb.append(',');
                    sb.append(location.getTime());
                    String sb2 = sb.toString();
                    ConcurrentHashMap concurrentHashMap13 = C5796e6.f4488b;
                    C5796e6.a(C5781d6.a(d13, "user_info_store"), AuthenticationTokenClaims.JSON_KEY_USER_LOCATION, sb2, false, 4, (Object) null);
                }
            }
            if (C5770ca.a == Integer.MIN_VALUE) {
                Context d14 = Kb.d();
                if (d14 == null) {
                    i = Integer.MIN_VALUE;
                } else {
                    ConcurrentHashMap concurrentHashMap14 = C5796e6.f4488b;
                    i = C5781d6.a(d14, "user_info_store").a.getInt("user_age", Integer.MIN_VALUE);
                }
                C5770ca.a = i;
            }
            String str20 = null;
            if (C5770ca.c == null) {
                Context d15 = Kb.d();
                if (d15 == null) {
                    str9 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap15 = C5796e6.f4488b;
                    str9 = C5781d6.a(d15, "user_info_store").a.getString("user_age_group", (String) null);
                }
                C5770ca.c = str9;
            }
            if (C5770ca.d == null) {
                Context d16 = Kb.d();
                if (d16 == null) {
                    str8 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap16 = C5796e6.f4488b;
                    str8 = C5781d6.a(d16, "user_info_store").a.getString("user_area_code", (String) null);
                }
                C5770ca.d = str8;
            }
            if (C5770ca.e == null) {
                Context d17 = Kb.d();
                if (d17 == null) {
                    str7 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap17 = C5796e6.f4488b;
                    str7 = C5781d6.a(d17, "user_info_store").a.getString("user_post_code", (String) null);
                }
                C5770ca.e = str7;
            }
            if (C5770ca.f == null) {
                Context d18 = Kb.d();
                if (d18 == null) {
                    str6 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap18 = C5796e6.f4488b;
                    str6 = C5781d6.a(d18, "user_info_store").a.getString("user_city_code", (String) null);
                }
                C5770ca.f = str6;
            }
            if (C5770ca.g == null) {
                Context d19 = Kb.d();
                if (d19 == null) {
                    str5 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap19 = C5796e6.f4488b;
                    str5 = C5781d6.a(d19, "user_info_store").a.getString("user_state_code", (String) null);
                }
                C5770ca.g = str5;
            }
            if (C5770ca.h == null) {
                Context d20 = Kb.d();
                if (d20 == null) {
                    str4 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap20 = C5796e6.f4488b;
                    str4 = C5781d6.a(d20, "user_info_store").a.getString("user_country_code", (String) null);
                }
                C5770ca.h = str4;
            }
            if (C5770ca.i == Integer.MIN_VALUE) {
                Context d21 = Kb.d();
                if (d21 != null) {
                    ConcurrentHashMap concurrentHashMap21 = C5796e6.f4488b;
                    i3 = C5781d6.a(d21, "user_info_store").a.getInt("user_yob", Integer.MIN_VALUE);
                }
                C5770ca.i = i3;
            }
            if (C5770ca.j == null) {
                Context d22 = Kb.d();
                if (d22 == null) {
                    str3 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap22 = C5796e6.f4488b;
                    str3 = C5781d6.a(d22, "user_info_store").a.getString(AuthenticationTokenClaims.JSON_KEY_USER_GENDER, (String) null);
                }
                C5770ca.j = str3;
            }
            if (C5770ca.k == null) {
                Context d23 = Kb.d();
                if (d23 == null) {
                    str2 = null;
                } else {
                    ConcurrentHashMap concurrentHashMap23 = C5796e6.f4488b;
                    str2 = C5781d6.a(d23, "user_info_store").a.getString("user_education", (String) null);
                }
                C5770ca.k = str2;
            }
            if (C5770ca.l == null) {
                Context d24 = Kb.d();
                if (d24 == null) {
                    str = null;
                } else {
                    ConcurrentHashMap concurrentHashMap24 = C5796e6.f4488b;
                    str = C5781d6.a(d24, "user_info_store").a.getString("user_language", (String) null);
                }
                C5770ca.l = str;
            }
            if (C5770ca.m == null) {
                Context d25 = Kb.d();
                if (d25 != null) {
                    ConcurrentHashMap concurrentHashMap25 = C5796e6.f4488b;
                    str20 = C5781d6.a(d25, "user_info_store").a.getString("user_interest", (String) null);
                }
                C5770ca.m = str20;
            }
            C5770ca.b();
            C5770ca.c();
            Kb.a((Runnable) new OooO0OO(context2, 5));
        }
    }

    public static void b() {
        try {
            Jc.a.a();
            AppSetIdInfo appSetIdInfo = C5791e1.a;
            LinkedHashMap linkedHashMap = K2.a;
            I2.a();
            C6027u2.a.h();
            C5862ic.c();
            Qb.a.a();
            Fd fd = Fd.a;
            C5984r1.a.c();
            Ea.c.set(true);
            Ea.b();
            Kb.f().a(new int[]{2, 1, 100, 151, 150, 152}, (Function1) Ea.g);
            C6058w5.a.a();
            C5862ic.b("SessionStarted", new HashMap(), C5922mc.SDK);
            C5772cc.b();
        } catch (Exception unused) {
            I6.a((byte) 2, "Tc", "SDK encountered unexpected error while starting internal components");
        }
    }

    public static final void a() {
        try {
            if (K2.c.getAndSet(false)) {
                C8255OooO0o0.OooOO0o(K2.f(), "access$getTAG$cp(...)");
                ((E2) K2.f4371b.getValue()).sendEmptyMessage(5);
            }
            C5862ic.d.set(false);
            C5824g4 g4Var = C5862ic.f;
            if (g4Var != null) {
                ScheduledExecutorService scheduledExecutorService = g4Var.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                g4Var.h = null;
                g4Var.e.set(false);
                g4Var.f.set(true);
                g4Var.g.clear();
                g4Var.i = null;
            }
            C5862ic.f = null;
            C5862ic.i = null;
            Kb.f().a((Function1) C5862ic.h);
            synchronized (Qb.a) {
                C6087y6 y6Var = C6087y6.a;
                if (C6087y6.c()) {
                    LocationManager locationManager = C6087y6.f4594b;
                    if (locationManager != null) {
                        locationManager.removeUpdates(y6Var);
                    }
                    GoogleApiClient googleApiClient = C6087y6.d;
                    if (googleApiClient != null) {
                        googleApiClient.disconnect();
                    }
                }
                C6087y6.d = null;
            }
            C5984r1.j.set(true);
            C5984r1.d();
            Ea.c.set(false);
            Kb.f().a((Function1) Ea.g);
            Ea.f4348b = null;
            A3 a3 = C6058w5.c;
            if (a3 != null) {
                for (C6098z3 b2 : a3.c) {
                    b2.b();
                }
            }
            C5826g6 g6Var = C6058w5.d;
            C5824g4 g4Var2 = g6Var.f4499b;
            if (g4Var2 != null) {
                ScheduledExecutorService scheduledExecutorService2 = g4Var2.h;
                if (scheduledExecutorService2 != null) {
                    scheduledExecutorService2.shutdownNow();
                }
                g4Var2.h = null;
                g4Var2.e.set(false);
                g4Var2.f.set(true);
                g4Var2.g.clear();
                g4Var2.i = null;
            }
            g6Var.f4499b = null;
            Kb.f().a((Function1) g6Var.d);
            C5772cc.a();
        } catch (Exception unused) {
            I6.a((byte) 1, "Tc", "SDK encountered unexpected error while stopping internal components");
        } catch (Throwable th) {
            throw th;
        }
    }
}
