package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

public class rh implements kf {
    private static Map<String, Object> a = new HashMap();

    public static class b {
        String a;

        /* renamed from: b  reason: collision with root package name */
        String f5097b;
        String c;
        Context d;
        String e;

        public b a(Context context) {
            this.d = context;
            return this;
        }

        public b b(String str) {
            this.c = str;
            return this;
        }

        public b c(String str) {
            this.a = str;
            return this;
        }

        public b d(String str) {
            this.e = str;
            return this;
        }

        public b a(String str) {
            this.f5097b = str;
            return this;
        }

        public rh a() {
            return new rh(this);
        }
    }

    private rh(b bVar) {
        a(bVar);
        a(bVar.d);
    }

    public static void b(String str) {
        a.put(dc.f, SDKUtils.encodeString(str));
    }

    public Map<String, Object> a() {
        return a;
    }

    private void a(Context context) {
        a.put(dc.e, a9.b(context));
        a.put(dc.f, a9.d(context));
    }

    private void a(b bVar) {
        Context context = bVar.d;
        za b2 = za.b(context);
        a.put(dc.j, SDKUtils.encodeString(b2.e()));
        a.put(dc.k, SDKUtils.encodeString(b2.f()));
        a.put(dc.l, Integer.valueOf(b2.a()));
        a.put(dc.m, SDKUtils.encodeString(b2.d()));
        a.put(dc.n, SDKUtils.encodeString(b2.c()));
        a.put(dc.d, SDKUtils.encodeString(context.getPackageName()));
        a.put(dc.g, SDKUtils.encodeString(bVar.f5097b));
        a.put("sessionid", SDKUtils.encodeString(bVar.a));
        a.put(dc.f4699b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        a.put(dc.o, dc.t);
        a.put("origin", dc.q);
        if (!TextUtils.isEmpty(bVar.e)) {
            a.put(dc.i, SDKUtils.encodeString(bVar.e));
        }
    }

    public static void a(String str) {
        a.put(dc.e, SDKUtils.encodeString(str));
    }
}
