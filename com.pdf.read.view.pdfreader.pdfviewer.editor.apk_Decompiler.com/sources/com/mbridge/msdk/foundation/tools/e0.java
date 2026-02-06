package com.mbridge.msdk.foundation.tools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.broadcast.NetWorkChangeReceiver;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import org.json.JSONObject;

public class e0 {
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private j f5631b;
    private long c;
    private final BroadcastReceiver d;
    IntentFilter e;

    public static final class b {
        static final e0 a = new e0();
    }

    public static e0 a() {
        return b.a;
    }

    public String b() {
        try {
            if (this.a == null) {
                this.a = new JSONObject();
            }
            if (this.a.length() < 2) {
                try {
                    this.a.put("KEY_INFO", (String) c.a(c.m().d(), "KEY_INFO", ""));
                } catch (Exception e2) {
                    o0.b("NetAddressManager", e2.getMessage());
                }
                try {
                    this.a.put("KEY_TIME", ((Long) c.a(c.m().d(), "KEY_TIME", 0L)).longValue());
                } catch (Exception e3) {
                    o0.b("NetAddressManager", e3.getMessage());
                }
            }
            String optString = this.a.optString("KEY_INFO");
            if (TextUtils.isEmpty(optString)) {
                return "";
            }
            g b2 = h.b().b(c.m().b());
            return System.currentTimeMillis() - this.a.optLong("KEY_TIME") > (b2 != null ? b2.R() : 3600) * 1000 ? "" : optString;
        } catch (Exception e4) {
            o0.b("NetAddressManager", e4.getMessage());
            return "";
        }
    }

    public void c() {
        Context d2;
        try {
            if (h.b().b(c.m().b()).S() == 1 && (d2 = c.m().d()) != null) {
                IntentFilter intentFilter = new IntentFilter();
                this.e = intentFilter;
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                d2.registerReceiver(this.d, this.e);
            }
        } catch (Exception e2) {
            o0.b("NetAddressManager", e2.getMessage());
        }
    }

    public void d() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.c > 3000) {
            if (this.f5631b == null) {
                this.f5631b = new j();
            }
            this.f5631b.c(c.m().d(), c.m().b(), c.m().c());
            this.c = currentTimeMillis;
        }
    }

    public void e() {
        Context d2 = c.m().d();
        if (d2 != null) {
            try {
                d2.unregisterReceiver(this.d);
            } catch (Exception e2) {
                o0.b("NetAddressManager", e2.getMessage());
            }
        }
    }

    private e0() {
        this.a = new JSONObject();
        this.d = new NetWorkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter();
        this.e = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public void a(String str) {
        if (this.a == null) {
            this.a = new JSONObject();
        }
        try {
            if (!this.a.optString("KEY_INFO", "").equals(str)) {
                this.a.put("KEY_INFO", str);
                c.b(c.m().d(), "KEY_INFO", str);
            }
        } catch (Exception e2) {
            o0.b("NetAddressManager", e2.getMessage());
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                long currentTimeMillis = System.currentTimeMillis();
                this.a.put("KEY_TIME", currentTimeMillis);
                c.b(c.m().d(), "KEY_TIME", Long.valueOf(currentTimeMillis));
            }
        } catch (Exception e3) {
            o0.b("NetAddressManager", e3.getMessage());
        }
    }
}
