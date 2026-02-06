package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public final class MIMManager {
    private static volatile String i;
    /* access modifiers changed from: private */
    public final AtomicBoolean a;

    /* renamed from: b  reason: collision with root package name */
    private int f5616b;
    /* access modifiers changed from: private */
    public CopyOnWriteArrayList<CampaignEx> c;
    private Context d;
    /* access modifiers changed from: private */
    public volatile Boolean e;
    private CampaignEx f;
    /* access modifiers changed from: private */
    public volatile g g;
    private volatile MiOverseaMiniCardBroadcasterReceiver h;

    public static class MiOverseaMiniCardBroadcasterReceiver extends BroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
            if (i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN=").equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra("packageName");
                int intExtra = intent.getIntExtra(IronSourceConstants.EVENTS_ERROR_CODE, 0);
                int intExtra2 = intExtra < 0 ? intent.getIntExtra("reason", 0) : -1;
                o0.b("MIMManager", stringExtra + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + intExtra + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + intExtra2);
                if (intExtra == 1 || intExtra == 2 || intExtra == 3 || intExtra == 4 || intExtra == 7) {
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("key", URLEncoder.encode("m_mini_card", dc.N));
                        CampaignEx a = MIMManager.b().a(stringExtra);
                        if (a != null) {
                            eVar.a("rid", a.getRequestId());
                            eVar.a("rid_n", a.getRequestIdNotice());
                            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, a.getCampaignUnitId());
                            eVar.a("u_stid", com.mbridge.msdk.foundation.controller.a.r.get(a.getCampaignUnitId()));
                            cVar.a(a);
                        }
                        eVar.a(NotificationCompat.CATEGORY_EVENT, String.valueOf(intExtra));
                        eVar.a("pkg_name", stringExtra);
                        if (intExtra2 != -1) {
                            eVar.a("reasonCode", String.valueOf(intExtra2));
                        }
                        cVar.a("m_mini_card", eVar);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_mini_card", cVar);
                    } catch (Exception e) {
                        o0.b("MIMManager", e.getMessage());
                    }
                }
            }
        }
    }

    public class a implements Runnable {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void run() {
            if (MIMManager.this.a.compareAndSet(false, true)) {
                try {
                    MIMManager mIMManager = MIMManager.this;
                    Boolean unused = mIMManager.e = mIMManager.a();
                } catch (Exception e) {
                    o0.a("MIMManager", e.getMessage());
                }
                if (MIMManager.this.e != null && MIMManager.this.e.booleanValue() && this.a != null) {
                    try {
                        g unused2 = MIMManager.this.g = new g((a) null);
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN="));
                        intentFilter.addAction(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN="));
                        intentFilter.addAction(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"));
                        this.a.registerReceiver(MIMManager.this.g, intentFilter);
                    } catch (Exception e2) {
                        o0.a("MIMManager", e2.getMessage());
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5618b;

        public b(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5618b = campaignEx;
        }

        public void run() {
            try {
                MIMManager.this.e(this.a, this.f5618b);
            } catch (Exception e) {
                o0.b("MIMManager", e.getMessage());
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5619b;

        public c(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5619b = campaignEx;
        }

        public void run() {
            try {
                MIMManager.this.d(this.a, this.f5619b);
            } catch (Exception e) {
                o0.b("MIMManager", e.getMessage());
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5620b;

        public d(Context context, CampaignEx campaignEx) {
            this.a = context;
            this.f5620b = campaignEx;
        }

        public void run() {
            try {
                MIMManager.this.f(this.a, this.f5620b);
                if (MIMManager.this.c == null || !MIMManager.this.c.contains(this.f5620b)) {
                    return;
                }
            } catch (Exception e) {
                o0.b("MIMManager", e.getMessage());
                if (MIMManager.this.c == null || !MIMManager.this.c.contains(this.f5620b)) {
                    return;
                }
            } catch (Throwable th) {
                if (MIMManager.this.c != null && MIMManager.this.c.contains(this.f5620b)) {
                    MIMManager.this.c.remove(this.f5620b);
                }
                throw th;
            }
            MIMManager.this.c.remove(this.f5620b);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5621b;
        final /* synthetic */ CampaignEx c;
        final /* synthetic */ int d;

        public e(Context context, String str, CampaignEx campaignEx, int i) {
            this.a = context;
            this.f5621b = str;
            this.c = campaignEx;
            this.d = i;
        }

        public void run() {
            try {
                if (this.a != null && !TextUtils.isEmpty(this.f5621b) && this.c != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "2000100");
                    jSONObject.put("network_type", k0.s(this.a));
                    jSONObject.put("rid", this.c.getRequestId());
                    jSONObject.put("rid_n", this.c.getRequestIdNotice());
                    if (!TextUtils.isEmpty(this.c.getCampaignUnitId())) {
                        jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.c.getCampaignUnitId());
                        String str = com.mbridge.msdk.foundation.controller.a.r.get(this.c.getCampaignUnitId());
                        if (str == null) {
                            str = "";
                        }
                        jSONObject.put("u_stid", str);
                    }
                    jSONObject.put(BidResponsedEx.KEY_CID, this.c.getId());
                    jSONObject.put("status", this.f5621b);
                    jSONObject.put("code", this.d);
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
                }
            } catch (Throwable th) {
                o0.b("MIMManager", th.getMessage());
            }
        }
    }

    public static final class f {
        /* access modifiers changed from: private */
        public static final MIMManager a = new MIMManager((a) null);
    }

    public static class g extends BroadcastReceiver {
        private g() {
        }

        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && !action.equals(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KyVj5GxVN=")) && !action.equals(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xj26Vjcdx5KanjKnxVN=")) && action.equals(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjQZxVfV+T2SZVe6V2xS5c5n"))) {
                try {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        int i = extras.getInt("statusCode", -1);
                        String string = extras.getString("packageName", "");
                        if (i == -1) {
                            return;
                        }
                        if (!TextUtils.isEmpty(string)) {
                            CampaignEx a = MIMManager.b().a(string);
                            if (a != null) {
                                MIMManager.b().a(context, a, i);
                                MIMManager.b().a(context, "dm_page_status", i, MIMManager.b().c());
                            }
                        }
                    }
                } catch (Exception e) {
                    o0.b("MIMManager", e.getMessage());
                }
            }
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    public /* synthetic */ MIMManager(a aVar) {
        this();
    }

    public void f() {
        this.f5616b++;
    }

    public void g() {
        int i2 = this.f5616b - 1;
        this.f5616b = i2;
        if (i2 <= 0) {
            a(this.d);
        }
    }

    public void h() {
        try {
            if (this.h == null) {
                this.h = new MiOverseaMiniCardBroadcasterReceiver();
            }
            IntentFilter intentFilter = new IntentFilter(i0.a("DFKwWgtuDkKwLZPwD+z8H+N/xjK+n3eyNVx6ZVPn5jcincKZx5f5ncN="));
            Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
            if (d2 != null) {
                d2.registerReceiver(this.h, intentFilter);
            }
        } catch (Exception e2) {
            o0.a("MIMManager", e2.getMessage());
        }
    }

    public void i() {
        try {
            if (this.h != null) {
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                if (d2 != null) {
                    d2.unregisterReceiver(this.h);
                }
                this.f = null;
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.c;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                }
                this.c = null;
                this.h = null;
            }
        } catch (Exception e2) {
            o0.a("MIMManager", e2.getMessage());
        }
    }

    private MIMManager() {
        this.f5616b = 0;
        this.c = new CopyOnWriteArrayList<>();
        this.a = new AtomicBoolean(false);
    }

    /* access modifiers changed from: private */
    public void f(Context context, CampaignEx campaignEx) {
        String[] w;
        if (campaignEx != null) {
            try {
                j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                if (nativeVideoTracking != null && (w = nativeVideoTracking.w()) != null) {
                    for (String a2 : w) {
                        com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), a2, false, false);
                    }
                }
            } catch (Exception e2) {
                o0.b("MIMManager", e2.getMessage());
            }
        }
    }

    public String d() {
        try {
            if (i == null) {
                return "";
            }
            String str = i;
            return d9.i.d + str + d9.i.e;
        } catch (Exception unused) {
            return "";
        }
    }

    public Boolean e() {
        return this.e;
    }

    public static MIMManager b() {
        return f.a;
    }

    /* access modifiers changed from: private */
    public void d(Context context, CampaignEx campaignEx) {
        String[] u;
        if (campaignEx != null) {
            try {
                j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                if (nativeVideoTracking != null && (u = nativeVideoTracking.u()) != null) {
                    for (String a2 : u) {
                        com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), a2, false, false);
                    }
                }
            } catch (Exception e2) {
                o0.b("MIMManager", e2.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public void e(Context context, CampaignEx campaignEx) {
        String[] v;
        if (campaignEx != null) {
            try {
                j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                if (nativeVideoTracking != null && (v = nativeVideoTracking.v()) != null) {
                    for (String a2 : v) {
                        com.mbridge.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), a2, false, false);
                    }
                }
            } catch (Exception e2) {
                o0.b("MIMManager", e2.getMessage());
            }
        }
    }

    public CampaignEx c() {
        return this.f;
    }

    private Runnable c(Context context, CampaignEx campaignEx) {
        return new d(context, campaignEx);
    }

    public void b(Context context) {
        this.d = context;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(context));
    }

    public void a(CampaignEx campaignEx) {
        try {
            if (!(this.e == null || campaignEx == null || !this.e.booleanValue())) {
                this.f = campaignEx;
                this.c.add(campaignEx);
            }
            if (com.mbridge.msdk.util.b.b() && campaignEx != null && campaignEx.getDeepLinkURL().startsWith("mimarket")) {
                if (this.h == null) {
                    h();
                }
                this.f = campaignEx;
                this.c.add(campaignEx);
            }
        } catch (Exception e2) {
            o0.b("MIMManager", e2.getMessage());
        }
    }

    public void b(CampaignEx campaignEx) {
        try {
            if (this.e != null && campaignEx != null && this.e.booleanValue()) {
                this.f = null;
                try {
                    this.c.remove(campaignEx);
                } catch (Exception e2) {
                    o0.a("MIMManager", e2.getMessage());
                }
            }
        } catch (Exception e3) {
            o0.b("MIMManager", e3.getMessage());
        }
    }

    private Runnable b(Context context, CampaignEx campaignEx) {
        return new b(context, campaignEx);
    }

    /* access modifiers changed from: private */
    public CampaignEx a(String str) {
        try {
            CampaignEx campaignEx = this.f;
            if (campaignEx != null && TextUtils.equals(campaignEx.getPackageName(), str)) {
                return this.f;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.c;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return null;
            }
            Iterator<CampaignEx> it2 = this.c.iterator();
            while (it2.hasNext()) {
                CampaignEx next = it2.next();
                if (next != null && TextUtils.equals(next.getPackageName(), str)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e2) {
            o0.b("MIMManager", e2.getMessage());
            return null;
        }
    }

    /* access modifiers changed from: private */
    public Boolean a() {
        Cursor cursor;
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        Boolean bool = null;
        if (d2 != null) {
            try {
                if (d2.getContentResolver() != null) {
                    try {
                        cursor = d2.getContentResolver().query(Uri.parse(i0.a("DFK/J75/JaEXWFfXYZP9LkcXYk3/YkcBLF5TWgSBYbHuH75BW3xuhr5UJj2tLkeNhrKFLkxQhl==")), (String[]) null, (String) null, (String[]) null, (String) null);
                    } catch (Exception unused) {
                        cursor = null;
                    }
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex("support"));
                                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("null")) {
                                    if (!string.equalsIgnoreCase(PdfBoolean.FALSE)) {
                                        if (string.equalsIgnoreCase("true")) {
                                        }
                                    }
                                    bool = Boolean.valueOf(Boolean.parseBoolean(string));
                                }
                            } catch (Exception e2) {
                                o0.a("MIMManager", e2.getMessage());
                            }
                            try {
                                i = cursor.getString(cursor.getColumnIndex("detailStyle"));
                            } catch (Exception e3) {
                                o0.a("MIMManager", e3.getMessage());
                            }
                        }
                        try {
                            cursor.close();
                        } catch (Exception e4) {
                            o0.a("MIMManager", e4.getMessage());
                        }
                    }
                }
            } catch (Exception e5) {
                o0.b("MIMManager", e5.getMessage());
            }
        }
        return bool;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0020, code lost:
        if (r4 != null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        if (r4 == null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0030, code lost:
        r4.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0033, code lost:
        r3.c = null;
        r3.g = null;
        r3.d = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = "MIMManager"
            if (r4 == 0) goto L_0x004a
            r1 = 0
            com.mbridge.msdk.foundation.tools.MIMManager$g r2 = r3.g     // Catch:{ Exception -> 0x0011 }
            if (r2 == 0) goto L_0x0013
            com.mbridge.msdk.foundation.tools.MIMManager$g r2 = r3.g     // Catch:{ Exception -> 0x0011 }
            r4.unregisterReceiver(r2)     // Catch:{ Exception -> 0x0011 }
            goto L_0x0013
        L_0x000f:
            r4 = move-exception
            goto L_0x003a
        L_0x0011:
            r4 = move-exception
            goto L_0x0023
        L_0x0013:
            com.mbridge.msdk.foundation.tools.MIMManager$MiOverseaMiniCardBroadcasterReceiver r2 = r3.h     // Catch:{ Exception -> 0x0011 }
            if (r2 == 0) goto L_0x001c
            com.mbridge.msdk.foundation.tools.MIMManager$MiOverseaMiniCardBroadcasterReceiver r2 = r3.h     // Catch:{ Exception -> 0x0011 }
            r4.unregisterReceiver(r2)     // Catch:{ Exception -> 0x0011 }
        L_0x001c:
            r3.f = r1
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r4 = r3.c
            if (r4 == 0) goto L_0x0033
            goto L_0x0030
        L_0x0023:
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x000f }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r0, (java.lang.String) r4)     // Catch:{ all -> 0x000f }
            r3.f = r1
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r4 = r3.c
            if (r4 == 0) goto L_0x0033
        L_0x0030:
            r4.clear()
        L_0x0033:
            r3.c = r1
            r3.g = r1
            r3.d = r1
            goto L_0x004a
        L_0x003a:
            r3.f = r1
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r3.c
            if (r0 == 0) goto L_0x0043
            r0.clear()
        L_0x0043:
            r3.c = r1
            r3.g = r1
            r3.d = r1
            throw r4
        L_0x004a:
            r3.i()     // Catch:{ all -> 0x004e }
            goto L_0x0056
        L_0x004e:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r4)
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.MIMManager.a(android.content.Context):void");
    }

    public void a(Context context, CampaignEx campaignEx, int i2) {
        Runnable runnable;
        if (i2 == 3001) {
            runnable = b(context, campaignEx);
        } else if (i2 != 3002) {
            runnable = i2 != 3008 ? null : c(context, campaignEx);
        } else {
            runnable = a(context, campaignEx);
        }
        if (runnable != null) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(runnable);
        }
    }

    private Runnable a(Context context, CampaignEx campaignEx) {
        return new c(context, campaignEx);
    }

    public void a(Context context, String str, int i2, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(context, str, campaignEx, i2));
    }
}
