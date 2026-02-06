package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.a.a.a;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.ironsource.vc;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public final class c {
    private static File a;

    /* renamed from: b  reason: collision with root package name */
    private static Context f4040b;
    private static String c;
    private static final Set<String> g = new HashSet(Arrays.asList(new String[]{"js", "css", "html", "ico", "jpeg", "jpg", "png", "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"}));
    private Map.Entry<String, JSONObject> d;
    private Map.Entry<String, JSONObject> e;
    private INetWork f;

    public static class a {
        /* access modifiers changed from: private */
        public static c a = new c((byte) 0);
    }

    public /* synthetic */ c(byte b2) {
        this();
    }

    public static c a(Context context) {
        f4040b = context;
        if (a == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(f4040b.getCacheDir());
            a = new File(C2371HISPj7KHQ7.OooO0oO(sb, File.separator, "gecko"));
        }
        return a.a;
    }

    private static String b(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf("?");
        if (indexOf == -1) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    private void c(String str) {
        try {
            if (this.f != null && !TextUtils.isEmpty(str)) {
                this.f.syncDoGet(str);
            }
        } catch (Throwable unused) {
        }
    }

    private c() {
    }

    public static com.bykv.vk.openvk.preload.falconx.loader.a b() {
        try {
            return new com.bykv.vk.openvk.preload.falconx.loader.a(f4040b, "f36c832c8dbb162c49b46a7a6dd47fbd", a);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static c a() {
        return a.a;
    }

    public static void a(String str) {
        c = str;
    }

    public final void a(String str, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        if (!TextUtils.isEmpty(str)) {
            b bVar = new b(new b.a(f4040b).b("f36c832c8dbb162c49b46a7a6dd47fbd").a("f36c832c8dbb162c49b46a7a6dd47fbd").b().b(str).a("9999999.0.0").a(new a.C0030a().a().a(com.bykv.vk.openvk.preload.geckox.a.a.b.f4033b).b()).a(a).a().c(c).a(iStatisticMonitor).a(iNetWork).a(SystemClock.elapsedRealtime()), (byte) 0);
            this.f = iNetWork;
            a a2 = a.a(bVar);
            HashMap hashMap = new HashMap();
            LinkedList linkedList = new LinkedList();
            for (String targetChannel : set) {
                linkedList.add(new CheckRequestBodyModel.TargetChannel(targetChannel));
            }
            hashMap.put("f36c832c8dbb162c49b46a7a6dd47fbd", linkedList);
            a2.a((Map<String, List<CheckRequestBodyModel.TargetChannel>>) hashMap);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r8.equals(r3.getKey()) == false) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.json.JSONObject a(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "/md5_url_map.json"
            java.lang.String r1 = "/manifest.json"
            r2 = 0
            if (r8 == 0) goto L_0x00b4
            if (r9 != 0) goto L_0x000b
            goto L_0x00b4
        L_0x000b:
            java.util.Map$Entry<java.lang.String, org.json.JSONObject> r3 = r7.d     // Catch:{ all -> 0x00b4 }
            java.lang.String r4 = "f36c832c8dbb162c49b46a7a6dd47fbd"
            if (r3 == 0) goto L_0x001b
            java.lang.Object r3 = r3.getKey()     // Catch:{ all -> 0x00b4 }
            boolean r3 = r8.equals(r3)     // Catch:{ all -> 0x00b4 }
            if (r3 != 0) goto L_0x0043
        L_0x001b:
            com.bykv.vk.openvk.preload.falconx.loader.a r3 = new com.bykv.vk.openvk.preload.falconx.loader.a     // Catch:{ all -> 0x00b4 }
            android.content.Context r5 = f4040b     // Catch:{ all -> 0x00b4 }
            java.io.File r6 = a     // Catch:{ all -> 0x00b4 }
            r3.<init>(r5, r4, r6)     // Catch:{ all -> 0x00b4 }
            java.lang.String r1 = r8.concat(r1)     // Catch:{ all -> 0x00b4 }
            java.io.InputStream r1 = r3.getInputStream(r1)     // Catch:{ all -> 0x00b4 }
            java.lang.String r1 = com.bykv.vk.openvk.preload.geckox.utils.b.a((java.io.InputStream) r1)     // Catch:{ all -> 0x00b4 }
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x00b4 }
            if (r3 == 0) goto L_0x0037
            return r2
        L_0x0037:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ all -> 0x00b4 }
            r3.<init>(r1)     // Catch:{ all -> 0x00b4 }
            java.util.AbstractMap$SimpleEntry r1 = new java.util.AbstractMap$SimpleEntry     // Catch:{ all -> 0x00b4 }
            r1.<init>(r8, r3)     // Catch:{ all -> 0x00b4 }
            r7.d = r1     // Catch:{ all -> 0x00b4 }
        L_0x0043:
            java.util.Map$Entry<java.lang.String, org.json.JSONObject> r1 = r7.e     // Catch:{ all -> 0x00b4 }
            if (r1 == 0) goto L_0x0051
            java.lang.Object r1 = r1.getKey()     // Catch:{ all -> 0x00b4 }
            boolean r1 = r8.equals(r1)     // Catch:{ all -> 0x00b4 }
            if (r1 != 0) goto L_0x0079
        L_0x0051:
            com.bykv.vk.openvk.preload.falconx.loader.a r1 = new com.bykv.vk.openvk.preload.falconx.loader.a     // Catch:{ all -> 0x00b4 }
            android.content.Context r3 = f4040b     // Catch:{ all -> 0x00b4 }
            java.io.File r5 = a     // Catch:{ all -> 0x00b4 }
            r1.<init>(r3, r4, r5)     // Catch:{ all -> 0x00b4 }
            java.lang.String r0 = r8.concat(r0)     // Catch:{ all -> 0x00b4 }
            java.io.InputStream r0 = r1.getInputStream(r0)     // Catch:{ all -> 0x00b4 }
            java.lang.String r0 = com.bykv.vk.openvk.preload.geckox.utils.b.a((java.io.InputStream) r0)     // Catch:{ all -> 0x00b4 }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00b4 }
            if (r1 == 0) goto L_0x006d
            return r2
        L_0x006d:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x00b4 }
            r1.<init>(r0)     // Catch:{ all -> 0x00b4 }
            java.util.AbstractMap$SimpleEntry r0 = new java.util.AbstractMap$SimpleEntry     // Catch:{ all -> 0x00b4 }
            r0.<init>(r8, r1)     // Catch:{ all -> 0x00b4 }
            r7.e = r0     // Catch:{ all -> 0x00b4 }
        L_0x0079:
            java.util.Map$Entry<java.lang.String, org.json.JSONObject> r8 = r7.d     // Catch:{ all -> 0x00b4 }
            java.lang.Object r8 = r8.getValue()     // Catch:{ all -> 0x00b4 }
            org.json.JSONObject r8 = (org.json.JSONObject) r8     // Catch:{ all -> 0x00b4 }
            java.util.Map$Entry<java.lang.String, org.json.JSONObject> r0 = r7.e     // Catch:{ all -> 0x00b4 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x00b4 }
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch:{ all -> 0x00b4 }
            java.lang.String r1 = a((java.lang.String) r9, (org.json.JSONObject) r0)     // Catch:{ all -> 0x00b4 }
            boolean r3 = r8.has(r1)     // Catch:{ all -> 0x00b4 }
            if (r3 == 0) goto L_0x009b
            org.json.JSONObject r0 = r8.getJSONObject(r1)     // Catch:{ all -> 0x00b4 }
            r7.a((org.json.JSONObject) r8, (java.lang.String) r1, (java.lang.String) r9)     // Catch:{ all -> 0x00b4 }
            return r0
        L_0x009b:
            java.lang.String r1 = b(r9)     // Catch:{ all -> 0x00b4 }
            if (r1 != 0) goto L_0x00a2
            return r2
        L_0x00a2:
            java.lang.String r0 = a((java.lang.String) r1, (org.json.JSONObject) r0)     // Catch:{ all -> 0x00b4 }
            boolean r1 = r8.has(r0)     // Catch:{ all -> 0x00b4 }
            if (r1 == 0) goto L_0x00b4
            org.json.JSONObject r1 = r8.getJSONObject(r0)     // Catch:{ all -> 0x00b4 }
            r7.a((org.json.JSONObject) r8, (java.lang.String) r0, (java.lang.String) r9)     // Catch:{ all -> 0x00b4 }
            return r1
        L_0x00b4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.c.a(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    private static String a(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str).getString("md5");
        } catch (Throwable unused) {
            return "";
        }
    }

    private void a(JSONObject jSONObject, String str, String str2) {
        try {
            if ("once".equals(jSONObject.getJSONObject(str).optJSONObject("cacheStrategy").optString("hitStrategy"))) {
                jSONObject.remove(str);
                c(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                iLoader.release();
            } catch (Throwable unused) {
            }
        }
    }

    public final WebResourceResponseModel a(ILoader iLoader, String str, String str2) {
        String str3;
        InputStream inputStream;
        if (iLoader == null) {
            try {
                return new WebResourceResponseModel(-1, (WebResourceResponse) null);
            } catch (Throwable unused) {
                return new WebResourceResponseModel(-1, (WebResourceResponse) null);
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.matches("^https?:\\/\\/www\\.google-analytics\\.com/(?:ga|urchin|analytics)\\.js") && !str2.matches("^https?:\\/\\/www\\.googletagmanager\\.com\\/(gtag\\/js|gtm\\.js)") && !str2.matches("^https?:\\/\\/analytics\\.tiktok\\.com\\/i18n\\/pixel") && !str2.matches("https?:\\/\\/connect\\.facebook\\.net\\/(.*)\\/fbevents\\.js") && !str2.matches("https?:\\/\\/mc\\.yandex\\.ru\\/") && !str2.contains("jsonp") && !str2.contains("Callback") && !str2.contains("analytics.tiktok.com/i18n/pixel") && !str2.contains("google-analytics.com/analytics")) {
                    if (!str2.contains("connect.facebook.net")) {
                        JSONObject a2 = a(str, str2);
                        Set<String> set = g;
                        String b2 = b(str2);
                        int lastIndexOf = b2.lastIndexOf(".");
                        if (lastIndexOf == -1) {
                            str3 = "";
                        } else {
                            str3 = b2.substring(lastIndexOf + 1);
                        }
                        int i = set.contains(str3) ? 2 : -1;
                        if (a2 == null) {
                            return new WebResourceResponseModel(i, (WebResourceResponse) null);
                        }
                        String optString = a2.optString(vc.c.f5292b, (String) null);
                        if (optString == null) {
                            return new WebResourceResponseModel(i, (WebResourceResponse) null);
                        }
                        JSONObject jSONObject = a2.has("respHeader") ? a2.getJSONObject("respHeader") : null;
                        if (jSONObject == null) {
                            return new WebResourceResponseModel(i, (WebResourceResponse) null);
                        }
                        String str4 = str + File.separator + optString;
                        if (!iLoader.exist(str4)) {
                            inputStream = null;
                        } else {
                            inputStream = iLoader.getInputStream(str4);
                        }
                        if (inputStream == null) {
                            return new WebResourceResponseModel(i, (WebResourceResponse) null);
                        }
                        HashMap hashMap = new HashMap();
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            hashMap.put(next, jSONObject.getString(next));
                        }
                        return new WebResourceResponseModel(i, com.bykv.vk.openvk.preload.falconx.a.a.a(inputStream, (Map<String, String>) hashMap));
                    }
                }
            }
            return new WebResourceResponseModel(1, (WebResourceResponse) null);
        }
    }

    public static int a(ILoader iLoader, String str) {
        if (iLoader == null || str == null) {
            return 0;
        }
        try {
            com.bykv.vk.openvk.preload.falconx.loader.a aVar = new com.bykv.vk.openvk.preload.falconx.loader.a(f4040b, "f36c832c8dbb162c49b46a7a6dd47fbd", a);
            return aVar.a(str + File.separator);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
