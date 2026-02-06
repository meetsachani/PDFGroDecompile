package com.applovin.impl;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class o7 implements d4 {
    private List a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    private List f3420b = Collections.emptyList();
    private int c;
    private Uri d;
    private final Set e = new HashSet();
    private h7 f;
    private final Map g = new HashMap();

    private o7() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x007e, code lost:
        r0 = r0.c("Icon");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.applovin.impl.o7 a(com.applovin.impl.c8 r4, com.applovin.impl.o7 r5, com.applovin.impl.f7 r6, com.applovin.impl.sdk.k r7) {
        /*
            if (r4 == 0) goto L_0x00e1
            if (r6 == 0) goto L_0x00d9
            if (r7 == 0) goto L_0x00d1
            if (r5 == 0) goto L_0x0009
            goto L_0x000e
        L_0x0009:
            com.applovin.impl.o7 r5 = new com.applovin.impl.o7     // Catch:{ all -> 0x0027 }
            r5.<init>(r6)     // Catch:{ all -> 0x0027 }
        L_0x000e:
            int r0 = r5.c     // Catch:{ all -> 0x0027 }
            if (r0 != 0) goto L_0x002a
            java.lang.String r0 = "Duration"
            com.applovin.impl.c8 r0 = r4.c(r0)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x002a
            java.lang.String r0 = r0.d()     // Catch:{ all -> 0x0027 }
            int r0 = a((java.lang.String) r0, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
            if (r0 <= 0) goto L_0x002a
            r5.c = r0     // Catch:{ all -> 0x0027 }
            goto L_0x002a
        L_0x0027:
            r4 = move-exception
            goto L_0x00b4
        L_0x002a:
            java.lang.String r0 = "MediaFiles"
            com.applovin.impl.c8 r0 = r4.c(r0)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0047
            java.util.List r0 = a((com.applovin.impl.c8) r0, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0047
            int r1 = r0.size()     // Catch:{ all -> 0x0027 }
            if (r1 <= 0) goto L_0x0047
            java.util.List r1 = r5.a     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0045
            r0.addAll(r1)     // Catch:{ all -> 0x0027 }
        L_0x0045:
            r5.a = r0     // Catch:{ all -> 0x0027 }
        L_0x0047:
            java.lang.String r0 = "VideoClicks"
            com.applovin.impl.c8 r0 = r4.c(r0)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0076
            android.net.Uri r1 = r5.d     // Catch:{ all -> 0x0027 }
            if (r1 != 0) goto L_0x006b
            java.lang.String r1 = "ClickThrough"
            com.applovin.impl.c8 r1 = r0.c(r1)     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x006b
            java.lang.String r1 = r1.d()     // Catch:{ all -> 0x0027 }
            boolean r2 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r1)     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x006b
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch:{ all -> 0x0027 }
            r5.d = r1     // Catch:{ all -> 0x0027 }
        L_0x006b:
            java.lang.String r1 = "ClickTracking"
            java.util.List r0 = r0.a(r1)     // Catch:{ all -> 0x0027 }
            java.util.Set r1 = r5.e     // Catch:{ all -> 0x0027 }
            com.applovin.impl.n7.a((java.util.List) r0, (java.util.Set) r1, (com.applovin.impl.f7) r6, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
        L_0x0076:
            java.lang.String r0 = "Icons"
            com.applovin.impl.c8 r0 = r4.c(r0)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x00ae
            java.lang.String r1 = "Icon"
            com.applovin.impl.c8 r0 = r0.c(r1)     // Catch:{ all -> 0x0027 }
            com.applovin.impl.h7 r1 = com.applovin.impl.h7.a((com.applovin.impl.c8) r0, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x00ae
            java.lang.String r2 = "IconClicks"
            com.applovin.impl.c8 r2 = r0.c(r2)     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x009f
            java.lang.String r3 = "IconClickTracking"
            java.util.List r2 = r2.a(r3)     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x009f
            java.util.Set r3 = r1.a     // Catch:{ all -> 0x0027 }
            com.applovin.impl.n7.a((java.util.List) r2, (java.util.Set) r3, (com.applovin.impl.f7) r6, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
        L_0x009f:
            java.lang.String r2 = "IconViewTracking"
            java.util.List r0 = r0.a(r2)     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x00ac
            java.util.Set r2 = r1.f3319b     // Catch:{ all -> 0x0027 }
            com.applovin.impl.n7.a((java.util.List) r0, (java.util.Set) r2, (com.applovin.impl.f7) r6, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
        L_0x00ac:
            r5.f = r1     // Catch:{ all -> 0x0027 }
        L_0x00ae:
            java.util.Map r0 = r5.g     // Catch:{ all -> 0x0027 }
            com.applovin.impl.n7.a((com.applovin.impl.c8) r4, (java.util.Map) r0, (com.applovin.impl.f7) r6, (com.applovin.impl.sdk.k) r7)     // Catch:{ all -> 0x0027 }
            return r5
        L_0x00b4:
            r7.O()
            boolean r5 = com.applovin.impl.sdk.o.a()
            java.lang.String r6 = "VastVideoCreative"
            if (r5 == 0) goto L_0x00c8
            com.applovin.impl.sdk.o r5 = r7.O()
            java.lang.String r0 = "Error occurred while initializing"
            r5.a(r6, r0, r4)
        L_0x00c8:
            com.applovin.impl.m1 r5 = r7.E()
            r5.a(r6, r4)
            r4 = 0
            return r4
        L_0x00d1:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No sdk specified."
            r4.<init>(r5)
            throw r4
        L_0x00d9:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No context specified."
            r4.<init>(r5)
            throw r4
        L_0x00e1:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "No node specified."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.o7.a(com.applovin.impl.c8, com.applovin.impl.o7, com.applovin.impl.f7, com.applovin.impl.sdk.k):com.applovin.impl.o7");
    }

    public Set b() {
        return this.e;
    }

    public Uri c() {
        return this.d;
    }

    public int d() {
        return this.c;
    }

    public Map e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7)) {
            return false;
        }
        o7 o7Var = (o7) obj;
        if (this.c != o7Var.c) {
            return false;
        }
        List list = this.a;
        if (list == null ? o7Var.a != null : !list.equals(o7Var.a)) {
            return false;
        }
        Uri uri = this.d;
        if (uri == null ? o7Var.d != null : !uri.equals(o7Var.d)) {
            return false;
        }
        Set set = this.e;
        if (set == null ? o7Var.e != null : !set.equals(o7Var.e)) {
            return false;
        }
        Map map = this.g;
        Map map2 = o7Var.g;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public h7 f() {
        return this.f;
    }

    public List g() {
        return this.a;
    }

    public int hashCode() {
        List list = this.a;
        int i = 0;
        int hashCode = (((list != null ? list.hashCode() : 0) * 31) + this.c) * 31;
        Uri uri = this.d;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set set = this.e;
        int hashCode3 = (hashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.g;
        if (map != null) {
            i = map.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.a + ", durationSeconds=" + this.c + ", destinationUri=" + this.d + ", clickTrackers=" + this.e + ", eventTrackers=" + this.g + ", industryIcon=" + this.f + '}';
    }

    private o7(f7 f7Var) {
        this.f3420b = f7Var.f();
    }

    private static int a(String str, k kVar) {
        try {
            List<String> explode = CollectionUtils.explode(str, ":");
            if (explode.size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds((long) StringUtils.parseInt(explode.get(0))) + TimeUnit.MINUTES.toSeconds((long) StringUtils.parseInt(explode.get(1))) + ((long) StringUtils.parseInt(explode.get(2))));
            }
        } catch (Throwable unused) {
            kVar.O();
            if (o.a()) {
                o O = kVar.O();
                O.b("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
            }
        }
        return 0;
    }

    private static List a(c8 c8Var, k kVar) {
        List<c8> a2 = c8Var.a("MediaFile");
        ArrayList arrayList = new ArrayList(a2.size());
        List<String> explode = CollectionUtils.explode((String) kVar.a(l4.t4));
        List<String> explode2 = CollectionUtils.explode((String) kVar.a(l4.s4));
        for (c8 a3 : a2) {
            p7 a4 = p7.a(a3, kVar);
            if (a4 != null) {
                try {
                    String c2 = a4.c();
                    if (!StringUtils.isValidString(c2) || explode.contains(c2)) {
                        if (((Boolean) kVar.a(l4.u4)).booleanValue()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(a4.e().toString());
                            if (StringUtils.isValidString(fileExtensionFromUrl) && !explode2.contains(fileExtensionFromUrl)) {
                                arrayList.add(a4);
                            }
                        }
                        kVar.O();
                        if (o.a()) {
                            o O = kVar.O();
                            O.k("VastVideoCreative", "Video file not supported: " + a4);
                        }
                    } else {
                        arrayList.add(a4);
                    }
                } catch (Throwable th) {
                    kVar.O();
                    if (o.a()) {
                        o O2 = kVar.O();
                        O2.a("VastVideoCreative", "Failed to validate video file: " + a4, th);
                    }
                }
            }
        }
        return arrayList;
    }

    public p7 a(long j) {
        List list = this.a;
        p7 p7Var = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        for (String str : this.f3420b) {
            for (p7 p7Var2 : this.a) {
                String c2 = p7Var2.c();
                if (StringUtils.isValidString(c2) && str.equalsIgnoreCase(c2)) {
                    arrayList.add(p7Var2);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        List<p7> list2 = arrayList;
        if (isEmpty) {
            list2 = this.a;
        }
        Collections.sort(list2, new C6937OooO0Oo(17));
        for (p7 p7Var3 : list2) {
            if (p7Var3.b() > j) {
                break;
            }
            p7Var = p7Var3;
        }
        return p7Var != null ? p7Var : (p7) list2.get(0);
    }

    public static o7 a(JSONObject jSONObject, k kVar) {
        if (jSONObject == null) {
            return null;
        }
        o7 o7Var = new o7();
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "video_files");
        o7Var.a = new ArrayList();
        for (int i = 0; i < OooO.length(); i++) {
            p7 a2 = p7.a(JsonUtils.getJSONObject(OooO, i, (JSONObject) null), kVar);
            if (a2 != null) {
                o7Var.a.add(a2);
            }
        }
        o7Var.f3420b = JsonUtils.getStringList(jSONObject, "preferred_video_file_types", Collections.emptyList());
        o7Var.c = JsonUtils.getInt(jSONObject, "duration_seconds", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", (String) null);
        o7Var.d = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        JSONArray OooO2 = C3038OoooO.OooO(jSONObject, "click_trackers");
        for (int i2 = 0; i2 < OooO2.length(); i2++) {
            l7 a3 = l7.a(JsonUtils.getJSONObject(OooO2, i2, (JSONObject) null), kVar);
            if (a3 != null) {
                o7Var.e.add(a3);
            }
        }
        o7Var.f = h7.a(JsonUtils.getJSONObject(jSONObject, "industry_icon", (JSONObject) null), kVar);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "event_trackers", new JSONObject());
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            HashSet hashSet = new HashSet();
            String next = keys.next();
            JSONArray OooO3 = C3038OoooO.OooO(jSONObject2, next);
            for (int i3 = 0; i3 < OooO3.length(); i3++) {
                l7 a4 = l7.a(JsonUtils.getJSONObject(OooO3, i3, (JSONObject) null), kVar);
                if (a4 != null) {
                    hashSet.add(a4);
                }
            }
            o7Var.g.put(next, hashSet);
        }
        return o7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List<p7> list = this.a;
        if (list != null) {
            for (p7 a2 : list) {
                jSONArray.put(a2.a());
            }
        }
        JsonUtils.putJsonArray(jSONObject, "video_files", jSONArray);
        JsonUtils.putJsonArray(jSONObject, "preferred_video_file_types", new JSONArray(this.f3420b));
        JsonUtils.putInt(jSONObject, "duration_seconds", this.c);
        Uri uri = this.d;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        JSONArray jSONArray2 = new JSONArray();
        for (l7 a3 : this.e) {
            jSONArray2.put(a3.a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray2);
        h7 h7Var = this.f;
        if (h7Var != null) {
            JsonUtils.putJSONObject(jSONObject, "industry_icon", h7Var.a());
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.g.keySet()) {
            Set<l7> set = (Set) this.g.get(str);
            if (set != null) {
                JSONArray jSONArray3 = new JSONArray();
                for (l7 a4 : set) {
                    jSONArray3.put(a4.a());
                }
                JsonUtils.putJsonArray(jSONObject2, str, jSONArray3);
            }
        }
        JsonUtils.putJSONObject(jSONObject, "event_trackers", jSONObject2);
        return jSONObject;
    }
}
