package com.inmobi.media;

import android.graphics.Point;
import android.webkit.URLUtil;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.share.internal.ShareConstants;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.text.Regex;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class P7 {
    public static final /* synthetic */ int u = 0;
    public final JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f4404b;
    public final boolean c;
    public final JSONObject d;
    public final H7 e;
    public final JSONArray f;
    public P7 g;
    public final HashMap h;
    public final HashMap i;
    public final HashMap j;
    public final HashMap k;
    public C5878jd l;
    public final AdConfig m;
    public final C5810f5 n;
    public final int o;
    public final O7 p;
    public boolean q;
    public C5814f9 r;
    public final boolean s;
    public final Map t;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public P7(int i2, JSONObject jSONObject, AdConfig adConfig, HashMap hashMap, C5878jd jdVar, C5810f5 f5Var) {
        this(i2, jSONObject, (P7) null, false, adConfig, hashMap, jdVar, f5Var);
        C8255OooO0o0.OooOOO0(jSONObject, "pubContent");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
    }

    public static int a(int i2) {
        return (int) (N3.b() * ((float) i2));
    }

    public final H7 b(int i2) {
        H7 h7 = this.e;
        if (h7 != null) {
            int i3 = 0;
            int i4 = 0;
            while (i4 < h7.B) {
                try {
                    int i5 = i4 + 1;
                    D7 d7 = (D7) h7.A.get(i4);
                    C8255OooO0o0.OooOO0(d7);
                    if (C8337OooOOo0.o00Oo0(d7.f4341b, "card_scrollable", true)) {
                        H7 h72 = d7 instanceof H7 ? (H7) d7 : null;
                        if (h72 != null) {
                            i3 = h72.B;
                        }
                        if (i2 >= i3) {
                            return null;
                        }
                        D7 d72 = (h72 == null || i2 < 0 || i2 >= h72.B) ? null : (D7) h72.A.get(i2);
                        if (d72 instanceof H7) {
                            return (H7) d72;
                        }
                        return null;
                    }
                    i4 = i5;
                } catch (IndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            }
        }
        return null;
    }

    public final ArrayList c() {
        HashMap hashMap = this.i;
        return new ArrayList(hashMap != null ? hashMap.keySet() : null);
    }

    public final int d() {
        H7<D7> h7 = this.e;
        if (h7 == null) {
            return 0;
        }
        for (D7 d7 : h7) {
            if (C8337OooOOo0.o00Oo0(d7.f4341b, "card_scrollable", true)) {
                if (d7 instanceof H7) {
                    return ((H7) d7).B;
                }
                return 0;
            }
        }
        return 0;
    }

    public final JSONObject e() {
        try {
            JSONArray jSONArray = this.f;
            if (jSONArray != null) {
                return jSONArray.getJSONObject(0);
            }
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting Pages - ")));
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        r2 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f() {
        /*
            r6 = this;
            com.inmobi.media.H7 r0 = r6.e
            java.lang.String r1 = "P7"
            if (r0 != 0) goto L_0x0012
            com.inmobi.media.f5 r0 = r6.n
            if (r0 == 0) goto L_0x005b
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "Invalid Data Model: No Root Container"
            r0.b(r1, r2)
            goto L_0x005b
        L_0x0012:
            java.util.Iterator r0 = r0.iterator()
        L_0x0016:
            r2 = r0
            com.inmobi.media.G7 r2 = (com.inmobi.media.G7) r2
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0037
            java.lang.Object r2 = r2.next()
            com.inmobi.media.D7 r2 = (com.inmobi.media.D7) r2
            java.lang.String r3 = r2.f4341b
            java.lang.String r4 = "card_scrollable"
            r5 = 1
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r3, r4, r5)
            if (r3 == 0) goto L_0x0016
            boolean r0 = r2 instanceof com.inmobi.media.H7
            if (r0 == 0) goto L_0x0037
            com.inmobi.media.H7 r2 = (com.inmobi.media.H7) r2
            goto L_0x0038
        L_0x0037:
            r2 = 0
        L_0x0038:
            if (r2 != 0) goto L_0x004a
            com.inmobi.media.f5 r0 = r6.n
            if (r0 == 0) goto L_0x0045
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "No Card Scrollable in the data model"
            r0.b(r1, r2)
        L_0x0045:
            boolean r0 = r6.g()
            goto L_0x0061
        L_0x004a:
            int r0 = r6.d()
            if (r0 > 0) goto L_0x005d
            com.inmobi.media.f5 r0 = r6.n
            if (r0 == 0) goto L_0x005b
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "Invalid Data Model: No Cards in Card Scrollable"
            r0.b(r1, r2)
        L_0x005b:
            r0 = 0
            goto L_0x0061
        L_0x005d:
            boolean r0 = r6.g()
        L_0x0061:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.f():boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g() {
        /*
            r7 = this;
            java.lang.String r0 = "VIDEO"
            java.util.List r0 = r7.n((java.lang.String) r0)
            r1 = 1
            if (r0 == 0) goto L_0x00b1
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x0011
            goto L_0x00b1
        L_0x0011:
            java.util.Iterator r0 = r0.iterator()
        L_0x0015:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00b1
            java.lang.Object r2 = r0.next()
            com.inmobi.media.D7 r2 = (com.inmobi.media.D7) r2
            java.lang.String r3 = r2.a
            int r3 = r3.length()
            java.lang.String r4 = "P7"
            if (r3 != 0) goto L_0x0036
            com.inmobi.media.f5 r3 = r7.n
            if (r3 == 0) goto L_0x0036
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r5 = "Video asset has invalid ID! CTA link resolution may not work"
            r3.b(r4, r5)
        L_0x0036:
            boolean r3 = r2 instanceof com.inmobi.media.C8
            r5 = 0
            if (r3 == 0) goto L_0x003e
            com.inmobi.media.C8 r2 = (com.inmobi.media.C8) r2
            goto L_0x003f
        L_0x003e:
            r2 = r5
        L_0x003f:
            if (r2 == 0) goto L_0x0046
            com.inmobi.media.kd r3 = r2.d()
            goto L_0x0047
        L_0x0046:
            r3 = r5
        L_0x0047:
            r6 = 0
            if (r3 != 0) goto L_0x0056
            com.inmobi.media.f5 r0 = r7.n
            if (r0 == 0) goto L_0x0055
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "No Vast XML. Discarding DataModel"
            r0.b(r4, r1)
        L_0x0055:
            return r6
        L_0x0056:
            com.inmobi.media.kd r3 = r2.d()
            if (r3 == 0) goto L_0x0061
            com.inmobi.media.jd r3 = (com.inmobi.media.C5878jd) r3
            java.util.ArrayList r3 = r3.e
            goto L_0x0062
        L_0x0061:
            r3 = r5
        L_0x0062:
            if (r3 == 0) goto L_0x00a5
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x006b
            goto L_0x00a5
        L_0x006b:
            com.inmobi.media.kd r3 = r2.d()
            if (r3 == 0) goto L_0x0078
            com.inmobi.media.jd r3 = (com.inmobi.media.C5878jd) r3
            java.lang.String r3 = r3.b()
            goto L_0x0079
        L_0x0078:
            r3 = r5
        L_0x0079:
            if (r3 == 0) goto L_0x0081
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0015
        L_0x0081:
            com.inmobi.media.f5 r0 = r7.n
            if (r0 == 0) goto L_0x008c
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "Invalid Media URL.Discarding the model"
            r0.b(r4, r1)
        L_0x008c:
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "[ERRORCODE]"
            java.lang.String r3 = "403"
            r0.<init>(r1, r3)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0}
            java.util.HashMap r0 = kotlin.collections.HISPj7KHQ7.cWbN6pumKk(r0)
            com.inmobi.media.f5 r1 = r7.n
            java.lang.String r3 = "error"
            r2.a((java.lang.String) r3, (java.util.HashMap) r0, (com.inmobi.media.C5902l7) r5, (com.inmobi.media.C5810f5) r1)
            return r6
        L_0x00a5:
            com.inmobi.media.f5 r0 = r7.n
            if (r0 == 0) goto L_0x00b0
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "No Media files. Discarding DataModel"
            r0.b(r4, r1)
        L_0x00b0:
            return r6
        L_0x00b1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.g():boolean");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:21|22|23|24|(1:26)|27|(1:29)|30) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0091 */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0095 A[Catch:{ JSONException -> 0x00de }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r11 = this;
            java.lang.String r0 = "openMode"
            java.lang.String r1 = "P7"
            java.lang.String r2 = "passThroughJson"
            org.json.JSONObject r3 = r11.a     // Catch:{ JSONException -> 0x00de }
            if (r3 != 0) goto L_0x001e
            com.inmobi.media.O7 r0 = r11.p     // Catch:{ JSONException -> 0x00de }
            if (r0 != 0) goto L_0x000f
            goto L_0x001d
        L_0x000f:
            com.inmobi.media.D7 r8 = new com.inmobi.media.D7     // Catch:{ JSONException -> 0x00de }
            r6 = 0
            r7 = 31
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r8
            r2.<init>((java.lang.String) r3, (java.lang.String) r4, (java.lang.String) r5, (com.inmobi.media.E7) r6, (int) r7)     // Catch:{ JSONException -> 0x00de }
            r0.c = r8     // Catch:{ JSONException -> 0x00de }
        L_0x001d:
            return
        L_0x001e:
            boolean r4 = r3.isNull(r2)     // Catch:{ JSONException -> 0x00de }
            if (r4 != 0) goto L_0x002f
            com.inmobi.media.O7 r4 = r11.p     // Catch:{ JSONException -> 0x00de }
            if (r4 != 0) goto L_0x0029
            goto L_0x002f
        L_0x0029:
            org.json.JSONObject r2 = r3.getJSONObject(r2)     // Catch:{ JSONException -> 0x00de }
            r4.a = r2     // Catch:{ JSONException -> 0x00de }
        L_0x002f:
            java.lang.String r2 = "adContent"
            org.json.JSONObject r2 = r3.optJSONObject(r2)     // Catch:{ JSONException -> 0x00de }
            if (r2 == 0) goto L_0x0079
            com.inmobi.media.O7 r4 = r11.p     // Catch:{ JSONException -> 0x00de }
            if (r4 == 0) goto L_0x0079
            com.inmobi.media.N7 r4 = r4.f4398b     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "title"
            r6 = 0
            java.lang.String r5 = r2.optString(r5, r6)     // Catch:{ JSONException -> 0x00de }
            r4.a = r5     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "description"
            java.lang.String r5 = r2.optString(r5, r6)     // Catch:{ JSONException -> 0x00de }
            r4.f4392b = r5     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "ctaText"
            java.lang.String r5 = r2.optString(r5, r6)     // Catch:{ JSONException -> 0x00de }
            r4.d = r5     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "iconUrl"
            java.lang.String r5 = r2.optString(r5, r6)     // Catch:{ JSONException -> 0x00de }
            r4.c = r5     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "rating"
            r7 = 0
            long r7 = r2.optLong(r5, r7)     // Catch:{ JSONException -> 0x00de }
            float r5 = (float) r7     // Catch:{ JSONException -> 0x00de }
            r4.e = r5     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "landingPageUrl"
            java.lang.String r5 = r2.optString(r5, r6)     // Catch:{ JSONException -> 0x00de }
            r4.f = r5     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "isApp"
            boolean r2 = r2.optBoolean(r5)     // Catch:{ JSONException -> 0x00de }
            r4.g = r2     // Catch:{ JSONException -> 0x00de }
        L_0x0079:
            com.inmobi.media.D7 r2 = new com.inmobi.media.D7     // Catch:{ JSONException -> 0x00de }
            r9 = 0
            r10 = 31
            r6 = 0
            r7 = 0
            r8 = 0
            r5 = r2
            r5.<init>((java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (com.inmobi.media.E7) r9, (int) r10)     // Catch:{ JSONException -> 0x00de }
            java.lang.String r4 = "onClick"
            org.json.JSONObject r4 = r3.optJSONObject(r4)     // Catch:{ JSONException -> 0x00de }
            if (r4 == 0) goto L_0x00cb
            r11.a((com.inmobi.media.D7) r2, (org.json.JSONObject) r4)     // Catch:{ JSONException -> 0x0091 }
            goto L_0x009c
        L_0x0091:
            com.inmobi.media.f5 r5 = r11.n     // Catch:{ JSONException -> 0x00de }
            if (r5 == 0) goto L_0x009c
            java.lang.String r6 = "JSONException in parsing click params for publisher CTA"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x00de }
            r5.b(r1, r6)     // Catch:{ JSONException -> 0x00de }
        L_0x009c:
            boolean r5 = r4.isNull(r0)     // Catch:{ JSONException -> 0x00de }
            if (r5 != 0) goto L_0x00c2
            java.lang.String r0 = r4.getString(r0)     // Catch:{ JSONException -> 0x00de }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ JSONException -> 0x00de }
            java.lang.String r0 = b((java.lang.String) r0)     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "<set-?>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r5)     // Catch:{ JSONException -> 0x00de }
            r2.g = r0     // Catch:{ JSONException -> 0x00de }
            java.lang.String r0 = "fallbackUrl"
            java.lang.String r0 = r4.optString(r0)     // Catch:{ JSONException -> 0x00de }
            java.lang.String r5 = "optString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ JSONException -> 0x00de }
            r2.a((java.lang.String) r0)     // Catch:{ JSONException -> 0x00de }
        L_0x00c2:
            java.lang.String r0 = "supportLockScreen"
            r5 = 0
            boolean r0 = r4.optBoolean(r0, r5)     // Catch:{ JSONException -> 0x00de }
            r2.i = r0     // Catch:{ JSONException -> 0x00de }
        L_0x00cb:
            java.util.ArrayList r0 = r11.j((org.json.JSONObject) r3)     // Catch:{ JSONException -> 0x00de }
            if (r0 == 0) goto L_0x00d6
            java.util.ArrayList r3 = r2.s     // Catch:{ JSONException -> 0x00de }
            r3.addAll(r0)     // Catch:{ JSONException -> 0x00de }
        L_0x00d6:
            com.inmobi.media.O7 r0 = r11.p     // Catch:{ JSONException -> 0x00de }
            if (r0 != 0) goto L_0x00db
            goto L_0x00e9
        L_0x00db:
            r0.c = r2     // Catch:{ JSONException -> 0x00de }
            goto L_0x00e9
        L_0x00de:
            com.inmobi.media.f5 r0 = r11.n
            if (r0 == 0) goto L_0x00e9
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r2 = "Exception in getting publisher values from JSON"
            r0.b(r1, r2)
        L_0x00e9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.h():void");
    }

    public final JSONObject i(JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            JSONObject jSONObject3 = null;
            JSONObject jSONObject4 = jSONObject.isNull("assetStyle") ? null : jSONObject.getJSONObject("assetStyle");
            if (jSONObject4 != null) {
                return jSONObject4;
            }
            if (jSONObject.isNull("assetStyleRef")) {
                jSONObject2 = new JSONObject();
            } else {
                String string = jSONObject.getString("assetStyleRef");
                JSONObject jSONObject5 = this.d;
                if (jSONObject5 != null) {
                    jSONObject3 = jSONObject5.optJSONObject(string);
                }
                if (jSONObject3 != null) {
                    return jSONObject3;
                }
                jSONObject2 = new JSONObject();
            }
            return jSONObject2;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetStyle - ")));
            }
            return new JSONObject();
        }
    }

    public final ArrayList j(JSONObject jSONObject) {
        if (jSONObject.isNull("trackers")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("trackers");
            C8255OooO0o0.OooOO0(jSONArray);
            if (C6083y2.a(jSONArray)) {
                return arrayList;
            }
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (!jSONObject2.isNull("trackerType")) {
                    String string = jSONObject2.getString("trackerType");
                    C8255OooO0o0.OooOO0(string);
                    if ("url_ping".equals(k(string))) {
                        int optInt = jSONObject2.optInt("eventId", 0);
                        if (!jSONObject2.isNull("uiEvent")) {
                            String string2 = jSONObject2.getString("uiEvent");
                            C8255OooO0o0.OooOO0(string2);
                            String g2 = g(string2);
                            if (!"unknown".equals(g2)) {
                                if (!"OMID_VIEWABILITY".equals(g2)) {
                                    C6033u8 a2 = a(optInt, g2, jSONObject2);
                                    if (a2 != null) {
                                        arrayList.add(a2);
                                    }
                                } else {
                                    arrayList.addAll(o(jSONObject2));
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetTrackers - ")));
            }
        }
    }

    public final String k(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetType");
            C8255OooO0o0.OooOO0(string);
            return string;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetType - ")));
            }
            return "";
        }
    }

    public final String l(JSONObject jSONObject) {
        try {
            if (!C8337OooOOo0.o00Oo0(k(jSONObject), "ICON", true) && !C8337OooOOo0.o00Oo0(k(jSONObject), ShareConstants.IMAGE_URL, true)) {
                if (!C8337OooOOo0.o00Oo0(k(jSONObject), "GIF", true)) {
                    return "";
                }
            }
            String string = jSONObject.getJSONArray("assetValue").getString(0);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            if (string.length() <= 0) {
                return "";
            }
            String string2 = jSONObject.getJSONArray("assetValue").getString(0);
            C8255OooO0o0.OooOO0o(string2, "getString(...)");
            return string2;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var == null) {
                return "";
            }
            ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetUrl - ")));
            return "";
        }
    }

    public final D7 m(String str) {
        HashMap hashMap;
        D7 d7;
        if (str == null || str.length() == 0) {
            return null;
        }
        HashMap hashMap2 = this.j;
        if (hashMap2 != null && (d7 = (D7) hashMap2.get(str)) != null) {
            return d7;
        }
        P7 p7 = this.g;
        if (p7 == null || (hashMap = p7.j) == null) {
            return null;
        }
        return (D7) hashMap.get(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r2 = (java.util.ArrayList) r0.get(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List n(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "assetType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.util.HashMap r0 = r1.i
            if (r0 == 0) goto L_0x0012
            java.lang.Object r2 = r0.get(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L_0x0012
            goto L_0x0014
        L_0x0012:
            kotlin.collections.EmptyList r2 = kotlin.collections.EmptyList.INSTANCE
        L_0x0014:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.n(java.lang.String):java.util.List");
    }

    public final ArrayList o(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            HashMap hashMap = new HashMap();
            if (!jSONObject.isNull("macros")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("macros");
                Iterator<String> keys = jSONObject2.keys();
                C8255OooO0o0.OooOO0(keys);
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject2.getString(next);
                    C8255OooO0o0.OooOO0(next);
                    C8255OooO0o0.OooOO0(string);
                    hashMap.put(next, string);
                }
            }
            JSONArray jSONArray = jSONObject.getJSONArray("adVerifications");
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                if (!jSONObject3.isNull("url")) {
                    String optString = jSONObject3.optString("vendor");
                    String optString2 = jSONObject3.optString("verificationParams");
                    String string2 = jSONObject3.getString("url");
                    C8255OooO0o0.OooOO0(optString);
                    C8255OooO0o0.OooOO0(string2);
                    arrayList.add(new A9(optString, optString2, string2, hashMap));
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(new C6033u8("", 0, "OMID_VIEWABILITY", hashMap));
            }
        } catch (Exception e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", Ed.a(e2, C5871j6.a("P7", "TAG", "Failed to parse OMID tracker : ")));
            }
        }
        return arrayList;
    }

    public final String p(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("dataType");
            C8255OooO0o0.OooOO0(string);
            return string;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting webViewAssetValue - ")));
            }
            return "";
        }
    }

    public final C5948o8 q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        long optLong = jSONObject.optLong(Constants.PATH_TYPE_ABSOLUTE);
        long optLong2 = jSONObject.optLong("percentage");
        String optString = jSONObject.optString("reference");
        C8255OooO0o0.OooOO0(optString);
        return new C5948o8(optLong, optLong2, optString, this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public P7(int i2, JSONObject jSONObject, P7 p7, boolean z, AdConfig adConfig, C5810f5 f5Var) {
        this(i2, jSONObject, p7, z, adConfig, p7.t, (C5878jd) null, f5Var);
        C8255OooO0o0.OooOOO0(jSONObject, "pubContent");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
    }

    public final D7 a(P7 p7, D7 d7) {
        Object obj = d7.e;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        String[] strArr = (String[]) new Regex("\\|").split(str, 0).toArray(new String[0]);
        D7 m2 = p7.m(strArr[0]);
        if (m2 == null) {
            P7 p72 = p7.g;
            if (p72 == null) {
                return null;
            }
            return a(p72, d7);
        } else if (m2.equals(d7)) {
            return null;
        } else {
            if (strArr.length == 1) {
                m2.l = 1;
                return m2;
            }
            m2.l = M7.a(strArr[1]);
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("P7", C2371HISPj7KHQ7.OooO0oO(C5871j6.a("P7", "TAG", "Referenced asset ( "), m2.f4341b, " )"));
            }
            return m2;
        }
    }

    public final JSONObject c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            if (jSONObject.isNull("display")) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = jSONObject.getJSONObject("display");
            }
            C8255OooO0o0.OooOO0(jSONObject2);
            return jSONObject2;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetDisplayOnProperties - ")));
            }
            return new JSONObject();
        }
    }

    public final JSONArray m(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            C8255OooO0o0.OooOO0o(jSONArray, "getJSONArray(...)");
            return jSONArray;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetValue - ")));
            }
            return new JSONArray();
        }
    }

    public final String n(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("valueType");
            C8255OooO0o0.OooOO0(string);
            return string;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetValueType - ")));
            }
            return "";
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:64|65|(1:67)|68) */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r10 = r3.n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x014f, code lost:
        if (r10 != null) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0151, code lost:
        ((com.inmobi.media.C5825g5) r10).b("P7", "ArrayIndexOutOfBoundsException in getting media duration");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0158, code lost:
        r10 = 0;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:64:0x014d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public P7(int r4, org.json.JSONObject r5, com.inmobi.media.P7 r6, boolean r7, com.inmobi.commons.core.configs.AdConfig r8, java.util.Map r9, com.inmobi.media.C5878jd r10, com.inmobi.media.C5810f5 r11) {
        /*
            r3 = this;
            java.lang.String r0 = "orientation"
            java.lang.String r1 = "P7"
            java.lang.String r2 = "rewards"
            r3.<init>()
            r3.o = r4
            r3.g = r6
            r3.m = r8
            r3.a = r5
            r4 = 0
            r3.f4404b = r4
            r3.c = r4
            r3.l = r10
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r3.j = r6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r3.k = r6
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r3.i = r8
            com.inmobi.media.O7 r8 = new com.inmobi.media.O7
            r8.<init>()
            r3.p = r8
            r3.s = r7
            r3.t = r9
            r3.n = r11
            java.lang.String r7 = "styleRefs"
            org.json.JSONObject r7 = r5.optJSONObject(r7)     // Catch:{ JSONException -> 0x0083 }
            r3.d = r7     // Catch:{ JSONException -> 0x0083 }
            boolean r7 = r5.isNull(r0)     // Catch:{ JSONException -> 0x0083 }
            if (r7 == 0) goto L_0x004a
            r7 = r4
            goto L_0x0057
        L_0x004a:
            java.lang.String r7 = r5.getString(r0)     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r8 = "getString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)     // Catch:{ JSONException -> 0x0083 }
            byte r7 = h((java.lang.String) r7)     // Catch:{ JSONException -> 0x0083 }
        L_0x0057:
            r3.f4404b = r7     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r7 = "shouldAutoOpenLandingPage"
            r8 = 1
            boolean r7 = r5.optBoolean(r7, r8)     // Catch:{ JSONException -> 0x0083 }
            r3.q = r7     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r7 = "disableBackButton"
            boolean r7 = r5.optBoolean(r7)     // Catch:{ JSONException -> 0x0083 }
            r3.c = r7     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r7 = "rootContainer"
            org.json.JSONObject r7 = r5.getJSONObject(r7)     // Catch:{ JSONException -> 0x0083 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r8 = "CONTAINER"
            java.lang.String r9 = "/rootContainer"
            com.inmobi.media.D7 r7 = r3.a((org.json.JSONObject) r7, (java.lang.String) r8, (java.lang.String) r9)     // Catch:{ JSONException -> 0x0083 }
            boolean r8 = r7 instanceof com.inmobi.media.H7     // Catch:{ JSONException -> 0x0083 }
            r9 = 0
            if (r8 == 0) goto L_0x0086
            com.inmobi.media.H7 r7 = (com.inmobi.media.H7) r7     // Catch:{ JSONException -> 0x0083 }
            goto L_0x0087
        L_0x0083:
            r4 = move-exception
            goto L_0x0187
        L_0x0086:
            r7 = r9
        L_0x0087:
            r3.e = r7     // Catch:{ JSONException -> 0x0083 }
            r3.h()     // Catch:{ JSONException -> 0x0083 }
            boolean r7 = r5.has(r2)     // Catch:{ JSONException -> 0x0083 }
            if (r7 == 0) goto L_0x0099
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ JSONException -> 0x0083 }
            r7.<init>()     // Catch:{ JSONException -> 0x0083 }
            r3.h = r7     // Catch:{ JSONException -> 0x0083 }
        L_0x0099:
            com.inmobi.media.f r7 = com.inmobi.media.C5834h.Companion     // Catch:{ JSONException -> 0x0083 }
            r7.getClass()     // Catch:{ JSONException -> 0x0083 }
            boolean r7 = r5.has(r2)     // Catch:{ JSONException -> 0x0083 }
            if (r7 == 0) goto L_0x00cd
            java.util.HashMap r7 = new java.util.HashMap     // Catch:{ JSONException -> 0x0083 }
            r7.<init>()     // Catch:{ JSONException -> 0x0083 }
            org.json.JSONObject r8 = r5.optJSONObject(r2)     // Catch:{ JSONException -> 0x0083 }
            if (r8 == 0) goto L_0x00ce
            java.util.Iterator r10 = r8.keys()     // Catch:{ JSONException -> 0x0083 }
        L_0x00b3:
            boolean r11 = r10.hasNext()     // Catch:{ JSONException -> 0x0083 }
            if (r11 == 0) goto L_0x00ce
            java.lang.Object r11 = r10.next()     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r0 = r8.getString(r11)     // Catch:{ JSONException -> 0x0083 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)     // Catch:{ JSONException -> 0x0083 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ JSONException -> 0x0083 }
            r7.put(r11, r0)     // Catch:{ JSONException -> 0x0083 }
            goto L_0x00b3
        L_0x00cd:
            r7 = r9
        L_0x00ce:
            if (r7 == 0) goto L_0x00d7
            java.util.HashMap r8 = r3.h     // Catch:{ JSONException -> 0x0083 }
            if (r8 == 0) goto L_0x00d7
            r8.putAll(r7)     // Catch:{ JSONException -> 0x0083 }
        L_0x00d7:
            r3.a()     // Catch:{ JSONException -> 0x0083 }
            r3.b()     // Catch:{ JSONException -> 0x0083 }
            java.util.Set r6 = r6.entrySet()     // Catch:{ JSONException -> 0x0083 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ JSONException -> 0x0083 }
        L_0x00e5:
            boolean r7 = r6.hasNext()     // Catch:{ JSONException -> 0x0083 }
            if (r7 == 0) goto L_0x0177
            java.lang.Object r7 = r6.next()     // Catch:{ JSONException -> 0x0083 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ JSONException -> 0x0083 }
            java.util.HashMap r8 = r3.j     // Catch:{ JSONException -> 0x0083 }
            if (r8 == 0) goto L_0x00e5
            java.lang.Object r10 = r7.getKey()     // Catch:{ JSONException -> 0x0083 }
            java.lang.Object r8 = r8.get(r10)     // Catch:{ JSONException -> 0x0083 }
            com.inmobi.media.D7 r8 = (com.inmobi.media.D7) r8     // Catch:{ JSONException -> 0x0083 }
            if (r8 != 0) goto L_0x0102
            goto L_0x00e5
        L_0x0102:
            byte r10 = r8.m     // Catch:{ JSONException -> 0x0083 }
            r11 = 4
            if (r11 != r10) goto L_0x00e5
            int r10 = r8.n     // Catch:{ JSONException -> 0x0083 }
            r11 = -1
            if (r10 != r11) goto L_0x0110
            int r10 = r8.o     // Catch:{ JSONException -> 0x0083 }
            if (r10 == r11) goto L_0x00e5
        L_0x0110:
            java.util.HashMap r10 = r3.j     // Catch:{ JSONException -> 0x0083 }
            if (r10 == 0) goto L_0x00e5
            java.lang.Object r7 = r7.getValue()     // Catch:{ JSONException -> 0x0083 }
            java.lang.Object r7 = r10.get(r7)     // Catch:{ JSONException -> 0x0083 }
            com.inmobi.media.D7 r7 = (com.inmobi.media.D7) r7     // Catch:{ JSONException -> 0x0083 }
            if (r7 != 0) goto L_0x0121
            goto L_0x00e5
        L_0x0121:
            java.lang.String r10 = "VIDEO"
            java.lang.String r11 = r7.c     // Catch:{ JSONException -> 0x0083 }
            boolean r10 = r10.equals(r11)     // Catch:{ JSONException -> 0x0083 }
            if (r10 == 0) goto L_0x00e5
            boolean r10 = r7 instanceof com.inmobi.media.C8     // Catch:{ JSONException -> 0x0083 }
            if (r10 == 0) goto L_0x0133
            r10 = r7
            com.inmobi.media.C8 r10 = (com.inmobi.media.C8) r10     // Catch:{ JSONException -> 0x0083 }
            goto L_0x0134
        L_0x0133:
            r10 = r9
        L_0x0134:
            if (r10 == 0) goto L_0x00e5
            com.inmobi.media.kd r10 = r10.d()     // Catch:{ JSONException -> 0x0083 }
            if (r10 != 0) goto L_0x013d
            goto L_0x00e5
        L_0x013d:
            boolean r11 = r10 instanceof com.inmobi.media.C5878jd     // Catch:{ JSONException -> 0x0083 }
            if (r11 == 0) goto L_0x0144
            com.inmobi.media.jd r10 = (com.inmobi.media.C5878jd) r10     // Catch:{ JSONException -> 0x0083 }
            goto L_0x0145
        L_0x0144:
            r10 = r9
        L_0x0145:
            if (r10 != 0) goto L_0x0148
            goto L_0x00e5
        L_0x0148:
            int r10 = r10.a()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x014d }
            goto L_0x0159
        L_0x014d:
            com.inmobi.media.f5 r10 = r3.n     // Catch:{ JSONException -> 0x0083 }
            if (r10 == 0) goto L_0x0158
            java.lang.String r11 = "ArrayIndexOutOfBoundsException in getting media duration"
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10     // Catch:{ JSONException -> 0x0083 }
            r10.b(r1, r11)     // Catch:{ JSONException -> 0x0083 }
        L_0x0158:
            r10 = r4
        L_0x0159:
            if (r10 != 0) goto L_0x015e
            r8.n = r4     // Catch:{ JSONException -> 0x0083 }
            goto L_0x016e
        L_0x015e:
            int r11 = r8.n     // Catch:{ JSONException -> 0x0083 }
            int r11 = a((int) r11, (int) r10)     // Catch:{ JSONException -> 0x0083 }
            r8.n = r11     // Catch:{ JSONException -> 0x0083 }
            int r11 = r8.o     // Catch:{ JSONException -> 0x0083 }
            int r10 = a((int) r11, (int) r10)     // Catch:{ JSONException -> 0x0083 }
            r8.o = r10     // Catch:{ JSONException -> 0x0083 }
        L_0x016e:
            com.inmobi.media.C8 r7 = (com.inmobi.media.C8) r7     // Catch:{ JSONException -> 0x0083 }
            java.util.ArrayList r7 = r7.y     // Catch:{ JSONException -> 0x0083 }
            r7.add(r8)     // Catch:{ JSONException -> 0x0083 }
            goto L_0x00e5
        L_0x0177:
            java.lang.String r4 = "pages"
            org.json.JSONArray r4 = r5.optJSONArray(r4)     // Catch:{ JSONException -> 0x0083 }
            if (r4 != 0) goto L_0x0184
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0083 }
            r4.<init>()     // Catch:{ JSONException -> 0x0083 }
        L_0x0184:
            r3.f = r4     // Catch:{ JSONException -> 0x0083 }
            goto L_0x019c
        L_0x0187:
            com.inmobi.media.f5 r5 = r3.n
            if (r5 == 0) goto L_0x019c
            java.lang.String r6 = "TAG"
            java.lang.String r7 = "Exception while getting pagesArray - "
            java.lang.StringBuilder r6 = com.inmobi.media.C5871j6.a(r1, r6, r7)
            java.lang.String r4 = com.inmobi.media.D0.a(r4, r6)
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5
            r5.b(r1, r4)
        L_0x019c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.<init>(int, org.json.JSONObject, com.inmobi.media.P7, boolean, com.inmobi.commons.core.configs.AdConfig, java.util.Map, com.inmobi.media.jd, com.inmobi.media.f5):void");
    }

    public final byte e(JSONObject jSONObject) {
        try {
            JSONObject c2 = c(jSONObject);
            if (c2.isNull("type")) {
                return 2;
            }
            String string = c2.getString("type");
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            return f(string);
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetDisplay - ")));
            }
        }
    }

    public final String d(JSONObject jSONObject) {
        String str;
        try {
            JSONObject c2 = c(jSONObject);
            if (c2.isNull("reference")) {
                str = "";
            } else {
                str = c2.getString("reference");
            }
            C8255OooO0o0.OooOO0(str);
            return str;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var == null) {
                return "";
            }
            ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetDisplayOnReference - ")));
            return "";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String k(java.lang.String r7) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r7 = r7.toUpperCase(r0)
            java.lang.String r0 = "this as java.lang.String).toUpperCase(locale)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r0)
            int r0 = r7.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
            r4 = r3
        L_0x0019:
            if (r3 > r0) goto L_0x003e
            if (r4 != 0) goto L_0x001f
            r5 = r3
            goto L_0x0020
        L_0x001f:
            r5 = r0
        L_0x0020:
            char r5 = r7.charAt(r5)
            r6 = 32
            int r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r5, r6)
            if (r5 > 0) goto L_0x002e
            r5 = r1
            goto L_0x002f
        L_0x002e:
            r5 = r2
        L_0x002f:
            if (r4 != 0) goto L_0x0038
            if (r5 != 0) goto L_0x0035
            r4 = r1
            goto L_0x0019
        L_0x0035:
            int r3 = r3 + 1
            goto L_0x0019
        L_0x0038:
            if (r5 != 0) goto L_0x003b
            goto L_0x003e
        L_0x003b:
            int r0 = r0 + -1
            goto L_0x0019
        L_0x003e:
            java.lang.String r7 = com.inmobi.media.C5857i7.a(r0, r1, r7, r3)
            int r0 = r7.hashCode()
            r1 = -1430070305(0xffffffffaac2dbdf, float:-3.461389E-13)
            if (r0 == r1) goto L_0x006e
            r1 = -158113182(0xfffffffff6936262, float:-1.4946545E33)
            if (r0 == r1) goto L_0x0062
            r1 = 1110926088(0x42376308, float:45.84671)
            if (r0 == r1) goto L_0x0056
            goto L_0x0076
        L_0x0056:
            java.lang.String r0 = "URL_WEBVIEW_PING"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x005f
            goto L_0x0076
        L_0x005f:
            java.lang.String r7 = "webview_ping"
            goto L_0x007b
        L_0x0062:
            java.lang.String r0 = "URL_PING"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x006b
            goto L_0x0076
        L_0x006b:
            java.lang.String r7 = "url_ping"
            goto L_0x007b
        L_0x006e:
            java.lang.String r0 = "HTML_SCRIPT"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0079
        L_0x0076:
            java.lang.String r7 = "unknown"
            goto L_0x007b
        L_0x0079:
            java.lang.String r7 = "html_script"
        L_0x007b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.k(java.lang.String):java.lang.String");
    }

    public static String c(String str) {
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int length = OooO0o.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(OooO0o.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, OooO0o, i2);
        switch (a2.hashCode()) {
            case -938102371:
                if (!a2.equals("rating")) {
                    return "CONTAINER";
                }
                return "RATING";
            case -410956671:
                boolean equals = a2.equals("container");
                return "CONTAINER";
            case 98832:
                if (!a2.equals("cta")) {
                    return "CONTAINER";
                }
                return "CTA";
            case 102340:
                if (!a2.equals("gif")) {
                    return "CONTAINER";
                }
                return "GIF";
            case 3226745:
                if (!a2.equals("icon")) {
                    return "CONTAINER";
                }
                return "ICON";
            case 3556653:
                if (!a2.equals("text")) {
                    return "CONTAINER";
                }
                return "TEXT";
            case 100313435:
                if (!a2.equals("image")) {
                    return "CONTAINER";
                }
                return ShareConstants.IMAGE_URL;
            case 110364485:
                if (!a2.equals("timer")) {
                    return "CONTAINER";
                }
                return "TIMER";
            case 112202875:
                if (!a2.equals("video")) {
                    return "CONTAINER";
                }
                return ShareConstants.VIDEO_URL;
            case 1224424441:
                if (!a2.equals(d9.h.K)) {
                    return "CONTAINER";
                }
                return "WEBVIEW";
            default:
                return "CONTAINER";
        }
    }

    public static byte i(String str) {
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, str, i2);
        if (!C8255OooO0o0.OooO0o(a2, "paged") && C8255OooO0o0.OooO0o(a2, "free")) {
            return 1;
        }
        return 0;
    }

    public static byte l(String str) {
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, str, i2);
        if (!C8255OooO0o0.OooO0o(a2, Constants.PATH_TYPE_ABSOLUTE) && C8255OooO0o0.OooO0o(a2, "reference")) {
            return 1;
        }
        return 0;
    }

    public final String f(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetId");
            C8255OooO0o0.OooOO0(string);
            return string;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetId - ")));
            }
            return String.valueOf(jSONObject.hashCode());
        }
    }

    public static String e(String str) {
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int length = OooO0o.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(OooO0o.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, OooO0o, i2);
        if (!C8255OooO0o0.OooO0o(a2, "none") && C8255OooO0o0.OooO0o(a2, "line")) {
            return "line";
        }
        return "none";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e7, code lost:
        if (android.webkit.URLUtil.isValidUrl(r8) != false) goto L_0x0100;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0154  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r15 = this;
            java.lang.String r0 = "WEBVIEW"
            java.util.List r0 = r15.n((java.lang.String) r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x018e
            java.lang.Object r1 = r0.next()
            com.inmobi.media.D7 r1 = (com.inmobi.media.D7) r1
            boolean r2 = r1 instanceof com.inmobi.media.C5814f9
            r3 = 0
            if (r2 == 0) goto L_0x001f
            r2 = r1
            com.inmobi.media.f9 r2 = (com.inmobi.media.C5814f9) r2
            goto L_0x0020
        L_0x001f:
            r2 = r3
        L_0x0020:
            if (r2 != 0) goto L_0x0023
            goto L_0x000a
        L_0x0023:
            java.lang.String r4 = r2.y
            java.lang.String r5 = "URL"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L_0x000a
            java.lang.String r4 = r2.y
            java.lang.String r5 = "HTML"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x0038
            goto L_0x000a
        L_0x0038:
            com.inmobi.media.D7 r4 = r15.a((com.inmobi.media.P7) r15, (com.inmobi.media.D7) r1)
            java.lang.String r5 = "TAG"
            java.lang.String r6 = "P7"
            if (r4 != 0) goto L_0x005a
            com.inmobi.media.f5 r2 = r15.n
            if (r2 == 0) goto L_0x000a
            java.lang.String r3 = "Could not find referenced asset for asset ("
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r6, r5, r3)
            java.lang.String r1 = r1.f4341b
            r4 = 41
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.OooO0OO(r3, r1, r4)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.b(r6, r1)
            goto L_0x000a
        L_0x005a:
            java.lang.String r7 = r4.c
            java.lang.String r8 = r1.c
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x0069
            java.lang.Object r2 = r4.e
            r1.e = r2
            goto L_0x000a
        L_0x0069:
            java.lang.String r7 = r4.c
            java.lang.String r8 = "VIDEO"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x000a
            byte r7 = r4.l
            r8 = 2
            if (r8 != r7) goto L_0x0181
            boolean r7 = r4 instanceof com.inmobi.media.C8
            if (r7 == 0) goto L_0x007f
            com.inmobi.media.C8 r4 = (com.inmobi.media.C8) r4
            goto L_0x0080
        L_0x007f:
            r4 = r3
        L_0x0080:
            if (r4 != 0) goto L_0x0083
            goto L_0x000a
        L_0x0083:
            com.inmobi.media.kd r7 = r4.d()
            com.inmobi.media.ad r9 = com.inmobi.media.Yc.a(r4, r1)
            java.lang.String r10 = "REF_IFRAME"
            java.lang.String r11 = "REF_HTML"
            if (r9 == 0) goto L_0x00ff
            java.lang.String r12 = r2.y
            boolean r12 = r11.equals(r12)
            r13 = 3
            r14 = 0
            if (r12 == 0) goto L_0x00c9
            java.util.ArrayList r8 = r9.a((int) r8)
            boolean r12 = r8.isEmpty()
            if (r12 != 0) goto L_0x00ae
            java.lang.Object r8 = r8.get(r14)
            com.inmobi.media.Zc r8 = (com.inmobi.media.Zc) r8
            java.lang.String r8 = r8.f4455b
            goto L_0x0100
        L_0x00ae:
            java.util.ArrayList r8 = r9.a((int) r13)
            boolean r12 = r8.isEmpty()
            if (r12 != 0) goto L_0x00ff
            java.lang.Object r8 = r8.get(r14)
            com.inmobi.media.Zc r8 = (com.inmobi.media.Zc) r8
            java.lang.String r8 = r8.f4455b
            boolean r12 = android.webkit.URLUtil.isValidUrl(r8)
            if (r12 == 0) goto L_0x00ff
            r2.y = r10
            goto L_0x0100
        L_0x00c9:
            java.lang.String r12 = r2.y
            boolean r12 = r10.equals(r12)
            if (r12 == 0) goto L_0x00ff
            java.util.ArrayList r12 = r9.a((int) r13)
            boolean r13 = r12.isEmpty()
            if (r13 != 0) goto L_0x00ea
            java.lang.Object r8 = r12.get(r14)
            com.inmobi.media.Zc r8 = (com.inmobi.media.Zc) r8
            java.lang.String r8 = r8.f4455b
            boolean r12 = android.webkit.URLUtil.isValidUrl(r8)
            if (r12 == 0) goto L_0x00ff
            goto L_0x0100
        L_0x00ea:
            java.util.ArrayList r8 = r9.a((int) r8)
            boolean r12 = r8.isEmpty()
            if (r12 != 0) goto L_0x00ff
            r2.y = r11
            java.lang.Object r8 = r8.get(r14)
            com.inmobi.media.Zc r8 = (com.inmobi.media.Zc) r8
            java.lang.String r8 = r8.f4455b
            goto L_0x0100
        L_0x00ff:
            r8 = r3
        L_0x0100:
            java.lang.String r12 = r2.y
            boolean r10 = r10.equals(r12)
            java.lang.String r12 = r2.y
            boolean r11 = r11.equals(r12)
            if (r10 == 0) goto L_0x0114
            boolean r10 = android.webkit.URLUtil.isValidUrl(r8)
            if (r10 == 0) goto L_0x0144
        L_0x0114:
            if (r9 == 0) goto L_0x0144
            if (r11 == 0) goto L_0x011b
            if (r8 != 0) goto L_0x011b
            goto L_0x0144
        L_0x011b:
            if (r7 == 0) goto L_0x0121
            com.inmobi.media.jd r7 = (com.inmobi.media.C5878jd) r7
            r7.j = r9
        L_0x0121:
            com.inmobi.media.f5 r2 = r15.n
            if (r2 == 0) goto L_0x0130
            java.lang.String r3 = "Setting asset value: "
            java.lang.String r3 = com.inmobi.media.C5886k6.a(r6, r5, r3, r8)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.a(r6, r3)
        L_0x0130:
            r1.e = r8
            java.lang.String r2 = "creativeView"
            java.util.ArrayList r2 = r9.a((java.lang.String) r2)
            java.lang.String r3 = "trackers"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.util.ArrayList r1 = r1.s
            r1.addAll(r2)
            goto L_0x000a
        L_0x0144:
            if (r7 == 0) goto L_0x0151
            com.inmobi.media.jd r7 = (com.inmobi.media.C5878jd) r7
            java.util.ArrayList r1 = r7.i
            if (r1 == 0) goto L_0x0151
            int r1 = r1.size()
            goto L_0x0152
        L_0x0151:
            r1 = -1
        L_0x0152:
            if (r1 <= 0) goto L_0x017b
            r1 = 8
            r4.v = r1
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r5 = "[ERRORCODE]"
            java.lang.String r7 = "601"
            r1.<init>(r5, r7)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r1}
            java.util.HashMap r1 = kotlin.collections.HISPj7KHQ7.cWbN6pumKk(r1)
            com.inmobi.media.f5 r5 = r15.n
            java.lang.String r7 = "error"
            r4.a((java.lang.String) r7, (java.util.HashMap) r1, (com.inmobi.media.C5902l7) r3, (com.inmobi.media.C5810f5) r5)
            com.inmobi.media.f5 r1 = r15.n
            if (r1 == 0) goto L_0x017b
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r3 = "Unable to find the best-fit companion ad! Returning ..."
            r1.b(r6, r3)
        L_0x017b:
            java.lang.String r1 = "UNKNOWN"
            r2.y = r1
            goto L_0x000a
        L_0x0181:
            com.inmobi.media.f5 r1 = r15.n
            if (r1 == 0) goto L_0x000a
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "Unknown creative type reference for webView asset! Returning ..."
            r1.b(r6, r2)
            goto L_0x000a
        L_0x018e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.b():void");
    }

    public static String d(String str) {
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int length = OooO0o.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(OooO0o.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, OooO0o, i2);
        if (!C8255OooO0o0.OooO0o(a2, "straight") && C8255OooO0o0.OooO0o(a2, "curved")) {
            return "curved";
        }
        return "straight";
    }

    public static byte f(String str) {
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, str, i2);
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", a2, locale, "this as java.lang.String).toLowerCase(locale)");
        int hashCode = OooO0o.hashCode();
        if (hashCode != -921832806) {
            if (hashCode == -284840886) {
                OooO0o.equals("unknown");
                return 1;
            } else if (hashCode == 1728122231 && OooO0o.equals(Constants.PATH_TYPE_ABSOLUTE)) {
                return 3;
            } else {
                return 1;
            }
        } else if (!OooO0o.equals("percentage")) {
            return 1;
        } else {
            return 4;
        }
    }

    public final String g(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("assetName");
            C8255OooO0o0.OooOO0(string);
            return string;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetName - ")));
            }
            return "";
        }
    }

    public final void a() {
        Zc zc;
        ArrayList arrayList;
        for (D7 d7 : n(ShareConstants.IMAGE_URL)) {
            Object obj = d7.e;
            if (!URLUtil.isValidUrl(obj instanceof String ? (String) obj : null)) {
                D7 a2 = a(this, d7);
                if (a2 == null) {
                    C5810f5 f5Var = this.n;
                    if (f5Var != null) {
                        ((C5825g5) f5Var).b("P7", OooOOO0.OooO0OO(C5871j6.a("P7", "TAG", "Could not find referenced asset for asset ("), d7.f4341b, ')'));
                    }
                } else if (C8255OooO0o0.OooO0o(a2.c, d7.c)) {
                    d7.e = a2.e;
                } else if (C8255OooO0o0.OooO0o(a2.c, ShareConstants.VIDEO_URL) && a2.l == 1) {
                    C5810f5 f5Var2 = this.n;
                    if (f5Var2 != null) {
                        ((C5825g5) f5Var2).b("P7", "Image asset cannot reference a linear creative in a video element!");
                    }
                } else if (C8255OooO0o0.OooO0o(a2.c, ShareConstants.VIDEO_URL) && a2.l == 2) {
                    C8 c8 = a2 instanceof C8 ? (C8) a2 : null;
                    if (c8 != null) {
                        C5893kd d2 = c8.d();
                        C5743ad a3 = Yc.a(c8, d7);
                        ArrayList a4 = a3 != null ? a3.a(1) : null;
                        if (a4 != null) {
                            Iterator it2 = a4.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                zc = (Zc) it2.next();
                                if (URLUtil.isValidUrl(zc.f4455b)) {
                                    break;
                                }
                            }
                        }
                        zc = null;
                        if (a3 == null || zc == null) {
                            if (((d2 == null || (arrayList = ((C5878jd) d2).i) == null) ? -1 : arrayList.size()) > 0) {
                                c8.v = 8;
                                c8.a("error", HISPj7KHQ7.cWbN6pumKk(new Pair("[ERRORCODE]", "601")), (C5902l7) null, this.n);
                                C5810f5 f5Var3 = this.n;
                                if (f5Var3 != null) {
                                    ((C5825g5) f5Var3).b("P7", "Unable to find the best-fit companion ad! Returning ...");
                                }
                            }
                        } else {
                            if (d2 != null) {
                                ((C5878jd) d2).j = a3;
                            }
                            C5810f5 f5Var4 = this.n;
                            if (f5Var4 != null) {
                                StringBuilder a5 = C5871j6.a("P7", "TAG", "Setting image asset value: ");
                                a5.append(zc.f4455b);
                                ((C5825g5) f5Var4).a("P7", a5.toString());
                            }
                            d7.e = zc.f4455b;
                            ArrayList a6 = a3.a("creativeView");
                            C8255OooO0o0.OooOOO0(a6, "trackers");
                            d7.s.addAll(a6);
                            ArrayList arrayList2 = c8.s;
                            C8255OooO0o0.OooOOO0(arrayList2, "trackers");
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                C6033u8 u8Var = (C6033u8) it3.next();
                                if ("error".equals(u8Var.f4576b)) {
                                    d7.s.add(u8Var);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static String j(String str) {
        String str2;
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int length = OooO0o.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(OooO0o.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, OooO0o, i2);
        switch (a2.hashCode()) {
            case -1178781136:
                str2 = TtmlNode.ITALIC;
                if (!a2.equals(str2)) {
                    return "none";
                }
                break;
            case -1026963764:
                str2 = TtmlNode.UNDERLINE;
                if (!a2.equals(str2)) {
                    return "none";
                }
                break;
            case -891985998:
                str2 = "strike";
                if (!a2.equals(str2)) {
                    return "none";
                }
                break;
            case 3029637:
                str2 = TtmlNode.BOLD;
                if (!a2.equals(str2)) {
                    return "none";
                }
                break;
            case 3387192:
                boolean equals = a2.equals("none");
                return "none";
            default:
                return "none";
        }
        return str2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0126 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String g(java.lang.String r10) {
        /*
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r0 = r10.toUpperCase(r0)
            java.lang.String r2 = "this as java.lang.String).toUpperCase(locale)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            int r3 = r0.length()
            r4 = 1
            int r3 = r3 - r4
            r5 = 0
            r6 = r5
            r7 = r6
        L_0x0019:
            r8 = 32
            if (r6 > r3) goto L_0x003e
            if (r7 != 0) goto L_0x0021
            r9 = r6
            goto L_0x0022
        L_0x0021:
            r9 = r3
        L_0x0022:
            char r9 = r0.charAt(r9)
            int r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r9, r8)
            if (r9 > 0) goto L_0x002e
            r9 = r4
            goto L_0x002f
        L_0x002e:
            r9 = r5
        L_0x002f:
            if (r7 != 0) goto L_0x0038
            if (r9 != 0) goto L_0x0035
            r7 = r4
            goto L_0x0019
        L_0x0035:
            int r6 = r6 + 1
            goto L_0x0019
        L_0x0038:
            if (r9 != 0) goto L_0x003b
            goto L_0x003e
        L_0x003b:
            int r3 = r3 + -1
            goto L_0x0019
        L_0x003e:
            java.lang.String r0 = com.inmobi.media.C5857i7.a(r3, r4, r0, r6)
            int r3 = r0.hashCode()
            java.lang.String r6 = "TRACKER_EVENT_TYPE_FALLBACK_URL"
            switch(r3) {
                case -1881262698: goto L_0x00a2;
                case -825499301: goto L_0x0099;
                case 2342118: goto L_0x008c;
                case 2634405: goto L_0x007f;
                case 64212328: goto L_0x0072;
                case 368426751: goto L_0x0066;
                case 1963885793: goto L_0x0059;
                case 2008409463: goto L_0x004c;
                default: goto L_0x004b;
            }
        L_0x004b:
            goto L_0x00aa
        L_0x004c:
            java.lang.String r3 = "CLIENT_FILL"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0055
            goto L_0x00aa
        L_0x0055:
            java.lang.String r6 = "client_fill"
            goto L_0x012e
        L_0x0059:
            java.lang.String r3 = "VIDEO_VIEWABILITY"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0062
            goto L_0x00aa
        L_0x0062:
            java.lang.String r6 = "VideoImpression"
            goto L_0x012e
        L_0x0066:
            java.lang.String r3 = "OMID_VIEWABILITY"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x006f
            goto L_0x00aa
        L_0x006f:
            r6 = r3
            goto L_0x012e
        L_0x0072:
            java.lang.String r3 = "CLICK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x007b
            goto L_0x00aa
        L_0x007b:
            java.lang.String r6 = "click"
            goto L_0x012e
        L_0x007f:
            java.lang.String r3 = "VIEW"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0088
            goto L_0x00aa
        L_0x0088:
            java.lang.String r6 = "page_view"
            goto L_0x012e
        L_0x008c:
            java.lang.String r3 = "LOAD"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0095
            goto L_0x00aa
        L_0x0095:
            java.lang.String r6 = "load"
            goto L_0x012e
        L_0x0099:
            java.lang.String r3 = "FALLBACK_URL_CLICK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x012e
            goto L_0x00aa
        L_0x00a2:
            java.lang.String r3 = "RENDER"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x012c
        L_0x00aa:
            java.util.Locale r0 = java.util.Locale.US
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r10 = r10.toUpperCase(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r2)
            int r0 = r10.length()
            int r0 = r0 - r4
            r1 = r5
            r2 = r1
        L_0x00bd:
            if (r1 > r0) goto L_0x00e0
            if (r2 != 0) goto L_0x00c3
            r3 = r1
            goto L_0x00c4
        L_0x00c3:
            r3 = r0
        L_0x00c4:
            char r3 = r10.charAt(r3)
            int r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r3, r8)
            if (r3 > 0) goto L_0x00d0
            r3 = r4
            goto L_0x00d1
        L_0x00d0:
            r3 = r5
        L_0x00d1:
            if (r2 != 0) goto L_0x00da
            if (r3 != 0) goto L_0x00d7
            r2 = r4
            goto L_0x00bd
        L_0x00d7:
            int r1 = r1 + 1
            goto L_0x00bd
        L_0x00da:
            if (r3 != 0) goto L_0x00dd
            goto L_0x00e0
        L_0x00dd:
            int r0 = r0 + -1
            goto L_0x00bd
        L_0x00e0:
            java.lang.String r10 = com.inmobi.media.C5857i7.a(r0, r4, r10, r1)
            int r0 = r10.hashCode()
            r1 = -1836567951(0xffffffff92883271, float:-8.595241E-28)
            if (r0 == r1) goto L_0x011e
            r1 = -1099027408(0xffffffffbe7e2c30, float:-0.24821544)
            if (r0 == r1) goto L_0x0112
            r1 = 1331888222(0x4f63005e, float:3.8084521E9)
            if (r0 == r1) goto L_0x0106
            r1 = 1346121898(0x503c30aa, float:1.26292234E10)
            if (r0 == r1) goto L_0x00fd
            goto L_0x0126
        L_0x00fd:
            java.lang.String r0 = "DOWNLOADER_INITIALIZED"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x012e
            goto L_0x0126
        L_0x0106:
            java.lang.String r0 = "DOWNLOADER_ERROR"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x010f
            goto L_0x0126
        L_0x010f:
            java.lang.String r6 = "TRACKER_EVENT_TYPE_DOWNLOADER_ERROR"
            goto L_0x012e
        L_0x0112:
            java.lang.String r0 = "DOWNLOADER_DOWNLOADING"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x011b
            goto L_0x0126
        L_0x011b:
            java.lang.String r6 = "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING"
            goto L_0x012e
        L_0x011e:
            java.lang.String r0 = "DOWNLOADER_DOWNLOADED"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L_0x0129
        L_0x0126:
            java.lang.String r6 = "unknown"
            goto L_0x012e
        L_0x0129:
            java.lang.String r6 = "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED"
            goto L_0x012e
        L_0x012c:
            java.lang.String r6 = "Impression"
        L_0x012e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.g(java.lang.String):java.lang.String");
    }

    public final C5918m8 c(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2;
        byte b2;
        byte b3;
        int i3;
        int i4;
        JSONObject optJSONObject;
        String str7;
        String str8;
        String str9;
        String str10;
        int i5;
        Point point5 = point;
        Point point6 = point2;
        Point point7 = point3;
        Point point8 = point4;
        JSONObject jSONObject2 = jSONObject;
        String str11 = "straight";
        String str12 = "#ff000000";
        if (!jSONObject2.isNull("border") && (optJSONObject = jSONObject2.optJSONObject("border")) != null && !optJSONObject.isNull("style")) {
            String string = optJSONObject.getString("style");
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            String e2 = e(string);
            if (!optJSONObject.isNull("corner")) {
                String string2 = optJSONObject.getString("corner");
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                str11 = d(string2);
            }
            if (optJSONObject.isNull("color")) {
                str9 = e2;
                str8 = str7;
                str10 = str12;
            } else {
                String string3 = optJSONObject.getString("color");
                C8255OooO0o0.OooOO0o(string3, "getString(...)");
                int length = string3.length() - 1;
                int i6 = 0;
                boolean z = false;
                while (true) {
                    str9 = e2;
                    if (i6 > length) {
                        str8 = str7;
                        i5 = 1;
                        break;
                    }
                    str8 = str7;
                    boolean z2 = C8255OooO0o0.OooOOo(string3.charAt(!z ? i6 : length), 32) <= 0;
                    if (z) {
                        i5 = 1;
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (!z2) {
                        e2 = str9;
                        str7 = str8;
                        z = true;
                    } else {
                        i6++;
                    }
                    e2 = str9;
                    str7 = str8;
                }
                str10 = C5857i7.a(length, i5, string3, i6);
            }
            str = str10;
            str3 = str9;
            str2 = str8;
        } else {
            str2 = str11;
            str = str12;
            str3 = "none";
        }
        if (jSONObject2.isNull(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
            str4 = "#00000000";
            str5 = str12;
        } else {
            String string4 = jSONObject2.getString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
            C8255OooO0o0.OooOO0o(string4, "getString(...)");
            int length2 = string4.length() - 1;
            boolean z3 = false;
            int i7 = 0;
            while (true) {
                if (i7 > length2) {
                    str5 = str12;
                    i4 = 1;
                    break;
                }
                str5 = str12;
                boolean z4 = C8255OooO0o0.OooOOo(string4.charAt(!z3 ? i7 : length2), 32) <= 0;
                if (z3) {
                    i4 = 1;
                    if (!z4) {
                        break;
                    }
                    length2--;
                } else if (!z4) {
                    str12 = str5;
                    z3 = true;
                } else {
                    i7++;
                }
                str12 = str5;
            }
            str4 = C5857i7.a(length2, i4, string4, i7);
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("text");
        try {
            String string5 = jSONObject3.getString("size");
            C8255OooO0o0.OooOO0o(string5, "getString(...)");
            int parseDouble = (int) Double.parseDouble(string5);
            if (!jSONObject3.isNull("length")) {
                String string6 = jSONObject3.getString("length");
                C8255OooO0o0.OooOO0o(string6, "getString(...)");
                Integer.parseInt(string6);
            }
            if (jSONObject3.isNull("color")) {
                str6 = str5;
                i2 = parseDouble;
            } else {
                String string7 = jSONObject3.getString("color");
                C8255OooO0o0.OooOO0o(string7, "getString(...)");
                int length3 = string7.length() - 1;
                boolean z5 = false;
                int i8 = 0;
                while (true) {
                    if (i8 > length3) {
                        i2 = parseDouble;
                        i3 = 1;
                        break;
                    }
                    i2 = parseDouble;
                    boolean z6 = C8255OooO0o0.OooOOo(string7.charAt(!z5 ? i8 : length3), 32) <= 0;
                    if (z5) {
                        i3 = 1;
                        if (!z6) {
                            break;
                        }
                        length3--;
                    } else if (!z6) {
                        parseDouble = i2;
                        z5 = true;
                    } else {
                        i8++;
                    }
                    parseDouble = i2;
                }
                str6 = C5857i7.a(length3, i3, string7, i8);
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject3.isNull("style")) {
                arrayList.add("none");
            } else {
                int length4 = jSONObject3.getJSONArray("style").length();
                if (length4 == 0) {
                    arrayList.add("none");
                } else {
                    for (int i9 = 0; i9 < length4; i9++) {
                        String string8 = jSONObject3.getJSONArray("style").getString(i9);
                        C8255OooO0o0.OooOO0o(string8, "getString(...)");
                        arrayList.add(j(string8));
                    }
                }
            }
            if (!jSONObject3.isNull("align")) {
                String string9 = jSONObject3.getString("align");
                C8255OooO0o0.OooOO0o(string9, "getString(...)");
                int length5 = string9.length() - 1;
                boolean z7 = false;
                int i10 = 0;
                while (true) {
                    if (i10 > length5) {
                        b3 = 1;
                        break;
                    }
                    boolean z8 = C8255OooO0o0.OooOOo(string9.charAt(!z7 ? i10 : length5), 32) <= 0;
                    if (z7) {
                        b3 = 1;
                        if (!z8) {
                            break;
                        }
                        length5--;
                    } else if (!z8) {
                        z7 = true;
                    } else {
                        i10++;
                    }
                }
                String a2 = C5857i7.a(length5, b3, string9, i10);
                int hashCode = a2.hashCode();
                if (hashCode != -1364013605) {
                    if (hashCode == 3317767) {
                        a2.equals("left");
                    } else if (hashCode == 108511772 && a2.equals(TtmlNode.RIGHT)) {
                        b2 = b3;
                        C5963p8 p8Var = r8;
                        C5963p8 p8Var2 = new C5963p8(q(jSONObject2.optJSONObject("startOffset")), q(jSONObject2.optJSONObject("timerDuration")));
                        return new C5918m8(point5.x, point5.y, point6.x, point6.y, point7.x, point7.y, point8.x, point8.y, str3, str2, str, str4, i2, b2, str6, arrayList, p8Var);
                    }
                } else if (a2.equals("centre")) {
                    b2 = 2;
                    C5963p8 p8Var3 = p8Var2;
                    C5963p8 p8Var22 = new C5963p8(q(jSONObject2.optJSONObject("startOffset")), q(jSONObject2.optJSONObject("timerDuration")));
                    return new C5918m8(point5.x, point5.y, point6.x, point6.y, point7.x, point7.y, point8.x, point8.y, str3, str2, str, str4, i2, b2, str6, arrayList, p8Var3);
                }
            }
            b2 = 0;
            C5963p8 p8Var32 = p8Var22;
            C5963p8 p8Var222 = new C5963p8(q(jSONObject2.optJSONObject("startOffset")), q(jSONObject2.optJSONObject("timerDuration")));
            return new C5918m8(point5.x, point5.y, point6.x, point6.y, point7.x, point7.y, point8.x, point8.y, str3, str2, str, str4, i2, b2, str6, arrayList, p8Var32);
        } catch (NumberFormatException e3) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", "Failure in building text asset! Text size should be an integer");
            }
            JSONException jSONException = new JSONException(e3.getMessage());
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e3));
            throw jSONException;
        }
    }

    public final Point h(JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject i2 = i(jSONObject);
            if (i2.isNull("geometry")) {
                return point;
            }
            JSONArray jSONArray = i2.getJSONArray("geometry");
            point.x = a(jSONArray.getInt(0));
            point.y = a(jSONArray.getInt(1));
            return point;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetPosition - ")));
            }
        }
    }

    public static byte h(String str) {
        Locale locale = Locale.US;
        String OooO0o = OooOOO0.OooO0o(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
        int length = OooO0o.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(OooO0o.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, OooO0o, i2);
        int hashCode = a2.hashCode();
        if (hashCode == -1626174665) {
            a2.equals("unspecified");
        } else if (hashCode != 729267099) {
            if (hashCode == 1430647483 && a2.equals(d9.h.C)) {
                return 2;
            }
        } else if (a2.equals(d9.h.D)) {
            return 1;
        }
        return 0;
    }

    public static int a(int i2, int i3) {
        if (i2 == -1 || i2 == 0) {
            return i2;
        }
        if (i2 == 25) {
            return i3 / 4;
        }
        if (i2 == 50) {
            return i3 / 2;
        }
        if (i2 != 75) {
            return i2 != 100 ? i3 / 4 : i3;
        }
        return (i3 * 3) / 4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.inmobi.media.C8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v0, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v0, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v1, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v14, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v17, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v18, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v22, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v20, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v14, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v27, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v2, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v3, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v23, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v24, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: com.inmobi.media.P7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v25, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v1, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v4, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v5, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v1, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v38, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v2, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v2, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v56, resolved type: com.inmobi.media.S7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v19, resolved type: com.inmobi.media.U7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v9, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v59, resolved type: com.inmobi.media.S7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v3, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v4, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v5, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v6, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v10, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v7, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v8, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v9, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v50, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v10, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v11, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v12, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v7, resolved type: com.inmobi.media.q8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v11, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v13, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v32, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v55, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v14, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v15, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v16, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v17, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v43, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v64, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v12, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v67, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v44, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v68, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v45, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v70, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v71, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v73, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v13, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r49v14, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v117, resolved type: com.inmobi.media.C8} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v108, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v47, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v75, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v48, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v76, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v78, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v50, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v111, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v79, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v15, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v81, resolved type: android.graphics.Point} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v82, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v86, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v16, resolved type: com.inmobi.media.P7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v91, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: com.inmobi.media.S7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v138, resolved type: com.inmobi.media.C8} */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: type inference failed for: r3v9 */
    /* JADX WARNING: type inference failed for: r0v51, types: [com.inmobi.media.D7] */
    /* JADX WARNING: type inference failed for: r4v65 */
    /* JADX WARNING: type inference failed for: r4v69 */
    /* JADX WARNING: type inference failed for: r4v80 */
    /* JADX WARNING: type inference failed for: r8v37, types: [com.inmobi.media.S7] */
    /* JADX WARNING: type inference failed for: r8v38, types: [com.inmobi.media.U7] */
    /* JADX WARNING: type inference failed for: r0v137 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x03ac, code lost:
        r3 = true;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x047e, code lost:
        r4 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x047f, code lost:
        r20 = r13;
        r2 = r14;
        r50 = r28;
        r51 = r30;
        r49 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x051e, code lost:
        r2 = r4;
        r4 = r3;
        r3 = r6;
        r6 = r4;
        r4 = r5;
        r5 = r11;
        r11 = r6;
        r1 = a(r2, r3, r4, r5, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x0530, code lost:
        if (r15.isNull("assetOnclick") != false) goto L_0x056a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:?, code lost:
        r3 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x053c, code lost:
        if (r15.getJSONObject("assetOnclick").isNull(r3) != false) goto L_0x0553;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x053e, code lost:
        r2 = r15.getJSONObject("assetOnclick").getString(r3);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2);
        r33 = b(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x054e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x054f, code lost:
        r2 = r7;
        r3 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0553, code lost:
        r2 = r15.getJSONObject("assetOnclick");
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r34);
        r2 = r2.optString(r32);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x0567, code lost:
        r17 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x056a, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x056c, code lost:
        if (r25 == null) goto L_0x0574;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x0572, code lost:
        if (r25.isEmpty() == false) goto L_0x0587;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0574, code lost:
        r16 = r2;
        r6 = "assetOnclick";
        r3 = r10;
        r20 = r13;
        r2 = r15;
        r50 = r28;
        r51 = r30;
        r49 = r35;
        r5 = r36;
        r15 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x058b, code lost:
        if (r0.equals(r14) == false) goto L_0x05cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x0593, code lost:
        r6 = "assetOnclick";
        r5 = r36;
        r8 = r8;
        r49 = r35;
        r11 = r1;
        r1 = r12;
        r50 = r28;
        r0 = r8;
        r20 = r13;
        r51 = r30;
        r3 = r57;
        r31 = r31;
        r4 = r14;
        r16 = r2;
        r2 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:?, code lost:
        r8 = new com.inmobi.media.U7(r13, r19, r11, l(r55), r25, r17, r55);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x05ba, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x05cd, code lost:
        r16 = r2;
        r6 = "assetOnclick";
        r3 = r10;
        r20 = r13;
        r4 = r14;
        r2 = r15;
        r50 = r28;
        r51 = r30;
        r49 = r35;
        r5 = r36;
        r11 = r1;
        r1 = r12;
        r8 = new com.inmobi.media.S7(r20, r19, r11, l(r55), r25, r17, r55);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x05f4, code lost:
        r15 = r1;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x05fa, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r14) == false) goto L_0x0610;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x05fc, code lost:
        r8 = new com.inmobi.media.U7(r20, r19, r1, l(r55), r17, r55);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x0610, code lost:
        r8 = new com.inmobi.media.S7(r20, r19, r1, l(r55), r17, r55);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x0623, code lost:
        r0.c(r3);
        r1 = r2.optJSONObject(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x062a, code lost:
        if (r1 == null) goto L_0x0631;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x062c, code lost:
        r12 = r1.optBoolean(r5, r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0631, code lost:
        r12 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x0632, code lost:
        r0.i = r12;
        r7.b((com.inmobi.media.D7) r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x0637, code lost:
        if (r16 == null) goto L_0x063e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x0639, code lost:
        r0.a(r16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x063e, code lost:
        r1 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x0640, code lost:
        r2 = r7;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:360:0x0774, code lost:
        r3 = r4;
        r2 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0125, code lost:
        r49 = "P7";
        r2 = r14;
        r38 = r26;
        r50 = r28;
        r51 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x012e, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01b7, code lost:
        r20 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01b9, code lost:
        r50 = r28;
        r51 = r30;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0332 A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0371 A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0378 A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0389 A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x038d A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x039a A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x039b A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x039f A[Catch:{ JSONException -> 0x0357 }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x046a  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x0490  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x04cd  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x0506  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x0643  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x06be A[SYNTHETIC, Splitter:B:317:0x06be] */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x06f5 A[SYNTHETIC, Splitter:B:327:0x06f5] */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x06fa  */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x071b A[Catch:{ JSONException -> 0x070c }] */
    /* JADX WARNING: Removed duplicated region for block: B:347:0x0732 A[Catch:{ JSONException -> 0x070c }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0835 A[Catch:{ JSONException -> 0x080a }] */
    /* JADX WARNING: Removed duplicated region for block: B:400:0x084a A[Catch:{ JSONException -> 0x089a }] */
    /* JADX WARNING: Removed duplicated region for block: B:419:0x08cb  */
    /* JADX WARNING: Removed duplicated region for block: B:421:0x08e0  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.D7 a(org.json.JSONObject r55, java.lang.String r56, java.lang.String r57) {
        /*
            r54 = this;
            r7 = r54
            r15 = r55
            r14 = r56
            r13 = r57
            java.lang.String r8 = "transitionEffect"
            java.lang.String r9 = "NO_ACTION"
            java.lang.String r10 = "action"
            java.lang.String r11 = "assetOnFinish"
            java.lang.String r12 = "timerDuration"
            java.lang.String r6 = "startOffset"
            java.lang.String r1 = "videoViewabilityConfig"
            java.lang.String r2 = "completeAfter"
            java.lang.String r3 = "VIDEO"
            java.lang.String r4 = r54.f((org.json.JSONObject) r55)
            java.lang.String r5 = r54.g((org.json.JSONObject) r55)
            r17 = r9
            org.json.JSONObject r9 = r54.i((org.json.JSONObject) r55)
            boolean r0 = r7.a((java.lang.String) r14, (org.json.JSONObject) r9)
            r18 = r8
            java.lang.String r8 = "TAG"
            r19 = r10
            java.lang.String r10 = "P7"
            r27 = 0
            if (r0 != 0) goto L_0x0063
            com.inmobi.media.f5 r0 = r7.n
            if (r0 == 0) goto L_0x0049
            java.lang.String r1 = "Invalid asset style for asset: "
            java.lang.String r1 = com.inmobi.media.C5886k6.a(r10, r8, r1, r5)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r10, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0049:
            com.inmobi.media.f5 r0 = r7.n
            if (r0 == 0) goto L_0x0062
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Asset style JSON: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.b(r10, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0062:
            return r27
        L_0x0063:
            r20 = r4
            android.graphics.Point r4 = r54.h((org.json.JSONObject) r55)
            r21 = r5
            android.graphics.Point r5 = r7.b((org.json.JSONObject) r15, (android.graphics.Point) r4)
            r22 = r6
            android.graphics.Point r6 = r54.b((org.json.JSONObject) r55)
            r23 = r11
            android.graphics.Point r11 = r7.a((org.json.JSONObject) r15, (android.graphics.Point) r6)
            java.util.ArrayList r25 = r54.j((org.json.JSONObject) r55)
            r24 = r12
            byte r12 = r54.e((org.json.JSONObject) r55)
            r28 = r12
            r12 = 1
            int r13 = r7.a((org.json.JSONObject) r15, (boolean) r12)
            r12 = 0
            r26 = r13
            int r13 = r7.a((org.json.JSONObject) r15, (boolean) r12)
            java.lang.String r12 = r54.d((org.json.JSONObject) r55)
            java.lang.String r0 = r54.n((org.json.JSONObject) r55)
            byte r0 = l((java.lang.String) r0)
            r29 = r12
            org.json.JSONArray r12 = r54.m((org.json.JSONObject) r55)
            int r30 = r12.length()
            if (r30 == 0) goto L_0x00fb
            r30 = r13
            r13 = 0
            java.lang.String r12 = r12.getString(r13)     // Catch:{ JSONException -> 0x00d9 }
            boolean r13 = android.text.TextUtils.isEmpty(r12)     // Catch:{ JSONException -> 0x00d6 }
            if (r13 == 0) goto L_0x00b9
            return r27
        L_0x00b9:
            r13 = 1
            if (r0 != r13) goto L_0x00cf
            com.inmobi.media.D7 r16 = r7.m((java.lang.String) r12)     // Catch:{ JSONException -> 0x00d2 }
            if (r16 != 0) goto L_0x00ca
            com.inmobi.media.P7 r0 = r7.g     // Catch:{ JSONException -> 0x00cd }
            if (r0 == 0) goto L_0x00cf
            com.inmobi.media.D7 r16 = r0.m((java.lang.String) r12)     // Catch:{ JSONException -> 0x00cd }
        L_0x00ca:
            r0 = r16
            goto L_0x0100
        L_0x00cd:
            r0 = move-exception
            goto L_0x00df
        L_0x00cf:
            r0 = r27
            goto L_0x0100
        L_0x00d2:
            r0 = move-exception
        L_0x00d3:
            r16 = r27
            goto L_0x00df
        L_0x00d6:
            r0 = move-exception
            r13 = 1
            goto L_0x00d3
        L_0x00d9:
            r0 = move-exception
            r13 = 1
            r12 = r27
            r16 = r12
        L_0x00df:
            com.inmobi.media.f5 r13 = r7.n
            r31 = r12
            if (r13 == 0) goto L_0x00f6
            java.lang.String r12 = "Exception while buildingAsset - "
            java.lang.StringBuilder r12 = com.inmobi.media.C5871j6.a(r10, r8, r12)
            java.lang.String r0 = com.inmobi.media.D0.a(r0, r12)
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            r13.b(r10, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x00f6:
            r0 = r16
            r12 = r31
            goto L_0x0100
        L_0x00fb:
            r30 = r13
            r0 = r27
            r12 = r0
        L_0x0100:
            int r13 = r56.hashCode()     // Catch:{ JSONException -> 0x08bb }
            r31 = r8
            java.lang.String r8 = "optString(...)"
            r16 = r8
            java.lang.String r8 = "fallbackUrl"
            r32 = r8
            java.lang.String r8 = "getJSONObject(...)"
            java.lang.String r33 = "EXTERNAL"
            r34 = r8
            java.lang.String r8 = "IMAGE"
            r35 = r8
            java.lang.String r8 = "supportLockScreen"
            r36 = r8
            java.lang.String r8 = "openMode"
            r37 = r8
            java.lang.String r8 = "assetOnclick"
            switch(r13) {
                case -1919329183: goto L_0x0732;
                case -1884772963: goto L_0x071b;
                case 67056: goto L_0x0643;
                case 70564: goto L_0x0506;
                case 2241657: goto L_0x04cd;
                case 2571565: goto L_0x0490;
                case 69775675: goto L_0x046a;
                case 79826725: goto L_0x03b7;
                case 81665115: goto L_0x01d6;
                case 1942407129: goto L_0x0131;
                default: goto L_0x0125;
            }
        L_0x0125:
            r49 = r10
            r2 = r14
            r38 = r26
            r50 = r28
            r51 = r30
        L_0x012e:
            r4 = 1
            goto L_0x0755
        L_0x0131:
            java.lang.String r0 = "WEBVIEW"
            boolean r0 = r14.equals(r0)     // Catch:{ JSONException -> 0x01ca }
            if (r0 != 0) goto L_0x013a
            goto L_0x0125
        L_0x013a:
            if (r12 != 0) goto L_0x013d
            return r27
        L_0x013d:
            java.lang.String r0 = r54.p(r55)     // Catch:{ JSONException -> 0x01ca }
            java.lang.String r0 = com.inmobi.media.C5799e9.a(r0)     // Catch:{ JSONException -> 0x01ca }
            java.lang.String r1 = "URL"
            boolean r1 = r1.equals(r0)     // Catch:{ JSONException -> 0x01c3 }
            if (r1 == 0) goto L_0x0162
            boolean r1 = android.webkit.URLUtil.isValidUrl(r12)     // Catch:{ JSONException -> 0x0154 }
            if (r1 != 0) goto L_0x0162
            return r27
        L_0x0154:
            r0 = move-exception
            r2 = r7
            r4 = r10
            r38 = r26
        L_0x0159:
            r50 = r28
            r51 = r30
            r5 = r31
        L_0x015f:
            r3 = 1
            goto L_0x08c7
        L_0x0162:
            r1 = r54
            r2 = r4
            r3 = r6
            r13 = r20
            r4 = r5
            r6 = r21
            r8 = 1
            r5 = r11
            r11 = r6
            r6 = r9
            com.inmobi.media.E7 r19 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x01bf }
            com.inmobi.media.f9 r1 = new com.inmobi.media.f9     // Catch:{ JSONException -> 0x01bf }
            java.lang.String r2 = "isScrollable"
            boolean r21 = r15.optBoolean(r2)     // Catch:{ JSONException -> 0x01bf }
            r16 = r1
            r17 = r13
            r18 = r11
            r20 = r12
            r16.<init>(r17, r18, r19, r20, r21)     // Catch:{ JSONException -> 0x01bf }
            r1.e(r0)     // Catch:{ JSONException -> 0x01bf }
            r2 = r57
            r3 = r26
            r1.c(r2)     // Catch:{ JSONException -> 0x019f }
            java.lang.String r0 = "preload"
            r2 = 0
            boolean r0 = r15.optBoolean(r0, r2)     // Catch:{ JSONException -> 0x019f }
            if (r0 == 0) goto L_0x01af
            r1.b()     // Catch:{ JSONException -> 0x019f }
            r7.r = r1     // Catch:{ JSONException -> 0x019f }
            goto L_0x01af
        L_0x019f:
            r0 = move-exception
        L_0x01a0:
            r38 = r3
            r2 = r7
            r3 = r8
            r4 = r10
            r20 = r13
        L_0x01a7:
            r50 = r28
            r51 = r30
        L_0x01ab:
            r5 = r31
            goto L_0x08c7
        L_0x01af:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x019f }
            r27 = r1
            r38 = r3
            r2 = r7
            r3 = r8
        L_0x01b7:
            r20 = r13
        L_0x01b9:
            r50 = r28
            r51 = r30
            goto L_0x0776
        L_0x01bf:
            r0 = move-exception
            r3 = r26
            goto L_0x01a0
        L_0x01c3:
            r0 = move-exception
            r13 = r20
            r3 = r26
            r8 = 1
            goto L_0x01a0
        L_0x01ca:
            r0 = move-exception
            r13 = r20
            r3 = r26
            r8 = 1
            r38 = r3
            r2 = r7
            r3 = r8
            r4 = r10
            goto L_0x01a7
        L_0x01d6:
            r13 = r20
            r38 = r26
            r8 = 1
            boolean r16 = r14.equals(r3)     // Catch:{ JSONException -> 0x03b3 }
            if (r16 != 0) goto L_0x01ed
            r4 = r8
            r49 = r10
            r20 = r13
            r2 = r14
            r50 = r28
            r51 = r30
            goto L_0x0755
        L_0x01ed:
            java.util.HashMap r8 = r7.i     // Catch:{ JSONException -> 0x03b3 }
            if (r8 == 0) goto L_0x01ff
            java.lang.Object r3 = r8.get(r3)     // Catch:{ JSONException -> 0x01f8 }
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch:{ JSONException -> 0x01f8 }
            goto L_0x0201
        L_0x01f8:
            r0 = move-exception
            r2 = r7
            r4 = r10
            r20 = r13
            goto L_0x0159
        L_0x01ff:
            r3 = r27
        L_0x0201:
            if (r3 == 0) goto L_0x0210
            com.inmobi.media.f5 r3 = r7.n     // Catch:{ JSONException -> 0x01f8 }
            if (r3 == 0) goto L_0x0210
            java.lang.String r8 = "One video asset already present! I will add this to the data model (for now) but ideally consider skipping this asset"
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ JSONException -> 0x01f8 }
            r3.b(r10, r8)     // Catch:{ JSONException -> 0x01f8 }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x01f8 }
        L_0x0210:
            com.inmobi.media.p8 r48 = r7.a((org.json.JSONObject) r9)     // Catch:{ JSONException -> 0x03b3 }
            com.inmobi.media.B8 r18 = new com.inmobi.media.B8     // Catch:{ JSONException -> 0x03b3 }
            int r3 = r4.x     // Catch:{ JSONException -> 0x03b3 }
            int r4 = r4.y     // Catch:{ JSONException -> 0x03b3 }
            int r8 = r6.x     // Catch:{ JSONException -> 0x03b3 }
            int r6 = r6.y     // Catch:{ JSONException -> 0x03b3 }
            int r9 = r5.x     // Catch:{ JSONException -> 0x03b3 }
            int r5 = r5.y     // Catch:{ JSONException -> 0x03b3 }
            r35 = r10
            int r10 = r11.x     // Catch:{ JSONException -> 0x03af }
            int r11 = r11.y     // Catch:{ JSONException -> 0x03af }
            r39 = r18
            r40 = r3
            r41 = r4
            r42 = r8
            r43 = r6
            r44 = r9
            r45 = r5
            r46 = r10
            r47 = r11
            r39.<init>(r40, r41, r42, r43, r44, r45, r46, r47, r48)     // Catch:{ JSONException -> 0x03af }
            com.inmobi.media.jd r3 = r7.l     // Catch:{ JSONException -> 0x03af }
            if (r3 == 0) goto L_0x0244
        L_0x0241:
            r19 = r3
            goto L_0x025c
        L_0x0244:
            if (r12 != 0) goto L_0x0257
            java.lang.String r12 = ""
            goto L_0x0257
        L_0x0249:
            r0 = move-exception
            r2 = r7
            r20 = r13
            r50 = r28
            r51 = r30
            r5 = r31
            r4 = r35
            goto L_0x015f
        L_0x0257:
            com.inmobi.media.kd r3 = r7.a((org.json.JSONObject) r15, (java.lang.String) r12, (com.inmobi.media.D7) r0)     // Catch:{ JSONException -> 0x03af }
            goto L_0x0241
        L_0x025c:
            int r3 = r7.o     // Catch:{ JSONException -> 0x03af }
            java.lang.String r6 = "pauseAfter"
            java.lang.String r8 = "autoPlay"
            java.lang.String r9 = "showMute"
            java.lang.String r10 = "soundOn"
            java.lang.String r11 = "showProgress"
            java.lang.String r12 = "loop"
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 != 0) goto L_0x02f6
            if (r0 == 0) goto L_0x02d0
            java.util.HashMap r2 = r0.a()     // Catch:{ JSONException -> 0x0249 }
            java.lang.String r3 = "didRequestFullScreen"
            java.lang.Object r2 = r2.get(r3)     // Catch:{ JSONException -> 0x0249 }
            boolean r3 = r2 instanceof java.lang.Boolean     // Catch:{ JSONException -> 0x0249 }
            if (r3 == 0) goto L_0x0282
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ JSONException -> 0x0249 }
            goto L_0x0284
        L_0x0282:
            r2 = r27
        L_0x0284:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch:{ JSONException -> 0x0249 }
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r3)     // Catch:{ JSONException -> 0x0249 }
            if (r2 != 0) goto L_0x0290
            boolean r2 = r7.s     // Catch:{ JSONException -> 0x0249 }
            if (r2 == 0) goto L_0x0292
        L_0x0290:
            r2 = 0
            goto L_0x02a1
        L_0x0292:
            r2 = r4
            r39 = r13
            r9 = 1
            r13 = 0
            r20 = 1
            r22 = 0
            r23 = 1
            r24 = 1
            goto L_0x0327
        L_0x02a1:
            boolean r3 = r15.optBoolean(r12, r2)     // Catch:{ JSONException -> 0x0249 }
            r2 = 1
            boolean r5 = r15.optBoolean(r11, r2)     // Catch:{ JSONException -> 0x0249 }
            boolean r10 = r15.optBoolean(r10, r2)     // Catch:{ JSONException -> 0x0249 }
            boolean r9 = r15.optBoolean(r9, r2)     // Catch:{ JSONException -> 0x0249 }
            boolean r8 = r15.optBoolean(r8, r2)     // Catch:{ JSONException -> 0x0249 }
            boolean r2 = r0 instanceof com.inmobi.media.C8     // Catch:{ JSONException -> 0x0249 }
            if (r2 == 0) goto L_0x02c4
            r2 = r0
            com.inmobi.media.C8 r2 = (com.inmobi.media.C8) r2     // Catch:{ JSONException -> 0x0249 }
            int r2 = r2.b()     // Catch:{ JSONException -> 0x0249 }
        L_0x02c1:
            r11 = 0
            goto L_0x02c6
        L_0x02c4:
            r2 = r4
            goto L_0x02c1
        L_0x02c6:
            double r11 = r15.optDouble(r6, r11)     // Catch:{ JSONException -> 0x0249 }
            r39 = r13
            r12 = r11
            r11 = r5
        L_0x02ce:
            r5 = r10
            goto L_0x031e
        L_0x02d0:
            r3 = 1
            boolean r5 = r15.optBoolean(r12, r3)     // Catch:{ JSONException -> 0x0249 }
            r12 = 0
            boolean r11 = r15.optBoolean(r11, r12)     // Catch:{ JSONException -> 0x0249 }
            boolean r10 = r15.optBoolean(r10, r12)     // Catch:{ JSONException -> 0x0249 }
            boolean r9 = r15.optBoolean(r9, r12)     // Catch:{ JSONException -> 0x0249 }
            boolean r8 = r15.optBoolean(r8, r3)     // Catch:{ JSONException -> 0x0249 }
            int r2 = r15.optInt(r2, r4)     // Catch:{ JSONException -> 0x0249 }
            r12 = r5
            r4 = 0
            double r4 = r15.optDouble(r6, r4)     // Catch:{ JSONException -> 0x0249 }
            r3 = r12
            r39 = r13
            r12 = r4
            goto L_0x02ce
        L_0x02f6:
            r4 = 0
            boolean r5 = r15.optBoolean(r12, r4)     // Catch:{ JSONException -> 0x03af }
            r12 = 1
            boolean r11 = r15.optBoolean(r11, r12)     // Catch:{ JSONException -> 0x03af }
            boolean r10 = r15.optBoolean(r10, r12)     // Catch:{ JSONException -> 0x03af }
            boolean r9 = r15.optBoolean(r9, r12)     // Catch:{ JSONException -> 0x03af }
            boolean r8 = r15.optBoolean(r8, r12)     // Catch:{ JSONException -> 0x03af }
            r3 = 2147483647(0x7fffffff, float:NaN)
            int r2 = r15.optInt(r2, r3)     // Catch:{ JSONException -> 0x03af }
            r3 = 0
            double r3 = r15.optDouble(r6, r3)     // Catch:{ JSONException -> 0x03af }
            r39 = r13
            r12 = r3
            r3 = r5
            goto L_0x02ce
        L_0x031e:
            int r13 = (int) r12
            r22 = r3
            r20 = r5
            r24 = r8
            r23 = r11
        L_0x0327:
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ JSONException -> 0x0357 }
            r3.<init>()     // Catch:{ JSONException -> 0x0357 }
            boolean r5 = r15.isNull(r1)     // Catch:{ JSONException -> 0x0357 }
            if (r5 != 0) goto L_0x0365
            org.json.JSONObject r1 = r15.getJSONObject(r1)     // Catch:{ JSONException -> 0x0357 }
            java.util.Iterator r5 = r1.keys()     // Catch:{ JSONException -> 0x0357 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)     // Catch:{ JSONException -> 0x0357 }
        L_0x033d:
            boolean r6 = r5.hasNext()     // Catch:{ JSONException -> 0x0357 }
            if (r6 == 0) goto L_0x0365
            java.lang.Object r6 = r5.next()     // Catch:{ JSONException -> 0x0357 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x0357 }
            java.lang.Object r8 = r1.get(r6)     // Catch:{ JSONException -> 0x0357 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ JSONException -> 0x0357 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)     // Catch:{ JSONException -> 0x0357 }
            r3.put(r6, r8)     // Catch:{ JSONException -> 0x0357 }
            goto L_0x033d
        L_0x0357:
            r0 = move-exception
        L_0x0358:
            r2 = r7
            r50 = r28
            r51 = r30
            r5 = r31
            r4 = r35
            r20 = r39
            goto L_0x015f
        L_0x0365:
            com.inmobi.media.C8 r1 = new com.inmobi.media.C8     // Catch:{ JSONException -> 0x0357 }
            com.inmobi.commons.core.configs.AdConfig r5 = r7.m     // Catch:{ JSONException -> 0x0357 }
            if (r5 == 0) goto L_0x0378
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r5 = r5.getRendering()     // Catch:{ JSONException -> 0x0357 }
            if (r5 == 0) goto L_0x0378
            boolean r5 = r5.getEnablePubMuteControl()     // Catch:{ JSONException -> 0x0357 }
            r26 = r5
            goto L_0x037a
        L_0x0378:
            r26 = 0
        L_0x037a:
            r15 = r1
            r16 = r39
            r17 = r21
            r21 = r9
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch:{ JSONException -> 0x0357 }
            r1.a((java.util.HashMap) r3)     // Catch:{ JSONException -> 0x0357 }
            if (r2 > 0) goto L_0x038d
            r4 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x038e
        L_0x038d:
            r4 = r2
        L_0x038e:
            r1.c(r4)     // Catch:{ JSONException -> 0x0357 }
            r10 = r57
            r1.c(r10)     // Catch:{ JSONException -> 0x0357 }
            r1.w = r0     // Catch:{ JSONException -> 0x0357 }
            if (r0 != 0) goto L_0x039b
            goto L_0x039d
        L_0x039b:
            r0.w = r1     // Catch:{ JSONException -> 0x0357 }
        L_0x039d:
            if (r13 == 0) goto L_0x03a2
            r1.d(r13)     // Catch:{ JSONException -> 0x0357 }
        L_0x03a2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x0357 }
            r0 = r1
            r2 = r7
            r50 = r28
            r51 = r30
            r20 = r39
        L_0x03ac:
            r3 = 1
            goto L_0x08de
        L_0x03af:
            r0 = move-exception
        L_0x03b0:
            r39 = r13
            goto L_0x0358
        L_0x03b3:
            r0 = move-exception
            r35 = r10
            goto L_0x03b0
        L_0x03b7:
            r35 = r10
            r39 = r20
            r38 = r26
            r10 = r57
            java.lang.String r0 = "TIMER"
            boolean r0 = r14.equals(r0)     // Catch:{ JSONException -> 0x0465 }
            if (r0 != 0) goto L_0x03d2
            r2 = r14
            r50 = r28
            r51 = r30
            r49 = r35
            r20 = r39
            goto L_0x012e
        L_0x03d2:
            r1 = r54
            r2 = r4
            r3 = r6
            r4 = r5
            r5 = r11
            r8 = r22
            r6 = r9
            com.inmobi.media.E7 r0 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x0465 }
            boolean r1 = r15.has(r8)     // Catch:{ JSONException -> 0x0465 }
            if (r1 == 0) goto L_0x03f0
            org.json.JSONObject r1 = r15.getJSONObject(r8)     // Catch:{ JSONException -> 0x0357 }
            com.inmobi.media.o8 r1 = r7.q(r1)     // Catch:{ JSONException -> 0x0357 }
            r2 = r24
            goto L_0x03f4
        L_0x03f0:
            r2 = r24
            r1 = r27
        L_0x03f4:
            boolean r3 = r15.has(r2)     // Catch:{ JSONException -> 0x0465 }
            if (r3 == 0) goto L_0x0403
            org.json.JSONObject r2 = r15.getJSONObject(r2)     // Catch:{ JSONException -> 0x0357 }
            com.inmobi.media.o8 r2 = r7.q(r2)     // Catch:{ JSONException -> 0x0357 }
            goto L_0x0405
        L_0x0403:
            r2 = r27
        L_0x0405:
            java.lang.String r3 = "displayTimer"
            r4 = 1
            boolean r3 = r15.optBoolean(r3, r4)     // Catch:{ JSONException -> 0x0461 }
            com.inmobi.media.p8 r5 = new com.inmobi.media.p8     // Catch:{ JSONException -> 0x0461 }
            r5.<init>(r1, r2)     // Catch:{ JSONException -> 0x0461 }
            com.inmobi.media.q8 r1 = new com.inmobi.media.q8     // Catch:{ JSONException -> 0x0461 }
            r2 = r21
            r13 = r39
            r1.<init>(r13, r2, r0, r5)     // Catch:{ JSONException -> 0x0447 }
            r1.a(r3)     // Catch:{ JSONException -> 0x0447 }
            r2 = r23
            boolean r0 = r15.has(r2)     // Catch:{ JSONException -> 0x0447 }
            if (r0 == 0) goto L_0x0456
            java.lang.Object r0 = r15.get(r2)     // Catch:{ JSONException -> 0x0447 }
            java.lang.String r2 = "null cannot be cast to non-null type org.json.JSONObject"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r2)     // Catch:{ JSONException -> 0x0447 }
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch:{ JSONException -> 0x0447 }
            r2 = r19
            boolean r3 = r0.has(r2)     // Catch:{ JSONException -> 0x0447 }
            if (r3 == 0) goto L_0x0456
            java.lang.String r0 = r0.getString(r2)     // Catch:{ JSONException -> 0x0447 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ JSONException -> 0x0447 }
            byte r0 = a((java.lang.String) r0)     // Catch:{ JSONException -> 0x0447 }
            r1.a((byte) r0)     // Catch:{ JSONException -> 0x0447 }
            goto L_0x0456
        L_0x0447:
            r0 = move-exception
        L_0x0448:
            r3 = r4
        L_0x0449:
            r2 = r7
        L_0x044a:
            r20 = r13
        L_0x044c:
            r50 = r28
            r51 = r30
            r5 = r31
            r4 = r35
            goto L_0x08c7
        L_0x0456:
            r1.c(r10)     // Catch:{ JSONException -> 0x0447 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x0447 }
            r27 = r1
            r3 = r4
            r2 = r7
            goto L_0x01b7
        L_0x0461:
            r0 = move-exception
            r13 = r39
            goto L_0x0448
        L_0x0465:
            r0 = move-exception
            r13 = r39
            r4 = 1
            goto L_0x0448
        L_0x046a:
            r13 = r20
            r2 = r21
            r38 = r26
            r0 = r35
            r3 = 1
            r12 = 0
            r35 = r10
            r10 = r57
            boolean r1 = r14.equals(r0)     // Catch:{ JSONException -> 0x048e }
            if (r1 != 0) goto L_0x048a
        L_0x047e:
            r4 = r3
        L_0x047f:
            r20 = r13
            r2 = r14
            r50 = r28
            r51 = r30
            r49 = r35
            goto L_0x0755
        L_0x048a:
            r19 = r2
            goto L_0x051e
        L_0x048e:
            r0 = move-exception
            goto L_0x0449
        L_0x0490:
            r35 = r10
            r13 = r20
            r2 = r21
            r38 = r26
            r3 = 1
            r10 = r57
            java.lang.String r0 = "TEXT"
            boolean r0 = r14.equals(r0)     // Catch:{ JSONException -> 0x04c9 }
            if (r0 != 0) goto L_0x04a4
            goto L_0x047e
        L_0x04a4:
            r1 = r54
            r8 = r2
            r2 = r4
            r15 = r3
            r3 = r6
            r4 = r5
            r5 = r11
            r6 = r9
            com.inmobi.media.m8 r0 = r1.c(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x04c3 }
            com.inmobi.media.n8 r1 = new com.inmobi.media.n8     // Catch:{ JSONException -> 0x04c3 }
            r1.<init>(r13, r8, r0, r12)     // Catch:{ JSONException -> 0x04c3 }
            r1.c(r10)     // Catch:{ JSONException -> 0x04c3 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x04c3 }
            r27 = r1
            r2 = r7
            r20 = r13
            r3 = r15
            goto L_0x01b9
        L_0x04c3:
            r0 = move-exception
            r2 = r7
            r20 = r13
            r3 = r15
            goto L_0x044c
        L_0x04c9:
            r0 = move-exception
            r15 = r3
            goto L_0x0449
        L_0x04cd:
            r35 = r10
            r13 = r20
            r8 = r21
            r38 = r26
            r12 = 1
            r10 = r57
            java.lang.String r0 = "ICON"
            boolean r0 = r14.equals(r0)     // Catch:{ JSONException -> 0x0501 }
            if (r0 != 0) goto L_0x04e2
            r4 = r12
            goto L_0x047f
        L_0x04e2:
            r1 = r54
            r2 = r4
            r3 = r6
            r4 = r5
            r5 = r11
            r6 = r9
            com.inmobi.media.E7 r0 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x0501 }
            com.inmobi.media.T7 r1 = new com.inmobi.media.T7     // Catch:{ JSONException -> 0x0501 }
            java.lang.String r2 = r54.l((org.json.JSONObject) r55)     // Catch:{ JSONException -> 0x0501 }
            r1.<init>(r13, r8, r0, r2)     // Catch:{ JSONException -> 0x0501 }
            r1.c(r10)     // Catch:{ JSONException -> 0x0501 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x0501 }
            r27 = r1
            r2 = r7
            r3 = r12
            goto L_0x01b7
        L_0x0501:
            r0 = move-exception
            r2 = r7
            r3 = r12
            goto L_0x044a
        L_0x0506:
            r13 = r20
            r19 = r21
            r38 = r26
            r0 = r35
            r3 = 1
            r12 = 0
            r35 = r10
            r10 = r57
            java.lang.String r1 = "GIF"
            boolean r1 = r14.equals(r1)     // Catch:{ JSONException -> 0x05c2 }
            if (r1 != 0) goto L_0x051e
            goto L_0x047e
        L_0x051e:
            r1 = r54
            r2 = r4
            r4 = r3
            r3 = r6
            r6 = r4
            r4 = r5
            r5 = r11
            r11 = r6
            r6 = r9
            com.inmobi.media.E7 r1 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x05c2 }
            boolean r2 = r15.isNull(r8)     // Catch:{ JSONException -> 0x05c2 }
            if (r2 != 0) goto L_0x056a
            org.json.JSONObject r2 = r15.getJSONObject(r8)     // Catch:{ JSONException -> 0x054e }
            r3 = r37
            boolean r2 = r2.isNull(r3)     // Catch:{ JSONException -> 0x054e }
            if (r2 != 0) goto L_0x0553
            org.json.JSONObject r2 = r15.getJSONObject(r8)     // Catch:{ JSONException -> 0x054e }
            java.lang.String r2 = r2.getString(r3)     // Catch:{ JSONException -> 0x054e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ JSONException -> 0x054e }
            java.lang.String r33 = b((java.lang.String) r2)     // Catch:{ JSONException -> 0x054e }
            goto L_0x0553
        L_0x054e:
            r0 = move-exception
            r2 = r7
            r3 = r11
            goto L_0x044a
        L_0x0553:
            org.json.JSONObject r2 = r15.getJSONObject(r8)     // Catch:{ JSONException -> 0x054e }
            r3 = r34
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ JSONException -> 0x054e }
            r3 = r32
            java.lang.String r2 = r2.optString(r3)     // Catch:{ JSONException -> 0x054e }
            r3 = r16
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ JSONException -> 0x054e }
            r17 = r33
            goto L_0x056c
        L_0x056a:
            r2 = r27
        L_0x056c:
            if (r25 == 0) goto L_0x0574
            boolean r3 = r25.isEmpty()     // Catch:{ JSONException -> 0x05c2 }
            if (r3 == 0) goto L_0x0587
        L_0x0574:
            r16 = r2
            r6 = r8
            r3 = r10
            r20 = r13
            r4 = r14
            r2 = r15
            r50 = r28
            r51 = r30
            r49 = r35
            r5 = r36
            r15 = r12
            goto L_0x05f6
        L_0x0587:
            boolean r0 = r0.equals(r14)     // Catch:{ JSONException -> 0x05c2 }
            if (r0 == 0) goto L_0x05cd
            java.lang.String r0 = r54.l((org.json.JSONObject) r55)     // Catch:{ JSONException -> 0x05c2 }
            com.inmobi.media.U7 r3 = new com.inmobi.media.U7     // Catch:{ JSONException -> 0x05c2 }
            r6 = r8
            r4 = r31
            r5 = r36
            r8 = r3
            r9 = r13
            r49 = r35
            r10 = r19
            r11 = r1
            r1 = r12
            r50 = r28
            r12 = r0
            r0 = r3
            r20 = r13
            r51 = r30
            r3 = r57
            r13 = r25
            r31 = r4
            r4 = r14
            r14 = r17
            r16 = r2
            r2 = r15
            r15 = r55
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ JSONException -> 0x05ba }
            goto L_0x05f4
        L_0x05ba:
            r0 = move-exception
        L_0x05bb:
            r2 = r7
            r5 = r31
            r4 = r49
            goto L_0x015f
        L_0x05c2:
            r0 = move-exception
            r20 = r13
            r4 = r14
            r50 = r28
            r51 = r30
            r49 = r35
            goto L_0x05bb
        L_0x05cd:
            r16 = r2
            r6 = r8
            r3 = r10
            r20 = r13
            r4 = r14
            r2 = r15
            r50 = r28
            r51 = r30
            r49 = r35
            r5 = r36
            r15 = r12
            java.lang.String r12 = r54.l((org.json.JSONObject) r55)     // Catch:{ JSONException -> 0x05ba }
            com.inmobi.media.S7 r0 = new com.inmobi.media.S7     // Catch:{ JSONException -> 0x05ba }
            r8 = r0
            r9 = r20
            r10 = r19
            r11 = r1
            r13 = r25
            r14 = r17
            r1 = r15
            r15 = r55
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ JSONException -> 0x05ba }
        L_0x05f4:
            r15 = r1
            goto L_0x0623
        L_0x05f6:
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r4)     // Catch:{ JSONException -> 0x05ba }
            if (r0 == 0) goto L_0x0610
            com.inmobi.media.U7 r0 = new com.inmobi.media.U7     // Catch:{ JSONException -> 0x05ba }
            java.lang.String r12 = r54.l((org.json.JSONObject) r55)     // Catch:{ JSONException -> 0x05ba }
            r8 = r0
            r9 = r20
            r10 = r19
            r11 = r1
            r13 = r17
            r14 = r55
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch:{ JSONException -> 0x05ba }
            goto L_0x0623
        L_0x0610:
            com.inmobi.media.S7 r0 = new com.inmobi.media.S7     // Catch:{ JSONException -> 0x05ba }
            java.lang.String r12 = r54.l((org.json.JSONObject) r55)     // Catch:{ JSONException -> 0x05ba }
            r8 = r0
            r9 = r20
            r10 = r19
            r11 = r1
            r13 = r17
            r14 = r55
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch:{ JSONException -> 0x05ba }
        L_0x0623:
            r0.c(r3)     // Catch:{ JSONException -> 0x05ba }
            org.json.JSONObject r1 = r2.optJSONObject(r6)     // Catch:{ JSONException -> 0x05ba }
            if (r1 == 0) goto L_0x0631
            boolean r12 = r1.optBoolean(r5, r15)     // Catch:{ JSONException -> 0x05ba }
            goto L_0x0632
        L_0x0631:
            r12 = r15
        L_0x0632:
            r0.i = r12     // Catch:{ JSONException -> 0x05ba }
            r7.b((com.inmobi.media.D7) r0, (org.json.JSONObject) r2)     // Catch:{ JSONException -> 0x05ba }
            if (r16 == 0) goto L_0x063e
            r2 = r16
            r0.a((java.lang.String) r2)     // Catch:{ JSONException -> 0x05ba }
        L_0x063e:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x05ba }
            r2 = r7
            goto L_0x03ac
        L_0x0643:
            r3 = r57
            r49 = r10
            r2 = r15
            r0 = r16
            r19 = r21
            r38 = r26
            r50 = r28
            r51 = r30
            r13 = r32
            r1 = r36
            r16 = r37
            r10 = r8
            r8 = r4
            r4 = r14
            r14 = r34
            java.lang.String r15 = "CTA"
            boolean r15 = r4.equals(r15)     // Catch:{ JSONException -> 0x0717 }
            if (r15 != 0) goto L_0x0668
            r2 = r4
            goto L_0x012e
        L_0x0668:
            boolean r15 = r2.isNull(r10)     // Catch:{ JSONException -> 0x0717 }
            if (r15 == 0) goto L_0x066f
            return r27
        L_0x066f:
            r15 = r1
            r1 = r54
            r7 = r2
            r2 = r8
            r8 = r3
            r36 = r15
            r15 = r16
            r3 = r6
            r6 = r4
            r4 = r5
            r5 = r11
            r11 = r6
            r6 = r9
            com.inmobi.media.K7 r16 = r1.b(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x0714 }
            org.json.JSONObject r1 = r7.optJSONObject(r10)     // Catch:{ JSONException -> 0x0714 }
            if (r1 == 0) goto L_0x069e
            boolean r1 = r1.isNull(r15)     // Catch:{ JSONException -> 0x0693 }
            r4 = 1
            if (r1 != r4) goto L_0x069f
            r1 = r33
            goto L_0x06ae
        L_0x0693:
            r0 = move-exception
            r4 = 1
        L_0x0695:
            r2 = r54
            r3 = r4
        L_0x0698:
            r5 = r31
            r4 = r49
            goto L_0x08c7
        L_0x069e:
            r4 = 1
        L_0x069f:
            org.json.JSONObject r1 = r7.getJSONObject(r10)     // Catch:{ JSONException -> 0x0710 }
            java.lang.String r1 = r1.getString(r15)     // Catch:{ JSONException -> 0x0710 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ JSONException -> 0x0710 }
            java.lang.String r1 = b((java.lang.String) r1)     // Catch:{ JSONException -> 0x0710 }
        L_0x06ae:
            org.json.JSONObject r2 = r7.getJSONObject(r10)     // Catch:{ JSONException -> 0x0710 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r14)     // Catch:{ JSONException -> 0x0710 }
            java.lang.String r2 = r2.optString(r13)     // Catch:{ JSONException -> 0x0710 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)     // Catch:{ JSONException -> 0x0710 }
            if (r25 == 0) goto L_0x06c4
            boolean r0 = r25.isEmpty()     // Catch:{ JSONException -> 0x06dc }
            if (r0 == 0) goto L_0x06c8
        L_0x06c4:
            r5 = r36
            r3 = 0
            goto L_0x06de
        L_0x06c8:
            com.inmobi.media.L7 r0 = new com.inmobi.media.L7     // Catch:{ JSONException -> 0x06dc }
            r13 = r0
            r14 = r20
            r5 = r36
            r3 = 0
            r15 = r19
            r17 = r12
            r18 = r25
            r19 = r1
            r13.<init>(r14, r15, r16, r17, r18, r19)     // Catch:{ JSONException -> 0x06dc }
            goto L_0x06ec
        L_0x06dc:
            r0 = move-exception
            goto L_0x0695
        L_0x06de:
            com.inmobi.media.L7 r0 = new com.inmobi.media.L7     // Catch:{ JSONException -> 0x0710 }
            r13 = r0
            r14 = r20
            r15 = r19
            r17 = r12
            r18 = r1
            r13.<init>(r14, r15, r16, r17, r18)     // Catch:{ JSONException -> 0x0710 }
        L_0x06ec:
            r0.c(r8)     // Catch:{ JSONException -> 0x0710 }
            org.json.JSONObject r1 = r7.optJSONObject(r10)     // Catch:{ JSONException -> 0x0710 }
            if (r1 == 0) goto L_0x06fa
            boolean r12 = r1.optBoolean(r5, r3)     // Catch:{ JSONException -> 0x06dc }
            goto L_0x06fb
        L_0x06fa:
            r12 = r3
        L_0x06fb:
            r0.i = r12     // Catch:{ JSONException -> 0x0710 }
            r12 = r7
            r7 = r54
            r7.b((com.inmobi.media.D7) r0, (org.json.JSONObject) r12)     // Catch:{ JSONException -> 0x070c }
            r0.a((java.lang.String) r2)     // Catch:{ JSONException -> 0x070c }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x070c }
            r27 = r0
            goto L_0x0774
        L_0x070c:
            r0 = move-exception
        L_0x070d:
            r3 = r4
            r2 = r7
            goto L_0x0698
        L_0x0710:
            r0 = move-exception
        L_0x0711:
            r7 = r54
            goto L_0x070d
        L_0x0714:
            r0 = move-exception
            r4 = 1
            goto L_0x0711
        L_0x0717:
            r0 = move-exception
            r11 = r4
            r4 = 1
            goto L_0x070d
        L_0x071b:
            r49 = r10
            r11 = r14
            r38 = r26
            r50 = r28
            r51 = r30
            r4 = 1
            java.lang.String r0 = "RATING"
            boolean r0 = r11.equals(r0)     // Catch:{ JSONException -> 0x070c }
            if (r0 != 0) goto L_0x072f
            r2 = r11
            goto L_0x0755
        L_0x072f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x070c }
            goto L_0x0774
        L_0x0732:
            r1 = r57
            r49 = r10
            r2 = r14
            r12 = r15
            r0 = r16
            r19 = r21
            r38 = r26
            r50 = r28
            r51 = r30
            r13 = r32
            r14 = r34
            r52 = r36
            r15 = r37
            r10 = r8
            r8 = r4
            r4 = 1
            java.lang.String r3 = "CONTAINER"
            boolean r3 = r2.equals(r3)     // Catch:{ JSONException -> 0x070c }
            if (r3 != 0) goto L_0x077a
        L_0x0755:
            com.inmobi.media.f5 r0 = r7.n     // Catch:{ JSONException -> 0x0770 }
            if (r0 == 0) goto L_0x0774
            java.lang.String r1 = "Unknown assetType ( null ) received in adResponse"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x0770 }
            r3 = r49
            r0.b(r3, r1)     // Catch:{ JSONException -> 0x0765 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x0765 }
            goto L_0x0774
        L_0x0765:
            r0 = move-exception
        L_0x0766:
            r2 = r7
            r5 = r31
            r53 = r4
            r4 = r3
            r3 = r53
            goto L_0x08c7
        L_0x0770:
            r0 = move-exception
            r3 = r49
            goto L_0x0766
        L_0x0774:
            r3 = r4
            r2 = r7
        L_0x0776:
            r0 = r27
            goto L_0x08de
        L_0x077a:
            r7 = r1
            r3 = r49
            r1 = r54
            r2 = r8
            r8 = r3
            r3 = r6
            r6 = r4
            r4 = r5
            r5 = r11
            r11 = r6
            r6 = r9
            com.inmobi.media.E7 r1 = r1.a(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x07ab }
            boolean r2 = r12.isNull(r10)     // Catch:{ JSONException -> 0x07ab }
            if (r2 != 0) goto L_0x07c5
            org.json.JSONObject r2 = r12.getJSONObject(r10)     // Catch:{ JSONException -> 0x07ab }
            boolean r2 = r2.isNull(r15)     // Catch:{ JSONException -> 0x07ab }
            if (r2 != 0) goto L_0x07b2
            org.json.JSONObject r2 = r12.getJSONObject(r10)     // Catch:{ JSONException -> 0x07ab }
            java.lang.String r2 = r2.getString(r15)     // Catch:{ JSONException -> 0x07ab }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ JSONException -> 0x07ab }
            java.lang.String r33 = b((java.lang.String) r2)     // Catch:{ JSONException -> 0x07ab }
            goto L_0x07b2
        L_0x07ab:
            r0 = move-exception
            r2 = r54
            r4 = r8
            r3 = r11
            goto L_0x01ab
        L_0x07b2:
            org.json.JSONObject r2 = r12.getJSONObject(r10)     // Catch:{ JSONException -> 0x07ab }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r14)     // Catch:{ JSONException -> 0x07ab }
            java.lang.String r2 = r2.optString(r13)     // Catch:{ JSONException -> 0x07ab }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)     // Catch:{ JSONException -> 0x07ab }
            r3 = r18
            r17 = r33
            goto L_0x07c9
        L_0x07c5:
            r3 = r18
            r2 = r27
        L_0x07c9:
            boolean r0 = r9.has(r3)     // Catch:{ JSONException -> 0x07ab }
            if (r0 == 0) goto L_0x07db
            java.lang.String r0 = r9.getString(r3)     // Catch:{ JSONException -> 0x07ab }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ JSONException -> 0x07ab }
            byte r0 = i((java.lang.String) r0)     // Catch:{ JSONException -> 0x07ab }
            goto L_0x07dc
        L_0x07db:
            r0 = 0
        L_0x07dc:
            if (r25 == 0) goto L_0x07e4
            boolean r3 = r25.isEmpty()     // Catch:{ JSONException -> 0x080f }
            if (r3 == 0) goto L_0x07eb
        L_0x07e4:
            r4 = r8
            r6 = r10
            r3 = r11
            r15 = r12
            r5 = r31
            goto L_0x0815
        L_0x07eb:
            com.inmobi.media.H7 r3 = new com.inmobi.media.H7     // Catch:{ JSONException -> 0x080f }
            r4 = r8
            r8 = r3
            r9 = r20
            r6 = r10
            r5 = r31
            r10 = r19
            r15 = r11
            r11 = r1
            r1 = r12
            r12 = r25
            r13 = r17
            r14 = r55
            r16 = r3
            r3 = r15
            r15 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ JSONException -> 0x080a }
            r15 = r1
        L_0x0807:
            r0 = r16
            goto L_0x0827
        L_0x080a:
            r0 = move-exception
        L_0x080b:
            r2 = r54
            goto L_0x08c7
        L_0x080f:
            r0 = move-exception
            r4 = r8
            r3 = r11
            r5 = r31
            goto L_0x080b
        L_0x0815:
            com.inmobi.media.H7 r16 = new com.inmobi.media.H7     // Catch:{ JSONException -> 0x080a }
            r8 = r16
            r9 = r20
            r10 = r19
            r11 = r1
            r12 = r17
            r13 = r55
            r14 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14)     // Catch:{ JSONException -> 0x080a }
            goto L_0x0807
        L_0x0827:
            r0.c(r7)     // Catch:{ JSONException -> 0x080a }
            r8 = r52
            r1 = 0
            boolean r9 = r15.optBoolean(r8, r1)     // Catch:{ JSONException -> 0x080a }
            r0.i = r9     // Catch:{ JSONException -> 0x080a }
            if (r2 == 0) goto L_0x0838
            r0.a((java.lang.String) r2)     // Catch:{ JSONException -> 0x080a }
        L_0x0838:
            r2 = r54
            r2.b((com.inmobi.media.D7) r0, (org.json.JSONObject) r15)     // Catch:{ JSONException -> 0x089a }
            java.lang.String r9 = "assetValue"
            org.json.JSONArray r9 = r15.getJSONArray(r9)     // Catch:{ JSONException -> 0x089a }
            r12 = r1
        L_0x0844:
            int r10 = r9.length()     // Catch:{ JSONException -> 0x089a }
            if (r12 >= r10) goto L_0x08b5
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x089a }
            r10.<init>()     // Catch:{ JSONException -> 0x089a }
            r10.append(r7)     // Catch:{ JSONException -> 0x089a }
            java.lang.String r11 = ".assetValue["
            r10.append(r11)     // Catch:{ JSONException -> 0x089a }
            r10.append(r12)     // Catch:{ JSONException -> 0x089a }
            r11 = 93
            r10.append(r11)     // Catch:{ JSONException -> 0x089a }
            java.lang.String r10 = r10.toString()     // Catch:{ JSONException -> 0x089a }
            org.json.JSONObject r11 = r9.getJSONObject(r12)     // Catch:{ JSONException -> 0x089a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)     // Catch:{ JSONException -> 0x089a }
            java.lang.String r13 = r2.k((org.json.JSONObject) r11)     // Catch:{ JSONException -> 0x089a }
            java.lang.String r13 = c((java.lang.String) r13)     // Catch:{ JSONException -> 0x089a }
            com.inmobi.media.D7 r13 = r2.a((org.json.JSONObject) r11, (java.lang.String) r13, (java.lang.String) r10)     // Catch:{ JSONException -> 0x089a }
            if (r13 != 0) goto L_0x089c
            com.inmobi.media.f5 r10 = r2.n     // Catch:{ JSONException -> 0x089a }
            if (r10 == 0) goto L_0x08b3
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x089a }
            r13.<init>()     // Catch:{ JSONException -> 0x089a }
            java.lang.String r14 = "Cannot build asset from JSON: "
            r13.append(r14)     // Catch:{ JSONException -> 0x089a }
            r13.append(r11)     // Catch:{ JSONException -> 0x089a }
            r11 = 32
            r13.append(r11)     // Catch:{ JSONException -> 0x089a }
            java.lang.String r11 = r13.toString()     // Catch:{ JSONException -> 0x089a }
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10     // Catch:{ JSONException -> 0x089a }
            r10.b(r4, r11)     // Catch:{ JSONException -> 0x089a }
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x089a }
            goto L_0x08b3
        L_0x089a:
            r0 = move-exception
            goto L_0x08c7
        L_0x089c:
            r13.c(r10)     // Catch:{ JSONException -> 0x089a }
            r13.a((com.inmobi.media.H7) r0)     // Catch:{ JSONException -> 0x089a }
            org.json.JSONObject r10 = r15.optJSONObject(r6)     // Catch:{ JSONException -> 0x089a }
            if (r10 == 0) goto L_0x08ad
            boolean r10 = r10.optBoolean(r8, r1)     // Catch:{ JSONException -> 0x089a }
            goto L_0x08ae
        L_0x08ad:
            r10 = r1
        L_0x08ae:
            r0.i = r10     // Catch:{ JSONException -> 0x089a }
            r0.a(r13)     // Catch:{ JSONException -> 0x089a }
        L_0x08b3:
            int r12 = r12 + r3
            goto L_0x0844
        L_0x08b5:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ JSONException -> 0x089a }
            r27 = r0
            goto L_0x0776
        L_0x08bb:
            r0 = move-exception
            r2 = r7
            r5 = r8
            r4 = r10
            r38 = r26
            r50 = r28
            r51 = r30
            goto L_0x015f
        L_0x08c7:
            com.inmobi.media.f5 r1 = r2.n
            if (r1 == 0) goto L_0x0776
            java.lang.String r6 = "Exception while building assetTypes - "
            java.lang.StringBuilder r5 = com.inmobi.media.C5871j6.a(r4, r5, r6)
            java.lang.String r0 = com.inmobi.media.D0.a(r0, r5)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r4, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x0776
        L_0x08de:
            if (r0 == 0) goto L_0x094e
            r1 = r50
            r0.b((byte) r1)
            r1 = r38
            r0.b((int) r1)
            r1 = r51
            r0.a((int) r1)
            com.inmobi.media.D7.d(r29)
            int r1 = r29.length()
            if (r1 <= 0) goto L_0x0906
            java.util.HashMap r1 = r2.k
            if (r1 == 0) goto L_0x0906
            r4 = r20
            r5 = r29
            r1.put(r4, r5)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x0908
        L_0x0906:
            r4 = r20
        L_0x0908:
            int r1 = r4.length()
            if (r1 <= 0) goto L_0x0921
            java.util.HashMap r1 = r2.j
            if (r1 == 0) goto L_0x0921
            boolean r1 = r1.containsKey(r4)
            if (r1 != 0) goto L_0x0921
            java.util.HashMap r1 = r2.j
            if (r1 == 0) goto L_0x0921
            r1.put(r4, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0921:
            java.util.HashMap r1 = r2.i
            r4 = r56
            if (r1 == 0) goto L_0x093d
            boolean r1 = r1.containsKey(r4)
            if (r1 != r3) goto L_0x093d
            java.util.HashMap r1 = r2.i
            if (r1 == 0) goto L_0x094e
            java.lang.Object r1 = r1.get(r4)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L_0x094e
            r1.add(r0)
            goto L_0x094e
        L_0x093d:
            java.util.HashMap r1 = r2.i
            if (r1 == 0) goto L_0x094e
            com.inmobi.media.D7[] r3 = new com.inmobi.media.D7[]{r0}
            java.util.ArrayList r3 = oOOO0O0O.oO0oO0.OooOO0O.ooOO(r3)
            r1.put(r4, r3)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x094e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(org.json.JSONObject, java.lang.String, java.lang.String):com.inmobi.media.D7");
    }

    public final void b(D7 d7, JSONObject jSONObject) {
        String str;
        String str2 = "";
        boolean z = false;
        if (!jSONObject.isNull("assetOnclick")) {
            JSONObject optJSONObject = jSONObject.optJSONObject("assetOnclick");
            if (optJSONObject == null || optJSONObject.isNull("itemUrl")) {
                C5810f5 f5Var = this.n;
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("P7", "Missing itemUrl on asset " + jSONObject);
                }
                str = str2;
            } else {
                str = jSONObject.getJSONObject("assetOnclick").getString("itemUrl");
                C8255OooO0o0.OooOO0o(str, "getString(...)");
                z = true;
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("assetOnclick");
            if (optJSONObject2 == null || !optJSONObject2.isNull("action")) {
                str2 = jSONObject.getJSONObject("assetOnclick").getString("action");
                C8255OooO0o0.OooOO0o(str2, "getString(...)");
                z = true;
            }
        } else {
            str = str2;
        }
        d7.b(str);
        d7.h = str2;
        d7.f = z;
    }

    public final Point b(JSONObject jSONObject, Point point) {
        try {
            JSONObject i2 = i(jSONObject);
            if (i2.isNull("finalGeometry")) {
                return point;
            }
            JSONArray jSONArray = i2.getJSONArray("finalGeometry");
            Point point2 = new Point();
            point2.x = a(jSONArray.getInt(0));
            point2.y = a(jSONArray.getInt(1));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    public final Point b(JSONObject jSONObject) {
        Point point = new Point();
        try {
            JSONObject i2 = i(jSONObject);
            if (i2.isNull("geometry")) {
                return point;
            }
            JSONArray jSONArray = i2.getJSONArray("geometry");
            point.x = a(jSONArray.getInt(2));
            point.y = a(jSONArray.getInt(3));
            return point;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetDimensions - ")));
            }
        }
    }

    public static String b(String str) {
        Locale locale = Locale.US;
        C8255OooO0o0.OooOO0o(locale, "US");
        String upperCase = str.toUpperCase(locale);
        C8255OooO0o0.OooOO0o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(upperCase.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, upperCase, i2);
        switch (a2.hashCode()) {
            case -2084521848:
                if (a2.equals("DOWNLOAD")) {
                    return a2;
                }
                break;
            case -1038134325:
                if (a2.equals("EXTERNAL")) {
                    return a2;
                }
                break;
            case 69805756:
                if (a2.equals("INAPP")) {
                    return a2;
                }
                break;
            case 1411860198:
                if (a2.equals("DEEPLINK")) {
                    return a2;
                }
                break;
            case 1568475786:
                if (a2.equals("EMBEDDED")) {
                    return a2;
                }
                break;
        }
        return "EXTERNAL";
    }

    public final K7 b(Point point, Point point2, Point point3, Point point4, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2;
        int i3;
        int i4;
        JSONObject optJSONObject;
        String str7;
        String str8;
        String str9;
        String str10;
        int i5;
        Point point5 = point;
        Point point6 = point2;
        Point point7 = point3;
        Point point8 = point4;
        JSONObject jSONObject2 = jSONObject;
        String str11 = "straight";
        String str12 = "#ff000000";
        if (!jSONObject2.isNull("border") && (optJSONObject = jSONObject2.optJSONObject("border")) != null && !optJSONObject.isNull("style")) {
            String string = optJSONObject.getString("style");
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            String e2 = e(string);
            if (!optJSONObject.isNull("corner")) {
                String string2 = optJSONObject.getString("corner");
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                str11 = d(string2);
            }
            if (optJSONObject.isNull("color")) {
                str9 = e2;
                str8 = str7;
                str10 = str12;
            } else {
                String string3 = optJSONObject.getString("color");
                C8255OooO0o0.OooOO0o(string3, "getString(...)");
                int length = string3.length() - 1;
                int i6 = 0;
                boolean z = false;
                while (true) {
                    str9 = e2;
                    if (i6 > length) {
                        str8 = str7;
                        i5 = 1;
                        break;
                    }
                    str8 = str7;
                    boolean z2 = C8255OooO0o0.OooOOo(string3.charAt(!z ? i6 : length), 32) <= 0;
                    if (z) {
                        i5 = 1;
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (!z2) {
                        e2 = str9;
                        str7 = str8;
                        z = true;
                    } else {
                        i6++;
                    }
                    e2 = str9;
                    str7 = str8;
                }
                str10 = C5857i7.a(length, i5, string3, i6);
            }
            str = str10;
            str3 = str9;
            str2 = str8;
        } else {
            str2 = str11;
            str = str12;
            str3 = "none";
        }
        if (jSONObject2.isNull(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
            str4 = "#00000000";
            str5 = str12;
        } else {
            String string4 = jSONObject2.getString(TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
            C8255OooO0o0.OooOO0o(string4, "getString(...)");
            int length2 = string4.length() - 1;
            boolean z3 = false;
            int i7 = 0;
            while (true) {
                if (i7 > length2) {
                    str5 = str12;
                    i4 = 1;
                    break;
                }
                str5 = str12;
                boolean z4 = C8255OooO0o0.OooOOo(string4.charAt(!z3 ? i7 : length2), 32) <= 0;
                if (z3) {
                    i4 = 1;
                    if (!z4) {
                        break;
                    }
                    length2--;
                } else if (!z4) {
                    str12 = str5;
                    z3 = true;
                } else {
                    i7++;
                }
                str12 = str5;
            }
            str4 = C5857i7.a(length2, i4, string4, i7);
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("text");
        try {
            String string5 = jSONObject3.getString("size");
            C8255OooO0o0.OooOO0o(string5, "getString(...)");
            int parseDouble = (int) Double.parseDouble(string5);
            if (jSONObject3.isNull("color")) {
                str6 = str5;
                i2 = parseDouble;
            } else {
                String string6 = jSONObject3.getString("color");
                C8255OooO0o0.OooOO0o(string6, "getString(...)");
                int length3 = string6.length() - 1;
                boolean z5 = false;
                int i8 = 0;
                while (true) {
                    if (i8 > length3) {
                        i2 = parseDouble;
                        i3 = 1;
                        break;
                    }
                    i2 = parseDouble;
                    boolean z6 = C8255OooO0o0.OooOOo(string6.charAt(!z5 ? i8 : length3), 32) <= 0;
                    if (z5) {
                        i3 = 1;
                        if (!z6) {
                            break;
                        }
                        length3--;
                    } else if (!z6) {
                        parseDouble = i2;
                        z5 = true;
                    } else {
                        i8++;
                    }
                    parseDouble = i2;
                }
                str6 = C5857i7.a(length3, i3, string6, i8);
            }
            ArrayList arrayList = new ArrayList();
            if (jSONObject3.isNull("style")) {
                arrayList.add("none");
            } else {
                int length4 = jSONObject3.getJSONArray("style").length();
                if (length4 == 0) {
                    arrayList.add("none");
                } else {
                    for (int i9 = 0; i9 < length4; i9++) {
                        String string7 = jSONObject3.getJSONArray("style").getString(i9);
                        C8255OooO0o0.OooOO0o(string7, "getString(...)");
                        arrayList.add(j(string7));
                    }
                }
            }
            C5963p8 p8Var = r8;
            C5963p8 p8Var2 = new C5963p8(q(jSONObject2.optJSONObject("startOffset")), q(jSONObject2.optJSONObject("timerDuration")));
            return new K7(point5.x, point5.y, point6.x, point6.y, point7.x, point7.y, point8.x, point8.y, str3, str2, str, str4, i2, str6, arrayList, p8Var);
        } catch (NumberFormatException e3) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", "Failure in building text asset! Text size should be an integer");
            }
            JSONException jSONException = new JSONException(e3.getMessage());
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e3));
            throw jSONException;
        }
    }

    public final void a(D7 d7, JSONObject jSONObject) {
        boolean z;
        String str;
        boolean z2 = true;
        String str2 = "";
        if (jSONObject.isNull("itemUrl")) {
            C5810f5 f5Var = this.n;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("P7", "Missing itemUrl on publisher onClick");
            }
            z = false;
            str = str2;
        } else {
            str = jSONObject.getString("itemUrl");
            C8255OooO0o0.OooOO0o(str, "getString(...)");
            z = true;
        }
        if (!jSONObject.isNull("action")) {
            str2 = jSONObject.getString("action");
            C8255OooO0o0.OooOO0o(str2, "getString(...)");
        } else {
            z2 = z;
        }
        d7.b(str);
        String optString = jSONObject.optString("fallbackUrl");
        C8255OooO0o0.OooOO0o(optString, "optString(...)");
        d7.a(optString);
        d7.h = str2;
        d7.f = z2;
        d7.u = jSONObject.optString("appBundleId");
    }

    public final boolean a(String str, JSONObject jSONObject) {
        if (jSONObject.isNull("geometry")) {
            return false;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("geometry");
            C8255OooO0o0.OooOO0(jSONArray);
            try {
                int i2 = jSONArray.getInt(2);
                int i3 = jSONArray.getInt(3);
                if (i2 > 0 && i3 > 0) {
                    switch (str.hashCode()) {
                        case -1919329183:
                            if (!str.equals("CONTAINER")) {
                                return false;
                            }
                            break;
                        case 67056:
                            if (!str.equals("CTA")) {
                                return false;
                            }
                            break;
                        case 70564:
                            if (!str.equals("GIF")) {
                                return false;
                            }
                            break;
                        case 2241657:
                            if (!str.equals("ICON")) {
                                return false;
                            }
                            break;
                        case 2571565:
                            if (!str.equals("TEXT")) {
                                return false;
                            }
                            break;
                        case 69775675:
                            if (!str.equals(ShareConstants.IMAGE_URL)) {
                                return false;
                            }
                            break;
                        case 79826725:
                            if (!str.equals("TIMER")) {
                                return false;
                            }
                            break;
                        case 81665115:
                            if (!str.equals(ShareConstants.VIDEO_URL)) {
                                return false;
                            }
                            break;
                        case 1942407129:
                            if (str.equals("WEBVIEW")) {
                                break;
                            } else {
                                return false;
                            }
                        default:
                            return false;
                    }
                    if (jSONObject.isNull("text")) {
                        return false;
                    }
                    try {
                        String string = jSONObject.getJSONObject("text").getString("size");
                        C8255OooO0o0.OooOO0o(string, "getString(...)");
                        if (((int) Double.parseDouble(string)) <= 0) {
                            return false;
                        }
                        return true;
                    } catch (NumberFormatException e2) {
                        C5810f5 f5Var = this.n;
                        if (f5Var != null) {
                            ((C5825g5) f5Var).b("P7", "Failure in validating text asset! Text size should be an integer");
                        }
                        C6058w5 w5Var = C6058w5.a;
                        C6058w5.d.a(new C5777d2(e2));
                        return false;
                    }
                }
            } catch (JSONException e3) {
                C5810f5 f5Var2 = this.n;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).b("P7", "Exception while getting geometry - " + e3.getMessage());
                }
            }
            return false;
        } catch (JSONException e4) {
            C5810f5 f5Var3 = this.n;
            if (f5Var3 == null) {
                return false;
            }
            ((C5825g5) f5Var3).b("P7", D0.a(e4, C5871j6.a("P7", "TAG", "Exception while getting assetStyle - ")));
            return false;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c8, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00cc, code lost:
        r8 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d5, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00df, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e9, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00fe, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0108, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x011d, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0126, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x012f, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0138, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0141, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x014a, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0158, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0161, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x016a, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0173, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x017c, code lost:
        if (r11.equals(r12) == false) goto L_0x017e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.C6033u8 a(int r18, java.lang.String r19, org.json.JSONObject r20) {
        /*
            r17 = this;
            r1 = r19
            r0 = r20
            java.lang.String r2 = "params"
            java.lang.String r3 = "url"
            boolean r4 = r0.isNull(r3)
            java.lang.String r5 = "getString(...)"
            r6 = 0
            if (r4 == 0) goto L_0x0014
            java.lang.String r3 = ""
            goto L_0x004c
        L_0x0014:
            java.lang.String r3 = r0.getString(r3)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)
            int r4 = r3.length()
            r7 = 1
            int r4 = r4 - r7
            r8 = r6
            r9 = r8
        L_0x0023:
            if (r8 > r4) goto L_0x0048
            if (r9 != 0) goto L_0x0029
            r10 = r8
            goto L_0x002a
        L_0x0029:
            r10 = r4
        L_0x002a:
            char r10 = r3.charAt(r10)
            r11 = 32
            int r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r10, r11)
            if (r10 > 0) goto L_0x0038
            r10 = r7
            goto L_0x0039
        L_0x0038:
            r10 = r6
        L_0x0039:
            if (r9 != 0) goto L_0x0042
            if (r10 != 0) goto L_0x003f
            r9 = r7
            goto L_0x0023
        L_0x003f:
            int r8 = r8 + 1
            goto L_0x0023
        L_0x0042:
            if (r10 != 0) goto L_0x0045
            goto L_0x0048
        L_0x0045:
            int r4 = r4 + -1
            goto L_0x0023
        L_0x0048:
            java.lang.String r3 = com.inmobi.media.C5857i7.a(r4, r7, r3, r8)
        L_0x004c:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r7 = "VideoImpression"
            boolean r8 = r7.equals(r1)
            r9 = 0
            if (r8 == 0) goto L_0x019f
            java.lang.String r8 = "events"
            org.json.JSONArray r8 = r0.optJSONArray(r8)
            int r10 = r3.length()
            if (r10 != 0) goto L_0x0067
            goto L_0x007b
        L_0x0067:
            java.lang.String r10 = "http"
            boolean r11 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r3, r10, r6)
            if (r11 == 0) goto L_0x0075
            boolean r11 = android.webkit.URLUtil.isValidUrl(r3)
            if (r11 == 0) goto L_0x007b
        L_0x0075:
            boolean r10 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r3, r10, r6)
            if (r10 != 0) goto L_0x007e
        L_0x007b:
            if (r8 != 0) goto L_0x007e
            return r9
        L_0x007e:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            if (r8 == 0) goto L_0x0199
            int r10 = r8.length()
        L_0x0089:
            if (r6 >= r10) goto L_0x0199
            java.lang.String r11 = r8.getString(r6)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            java.lang.String r13 = "start"
            java.lang.String r14 = "creativeView"
            java.lang.String r15 = "Impression"
            r16 = r8
            java.lang.String r8 = "unknown"
            if (r12 == 0) goto L_0x00a1
            goto L_0x017e
        L_0x00a1:
            if (r11 == 0) goto L_0x017e
            int r12 = r11.hashCode()
            switch(r12) {
                case -1638835128: goto L_0x0176;
                case -1337830390: goto L_0x016d;
                case -934426579: goto L_0x0164;
                case -840405966: goto L_0x015b;
                case -599445191: goto L_0x0152;
                case -284840886: goto L_0x014d;
                case -174104201: goto L_0x0144;
                case 3327206: goto L_0x013b;
                case 3363353: goto L_0x0132;
                case 94750088: goto L_0x0129;
                case 96784904: goto L_0x0120;
                case 106440182: goto L_0x0117;
                case 109757538: goto L_0x010c;
                case 110066619: goto L_0x0102;
                case 113951609: goto L_0x00f8;
                case 354294980: goto L_0x00ed;
                case 368426751: goto L_0x00e3;
                case 560220243: goto L_0x00d9;
                case 883937877: goto L_0x00cf;
                case 1342121331: goto L_0x00c2;
                case 1778167540: goto L_0x00b7;
                case 2114088489: goto L_0x00ac;
                default: goto L_0x00aa;
            }
        L_0x00aa:
            goto L_0x017e
        L_0x00ac:
            boolean r11 = r11.equals(r15)
            if (r11 != 0) goto L_0x00b4
            goto L_0x017e
        L_0x00b4:
            r8 = r15
            goto L_0x017e
        L_0x00b7:
            boolean r11 = r11.equals(r14)
            if (r11 != 0) goto L_0x00bf
            goto L_0x017e
        L_0x00bf:
            r8 = r14
            goto L_0x017e
        L_0x00c2:
            java.lang.String r12 = "closeEndCard"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x00cc:
            r8 = r12
            goto L_0x017e
        L_0x00cf:
            java.lang.String r12 = "page_view"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x00d9:
            java.lang.String r12 = "firstQuartile"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x00e3:
            java.lang.String r12 = "OMID_VIEWABILITY"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x00ed:
            boolean r11 = r11.equals(r7)
            if (r11 != 0) goto L_0x00f5
            goto L_0x017e
        L_0x00f5:
            r8 = r7
            goto L_0x017e
        L_0x00f8:
            java.lang.String r12 = "exitFullscreen"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0102:
            java.lang.String r12 = "fullscreen"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x010c:
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x0114
            goto L_0x017e
        L_0x0114:
            r8 = r13
            goto L_0x017e
        L_0x0117:
            java.lang.String r12 = "pause"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0120:
            java.lang.String r12 = "error"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0129:
            java.lang.String r12 = "click"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0132:
            java.lang.String r12 = "mute"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x013b:
            java.lang.String r12 = "load"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0144:
            java.lang.String r12 = "client_fill"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x014d:
            boolean r11 = r11.equals(r8)
            goto L_0x017e
        L_0x0152:
            java.lang.String r12 = "complete"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x015b:
            java.lang.String r12 = "unmute"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0164:
            java.lang.String r12 = "resume"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x016d:
            java.lang.String r12 = "thirdQuartile"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
            goto L_0x017e
        L_0x0176:
            java.lang.String r12 = "midpoint"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x00cc
        L_0x017e:
            boolean r11 = r14.equals(r8)
            if (r11 != 0) goto L_0x0190
            boolean r11 = r13.equals(r8)
            if (r11 != 0) goto L_0x0190
            boolean r11 = r15.equals(r8)
            if (r11 == 0) goto L_0x0193
        L_0x0190:
            r9.add(r8)
        L_0x0193:
            int r6 = r6 + 1
            r8 = r16
            goto L_0x0089
        L_0x0199:
            java.lang.String r6 = "referencedEvents"
            r4.put(r6, r9)
            goto L_0x01a6
        L_0x019f:
            boolean r6 = android.webkit.URLUtil.isValidUrl(r3)
            if (r6 != 0) goto L_0x01a6
            return r9
        L_0x01a6:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            boolean r7 = r0.isNull(r2)     // Catch:{ JSONException -> 0x01d6 }
            if (r7 != 0) goto L_0x01da
            org.json.JSONObject r0 = r0.getJSONObject(r2)     // Catch:{ JSONException -> 0x01d6 }
            java.util.Iterator r2 = r0.keys()     // Catch:{ JSONException -> 0x01d6 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ JSONException -> 0x01d6 }
        L_0x01bc:
            boolean r7 = r2.hasNext()     // Catch:{ JSONException -> 0x01d6 }
            if (r7 == 0) goto L_0x01da
            java.lang.Object r7 = r2.next()     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ JSONException -> 0x01d6 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ JSONException -> 0x01d6 }
            java.lang.String r8 = r0.getString(r7)     // Catch:{ JSONException -> 0x01d6 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r5)     // Catch:{ JSONException -> 0x01d6 }
            r6.put(r7, r8)     // Catch:{ JSONException -> 0x01d6 }
            goto L_0x01bc
        L_0x01d6:
            r0 = move-exception
            r2 = r17
            goto L_0x01dd
        L_0x01da:
            r2 = r17
            goto L_0x01ea
        L_0x01dd:
            com.inmobi.media.f5 r5 = r2.n
            if (r5 == 0) goto L_0x01ea
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5
            java.lang.String r7 = "P7"
            java.lang.String r8 = "Failed to parser tracker.params"
            r5.a(r7, r8, r0)
        L_0x01ea:
            com.inmobi.media.u8 r0 = new com.inmobi.media.u8
            r5 = r18
            r0.<init>(r3, r5, r1, r6)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>(r4)
            r0.e = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(int, java.lang.String, org.json.JSONObject):com.inmobi.media.u8");
    }

    public final C5893kd a(JSONObject jSONObject, String str, D7 d7) {
        AdConfig.VastVideoConfig vastVideo;
        if (C8337OooOOo0.o00Oo0(k(jSONObject), ShareConstants.VIDEO_URL, true)) {
            try {
                if (jSONObject.isNull("assetValue")) {
                    return null;
                }
                if (d7 instanceof C8) {
                    Object obj = ((C8) d7).e;
                    if (obj instanceof C5893kd) {
                        return (C5893kd) obj;
                    }
                    return null;
                }
                AdConfig adConfig = this.m;
                if (adConfig == null || (vastVideo = adConfig.getVastVideo()) == null) {
                    return null;
                }
                return new C5803ed(vastVideo, this.n).a(str);
            } catch (JSONException e2) {
                C5810f5 f5Var = this.n;
                if (f5Var != null) {
                    ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting videoDescriptor - ")));
                }
            }
        }
        return null;
    }

    public final Point a(JSONObject jSONObject, Point point) {
        try {
            JSONObject i2 = i(jSONObject);
            if (i2.isNull("finalGeometry")) {
                return point;
            }
            JSONArray jSONArray = i2.getJSONArray("finalGeometry");
            Point point2 = new Point();
            point2.x = a(jSONArray.getInt(2));
            point2.y = a(jSONArray.getInt(3));
            return point2;
        } catch (JSONException unused) {
            return point;
        }
    }

    public final int a(JSONObject jSONObject, boolean z) {
        try {
            JSONObject c2 = c(jSONObject);
            String str = z ? "delay" : "hideAfterDelay";
            if (c2.isNull(str)) {
                return -1;
            }
            int i2 = c2.getInt(str);
            if (3 != e(jSONObject)) {
                if (4 != e(jSONObject)) {
                    return -1;
                }
                if (i2 != 0) {
                    if (1 > i2 || i2 >= 101) {
                        return -1;
                    }
                    int[] iArr = {25, 50, 75, 100};
                    double d2 = Double.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < 4; i4++) {
                        int i5 = i2 - iArr[i4];
                        double d3 = (double) (i5 * i5);
                        if (d3 < d2) {
                            i3 = i4;
                            d2 = d3;
                        }
                    }
                    return iArr[i3];
                }
            }
            return i2;
        } catch (JSONException e2) {
            C5810f5 f5Var = this.n;
            if (f5Var == null) {
                return -1;
            }
            ((C5825g5) f5Var).b("P7", D0.a(e2, C5871j6.a("P7", "TAG", "Exception while getting assetDisplayOnDelay - ")));
            return -1;
        }
    }

    public static byte a(String str) {
        Locale locale = Locale.US;
        C8255OooO0o0.OooOO0o(locale, "US");
        String upperCase = str.toUpperCase(locale);
        C8255OooO0o0.OooOO0o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        int length = upperCase.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(upperCase.charAt(!z ? i2 : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i2++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        String a2 = C5857i7.a(length, 1, upperCase, i2);
        if (!C8255OooO0o0.OooO0o(a2, "NONE") && C8255OooO0o0.OooO0o(a2, "EXIT")) {
            return 1;
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:75:0x013a, code lost:
        if (r6.equals(r7) == false) goto L_0x0154;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0144, code lost:
        if (r6.equals("fill") == false) goto L_0x0154;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x014d, code lost:
        if (r6.equals(r7) == false) goto L_0x0154;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.E7 a(android.graphics.Point r32, android.graphics.Point r33, android.graphics.Point r34, android.graphics.Point r35, org.json.JSONObject r36) {
        /*
            r31 = this;
            r0 = r31
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = r35
            r5 = r36
            java.lang.String r6 = "border"
            boolean r7 = r5.isNull(r6)
            java.lang.String r8 = "none"
            r9 = 32
            java.lang.String r10 = "#ff000000"
            java.lang.String r11 = "straight"
            java.lang.String r12 = "getString(...)"
            r14 = 1
            if (r7 == 0) goto L_0x0027
        L_0x001f:
            r26 = r8
            r28 = r10
            r27 = r11
            goto L_0x0093
        L_0x0027:
            org.json.JSONObject r6 = r5.optJSONObject(r6)
            if (r6 == 0) goto L_0x001f
            java.lang.String r7 = "style"
            boolean r15 = r6.isNull(r7)
            if (r15 != 0) goto L_0x001f
            java.lang.String r7 = r6.getString(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r12)
            java.lang.String r8 = e((java.lang.String) r7)
            java.lang.String r7 = "corner"
            boolean r15 = r6.isNull(r7)
            if (r15 == 0) goto L_0x0049
            goto L_0x0054
        L_0x0049:
            java.lang.String r7 = r6.getString(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r12)
            java.lang.String r11 = d((java.lang.String) r7)
        L_0x0054:
            java.lang.String r7 = "color"
            boolean r15 = r6.isNull(r7)
            if (r15 == 0) goto L_0x005d
            goto L_0x001f
        L_0x005d:
            java.lang.String r6 = r6.getString(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r12)
            int r7 = r6.length()
            int r7 = r7 - r14
            r10 = 0
            r15 = 0
        L_0x006b:
            if (r10 > r7) goto L_0x008e
            if (r15 != 0) goto L_0x0071
            r13 = r10
            goto L_0x0072
        L_0x0071:
            r13 = r7
        L_0x0072:
            char r13 = r6.charAt(r13)
            int r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r13, r9)
            if (r13 > 0) goto L_0x007e
            r13 = r14
            goto L_0x007f
        L_0x007e:
            r13 = 0
        L_0x007f:
            if (r15 != 0) goto L_0x0088
            if (r13 != 0) goto L_0x0085
            r15 = r14
            goto L_0x006b
        L_0x0085:
            int r10 = r10 + 1
            goto L_0x006b
        L_0x0088:
            if (r13 != 0) goto L_0x008b
            goto L_0x008e
        L_0x008b:
            int r7 = r7 + -1
            goto L_0x006b
        L_0x008e:
            java.lang.String r10 = com.inmobi.media.C5857i7.a(r7, r14, r6, r10)
            goto L_0x001f
        L_0x0093:
            java.lang.String r6 = "backgroundColor"
            boolean r7 = r5.isNull(r6)
            if (r7 == 0) goto L_0x00a0
            java.lang.String r6 = "#00000000"
        L_0x009d:
            r29 = r6
            goto L_0x00d6
        L_0x00a0:
            java.lang.String r6 = r5.getString(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r12)
            int r7 = r6.length()
            int r7 = r7 - r14
            r8 = 0
            r10 = 0
        L_0x00ae:
            if (r8 > r7) goto L_0x00d1
            if (r10 != 0) goto L_0x00b4
            r11 = r8
            goto L_0x00b5
        L_0x00b4:
            r11 = r7
        L_0x00b5:
            char r11 = r6.charAt(r11)
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r9)
            if (r11 > 0) goto L_0x00c1
            r11 = r14
            goto L_0x00c2
        L_0x00c1:
            r11 = 0
        L_0x00c2:
            if (r10 != 0) goto L_0x00cb
            if (r11 != 0) goto L_0x00c8
            r10 = r14
            goto L_0x00ae
        L_0x00c8:
            int r8 = r8 + 1
            goto L_0x00ae
        L_0x00cb:
            if (r11 != 0) goto L_0x00ce
            goto L_0x00d1
        L_0x00ce:
            int r7 = r7 + -1
            goto L_0x00ae
        L_0x00d1:
            java.lang.String r6 = com.inmobi.media.C5857i7.a(r7, r14, r6, r8)
            goto L_0x009d
        L_0x00d6:
            java.lang.String r6 = "contentMode"
            boolean r7 = r5.isNull(r6)
            java.lang.String r8 = "fill"
            if (r7 == 0) goto L_0x00e4
        L_0x00e0:
            r25 = r8
            goto L_0x0156
        L_0x00e4:
            java.lang.String r6 = r5.getString(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            int r7 = r6.length()
            int r7 = r7 - r14
            r10 = 0
            r11 = 0
        L_0x00f2:
            if (r10 > r7) goto L_0x0115
            if (r11 != 0) goto L_0x00f8
            r12 = r10
            goto L_0x00f9
        L_0x00f8:
            r12 = r7
        L_0x00f9:
            char r12 = r6.charAt(r12)
            int r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r12, r9)
            if (r12 > 0) goto L_0x0105
            r12 = r14
            goto L_0x0106
        L_0x0105:
            r12 = 0
        L_0x0106:
            if (r11 != 0) goto L_0x010f
            if (r12 != 0) goto L_0x010c
            r11 = r14
            goto L_0x00f2
        L_0x010c:
            int r10 = r10 + 1
            goto L_0x00f2
        L_0x010f:
            if (r12 != 0) goto L_0x0112
            goto L_0x0115
        L_0x0112:
            int r7 = r7 + -1
            goto L_0x00f2
        L_0x0115:
            java.lang.String r6 = com.inmobi.media.C5857i7.a(r7, r14, r6, r10)
            int r7 = r6.hashCode()
            r9 = -1626174665(0xffffffff9f128b37, float:-3.103186E-20)
            java.lang.String r10 = "unspecified"
            if (r7 == r9) goto L_0x0150
            r9 = -1362001767(0xffffffffaed18099, float:-9.527063E-11)
            if (r7 == r9) goto L_0x0147
            r9 = 3143043(0x2ff583, float:4.404341E-39)
            if (r7 == r9) goto L_0x0140
            r8 = 727618043(0x2b5e91fb, float:7.907283E-13)
            if (r7 == r8) goto L_0x0134
            goto L_0x0154
        L_0x0134:
            java.lang.String r7 = "aspectFill"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x013d
            goto L_0x0154
        L_0x013d:
            r25 = r7
            goto L_0x0156
        L_0x0140:
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x00e0
            goto L_0x0154
        L_0x0147:
            java.lang.String r7 = "aspectFit"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x013d
            goto L_0x0154
        L_0x0150:
            boolean r6 = r6.equals(r10)
        L_0x0154:
            r25 = r10
        L_0x0156:
            java.lang.String r6 = "startOffset"
            org.json.JSONObject r6 = r5.optJSONObject(r6)
            com.inmobi.media.o8 r6 = r0.q(r6)
            java.lang.String r7 = "timerDuration"
            org.json.JSONObject r5 = r5.optJSONObject(r7)
            com.inmobi.media.o8 r5 = r0.q(r5)
            com.inmobi.media.p8 r7 = new com.inmobi.media.p8
            r7.<init>(r6, r5)
            com.inmobi.media.E7 r5 = new com.inmobi.media.E7
            int r6 = r1.x
            int r1 = r1.y
            int r8 = r2.x
            int r2 = r2.y
            int r9 = r3.x
            int r3 = r3.y
            int r10 = r4.x
            int r4 = r4.y
            r16 = r5
            r17 = r6
            r18 = r1
            r19 = r8
            r20 = r2
            r21 = r9
            r22 = r3
            r23 = r10
            r24 = r4
            r30 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P7.a(android.graphics.Point, android.graphics.Point, android.graphics.Point, android.graphics.Point, org.json.JSONObject):com.inmobi.media.E7");
    }

    public final C5963p8 a(JSONObject jSONObject) {
        return new C5963p8(q(jSONObject.optJSONObject("startOffset")), q(jSONObject.optJSONObject("timerDuration")));
    }
}
