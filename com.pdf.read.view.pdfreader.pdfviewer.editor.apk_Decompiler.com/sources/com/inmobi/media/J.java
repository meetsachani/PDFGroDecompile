package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class J {
    public static final String a = "h";

    public static void a(C5834h hVar, JSONObject jSONObject, String str, long j, C5810f5 f5Var) {
        long j2;
        C8255OooO0o0.OooOOO0(hVar, "ad");
        C8255OooO0o0.OooOOO0(jSONObject, "adJson");
        hVar.a();
        long optLong = jSONObject.optLong("expiry", TimeUnit.MILLISECONDS.toSeconds(j));
        if (optLong <= 0) {
            j2 = -1;
        } else {
            j2 = TimeUnit.SECONDS.toMillis(optLong);
        }
        hVar.a(jSONObject, str, j2);
        if ("inmobiJson".equals(hVar.u())) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("pubContent");
                if (f5Var != null) {
                    String str2 = a;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    String jSONObject3 = jSONObject2.toString();
                    C8255OooO0o0.OooOO0o(jSONObject3, "toString(...)");
                    ((C5825g5) f5Var).a(str2, jSONObject3);
                }
                if (!jSONObject2.isNull("rootContainer")) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject("rootContainer");
                    JSONArray jSONArray = new JSONArray();
                    C8255OooO0o0.OooOO0(jSONObject4);
                    Iterator it2 = b(jSONObject4, f5Var).iterator();
                    while (it2.hasNext()) {
                        a(jSONArray, (String) it2.next(), (byte) 2);
                    }
                    Iterator it3 = a(jSONObject4, f5Var).iterator();
                    while (it3.hasNext()) {
                        a(jSONArray, (String) it3.next(), (byte) 1);
                    }
                    boolean d = d(jSONObject4, f5Var);
                    hVar.a(jSONArray);
                    hVar.a(d);
                } else if (f5Var != null) {
                    String str3 = a;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    ((C5825g5) f5Var).b(str3, "Missing key (rootContainer) in the ad markup");
                }
            } catch (Exception e) {
                C8255OooO0o0.OooOO0o(a, "TAG");
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }

    public static ArrayList b(JSONObject jSONObject, C5810f5 f5Var) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            C8255OooO0o0.OooOO0(jSONArray);
            if (C6083y2.a(jSONArray)) {
                return arrayList;
            }
            String string = jSONObject.getString("assetType");
            if ("image".equalsIgnoreCase(string)) {
                if (!jSONObject.isNull("preload") && jSONObject.getBoolean("preload")) {
                    String string2 = jSONArray.getString(0);
                    C8255OooO0o0.OooOO0o(string2, "getString(...)");
                    arrayList.add(string2);
                }
            } else if ("container".equalsIgnoreCase(string)) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    C8255OooO0o0.OooOO0(jSONObject2);
                    arrayList.addAll(b(jSONObject2, f5Var));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str = a;
                StringBuilder a2 = C5871j6.a(str, "TAG", "Error getting getImageAssetUrls (");
                a2.append(e.getMessage());
                a2.append(')');
                ((C5825g5) f5Var).b(str, a2.toString());
            }
        }
    }

    public static String c(JSONObject jSONObject, C5810f5 f5Var) {
        String str;
        String str2;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            C8255OooO0o0.OooOO0(jSONArray);
            if (C6083y2.a(jSONArray)) {
                return "";
            }
            String string = jSONObject.getString("assetType");
            if ("video".equalsIgnoreCase(string)) {
                str2 = jSONArray.getString(0);
            } else if ("container".equalsIgnoreCase(string)) {
                int length = jSONArray.length();
                str = "";
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    C8255OooO0o0.OooOO0(jSONObject2);
                    str = c(jSONObject2, f5Var);
                    int length2 = str.length() - 1;
                    int i2 = 0;
                    boolean z = false;
                    while (true) {
                        if (i2 > length2) {
                            break;
                        }
                        boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i2 : length2), 32) <= 0;
                        if (!z) {
                            if (!z2) {
                                z = true;
                            } else {
                                i2++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length2--;
                        }
                    }
                    if (str.subSequence(i2, length2 + 1).toString().length() > 0) {
                        break;
                    }
                    i++;
                }
                C8255OooO0o0.OooOO0(str);
                return str;
            } else {
                str2 = "";
            }
            str = str2;
            C8255OooO0o0.OooOO0(str);
            return str;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str3 = a;
                StringBuilder a2 = C5871j6.a(str3, "TAG", "Error getting VAST video XML (");
                a2.append(e.getMessage());
                a2.append(')');
                ((C5825g5) f5Var).b(str3, a2.toString());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
            return "";
        }
    }

    public static boolean d(JSONObject jSONObject, C5810f5 f5Var) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            C8255OooO0o0.OooOO0(jSONArray);
            if (C6083y2.a(jSONArray)) {
                return false;
            }
            String string = jSONObject.getString("assetType");
            if (d9.h.K.equalsIgnoreCase(string)) {
                if (!jSONObject.isNull("preload") && jSONObject.getBoolean("preload")) {
                    return true;
                }
            } else if ("container".equalsIgnoreCase(string)) {
                int length = jSONArray.length();
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    C8255OooO0o0.OooOO0(jSONObject2);
                    z = d(jSONObject2, f5Var);
                    if (z) {
                        break;
                    }
                }
                return z;
            }
            return false;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str = a;
                StringBuilder a2 = C5871j6.a(str, "TAG", "Error getting preload webview flag (");
                a2.append(e.getMessage());
                a2.append(')');
                ((C5825g5) f5Var).b(str, a2.toString());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x024c A[Catch:{ JSONException -> 0x0269 }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0286  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x029d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01f4 A[Catch:{ JSONException -> 0x0211 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.inmobi.media.C5834h a(com.inmobi.media.C5834h r20, com.inmobi.commons.core.configs.AdConfig r21, com.inmobi.media.C5810f5 r22) {
        /*
            r2 = r20
            r1 = r22
            java.lang.String r3 = "getJSONObject(...)"
            java.lang.String r4 = "pages"
            java.lang.String r0 = "ad"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "adConfig"
            r5 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = r20.u()
            java.lang.String r6 = "inmobiJson"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L_0x0021
            return r2
        L_0x0021:
            org.json.JSONObject r6 = new org.json.JSONObject
            java.lang.String r0 = r20.x()
            r6.<init>(r0)
            java.lang.String r7 = "rootContainer"
            org.json.JSONObject r0 = r6.getJSONObject(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            java.lang.String r0 = c(r0, r1)
            int r8 = r0.length()
            r9 = 1
            int r8 = r8 - r9
            r10 = 0
            r11 = r10
            r12 = r11
        L_0x0040:
            r13 = 32
            if (r11 > r8) goto L_0x0065
            if (r12 != 0) goto L_0x0048
            r14 = r11
            goto L_0x0049
        L_0x0048:
            r14 = r8
        L_0x0049:
            char r14 = r0.charAt(r14)
            int r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r14, r13)
            if (r14 > 0) goto L_0x0055
            r14 = r9
            goto L_0x0056
        L_0x0055:
            r14 = r10
        L_0x0056:
            if (r12 != 0) goto L_0x005f
            if (r14 != 0) goto L_0x005c
            r12 = r9
            goto L_0x0040
        L_0x005c:
            int r11 = r11 + 1
            goto L_0x0040
        L_0x005f:
            if (r14 != 0) goto L_0x0062
            goto L_0x0065
        L_0x0062:
            int r8 = r8 + -1
            goto L_0x0040
        L_0x0065:
            int r8 = r8 + r9
            java.lang.CharSequence r8 = r0.subSequence(r11, r8)
            java.lang.String r8 = r8.toString()
            int r8 = r8.length()
            java.lang.String r11 = "Missing VAST video XML in the ad markup"
            java.lang.String r12 = "TAG"
            if (r8 != 0) goto L_0x0085
            if (r1 == 0) goto L_0x0084
            java.lang.String r0 = a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r12)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.b(r0, r11)
        L_0x0084:
            return r2
        L_0x0085:
            com.inmobi.media.ed r8 = new com.inmobi.media.ed
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r14 = r21.getVastVideo()
            r8.<init>(r14, r1)
            com.inmobi.media.jd r8 = r8.a((java.lang.String) r0)
            org.json.JSONArray r14 = r20.k()
            int r0 = r8.l
            if (r0 == 0) goto L_0x00b0
            if (r1 == 0) goto L_0x00a8
            java.lang.String r0 = a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r12)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "Processing VAST XML to build a video descriptor failed"
            r1.b(r0, r2)
        L_0x00a8:
            com.inmobi.ads.exceptions.VastException r0 = new com.inmobi.ads.exceptions.VastException
            int r1 = r8.l
            r0.<init>(r1)
            throw r0
        L_0x00b0:
            java.lang.String r0 = r8.b()
            if (r0 == 0) goto L_0x02b1
            int r15 = r0.length()
            if (r15 != 0) goto L_0x00be
            goto L_0x02b1
        L_0x00be:
            if (r14 == 0) goto L_0x00c3
            a((org.json.JSONArray) r14, (java.lang.String) r0, (byte) r10)
        L_0x00c3:
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r0 = r21.getVastVideo()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            org.json.JSONArray r15 = r6.getJSONArray(r4)     // Catch:{ JSONException -> 0x0134 }
            int r10 = r15.length()     // Catch:{ JSONException -> 0x0134 }
            r13 = 0
        L_0x00d5:
            if (r13 >= r10) goto L_0x019f
            org.json.JSONObject r9 = r15.getJSONObject(r13)     // Catch:{ JSONException -> 0x0134 }
            boolean r9 = r9.isNull(r7)     // Catch:{ JSONException -> 0x0134 }
            if (r9 != 0) goto L_0x018a
            org.json.JSONObject r9 = r15.getJSONObject(r13)     // Catch:{ JSONException -> 0x0134 }
            org.json.JSONObject r9 = r9.getJSONObject(r7)     // Catch:{ JSONException -> 0x0134 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r3)     // Catch:{ JSONException -> 0x0134 }
            java.lang.String r9 = c(r9, r1)     // Catch:{ JSONException -> 0x0134 }
            int r17 = r9.length()     // Catch:{ JSONException -> 0x0134 }
            r16 = 1
            int r17 = r17 + -1
            r21 = r10
            r2 = r17
            r10 = 0
            r17 = 0
        L_0x00ff:
            if (r10 > r2) goto L_0x0139
            r18 = r15
            if (r17 != 0) goto L_0x0107
            r15 = r10
            goto L_0x0108
        L_0x0107:
            r15 = r2
        L_0x0108:
            char r15 = r9.charAt(r15)     // Catch:{ JSONException -> 0x0134 }
            r19 = r8
            r8 = 32
            int r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r15, r8)     // Catch:{ JSONException -> 0x0131 }
            if (r15 > 0) goto L_0x0118
            r15 = 1
            goto L_0x0119
        L_0x0118:
            r15 = 0
        L_0x0119:
            if (r17 != 0) goto L_0x012b
            if (r15 != 0) goto L_0x0124
            r15 = r18
            r8 = r19
            r17 = 1
            goto L_0x00ff
        L_0x0124:
            int r10 = r10 + 1
        L_0x0126:
            r15 = r18
            r8 = r19
            goto L_0x00ff
        L_0x012b:
            if (r15 != 0) goto L_0x012e
            goto L_0x013f
        L_0x012e:
            int r2 = r2 + -1
            goto L_0x0126
        L_0x0131:
            r0 = move-exception
            goto L_0x01a2
        L_0x0134:
            r0 = move-exception
            r19 = r8
            goto L_0x01a2
        L_0x0139:
            r19 = r8
            r18 = r15
            r8 = 32
        L_0x013f:
            int r2 = r2 + 1
            java.lang.CharSequence r2 = r9.subSequence(r10, r2)     // Catch:{ JSONException -> 0x0131 }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x0131 }
            int r2 = r2.length()     // Catch:{ JSONException -> 0x0131 }
            if (r2 != 0) goto L_0x015d
            if (r1 == 0) goto L_0x0192
            java.lang.String r2 = a     // Catch:{ JSONException -> 0x0131 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)     // Catch:{ JSONException -> 0x0131 }
            r9 = r1
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9     // Catch:{ JSONException -> 0x0131 }
            r9.b(r2, r11)     // Catch:{ JSONException -> 0x0131 }
            goto L_0x0192
        L_0x015d:
            com.inmobi.media.ed r2 = new com.inmobi.media.ed     // Catch:{ JSONException -> 0x0131 }
            r2.<init>(r0, r1)     // Catch:{ JSONException -> 0x0131 }
            com.inmobi.media.jd r2 = r2.a((java.lang.String) r9)     // Catch:{ JSONException -> 0x0131 }
            int r9 = r2.l     // Catch:{ JSONException -> 0x0131 }
            if (r9 == 0) goto L_0x017a
            if (r1 == 0) goto L_0x0192
            java.lang.String r2 = a     // Catch:{ JSONException -> 0x0131 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)     // Catch:{ JSONException -> 0x0131 }
            java.lang.String r9 = "No video present of error for video descriptor in pages array"
            r10 = r1
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10     // Catch:{ JSONException -> 0x0131 }
            r10.b(r2, r9)     // Catch:{ JSONException -> 0x0131 }
            goto L_0x0192
        L_0x017a:
            java.lang.String r2 = r2.b()     // Catch:{ JSONException -> 0x0131 }
            if (r2 == 0) goto L_0x0192
            boolean r9 = r5.isEmpty()     // Catch:{ JSONException -> 0x0131 }
            if (r9 != 0) goto L_0x0192
            r5.add(r2)     // Catch:{ JSONException -> 0x0131 }
            goto L_0x0192
        L_0x018a:
            r19 = r8
            r21 = r10
            r18 = r15
            r8 = 32
        L_0x0192:
            int r13 = r13 + 1
            r9 = 1
            r2 = r20
            r10 = r21
            r15 = r18
            r8 = r19
            goto L_0x00d5
        L_0x019f:
            r19 = r8
            goto L_0x01b1
        L_0x01a2:
            if (r1 == 0) goto L_0x01b1
            java.lang.String r2 = a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r12)
            r8 = r1
            com.inmobi.media.g5 r8 = (com.inmobi.media.C5825g5) r8
            java.lang.String r9 = "JSONException in getPagesVideo"
            r8.a(r2, r9, r0)
        L_0x01b1:
            if (r1 == 0) goto L_0x01cc
            java.lang.String r0 = a
            java.lang.String r2 = "Media size for pages "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r0, r12, r2)
            int r8 = r5.size()
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            r8 = r1
            com.inmobi.media.g5 r8 = (com.inmobi.media.C5825g5) r8
            r8.a(r0, r2)
        L_0x01cc:
            java.util.Iterator r0 = r5.iterator()
        L_0x01d0:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x01e3
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r14 == 0) goto L_0x01d0
            r5 = 0
            a((org.json.JSONArray) r14, (java.lang.String) r2, (byte) r5)
            goto L_0x01d0
        L_0x01e3:
            r5 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            org.json.JSONArray r0 = r6.getJSONArray(r4)     // Catch:{ JSONException -> 0x0211 }
            int r8 = r0.length()     // Catch:{ JSONException -> 0x0211 }
            r9 = r5
        L_0x01f2:
            if (r9 >= r8) goto L_0x0225
            org.json.JSONObject r10 = r0.getJSONObject(r9)     // Catch:{ JSONException -> 0x0211 }
            boolean r10 = r10.isNull(r7)     // Catch:{ JSONException -> 0x0211 }
            if (r10 != 0) goto L_0x0213
            org.json.JSONObject r10 = r0.getJSONObject(r9)     // Catch:{ JSONException -> 0x0211 }
            org.json.JSONObject r10 = r10.getJSONObject(r7)     // Catch:{ JSONException -> 0x0211 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r3)     // Catch:{ JSONException -> 0x0211 }
            java.util.ArrayList r10 = b(r10, r1)     // Catch:{ JSONException -> 0x0211 }
            r2.addAll(r10)     // Catch:{ JSONException -> 0x0211 }
            goto L_0x0213
        L_0x0211:
            r0 = move-exception
            goto L_0x0216
        L_0x0213:
            int r9 = r9 + 1
            goto L_0x01f2
        L_0x0216:
            if (r1 == 0) goto L_0x0225
            java.lang.String r8 = a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r12)
            r9 = r1
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            java.lang.String r10 = "JSONException in getPagesImage"
            r9.a(r8, r10, r0)
        L_0x0225:
            java.util.Iterator r0 = r2.iterator()
        L_0x0229:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x023c
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r14 == 0) goto L_0x0229
            r8 = 2
            a((org.json.JSONArray) r14, (java.lang.String) r2, (byte) r8)
            goto L_0x0229
        L_0x023c:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            org.json.JSONArray r0 = r6.getJSONArray(r4)     // Catch:{ JSONException -> 0x0269 }
            int r4 = r0.length()     // Catch:{ JSONException -> 0x0269 }
            r10 = r5
        L_0x024a:
            if (r10 >= r4) goto L_0x027c
            org.json.JSONObject r5 = r0.getJSONObject(r10)     // Catch:{ JSONException -> 0x0269 }
            boolean r5 = r5.isNull(r7)     // Catch:{ JSONException -> 0x0269 }
            if (r5 != 0) goto L_0x026b
            org.json.JSONObject r5 = r0.getJSONObject(r10)     // Catch:{ JSONException -> 0x0269 }
            org.json.JSONObject r5 = r5.getJSONObject(r7)     // Catch:{ JSONException -> 0x0269 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r3)     // Catch:{ JSONException -> 0x0269 }
            java.util.ArrayList r5 = a(r5, r1)     // Catch:{ JSONException -> 0x0269 }
            r2.addAll(r5)     // Catch:{ JSONException -> 0x0269 }
            goto L_0x026b
        L_0x0269:
            r0 = move-exception
            goto L_0x026e
        L_0x026b:
            int r10 = r10 + 1
            goto L_0x024a
        L_0x026e:
            if (r1 == 0) goto L_0x027c
            java.lang.String r3 = a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r12)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r4 = "JSONException in getPagesGif"
            r1.a(r3, r4, r0)
        L_0x027c:
            java.util.Iterator r0 = r2.iterator()
        L_0x0280:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0293
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r14 == 0) goto L_0x0280
            r2 = 1
            a((org.json.JSONArray) r14, (java.lang.String) r1, (byte) r2)
            goto L_0x0280
        L_0x0293:
            java.lang.String r4 = r19.b()
            r1 = r19
            java.lang.String r5 = r1.g
            if (r4 == 0) goto L_0x02af
            if (r5 == 0) goto L_0x02af
            com.inmobi.media.w8 r0 = new com.inmobi.media.w8
            java.lang.String r6 = r1.k
            java.util.ArrayList r7 = r1.h
            java.util.ArrayList r8 = r1.i
            r1 = r0
            r2 = r20
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            goto L_0x02b0
        L_0x02af:
            r0 = 0
        L_0x02b0:
            return r0
        L_0x02b1:
            if (r1 == 0) goto L_0x02bf
            java.lang.String r0 = a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r12)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r2 = "No Media URL to download.Returning.."
            r1.b(r0, r2)
        L_0x02bf:
            com.inmobi.ads.exceptions.VastException r0 = new com.inmobi.ads.exceptions.VastException
            r1 = 401(0x191, float:5.62E-43)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.J.a(com.inmobi.media.h, com.inmobi.commons.core.configs.AdConfig, com.inmobi.media.f5):com.inmobi.media.h");
    }

    public static void a(JSONArray jSONArray, String str, byte b2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", b2);
        jSONObject.put("url", str);
        jSONArray.put(jSONObject);
    }

    public static ArrayList a(JSONObject jSONObject, C5810f5 f5Var) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            C8255OooO0o0.OooOO0(jSONArray);
            if (C6083y2.a(jSONArray)) {
                return arrayList;
            }
            String string = jSONObject.getString("assetType");
            if ("gif".equalsIgnoreCase(string)) {
                String string2 = jSONArray.getString(0);
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                arrayList.add(string2);
            } else if ("container".equalsIgnoreCase(string)) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    C8255OooO0o0.OooOO0(jSONObject2);
                    arrayList.addAll(a(jSONObject2, f5Var));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            if (f5Var != null) {
                String str = a;
                StringBuilder a2 = C5871j6.a(str, "TAG", "Error getting getGifAssetUrls (");
                a2.append(e.getMessage());
                a2.append(')');
                ((C5825g5) f5Var).b(str, a2.toString());
            }
        }
    }
}
