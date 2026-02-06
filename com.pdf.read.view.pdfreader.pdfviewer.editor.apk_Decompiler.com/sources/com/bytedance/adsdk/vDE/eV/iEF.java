package com.bytedance.adsdk.vDE.eV;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.adsdk.vDE.Eq.EM;
import com.bytedance.adsdk.vDE.Eq.Eq;
import com.bytedance.adsdk.vDE.Eq.Eq.eV;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.nO;
import com.bytedance.adsdk.vDE.rJU.rJU;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class iEF {
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0089 A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008d A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0095 A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009d A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00a5 A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ad A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b5 A[Catch:{ Exception -> 0x00ce }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bd A[Catch:{ Exception -> 0x00ce }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.List<com.bytedance.adsdk.vDE.nO.Is> EM(android.util.JsonReader r5) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x00ce }
            r0.<init>()     // Catch:{ Exception -> 0x00ce }
        L_0x0005:
            boolean r1 = r5.hasNext()     // Catch:{ Exception -> 0x00ce }
            if (r1 == 0) goto L_0x00cd
            com.bytedance.adsdk.vDE.nO$Is r1 = new com.bytedance.adsdk.vDE.nO$Is     // Catch:{ Exception -> 0x00ce }
            r1.<init>()     // Catch:{ Exception -> 0x00ce }
            r5.beginObject()     // Catch:{ Exception -> 0x00ce }
        L_0x0013:
            boolean r2 = r5.hasNext()     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x00c5
            java.lang.String r2 = r5.nextName()     // Catch:{ Exception -> 0x00ce }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x00ce }
            r4 = 99
            if (r3 == r4) goto L_0x007b
            r4 = 102(0x66, float:1.43E-43)
            if (r3 == r4) goto L_0x0071
            r4 = 108(0x6c, float:1.51E-43)
            if (r3 == r4) goto L_0x0067
            r4 = 115(0x73, float:1.61E-43)
            if (r3 == r4) goto L_0x005d
            r4 = 3153(0xc51, float:4.418E-42)
            if (r3 == r4) goto L_0x0053
            r4 = 3449(0xd79, float:4.833E-42)
            if (r3 == r4) goto L_0x0049
            r4 = 96670(0x1799e, float:1.35464E-40)
            if (r3 == r4) goto L_0x003f
            goto L_0x0085
        L_0x003f:
            java.lang.String r3 = "ali"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 6
            goto L_0x0086
        L_0x0049:
            java.lang.String r3 = "le"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 1
            goto L_0x0086
        L_0x0053:
            java.lang.String r3 = "bs"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 5
            goto L_0x0086
        L_0x005d:
            java.lang.String r3 = "s"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 2
            goto L_0x0086
        L_0x0067:
            java.lang.String r3 = "l"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 0
            goto L_0x0086
        L_0x0071:
            java.lang.String r3 = "f"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 4
            goto L_0x0086
        L_0x007b:
            java.lang.String r3 = "c"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x00ce }
            if (r2 == 0) goto L_0x0085
            r2 = 3
            goto L_0x0086
        L_0x0085:
            r2 = -1
        L_0x0086:
            switch(r2) {
                case 0: goto L_0x00bd;
                case 1: goto L_0x00b5;
                case 2: goto L_0x00ad;
                case 3: goto L_0x00a5;
                case 4: goto L_0x009d;
                case 5: goto L_0x0095;
                case 6: goto L_0x008d;
                default: goto L_0x0089;
            }     // Catch:{ Exception -> 0x00ce }
        L_0x0089:
            r5.skipValue()     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x008d:
            java.lang.String r2 = r5.nextString()     // Catch:{ Exception -> 0x00ce }
            r1.bTR = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x0095:
            int r2 = r5.nextInt()     // Catch:{ Exception -> 0x00ce }
            r1.rJU = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x009d:
            java.lang.String r2 = r5.nextString()     // Catch:{ Exception -> 0x00ce }
            r1.EM = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x00a5:
            java.lang.String r2 = r5.nextString()     // Catch:{ Exception -> 0x00ce }
            r1.Eq = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x00ad:
            int r2 = r5.nextInt()     // Catch:{ Exception -> 0x00ce }
            r1.eV = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x00b5:
            int r2 = r5.nextInt()     // Catch:{ Exception -> 0x00ce }
            r1.vDE = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x00bd:
            int r2 = r5.nextInt()     // Catch:{ Exception -> 0x00ce }
            r1.Is = r2     // Catch:{ Exception -> 0x00ce }
            goto L_0x0013
        L_0x00c5:
            r5.endObject()     // Catch:{ Exception -> 0x00ce }
            r0.add(r1)     // Catch:{ Exception -> 0x00ce }
            goto L_0x0005
        L_0x00cd:
            return r0
        L_0x00ce:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.EM(android.util.JsonReader):java.util.List");
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0049 A[Catch:{ Exception -> 0x0066 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0057 A[Catch:{ JSONException -> 0x0019 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static org.json.JSONArray Eq(android.util.JsonReader r8) {
        /*
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r8.beginArray()     // Catch:{ Exception -> 0x0066 }
        L_0x0008:
            boolean r1 = r8.hasNext()     // Catch:{ Exception -> 0x0066 }
            if (r1 == 0) goto L_0x0063
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x0066 }
            r1.<init>()     // Catch:{ Exception -> 0x0066 }
            r0.put(r1)     // Catch:{ Exception -> 0x0066 }
            r8.beginObject()     // Catch:{ Exception -> 0x0066 }
        L_0x0019:
            boolean r2 = r8.hasNext()     // Catch:{ Exception -> 0x0066 }
            if (r2 == 0) goto L_0x005f
            java.lang.String r2 = r8.nextName()     // Catch:{ Exception -> 0x0066 }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x0066 }
            r4 = 3324(0xcfc, float:4.658E-42)
            r5 = 1
            java.lang.String r6 = "hd"
            java.lang.String r7 = "vid"
            if (r3 == r4) goto L_0x003e
            r4 = 116753(0x1c811, float:1.63606E-40)
            if (r3 == r4) goto L_0x0036
            goto L_0x0046
        L_0x0036:
            boolean r2 = r2.equals(r7)     // Catch:{ Exception -> 0x0066 }
            if (r2 == 0) goto L_0x0046
            r2 = 0
            goto L_0x0047
        L_0x003e:
            boolean r2 = r2.equals(r6)     // Catch:{ Exception -> 0x0066 }
            if (r2 == 0) goto L_0x0046
            r2 = r5
            goto L_0x0047
        L_0x0046:
            r2 = -1
        L_0x0047:
            if (r2 == 0) goto L_0x0057
            if (r2 == r5) goto L_0x004f
            r8.skipValue()     // Catch:{ Exception -> 0x0066 }
            goto L_0x0019
        L_0x004f:
            int r2 = r8.nextInt()     // Catch:{ JSONException -> 0x0019 }
            r1.put(r6, r2)     // Catch:{ JSONException -> 0x0019 }
            goto L_0x0019
        L_0x0057:
            java.lang.String r2 = r8.nextString()     // Catch:{ JSONException -> 0x0019 }
            r1.put(r7, r2)     // Catch:{ JSONException -> 0x0019 }
            goto L_0x0019
        L_0x005f:
            r8.endObject()     // Catch:{ Exception -> 0x0066 }
            goto L_0x0008
        L_0x0063:
            r8.endArray()     // Catch:{ Exception -> 0x0066 }
        L_0x0066:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.Eq(android.util.JsonReader):org.json.JSONArray");
    }

    public static bTR Is(JsonReader jsonReader) throws IOException {
        JsonReader jsonReader2 = jsonReader;
        float Is = rJU.Is();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        bTR.Eq eq = new bTR.Eq();
        bTR.Is is = new bTR.Is();
        bTR.vDE vde = new bTR.vDE();
        bTR btr = new bTR();
        jsonReader.beginObject();
        int i = 0;
        int i2 = 0;
        String str = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -1408207997:
                    if (nextName.equals("assets")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1109732030:
                    if (nextName.equals("layers")) {
                        c = 1;
                        break;
                    }
                    break;
                case -865448777:
                    if (nextName.equals("globalEvent")) {
                        c = 2;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals("h")) {
                        c = 3;
                        break;
                    }
                    break;
                case 118:
                    if (nextName.equals("v")) {
                        c = 4;
                        break;
                    }
                    break;
                case 119:
                    if (nextName.equals("w")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3208:
                    if (nextName.equals("dl")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3276:
                    if (nextName.equals("fr")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3292:
                    if (nextName.equals("gc")) {
                        c = 8;
                        break;
                    }
                    break;
                case 3367:
                    if (nextName.equals("ip")) {
                        c = 9;
                        break;
                    }
                    break;
                case 3553:
                    if (nextName.equals("op")) {
                        c = 10;
                        break;
                    }
                    break;
                case 94623709:
                    if (nextName.equals("chars")) {
                        c = 11;
                        break;
                    }
                    break;
                case 97615364:
                    if (nextName.equals("fonts")) {
                        c = 12;
                        break;
                    }
                    break;
                case 110364485:
                    if (nextName.equals("timer")) {
                        c = 13;
                        break;
                    }
                    break;
                case 839250809:
                    if (nextName.equals("markers")) {
                        c = 14;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    Is(jsonReader2, btr, (Map<String, List<eV>>) hashMap, (Map<String, nO>) hashMap2);
                    continue;
                case 1:
                    Is(jsonReader2, btr, (List<eV>) arrayList, (LongSparseArray<eV>) longSparseArray);
                    continue;
                case 2:
                    Is(jsonReader2, vde);
                    continue;
                case 3:
                    i2 = jsonReader.nextInt();
                    continue;
                case 4:
                    String[] split = jsonReader.nextString().split("\\.");
                    if (!rJU.Is(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        btr.Is("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    i = jsonReader.nextInt();
                    continue;
                case 6:
                    str = jsonReader.nextString();
                    continue;
                case 7:
                    f3 = (float) jsonReader.nextDouble();
                    continue;
                case 8:
                    Is(jsonReader2, is);
                    break;
                case 9:
                    f2 = (float) jsonReader.nextDouble();
                    continue;
                case 10:
                    f = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                case 11:
                    Is(jsonReader2, btr, sparseArray);
                    break;
                case 12:
                    Is(jsonReader2, (Map<String, Eq>) hashMap3);
                    break;
                case 13:
                    Is(jsonReader2, eq);
                    break;
                case 14:
                    Is(jsonReader2, (List<com.bytedance.adsdk.vDE.Eq.rJU>) arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        bTR btr2 = btr;
        bTR.Eq eq2 = eq;
        btr.Is(new Rect(0, 0, (int) (((float) i) * Is), (int) (((float) i2) * Is)), f2, f, f3, arrayList, longSparseArray, hashMap, hashMap2, sparseArray, hashMap3, arrayList2, eq2, str, is, vde);
        return btr2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042 A[Catch:{ IOException -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0058 A[Catch:{ IOException -> 0x0062 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void vDE(android.util.JsonReader r5, com.bytedance.adsdk.vDE.bTR.Is r6) {
        /*
            r5.beginObject()     // Catch:{ IOException -> 0x0062 }
        L_0x0003:
            boolean r0 = r5.hasNext()     // Catch:{ IOException -> 0x0062 }
            if (r0 == 0) goto L_0x005f
            java.lang.String r0 = r5.nextName()     // Catch:{ IOException -> 0x0062 }
            int r1 = r0.hashCode()     // Catch:{ IOException -> 0x0062 }
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = 1
            r4 = 2
            if (r1 == r2) goto L_0x0035
            r2 = 3276(0xccc, float:4.59E-42)
            if (r1 == r2) goto L_0x002b
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L_0x0021
            goto L_0x003f
        L_0x0021:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch:{ IOException -> 0x0062 }
            if (r0 == 0) goto L_0x003f
            r0 = r4
            goto L_0x0040
        L_0x002b:
            java.lang.String r1 = "fr"
            boolean r0 = r0.equals(r1)     // Catch:{ IOException -> 0x0062 }
            if (r0 == 0) goto L_0x003f
            r0 = 0
            goto L_0x0040
        L_0x0035:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch:{ IOException -> 0x0062 }
            if (r0 == 0) goto L_0x003f
            r0 = r3
            goto L_0x0040
        L_0x003f:
            r0 = -1
        L_0x0040:
            if (r0 == 0) goto L_0x0058
            if (r0 == r3) goto L_0x0051
            if (r0 == r4) goto L_0x004a
            r5.skipValue()     // Catch:{ IOException -> 0x0062 }
            goto L_0x0003
        L_0x004a:
            org.json.JSONArray r0 = Eq(r5)     // Catch:{ IOException -> 0x0062 }
            r6.bTR = r0     // Catch:{ IOException -> 0x0062 }
            goto L_0x0003
        L_0x0051:
            java.lang.String r0 = r5.nextString()     // Catch:{ IOException -> 0x0062 }
            r6.rJU = r0     // Catch:{ IOException -> 0x0062 }
            goto L_0x0003
        L_0x0058:
            int r0 = r5.nextInt()     // Catch:{ IOException -> 0x0062 }
            r6.eV = r0     // Catch:{ IOException -> 0x0062 }
            goto L_0x0003
        L_0x005f:
            r5.endObject()     // Catch:{ IOException -> 0x0062 }
        L_0x0062:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.vDE(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR$Is):void");
    }

    private static Map<String, Object> vDE(JsonReader jsonReader) throws IOException {
        HashMap hashMap = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("lel")) {
                hashMap.put("lel", Eq(jsonReader));
            } else if (!nextName.equals("lottie_back")) {
                jsonReader.skipValue();
            } else {
                JSONObject jSONObject = new JSONObject();
                hashMap.put("lottie_back", jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.getClass();
                    if (!nextName2.equals("hd")) {
                        jsonReader.skipValue();
                    } else {
                        try {
                            jSONObject.putOpt("hd", Integer.valueOf(jsonReader.nextInt()));
                            jSONObject.putOpt("vid", "lottie_back");
                        } catch (JSONException unused) {
                        }
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        Object remove = hashMap.remove("lottie_back");
        if (remove instanceof JSONObject) {
            Object obj = hashMap.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(remove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(remove);
                hashMap.put("lel", jSONArray);
            }
        }
        return hashMap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0045 A[Catch:{ Exception -> 0x0092 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005b A[Catch:{ Exception -> 0x0092 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void Is(android.util.JsonReader r7, com.bytedance.adsdk.vDE.bTR.vDE r8) {
        /*
            r7.beginObject()     // Catch:{ Exception -> 0x0092 }
        L_0x0003:
            boolean r0 = r7.hasNext()     // Catch:{ Exception -> 0x0092 }
            if (r0 == 0) goto L_0x008f
            java.lang.String r0 = r7.nextName()     // Catch:{ Exception -> 0x0092 }
            int r1 = r0.hashCode()     // Catch:{ Exception -> 0x0092 }
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = 1
            r4 = 2
            r5 = 0
            r6 = -1
            if (r1 == r2) goto L_0x0038
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L_0x002e
            r2 = 3237004(0x31648c, float:4.536009E-39)
            if (r1 == r2) goto L_0x0024
            goto L_0x0042
        L_0x0024:
            java.lang.String r1 = "inel"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0092 }
            if (r0 == 0) goto L_0x0042
            r0 = r5
            goto L_0x0043
        L_0x002e:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0092 }
            if (r0 == 0) goto L_0x0042
            r0 = r4
            goto L_0x0043
        L_0x0038:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0092 }
            if (r0 == 0) goto L_0x0042
            r0 = r3
            goto L_0x0043
        L_0x0042:
            r0 = r6
        L_0x0043:
            if (r0 == 0) goto L_0x005b
            if (r0 == r3) goto L_0x0054
            if (r0 == r4) goto L_0x004d
            r7.skipValue()     // Catch:{ Exception -> 0x0092 }
            goto L_0x0003
        L_0x004d:
            org.json.JSONArray r0 = Eq(r7)     // Catch:{ Exception -> 0x0092 }
            r8.Eq = r0     // Catch:{ Exception -> 0x0092 }
            goto L_0x0003
        L_0x0054:
            java.lang.String r0 = r7.nextString()     // Catch:{ Exception -> 0x0092 }
            r8.Is = r0     // Catch:{ Exception -> 0x0092 }
            goto L_0x0003
        L_0x005b:
            int[] r0 = new int[]{r6, r6}     // Catch:{ Exception -> 0x0092 }
            int[][] r0 = new int[][]{r0}     // Catch:{ Exception -> 0x0092 }
            r8.vDE = r0     // Catch:{ Exception -> 0x0092 }
            r7.beginArray()     // Catch:{ Exception -> 0x0092 }
            boolean r0 = r7.hasNext()     // Catch:{ Exception -> 0x0092 }
            if (r0 == 0) goto L_0x008a
            r7.beginArray()     // Catch:{ Exception -> 0x0092 }
            r0 = r5
        L_0x0072:
            if (r0 >= r4) goto L_0x0087
            boolean r1 = r7.hasNext()     // Catch:{ Exception -> 0x0092 }
            if (r1 == 0) goto L_0x0084
            int[][] r1 = r8.vDE     // Catch:{ Exception -> 0x0092 }
            r1 = r1[r5]     // Catch:{ Exception -> 0x0092 }
            int r2 = r7.nextInt()     // Catch:{ Exception -> 0x0092 }
            r1[r0] = r2     // Catch:{ Exception -> 0x0092 }
        L_0x0084:
            int r0 = r0 + 1
            goto L_0x0072
        L_0x0087:
            r7.endArray()     // Catch:{ Exception -> 0x0092 }
        L_0x008a:
            r7.endArray()     // Catch:{ Exception -> 0x0092 }
            goto L_0x0003
        L_0x008f:
            r7.endObject()     // Catch:{ Exception -> 0x0092 }
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR$vDE):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0060 A[Catch:{ Exception -> 0x0091 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0086 A[Catch:{ Exception -> 0x0091 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void Is(android.util.JsonReader r7, com.bytedance.adsdk.vDE.bTR.Is r8) {
        /*
            r7.beginObject()     // Catch:{ Exception -> 0x0091 }
        L_0x0003:
            boolean r0 = r7.hasNext()     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x008e
            java.lang.String r0 = r7.nextName()     // Catch:{ Exception -> 0x0091 }
            int r1 = r0.hashCode()     // Catch:{ Exception -> 0x0091 }
            r2 = 3139(0xc43, float:4.399E-42)
            r3 = 1
            r4 = 2
            r5 = 3
            r6 = 4
            if (r1 == r2) goto L_0x0053
            r2 = 3232(0xca0, float:4.529E-42)
            if (r1 == r2) goto L_0x0049
            r2 = 3571(0xdf3, float:5.004E-42)
            if (r1 == r2) goto L_0x003f
            r2 = 3666(0xe52, float:5.137E-42)
            if (r1 == r2) goto L_0x0035
            r2 = 98713(0x18199, float:1.38326E-40)
            if (r1 == r2) goto L_0x002b
            goto L_0x005d
        L_0x002b:
            java.lang.String r1 = "cpf"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x005d
            r0 = r6
            goto L_0x005e
        L_0x0035:
            java.lang.String r1 = "se"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x005d
            r0 = 0
            goto L_0x005e
        L_0x003f:
            java.lang.String r1 = "pc"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x005d
            r0 = r5
            goto L_0x005e
        L_0x0049:
            java.lang.String r1 = "ee"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x005d
            r0 = r4
            goto L_0x005e
        L_0x0053:
            java.lang.String r1 = "be"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x0091 }
            if (r0 == 0) goto L_0x005d
            r0 = r3
            goto L_0x005e
        L_0x005d:
            r0 = -1
        L_0x005e:
            if (r0 == 0) goto L_0x0086
            if (r0 == r3) goto L_0x007e
            if (r0 == r4) goto L_0x0077
            if (r0 == r5) goto L_0x0070
            if (r0 == r6) goto L_0x006c
            r7.skipValue()     // Catch:{ Exception -> 0x0091 }
            goto L_0x0003
        L_0x006c:
            vDE(r7, r8)     // Catch:{ Exception -> 0x0091 }
            goto L_0x0003
        L_0x0070:
            int r0 = r7.nextInt()     // Catch:{ Exception -> 0x0091 }
            r8.EM = r0     // Catch:{ Exception -> 0x0091 }
            goto L_0x0003
        L_0x0077:
            java.util.Map r0 = vDE(r7)     // Catch:{ Exception -> 0x0091 }
            r8.Eq = r0     // Catch:{ Exception -> 0x0091 }
            goto L_0x0003
        L_0x007e:
            java.util.Map r0 = vDE(r7)     // Catch:{ Exception -> 0x0091 }
            r8.vDE = r0     // Catch:{ Exception -> 0x0091 }
            goto L_0x0003
        L_0x0086:
            int r0 = r7.nextInt()     // Catch:{ Exception -> 0x0091 }
            r8.Is = r0     // Catch:{ Exception -> 0x0091 }
            goto L_0x0003
        L_0x008e:
            r7.endObject()     // Catch:{ Exception -> 0x0091 }
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR$Is):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x007d A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0081 A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0089 A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0091 A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00b2 A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ba A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00c2 A[Catch:{ Exception -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ca A[Catch:{ Exception -> 0x00d5 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void Is(android.util.JsonReader r6, com.bytedance.adsdk.vDE.bTR.Eq r7) {
        /*
            r6.beginObject()     // Catch:{ Exception -> 0x00d5 }
        L_0x0003:
            boolean r0 = r6.hasNext()     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x00d2
            java.lang.String r0 = r6.nextName()     // Catch:{ Exception -> 0x00d5 }
            int r1 = r0.hashCode()     // Catch:{ Exception -> 0x00d5 }
            r2 = 3123(0xc33, float:4.376E-42)
            r3 = 0
            r4 = 2
            r5 = -1
            if (r1 == r2) goto L_0x006f
            r2 = 3239(0xca7, float:4.539E-42)
            if (r1 == r2) goto L_0x0065
            r2 = 3355(0xd1b, float:4.701E-42)
            if (r1 == r2) goto L_0x005b
            r2 = 3418(0xd5a, float:4.79E-42)
            if (r1 == r2) goto L_0x0051
            r2 = 3704(0xe78, float:5.19E-42)
            if (r1 == r2) goto L_0x0047
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L_0x003d
            r2 = 3237004(0x31648c, float:4.536009E-39)
            if (r1 == r2) goto L_0x0033
            goto L_0x0079
        L_0x0033:
            java.lang.String r1 = "inel"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = 4
            goto L_0x007a
        L_0x003d:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = 6
            goto L_0x007a
        L_0x0047:
            java.lang.String r1 = "tl"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = r4
            goto L_0x007a
        L_0x0051:
            java.lang.String r1 = "ke"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = r3
            goto L_0x007a
        L_0x005b:
            java.lang.String r1 = "id"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = 1
            goto L_0x007a
        L_0x0065:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = 5
            goto L_0x007a
        L_0x006f:
            java.lang.String r1 = "at"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x0079
            r0 = 3
            goto L_0x007a
        L_0x0079:
            r0 = r5
        L_0x007a:
            switch(r0) {
                case 0: goto L_0x00ca;
                case 1: goto L_0x00c2;
                case 2: goto L_0x00ba;
                case 3: goto L_0x00b2;
                case 4: goto L_0x0091;
                case 5: goto L_0x0089;
                case 6: goto L_0x0081;
                default: goto L_0x007d;
            }     // Catch:{ Exception -> 0x00d5 }
        L_0x007d:
            r6.skipValue()     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x0081:
            org.json.JSONArray r0 = Eq(r6)     // Catch:{ Exception -> 0x00d5 }
            r7.bTR = r0     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x0089:
            java.lang.String r0 = r6.nextString()     // Catch:{ Exception -> 0x00d5 }
            r7.rJU = r0     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x0091:
            int[] r0 = new int[]{r5, r5}     // Catch:{ Exception -> 0x00d5 }
            r7.eV = r0     // Catch:{ Exception -> 0x00d5 }
            r6.beginArray()     // Catch:{ Exception -> 0x00d5 }
        L_0x009a:
            if (r3 >= r4) goto L_0x00ad
            boolean r0 = r6.hasNext()     // Catch:{ Exception -> 0x00d5 }
            if (r0 == 0) goto L_0x00aa
            int[] r0 = r7.eV     // Catch:{ Exception -> 0x00d5 }
            int r1 = r6.nextInt()     // Catch:{ Exception -> 0x00d5 }
            r0[r3] = r1     // Catch:{ Exception -> 0x00d5 }
        L_0x00aa:
            int r3 = r3 + 1
            goto L_0x009a
        L_0x00ad:
            r6.endArray()     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x00b2:
            java.lang.String r0 = r6.nextString()     // Catch:{ Exception -> 0x00d5 }
            r7.EM = r0     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x00ba:
            java.lang.String r0 = r6.nextString()     // Catch:{ Exception -> 0x00d5 }
            r7.Eq = r0     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x00c2:
            java.lang.String r0 = r6.nextString()     // Catch:{ Exception -> 0x00d5 }
            r7.vDE = r0     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x00ca:
            int r0 = r6.nextInt()     // Catch:{ Exception -> 0x00d5 }
            r7.Is = r0     // Catch:{ Exception -> 0x00d5 }
            goto L_0x0003
        L_0x00d2:
            r6.endObject()     // Catch:{ Exception -> 0x00d5 }
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR$Eq):void");
    }

    private static void Is(JsonReader jsonReader, bTR btr, List<eV> list, LongSparseArray<eV> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            eV Is = HO.Is(jsonReader, btr);
            Is.PLq();
            eV.Is is = eV.Is.PRE_COMP;
            list.add(Is);
            longSparseArray.put(Is.eV(), Is);
        }
        jsonReader.endArray();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void Is(android.util.JsonReader r19, com.bytedance.adsdk.vDE.bTR r20, java.util.Map<java.lang.String, java.util.List<com.bytedance.adsdk.vDE.Eq.Eq.eV>> r21, java.util.Map<java.lang.String, com.bytedance.adsdk.vDE.nO> r22) throws java.io.IOException {
        /*
            r0 = 2
            r1 = -1
            r2 = 0
            r3 = 1
            r19.beginArray()
        L_0x0007:
            boolean r4 = r19.hasNext()
            if (r4 == 0) goto L_0x0172
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            android.util.LongSparseArray r5 = new android.util.LongSparseArray
            r5.<init>()
            r19.beginObject()
            r6 = 0
            r8 = r2
            r9 = r8
            r10 = r6
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
        L_0x0027:
            boolean r6 = r19.hasNext()
            if (r6 == 0) goto L_0x0152
            java.lang.String r6 = r19.nextName()
            r6.getClass()
            int r7 = r6.hashCode()
            switch(r7) {
                case -1109732030: goto L_0x00b2;
                case 104: goto L_0x00a7;
                case 112: goto L_0x009c;
                case 117: goto L_0x0091;
                case 119: goto L_0x0086;
                case 3239: goto L_0x007b;
                case 3355: goto L_0x0070;
                case 3695: goto L_0x0065;
                case 107027: goto L_0x0058;
                case 112793: goto L_0x004b;
                case 3237004: goto L_0x003e;
                default: goto L_0x003b;
            }
        L_0x003b:
            r6 = r1
            goto L_0x00bc
        L_0x003e:
            java.lang.String r7 = "inel"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x0047
            goto L_0x003b
        L_0x0047:
            r6 = 10
            goto L_0x00bc
        L_0x004b:
            java.lang.String r7 = "rel"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x0054
            goto L_0x003b
        L_0x0054:
            r6 = 9
            goto L_0x00bc
        L_0x0058:
            java.lang.String r7 = "lel"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x0061
            goto L_0x003b
        L_0x0061:
            r6 = 8
            goto L_0x00bc
        L_0x0065:
            java.lang.String r7 = "tc"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x006e
            goto L_0x003b
        L_0x006e:
            r6 = 7
            goto L_0x00bc
        L_0x0070:
            java.lang.String r7 = "id"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x0079
            goto L_0x003b
        L_0x0079:
            r6 = 6
            goto L_0x00bc
        L_0x007b:
            java.lang.String r7 = "el"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x0084
            goto L_0x003b
        L_0x0084:
            r6 = 5
            goto L_0x00bc
        L_0x0086:
            java.lang.String r7 = "w"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x008f
            goto L_0x003b
        L_0x008f:
            r6 = 4
            goto L_0x00bc
        L_0x0091:
            java.lang.String r7 = "u"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x009a
            goto L_0x003b
        L_0x009a:
            r6 = 3
            goto L_0x00bc
        L_0x009c:
            java.lang.String r7 = "p"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x00a5
            goto L_0x003b
        L_0x00a5:
            r6 = r0
            goto L_0x00bc
        L_0x00a7:
            java.lang.String r7 = "h"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x00b0
            goto L_0x003b
        L_0x00b0:
            r6 = r3
            goto L_0x00bc
        L_0x00b2:
            java.lang.String r7 = "layers"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x00bb
            goto L_0x003b
        L_0x00bb:
            r6 = r2
        L_0x00bc:
            switch(r6) {
                case 0: goto L_0x0131;
                case 1: goto L_0x012b;
                case 2: goto L_0x0125;
                case 3: goto L_0x011f;
                case 4: goto L_0x0119;
                case 5: goto L_0x0113;
                case 6: goto L_0x010d;
                case 7: goto L_0x0101;
                case 8: goto L_0x00fb;
                case 9: goto L_0x00f5;
                case 10: goto L_0x00c4;
                default: goto L_0x00bf;
            }
        L_0x00bf:
            r19.skipValue()
            goto L_0x014e
        L_0x00c4:
            int[][] r6 = new int[r3][]
            int[] r7 = new int[]{r1, r1}
            r6[r2] = r7
            r19.beginArray()
            boolean r7 = r19.hasNext()
            if (r7 == 0) goto L_0x00ee
            r19.beginArray()
            r7 = r2
        L_0x00d9:
            if (r7 >= r0) goto L_0x00eb
            boolean r16 = r19.hasNext()
            if (r16 == 0) goto L_0x00e9
            r16 = r6[r2]
            int r18 = r19.nextInt()
            r16[r7] = r18
        L_0x00e9:
            int r7 = r7 + r3
            goto L_0x00d9
        L_0x00eb:
            r19.endArray()
        L_0x00ee:
            r19.endArray()
            r16 = r6
            goto L_0x0027
        L_0x00f5:
            java.lang.String r13 = r19.nextString()
            goto L_0x0027
        L_0x00fb:
            org.json.JSONArray r17 = Eq(r19)
            goto L_0x0027
        L_0x0101:
            r19.beginArray()
            java.util.List r14 = EM(r19)
            r19.endArray()
            goto L_0x0027
        L_0x010d:
            java.lang.String r10 = r19.nextString()
            goto L_0x0027
        L_0x0113:
            java.lang.String r15 = r19.nextString()
            goto L_0x0027
        L_0x0119:
            int r8 = r19.nextInt()
            goto L_0x0027
        L_0x011f:
            java.lang.String r12 = r19.nextString()
            goto L_0x0027
        L_0x0125:
            java.lang.String r11 = r19.nextString()
            goto L_0x0027
        L_0x012b:
            int r9 = r19.nextInt()
            goto L_0x0027
        L_0x0131:
            r19.beginArray()
        L_0x0134:
            boolean r6 = r19.hasNext()
            if (r6 == 0) goto L_0x014b
            com.bytedance.adsdk.vDE.Eq.Eq.eV r6 = com.bytedance.adsdk.vDE.eV.HO.Is(r19, r20)
            long r0 = r6.eV()
            r5.put(r0, r6)
            r4.add(r6)
            r0 = 2
            r1 = -1
            goto L_0x0134
        L_0x014b:
            r19.endArray()
        L_0x014e:
            r0 = 2
            r1 = -1
            goto L_0x0027
        L_0x0152:
            r19.endObject()
            if (r11 == 0) goto L_0x016a
            com.bytedance.adsdk.vDE.nO r0 = new com.bytedance.adsdk.vDE.nO
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r1 = r0.Da()
            r5 = r22
            r5.put(r1, r0)
        L_0x0166:
            r0 = 2
            r1 = -1
            goto L_0x0007
        L_0x016a:
            r0 = r21
            r5 = r22
            r0.put(r10, r4)
            goto L_0x0166
        L_0x0172:
            r19.endArray()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.eV.iEF.Is(android.util.JsonReader, com.bytedance.adsdk.vDE.bTR, java.util.Map, java.util.Map):void");
    }

    private static void Is(JsonReader jsonReader, Map<String, Eq> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("list")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    Eq Is = Bm.Is(jsonReader);
                    map.put(Is.vDE(), Is);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void Is(JsonReader jsonReader, bTR btr, SparseArray<EM> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            EM Is = vZ.Is(jsonReader, btr);
            sparseArray.put(Is.hashCode(), Is);
        }
        jsonReader.endArray();
    }

    private static void Is(JsonReader jsonReader, List<com.bytedance.adsdk.vDE.Eq.rJU> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float f = 0.0f;
            String str = null;
            float f2 = 0.0f;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.getClass();
                char c = 65535;
                switch (nextName.hashCode()) {
                    case 3178:
                        if (nextName.equals("cm")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3214:
                        if (nextName.equals(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3705:
                        if (nextName.equals("tm")) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        str = jsonReader.nextString();
                        break;
                    case 1:
                        f2 = (float) jsonReader.nextDouble();
                        break;
                    case 2:
                        f = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.vDE.Eq.rJU(str, f, f2));
        }
        jsonReader.endArray();
    }
}
