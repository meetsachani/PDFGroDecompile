package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class d {
    private static d h;
    private CopyOnWriteArrayList<String> a;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentMap<String, Object> f6243b;
    private i c;
    private f d;
    private boolean e = false;
    private final String f = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
    private final String g = "down_type";

    private d() {
        try {
            this.c = i.a();
            this.d = f.a();
            this.a = new CopyOnWriteArrayList<>();
            this.f6243b = new ConcurrentHashMap();
            g d2 = h.b().d(c.m().b());
            if (d2 != null) {
                this.e = d2.b(1);
            }
        } catch (Throwable th) {
            o0.b("H5DownLoadManager", th.getMessage(), th);
        }
    }

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            try {
                if (h == null) {
                    h = new d();
                }
                dVar = h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    private String b(String str) {
        f fVar = this.d;
        return fVar != null ? fVar.b(str) : str;
    }

    public String c(String str) {
        i iVar = this.c;
        if (iVar != null) {
            return iVar.a(str);
        }
        return null;
    }

    public String a(String str) {
        try {
            if (!Patterns.WEB_URL.matcher(str).matches()) {
                if (URLUtil.isValidUrl(str)) {
                }
                return str;
            }
            Uri parse = Uri.parse(str);
            String path = parse.getPath();
            if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(parse.getQueryParameter("urlDebug"))) {
                return str;
            }
            if (path.toLowerCase().endsWith(".zip")) {
                return c(str);
            }
            return b(str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
