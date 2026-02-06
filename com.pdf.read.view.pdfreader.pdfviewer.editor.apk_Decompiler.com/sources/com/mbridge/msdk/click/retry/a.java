package com.mbridge.msdk.click.retry;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class a {
    public static String e = "mtg_retry_report=1";
    public static int f = 10000;
    public static int g = 3;
    public static int h = 50;
    public static int i = 600000;
    private static int j = 0;
    private static int k = 0;
    public static int l = 0;
    public static int m = 1;
    public static int n = 2;
    public static int o = 3;
    public static int p = 4;
    public static int q = 5;
    private ConcurrentHashMap<String, b> a;

    /* renamed from: b  reason: collision with root package name */
    private c f5448b;
    private BroadcastReceiver c;
    /* access modifiers changed from: private */
    public final Handler d;

    /* renamed from: com.mbridge.msdk.click.retry.a$a  reason: collision with other inner class name */
    public class C0162a extends BroadcastReceiver {
        public C0162a() {
        }

        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                a.this.d.sendEmptyMessage(2);
            }
        }
    }

    public static class b {
        /* access modifiers changed from: private */
        public static a a = new a((C0162a) null);
    }

    public static class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        public void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                if (obj instanceof String) {
                    a.b().a((String) obj, b.k);
                }
            } else if (i == 2) {
                a.b().c();
            }
        }
    }

    public /* synthetic */ a(C0162a aVar) {
        this();
    }

    /* access modifiers changed from: private */
    public void c() {
        c cVar = this.f5448b;
        if (cVar != null) {
            for (String a2 : cVar.a()) {
                a(a2, b.l);
            }
        }
    }

    private a() {
        this.a = new ConcurrentHashMap<>();
        this.f5448b = new c(h);
        this.d = new c(Looper.getMainLooper());
        g b2 = h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        g = b2.d0();
        f = b2.f0() * 1000;
        i = b2.g0() * 1000;
        j = b2.c0();
        k = b2.e0();
        a();
    }

    public static a b() {
        return b.a;
    }

    private boolean b(int i2) {
        return i2 == m || i2 == n;
    }

    public void a(String str, String str2, CampaignEx campaignEx, String str3, boolean z, boolean z2, int i2) {
        if (c(i2) && !TextUtils.isEmpty(str)) {
            String replace = str.replace("?" + e, "");
            String replace2 = replace.replace(d9.i.c + e, "");
            if (this.a == null) {
                this.a = new ConcurrentHashMap<>();
            }
            b remove = this.a.remove(replace2);
            if (remove == null) {
                remove = new b(str, str2);
                remove.b(i2);
                remove.a(z);
                remove.b(z2);
                remove.a(campaignEx);
                remove.b(str3);
            } else if (remove.d() != b.l) {
                remove.a(str2);
            }
            if ((!a(i2) || j == 0) && ((!b(i2) || k == 0) && i2 != q)) {
                a(remove);
            } else if (System.currentTimeMillis() < remove.c() + ((long) i)) {
                a(replace2, remove);
                if (remove.d() != b.k) {
                    return;
                }
                if (remove.e() <= g) {
                    a(replace2);
                } else {
                    a(remove);
                }
            } else if (remove.d() == b.k) {
                a(remove);
            }
        }
    }

    private boolean c(int i2) {
        return a(i2) || b(i2) || i2 == q;
    }

    private void a(b bVar) {
        String str;
        String str2;
        try {
            CampaignEx a2 = bVar.a();
            if (a2 != null) {
                String requestId = a2.getRequestId();
                str = a2.getRequestIdNotice();
                str2 = requestId;
            } else {
                str2 = "";
                str = str2;
            }
            a(com.mbridge.msdk.foundation.controller.c.m().d(), bVar.b().toString(), bVar.g(), str2, str, bVar.h());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void a(Context context, String str, String str2, String str3, String str4, int i2) {
        f.a().a(context, str, str2, str3, str4, i2);
    }

    private void a(String str, b bVar) {
        if (this.f5448b == null) {
            this.f5448b = new c(h);
        }
        this.f5448b.a(str, bVar);
    }

    private void a(String str) {
        Message obtainMessage = this.d.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = str;
        this.d.sendMessageDelayed(obtainMessage, (long) f);
    }

    /* access modifiers changed from: private */
    public void a(String str, int i2) {
        String sb;
        c cVar = this.f5448b;
        if (cVar != null) {
            b a2 = cVar.a(str);
            this.f5448b.b(str);
            if (a2 == null) {
                b bVar = this.a.get(str);
                if (bVar != null && System.currentTimeMillis() <= bVar.c() + ((long) i) && bVar.e() < g && i2 != b.l) {
                    a(str);
                }
            } else if (System.currentTimeMillis() <= a2.c() + ((long) i)) {
                a2.a(i2);
                this.a.put(str, a2);
                if (z0.c(str) == 0) {
                    StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "?");
                    OooOO0o.append(e);
                    sb = OooOO0o.toString();
                } else {
                    StringBuilder OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(str, d9.i.c);
                    OooOO0o2.append(e);
                    sb = OooOO0o2.toString();
                }
                String str2 = sb;
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), a2.a(), a2.f(), str2, a2.i(), a2.j(), a2.h());
            } else if (i2 != b.l) {
                a(a2);
            }
        }
    }

    private void a() {
        try {
            if (this.c == null) {
                this.c = new C0162a();
                Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                if (d2 != null) {
                    d2.registerReceiver(this.c, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean a(int i2) {
        return i2 == p || i2 == o;
    }
}
